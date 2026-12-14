package e0;

import V3.C0989t;
import a1.AbstractC1115o;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import com.talabat.R;
import g0.AbstractC3340o;
import h0.C3497m0;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3500o;
import kotlin.jvm.functions.Function1;
import t0.C4834o;
import t0.InterfaceC4837r;

/* renamed from: e0.u, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3140u {

    /* renamed from: a, reason: collision with root package name */
    public static final C3140u f43757a = new C3140u();

    /* renamed from: b, reason: collision with root package name */
    public static final float f43758b;

    static {
        float f6 = AbstractC3340o.f44976a;
        float f10 = AbstractC3340o.f44978c;
        f43758b = 640;
    }

    public final void a(InterfaceC4837r interfaceC4837r, float f6, float f10, A0.Q q5, long j10, InterfaceC3500o interfaceC3500o, int i10) {
        float f11;
        float f12;
        InterfaceC4837r interfaceC4837r2;
        A0.Q q10;
        long j11;
        C3507s c3507s;
        float f13;
        float f14;
        InterfaceC4837r interfaceC4837r3;
        A0.Q q11;
        long j12;
        C3507s c3507s2 = (C3507s) interfaceC3500o;
        c3507s2.X(-1364277227);
        if (((i10 | 9654) & 9363) == 9362 && c3507s2.z()) {
            c3507s2.Q();
            interfaceC4837r3 = interfaceC4837r;
            f13 = f6;
            f14 = f10;
            q11 = q5;
            j12 = j10;
            c3507s = c3507s2;
        } else {
            c3507s2.S();
            if ((i10 & 1) == 0 || c3507s2.x()) {
                f11 = AbstractC3340o.f44977b;
                f12 = AbstractC3340o.f44976a;
                O.a aVar = ((o1) c3507s2.j(p1.f43722a)).f43718e;
                long d7 = P.d(c3507s2, 19);
                interfaceC4837r2 = C4834o.f54997a;
                q10 = aVar;
                j11 = d7;
            } else {
                c3507s2.Q();
                interfaceC4837r2 = interfaceC4837r;
                f11 = f6;
                f12 = f10;
                q10 = q5;
                j11 = j10;
            }
            c3507s2.q();
            String A9 = im.c.A(c3507s2, R.string.m3c_bottom_sheet_drag_handle_description);
            InterfaceC4837r g8 = androidx.compose.foundation.layout.b.g(interfaceC4837r2, BitmapDescriptorFactory.HUE_RED, s1.f43747a, 1);
            boolean f15 = c3507s2.f(A9);
            Object K5 = c3507s2.K();
            if (f15 || K5 == C3498n.f45850a) {
                K5 = new C0989t(A9, 2);
                c3507s2.g0(K5);
            }
            c3507s = c3507s2;
            x1.a(AbstractC1115o.a(g8, false, (Function1) K5), q10, j11, 0L, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, null, p0.h.d(-1039573072, new C3136s(f11, f12), c3507s2), c3507s, 12582912, 120);
            f13 = f11;
            f14 = f12;
            interfaceC4837r3 = interfaceC4837r2;
            q11 = q10;
            j12 = j11;
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new C3138t(this, interfaceC4837r3, f13, f14, q11, j12, i10);
        }
    }
}
