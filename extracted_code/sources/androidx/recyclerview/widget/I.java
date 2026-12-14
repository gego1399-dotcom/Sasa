package androidx.recyclerview.widget;

import android.view.animation.Interpolator;

/* loaded from: classes3.dex */
public final class I implements Interpolator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22003a;

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f6) {
        switch (this.f22003a) {
            case 0:
                return f6 * f6 * f6 * f6 * f6;
            case 1:
            default:
                float f10 = f6 - 1.0f;
                return (f10 * f10 * f10 * f10 * f10) + 1.0f;
        }
    }
}
