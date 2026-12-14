package I;

import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3500o;
import kotlin.jvm.internal.Intrinsics;
import t0.C4822c;
import t0.C4827h;

/* loaded from: classes3.dex */
public abstract class r {

    /* renamed from: a, reason: collision with root package name */
    public static final C0475s f6887a = new C0475s(AbstractC0467j.f6827c, C4822c.m);

    public static final C0475s a(InterfaceC0466i interfaceC0466i, C4827h c4827h, InterfaceC3500o interfaceC3500o, int i10) {
        if (Intrinsics.areEqual(interfaceC0466i, AbstractC0467j.f6827c) && Intrinsics.areEqual(c4827h, C4822c.m)) {
            C3507s c3507s = (C3507s) interfaceC3500o;
            c3507s.W(-1446569784);
            c3507s.p(false);
            return f6887a;
        }
        C3507s c3507s2 = (C3507s) interfaceC3500o;
        c3507s2.W(-1446515937);
        boolean z5 = true;
        boolean z6 = (((i10 & 14) ^ 6) > 4 && c3507s2.f(interfaceC0466i)) || (i10 & 6) == 4;
        if ((((i10 & 112) ^ 48) <= 32 || !c3507s2.f(c4827h)) && (i10 & 48) != 32) {
            z5 = false;
        }
        boolean z10 = z6 | z5;
        Object K5 = c3507s2.K();
        if (z10 || K5 == C3498n.f45850a) {
            K5 = new C0475s(interfaceC0466i, c4827h);
            c3507s2.g0(K5);
        }
        C0475s c0475s = (C0475s) K5;
        c3507s2.p(false);
        return c0475s;
    }
}
