package P;

import A.AbstractC0032a;
import B.C0174z0;
import S0.C0872i;
import S0.C0874j;
import S0.C0876k;
import S0.InterfaceC0877l;
import d1.C2834e;
import d1.C2836g;
import h0.C3474b;
import h0.C3497m0;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3489i0;
import h0.InterfaceC3500o;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import t0.AbstractC4820a;
import t0.C4834o;
import t0.InterfaceC4837r;

/* renamed from: P.h, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC0664h {

    /* renamed from: a, reason: collision with root package name */
    public static final Pair f11827a = new Pair(CollectionsKt.emptyList(), CollectionsKt.emptyList());

    public static final void a(C2836g c2836g, List list, InterfaceC3500o interfaceC3500o, int i10) {
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-1794596951);
        int i11 = (i10 & 6) == 0 ? (c3507s.f(c2836g) ? 4 : 2) | i10 : i10;
        if ((i10 & 48) == 0) {
            i11 |= c3507s.h(list) ? 32 : 16;
        }
        if (c3507s.N(i11 & 1, (i11 & 19) != 18)) {
            int size = list.size();
            for (int i12 = 0; i12 < size; i12++) {
                C2834e c2834e = (C2834e) list.get(i12);
                Kj.n nVar = (Kj.n) c2834e.f41667a;
                int i13 = c2834e.f41668b;
                int i14 = c2834e.f41669c;
                Object K5 = c3507s.K();
                if (K5 == C3498n.f45850a) {
                    K5 = C0663g.f11818b;
                    c3507s.g0(K5);
                }
                Q0.M m = (Q0.M) K5;
                int hashCode = Long.hashCode(c3507s.f45926T);
                InterfaceC3489i0 l10 = c3507s.l();
                InterfaceC4837r c2 = AbstractC4820a.c(c3507s, C4834o.f54997a);
                InterfaceC0877l.f14859d0.getClass();
                C0874j c0874j = C0876k.f14845b;
                c3507s.Z();
                if (c3507s.f45925S) {
                    c3507s.k(c0874j);
                } else {
                    c3507s.j0();
                }
                C3474b.q(c3507s, m, C0876k.f14849f);
                C3474b.q(c3507s, l10, C0876k.f14848e);
                C0872i c0872i = C0876k.f14850g;
                if (c3507s.f45925S || !Intrinsics.areEqual(c3507s.K(), Integer.valueOf(hashCode))) {
                    AbstractC0032a.k(hashCode, c3507s, hashCode, c0872i);
                }
                C3474b.q(c3507s, c2, C0876k.f14847d);
                nVar.invoke(c2836g.subSequence(i13, i14).f41673b, c3507s, 0);
                c3507s.p(true);
            }
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new C0174z0(c2836g, list, i10, 6);
        }
    }
}
