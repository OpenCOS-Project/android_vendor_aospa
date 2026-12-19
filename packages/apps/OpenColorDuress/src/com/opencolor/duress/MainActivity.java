package com.opencolor.duress;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.text.InputType;
import android.view.Gravity;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import com.android.internal.widget.ILockSettings;
import com.android.internal.widget.LockscreenCredential;

import java.util.Arrays;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MainActivity extends Activity {
    private static final int STEP_REAL = 0;
    private static final int STEP_HOME = 1;
    private static final int STEP_SET_FIRST = 2;
    private static final int STEP_SET_SECOND = 3;
    private static final int STEP_CLEAR = 4;

    private final ExecutorService mExecutor = Executors.newSingleThreadExecutor();
    private final Handler mHandler = new Handler(Looper.getMainLooper());
    private final Runnable mSessionTimeout = this::finish;
    private LinearLayout mLayout;
    private EditText mInput;
    private TextView mStatus;
    private int mStep = STEP_REAL;
    private boolean mArmed;
    private boolean mBusy;
    private char[] mReal;
    private char[] mDuressFirst;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_SECURE);
        ScrollView scroll = new ScrollView(this);
        mLayout = new LinearLayout(this);
        mLayout.setOrientation(LinearLayout.VERTICAL);
        int padding = dp(24);
        mLayout.setPadding(padding, padding, padding, padding);
        scroll.addView(mLayout);
        setContentView(scroll);
        render();
    }

    @Override
    protected void onStop() {
        super.onStop();
        if (!isChangingConfigurations()) {
            finish();
        }
    }

    @Override
    protected void onDestroy() {
        mHandler.removeCallbacks(mSessionTimeout);
        wipe(mReal);
        wipe(mDuressFirst);
        mReal = null;
        mDuressFirst = null;
        mExecutor.shutdownNow();
        super.onDestroy();
    }

    private int dp(int value) {
        return Math.round(value * getResources().getDisplayMetrics().density);
    }

    private void render() {
        mLayout.removeAllViews();
        mInput = null;
        TextView title = text("PIN duress", 28);
        mLayout.addView(title);
        String body;
        switch (mStep) {
            case STEP_HOME:
                body = (mArmed ? "Estado: armado.\n\n" : "Estado: desarmado.\n\n")
                        + "Na tela de bloqueio, digitar o PIN duress em vez do PIN real "
                        + "apaga todos os dados do usuário e reinicia para a recuperação, "
                        + "sem confirmação.\n\n"
                        + "Ele só dispara na tela de bloqueio. Não dispara em Configurações, "
                        + "apps ou confirmações com o aparelho desbloqueado.\n\n"
                        + "Não apaga eSIM e não limpa o FRP. Trocar ou remover o PIN/senha "
                        + "real desarma o duress automaticamente.\n\n"
                        + "Só arme depois de confirmar um backup fora do aparelho. "
                        + "Não teste o wipe sem esse backup confirmado.";
                break;
            case STEP_SET_FIRST:
                body = "Digite o novo PIN duress.\n\n"
                        + "Precisa ter exatamente o mesmo tamanho do PIN/senha real, "
                        + "no mínimo 6, ser diferente do real e não ser uma sequência óbvia "
                        + "como 123456, 111111 ou 121212.\n\n"
                        + "Se o seu PIN real tem menos de 6 dígitos, troque ele primeiro "
                        + "nas Configurações e volte aqui.";
                break;
            case STEP_SET_SECOND:
                body = "Digite o PIN duress de novo para confirmar.";
                break;
            case STEP_CLEAR:
                body = "Desarmar o PIN duress?\n\n"
                        + "Depois disso, digitar esse PIN na tela de bloqueio será só "
                        + "uma tentativa errada comum.";
                break;
            default:
                body = "Digite o PIN ou a senha real do aparelho para continuar.\n\n"
                        + "Padrão de desenho não é suportado. "
                        + "O duress vem desarmado por padrão e nada é ativado sem "
                        + "você configurar aqui.";
                break;
        }
        TextView bodyView = text(body, 16);
        bodyView.setPadding(0, dp(16), 0, dp(16));
        mLayout.addView(bodyView);
        mStatus = text("", 15);
        mStatus.setPadding(0, 0, 0, dp(12));
        mLayout.addView(mStatus);
        if (mStep == STEP_REAL || mStep == STEP_SET_FIRST || mStep == STEP_SET_SECOND) {
            mInput = new EditText(this);
            mInput.setSingleLine(true);
            if (mStep != STEP_REAL && isDigits(mReal)) {
                mInput.setInputType(InputType.TYPE_CLASS_NUMBER
                        | InputType.TYPE_NUMBER_VARIATION_PASSWORD);
            } else {
                mInput.setInputType(InputType.TYPE_CLASS_TEXT
                        | InputType.TYPE_TEXT_VARIATION_PASSWORD);
            }
            mInput.setHint(mStep == STEP_REAL ? "PIN/senha real" : "PIN duress");
            mInput.setGravity(Gravity.CENTER);
            mLayout.addView(mInput);
        }
        if (mStep == STEP_HOME) {
            addButton(mArmed ? "Trocar PIN duress" : "Armar PIN duress", () -> {
                mStep = STEP_SET_FIRST;
                render();
            });
            if (mArmed) {
                addButton("Desarmar", () -> {
                    mStep = STEP_CLEAR;
                    render();
                });
            }
            addButton("Fechar", this::finish);
        } else if (mStep == STEP_CLEAR) {
            addButton("Desarmar agora", this::clearDuress);
            addButton("Voltar", () -> {
                mStep = STEP_HOME;
                render();
            });
        } else {
            addButton("Continuar", this::submitInput);
            if (mStep != STEP_REAL) {
                addButton("Cancelar", () -> {
                    wipe(mDuressFirst);
                    mDuressFirst = null;
                    mStep = STEP_HOME;
                    render();
                });
            }
        }
        if (mStep != STEP_REAL) {
            mHandler.removeCallbacks(mSessionTimeout);
            mHandler.postDelayed(mSessionTimeout, 180000);
        }
    }

    private TextView text(String value, int sizeSp) {
        TextView view = new TextView(this);
        view.setText(value);
        view.setTextSize(sizeSp);
        return view;
    }

    private void addButton(String label, Runnable action) {
        Button button = new Button(this);
        button.setText(label);
        button.setEnabled(!mBusy);
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT);
        params.topMargin = dp(10);
        button.setLayoutParams(params);
        button.setOnClickListener(view -> {
            if (!mBusy) {
                action.run();
            }
        });
        mLayout.addView(button);
    }

    private void setBusy(boolean busy, String status) {
        mBusy = busy;
        if (mStatus != null) {
            mStatus.setText(status);
        }
        for (int i = 0; i < mLayout.getChildCount(); i++) {
            if (mLayout.getChildAt(i) instanceof Button) {
                mLayout.getChildAt(i).setEnabled(!busy);
            }
        }
        if (mInput != null) {
            mInput.setEnabled(!busy);
        }
    }

    private char[] takeInput() {
        if (mInput == null) {
            return new char[0];
        }
        CharSequence value = mInput.getText();
        char[] chars = new char[value.length()];
        for (int i = 0; i < value.length(); i++) {
            chars[i] = value.charAt(i);
        }
        mInput.setText("");
        return chars;
    }

    private void submitInput() {
        char[] chars = takeInput();
        if (chars.length == 0) {
            setBusy(false, "Digite o PIN/senha.");
            return;
        }
        if (mStep == STEP_REAL) {
            authenticate(chars);
        } else if (mStep == STEP_SET_FIRST) {
            if (mReal == null || chars.length != mReal.length || chars.length < 6) {
                wipe(chars);
                setBusy(false, "Precisa ter o mesmo tamanho do PIN/senha real e no mínimo 6.");
                return;
            }
            if (isDigits(mReal) && !isDigits(chars)) {
                wipe(chars);
                setBusy(false, "O PIN duress precisa ter só números, igual ao PIN real.");
                return;
            }
            if (Arrays.equals(chars, mReal)) {
                wipe(chars);
                setBusy(false, "O PIN duress precisa ser diferente do real.");
                return;
            }
            wipe(mDuressFirst);
            mDuressFirst = chars;
            mStep = STEP_SET_SECOND;
            render();
        } else if (mStep == STEP_SET_SECOND) {
            if (mDuressFirst == null || !Arrays.equals(chars, mDuressFirst)) {
                wipe(chars);
                wipe(mDuressFirst);
                mDuressFirst = null;
                mStep = STEP_SET_FIRST;
                render();
                setBusy(false, "Os dois PINs não conferem. Comece de novo.");
                return;
            }
            wipe(chars);
            setDuress();
        }
    }

    private ILockSettings lockSettings() {
        return ILockSettings.Stub.asInterface(ServiceManager.getService("lock_settings"));
    }

    private LockscreenCredential credential(char[] chars) {
        CharSequence value = new CharSequence() {
            @Override
            public int length() {
                return chars.length;
            }

            @Override
            public char charAt(int index) {
                return chars[index];
            }

            @Override
            public CharSequence subSequence(int start, int end) {
                throw new UnsupportedOperationException();
            }
        };
        return isDigits(chars) ? LockscreenCredential.createPin(value)
                : LockscreenCredential.createPassword(value);
    }

    private static boolean isDigits(char[] chars) {
        if (chars == null || chars.length == 0) {
            return false;
        }
        for (char c : chars) {
            if (c < '0' || c > '9') {
                return false;
            }
        }
        return true;
    }

    private void authenticate(char[] chars) {
        setBusy(true, "Verificando...");
        mExecutor.execute(() -> {
            int result;
            LockscreenCredential real = credential(chars);
            try {
                ILockSettings service = lockSettings();
                result = service == null ? -4 : service.hasDuressCredential(real, 0);
            } catch (RemoteException | RuntimeException e) {
                result = -4;
            } finally {
                real.zeroize();
            }
            final int outcome = result;
            mHandler.post(() -> {
                if (isFinishing() || isDestroyed()) {
                    wipe(chars);
                    return;
                }
                if (outcome == 0 || outcome == 1) {
                    wipe(mReal);
                    mReal = chars;
                    mArmed = outcome == 1;
                    mBusy = false;
                    mStep = STEP_HOME;
                    render();
                } else {
                    wipe(chars);
                    mBusy = false;
                    render();
                    if (outcome == -3) {
                        setBusy(false, "Padrão de desenho ou aparelho sem PIN/senha: "
                                + "duress não suportado.");
                    } else if (outcome == -1) {
                        setBusy(false, "PIN/senha real incorreto.");
                    } else {
                        setBusy(false, "Não foi possível verificar. Tente de novo.");
                    }
                }
            });
        });
    }

    private void setDuress() {
        if (mReal == null || mDuressFirst == null) {
            finish();
            return;
        }
        char[] realCopy = Arrays.copyOf(mReal, mReal.length);
        char[] duressCopy = Arrays.copyOf(mDuressFirst, mDuressFirst.length);
        wipe(mDuressFirst);
        mDuressFirst = null;
        setBusy(true, "Armando...");
        mExecutor.execute(() -> {
            int result;
            LockscreenCredential duress = credential(duressCopy);
            LockscreenCredential real = credential(realCopy);
            try {
                ILockSettings service = lockSettings();
                result = service == null ? 4 : service.setDuressCredential(duress, real, 0);
            } catch (RemoteException | RuntimeException e) {
                result = 4;
            } finally {
                duress.zeroize();
                real.zeroize();
                wipe(realCopy);
                wipe(duressCopy);
            }
            final int outcome = result;
            mHandler.post(() -> {
                if (isFinishing() || isDestroyed()) {
                    return;
                }
                mBusy = false;
                if (outcome == 0) {
                    mArmed = true;
                    mStep = STEP_HOME;
                    render();
                    setBusy(false, "PIN duress armado. Não teste o wipe sem backup "
                            + "confirmado fora do aparelho.");
                } else if (outcome == 1) {
                    wipe(mReal);
                    mReal = null;
                    mStep = STEP_REAL;
                    render();
                    setBusy(false, "PIN/senha real incorreto. Autentique de novo.");
                } else if (outcome == 2) {
                    mStep = STEP_SET_FIRST;
                    render();
                    setBusy(false, "PIN duress inválido: mesmo tamanho do real, mínimo 6, "
                            + "diferente do real e sem sequência óbvia.");
                } else if (outcome == 3) {
                    mStep = STEP_HOME;
                    render();
                    setBusy(false, "Tipo de bloqueio não suportado.");
                } else {
                    mStep = STEP_HOME;
                    render();
                    setBusy(false, "Não foi possível armar. Tente de novo.");
                }
            });
        });
    }

    private void clearDuress() {
        if (mReal == null) {
            finish();
            return;
        }
        char[] realCopy = Arrays.copyOf(mReal, mReal.length);
        setBusy(true, "Desarmando...");
        mExecutor.execute(() -> {
            int result;
            LockscreenCredential real = credential(realCopy);
            try {
                ILockSettings service = lockSettings();
                result = service == null ? 4 : service.clearDuressCredential(real, 0);
            } catch (RemoteException | RuntimeException e) {
                result = 4;
            } finally {
                real.zeroize();
                wipe(realCopy);
            }
            final int outcome = result;
            mHandler.post(() -> {
                if (isFinishing() || isDestroyed()) {
                    return;
                }
                mBusy = false;
                if (outcome == 0) {
                    mArmed = false;
                    mStep = STEP_HOME;
                    render();
                    setBusy(false, "PIN duress desarmado.");
                } else if (outcome == 1) {
                    wipe(mReal);
                    mReal = null;
                    mStep = STEP_REAL;
                    render();
                    setBusy(false, "PIN/senha real incorreto. Autentique de novo.");
                } else {
                    mStep = STEP_HOME;
                    render();
                    setBusy(false, "Não foi possível desarmar. Tente de novo.");
                }
            });
        });
    }

    private static void wipe(char[] chars) {
        if (chars != null) {
            Arrays.fill(chars, '\0');
        }
    }
}
