package D;

import B.C0157q0;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3500o;

/* loaded from: classes3.dex */
public abstract class n0 {

    /* renamed from: a, reason: collision with root package name */
    public static final h0.C f2971a = new h0.C(new C0157q0(25));

    public static final C0240m a(InterfaceC3500o interfaceC3500o) {
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.W(282942128);
        C0241n c0241n = (C0241n) c3507s.j(f2971a);
        if (c0241n == null) {
            c3507s.p(false);
            return null;
        }
        boolean f6 = c3507s.f(c0241n);
        Object K5 = c3507s.K();
        if (f6 || K5 == C3498n.f45850a) {
            C0240m c0240m = new C0240m(c0241n.f2967a, c0241n.f2968b, c0241n.f2969c, c0241n.f2970d);
            c3507s.g0(c0240m);
            K5 = c0240m;
        }
        C0240m c0240m2 = (C0240m) K5;
        c3507s.p(false);
        return c0240m2;
    }
}
