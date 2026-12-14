package B;

import h0.C3474b;
import h0.C3497m0;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3475b0;
import h0.InterfaceC3500o;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final class K {

    /* renamed from: a, reason: collision with root package name */
    public final j0.e f1030a = new j0.e(new G[16]);

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC3475b0 f1031b = androidx.compose.runtime.d.j(Boolean.FALSE);

    /* renamed from: c, reason: collision with root package name */
    public long f1032c = Long.MIN_VALUE;

    /* renamed from: d, reason: collision with root package name */
    public final InterfaceC3475b0 f1033d = androidx.compose.runtime.d.j(Boolean.TRUE);

    public final void a(InterfaceC3500o interfaceC3500o, int i10) {
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-318043801);
        int i11 = (c3507s.h(this) ? 4 : 2) | i10;
        if (c3507s.N(i11 & 1, (i11 & 3) != 2)) {
            Object K5 = c3507s.K();
            Continuation continuation = null;
            h0.W w6 = C3498n.f45850a;
            if (K5 == w6) {
                K5 = androidx.compose.runtime.d.j(null);
                c3507s.g0(K5);
            }
            InterfaceC3475b0 interfaceC3475b0 = (InterfaceC3475b0) K5;
            if (((Boolean) ((h0.H0) this.f1033d).getValue()).booleanValue() || ((Boolean) ((h0.H0) this.f1031b).getValue()).booleanValue()) {
                c3507s.W(-144783432);
                boolean h6 = c3507s.h(this);
                Object K9 = c3507s.K();
                if (h6 || K9 == w6) {
                    K9 = new C0134f(interfaceC3475b0, this, continuation, 1);
                    c3507s.g0(K9);
                }
                C3474b.f(c3507s, this, (Function2) K9);
                c3507s.p(false);
            } else {
                c3507s.W(-143396709);
                c3507s.p(false);
            }
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new F(i10, 0, this);
        }
    }
}
