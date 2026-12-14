package D;

import F.C0348n0;
import M0.C0596o;
import S0.AbstractC0881p;
import S0.AbstractC0882q;
import S0.D0;
import S0.I0;
import S0.InterfaceC0878m;
import S0.InterfaceC0879n;
import a1.AbstractC1110j;
import a1.C1101a;
import a1.C1108h;
import a1.C1111k;
import a1.InterfaceC1098A;
import android.view.KeyEvent;
import android.view.ViewGroup;
import android.view.ViewParent;
import dl.E0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import y.C5245C;

/* renamed from: D.i, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC0236i extends AbstractC0881p implements S0.z0, K0.d, D0, I0, InterfaceC0878m, S0.o0 {

    /* renamed from: J, reason: collision with root package name */
    public static final k0 f2917J = new k0();

    /* renamed from: A, reason: collision with root package name */
    public InterfaceC0879n f2918A;

    /* renamed from: B, reason: collision with root package name */
    public G.l f2919B;

    /* renamed from: C, reason: collision with root package name */
    public G.g f2920C;

    /* renamed from: D, reason: collision with root package name */
    public final C5245C f2921D;

    /* renamed from: E, reason: collision with root package name */
    public long f2922E;

    /* renamed from: F, reason: collision with root package name */
    public G.j f2923F;

    /* renamed from: G, reason: collision with root package name */
    public boolean f2924G;

    /* renamed from: H, reason: collision with root package name */
    public E0 f2925H;

    /* renamed from: I, reason: collision with root package name */
    public final k0 f2926I;

    /* renamed from: q, reason: collision with root package name */
    public G.j f2927q;

    /* renamed from: r, reason: collision with root package name */
    public b0 f2928r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f2929s;

    /* renamed from: t, reason: collision with root package name */
    public String f2930t;
    public C1108h u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f2931v;

    /* renamed from: w, reason: collision with root package name */
    public Function0 f2932w;

    /* renamed from: x, reason: collision with root package name */
    public final K f2933x;

    /* renamed from: y, reason: collision with root package name */
    public b0 f2934y;

    /* renamed from: z, reason: collision with root package name */
    public M0.O f2935z;

    public AbstractC0236i(G.j jVar, b0 b0Var, boolean z5, boolean z6, String str, C1108h c1108h, Function0 function0) {
        this.f2927q = jVar;
        this.f2928r = b0Var;
        this.f2929s = z5;
        this.f2930t = str;
        this.u = c1108h;
        this.f2931v = z6;
        this.f2932w = function0;
        this.f2933x = new K(jVar, 0, new C0230c(1, this, AbstractC0236i.class, "onFocusChange", "onFocusChange(Z)V", 0, 0));
        int i10 = y.r.f57943a;
        this.f2921D = new C5245C(6);
        this.f2922E = 0L;
        G.j jVar2 = this.f2927q;
        this.f2923F = jVar2;
        this.f2924G = jVar2 == null;
        this.f2926I = f2917J;
    }

    @Override // t0.AbstractC4836q
    public final void C0() {
        D();
        if (!this.f2924G) {
            S0();
        }
        if (this.f2931v) {
            K0(this.f2933x);
        }
    }

    @Override // S0.o0
    public final void D() {
        if (this.f2929s) {
            AbstractC0882q.p(this, new C0228a(this, 0));
        }
    }

    @Override // t0.AbstractC4836q
    public final void D0() {
        Q0();
        if (this.f2923F == null) {
            this.f2927q = null;
        }
        InterfaceC0879n interfaceC0879n = this.f2918A;
        if (interfaceC0879n != null) {
            L0(interfaceC0879n);
        }
        this.f2918A = null;
    }

    @Override // K0.d
    public final boolean L(KeyEvent keyEvent) {
        return false;
    }

    public void N0(InterfaceC1098A interfaceC1098A) {
    }

    public abstract M0.O O0();

    public final boolean P0() {
        kotlin.jvm.internal.s sVar = new kotlin.jvm.internal.s();
        AbstractC0882q.r(this, C0348n0.f4713p, new B9.e(4, sVar));
        if (sVar.f50898a) {
            return true;
        }
        int i10 = AbstractC0251y.f3034b;
        ViewParent parent = AbstractC0882q.q(this).getParent();
        while (parent != null && (parent instanceof ViewGroup)) {
            ViewGroup viewGroup = (ViewGroup) parent;
            if (viewGroup.shouldDelayChildPressedState()) {
                return true;
            }
            parent = viewGroup.getParent();
        }
        return false;
    }

    public final void Q0() {
        G.j jVar = this.f2927q;
        C5245C c5245c = this.f2921D;
        if (jVar != null) {
            G.l lVar = this.f2919B;
            if (lVar != null) {
                jVar.b(new G.k(lVar));
            }
            G.g gVar = this.f2920C;
            if (gVar != null) {
                jVar.b(new G.h(gVar));
            }
            Object[] objArr = c5245c.f57838c;
            long[] jArr = c5245c.f57836a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i10 = 0;
                while (true) {
                    long j10 = jArr[i10];
                    if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i11 = 8 - ((~(i10 - length)) >>> 31);
                        for (int i12 = 0; i12 < i11; i12++) {
                            if ((255 & j10) < 128) {
                                jVar.b(new G.k((G.l) objArr[(i10 << 3) + i12]));
                            }
                            j10 >>= 8;
                        }
                        if (i11 != 8) {
                            break;
                        }
                    }
                    if (i10 == length) {
                        break;
                    } else {
                        i10++;
                    }
                }
            }
        }
        this.f2919B = null;
        this.f2920C = null;
        c5245c.a();
    }

    public final void R0() {
        G.j jVar = this.f2927q;
        if (jVar != null) {
            E0 e02 = this.f2925H;
            if (e02 == null || !e02.i()) {
                G.l lVar = this.f2919B;
                if (lVar != null) {
                    dl.J.x(y0(), null, null, new C0233f(lVar, jVar, null, 0), 3);
                }
            } else {
                E0 e03 = this.f2925H;
                if (e03 != null) {
                    e03.b(null);
                }
            }
            this.f2919B = null;
        }
    }

    public final void S0() {
        if (this.f2918A != null) {
            return;
        }
        b0 b0Var = this.f2929s ? this.f2934y : this.f2928r;
        if (b0Var != null) {
            if (this.f2927q == null) {
                this.f2927q = new G.j();
            }
            this.f2933x.P0(this.f2927q);
            G.j jVar = this.f2927q;
            Intrinsics.checkNotNull(jVar);
            InterfaceC0879n b7 = b0Var.b(jVar);
            K0(b7);
            this.f2918A = b7;
        }
    }

    public void T0() {
    }

    public abstract boolean U0(KeyEvent keyEvent);

    /* JADX WARN: Removed duplicated region for block: B:18:0x0079 A[RETURN] */
    @Override // K0.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean V(android.view.KeyEvent r11) {
        /*
            r10 = this;
            r10.S0()
            long r0 = K0.c.E(r11)
            boolean r2 = r10.f2931v
            r3 = 3
            r4 = 0
            y.C r5 = r10.f2921D
            r6 = 1
            r7 = 0
            if (r2 == 0) goto L4b
            int r2 = K0.c.F(r11)
            r8 = 2
            if (r2 != r8) goto L4b
            boolean r2 = androidx.compose.foundation.a.i(r11)
            if (r2 == 0) goto L4b
            boolean r2 = r5.b(r0)
            if (r2 != 0) goto L41
            G.l r2 = new G.l
            long r8 = r10.f2922E
            r2.<init>(r8)
            r5.g(r0, r2)
            G.j r0 = r10.f2927q
            if (r0 == 0) goto L3f
            dl.G r0 = r10.y0()
            D.g r1 = new D.g
            r5 = 1
            r1.<init>(r10, r2, r4, r5)
            dl.J.x(r0, r4, r4, r1, r3)
        L3f:
            r0 = r6
            goto L42
        L41:
            r0 = r7
        L42:
            boolean r11 = r10.U0(r11)
            if (r11 != 0) goto L79
            if (r0 == 0) goto L7a
            goto L79
        L4b:
            boolean r2 = r10.f2931v
            if (r2 == 0) goto L7a
            int r2 = K0.c.F(r11)
            if (r2 != r6) goto L7a
            boolean r2 = androidx.compose.foundation.a.i(r11)
            if (r2 == 0) goto L7a
            java.lang.Object r0 = r5.f(r0)
            G.l r0 = (G.l) r0
            if (r0 == 0) goto L77
            G.j r1 = r10.f2927q
            if (r1 == 0) goto L74
            dl.G r1 = r10.y0()
            D.g r2 = new D.g
            r5 = 2
            r2.<init>(r10, r0, r4, r5)
            dl.J.x(r1, r4, r4, r2, r3)
        L74:
            r10.V0(r11)
        L77:
            if (r0 == 0) goto L7a
        L79:
            return r6
        L7a:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: D.AbstractC0236i.V(android.view.KeyEvent):boolean");
    }

    public abstract void V0(KeyEvent keyEvent);

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0072, code lost:
    
        if (r3.f2918A == null) goto L40;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void W0(G.j r4, D.b0 r5, boolean r6, boolean r7, java.lang.String r8, a1.C1108h r9, kotlin.jvm.functions.Function0 r10) {
        /*
            r3 = this;
            G.j r0 = r3.f2923F
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
            r1 = 1
            r2 = 0
            if (r0 != 0) goto L13
            r3.Q0()
            r3.f2923F = r4
            r3.f2927q = r4
            r4 = r1
            goto L14
        L13:
            r4 = r2
        L14:
            D.b0 r0 = r3.f2928r
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r5)
            if (r0 != 0) goto L1f
            r3.f2928r = r5
            r4 = r1
        L1f:
            boolean r5 = r3.f2929s
            if (r5 == r6) goto L2b
            r3.f2929s = r6
            if (r6 == 0) goto L2a
            r3.D()
        L2a:
            r4 = r1
        L2b:
            boolean r5 = r3.f2931v
            D.K r6 = r3.f2933x
            if (r5 == r7) goto L42
            if (r7 == 0) goto L37
            r3.K0(r6)
            goto L3d
        L37:
            r3.L0(r6)
            r3.Q0()
        L3d:
            S0.AbstractC0882q.k(r3)
            r3.f2931v = r7
        L42:
            java.lang.String r5 = r3.f2930t
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r8)
            if (r5 != 0) goto L4f
            r3.f2930t = r8
            S0.AbstractC0882q.k(r3)
        L4f:
            a1.h r5 = r3.u
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r9)
            if (r5 != 0) goto L5c
            r3.u = r9
            S0.AbstractC0882q.k(r3)
        L5c:
            r3.f2932w = r10
            boolean r5 = r3.f2924G
            G.j r7 = r3.f2923F
            if (r7 != 0) goto L66
            r8 = r1
            goto L67
        L66:
            r8 = r2
        L67:
            if (r5 == r8) goto L75
            if (r7 != 0) goto L6c
            r2 = r1
        L6c:
            r3.f2924G = r2
            if (r2 != 0) goto L75
            S0.n r5 = r3.f2918A
            if (r5 != 0) goto L75
            goto L76
        L75:
            r1 = r4
        L76:
            if (r1 == 0) goto L8b
            S0.n r4 = r3.f2918A
            if (r4 != 0) goto L80
            boolean r5 = r3.f2924G
            if (r5 != 0) goto L8b
        L80:
            if (r4 == 0) goto L85
            r3.L0(r4)
        L85:
            r4 = 0
            r3.f2918A = r4
            r3.S0()
        L8b:
            G.j r4 = r3.f2927q
            r6.P0(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: D.AbstractC0236i.W0(G.j, D.b0, boolean, boolean, java.lang.String, a1.h, kotlin.jvm.functions.Function0):void");
    }

    @Override // S0.z0
    public void X() {
        G.g gVar;
        G.j jVar = this.f2927q;
        if (jVar != null && (gVar = this.f2920C) != null) {
            jVar.b(new G.h(gVar));
        }
        this.f2920C = null;
        M0.O o3 = this.f2935z;
        if (o3 != null) {
            o3.X();
        }
    }

    @Override // S0.z0
    public void f(C0596o c0596o, M0.p pVar, long j10) {
        M0.O O02;
        long j11 = ((j10 >> 33) << 32) | (((j10 << 32) >> 33) & 4294967295L);
        this.f2922E = (Float.floatToRawIntBits((int) (j11 >> 32)) << 32) | (Float.floatToRawIntBits((int) (j11 & 4294967295L)) & 4294967295L);
        S0();
        if (this.f2931v && pVar == M0.p.f10017b) {
            int i10 = c0596o.f10015e;
            Continuation continuation = null;
            if (i10 == 4) {
                dl.J.x(y0(), null, null, new C0235h(this, continuation, 0), 3);
            } else if (i10 == 5) {
                dl.J.x(y0(), null, null, new C0235h(this, continuation, 1), 3);
            }
        }
        if (this.f2935z == null && (O02 = O0()) != null) {
            K0(O02);
            this.f2935z = O02;
        }
        M0.O o3 = this.f2935z;
        if (o3 != null) {
            o3.f(c0596o, pVar, j10);
        }
    }

    @Override // S0.I0
    public final Object g() {
        return this.f2926I;
    }

    @Override // S0.D0
    public final void o(InterfaceC1098A interfaceC1098A) {
        C1108h c1108h = this.u;
        if (c1108h != null) {
            Intrinsics.checkNotNull(c1108h);
            a1.x.c(interfaceC1098A, c1108h.f19627a);
        }
        String str = this.f2930t;
        C0228a c0228a = new C0228a(this, 1);
        Rj.x[] xVarArr = a1.x.f19737a;
        a1.z zVar = AbstractC1110j.f19633b;
        C1101a c1101a = new C1101a(str, c0228a);
        C1111k c1111k = (C1111k) interfaceC1098A;
        c1111k.s(zVar, c1101a);
        if (this.f2931v) {
            this.f2933x.o(interfaceC1098A);
        } else {
            c1111k.s(a1.v.f19720i, Unit.INSTANCE);
        }
        N0(interfaceC1098A);
    }

    @Override // S0.D0
    public final boolean u0() {
        return true;
    }

    @Override // t0.AbstractC4836q
    public final boolean z0() {
        return false;
    }
}
