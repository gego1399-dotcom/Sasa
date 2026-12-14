package T0;

import android.view.ViewParent;
import androidx.compose.ui.platform.AndroidComposeView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import q1.AbstractC4635g;
import q1.InterfaceC4633e;
import z0.C5364b;

/* loaded from: classes3.dex */
public final class D0 implements S0.s0 {

    /* renamed from: a, reason: collision with root package name */
    public D0.c f15191a;

    /* renamed from: b, reason: collision with root package name */
    public final A0.A f15192b;

    /* renamed from: c, reason: collision with root package name */
    public final AndroidComposeView f15193c;

    /* renamed from: d, reason: collision with root package name */
    public Function2 f15194d;

    /* renamed from: e, reason: collision with root package name */
    public Function0 f15195e;

    /* renamed from: f, reason: collision with root package name */
    public long f15196f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f15197g;

    /* renamed from: i, reason: collision with root package name */
    public float[] f15199i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f15200j;
    public int n;

    /* renamed from: p, reason: collision with root package name */
    public A0.M f15204p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f15205q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f15206r;

    /* renamed from: t, reason: collision with root package name */
    public boolean f15208t;

    /* renamed from: h, reason: collision with root package name */
    public final float[] f15198h = A0.F.a();

    /* renamed from: k, reason: collision with root package name */
    public InterfaceC4633e f15201k = AbstractC4635g.a();

    /* renamed from: l, reason: collision with root package name */
    public q1.t f15202l = q1.t.f54259a;
    public final C0.b m = new C0.b();

    /* renamed from: o, reason: collision with root package name */
    public long f15203o = A0.W.f283b;

    /* renamed from: s, reason: collision with root package name */
    public boolean f15207s = true;
    public final A.P u = new A.P(20, this);

    public D0(D0.c cVar, A0.A a2, AndroidComposeView androidComposeView, Function2 function2, Function0 function0) {
        this.f15191a = cVar;
        this.f15192b = a2;
        this.f15193c = androidComposeView;
        this.f15194d = function2;
        this.f15195e = function0;
        long j10 = Integer.MAX_VALUE;
        this.f15196f = (j10 & 4294967295L) | (j10 << 32);
    }

    public final float[] a() {
        float[] fArr = this.f15199i;
        if (fArr == null) {
            fArr = A0.F.a();
            this.f15199i = fArr;
        }
        if (this.f15206r) {
            this.f15206r = false;
            float[] b7 = b();
            if (this.f15207s) {
                return b7;
            }
            if (!AbstractC0939y0.j(b7, fArr)) {
                fArr[0] = Float.NaN;
                return null;
            }
        } else if (Float.isNaN(fArr[0])) {
            return null;
        }
        return fArr;
    }

    public final float[] b() {
        boolean z5 = this.f15205q;
        float[] fArr = this.f15198h;
        if (z5) {
            D0.c cVar = this.f15191a;
            long j10 = cVar.f3076v;
            D0.e eVar = cVar.f3058a;
            if ((9223372034707292159L & j10) == 9205357640488583168L) {
                j10 = q1.s.e(q1.s.k(this.f15196f));
            }
            float intBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32));
            float intBitsToFloat2 = Float.intBitsToFloat((int) (j10 & 4294967295L));
            float G5 = eVar.G();
            float E10 = eVar.E();
            float I10 = eVar.I();
            float g8 = eVar.g();
            float i10 = eVar.i();
            float x10 = eVar.x();
            float L10 = eVar.L();
            double d7 = I10 * 0.017453292519943295d;
            float sin = (float) Math.sin(d7);
            float cos = (float) Math.cos(d7);
            float f6 = -sin;
            float f10 = (E10 * cos) - (1.0f * sin);
            float f11 = (1.0f * cos) + (E10 * sin);
            double d8 = g8 * 0.017453292519943295d;
            float sin2 = (float) Math.sin(d8);
            float cos2 = (float) Math.cos(d8);
            float f12 = -sin2;
            float f13 = sin * sin2;
            float f14 = sin * cos2;
            float f15 = cos * sin2;
            float f16 = cos * cos2;
            float f17 = (f11 * sin2) + (G5 * cos2);
            float f18 = (f11 * cos2) + ((-G5) * sin2);
            double d10 = i10 * 0.017453292519943295d;
            float sin3 = (float) Math.sin(d10);
            float cos3 = (float) Math.cos(d10);
            float f19 = -sin3;
            float f20 = (cos3 * f13) + (f19 * cos2);
            float f21 = ((f13 * sin3) + (cos2 * cos3)) * x10;
            float f22 = sin3 * cos * x10;
            float f23 = ((sin3 * f14) + (cos3 * f12)) * x10;
            float f24 = f20 * L10;
            float f25 = cos * cos3 * L10;
            float f26 = ((cos3 * f14) + (f19 * f12)) * L10;
            float f27 = f15 * 1.0f;
            float f28 = f6 * 1.0f;
            float f29 = f16 * 1.0f;
            if (fArr.length >= 16) {
                fArr[0] = f21;
                fArr[1] = f22;
                fArr[2] = f23;
                fArr[3] = 0.0f;
                fArr[4] = f24;
                fArr[5] = f25;
                fArr[6] = f26;
                fArr[7] = 0.0f;
                fArr[8] = f27;
                fArr[9] = f28;
                fArr[10] = f29;
                fArr[11] = 0.0f;
                float f30 = -intBitsToFloat;
                fArr[12] = ((f21 * f30) - (intBitsToFloat2 * f24)) + f17 + intBitsToFloat;
                fArr[13] = ((f22 * f30) - (intBitsToFloat2 * f25)) + f10 + intBitsToFloat2;
                fArr[14] = ((f30 * f23) - (intBitsToFloat2 * f26)) + f18;
                fArr[15] = 1.0f;
            }
            this.f15205q = false;
            this.f15207s = A0.M.o(fArr);
        }
        return fArr;
    }

    public final long c(long j10, boolean z5) {
        float[] b7;
        if (z5) {
            b7 = a();
            if (b7 == null) {
                return 9187343241974906880L;
            }
        } else {
            b7 = b();
        }
        return this.f15207s ? j10 : A0.F.b(j10, b7);
    }

    public final void d(long j10) {
        AndroidComposeView androidComposeView = this.f15193c;
        if (androidComposeView.f21063f) {
            androidComposeView.I(-4.0f);
        }
        D0.c cVar = this.f15191a;
        if (!q1.n.a(cVar.f3075t, j10)) {
            cVar.f3075t = j10;
            cVar.f3058a.f((int) (j10 >> 32), (int) (j10 & 4294967295L), cVar.u);
        }
        ViewParent parent = androidComposeView.getParent();
        if (parent != null) {
            parent.onDescendantInvalidated(androidComposeView, androidComposeView);
        }
    }

    public final void e(long j10) {
        if (q1.r.a(j10, this.f15196f)) {
            return;
        }
        AndroidComposeView androidComposeView = this.f15193c;
        if (androidComposeView.f21063f) {
            androidComposeView.I(-4.0f);
        }
        this.f15196f = j10;
        if (this.f15200j || this.f15197g) {
            return;
        }
        androidComposeView.invalidate();
        if (true != this.f15200j) {
            this.f15200j = true;
            androidComposeView.t(this, true);
        }
    }

    public final void f() {
        if (this.f15200j) {
            if (!A0.W.a(this.f15203o, A0.W.f283b) && !q1.r.a(this.f15191a.u, this.f15196f)) {
                D0.c cVar = this.f15191a;
                float b7 = A0.W.b(this.f15203o) * ((int) (this.f15196f >> 32));
                float c2 = A0.W.c(this.f15203o) * ((int) (this.f15196f & 4294967295L));
                long floatToRawIntBits = (Float.floatToRawIntBits(c2) & 4294967295L) | (Float.floatToRawIntBits(b7) << 32);
                if (!C5364b.b(cVar.f3076v, floatToRawIntBits)) {
                    cVar.f3076v = floatToRawIntBits;
                    cVar.f3058a.D(floatToRawIntBits);
                }
            }
            D0.c cVar2 = this.f15191a;
            InterfaceC4633e interfaceC4633e = this.f15201k;
            q1.t tVar = this.f15202l;
            long j10 = this.f15196f;
            long j11 = cVar2.u;
            D0.e eVar = cVar2.f3058a;
            if (!q1.r.a(j11, j10)) {
                cVar2.u = j10;
                long j12 = cVar2.f3075t;
                eVar.f((int) (j12 >> 32), (int) (4294967295L & j12), j10);
                if (cVar2.f3066i == 9205357640488583168L) {
                    cVar2.f3064g = true;
                    cVar2.a();
                }
            }
            cVar2.f3059b = interfaceC4633e;
            cVar2.f3060c = tVar;
            cVar2.f3061d = this.u;
            eVar.w(interfaceC4633e, tVar, cVar2, cVar2.f3062e);
            if (this.f15200j) {
                this.f15200j = false;
                this.f15193c.t(this, false);
            }
        }
    }

    @Override // S0.s0
    public final void invalidate() {
        if (this.f15200j || this.f15197g) {
            return;
        }
        AndroidComposeView androidComposeView = this.f15193c;
        androidComposeView.invalidate();
        if (true != this.f15200j) {
            this.f15200j = true;
            androidComposeView.t(this, true);
        }
    }
}
