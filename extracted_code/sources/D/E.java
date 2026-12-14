package D;

import A0.C0076u;
import B.C0133e0;
import S0.InterfaceC0883s;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import t0.AbstractC4836q;

/* loaded from: classes3.dex */
public final class E extends AbstractC4836q implements InterfaceC0883s {

    /* renamed from: o, reason: collision with root package name */
    public final G.j f2814o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f2815p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f2816q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f2817r;

    public E(G.j jVar) {
        this.f2814o = jVar;
    }

    @Override // t0.AbstractC4836q
    public final void C0() {
        dl.J.x(y0(), null, null, new C0133e0(this, null, 1), 3);
    }

    @Override // S0.InterfaceC0883s
    public final void I(S0.M m) {
        m.a();
        C0.b bVar = m.f14674a;
        if (this.f2815p) {
            C0.d.g0(m, C0076u.b(0.3f, C0076u.f320b), bVar.d(), BitmapDescriptorFactory.HUE_RED, 122);
        } else if (this.f2816q || this.f2817r) {
            C0.d.g0(m, C0076u.b(0.1f, C0076u.f320b), bVar.d(), BitmapDescriptorFactory.HUE_RED, 122);
        }
    }
}
