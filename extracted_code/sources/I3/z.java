package i3;

import android.content.Context;
import android.os.Build;
import android.view.Surface;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import eh.AbstractC3214b;

/* loaded from: classes.dex */
public final class z {

    /* renamed from: a, reason: collision with root package name */
    public final C3669e f46823a;

    /* renamed from: b, reason: collision with root package name */
    public final Context f46824b;

    /* renamed from: c, reason: collision with root package name */
    public w f46825c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f46826d;

    /* renamed from: e, reason: collision with root package name */
    public Surface f46827e;

    /* renamed from: f, reason: collision with root package name */
    public float f46828f;

    /* renamed from: g, reason: collision with root package name */
    public float f46829g;

    /* renamed from: h, reason: collision with root package name */
    public float f46830h;

    /* renamed from: i, reason: collision with root package name */
    public float f46831i;

    /* renamed from: j, reason: collision with root package name */
    public int f46832j;

    /* renamed from: k, reason: collision with root package name */
    public long f46833k;

    /* renamed from: l, reason: collision with root package name */
    public long f46834l;
    public long m;
    public long n;

    /* renamed from: o, reason: collision with root package name */
    public long f46835o;

    /* renamed from: p, reason: collision with root package name */
    public long f46836p;

    /* renamed from: q, reason: collision with root package name */
    public long f46837q;

    /* renamed from: r, reason: collision with root package name */
    public long f46838r;

    /* renamed from: s, reason: collision with root package name */
    public long f46839s;

    public z(Context context) {
        this.f46824b = context;
        C3669e c3669e = new C3669e();
        c3669e.f46707a = new C3668d();
        c3669e.f46708b = new C3668d();
        c3669e.f46710d = -9223372036854775807L;
        this.f46823a = c3669e;
        this.f46828f = -1.0f;
        this.f46831i = 1.0f;
        this.f46832j = 0;
    }

    public final void a() {
        Surface surface;
        if (Build.VERSION.SDK_INT < 30 || (surface = this.f46827e) == null || this.f46832j == Integer.MIN_VALUE || this.f46830h == BitmapDescriptorFactory.HUE_RED || !surface.isValid()) {
            return;
        }
        this.f46830h = BitmapDescriptorFactory.HUE_RED;
        AbstractC3214b.b(this.f46827e, BitmapDescriptorFactory.HUE_RED);
    }

    public final void b() {
        this.m = 0L;
        this.f46837q = -1L;
        this.n = -1L;
        this.f46833k = 0L;
        this.f46834l = 0L;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c() {
        /*
            r9 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 30
            if (r0 < r1) goto L8d
            android.view.Surface r0 = r9.f46827e
            if (r0 != 0) goto Lc
            goto L8d
        Lc:
            i3.e r0 = r9.f46823a
            i3.d r2 = r0.f46707a
            boolean r2 = r2.a()
            r3 = -1082130432(0xffffffffbf800000, float:-1.0)
            if (r2 == 0) goto L39
            i3.d r2 = r0.f46707a
            boolean r2 = r2.a()
            if (r2 == 0) goto L37
            i3.d r2 = r0.f46707a
            long r4 = r2.f46703e
            r6 = 0
            int r8 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r8 != 0) goto L2b
            goto L2e
        L2b:
            long r6 = r2.f46704f
            long r6 = r6 / r4
        L2e:
            double r4 = (double) r6
            r6 = 4741671816366391296(0x41cdcd6500000000, double:1.0E9)
            double r6 = r6 / r4
            float r2 = (float) r6
            goto L3b
        L37:
            r2 = r3
            goto L3b
        L39:
            float r2 = r9.f46828f
        L3b:
            float r4 = r9.f46829g
            int r5 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r5 != 0) goto L42
            goto L8d
        L42:
            int r5 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r5 == 0) goto L80
            int r3 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
            if (r3 == 0) goto L80
            i3.d r1 = r0.f46707a
            boolean r1 = r1.a()
            if (r1 == 0) goto L71
            i3.d r1 = r0.f46707a
            boolean r1 = r1.a()
            if (r1 == 0) goto L5f
            i3.d r0 = r0.f46707a
            long r0 = r0.f46704f
            goto L64
        L5f:
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
        L64:
            r3 = 5000000000(0x12a05f200, double:2.470328229E-314)
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 < 0) goto L71
            r0 = 1036831949(0x3dcccccd, float:0.1)
            goto L73
        L71:
            r0 = 1065353216(0x3f800000, float:1.0)
        L73:
            float r1 = r9.f46829g
            float r1 = r2 - r1
            float r1 = java.lang.Math.abs(r1)
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 < 0) goto L8d
            goto L87
        L80:
            if (r5 == 0) goto L83
            goto L87
        L83:
            int r0 = r0.f46711e
            if (r0 < r1) goto L8d
        L87:
            r9.f46829g = r2
            r0 = 0
            r9.d(r0)
        L8d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: i3.z.c():void");
    }

    public final void d(boolean z5) {
        Surface surface;
        float f6;
        if (Build.VERSION.SDK_INT < 30 || (surface = this.f46827e) == null || this.f46832j == Integer.MIN_VALUE || !surface.isValid()) {
            return;
        }
        if (this.f46826d) {
            float f10 = this.f46829g;
            if (f10 != -1.0f) {
                f6 = f10 * this.f46831i;
                if (z5 && this.f46830h == f6) {
                    return;
                }
                this.f46830h = f6;
                AbstractC3214b.b(this.f46827e, f6);
            }
        }
        f6 = BitmapDescriptorFactory.HUE_RED;
        if (z5) {
        }
        this.f46830h = f6;
        AbstractC3214b.b(this.f46827e, f6);
    }
}
