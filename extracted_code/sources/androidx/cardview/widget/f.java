package androidx.cardview.widget;

import android.graphics.drawable.Drawable;

/* loaded from: classes3.dex */
public abstract class f extends Drawable {

    /* renamed from: a, reason: collision with root package name */
    public static final double f20647a = Math.cos(Math.toRadians(45.0d));

    public static float a(float f6, float f10, boolean z5) {
        if (!z5) {
            return f6;
        }
        return (float) (((1.0d - f20647a) * f10) + f6);
    }

    public static float b(float f6, float f10, boolean z5) {
        if (!z5) {
            return f6 * 1.5f;
        }
        return (float) (((1.0d - f20647a) * f10) + (f6 * 1.5f));
    }
}
