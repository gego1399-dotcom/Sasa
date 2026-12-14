package I;

import A.AbstractC0032a;
import S0.C0872i;
import S0.C0874j;
import S0.C0876k;
import S0.InterfaceC0877l;
import h0.C3474b;
import h0.C3497m0;
import h0.C3507s;
import h0.InterfaceC3489i0;
import h0.InterfaceC3500o;
import kotlin.jvm.internal.Intrinsics;
import t0.AbstractC4820a;
import t0.C4822c;
import t0.C4829j;
import t0.InterfaceC4837r;
import y.C5252J;

/* renamed from: I.n, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC0471n {

    /* renamed from: a, reason: collision with root package name */
    public static final C5252J f6846a = c(true);

    /* renamed from: b, reason: collision with root package name */
    public static final C5252J f6847b = c(false);

    /* renamed from: c, reason: collision with root package name */
    public static final C0470m f6848c = C0470m.f6841b;

    public static final void a(InterfaceC4837r interfaceC4837r, InterfaceC3500o interfaceC3500o, int i10) {
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-211209833);
        int i11 = (c3507s.f(interfaceC4837r) ? 4 : 2) | i10;
        if (c3507s.N(i11 & 1, (i11 & 3) != 2)) {
            int hashCode = Long.hashCode(c3507s.f45926T);
            InterfaceC4837r c2 = AbstractC4820a.c(c3507s, interfaceC4837r);
            InterfaceC3489i0 l10 = c3507s.l();
            InterfaceC0877l.f14859d0.getClass();
            C0874j c0874j = C0876k.f14845b;
            c3507s.Z();
            if (c3507s.f45925S) {
                c3507s.k(c0874j);
            } else {
                c3507s.j0();
            }
            C3474b.q(c3507s, f6848c, C0876k.f14849f);
            C3474b.q(c3507s, l10, C0876k.f14848e);
            C3474b.q(c3507s, c2, C0876k.f14847d);
            C0872i c0872i = C0876k.f14850g;
            if (c3507s.f45925S || !Intrinsics.areEqual(c3507s.K(), Integer.valueOf(hashCode))) {
                AbstractC0032a.k(hashCode, c3507s, hashCode, c0872i);
            }
            c3507s.p(true);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new C0469l(interfaceC4837r, i10, 0);
        }
    }

    public static final void b(Q0.a0 a0Var, Q0.b0 b0Var, Q0.L l10, q1.t tVar, int i10, int i11, C4829j c4829j) {
        C4829j c4829j2;
        Object j10 = l10.j();
        C0468k c0468k = j10 instanceof C0468k ? (C0468k) j10 : null;
        Q0.a0.g(a0Var, b0Var, ((c0468k == null || (c4829j2 = c0468k.f6832o) == null) ? c4829j : c4829j2).a((b0Var.f12597a << 32) | (b0Var.f12598b & 4294967295L), (i10 << 32) | (i11 & 4294967295L), tVar));
    }

    public static final C5252J c(boolean z5) {
        C5252J c5252j = new C5252J(9);
        C4829j c4829j = C4822c.f54971a;
        c5252j.m(c4829j, new C0474q(c4829j, z5));
        C4829j c4829j2 = C4822c.f54972b;
        c5252j.m(c4829j2, new C0474q(c4829j2, z5));
        C4829j c4829j3 = C4822c.f54973c;
        c5252j.m(c4829j3, new C0474q(c4829j3, z5));
        C4829j c4829j4 = C4822c.f54974d;
        c5252j.m(c4829j4, new C0474q(c4829j4, z5));
        C4829j c4829j5 = C4822c.f54975e;
        c5252j.m(c4829j5, new C0474q(c4829j5, z5));
        C4829j c4829j6 = C4822c.f54976f;
        c5252j.m(c4829j6, new C0474q(c4829j6, z5));
        C4829j c4829j7 = C4822c.f54977g;
        c5252j.m(c4829j7, new C0474q(c4829j7, z5));
        C4829j c4829j8 = C4822c.f54978h;
        c5252j.m(c4829j8, new C0474q(c4829j8, z5));
        C4829j c4829j9 = C4822c.f54979i;
        c5252j.m(c4829j9, new C0474q(c4829j9, z5));
        return c5252j;
    }

    public static final Q0.M d(C4829j c4829j, boolean z5) {
        Q0.M m = (Q0.M) (z5 ? f6846a : f6847b).g(c4829j);
        return m == null ? new C0474q(c4829j, z5) : m;
    }
}
