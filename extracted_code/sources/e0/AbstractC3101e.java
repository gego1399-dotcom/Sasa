package e0;

import D.C0248v;
import T0.AbstractC0931u0;
import g0.AbstractC3334i;
import h0.C3497m0;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3475b0;
import h0.InterfaceC3500o;
import kotlin.jvm.functions.Function0;
import p0.C4557b;
import q1.InterfaceC4633e;
import t0.C4834o;
import t0.InterfaceC4837r;

/* renamed from: e0.e, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC3101e {

    /* renamed from: a, reason: collision with root package name */
    public static final u1.v f43566a = new u1.v(14);

    public static final void a(boolean z5, Function0 function0, InterfaceC4837r interfaceC4837r, long j10, D.x0 x0Var, u1.v vVar, A0.Q q5, long j11, float f6, float f10, C0248v c0248v, C4557b c4557b, InterfaceC3500o interfaceC3500o, int i10) {
        int i11;
        D.x0 x0Var2;
        A0.Q a2;
        float f11;
        InterfaceC4837r interfaceC4837r2;
        int i12;
        long floatToRawIntBits;
        u1.v vVar2;
        long j12;
        u1.v vVar3;
        C3507s c3507s;
        long j13;
        InterfaceC4837r interfaceC4837r3;
        D.x0 x0Var3;
        A0.Q q10;
        float f12;
        C3507s c3507s2 = (C3507s) interfaceC3500o;
        c3507s2.X(1431928300);
        if ((i10 & 6) == 0) {
            i11 = (c3507s2.g(z5) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c3507s2.h(function0) ? 32 : 16;
        }
        int i13 = i11 | 3456;
        if ((i10 & 24576) == 0) {
            i13 = i11 | 11648;
        }
        int i14 = 196608 | i13;
        if ((1572864 & i10) == 0) {
            i14 = 720896 | i13;
        }
        if ((12582912 & i10) == 0) {
            i14 |= c3507s2.e(j11) ? 8388608 : 4194304;
        }
        int i15 = i14 | 100663296;
        if ((805306368 & i10) == 0) {
            i15 |= c3507s2.c(f10) ? 536870912 : 268435456;
        }
        int i16 = (c3507s2.f(c0248v) ? (char) 4 : (char) 2) | '0';
        if ((306783379 & i15) == 306783378 && (i16 & 19) == 18 && c3507s2.z()) {
            c3507s2.Q();
            interfaceC4837r3 = interfaceC4837r;
            x0Var3 = x0Var;
            vVar3 = vVar;
            q10 = q5;
            f12 = f6;
            c3507s = c3507s2;
            j13 = j10;
        } else {
            c3507s2.S();
            if ((i10 & 1) == 0 || c3507s2.x()) {
                float f13 = 0;
                D.x0 P5 = Mj.a.P(c3507s2);
                float f14 = AbstractC3111h0.f43611a;
                x0Var2 = P5;
                a2 = p1.a(c3507s2, AbstractC3334i.f44934b);
                f11 = AbstractC3111h0.f43611a;
                interfaceC4837r2 = C4834o.f54997a;
                i12 = i15 & (-3727361);
                floatToRawIntBits = (Float.floatToRawIntBits(f13) << 32) | (Float.floatToRawIntBits(f13) & 4294967295L);
                vVar2 = f43566a;
            } else {
                c3507s2.Q();
                interfaceC4837r2 = interfaceC4837r;
                x0Var2 = x0Var;
                vVar2 = vVar;
                a2 = q5;
                f11 = f6;
                i12 = i15 & (-3727361);
                floatToRawIntBits = j10;
            }
            c3507s2.q();
            Object K5 = c3507s2.K();
            h0.W w6 = C3498n.f45850a;
            if (K5 == w6) {
                K5 = new B.S(Boolean.FALSE);
                c3507s2.g0(K5);
            }
            B.S s6 = (B.S) K5;
            ((h0.H0) s6.f1069c).setValue(Boolean.valueOf(z5));
            if (((Boolean) ((h0.H0) s6.f1068b).getValue()).booleanValue() || ((Boolean) ((h0.H0) s6.f1069c).getValue()).booleanValue()) {
                Object K9 = c3507s2.K();
                if (K9 == w6) {
                    K9 = androidx.compose.runtime.d.j(new A0.W(A0.W.f283b));
                    c3507s2.g0(K9);
                }
                InterfaceC3475b0 interfaceC3475b0 = (InterfaceC3475b0) K9;
                InterfaceC4633e interfaceC4633e = (InterfaceC4633e) c3507s2.j(AbstractC0931u0.f15469h);
                boolean f15 = ((i12 & 7168) == 2048) | c3507s2.f(interfaceC4633e);
                Object K10 = c3507s2.K();
                if (f15 || K10 == w6) {
                    K10 = new f0.q(floatToRawIntBits, interfaceC4633e, new C3095c(interfaceC3475b0, 0));
                    c3507s2.g0(K10);
                }
                j12 = floatToRawIntBits;
                u1.h.a((f0.q) K10, function0, vVar2, p0.h.d(2126968933, new C3089a(interfaceC4837r2, s6, interfaceC3475b0, x0Var2, a2, j11, f11, f10, c0248v, c4557b), c3507s2), c3507s2, ((i12 >> 9) & 896) | (i12 & 112) | 3072, 0);
            } else {
                j12 = floatToRawIntBits;
            }
            vVar3 = vVar2;
            c3507s = c3507s2;
            j13 = j12;
            interfaceC4837r3 = interfaceC4837r2;
            x0Var3 = x0Var2;
            q10 = a2;
            f12 = f11;
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new C3092b(z5, function0, interfaceC4837r3, j13, x0Var3, vVar3, q10, j11, f12, f10, c0248v, c4557b, i10);
        }
    }

    public static final void b(C4557b c4557b, Function0 function0, InterfaceC4837r interfaceC4837r, boolean z5, C3114i0 c3114i0, I.b0 b0Var, InterfaceC3500o interfaceC3500o, int i10) {
        C4557b c4557b2;
        Function0 function02;
        InterfaceC4837r interfaceC4837r2;
        C3114i0 c3114i02;
        I.b0 b0Var2;
        boolean z6;
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(1826340448);
        int i11 = (c3507s.h(function0) ? 32 : 16) | i10 | (c3507s.f(interfaceC4837r) ? 256 : 128) | 224256 | (c3507s.f(c3114i0) ? 1048576 : 524288) | 100663296;
        if ((38347923 & i11) == 38347922 && c3507s.z()) {
            c3507s.Q();
            b0Var2 = b0Var;
            c3114i02 = c3114i0;
            z6 = z5;
            interfaceC4837r2 = interfaceC4837r;
            function02 = function0;
            c4557b2 = c4557b;
        } else {
            c3507s.S();
            if ((i10 & 1) == 0 || c3507s.x()) {
                z5 = true;
            } else {
                c3507s.Q();
            }
            boolean z10 = z5;
            c3507s.q();
            AbstractC3120k0.b(c4557b, function0, interfaceC4837r, z10, c3114i0, b0Var, c3507s, i11 & 268435454);
            c4557b2 = c4557b;
            function02 = function0;
            interfaceC4837r2 = interfaceC4837r;
            c3114i02 = c3114i0;
            b0Var2 = b0Var;
            z6 = z10;
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new C3098d(c4557b2, function02, interfaceC4837r2, z6, c3114i02, b0Var2, i10);
        }
    }
}
