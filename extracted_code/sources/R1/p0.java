package R1;

import A0.AbstractC0071o;
import android.view.WindowInsets;

/* loaded from: classes.dex */
public class p0 extends v0 {

    /* renamed from: e, reason: collision with root package name */
    public final WindowInsets.Builder f13198e;

    public p0() {
        this.f13198e = o0.a();
    }

    @Override // R1.v0
    public H0 b() {
        a();
        H0 g8 = H0.g(null, this.f13198e.build());
        I1.b[] bVarArr = this.f13208b;
        E0 e02 = g8.f13098a;
        e02.w(bVarArr);
        e02.v(null);
        e02.B(this.f13209c);
        e02.C(this.f13210d);
        return g8;
    }

    @Override // R1.v0
    public void e(I1.b bVar) {
        this.f13198e.setMandatorySystemGestureInsets(bVar.e());
    }

    @Override // R1.v0
    public void f(I1.b bVar) {
        this.f13198e.setStableInsets(bVar.e());
    }

    @Override // R1.v0
    public void g(I1.b bVar) {
        this.f13198e.setSystemGestureInsets(bVar.e());
    }

    @Override // R1.v0
    public void h(I1.b bVar) {
        this.f13198e.setSystemWindowInsets(bVar.e());
    }

    @Override // R1.v0
    public void i(I1.b bVar) {
        this.f13198e.setTappableElementInsets(bVar.e());
    }

    public p0(H0 h02) {
        super(h02);
        WindowInsets.Builder a2;
        WindowInsets f6 = h02.f();
        if (f6 != null) {
            a2 = AbstractC0071o.i(f6);
        } else {
            a2 = o0.a();
        }
        this.f13198e = a2;
    }
}
