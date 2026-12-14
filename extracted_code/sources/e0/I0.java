package e0;

import A.C0038g;
import A.C0041j;
import A.C0053w;
import B.AbstractC0130d;
import B.AbstractC0138h;
import B.C0128c;
import B.C0149m0;
import B.InterfaceC0148m;
import B.InterfaceC0171y;
import F.EnumC0338i0;
import M0.C0596o;
import T0.AbstractC0931u0;
import V3.C0989t;
import a1.AbstractC1115o;
import androidx.compose.ui.input.pointer.SuspendPointerInputElement;
import com.google.android.recaptcha.internal.I7;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import com.talabat.R;
import f0.C3244l;
import f0.C3245m;
import h0.C3497m0;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3500o;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.chromium.net.impl.JavaUploadDataSinkBase;
import p0.C4557b;
import q0.AbstractC4628k;
import q1.InterfaceC4633e;
import t0.C4834o;
import t0.InterfaceC4837r;
import z0.C5367e;

/* loaded from: classes3.dex */
public abstract class I0 {

    /* renamed from: a, reason: collision with root package name */
    public static final float f43244a = 48;

    /* renamed from: b, reason: collision with root package name */
    public static final float f43245b = 24;

    /* renamed from: c, reason: collision with root package name */
    public static final long f43246c = A0.M.h(0.5f, BitmapDescriptorFactory.HUE_RED);

    /* JADX WARN: Removed duplicated region for block: B:100:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0185 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01ce A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void a(kotlin.jvm.functions.Function0 r29, t0.InterfaceC4837r r30, e0.t1 r31, float r32, A0.Q r33, long r34, long r36, float r38, long r39, kotlin.jvm.functions.Function2 r41, kotlin.jvm.functions.Function2 r42, e0.J0 r43, p0.C4557b r44, h0.InterfaceC3500o r45, int r46) {
        /*
            Method dump skipped, instructions count: 661
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: e0.I0.a(kotlin.jvm.functions.Function0, t0.r, e0.t1, float, A0.Q, long, long, float, long, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, e0.J0, p0.b, h0.o, int):void");
    }

    public static final void b(C0128c c0128c, dl.G g8, Function0 function0, Function1 function1, InterfaceC4837r interfaceC4837r, t1 t1Var, float f6, A0.Q q5, long j10, long j11, float f10, Function2 function2, Function2 function22, C4557b c4557b, InterfaceC3500o interfaceC3500o, int i10) {
        C3507s c3507s;
        C3507s c3507s2 = (C3507s) interfaceC3500o;
        c3507s2.X(-1676960531);
        int i11 = i10 | (c3507s2.h(c0128c) ? 32 : 16) | (c3507s2.h(g8) ? 256 : 128) | (c3507s2.h(function0) ? 2048 : 1024);
        boolean h6 = c3507s2.h(function1);
        int i12 = JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE;
        int i13 = i11 | (h6 ? 16384 : 8192) | (c3507s2.f(interfaceC4837r) ? 131072 : 65536) | (c3507s2.f(t1Var) ? 1048576 : 524288) | (c3507s2.c(f6) ? 8388608 : 4194304) | (c3507s2.f(q5) ? 67108864 : 33554432) | (c3507s2.e(j10) ? 536870912 : 268435456);
        int i14 = (c3507s2.e(j11) ? 4 : 2) | (c3507s2.c(f10) ? 32 : 16) | (c3507s2.h(function2) ? 256 : 128) | (c3507s2.h(function22) ? 2048 : 1024);
        if (c3507s2.h(c4557b)) {
            i12 = 16384;
        }
        int i15 = i14 | i12;
        if ((i13 & 306783379) == 306783378 && (i15 & 9363) == 9362 && c3507s2.z()) {
            c3507s2.Q();
            c3507s = c3507s2;
        } else {
            c3507s2.S();
            if ((i10 & 1) != 0 && !c3507s2.x()) {
                c3507s2.Q();
            }
            c3507s2.q();
            String A9 = im.c.A(c3507s2, R.string.m3c_bottom_sheet_pane_title);
            InterfaceC4837r d7 = androidx.compose.foundation.layout.c.m(androidx.compose.foundation.layout.a.f20739a.a(interfaceC4837r), BitmapDescriptorFactory.HUE_RED, f6, 1).d(androidx.compose.foundation.layout.c.f20740a);
            int i16 = (i13 & 3670016) ^ 1572864;
            boolean z5 = (i16 > 1048576 && c3507s2.f(t1Var)) || (i13 & 1572864) == 1048576;
            Object K5 = c3507s2.K();
            boolean z6 = z5;
            Object obj = C3498n.f45850a;
            if (z6 || K5 == obj) {
                EnumC0338i0 enumC0338i0 = EnumC0338i0.f4684a;
                float f11 = s1.f43747a;
                K5 = new q1(t1Var, function1);
                c3507s2.g0(K5);
            }
            InterfaceC4837r a2 = androidx.compose.ui.input.nestedscroll.a.a(d7, (L0.a) K5, null);
            C3245m c3245m = t1Var.f43756b;
            C3245m c3245m2 = t1Var.f43756b;
            EnumC0338i0 enumC0338i02 = EnumC0338i0.f4684a;
            boolean z10 = (i16 > 1048576 && c3507s2.f(t1Var)) || (i13 & 1572864) == 1048576;
            Object K9 = c3507s2.K();
            if (z10 || K9 == obj) {
                K9 = new C0041j(6, t1Var);
                c3507s2.g0(K9);
            }
            InterfaceC4837r c2 = androidx.compose.material3.internal.d.c(a2, c3245m, (Function2) K9);
            C3244l c3244l = c3245m2.f44363f;
            boolean c4 = t1Var.c();
            boolean z11 = ((h0.H0) c3245m2.f44369l).getValue() != null;
            boolean z12 = (i13 & 57344) == 16384;
            Object K10 = c3507s2.K();
            if (z12 || K10 == obj) {
                K10 = new D0(function1, null);
                c3507s2.g0(K10);
            }
            InterfaceC4837r a10 = F.L.a(c2, c3244l, enumC0338i02, c4, z11, (Kj.n) K10, false, 168);
            boolean f12 = c3507s2.f(A9);
            Object K11 = c3507s2.K();
            if (f12 || K11 == obj) {
                K11 = new C0989t(A9, 4);
                c3507s2.g0(K11);
            }
            InterfaceC4837r a11 = AbstractC1115o.a(a10, false, (Function1) K11);
            boolean z13 = ((i13 & 112) == 32 || c3507s2.h(c0128c)) | ((i16 > 1048576 && c3507s2.f(t1Var)) || (i13 & 1572864) == 1048576);
            Object K12 = c3507s2.K();
            if (z13 || K12 == obj) {
                K12 = new C0038g(23, t1Var, c0128c);
                c3507s2.g0(K12);
            }
            int i17 = i13 >> 21;
            int i18 = i15 << 9;
            c3507s = c3507s2;
            x1.a(androidx.compose.ui.graphics.a.a(a11, (Function1) K12), q5, j10, j11, f10, BitmapDescriptorFactory.HUE_RED, null, p0.h.d(-692668920, new E0(function22, c0128c, function2, t1Var, function0, g8, c4557b), c3507s2), c3507s, (i17 & 896) | (i17 & 112) | 12582912 | (i18 & 7168) | (i18 & 57344), 96);
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new F0(c0128c, g8, function0, function1, interfaceC4837r, t1Var, f6, q5, j10, j11, f10, function2, function22, c4557b, i10);
        }
    }

    public static final void c(long j10, Function0 function0, boolean z5, InterfaceC3500o interfaceC3500o, int i10) {
        int i11;
        boolean z6;
        InterfaceC4837r interfaceC4837r;
        P.i0 i0Var;
        Object obj;
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(951870469);
        if ((i10 & 6) == 0) {
            i11 = (c3507s.e(j10) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c3507s.h(function0) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= c3507s.g(z5) ? 256 : 128;
        }
        if ((i11 & 147) == 146 && c3507s.z()) {
            c3507s.Q();
        } else if (j10 != 16) {
            float f6 = z5 ? 1.0f : 0.0f;
            InterfaceC0148m p02 = new B.P0(0, (InterfaceC0171y) null, 7);
            C0149m0 c0149m0 = AbstractC0138h.f1190a;
            Object obj2 = C3498n.f45850a;
            if (p02 == c0149m0) {
                c3507s.W(1144108831);
                boolean c2 = c3507s.c(0.01f);
                Object K5 = c3507s.K();
                Object obj3 = K5;
                if (c2 || K5 == obj2) {
                    Object i12 = AbstractC0130d.i(BitmapDescriptorFactory.HUE_RED, Float.valueOf(0.01f), 3);
                    c3507s.g0(i12);
                    obj3 = i12;
                }
                p02 = (C0149m0) obj3;
                c3507s.p(false);
            } else {
                c3507s.W(1144218757);
                c3507s.p(false);
            }
            h0.O0 b7 = AbstractC0138h.b(Float.valueOf(f6), AbstractC0130d.f1155j, p02, Float.valueOf(0.01f), "FloatAnimation", c3507s, 0, 0);
            String A9 = im.c.A(c3507s, R.string.close_sheet);
            c3507s.W(-1785653838);
            if (z5) {
                int i13 = i11 & 112;
                boolean z10 = i13 == 32;
                Object K9 = c3507s.K();
                int i14 = 6;
                if (z10 || K9 == obj2) {
                    i0Var = null;
                    Object v10 = new com.shakebugs.shake.internal.V((Object) function0, (Continuation) (false ? 1 : 0), i14);
                    c3507s.g0(v10);
                    obj = v10;
                } else {
                    i0Var = null;
                    obj = K9;
                }
                C0596o c0596o = M0.J.f9948a;
                SuspendPointerInputElement suspendPointerInputElement = new SuspendPointerInputElement(function0, i0Var, new M0.I((Function2) obj), 6);
                boolean f10 = (i13 == 32) | c3507s.f(A9);
                Object K10 = c3507s.K();
                Object obj4 = K10;
                if (f10 || K10 == obj2) {
                    Object c0038g = new C0038g(24, A9, function0);
                    c3507s.g0(c0038g);
                    obj4 = c0038g;
                }
                z6 = true;
                interfaceC4837r = AbstractC1115o.a(suspendPointerInputElement, true, (Function1) obj4);
            } else {
                z6 = true;
                interfaceC4837r = C4834o.f54997a;
            }
            c3507s.p(false);
            InterfaceC4837r d7 = androidx.compose.foundation.layout.c.f20741b.d(interfaceC4837r);
            boolean f11 = c3507s.f(b7) | ((i11 & 14) == 4 ? z6 : false);
            Object K11 = c3507s.K();
            Object obj5 = K11;
            if (f11 || K11 == obj2) {
                Object c0053w = new C0053w(j10, b7);
                c3507s.g0(c0053w);
                obj5 = c0053w;
            }
            za.i.a(d7, (Function1) obj5, c3507s, 0);
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new G0(j10, function0, z5, i10);
        }
    }

    public static final float d(A0.N n, float f6) {
        float d7 = C5367e.d(n.m);
        if (Float.isNaN(d7) || d7 == BitmapDescriptorFactory.HUE_RED) {
            return 1.0f;
        }
        return 1.0f - (q1.s.g(BitmapDescriptorFactory.HUE_RED, Math.min(n.n.getDensity() * f43244a, d7), f6) / d7);
    }

    public static final float e(A0.N n, float f6) {
        float b7 = C5367e.b(n.m);
        if (Float.isNaN(b7) || b7 == BitmapDescriptorFactory.HUE_RED) {
            return 1.0f;
        }
        return 1.0f - (q1.s.g(BitmapDescriptorFactory.HUE_RED, Math.min(n.n.getDensity() * f43245b, b7), f6) / b7);
    }

    public static final t1 f(boolean z5, InterfaceC3500o interfaceC3500o, int i10, int i11) {
        boolean z6 = true;
        if ((i11 & 1) != 0) {
            z5 = false;
        }
        H0 h02 = H0.f43235c;
        int i12 = (i10 & 14) | 384;
        float f6 = s1.f43747a;
        C3507s c3507s = (C3507s) interfaceC3500o;
        InterfaceC4633e interfaceC4633e = (InterfaceC4633e) c3507s.j(AbstractC0931u0.f15469h);
        Object[] objArr = {Boolean.valueOf(z5), h02, Boolean.FALSE};
        I7 i72 = new I7(Q.f43421r, new W3.m(z5, interfaceC4633e, h02));
        if ((((i12 & 14) ^ 6) <= 4 || !c3507s.g(z5)) && (i12 & 6) != 4) {
            z6 = false;
        }
        boolean f10 = c3507s.f(interfaceC4633e) | z6 | c3507s.f(h02) | c3507s.g(false);
        Object K5 = c3507s.K();
        if (f10 || K5 == C3498n.f45850a) {
            K5 = new r1(z5, interfaceC4633e, u1.f43764a, h02);
            c3507s.g0(K5);
        }
        return (t1) AbstractC4628k.e(objArr, i72, (Function0) K5, c3507s, 0, 4);
    }
}
