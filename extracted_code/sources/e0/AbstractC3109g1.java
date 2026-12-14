package e0;

import A0.C0076u;
import d0.AbstractC2825j;
import d0.C2819d;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3475b0;
import h0.InterfaceC3500o;

/* renamed from: e0.g1, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC3109g1 {

    /* renamed from: a, reason: collision with root package name */
    public static final h0.P0 f43598a = new h0.P0(O.f43376k);

    /* renamed from: b, reason: collision with root package name */
    public static final h0.C f43599b = new h0.C(O.f43375j);

    /* renamed from: c, reason: collision with root package name */
    public static final androidx.compose.material3.c f43600c;

    /* renamed from: d, reason: collision with root package name */
    public static final androidx.compose.material3.c f43601d;

    static {
        long j10 = C0076u.f326h;
        f43600c = new androidx.compose.material3.c(true, Float.NaN, j10);
        f43601d = new androidx.compose.material3.c(false, Float.NaN, j10);
    }

    public static final D.X a(boolean z5, float f6, InterfaceC3500o interfaceC3500o, int i10, int i11) {
        D.X cVar;
        boolean z6 = true;
        if ((i11 & 1) != 0) {
            z5 = true;
        }
        if ((i11 & 2) != 0) {
            f6 = Float.NaN;
        }
        long j10 = C0076u.f326h;
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.W(-1280632857);
        if (((Boolean) c3507s.j(f43598a)).booleanValue()) {
            B.P0 p02 = AbstractC2825j.f41572a;
            InterfaceC3475b0 l10 = androidx.compose.runtime.d.l(new C0076u(j10), c3507s);
            boolean z10 = (((i10 & 14) ^ 6) > 4 && c3507s.g(z5)) || (i10 & 6) == 4;
            if ((((i10 & 112) ^ 48) <= 32 || !c3507s.c(f6)) && (i10 & 48) != 32) {
                z6 = false;
            }
            boolean z11 = z10 | z6;
            Object K5 = c3507s.K();
            if (z11 || K5 == C3498n.f45850a) {
                K5 = new C2819d(z5, f6, l10);
                c3507s.g0(K5);
            }
            cVar = (C2819d) K5;
        } else if (q1.i.a(f6, Float.NaN) && C0076u.c(j10, j10)) {
            cVar = z5 ? f43600c : f43601d;
        } else {
            cVar = new androidx.compose.material3.c(z5, f6, j10);
        }
        c3507s.p(false);
        return cVar;
    }
}
