package A;

import A0.C0076u;
import B.AbstractC0130d;
import B.AbstractC0138h;
import B.P0;
import B.Q0;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3500o;
import h0.O0;

/* loaded from: classes3.dex */
public abstract class m0 {
    static {
        AbstractC0130d.i(BitmapDescriptorFactory.HUE_RED, null, 7);
    }

    public static final O0 a(long j10, P0 p02, InterfaceC3500o interfaceC3500o, int i10) {
        C3507s c3507s = (C3507s) interfaceC3500o;
        boolean f6 = c3507s.f(C0076u.f(j10));
        Object K5 = c3507s.K();
        if (f6 || K5 == C3498n.f45850a) {
            K5 = (Q0) Q.f65a.invoke(C0076u.f(j10));
            c3507s.g0(K5);
        }
        return AbstractC0138h.b(new C0076u(j10), (Q0) K5, p02, null, "ColorAnimation", c3507s, (i10 << 3) & 896, 8);
    }
}
