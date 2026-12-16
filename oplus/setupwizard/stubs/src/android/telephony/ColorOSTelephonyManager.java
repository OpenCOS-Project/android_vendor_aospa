package android.telephony;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;

public final class ColorOSTelephonyManager {
    private ColorOSTelephonyManager() {}

    public static int colorgetActiveSubInfoCount(Context context) {
        return colorgetActiveSubInfoList(context).size();
    }

    public static List colorgetActiveSubInfoList(Context context) {
        try {
            SubscriptionManager manager = SubscriptionManager.from(context);
            List<SubscriptionInfo> infos = manager.getActiveSubscriptionInfoList();
            return infos != null ? infos : new ArrayList<>();
        } catch (RuntimeException e) {
            return new ArrayList<>();
        }
    }

    public static List colorgetSubInfoUsingSlotId(Context context, int slotId) {
        List<SubscriptionInfo> result = new ArrayList<>();
        for (Object info : colorgetActiveSubInfoList(context)) {
            SubscriptionInfo subscription = (SubscriptionInfo) info;
            if (subscription.getSimSlotIndex() == slotId) {
                result.add(subscription);
            }
        }
        return result;
    }

    public static android.telephony.ColorOSTelephonyManager getDefault(android.content.Context arg0) { return new ColorOSTelephonyManager(); }
    public boolean hasIccCardGemini(int arg0) { return false; }
    public int colorGetSoftSimCardSlotId() { return 0; }
    public boolean colorIsQcomSubActive(int arg0) { return false; }
    public boolean colorIsVtEnabledByPlatform(android.content.Context arg0, int arg1) { return false; }
    public static int colorgetDefaultDataPhoneId(android.content.Context arg0) { return 0; }
    public static int colorgetSlotId(android.content.Context arg0, int arg1) { return 0; }
    public static int colorgetSubId(android.content.Context arg0, int arg1) { return 0; }
    public java.lang.String getIccCardTypeGemini(int arg0) { return ""; }
    public java.lang.String getLine1NumberGemini(int arg0) { return ""; }
    public int getSimStateGemini(int arg0) { return 0; }
    public java.lang.String getSubscriberIdGemini(int arg0) { return ""; }
    public java.lang.String getVoiceMailNumberGemini(int arg0) { return ""; }
    public boolean handlePinMmiForSubscriber(int arg0, java.lang.String arg1) { return false; }
    public boolean isColorHasSoftSimCard() { return false; }
    public boolean isDualLteSupportedByPlatform() { return false; }
    public boolean isNetworkRoamingGemini(int arg0) { return false; }
    public boolean isOppoSingleSimCard() { return false; }
    public void listenGemini(android.content.Context arg0, android.telephony.PhoneStateListener arg1, int arg2, int arg3) {  }
    public java.lang.String colorGetScAddressGemini(int arg0, int arg1) { return ""; }
    public void colorSetDataRoamingEnabled(int arg0, boolean arg1) {  }
    public void colorSetScAddressGemini(int arg0, java.lang.String arg1, int arg2) {  }
    public int getCallStateGemini(int arg0) { return 0; }
    public java.lang.String getNetworkOperatorGemini(int arg0) { return ""; }
    public java.lang.String getSimOperatorGemini(int arg0) { return ""; }
    public int getSubState(int arg0) { return 0; }
    public static void setDefaultApplication(java.lang.String arg0, android.content.Context arg1) {  }
}
