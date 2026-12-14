package androidx.compose.animation;

import A.A;
import A.AbstractC0032a;
import A.B;
import A.C;
import A.C0045n;
import A.C0047p;
import A.F;
import A.G;
import A.H;
import A.I;
import A.K;
import A.L;
import A.N;
import A.O;
import A.T;
import A.U;
import A.X;
import A.Z;
import A.e0;
import A.f0;
import A.g0;
import A.l0;
import A.u0;
import B.AbstractC0130d;
import B.B0;
import B.C0157q0;
import B.I0;
import B.M;
import B.N0;
import B.O0;
import B.Q0;
import B.S;
import Kj.n;
import S0.C0872i;
import S0.C0874j;
import S0.C0876k;
import S0.InterfaceC0877l;
import androidx.compose.runtime.d;
import h0.C3474b;
import h0.C3497m0;
import h0.C3498n;
import h0.C3507s;
import h0.H0;
import h0.InterfaceC3475b0;
import h0.InterfaceC3489i0;
import h0.InterfaceC3500o;
import h0.W;
import java.util.LinkedHashMap;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.chromium.net.impl.JavaUploadDataSinkBase;
import p0.C4557b;
import q1.r;
import t0.AbstractC4820a;
import t0.C4822c;
import t0.C4829j;
import t0.C4834o;
import t0.InterfaceC4837r;

/* loaded from: classes3.dex */
public abstract class b {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v19, types: [p0.b] */
    public static final void a(I0 i02, Function1 function1, InterfaceC4837r interfaceC4837r, e0 e0Var, f0 f0Var, Function2 function2, C4557b c4557b, InterfaceC3500o interfaceC3500o, int i10) {
        int i11;
        C4557b c4557b2;
        int i12;
        u0 u0Var;
        W w6;
        boolean z5;
        I0 i03;
        e0 e0Var2;
        B0 b0;
        B0 b02;
        boolean z6;
        B0 b03;
        boolean z10;
        B0 b04;
        boolean z11;
        B0 b05;
        B0 b06;
        B0 b07;
        e0 e0Var3;
        f0 f0Var2;
        boolean z12;
        boolean z13;
        C4557b c4557b3;
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(1912839215);
        if ((i10 & 6) == 0) {
            i11 = (c3507s.f(i02) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c3507s.h(function1) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= c3507s.f(interfaceC4837r) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c3507s.f(e0Var) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c3507s.f(f0Var) ? 16384 : JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE;
        }
        if ((196608 & i10) == 0) {
            i11 |= c3507s.h(function2) ? 131072 : 65536;
        }
        int i13 = i11 | 1572864;
        if ((12582912 & i10) == 0) {
            i13 |= c3507s.h(c4557b) ? 8388608 : 4194304;
        }
        if (c3507s.N(i13 & 1, (4793491 & i13) != 4793490)) {
            InterfaceC3475b0 interfaceC3475b0 = i02.f1018d;
            O0 o02 = i02.f1015a;
            if (((Boolean) function1.invoke(((H0) interfaceC3475b0).getValue())).booleanValue() || ((Boolean) function1.invoke(o02.C2())).booleanValue() || i02.h() || i02.d()) {
                c3507s.W(-232323267);
                int i14 = i13 & 14;
                int i15 = i14 | 48;
                int i16 = i15 & 14;
                boolean z14 = ((i16 ^ 6) > 4 && c3507s.f(i02)) || (i15 & 6) == 4;
                Object K5 = c3507s.K();
                W w10 = C3498n.f45850a;
                if (z14 || K5 == w10) {
                    K5 = o02.C2();
                    c3507s.g0(K5);
                }
                if (i02.h()) {
                    K5 = o02.C2();
                }
                c3507s.W(1844425648);
                T f6 = f(i02, function1, K5, c3507s);
                c3507s.p(false);
                Object value = ((H0) i02.f1018d).getValue();
                c3507s.W(1844425648);
                T f10 = f(i02, function1, value, c3507s);
                c3507s.p(false);
                int i17 = i16 | 3072;
                C0157q0 c0157q0 = N0.f1055a;
                int i18 = (i17 & 14) ^ 6;
                int i19 = i13;
                boolean z15 = (i18 > 4 && c3507s.f(i02)) || (i17 & 6) == 4;
                Object K9 = c3507s.K();
                if (z15 || K9 == w10) {
                    i12 = i17;
                    K9 = new I0(new S(f6), i02, B.q(new StringBuilder(), i02.f1017c, " > EnterExitTransition"));
                    c3507s.g0(K9);
                } else {
                    i12 = i17;
                }
                I0 i04 = (I0) K9;
                boolean f11 = ((i18 > 4 && c3507s.f(i02)) || (i12 & 6) == 4) | c3507s.f(i04);
                Object K10 = c3507s.K();
                if (f11 || K10 == w10) {
                    K10 = new M(2, i02, i04);
                    c3507s.g0(K10);
                }
                C3474b.d(i04, (Function1) K10, c3507s);
                if (i02.h()) {
                    i04.l(f6, f10);
                } else {
                    i04.q(f10);
                    ((H0) i04.f1025k).setValue(Boolean.FALSE);
                }
                InterfaceC3475b0 l10 = d.l(function2, c3507s);
                O0 o03 = i04.f1015a;
                O0 o04 = i04.f1015a;
                InterfaceC3475b0 interfaceC3475b02 = i04.f1018d;
                Object invoke = function2.invoke(o03.C2(), ((H0) interfaceC3475b02).getValue());
                boolean f12 = c3507s.f(i04) | c3507s.f(l10);
                Object K11 = c3507s.K();
                Continuation continuation = null;
                if (f12 || K11 == w10) {
                    K11 = new F(i04, l10, continuation, 0);
                    c3507s.g0(K11);
                }
                InterfaceC3475b0 k10 = d.k(c3507s, invoke, (Function2) K11);
                Object C22 = o04.C2();
                T t9 = T.f72c;
                if (C22 == t9 && ((H0) interfaceC3475b02).getValue() == t9 && ((Boolean) k10.getValue()).booleanValue()) {
                    c3507s.W(-230155437);
                    c3507s.p(false);
                    c4557b3 = c4557b;
                    z13 = false;
                } else {
                    c3507s.W(-231293261);
                    boolean z16 = i14 == 4;
                    Object K12 = c3507s.K();
                    if (z16 || K12 == w10) {
                        K12 = new N();
                        c3507s.g0(K12);
                    }
                    N n = (N) K12;
                    Q0 q02 = Z.f89a;
                    Object K13 = c3507s.K();
                    if (K13 == w10) {
                        K13 = A.W.f83c;
                        c3507s.g0(K13);
                    }
                    Function0 function0 = (Function0) K13;
                    boolean f13 = c3507s.f(i04);
                    Object K14 = c3507s.K();
                    if (f13 || K14 == w10) {
                        K14 = d.j(e0Var);
                        c3507s.g0(K14);
                    }
                    InterfaceC3475b0 interfaceC3475b03 = (InterfaceC3475b0) K14;
                    H0 h02 = (H0) interfaceC3475b02;
                    if (o04.C2() == h02.getValue() && o04.C2() == T.f71b) {
                        if (i04.h()) {
                            interfaceC3475b03.setValue(e0Var);
                        } else {
                            interfaceC3475b03.setValue(e0.f116b);
                        }
                    } else if (h02.getValue() == T.f71b) {
                        interfaceC3475b03.setValue(((e0) interfaceC3475b03.getValue()).a(e0Var));
                    }
                    e0 e0Var4 = (e0) interfaceC3475b03.getValue();
                    boolean f14 = c3507s.f(i04);
                    Object K15 = c3507s.K();
                    if (f14 || K15 == w10) {
                        K15 = d.j(f0Var);
                        c3507s.g0(K15);
                    }
                    InterfaceC3475b0 interfaceC3475b04 = (InterfaceC3475b0) K15;
                    if (o04.C2() == h02.getValue() && o04.C2() == T.f71b) {
                        if (i04.h()) {
                            interfaceC3475b04.setValue(f0Var);
                        } else {
                            interfaceC3475b04.setValue(f0.f127b);
                        }
                    } else if (h02.getValue() != T.f71b) {
                        interfaceC3475b04.setValue(((f0) interfaceC3475b04.getValue()).a(f0Var));
                    }
                    f0 f0Var3 = (f0) interfaceC3475b04.getValue();
                    u0 u0Var2 = e0Var4.f117a;
                    u0 u0Var3 = f0Var3.f129a;
                    boolean z17 = (u0Var2.f204b == null && u0Var3.f204b == null) ? false : true;
                    c3507s.W(133944080);
                    c3507s.p(false);
                    if (z17) {
                        c3507s.W(134035871);
                        Q0 q03 = AbstractC0130d.f1160q;
                        Object K16 = c3507s.K();
                        if (K16 == w10) {
                            K16 = "Built-in shrink/expand";
                            c3507s.g0("Built-in shrink/expand");
                        }
                        u0Var = u0Var3;
                        w6 = w10;
                        z5 = true;
                        i03 = i04;
                        e0Var2 = e0Var4;
                        B0 b7 = N0.b(i03, q03, (String) K16, c3507s, 384, 0);
                        c3507s.p(false);
                        b0 = b7;
                    } else {
                        u0Var = u0Var3;
                        w6 = w10;
                        z5 = true;
                        i03 = i04;
                        e0Var2 = e0Var4;
                        c3507s.W(134146695);
                        c3507s.p(false);
                        b0 = null;
                    }
                    if (z17) {
                        c3507s.W(134220321);
                        Q0 q04 = AbstractC0130d.f1159p;
                        Object K17 = c3507s.K();
                        if (K17 == w6) {
                            K17 = "Built-in InterruptionHandlingOffset";
                            c3507s.g0("Built-in InterruptionHandlingOffset");
                        }
                        B0 b8 = N0.b(i03, q04, (String) K17, c3507s, 384, 0);
                        c3507s.p(false);
                        b02 = b8;
                    } else {
                        c3507s.W(134390727);
                        c3507s.p(false);
                        b02 = null;
                    }
                    boolean z18 = !z17;
                    Q0 q05 = AbstractC0130d.f1155j;
                    boolean z19 = (u0Var2.f203a == null && u0Var.f203a == null) ? false : z5;
                    boolean z20 = (u0Var2.f205c == null && u0Var.f205c == null) ? false : z5;
                    if (z19) {
                        c3507s.W(-703859581);
                        Object K18 = c3507s.K();
                        if (K18 == w6) {
                            K18 = "Built-in alpha";
                            c3507s.g0("Built-in alpha");
                        }
                        z6 = z18;
                        B0 b10 = N0.b(i03, q05, (String) K18, c3507s, 384, 0);
                        c3507s.p(false);
                        b03 = b10;
                    } else {
                        z6 = z18;
                        c3507s.W(-703690136);
                        c3507s.p(false);
                        b03 = null;
                    }
                    if (z20) {
                        c3507s.W(-703622493);
                        Object K19 = c3507s.K();
                        if (K19 == w6) {
                            K19 = "Built-in scale";
                            c3507s.g0("Built-in scale");
                        }
                        z10 = z20;
                        b04 = b03;
                        B0 b11 = N0.b(i03, q05, (String) K19, c3507s, 384, 0);
                        z11 = false;
                        c3507s.p(false);
                        b05 = b11;
                    } else {
                        z10 = z20;
                        b04 = b03;
                        z11 = false;
                        c3507s.W(-703453048);
                        c3507s.p(false);
                        b05 = null;
                    }
                    if (z10) {
                        c3507s.W(-703375392);
                        b06 = b05;
                        b07 = N0.b(i03, Z.f89a, "TransformOriginInterruptionHandling", c3507s, 384, 0);
                        c3507s.p(z11);
                    } else {
                        b06 = b05;
                        c3507s.W(-703203064);
                        c3507s.p(z11);
                        b07 = null;
                    }
                    boolean h6 = c3507s.h(b04) | c3507s.f(e0Var2) | c3507s.f(f0Var3) | c3507s.h(b06) | c3507s.f(i03) | c3507s.h(b07);
                    Object K20 = c3507s.K();
                    if (h6 || K20 == w6) {
                        e0Var3 = e0Var2;
                        f0Var2 = f0Var3;
                        K20 = new U(b04, b06, i03, e0Var3, f0Var2, b07);
                        c3507s.g0(K20);
                    } else {
                        e0Var3 = e0Var2;
                        f0Var2 = f0Var3;
                    }
                    U u = (U) K20;
                    boolean g8 = c3507s.g(z6) | c3507s.f(function0);
                    Object K21 = c3507s.K();
                    if (g8 || K21 == w6) {
                        z12 = false;
                        K21 = new X(z6, function0, 0);
                        c3507s.g0(K21);
                    } else {
                        z12 = false;
                    }
                    C4834o c4834o = C4834o.f54997a;
                    InterfaceC4837r d7 = androidx.compose.ui.graphics.a.a(c4834o, (Function1) K21).d(new EnterExitTransitionElement(i03, b0, b02, e0Var3, f0Var2, function0, u));
                    c3507s.W(-7429769);
                    c3507s.p(z12);
                    InterfaceC4837r d8 = interfaceC4837r.d(d7.d(c4834o));
                    Object K22 = c3507s.K();
                    if (K22 == w6) {
                        K22 = new A(n);
                        c3507s.g0(K22);
                    }
                    A a2 = (A) K22;
                    int hashCode = Long.hashCode(c3507s.f45926T);
                    InterfaceC3489i0 l11 = c3507s.l();
                    InterfaceC4837r c2 = AbstractC4820a.c(c3507s, d8);
                    InterfaceC0877l.f14859d0.getClass();
                    C0874j c0874j = C0876k.f14845b;
                    c3507s.Z();
                    if (c3507s.f45925S) {
                        c3507s.k(c0874j);
                    } else {
                        c3507s.j0();
                    }
                    C3474b.q(c3507s, a2, C0876k.f14849f);
                    C3474b.q(c3507s, l11, C0876k.f14848e);
                    C0872i c0872i = C0876k.f14850g;
                    if (c3507s.f45925S || !Intrinsics.areEqual(c3507s.K(), Integer.valueOf(hashCode))) {
                        AbstractC0032a.k(hashCode, c3507s, hashCode, c0872i);
                    }
                    C3474b.q(c3507s, c2, C0876k.f14847d);
                    ?? r12 = c4557b;
                    r12.invoke(n, c3507s, Integer.valueOf((i19 >> 18) & 112));
                    c3507s.p(z5);
                    z13 = false;
                    c3507s.p(false);
                    c4557b3 = r12;
                }
                c3507s.p(z13);
                c4557b2 = c4557b3;
            } else {
                c3507s.W(-230149485);
                c3507s.p(false);
                c4557b2 = c4557b;
            }
        } else {
            c4557b2 = c4557b;
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new C(i02, function1, interfaceC4837r, e0Var, f0Var, function2, c4557b2, i10);
        }
    }

    public static final void b(S s6, InterfaceC4837r interfaceC4837r, e0 e0Var, f0 f0Var, String str, C4557b c4557b, InterfaceC3500o interfaceC3500o, int i10) {
        InterfaceC4837r interfaceC4837r2;
        String str2;
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-1238803325);
        int i11 = i10 | (c3507s.f(s6) ? 32 : 16) | 384 | (c3507s.f(e0Var) ? 2048 : 1024) | (c3507s.f(f0Var) ? 16384 : JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE) | 196608;
        if (c3507s.N(i11 & 1, (599185 & i11) != 599184)) {
            I0 d7 = N0.d(s6, "AnimatedVisibility", c3507s, ((i11 >> 3) & 14) | 48);
            Object K5 = c3507s.K();
            if (K5 == C3498n.f45850a) {
                K5 = G.f21e;
                c3507s.g0(K5);
            }
            e(d7, (Function1) K5, e0Var, f0Var, c4557b, c3507s, (i11 & 57344) | (i11 & 7168) | 432 | 196608);
            interfaceC4837r2 = C4834o.f54997a;
            str2 = "AnimatedVisibility";
        } else {
            c3507s.Q();
            interfaceC4837r2 = interfaceC4837r;
            str2 = str;
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new C0045n(s6, interfaceC4837r2, e0Var, f0Var, str2, c4557b, i10);
        }
    }

    public static final void c(boolean z5, InterfaceC4837r interfaceC4837r, e0 e0Var, f0 f0Var, String str, C4557b c4557b, InterfaceC3500o interfaceC3500o, int i10, int i11) {
        e0 e0Var2;
        int i12;
        f0 f0Var2;
        int i13;
        InterfaceC4837r interfaceC4837r2;
        String str2;
        e0 e0Var3;
        f0 f0Var3;
        char c2;
        long j10;
        f0 f0Var4;
        C4829j c4829j = C4822c.f54979i;
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-1448730565);
        int i14 = i10 | (c3507s.g(z5) ? 4 : 2);
        int i15 = i14 | 48;
        int i16 = i11 & 4;
        if (i16 != 0) {
            i12 = i14 | 432;
            e0Var2 = e0Var;
        } else {
            e0Var2 = e0Var;
            i12 = i15 | (c3507s.f(e0Var2) ? 256 : 128);
        }
        int i17 = i11 & 8;
        if (i17 != 0) {
            i13 = i12 | 3072;
            f0Var2 = f0Var;
        } else {
            f0Var2 = f0Var;
            i13 = i12 | (c3507s.f(f0Var2) ? 2048 : 1024);
        }
        int i18 = i13 | 24576;
        if (c3507s.N(i18 & 1, (74899 & i18) != 74898)) {
            if (i16 != 0) {
                j10 = 4294967295L;
                long j11 = 1;
                c2 = ' ';
                e0Var2 = Z.b(null, 3).a(new e0(new u0((g0) null, new O(c4829j, G.f28l, AbstractC0130d.i(400.0f, new r((j11 << 32) | (j11 & 4294967295L)), 1)), (l0) null, (LinkedHashMap) null, 59)));
            } else {
                c2 = ' ';
                j10 = 4294967295L;
            }
            e0 e0Var4 = e0Var2;
            if (i17 != 0) {
                Q0 q02 = Z.f89a;
                long j12 = 1;
                f0Var4 = new f0(new u0((g0) null, new O(c4829j, G.n, AbstractC0130d.i(400.0f, new r((j12 << c2) | (j12 & j10)), 1)), (l0) null, (LinkedHashMap) null, 59)).a(Z.c(null, 3));
            } else {
                f0Var4 = f0Var2;
            }
            I0 e10 = N0.e(Boolean.valueOf(z5), "AnimatedVisibility", c3507s, (i18 & 14) | 48, 0);
            Object K5 = c3507s.K();
            if (K5 == C3498n.f45850a) {
                K5 = G.f20d;
                c3507s.g0(K5);
            }
            int i19 = i18 << 3;
            e(e10, (Function1) K5, e0Var4, f0Var4, c4557b, c3507s, (i19 & 57344) | 432 | (i19 & 7168) | 196608);
            e0Var3 = e0Var4;
            f0Var3 = f0Var4;
            str2 = "AnimatedVisibility";
            interfaceC4837r2 = C4834o.f54997a;
        } else {
            c3507s.Q();
            interfaceC4837r2 = interfaceC4837r;
            str2 = str;
            e0Var3 = e0Var2;
            f0Var3 = f0Var2;
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new H(z5, interfaceC4837r2, e0Var3, f0Var3, str2, c4557b, i10, i11);
        }
    }

    public static final void d(boolean z5, InterfaceC4837r interfaceC4837r, e0 e0Var, f0 f0Var, String str, C4557b c4557b, InterfaceC3500o interfaceC3500o, int i10, int i11) {
        int i12;
        InterfaceC4837r interfaceC4837r2;
        e0 e0Var2;
        f0 f0Var2;
        C3507s c3507s;
        String str2;
        C3507s c3507s2 = (C3507s) interfaceC3500o;
        c3507s2.X(1799879339);
        if ((i10 & 48) == 0) {
            i12 = (c3507s2.g(z5) ? 32 : 16) | i10;
        } else {
            i12 = i10;
        }
        int i13 = i12 | 384;
        int i14 = i11 & 4;
        if (i14 != 0) {
            i13 = i12 | 3456;
        } else if ((i10 & 3072) == 0) {
            i13 |= c3507s2.f(e0Var) ? 2048 : 1024;
        }
        int i15 = i11 & 8;
        if (i15 != 0) {
            i13 |= 24576;
        } else if ((i10 & 24576) == 0) {
            i13 |= c3507s2.f(f0Var) ? 16384 : JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE;
        }
        int i16 = i13 | 196608;
        if ((1572864 & i10) == 0) {
            i16 |= c3507s2.h(c4557b) ? 1048576 : 524288;
        }
        if (c3507s2.N(i16 & 1, (599185 & i16) != 599184)) {
            if (i14 != 0) {
                e0Var = Z.b(null, 3).a(Z.a(null, 15));
            }
            e0 e0Var3 = e0Var;
            f0 a2 = i15 != 0 ? Z.c(null, 3).a(Z.d(null, 15)) : f0Var;
            int i17 = i16 >> 3;
            I0 e10 = N0.e(Boolean.valueOf(z5), "AnimatedVisibility", c3507s2, (i17 & 14) | ((i16 >> 12) & 112), 0);
            Object K5 = c3507s2.K();
            if (K5 == C3498n.f45850a) {
                K5 = G.f22f;
                c3507s2.g0(K5);
            }
            e(e10, (Function1) K5, e0Var3, a2, c4557b, c3507s2, (i16 & 57344) | (i16 & 896) | 48 | (i16 & 7168) | (i17 & 458752));
            f0Var2 = a2;
            e0Var2 = e0Var3;
            interfaceC4837r2 = C4834o.f54997a;
            c3507s = c3507s2;
            str2 = "AnimatedVisibility";
        } else {
            c3507s2.Q();
            interfaceC4837r2 = interfaceC4837r;
            e0Var2 = e0Var;
            f0Var2 = f0Var;
            c3507s = c3507s2;
            str2 = str;
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new I(z5, interfaceC4837r2, e0Var2, f0Var2, str2, c4557b, i10, i11);
        }
    }

    public static final void e(I0 i02, Function1 function1, e0 e0Var, f0 f0Var, C4557b c4557b, InterfaceC3500o interfaceC3500o, int i10) {
        int i11;
        C4557b c4557b2;
        f0 f0Var2;
        e0 e0Var2;
        Function1 function12;
        I0 i03;
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(1706321816);
        if ((i10 & 6) == 0) {
            i11 = (c3507s.f(i02) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c3507s.h(function1) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= c3507s.f(C4834o.f54997a) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c3507s.f(e0Var) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c3507s.f(f0Var) ? 16384 : JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE;
        }
        if ((i10 & 196608) == 0) {
            i11 |= c3507s.h(c4557b) ? 131072 : 65536;
        }
        if (c3507s.N(i11 & 1, (74899 & i11) != 74898)) {
            int i12 = i11 & 112;
            int i13 = i11 & 14;
            boolean z5 = (i12 == 32) | (i13 == 4);
            Object K5 = c3507s.K();
            W w6 = C3498n.f45850a;
            if (z5 || K5 == w6) {
                K5 = new K(0, function1, i02);
                c3507s.g0(K5);
            }
            InterfaceC4837r b7 = androidx.compose.ui.layout.a.b((n) K5);
            Object K9 = c3507s.K();
            if (K9 == w6) {
                K9 = C0047p.f181e;
                c3507s.g0(K9);
            }
            a(i02, function1, b7, e0Var, f0Var, (Function2) K9, c4557b, c3507s, i13 | 196608 | i12 | (i11 & 7168) | (57344 & i11) | ((i11 << 6) & 29360128));
            i03 = i02;
            function12 = function1;
            e0Var2 = e0Var;
            f0Var2 = f0Var;
            c4557b2 = c4557b;
        } else {
            c4557b2 = c4557b;
            f0Var2 = f0Var;
            e0Var2 = e0Var;
            function12 = function1;
            i03 = i02;
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new L(i03, function12, e0Var2, f0Var2, c4557b2, i10);
        }
    }

    public static final T f(I0 i02, Function1 function1, Object obj, InterfaceC3500o interfaceC3500o) {
        T t9;
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.U(-422486105, i02);
        boolean h6 = i02.h();
        O0 o02 = i02.f1015a;
        if (h6) {
            c3507s.W(-212146657);
            c3507s.p(false);
            t9 = ((Boolean) function1.invoke(obj)).booleanValue() ? T.f71b : ((Boolean) function1.invoke(o02.C2())).booleanValue() ? T.f72c : T.f70a;
        } else {
            c3507s.W(-211872524);
            Object K5 = c3507s.K();
            if (K5 == C3498n.f45850a) {
                K5 = d.j(Boolean.FALSE);
                c3507s.g0(K5);
            }
            InterfaceC3475b0 interfaceC3475b0 = (InterfaceC3475b0) K5;
            if (((Boolean) function1.invoke(o02.C2())).booleanValue()) {
                interfaceC3475b0.setValue(Boolean.TRUE);
            }
            t9 = ((Boolean) function1.invoke(obj)).booleanValue() ? T.f71b : ((Boolean) interfaceC3475b0.getValue()).booleanValue() ? T.f72c : T.f70a;
            c3507s.p(false);
        }
        c3507s.p(false);
        return t9;
    }
}
