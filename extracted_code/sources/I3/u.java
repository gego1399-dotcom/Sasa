package i3;

import C2.I;
import C2.P;
import android.content.Context;
import android.os.SystemClock;
import android.view.Surface;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;

/* loaded from: classes.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    public final C3675k f46802a;

    /* renamed from: b, reason: collision with root package name */
    public final z f46803b;

    /* renamed from: c, reason: collision with root package name */
    public final long f46804c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f46805d;

    /* renamed from: g, reason: collision with root package name */
    public long f46808g;

    /* renamed from: j, reason: collision with root package name */
    public boolean f46811j;
    public boolean m;
    public boolean n;

    /* renamed from: e, reason: collision with root package name */
    public int f46806e = 0;

    /* renamed from: f, reason: collision with root package name */
    public long f46807f = -9223372036854775807L;

    /* renamed from: h, reason: collision with root package name */
    public long f46809h = -9223372036854775807L;

    /* renamed from: i, reason: collision with root package name */
    public long f46810i = -9223372036854775807L;

    /* renamed from: k, reason: collision with root package name */
    public float f46812k = 1.0f;

    /* renamed from: l, reason: collision with root package name */
    public I f46813l = I.f2278a;

    public u(Context context, C3675k c3675k, long j10) {
        this.f46802a = c3675k;
        this.f46804c = j10;
        this.f46803b = new z(context);
    }

    /* JADX WARN: Code restructure failed: missing block: B:137:0x015a, code lost:
    
        if (r3 > 100000) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x016a, code lost:
    
        if (r33 >= r37) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x0080, code lost:
    
        if ((r9 == 0 ? false : r7.f46705g[(int) ((r9 - 1) % 15)]) != false) goto L24;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:50:0x017a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x017b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int a(long r31, long r33, long r35, long r37, boolean r39, boolean r40, Hh.G r41) {
        /*
            Method dump skipped, instructions count: 712
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: i3.u.a(long, long, long, long, boolean, boolean, Hh.G):int");
    }

    public final boolean b(boolean z5) {
        if (z5 && (this.f46806e == 3 || (!this.m && this.n))) {
            this.f46810i = -9223372036854775807L;
            return true;
        }
        if (this.f46810i == -9223372036854775807L) {
            return false;
        }
        this.f46813l.getClass();
        if (SystemClock.elapsedRealtime() < this.f46810i) {
            return true;
        }
        this.f46810i = -9223372036854775807L;
        return false;
    }

    public final void c(boolean z5) {
        long j10;
        this.f46811j = z5;
        long j11 = this.f46804c;
        if (j11 > 0) {
            this.f46813l.getClass();
            j10 = SystemClock.elapsedRealtime() + j11;
        } else {
            j10 = -9223372036854775807L;
        }
        this.f46810i = j10;
    }

    public final void d() {
        this.f46805d = true;
        this.f46813l.getClass();
        this.f46808g = P.Q(SystemClock.elapsedRealtime());
        z zVar = this.f46803b;
        zVar.f46826d = true;
        zVar.b();
        w a2 = w.a(zVar.f46824b);
        zVar.f46825c = a2;
        if (a2 != null) {
            a2.b();
        }
        zVar.d(false);
    }

    public final void e(int i10) {
        if (i10 == 0) {
            this.f46806e = 1;
        } else if (i10 == 1) {
            this.f46806e = 0;
        } else {
            if (i10 != 2) {
                throw new IllegalStateException();
            }
            this.f46806e = Math.min(this.f46806e, 2);
        }
        this.f46803b.b();
    }

    public final void f(float f6) {
        z zVar = this.f46803b;
        zVar.f46828f = f6;
        C3669e c3669e = zVar.f46823a;
        c3669e.f46707a.c();
        c3669e.f46708b.c();
        c3669e.f46709c = false;
        c3669e.f46710d = -9223372036854775807L;
        c3669e.f46711e = 0;
        zVar.c();
    }

    public final void g(Surface surface) {
        this.m = surface != null;
        this.n = false;
        z zVar = this.f46803b;
        if (zVar.f46827e != surface) {
            zVar.a();
            zVar.f46827e = surface;
            zVar.d(true);
        }
        this.f46806e = Math.min(this.f46806e, 1);
    }

    public final void h(float f6) {
        P4.y.k(f6 > BitmapDescriptorFactory.HUE_RED);
        if (f6 == this.f46812k) {
            return;
        }
        this.f46812k = f6;
        z zVar = this.f46803b;
        zVar.f46831i = f6;
        zVar.d(false);
    }
}
