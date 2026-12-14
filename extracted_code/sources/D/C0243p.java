package D;

import A0.C0076u;
import B.C0132e;
import S0.AbstractC0882q;
import S0.D0;
import S0.InterfaceC0883s;
import a1.InterfaceC1098A;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import kotlin.jvm.internal.Intrinsics;
import t0.AbstractC4836q;
import z0.C5367e;

/* renamed from: D.p, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0243p extends AbstractC4836q implements InterfaceC0883s, S0.o0, D0 {

    /* renamed from: o, reason: collision with root package name */
    public long f2973o;

    /* renamed from: p, reason: collision with root package name */
    public A0.Q f2974p;

    /* renamed from: q, reason: collision with root package name */
    public long f2975q;

    /* renamed from: r, reason: collision with root package name */
    public q1.t f2976r;

    /* renamed from: s, reason: collision with root package name */
    public A0.M f2977s;

    /* renamed from: t, reason: collision with root package name */
    public A0.Q f2978t;
    public A0.M u;

    @Override // S0.o0
    public final void D() {
        this.f2975q = 9205357640488583168L;
        this.f2976r = null;
        this.f2977s = null;
        this.f2978t = null;
        AbstractC0882q.i(this);
    }

    @Override // S0.InterfaceC0883s
    public final void I(S0.M m) {
        S0.M m6;
        A0.M m8;
        C0.b bVar = m.f14674a;
        if (this.f2974p != A0.M.f243a) {
            m6 = m;
            if (C5367e.a(bVar.d(), this.f2975q) && m6.getLayoutDirection() == this.f2976r && Intrinsics.areEqual(this.f2978t, this.f2974p)) {
                m8 = this.f2977s;
                Intrinsics.checkNotNull(m8);
            } else {
                AbstractC0882q.p(this, new C0132e(1, this, m6));
                m8 = this.u;
                this.u = null;
            }
            this.f2977s = m8;
            this.f2975q = bVar.d();
            this.f2976r = m6.getLayoutDirection();
            this.f2978t = this.f2974p;
            Intrinsics.checkNotNull(m8);
            if (!C0076u.c(this.f2973o, C0076u.f326h)) {
                A0.M.l(m6, m8, this.f2973o);
            }
        } else if (C0076u.c(this.f2973o, C0076u.f326h)) {
            m6 = m;
        } else {
            m6 = m;
            C0.d.g0(m6, this.f2973o, 0L, BitmapDescriptorFactory.HUE_RED, 126);
        }
        m6.a();
    }

    @Override // S0.D0
    public final boolean e() {
        return false;
    }

    @Override // S0.D0
    public final void o(InterfaceC1098A interfaceC1098A) {
    }
}
