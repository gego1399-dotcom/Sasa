package P;

import F.C0347n;
import F.EnumC0338i0;
import T0.AbstractC0931u0;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import h0.C3498n;
import h0.C3507s;
import h0.H0;
import h0.InterfaceC3475b0;
import h0.InterfaceC3500o;
import kotlin.jvm.functions.Function1;
import t0.InterfaceC4837r;

/* loaded from: classes3.dex */
public final class v0 implements Kj.n {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w0 f11970a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f11971b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ G.j f11972c;

    public v0(w0 w0Var, boolean z5, G.j jVar) {
        this.f11970a = w0Var;
        this.f11971b = z5;
        this.f11972c = jVar;
    }

    @Override // Kj.n
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ((Number) obj3).intValue();
        w0 w0Var = this.f11970a;
        InterfaceC3475b0 interfaceC3475b0 = w0Var.f11982f;
        C3507s c3507s = (C3507s) ((InterfaceC3500o) obj2);
        c3507s.W(805428266);
        boolean z5 = ((EnumC0338i0) ((H0) interfaceC3475b0).getValue()) == EnumC0338i0.f4684a || !(c3507s.j(AbstractC0931u0.n) == q1.t.f54260b);
        boolean f6 = c3507s.f(w0Var);
        Object K5 = c3507s.K();
        h0.W w6 = C3498n.f45850a;
        if (f6 || K5 == w6) {
            K5 = new B9.e(20, w0Var);
            c3507s.g0(K5);
        }
        InterfaceC3475b0 l10 = androidx.compose.runtime.d.l((Function1) K5, c3507s);
        Object K9 = c3507s.K();
        if (K9 == w6) {
            C0347n c0347n = new C0347n(new F.J(l10, 1));
            c3507s.g0(c0347n);
            K9 = c0347n;
        }
        F.z0 z0Var = (F.z0) K9;
        boolean f10 = c3507s.f(z0Var) | c3507s.f(w0Var);
        Object K10 = c3507s.K();
        if (f10 || K10 == w6) {
            K10 = new u0(z0Var, w0Var);
            c3507s.g0(K10);
        }
        InterfaceC4837r b7 = androidx.compose.foundation.gestures.a.b((u0) K10, (EnumC0338i0) ((H0) interfaceC3475b0).getValue(), this.f11971b && w0Var.f11978b.e() != BitmapDescriptorFactory.HUE_RED, z5, this.f11972c);
        c3507s.p(false);
        return b7;
    }
}
