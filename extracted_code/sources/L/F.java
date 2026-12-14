package L;

import F.EnumC0338i0;
import S0.D0;
import a1.AbstractC1110j;
import a1.C1101a;
import a1.C1102b;
import a1.C1109i;
import a1.C1111k;
import a1.InterfaceC1098A;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t0.AbstractC4836q;

/* loaded from: classes3.dex */
public final class F extends AbstractC4836q implements D0 {

    /* renamed from: o, reason: collision with root package name */
    public Function0 f9408o;

    /* renamed from: p, reason: collision with root package name */
    public K.e f9409p;

    /* renamed from: q, reason: collision with root package name */
    public EnumC0338i0 f9410q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f9411r;

    /* renamed from: s, reason: collision with root package name */
    public C1109i f9412s;

    /* renamed from: t, reason: collision with root package name */
    public final C f9413t = new C(this, 0);
    public C u;

    public F(Function0 function0, K.e eVar, EnumC0338i0 enumC0338i0, boolean z5) {
        this.f9408o = function0;
        this.f9409p = eVar;
        this.f9410q = enumC0338i0;
        this.f9411r = z5;
        K0();
    }

    public final void K0() {
        this.f9412s = new C1109i(new D(this, 0), new D(this, 1));
        this.u = this.f9411r ? new C(this, 1) : null;
    }

    @Override // S0.D0
    public final void o(InterfaceC1098A interfaceC1098A) {
        a1.x.d(interfaceC1098A);
        C1111k c1111k = (C1111k) interfaceC1098A;
        c1111k.s(a1.v.f19708L, this.f9413t);
        if (this.f9410q == EnumC0338i0.f4684a) {
            C1109i c1109i = this.f9412s;
            if (c1109i == null) {
                Intrinsics.k("scrollAxisRange");
                throw null;
            }
            a1.z zVar = a1.v.u;
            Rj.x xVar = a1.x.f19737a[12];
            zVar.a(interfaceC1098A, c1109i);
        } else {
            C1109i c1109i2 = this.f9412s;
            if (c1109i2 == null) {
                Intrinsics.k("scrollAxisRange");
                throw null;
            }
            a1.z zVar2 = a1.v.f19729t;
            Rj.x xVar2 = a1.x.f19737a[11];
            zVar2.a(interfaceC1098A, c1109i2);
        }
        C c2 = this.u;
        if (c2 != null) {
            c1111k.s(AbstractC1110j.f19637f, new C1101a(null, c2));
        }
        c1111k.s(AbstractC1110j.f19631B, new C1101a(null, new A.P(26, new D(this, 2))));
        K.e eVar = this.f9409p;
        K.s sVar = eVar.f8675a;
        C1102b c1102b = eVar.f8676b ? new C1102b(sVar.g().n, 1) : new C1102b(1, sVar.g().n);
        a1.z zVar3 = a1.v.f19717f;
        Rj.x xVar3 = a1.x.f19737a[22];
        zVar3.a(interfaceC1098A, c1102b);
    }

    @Override // t0.AbstractC4836q
    public final boolean z0() {
        return false;
    }
}
