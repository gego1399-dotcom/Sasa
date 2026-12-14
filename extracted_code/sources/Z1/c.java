package Z1;

import android.view.animation.Interpolator;

/* loaded from: classes3.dex */
public final class c implements Interpolator {
    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f6) {
        float f10 = f6 - 1.0f;
        return (f10 * f10 * f10 * f10 * f10) + 1.0f;
    }
}
