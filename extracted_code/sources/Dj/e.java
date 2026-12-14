package dj;

import aj.EnumC1155a;
import com.google.android.gms.internal.auth.AbstractC2083t;
import fj.C3316a;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes4.dex */
public final class e extends AtomicInteger implements Xi.b, Wi.d {
    public static final d[] n = new d[0];

    /* renamed from: o, reason: collision with root package name */
    public static final d[] f42696o = new d[0];

    /* renamed from: a, reason: collision with root package name */
    public final Wi.d f42697a;

    /* renamed from: b, reason: collision with root package name */
    public final Zi.b f42698b;

    /* renamed from: d, reason: collision with root package name */
    public final int f42700d;

    /* renamed from: e, reason: collision with root package name */
    public volatile gj.b f42701e;

    /* renamed from: f, reason: collision with root package name */
    public volatile boolean f42702f;

    /* renamed from: h, reason: collision with root package name */
    public volatile boolean f42704h;

    /* renamed from: j, reason: collision with root package name */
    public Object f42706j;

    /* renamed from: k, reason: collision with root package name */
    public long f42707k;

    /* renamed from: l, reason: collision with root package name */
    public int f42708l;
    public int m;

    /* renamed from: g, reason: collision with root package name */
    public final C3316a f42703g = new C3316a();

    /* renamed from: c, reason: collision with root package name */
    public final int f42699c = Integer.MAX_VALUE;

    /* renamed from: i, reason: collision with root package name */
    public final AtomicReference f42705i = new AtomicReference(n);

    public e(Wi.d dVar, Zi.b bVar, int i10) {
        this.f42697a = dVar;
        this.f42698b = bVar;
        this.f42700d = i10;
    }

    @Override // Xi.b
    public final boolean a() {
        return this.f42704h;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [Xi.b, java.lang.Object] */
    @Override // Wi.d
    public final void c(Xi.b bVar) {
        if (EnumC1155a.f(this.f42706j, bVar)) {
            this.f42706j = bVar;
            this.f42697a.c(this);
        }
    }

    public final boolean d() {
        if (this.f42704h) {
            return true;
        }
        if (((Throwable) this.f42703g.get()) == null) {
            return false;
        }
        e();
        this.f42703g.b(this.f42697a);
        return true;
    }

    @Override // Xi.b
    public final void dispose() {
        this.f42704h = true;
        if (e()) {
            C3316a c3316a = this.f42703g;
            c3316a.getClass();
            Throwable th2 = fj.c.f44773a;
            Throwable th3 = (Throwable) c3316a.get();
            Throwable th4 = fj.c.f44773a;
            if (th3 != th4) {
                th3 = (Throwable) c3316a.getAndSet(th4);
            }
            if (th3 == null || th3 == th4) {
                return;
            }
            K0.c.J(th3);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [Xi.b, java.lang.Object] */
    public final boolean e() {
        this.f42706j.dispose();
        AtomicReference atomicReference = this.f42705i;
        d[] dVarArr = f42696o;
        d[] dVarArr2 = (d[]) atomicReference.getAndSet(dVarArr);
        if (dVarArr2 == dVarArr) {
            return false;
        }
        for (d dVar : dVarArr2) {
            dVar.getClass();
            EnumC1155a.c(dVar);
        }
        return true;
    }

    public final void f() {
        if (getAndIncrement() == 0) {
            g();
        }
    }

    public final void g() {
        int i10;
        Wi.d dVar = this.f42697a;
        int i11 = 1;
        while (!d()) {
            gj.b bVar = this.f42701e;
            int i12 = 0;
            if (bVar != null) {
                while (!d()) {
                    Object poll = bVar.poll();
                    if (poll != null) {
                        dVar.onNext(poll);
                        i12++;
                    }
                }
                return;
            }
            if (i12 == 0) {
                boolean z5 = this.f42702f;
                gj.b bVar2 = this.f42701e;
                d[] dVarArr = (d[]) this.f42705i.get();
                int length = dVarArr.length;
                if (this.f42699c != Integer.MAX_VALUE) {
                    synchronized (this) {
                        throw null;
                    }
                }
                if (z5 && ((bVar2 == null || bVar2.isEmpty()) && length == 0)) {
                    this.f42703g.b(this.f42697a);
                    return;
                }
                if (length != 0) {
                    int min = Math.min(length - 1, this.f42708l);
                    for (0; i10 < length; i10 + 1) {
                        if (d()) {
                            return;
                        }
                        d dVar2 = dVarArr[min];
                        gj.c cVar = dVar2.f42694c;
                        if (cVar != null) {
                            do {
                                try {
                                    Object poll2 = cVar.poll();
                                    if (poll2 != null) {
                                        dVar.onNext(poll2);
                                    }
                                } catch (Throwable th2) {
                                    AbstractC2083t.O(th2);
                                    EnumC1155a.c(dVar2);
                                    this.f42703g.a(th2);
                                    if (d()) {
                                        return;
                                    }
                                    h(dVar2);
                                    i12++;
                                    min++;
                                    if (min != length) {
                                    }
                                }
                            } while (!d());
                            return;
                        }
                        boolean z6 = dVar2.f42693b;
                        gj.c cVar2 = dVar2.f42694c;
                        if (z6 && (cVar2 == null || cVar2.isEmpty())) {
                            h(dVar2);
                            i12++;
                        }
                        min++;
                        i10 = min != length ? i10 + 1 : 0;
                        min = 0;
                    }
                    this.f42708l = min;
                }
                if (i12 == 0) {
                    i11 = addAndGet(-i11);
                    if (i11 == 0) {
                        return;
                    }
                } else if (this.f42699c != Integer.MAX_VALUE) {
                    i(i12);
                }
            } else if (this.f42699c != Integer.MAX_VALUE) {
                i(i12);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void h(d dVar) {
        d[] dVarArr;
        while (true) {
            AtomicReference atomicReference = this.f42705i;
            d[] dVarArr2 = (d[]) atomicReference.get();
            int length = dVarArr2.length;
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    i10 = -1;
                    break;
                } else if (dVarArr2[i10] == dVar) {
                    break;
                } else {
                    i10++;
                }
            }
            if (i10 < 0) {
                return;
            }
            if (length == 1) {
                dVarArr = n;
            } else {
                d[] dVarArr3 = new d[length - 1];
                System.arraycopy(dVarArr2, 0, dVarArr3, 0, i10);
                System.arraycopy(dVarArr2, i10 + 1, dVarArr3, i10, (length - i10) - 1);
                dVarArr = dVarArr3;
            }
            while (!atomicReference.compareAndSet(dVarArr2, dVarArr)) {
                if (atomicReference.get() != dVarArr2) {
                    break;
                }
            }
            return;
        }
    }

    public final void i(int i10) {
        if (i10 == 0) {
            return;
        }
        synchronized (this) {
            throw null;
        }
    }

    @Override // Wi.d
    public final void onComplete() {
        if (this.f42702f) {
            return;
        }
        this.f42702f = true;
        f();
    }

    @Override // Wi.d
    public final void onError(Throwable th2) {
        if (this.f42702f) {
            K0.c.J(th2);
        } else if (this.f42703g.a(th2)) {
            this.f42702f = true;
            f();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0053, code lost:
    
        if (decrementAndGet() == 0) goto L46;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [Xi.b, java.lang.Object] */
    @Override // Wi.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onNext(java.lang.Object r7) {
        /*
            Method dump skipped, instructions count: 218
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: dj.e.onNext(java.lang.Object):void");
    }
}
