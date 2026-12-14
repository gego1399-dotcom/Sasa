package L;

import F.C0321a;
import F.EnumC0338i0;
import I.C0482z;
import Q0.AbstractC0701g;
import Q0.InterfaceC0699e;
import Q0.b0;
import S0.AbstractC0880o;
import h0.H0;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import t0.AbstractC4836q;
import x8.AbstractC5192a;

/* renamed from: L.k, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0568k extends AbstractC4836q implements R0.e, InterfaceC0699e, S0.C {

    /* renamed from: r, reason: collision with root package name */
    public static final C0566i f9472r = new C0566i();

    /* renamed from: o, reason: collision with root package name */
    public K.f f9473o;

    /* renamed from: p, reason: collision with root package name */
    public C0321a f9474p;

    /* renamed from: q, reason: collision with root package name */
    public EnumC0338i0 f9475q;

    public final boolean K0(C0565h c0565h, int i10) {
        if (i10 == 5 || i10 == 6) {
            if (this.f9475q == EnumC0338i0.f4685b) {
                return false;
            }
        } else if (i10 == 3 || i10 == 4) {
            if (this.f9475q == EnumC0338i0.f4684a) {
                return false;
            }
        } else if (i10 != 1 && i10 != 2) {
            throw new IllegalStateException("Lazy list does not support beyond bounds layout for the specified direction");
        }
        if (L0(i10)) {
            if (c0565h.f9468b >= this.f9473o.f8677a.g().n - 1) {
                return false;
            }
        } else if (c0565h.f9467a <= 0) {
            return false;
        }
        return true;
    }

    public final boolean L0(int i10) {
        if (i10 == 1) {
            return false;
        }
        if (i10 == 2) {
            return true;
        }
        if (i10 == 5) {
            return false;
        }
        if (i10 == 6) {
            return true;
        }
        if (i10 == 3) {
            int ordinal = AbstractC0880o.g(this).f20971y.ordinal();
            if (ordinal == 0) {
                return false;
            }
            if (ordinal == 1) {
                return true;
            }
            throw new NoWhenBranchMatchedException();
        }
        if (i10 != 4) {
            throw new IllegalStateException("Lazy list does not support beyond bounds layout for the specified direction");
        }
        int ordinal2 = AbstractC0880o.g(this).f20971y.ordinal();
        if (ordinal2 == 0) {
            return true;
        }
        if (ordinal2 == 1) {
            return false;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // S0.C
    public final Q0.N c(Q0.O o3, Q0.L l10, long j10) {
        b0 L10 = l10.L(j10);
        return o3.Q(L10.f12597a, L10.f12598b, kotlin.collections.t.f50853a, new C0482z(L10, 4));
    }

    @Override // R0.e
    public final AbstractC5192a z() {
        Pair pair = new Pair(AbstractC0701g.f12615a, this);
        R0.g gVar = (R0.g) pair.getFirst();
        R0.h hVar = new R0.h(gVar);
        R0.g gVar2 = (R0.g) pair.getFirst();
        Object second = pair.getSecond();
        if (gVar2 != gVar) {
            P0.a.b("Check failed.");
        }
        ((H0) hVar.f13079b).setValue(second);
        return hVar;
    }
}
