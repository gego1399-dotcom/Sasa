package A;

import B.C0167w;
import T0.AbstractC0931u0;
import android.view.ViewConfiguration;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3500o;
import q1.InterfaceC4633e;

/* loaded from: classes3.dex */
public abstract class t0 {

    /* renamed from: a, reason: collision with root package name */
    public static final float f201a = ViewConfiguration.getScrollFriction();

    public static final C0167w a(InterfaceC3500o interfaceC3500o) {
        C3507s c3507s = (C3507s) interfaceC3500o;
        InterfaceC4633e interfaceC4633e = (InterfaceC4633e) c3507s.j(AbstractC0931u0.f15469h);
        boolean c2 = c3507s.c(interfaceC4633e.getDensity());
        Object K5 = c3507s.K();
        if (c2 || K5 == C3498n.f45850a) {
            K5 = new C0167w(new s0(interfaceC4633e));
            c3507s.g0(K5);
        }
        return (C0167w) K5;
    }
}
