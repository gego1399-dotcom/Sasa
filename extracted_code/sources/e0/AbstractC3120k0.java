package e0;

import A.AbstractC0032a;
import B.AbstractC0130d;
import D.C0248v;
import I.AbstractC0467j;
import S0.C0872i;
import S0.C0874j;
import S0.C0876k;
import S0.InterfaceC0877l;
import V3.C0986p;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import h0.C3474b;
import h0.C3497m0;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3475b0;
import h0.InterfaceC3489i0;
import h0.InterfaceC3500o;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.chromium.net.impl.JavaUploadDataSinkBase;
import p0.C4557b;
import t0.AbstractC4820a;
import t0.C4822c;
import t0.C4834o;
import t0.InterfaceC4837r;

/* renamed from: e0.k0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC3120k0 {

    /* renamed from: a, reason: collision with root package name */
    public static final float f43660a;

    /* renamed from: b, reason: collision with root package name */
    public static final float f43661b;

    /* renamed from: c, reason: collision with root package name */
    public static final float f43662c = 12;

    /* renamed from: d, reason: collision with root package name */
    public static final float f43663d = 8;

    /* renamed from: e, reason: collision with root package name */
    public static final float f43664e = 112;

    /* renamed from: f, reason: collision with root package name */
    public static final float f43665f = 280;

    static {
        float f6 = 48;
        f43660a = f6;
        f43661b = f6;
    }

    public static final void a(InterfaceC4837r interfaceC4837r, B.S s6, InterfaceC3475b0 interfaceC3475b0, D.x0 x0Var, A0.Q q5, long j10, float f6, float f10, C0248v c0248v, C4557b c4557b, InterfaceC3500o interfaceC3500o, int i10) {
        C3507s c3507s;
        C3507s c3507s2 = (C3507s) interfaceC3500o;
        c3507s2.X(-151448888);
        int i11 = i10 | (c3507s2.f(interfaceC4837r) ? 4 : 2) | (c3507s2.f(s6) ? 32 : 16) | (c3507s2.f(x0Var) ? 2048 : 1024) | (c3507s2.f(q5) ? 16384 : JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE) | (c3507s2.e(j10) ? 131072 : 65536) | (c3507s2.c(f6) ? 1048576 : 524288) | (c3507s2.c(f10) ? 8388608 : 4194304) | (c3507s2.f(c0248v) ? 67108864 : 33554432) | (c3507s2.h(c4557b) ? 536870912 : 268435456);
        if ((i11 & 306783379) == 306783378 && c3507s2.z()) {
            c3507s2.Q();
            c3507s = c3507s2;
        } else {
            B.I0 d7 = B.N0.d(s6, "DropDownMenu", c3507s2, (((i11 >> 3) & 14) | 48) & 126);
            K k10 = K.f43264h;
            B.Q0 q02 = AbstractC0130d.f1155j;
            B.O0 o02 = d7.f1015a;
            InterfaceC3475b0 interfaceC3475b02 = d7.f1018d;
            boolean booleanValue = ((Boolean) o02.C2()).booleanValue();
            c3507s2.W(2139028452);
            float f11 = booleanValue ? 1.0f : 0.8f;
            c3507s2.p(false);
            Float valueOf = Float.valueOf(f11);
            h0.H0 h02 = (h0.H0) interfaceC3475b02;
            boolean booleanValue2 = ((Boolean) h02.getValue()).booleanValue();
            c3507s2.W(2139028452);
            float f12 = booleanValue2 ? 1.0f : 0.8f;
            c3507s2.p(false);
            B.E0 c2 = B.N0.c(d7, valueOf, Float.valueOf(f12), (B.A) k10.invoke(d7.f(), c3507s2, 0), q02, c3507s2, 0);
            K k11 = K.f43263g;
            boolean booleanValue3 = ((Boolean) d7.f1015a.C2()).booleanValue();
            c3507s2.W(-249413128);
            float f13 = booleanValue3 ? 1.0f : 0.0f;
            c3507s2.p(false);
            Float valueOf2 = Float.valueOf(f13);
            boolean booleanValue4 = ((Boolean) h02.getValue()).booleanValue();
            c3507s2.W(-249413128);
            float f14 = booleanValue4 ? 1.0f : 0.0f;
            c3507s2.p(false);
            boolean z5 = false;
            B.E0 c4 = B.N0.c(d7, valueOf2, Float.valueOf(f14), (B.A) k11.invoke(d7.f(), c3507s2, 0), q02, c3507s2, 0);
            boolean booleanValue5 = ((Boolean) c3507s2.j(T0.H0.f15254a)).booleanValue();
            boolean g8 = c3507s2.g(booleanValue5) | c3507s2.f(c2);
            if ((i11 & 112) == 32) {
                z5 = true;
            }
            boolean f15 = g8 | z5 | c3507s2.f(c4);
            Object K5 = c3507s2.K();
            if (f15 || K5 == C3498n.f45850a) {
                C0986p c0986p = new C0986p(booleanValue5, s6, interfaceC3475b0, c2, c4);
                c3507s2.g0(c0986p);
                K5 = c0986p;
            }
            int i12 = i11 >> 9;
            int i13 = i11 >> 6;
            x1.a(androidx.compose.ui.graphics.a.a(C4834o.f54997a, (Function1) K5), q5, j10, 0L, f6, f10, c0248v, p0.h.d(1573559053, new T0.P(interfaceC4837r, x0Var, c4557b, 4), c3507s2), c3507s2, (i12 & 896) | (i12 & 112) | 12582912 | (57344 & i13) | (458752 & i13) | (i13 & 3670016), 8);
            c3507s = c3507s2;
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new C3089a(interfaceC4837r, s6, interfaceC3475b0, x0Var, q5, j10, f6, f10, c0248v, c4557b, i10);
        }
    }

    public static final void b(C4557b c4557b, Function0 function0, InterfaceC4837r interfaceC4837r, boolean z5, C3114i0 c3114i0, I.b0 b0Var, InterfaceC3500o interfaceC3500o, int i10) {
        int i11;
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-1564716777);
        if ((i10 & 6) == 0) {
            i11 = (c3507s.h(c4557b) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c3507s.h(function0) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= c3507s.f(interfaceC4837r) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c3507s.h(null) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c3507s.h(null) ? 16384 : JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE;
        }
        if ((196608 & i10) == 0) {
            i11 |= c3507s.g(z5) ? 131072 : 65536;
        }
        if ((1572864 & i10) == 0) {
            i11 |= c3507s.f(c3114i0) ? 1048576 : 524288;
        }
        if ((12582912 & i10) == 0) {
            i11 |= c3507s.f(b0Var) ? 8388608 : 4194304;
        }
        if ((100663296 & i10) == 0) {
            i11 |= c3507s.f(null) ? 67108864 : 33554432;
        }
        if ((i11 & 38347923) == 38347922 && c3507s.z()) {
            c3507s.Q();
        } else {
            InterfaceC4837r d7 = androidx.compose.foundation.layout.b.d(androidx.compose.foundation.layout.c.j(androidx.compose.foundation.a.c(interfaceC4837r, null, AbstractC3109g1.a(true, BitmapDescriptorFactory.HUE_RED, c3507s, 6, 6), z5, null, function0, 24).d(androidx.compose.foundation.layout.c.f20740a), f43664e, f43661b, 8), b0Var);
            I.i0 a2 = I.g0.a(AbstractC0467j.f6825a, C4822c.f54981k, c3507s, 48);
            int hashCode = Long.hashCode(c3507s.f45926T);
            InterfaceC3489i0 l10 = c3507s.l();
            InterfaceC4837r c2 = AbstractC4820a.c(c3507s, d7);
            InterfaceC0877l.f14859d0.getClass();
            C0874j c0874j = C0876k.f14845b;
            c3507s.Z();
            if (c3507s.f45925S) {
                c3507s.k(c0874j);
            } else {
                c3507s.j0();
            }
            C3474b.q(c3507s, a2, C0876k.f14849f);
            C3474b.q(c3507s, l10, C0876k.f14848e);
            C0872i c0872i = C0876k.f14850g;
            if (c3507s.f45925S || !Intrinsics.areEqual(c3507s.K(), Integer.valueOf(hashCode))) {
                AbstractC0032a.k(hashCode, c3507s, hashCode, c0872i);
            }
            C3474b.q(c3507s, c2, C0876k.f14847d);
            E1.a(((K1) c3507s.j(L1.f43302a)).m, p0.h.d(1065051884, new C3117j0(c3114i0, z5, c4557b), c3507s), c3507s, 48);
            c3507s.p(true);
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new A.H(c4557b, function0, interfaceC4837r, z5, c3114i0, b0Var, i10);
        }
    }
}
