package F;

import B.C0167w;
import C2.AbstractC0226t;
import D.C0229b;
import D.C0240m;
import M0.C0596o;
import S0.AbstractC0880o;
import S0.AbstractC0882q;
import S0.InterfaceC0878m;
import a1.AbstractC1110j;
import a1.C1101a;
import a1.C1111k;
import a1.InterfaceC1098A;
import android.os.Build;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import android.widget.EdgeEffect;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import q1.InterfaceC4633e;
import z0.C5364b;

/* loaded from: classes3.dex */
public final class y0 extends I implements K0.d, S0.D0, InterfaceC0878m {

    /* renamed from: A, reason: collision with root package name */
    public C0343l f4766A;

    /* renamed from: B, reason: collision with root package name */
    public final L0.d f4767B;

    /* renamed from: C, reason: collision with root package name */
    public final C0348n0 f4768C;

    /* renamed from: D, reason: collision with root package name */
    public final C0343l f4769D;

    /* renamed from: E, reason: collision with root package name */
    public final F0 f4770E;

    /* renamed from: F, reason: collision with root package name */
    public final C0359t0 f4771F;

    /* renamed from: G, reason: collision with root package name */
    public final C0335h f4772G;

    /* renamed from: H, reason: collision with root package name */
    public B.F f4773H;

    /* renamed from: I, reason: collision with root package name */
    public C0363v0 f4774I;

    /* renamed from: J, reason: collision with root package name */
    public C0336h0 f4775J;

    /* renamed from: z, reason: collision with root package name */
    public C0240m f4776z;

    public y0(C0240m c0240m, C0343l c0343l, EnumC0338i0 enumC0338i0, z0 z0Var, G.j jVar, boolean z5, boolean z6) {
        super(androidx.compose.foundation.gestures.a.f20712a, z5, jVar, enumC0338i0);
        this.f4776z = c0240m;
        this.f4766A = c0343l;
        L0.d dVar = new L0.d();
        this.f4767B = dVar;
        C0348n0 c0348n0 = new C0348n0();
        c0348n0.f4714o = z5;
        K0(c0348n0);
        this.f4768C = c0348n0;
        C0343l c0343l2 = new C0343l(new C0167w(new A.s0(androidx.compose.foundation.gestures.a.f20715d)));
        this.f4769D = c0343l2;
        C0240m c0240m2 = this.f4776z;
        C0343l c0343l3 = this.f4766A;
        F0 f02 = new F0(z0Var, c0240m2, c0343l3 == null ? c0343l2 : c0343l3, enumC0338i0, z6, dVar, this, new B.I(7, this));
        this.f4770E = f02;
        C0359t0 c0359t0 = new C0359t0(f02, z5);
        this.f4771F = c0359t0;
        C0335h c0335h = new C0335h(enumC0338i0, f02, z6);
        K0(c0335h);
        this.f4772G = c0335h;
        K0(new L0.g(c0359t0, dVar));
        K0(new y0.x(2, 4, null));
        M.f fVar = new M.f();
        fVar.f9930o = c0335h;
        K0(fVar);
        B9.e eVar = new B9.e(8, this);
        D.L l10 = new D.L();
        l10.f2842o = eVar;
        K0(l10);
    }

    @Override // t0.AbstractC4836q
    public final void C0() {
        if (this.n) {
            InterfaceC4633e interfaceC4633e = AbstractC0880o.g(this).f20970x;
            C0343l c0343l = this.f4769D;
            c0343l.getClass();
            c0343l.f4700a = new C0167w(new A.s0(interfaceC4633e));
        }
        C0336h0 c0336h0 = this.f4775J;
        if (c0336h0 != null) {
            c0336h0.f4677d = AbstractC0880o.g(this).f20970x;
        }
    }

    @Override // K0.d
    public final boolean L(KeyEvent keyEvent) {
        return false;
    }

    @Override // F.I
    public final Object R0(G g8, H h6) {
        D.f0 f0Var = D.f0.f2908b;
        F0 f02 = this.f4770E;
        Object f6 = f02.f(f0Var, new A.F(g8, f02, (Continuation) null, 7), h6);
        return f6 == Bj.h.getCOROUTINE_SUSPENDED() ? f6 : Unit.INSTANCE;
    }

    @Override // F.I
    public final void S0(long j10) {
    }

    @Override // F.I
    public final void T0(long j10) {
        dl.J.x(this.f4767B.c(), null, null, new C0363v0(this, j10, null, 0), 3);
    }

    @Override // F.I
    public final boolean U0() {
        F0 f02 = this.f4770E;
        if (f02.f4515a.b()) {
            return true;
        }
        C0240m c0240m = f02.f4516b;
        if (c0240m == null) {
            return false;
        }
        D.H h6 = c0240m.f2959c;
        EdgeEffect edgeEffect = h6.f2825d;
        if (edgeEffect != null) {
            if ((Build.VERSION.SDK_INT >= 31 ? AbstractC0226t.d(edgeEffect) : 0.0f) != BitmapDescriptorFactory.HUE_RED) {
                return true;
            }
        }
        EdgeEffect edgeEffect2 = h6.f2826e;
        if (edgeEffect2 != null) {
            if ((Build.VERSION.SDK_INT >= 31 ? AbstractC0226t.d(edgeEffect2) : 0.0f) != BitmapDescriptorFactory.HUE_RED) {
                return true;
            }
        }
        EdgeEffect edgeEffect3 = h6.f2827f;
        if (edgeEffect3 != null) {
            if ((Build.VERSION.SDK_INT >= 31 ? AbstractC0226t.d(edgeEffect3) : 0.0f) != BitmapDescriptorFactory.HUE_RED) {
                return true;
            }
        }
        EdgeEffect edgeEffect4 = h6.f2828g;
        if (edgeEffect4 != null) {
            return (Build.VERSION.SDK_INT >= 31 ? AbstractC0226t.d(edgeEffect4) : 0.0f) != BitmapDescriptorFactory.HUE_RED;
        }
        return false;
    }

    @Override // K0.d
    public final boolean V(KeyEvent keyEvent) {
        long floatToRawIntBits;
        int floatToRawIntBits2;
        if (!this.f4540s) {
            return false;
        }
        if ((!K0.a.a(K0.c.E(keyEvent), K0.a.n) && !K0.a.a(Zl.b.c(keyEvent.getKeyCode()), K0.a.m)) || K0.c.F(keyEvent) != 2 || keyEvent.isCtrlPressed()) {
            return false;
        }
        EnumC0338i0 enumC0338i0 = this.f4770E.f4518d;
        EnumC0338i0 enumC0338i02 = EnumC0338i0.f4684a;
        C0335h c0335h = this.f4772G;
        if (enumC0338i0 == enumC0338i02) {
            int i10 = (int) (c0335h.f4672v & 4294967295L);
            float f6 = K0.a.a(Zl.b.c(keyEvent.getKeyCode()), K0.a.m) ? i10 : -i10;
            floatToRawIntBits = Float.floatToRawIntBits(BitmapDescriptorFactory.HUE_RED);
            floatToRawIntBits2 = Float.floatToRawIntBits(f6);
        } else {
            int i11 = (int) (c0335h.f4672v >> 32);
            floatToRawIntBits = Float.floatToRawIntBits(K0.a.a(Zl.b.c(keyEvent.getKeyCode()), K0.a.m) ? i11 : -i11);
            floatToRawIntBits2 = Float.floatToRawIntBits(BitmapDescriptorFactory.HUE_RED);
        }
        dl.J.x(y0(), null, null, new C0363v0(this, (floatToRawIntBits << 32) | (floatToRawIntBits2 & 4294967295L), null, 1), 3);
        return true;
    }

    public final void W0(C0240m c0240m, C0343l c0343l, EnumC0338i0 enumC0338i0, z0 z0Var, G.j jVar, boolean z5, boolean z6) {
        boolean z10;
        boolean z11 = true;
        boolean z12 = false;
        if (this.f4540s != z5) {
            this.f4771F.f4728b = z5;
            this.f4768C.f4714o = z5;
            z10 = true;
        } else {
            z10 = false;
        }
        C0343l c0343l2 = c0343l == null ? this.f4769D : c0343l;
        F0 f02 = this.f4770E;
        if (!Intrinsics.areEqual(f02.f4515a, z0Var)) {
            f02.f4515a = z0Var;
            z12 = true;
        }
        f02.f4516b = c0240m;
        if (f02.f4518d != enumC0338i0) {
            f02.f4518d = enumC0338i0;
            z12 = true;
        }
        if (f02.f4519e != z6) {
            f02.f4519e = z6;
        } else {
            z11 = z12;
        }
        f02.f4517c = c0343l2;
        f02.f4520f = this.f4767B;
        C0335h c0335h = this.f4772G;
        c0335h.f4666o = enumC0338i0;
        c0335h.f4668q = z6;
        this.f4776z = c0240m;
        this.f4766A = c0343l;
        Z z13 = androidx.compose.foundation.gestures.a.f20712a;
        EnumC0338i0 enumC0338i02 = f02.f4518d;
        EnumC0338i0 enumC0338i03 = EnumC0338i0.f4684a;
        if (enumC0338i02 != enumC0338i03) {
            enumC0338i03 = EnumC0338i0.f4685b;
        }
        V0(z13, z5, jVar, enumC0338i03, z11);
        if (z10) {
            this.f4773H = null;
            this.f4774I = null;
            AbstractC0882q.k(this);
        }
    }

    @Override // S0.InterfaceC0879n, S0.z0
    public final void b() {
        X();
        if (this.n) {
            InterfaceC4633e interfaceC4633e = AbstractC0880o.g(this).f20970x;
            C0343l c0343l = this.f4769D;
            c0343l.getClass();
            c0343l.f4700a = new C0167w(new A.s0(interfaceC4633e));
        }
        C0336h0 c0336h0 = this.f4775J;
        if (c0336h0 != null) {
            c0336h0.f4677d = AbstractC0880o.g(this).f20970x;
        }
    }

    @Override // F.I, S0.z0
    public final void f(C0596o c0596o, M0.p pVar, long j10) {
        long j11;
        List list = c0596o.f10011a;
        int size = list.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                break;
            }
            if (((Boolean) this.f4539r.invoke((M0.w) list.get(i10))).booleanValue()) {
                super.f(c0596o, pVar, j10);
                break;
            }
            i10++;
        }
        if (this.f4540s) {
            if (pVar == M0.p.f10016a && c0596o.f10015e == 6) {
                if (this.f4775J == null) {
                    this.f4775J = new C0336h0(this.f4770E, new A.s0(29, ViewConfiguration.get(AbstractC0882q.q(this).getContext())), new C0361u0(2, this, y0.class, "onWheelScrollStopped", "onWheelScrollStopped-TH1AsA0(J)V", 4, 0), AbstractC0880o.g(this).f20970x);
                }
                C0336h0 c0336h0 = this.f4775J;
                if (c0336h0 != null) {
                    dl.G y02 = y0();
                    if (c0336h0.f4680g == null) {
                        c0336h0.f4680g = dl.J.x(y02, null, null, new C0229b(c0336h0, (Continuation) null, 4), 3);
                    }
                }
            }
            C0336h0 c0336h02 = this.f4775J;
            if (c0336h02 == null || pVar != M0.p.f10017b) {
                return;
            }
            int i11 = c0596o.f10015e;
            List list2 = c0596o.f10011a;
            if (i11 == 6) {
                List list3 = list2;
                int size2 = list3.size();
                for (int i12 = 0; i12 < size2; i12++) {
                    if (((M0.w) list2.get(i12)).b()) {
                        return;
                    }
                }
                A.s0 s0Var = c0336h02.f4675b;
                InterfaceC4633e interfaceC4633e = c0336h02.f4677d;
                ViewConfiguration viewConfiguration = (ViewConfiguration) s0Var.f200b;
                int i13 = Build.VERSION.SDK_INT;
                float f6 = -(i13 > 26 ? viewConfiguration.getScaledVerticalScrollFactor() : interfaceC4633e.i0(64));
                float f10 = -(i13 > 26 ? viewConfiguration.getScaledHorizontalScrollFactor() : interfaceC4633e.i0(64));
                C5364b c5364b = new C5364b(0L);
                int size3 = list3.size();
                int i14 = 0;
                while (true) {
                    j11 = c5364b.f58658a;
                    if (i14 >= size3) {
                        break;
                    }
                    c5364b = new C5364b(C5364b.f(j11, ((M0.w) list2.get(i14)).f10035j));
                    i14++;
                }
                long floatToRawIntBits = (Float.floatToRawIntBits(Float.intBitsToFloat((int) (j11 >> 32)) * f10) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (j11 & 4294967295L)) * f6) & 4294967295L);
                F0 f02 = c0336h02.f4674a;
                float g8 = f02.g(f02.e(floatToRawIntBits));
                if ((g8 > BitmapDescriptorFactory.HUE_RED ? 1 : (g8 == BitmapDescriptorFactory.HUE_RED ? 0 : -1)) == 0 ? false : (g8 > BitmapDescriptorFactory.HUE_RED ? 1 : (g8 == BitmapDescriptorFactory.HUE_RED ? 0 : -1)) > 0 ? f02.f4515a.d() : f02.f4515a.c() ? !(c0336h02.f4678e.n(new Y(floatToRawIntBits, ((M0.w) CollectionsKt.J(list2)).f10027b, false)) instanceof fl.o) : c0336h02.f4679f) {
                    int size4 = list3.size();
                    for (int i15 = 0; i15 < size4; i15++) {
                        ((M0.w) list2.get(i15)).a();
                    }
                }
            }
        }
    }

    @Override // S0.D0
    public final void o(InterfaceC1098A interfaceC1098A) {
        if (this.f4540s && (this.f4773H == null || this.f4774I == null)) {
            this.f4773H = new B.F(1, this);
            this.f4774I = new C0363v0(this, null);
        }
        B.F f6 = this.f4773H;
        if (f6 != null) {
            Rj.x[] xVarArr = a1.x.f19737a;
            ((C1111k) interfaceC1098A).s(AbstractC1110j.f19635d, new C1101a(null, f6));
        }
        C0363v0 c0363v0 = this.f4774I;
        if (c0363v0 != null) {
            Rj.x[] xVarArr2 = a1.x.f19737a;
            ((C1111k) interfaceC1098A).s(AbstractC1110j.f19636e, c0363v0);
        }
    }

    @Override // t0.AbstractC4836q
    public final boolean z0() {
        return false;
    }
}
