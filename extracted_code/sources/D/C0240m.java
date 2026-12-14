package D;

import C2.AbstractC0226t;
import M0.C0596o;
import S0.AbstractC0881p;
import android.content.Context;
import android.os.Build;
import android.widget.EdgeEffect;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import h0.H0;
import h0.InterfaceC3475b0;
import kotlin.Unit;
import q1.InterfaceC4633e;
import z0.C5367e;

/* renamed from: D.m, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0240m {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC4633e f2957a;

    /* renamed from: b, reason: collision with root package name */
    public long f2958b = 9205357640488583168L;

    /* renamed from: c, reason: collision with root package name */
    public final H f2959c;

    /* renamed from: d, reason: collision with root package name */
    public final InterfaceC3475b0 f2960d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f2961e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f2962f;

    /* renamed from: g, reason: collision with root package name */
    public long f2963g;

    /* renamed from: h, reason: collision with root package name */
    public long f2964h;

    /* renamed from: i, reason: collision with root package name */
    public final AbstractC0881p f2965i;

    public C0240m(Context context, InterfaceC4633e interfaceC4633e, long j10, I.b0 b0Var) {
        this.f2957a = interfaceC4633e;
        H h6 = new H(context, A0.M.y(j10));
        this.f2959c = h6;
        this.f2960d = androidx.compose.runtime.d.i(Unit.INSTANCE, h0.W.f45773c);
        this.f2961e = true;
        this.f2963g = 0L;
        this.f2964h = -1L;
        C0239l c0239l = new C0239l(0, this);
        C0596o c0596o = M0.J.f9948a;
        M0.O o3 = new M0.O(null, null, c0239l);
        this.f2965i = Build.VERSION.SDK_INT >= 31 ? new z0(o3, this, h6) : new N(o3, this, h6, b0Var);
    }

    public final void a() {
        boolean z5;
        H h6 = this.f2959c;
        EdgeEffect edgeEffect = h6.f2825d;
        boolean z6 = true;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            z5 = !edgeEffect.isFinished();
        } else {
            z5 = false;
        }
        EdgeEffect edgeEffect2 = h6.f2826e;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            z5 = !edgeEffect2.isFinished() || z5;
        }
        EdgeEffect edgeEffect3 = h6.f2827f;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            z5 = !edgeEffect3.isFinished() || z5;
        }
        EdgeEffect edgeEffect4 = h6.f2828g;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            if (edgeEffect4.isFinished() && !z5) {
                z6 = false;
            }
            z5 = z6;
        }
        if (z5) {
            d();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x0065, code lost:
    
        if (r4.invokeSuspend(kotlin.Unit.INSTANCE) == r6) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x013c, code lost:
    
        if (r4 == r6) goto L51;
     */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(long r18, F.E0 r20, Cj.c r21) {
        /*
            Method dump skipped, instructions count: 490
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: D.C0240m.b(long, F.E0, Cj.c):java.lang.Object");
    }

    public final long c() {
        long j10 = this.f2958b;
        if ((9223372034707292159L & j10) == 9205357640488583168L) {
            j10 = q1.s.e(this.f2963g);
        }
        float intBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32)) / Float.intBitsToFloat((int) (this.f2963g >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j10 & 4294967295L)) / Float.intBitsToFloat((int) (this.f2963g & 4294967295L));
        return (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32);
    }

    public final void d() {
        if (this.f2961e) {
            ((H0) this.f2960d).setValue(Unit.INSTANCE);
        }
    }

    public final float e(long j10) {
        float intBitsToFloat = Float.intBitsToFloat((int) (c() >> 32));
        int i10 = (int) (j10 & 4294967295L);
        float intBitsToFloat2 = Float.intBitsToFloat(i10) / Float.intBitsToFloat((int) (this.f2963g & 4294967295L));
        EdgeEffect b7 = this.f2959c.b();
        float f6 = -intBitsToFloat2;
        float f10 = 1 - intBitsToFloat;
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 31) {
            f6 = AbstractC0226t.j(b7, f6, f10);
        } else {
            b7.onPull(f6, f10);
        }
        return (i11 >= 31 ? AbstractC0226t.d(b7) : 0.0f) == BitmapDescriptorFactory.HUE_RED ? Float.intBitsToFloat((int) (4294967295L & this.f2963g)) * (-f6) : Float.intBitsToFloat(i10);
    }

    public final float f(long j10) {
        float intBitsToFloat = Float.intBitsToFloat((int) (c() & 4294967295L));
        int i10 = (int) (j10 >> 32);
        float intBitsToFloat2 = Float.intBitsToFloat(i10) / Float.intBitsToFloat((int) (this.f2963g >> 32));
        EdgeEffect c2 = this.f2959c.c();
        float f6 = 1 - intBitsToFloat;
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 31) {
            intBitsToFloat2 = AbstractC0226t.j(c2, intBitsToFloat2, f6);
        } else {
            c2.onPull(intBitsToFloat2, f6);
        }
        return (i11 >= 31 ? AbstractC0226t.d(c2) : 0.0f) == BitmapDescriptorFactory.HUE_RED ? Float.intBitsToFloat((int) (this.f2963g >> 32)) * intBitsToFloat2 : Float.intBitsToFloat(i10);
    }

    public final float g(long j10) {
        float intBitsToFloat = Float.intBitsToFloat((int) (c() & 4294967295L));
        int i10 = (int) (j10 >> 32);
        float intBitsToFloat2 = Float.intBitsToFloat(i10) / Float.intBitsToFloat((int) (this.f2963g >> 32));
        EdgeEffect d7 = this.f2959c.d();
        float f6 = -intBitsToFloat2;
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 31) {
            f6 = AbstractC0226t.j(d7, f6, intBitsToFloat);
        } else {
            d7.onPull(f6, intBitsToFloat);
        }
        return (i11 >= 31 ? AbstractC0226t.d(d7) : 0.0f) == BitmapDescriptorFactory.HUE_RED ? Float.intBitsToFloat((int) (this.f2963g >> 32)) * (-f6) : Float.intBitsToFloat(i10);
    }

    public final float h(long j10) {
        float intBitsToFloat = Float.intBitsToFloat((int) (c() >> 32));
        int i10 = (int) (j10 & 4294967295L);
        float intBitsToFloat2 = Float.intBitsToFloat(i10) / Float.intBitsToFloat((int) (this.f2963g & 4294967295L));
        EdgeEffect e10 = this.f2959c.e();
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 31) {
            intBitsToFloat2 = AbstractC0226t.j(e10, intBitsToFloat2, intBitsToFloat);
        } else {
            e10.onPull(intBitsToFloat2, intBitsToFloat);
        }
        return (i11 >= 31 ? AbstractC0226t.d(e10) : 0.0f) == BitmapDescriptorFactory.HUE_RED ? Float.intBitsToFloat((int) (this.f2963g & 4294967295L)) * intBitsToFloat2 : Float.intBitsToFloat(i10);
    }

    public final void i(long j10) {
        boolean a2 = C5367e.a(this.f2963g, 0L);
        boolean a10 = C5367e.a(j10, this.f2963g);
        this.f2963g = j10;
        if (!a10) {
            long R5 = (Mj.a.R(Float.intBitsToFloat((int) (j10 & 4294967295L))) & 4294967295L) | (Mj.a.R(Float.intBitsToFloat((int) (j10 >> 32))) << 32);
            H h6 = this.f2959c;
            h6.f2824c = R5;
            EdgeEffect edgeEffect = h6.f2825d;
            if (edgeEffect != null) {
                edgeEffect.setSize((int) (R5 >> 32), (int) (R5 & 4294967295L));
            }
            EdgeEffect edgeEffect2 = h6.f2826e;
            if (edgeEffect2 != null) {
                edgeEffect2.setSize((int) (R5 >> 32), (int) (R5 & 4294967295L));
            }
            EdgeEffect edgeEffect3 = h6.f2827f;
            if (edgeEffect3 != null) {
                edgeEffect3.setSize((int) (R5 & 4294967295L), (int) (R5 >> 32));
            }
            EdgeEffect edgeEffect4 = h6.f2828g;
            if (edgeEffect4 != null) {
                edgeEffect4.setSize((int) (R5 & 4294967295L), (int) (R5 >> 32));
            }
            EdgeEffect edgeEffect5 = h6.f2829h;
            if (edgeEffect5 != null) {
                edgeEffect5.setSize((int) (R5 >> 32), (int) (R5 & 4294967295L));
            }
            EdgeEffect edgeEffect6 = h6.f2830i;
            if (edgeEffect6 != null) {
                edgeEffect6.setSize((int) (R5 >> 32), (int) (R5 & 4294967295L));
            }
            EdgeEffect edgeEffect7 = h6.f2831j;
            if (edgeEffect7 != null) {
                edgeEffect7.setSize((int) (R5 & 4294967295L), (int) (R5 >> 32));
            }
            EdgeEffect edgeEffect8 = h6.f2832k;
            if (edgeEffect8 != null) {
                edgeEffect8.setSize((int) (4294967295L & R5), (int) (R5 >> 32));
            }
        }
        if (a2 || a10) {
            return;
        }
        a();
    }
}
