package I;

import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3500o;
import kotlin.jvm.internal.Intrinsics;
import t0.C4822c;
import t0.C4828i;

/* loaded from: classes3.dex */
public abstract class g0 {

    /* renamed from: a, reason: collision with root package name */
    public static final i0 f6813a = new i0(AbstractC0467j.f6825a, C4822c.f54980j);

    public static final i0 a(InterfaceC0464g interfaceC0464g, C4828i c4828i, InterfaceC3500o interfaceC3500o, int i10) {
        if (Intrinsics.areEqual(interfaceC0464g, AbstractC0467j.f6825a) && Intrinsics.areEqual(c4828i, C4822c.f54980j)) {
            C3507s c3507s = (C3507s) interfaceC3500o;
            c3507s.W(-1073795767);
            c3507s.p(false);
            return f6813a;
        }
        C3507s c3507s2 = (C3507s) interfaceC3500o;
        c3507s2.W(-1073744896);
        boolean z5 = true;
        boolean z6 = (((i10 & 14) ^ 6) > 4 && c3507s2.f(interfaceC0464g)) || (i10 & 6) == 4;
        if ((((i10 & 112) ^ 48) <= 32 || !c3507s2.f(c4828i)) && (i10 & 48) != 32) {
            z5 = false;
        }
        boolean z10 = z6 | z5;
        Object K5 = c3507s2.K();
        if (z10 || K5 == C3498n.f45850a) {
            K5 = new i0(interfaceC0464g, c4828i);
            c3507s2.g0(K5);
        }
        i0 i0Var = (i0) K5;
        c3507s2.p(false);
        return i0Var;
    }
}
