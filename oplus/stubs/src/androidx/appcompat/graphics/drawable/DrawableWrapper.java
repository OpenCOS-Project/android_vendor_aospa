package androidx.appcompat.graphics.drawable;

import android.graphics.drawable.Drawable;

public class DrawableWrapper extends android.graphics.drawable.DrawableWrapper {
    public DrawableWrapper(Drawable drawable) {
        super(drawable);
    }

    public Drawable getWrappedDrawable() {
        return getDrawable();
    }

    public void setWrappedDrawable(Drawable drawable) {
        setDrawable(drawable);
    }
}
