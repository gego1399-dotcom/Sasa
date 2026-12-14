package I;

import kotlin.jvm.functions.Function2;
import q1.AbstractC4632d;
import q1.C4631c;
import t0.AbstractC4836q;

/* loaded from: classes3.dex */
public final class u0 extends AbstractC4836q implements S0.C {

    /* renamed from: o, reason: collision with root package name */
    public EnumC0480x f6902o;

    /* renamed from: p, reason: collision with root package name */
    public Function2 f6903p;

    @Override // S0.C
    public final Q0.N c(Q0.O o3, Q0.L l10, long j10) {
        Q0.b0 L10 = l10.L(AbstractC4632d.a(this.f6902o != EnumC0480x.f6905a ? 0 : C4631c.j(j10), C4631c.h(j10), this.f6902o == EnumC0480x.f6906b ? C4631c.i(j10) : 0, C4631c.g(j10)));
        int U10 = androidx.room.I.U(L10.f12597a, C4631c.j(j10), C4631c.h(j10));
        int U11 = androidx.room.I.U(L10.f12598b, C4631c.i(j10), C4631c.g(j10));
        return o3.Q(U10, U11, kotlin.collections.t.f50853a, new t0(this, U10, L10, U11, o3));
    }
}
