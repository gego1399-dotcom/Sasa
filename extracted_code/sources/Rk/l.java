package Rk;

import Qk.AbstractC0744z;
import Qk.C0725f;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class l implements k {

    /* renamed from: c, reason: collision with root package name */
    public final e f14604c = e.f14587a;

    /* renamed from: d, reason: collision with root package name */
    public final Ck.m f14605d = new Ck.m(Ck.m.f2782d);

    public final boolean a(AbstractC0744z a2, AbstractC0744z b7) {
        Intrinsics.d(a2, "a");
        Intrinsics.d(b7, "b");
        return C0725f.g(g.l(false, this.f14604c, 6), a2.A(), b7.A());
    }

    public final boolean b(AbstractC0744z subtype, AbstractC0744z supertype) {
        Intrinsics.d(subtype, "subtype");
        Intrinsics.d(supertype, "supertype");
        return C0725f.m(C0725f.f13034a, g.l(true, this.f14604c, 6), subtype.A(), supertype.A());
    }
}
