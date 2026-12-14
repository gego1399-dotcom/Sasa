package e0;

import B.AbstractC0130d;
import B.AbstractC0173z;
import B.C0157q0;
import B.C0163u;
import T0.AbstractC0931u0;
import a1.AbstractC1115o;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import g0.AbstractC3337l;
import h0.C3497m0;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3500o;
import kotlin.jvm.functions.Function1;
import q1.InterfaceC4633e;
import t0.InterfaceC4837r;
import z0.C5367e;

/* renamed from: e0.a1, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC3091a1 {

    /* renamed from: a, reason: collision with root package name */
    public static final float f43516a;

    /* renamed from: b, reason: collision with root package name */
    public static final float f43517b;

    /* renamed from: c, reason: collision with root package name */
    public static final C0163u f43518c;

    static {
        float f6 = 10;
        f43516a = f6;
        androidx.compose.foundation.layout.b.g(AbstractC1115o.a(androidx.compose.ui.layout.a.b(K.f43265i), true, C3107g.f43594k), BitmapDescriptorFactory.HUE_RED, f6, 1);
        f43517b = AbstractC3337l.f44968b - (AbstractC3337l.f44967a * 2);
        new C0163u(0.2f, BitmapDescriptorFactory.HUE_RED, 0.8f, 1.0f);
        new C0163u(0.4f, BitmapDescriptorFactory.HUE_RED, 1.0f, 1.0f);
        new C0163u(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, 0.65f, 1.0f);
        new C0163u(0.1f, BitmapDescriptorFactory.HUE_RED, 0.45f, 1.0f);
        f43518c = new C0163u(0.4f, BitmapDescriptorFactory.HUE_RED, 0.2f, 1.0f);
    }

    public static final void a(InterfaceC4837r interfaceC4837r, long j10, float f6, long j11, int i10, InterfaceC3500o interfaceC3500o, int i11) {
        float f10;
        int i12;
        C3507s c3507s;
        InterfaceC4837r interfaceC4837r2;
        float f11;
        int i13;
        C3507s c3507s2 = (C3507s) interfaceC3500o;
        c3507s2.X(-115871647);
        int i14 = i11 | (c3507s2.e(j10) ? 32 : 16) | 384 | (c3507s2.e(j11) ? 2048 : 1024) | 24576;
        if ((i14 & 9363) == 9362 && c3507s2.z()) {
            c3507s2.Q();
            f11 = f6;
            i13 = i10;
            c3507s = c3507s2;
        } else {
            c3507s2.S();
            if ((i11 & 1) == 0 || c3507s2.x()) {
                f10 = W0.f43479a;
                i12 = W0.f43480b;
            } else {
                c3507s2.Q();
                f10 = f6;
                i12 = i10;
            }
            c3507s2.q();
            C0.h hVar = new C0.h(((InterfaceC4633e) c3507s2.j(AbstractC0931u0.f15469h)).i0(f10), BitmapDescriptorFactory.HUE_RED, i12, 0, 26);
            int i15 = i12;
            B.K h6 = AbstractC0130d.h(c3507s2, 1);
            B.Q0 q02 = AbstractC0130d.f1156k;
            A0.x xVar = AbstractC0173z.f1322d;
            B.G d7 = AbstractC0130d.d(h6, 0, 5, q02, AbstractC0130d.g(AbstractC0130d.j(6660, 0, xVar, 2)), null, c3507s2, 33208, 16);
            float f12 = f10;
            B.G c2 = AbstractC0130d.c(h6, 286.0f, AbstractC0130d.g(AbstractC0130d.j(1332, 0, xVar, 2)), c3507s2, 4536, 8);
            C3107g c3107g = C3107g.f43592i;
            B.P p10 = new B.P();
            c3107g.invoke(p10);
            B.G c4 = AbstractC0130d.c(h6, 290.0f, AbstractC0130d.g(new B.Q(p10)), c3507s2, 4536, 8);
            C3107g c3107g2 = C3107g.f43593j;
            B.P p11 = new B.P();
            c3107g2.invoke(p11);
            B.G c10 = AbstractC0130d.c(h6, 290.0f, AbstractC0130d.g(new B.Q(p11)), c3507s2, 4536, 8);
            InterfaceC4837r g8 = androidx.compose.foundation.layout.c.g(AbstractC1115o.a(interfaceC4837r, true, new C0157q0(26)), f43517b);
            boolean h10 = ((((i14 & 112) ^ 48) > 32 && c3507s2.e(j10)) || (i14 & 48) == 32) | c3507s2.h(hVar) | ((((i14 & 7168) ^ 3072) > 2048 && c3507s2.e(j11)) || (i14 & 3072) == 2048) | c3507s2.f(d7) | c3507s2.f(c4) | c3507s2.f(c10) | c3507s2.f(c2);
            Object K5 = c3507s2.K();
            if (h10 || K5 == C3498n.f45850a) {
                c3507s = c3507s2;
                interfaceC4837r2 = g8;
                X0 x02 = new X0(j11, hVar, d7, c4, c10, c2, f12, j10);
                c3507s.g0(x02);
                K5 = x02;
            } else {
                c3507s = c3507s2;
                interfaceC4837r2 = g8;
            }
            za.i.a(interfaceC4837r2, (Function1) K5, c3507s, 0);
            f11 = f12;
            i13 = i15;
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new Y0(interfaceC4837r, j10, f11, j11, i13, i11);
        }
    }

    public static final void b(C0.d dVar, float f6, float f10, long j10, C0.h hVar) {
        float f11 = 2;
        float f12 = hVar.f2207a / f11;
        float d7 = C5367e.d(dVar.d()) - (f11 * f12);
        dVar.R(j10, f6, f10, q1.j.c(f12, f12), q1.s.a(d7, d7), hVar);
    }
}
