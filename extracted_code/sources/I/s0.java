package I;

import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3500o;
import java.util.WeakHashMap;

/* loaded from: classes3.dex */
public final class s0 implements Kj.n {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6892a;

    public /* synthetic */ s0(int i10) {
        this.f6892a = i10;
    }

    @Override // Kj.n
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i10 = this.f6892a;
        h0.W w6 = C3498n.f45850a;
        switch (i10) {
            case 0:
                ((Number) obj3).intValue();
                C3507s c3507s = (C3507s) ((InterfaceC3500o) obj2);
                c3507s.W(359872873);
                WeakHashMap weakHashMap = q0.f6868v;
                q0 e10 = C0460c.e(c3507s);
                boolean f6 = c3507s.f(e10);
                Object K5 = c3507s.K();
                if (f6 || K5 == w6) {
                    K5 = new S(e10.f6871c);
                    c3507s.g0(K5);
                }
                S s6 = (S) K5;
                c3507s.p(false);
                return s6;
            case 1:
                ((Number) obj3).intValue();
                C3507s c3507s2 = (C3507s) ((InterfaceC3500o) obj2);
                c3507s2.W(359872873);
                WeakHashMap weakHashMap2 = q0.f6868v;
                q0 e11 = C0460c.e(c3507s2);
                boolean f10 = c3507s2.f(e11);
                Object K9 = c3507s2.K();
                if (f10 || K9 == w6) {
                    K9 = new S(e11.f6879k);
                    c3507s2.g0(K9);
                }
                S s10 = (S) K9;
                c3507s2.p(false);
                return s10;
            default:
                ((Number) obj3).intValue();
                C3507s c3507s3 = (C3507s) ((InterfaceC3500o) obj2);
                c3507s3.W(359872873);
                WeakHashMap weakHashMap3 = q0.f6868v;
                q0 e12 = C0460c.e(c3507s3);
                boolean f11 = c3507s3.f(e12);
                Object K10 = c3507s3.K();
                if (f11 || K10 == w6) {
                    K10 = new S(e12.f6874f);
                    c3507s3.g0(K10);
                }
                S s11 = (S) K10;
                c3507s3.p(false);
                return s11;
        }
    }
}
