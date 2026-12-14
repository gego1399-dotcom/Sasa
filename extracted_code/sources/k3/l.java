package k3;

import C2.M;
import R3.C0782a;
import R3.C0784c;
import R3.C0785d;
import Rh.J;
import android.net.Uri;
import hd.l0;
import java.util.ArrayList;
import java.util.HashMap;
import l3.C4131a;
import q3.C4639b;
import r3.C4693b;

/* loaded from: classes.dex */
public final class l implements q {

    /* renamed from: g, reason: collision with root package name */
    public static final int[] f50476g = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 16, 15, 14, 17, 18, 19, 20, 21};

    /* renamed from: h, reason: collision with root package name */
    public static final J f50477h = new J(new io.sentry.android.core.performance.d(4));

    /* renamed from: i, reason: collision with root package name */
    public static final J f50478i = new J(new io.sentry.android.core.performance.d(5));

    /* renamed from: b, reason: collision with root package name */
    public l0 f50479b;

    /* renamed from: e, reason: collision with root package name */
    public int f50482e;

    /* renamed from: f, reason: collision with root package name */
    public int f50483f;

    /* renamed from: d, reason: collision with root package name */
    public io.sentry.util.g f50481d = new io.sentry.util.g(2);

    /* renamed from: c, reason: collision with root package name */
    public boolean f50480c = true;

    @Override // k3.q
    public final void a(io.sentry.util.g gVar) {
        synchronized (this) {
            this.f50481d = gVar;
        }
    }

    @Override // k3.q
    public final void b() {
        synchronized (this) {
        }
    }

    @Override // k3.q
    public final void c(boolean z5) {
        synchronized (this) {
            this.f50480c = z5;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002b A[Catch: all -> 0x002f, TryCatch #0 {all -> 0x002f, blocks: (B:3:0x0001, B:5:0x0015, B:8:0x001c, B:9:0x0024, B:11:0x002b, B:12:0x0031, B:15:0x0039, B:18:0x003f, B:21:0x0045, B:23:0x0048, B:27:0x004b), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003f A[Catch: all -> 0x002f, TryCatch #0 {all -> 0x002f, blocks: (B:3:0x0001, B:5:0x0015, B:8:0x001c, B:9:0x0024, B:11:0x002b, B:12:0x0031, B:15:0x0039, B:18:0x003f, B:21:0x0045, B:23:0x0048, B:27:0x004b), top: B:2:0x0001 }] */
    @Override // k3.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized k3.n[] d(android.net.Uri r7, java.util.Map r8) {
        /*
            r6 = this;
            monitor-enter(r6)
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L2f
            int[] r1 = k3.l.f50476g     // Catch: java.lang.Throwable -> L2f
            r2 = 21
            r0.<init>(r2)     // Catch: java.lang.Throwable -> L2f
            java.lang.String r3 = "Content-Type"
            java.lang.Object r8 = r8.get(r3)     // Catch: java.lang.Throwable -> L2f
            java.util.List r8 = (java.util.List) r8     // Catch: java.lang.Throwable -> L2f
            r3 = 0
            if (r8 == 0) goto L23
            boolean r4 = r8.isEmpty()     // Catch: java.lang.Throwable -> L2f
            if (r4 == 0) goto L1c
            goto L23
        L1c:
            java.lang.Object r8 = r8.get(r3)     // Catch: java.lang.Throwable -> L2f
            java.lang.String r8 = (java.lang.String) r8     // Catch: java.lang.Throwable -> L2f
            goto L24
        L23:
            r8 = 0
        L24:
            int r8 = za.f.h0(r8)     // Catch: java.lang.Throwable -> L2f
            r4 = -1
            if (r8 == r4) goto L31
            r6.f(r8, r0)     // Catch: java.lang.Throwable -> L2f
            goto L31
        L2f:
            r7 = move-exception
            goto L55
        L31:
            int r7 = za.f.i0(r7)     // Catch: java.lang.Throwable -> L2f
            if (r7 == r4) goto L3c
            if (r7 == r8) goto L3c
            r6.f(r7, r0)     // Catch: java.lang.Throwable -> L2f
        L3c:
            r4 = r3
        L3d:
            if (r4 >= r2) goto L4b
            r5 = r1[r4]     // Catch: java.lang.Throwable -> L2f
            if (r5 == r8) goto L48
            if (r5 == r7) goto L48
            r6.f(r5, r0)     // Catch: java.lang.Throwable -> L2f
        L48:
            int r4 = r4 + 1
            goto L3d
        L4b:
            k3.n[] r7 = new k3.n[r3]     // Catch: java.lang.Throwable -> L2f
            java.lang.Object[] r7 = r0.toArray(r7)     // Catch: java.lang.Throwable -> L2f
            k3.n[] r7 = (k3.n[]) r7     // Catch: java.lang.Throwable -> L2f
            monitor-exit(r6)
            return r7
        L55:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L2f
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: k3.l.d(android.net.Uri, java.util.Map):k3.n[]");
    }

    @Override // k3.q
    public final synchronized n[] e() {
        return d(Uri.EMPTY, new HashMap());
    }

    public final void f(int i10, ArrayList arrayList) {
        switch (i10) {
            case 0:
                arrayList.add(new C0782a());
                break;
            case 1:
                arrayList.add(new C0784c());
                break;
            case 2:
                arrayList.add(new C0785d(0));
                break;
            case 3:
                arrayList.add(new C4131a());
                break;
            case 4:
                n d02 = f50477h.d0(0);
                if (d02 == null) {
                    arrayList.add(new p3.b());
                    break;
                } else {
                    arrayList.add(d02);
                    break;
                }
            case 5:
                arrayList.add(new C4639b());
                break;
            case 6:
                arrayList.add(new C3.g(this.f50481d, this.f50480c ? 0 : 2));
                break;
            case 7:
                arrayList.add(new D3.e(0));
                break;
            case 8:
                arrayList.add(new E3.n(this.f50481d, this.f50480c ? 0 : 32));
                arrayList.add(new E3.s(this.f50481d, this.f50480c ? 0 : 16));
                break;
            case 9:
                arrayList.add(new F3.e());
                break;
            case 10:
                arrayList.add(new R3.A());
                break;
            case 11:
                if (this.f50479b == null) {
                    hd.F f6 = hd.J.f46228b;
                    this.f50479b = l0.f46302e;
                }
                arrayList.add(new R3.D(1, !this.f50480c ? 1 : 0, this.f50481d, new M(0L), new O1.j(0, this.f50479b)));
                break;
            case 12:
                arrayList.add(new S3.d());
                break;
            case 14:
                arrayList.add(new G3.a(this.f50482e));
                break;
            case 15:
                n d03 = f50478i.d0(new Object[0]);
                if (d03 != null) {
                    arrayList.add(d03);
                    break;
                }
                break;
            case 16:
                arrayList.add(new m3.b(1 ^ (this.f50480c ? 1 : 0), this.f50481d));
                break;
            case 17:
                arrayList.add(new G3.a(0, (byte) 0));
                break;
            case 18:
                arrayList.add(new T3.a(0));
                break;
            case 19:
                arrayList.add(new G3.a(1, (byte) 0));
                break;
            case 20:
                arrayList.add(new C4693b(this.f50483f));
                break;
            case 21:
                arrayList.add(new T3.a(1));
                break;
        }
    }
}
