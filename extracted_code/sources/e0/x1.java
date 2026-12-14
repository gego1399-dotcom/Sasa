package e0;

import A0.C0076u;
import D.C0248v;
import androidx.compose.foundation.BorderModifierNodeElement;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import h0.C3474b;
import h0.C3507s;
import h0.InterfaceC3500o;
import oi.C4529e;
import p0.C4557b;
import q1.AbstractC4629a;
import t0.C4834o;
import t0.InterfaceC4837r;

/* loaded from: classes3.dex */
public abstract class x1 {

    /* renamed from: a, reason: collision with root package name */
    public static final h0.C f43802a = new h0.C(O.m);

    public static final void a(InterfaceC4837r interfaceC4837r, A0.Q q5, long j10, long j11, float f6, float f10, C0248v c0248v, C4557b c4557b, InterfaceC3500o interfaceC3500o, int i10, int i11) {
        if ((i11 & 2) != 0) {
            q5 = A0.M.f243a;
        }
        if ((i11 & 8) != 0) {
            j11 = P.b(j10, interfaceC3500o);
        }
        if ((i11 & 16) != 0) {
            f6 = 0;
        }
        if ((i11 & 32) != 0) {
            f10 = 0;
        }
        if ((i11 & 64) != 0) {
            c0248v = null;
        }
        C3507s c3507s = (C3507s) interfaceC3500o;
        h0.C c2 = f43802a;
        float f11 = ((q1.i) c3507s.j(c2)).f54249a + f6;
        C3474b.b(new C4529e[]{W.f43478a.a(new C0076u(j11)), c2.a(new q1.i(f11))}, p0.h.d(-70914509, new v1(interfaceC4837r, q5, j10, f11, c0248v, f10, c4557b), c3507s), c3507s, 56);
    }

    public static final InterfaceC4837r b(InterfaceC4837r interfaceC4837r, A0.Q q5, long j10, C0248v c0248v, float f6) {
        A0.Q q10;
        InterfaceC4837r interfaceC4837r2;
        InterfaceC4837r interfaceC4837r3 = C4834o.f54997a;
        if (f6 > BitmapDescriptorFactory.HUE_RED) {
            q10 = q5;
            interfaceC4837r2 = androidx.compose.ui.graphics.a.b(interfaceC4837r3, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, f6, q10, 124895);
        } else {
            q10 = q5;
            interfaceC4837r2 = interfaceC4837r3;
        }
        InterfaceC4837r d7 = interfaceC4837r.d(interfaceC4837r2);
        if (c0248v != null) {
            interfaceC4837r3 = new BorderModifierNodeElement(c0248v.f3014a, c0248v.f3015b, q10);
        }
        return AbstractC4629a.b(androidx.compose.foundation.a.a(d7.d(interfaceC4837r3), j10, q10), q10);
    }

    public static final long c(long j10, float f6, InterfaceC3500o interfaceC3500o) {
        C3507s c3507s = (C3507s) interfaceC3500o;
        N n = (N) c3507s.j(P.f43390a);
        boolean booleanValue = ((Boolean) c3507s.j(P.f43391b)).booleanValue();
        long j11 = n.f43354p;
        return (C0076u.c(j10, j11) && booleanValue) ? q1.i.a(f6, (float) 0) ? j11 : A0.M.k(C0076u.b(((((float) Math.log(f6 + 1)) * 4.5f) + 2.0f) / 100.0f, n.f43358t), j11) : j10;
    }
}
