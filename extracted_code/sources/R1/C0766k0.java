package R1;

import android.view.View;
import android.view.WindowInsetsAnimation;

/* renamed from: R1.k0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0766k0 extends AbstractC0768l0 {

    /* renamed from: e, reason: collision with root package name */
    public final WindowInsetsAnimation f13178e;

    public C0766k0(WindowInsetsAnimation windowInsetsAnimation) {
        super(0, null, 0L);
        this.f13178e = windowInsetsAnimation;
    }

    public static I1.b f(WindowInsetsAnimation.Bounds bounds) {
        return I1.b.d(bounds.getUpperBound());
    }

    public static I1.b g(WindowInsetsAnimation.Bounds bounds) {
        return I1.b.d(bounds.getLowerBound());
    }

    public static void h(View view, AbstractC0752d0 abstractC0752d0) {
        view.setWindowInsetsAnimationCallback(abstractC0752d0 != null ? new C0764j0(abstractC0752d0) : null);
    }

    @Override // R1.AbstractC0768l0
    public final float a() {
        return this.f13178e.getAlpha();
    }

    @Override // R1.AbstractC0768l0
    public final long b() {
        return this.f13178e.getDurationMillis();
    }

    @Override // R1.AbstractC0768l0
    public final float c() {
        return this.f13178e.getInterpolatedFraction();
    }

    @Override // R1.AbstractC0768l0
    public final int d() {
        return this.f13178e.getTypeMask();
    }

    @Override // R1.AbstractC0768l0
    public final void e(float f6) {
        this.f13178e.setFraction(f6);
    }
}
