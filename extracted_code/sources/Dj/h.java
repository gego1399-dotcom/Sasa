package dj;

import aj.EnumC1155a;
import cj.AbstractC1659a;
import gj.InterfaceC3400a;

/* loaded from: classes4.dex */
public final class h extends AbstractC1659a implements Wi.d, Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final Wi.d f42713a;

    /* renamed from: b, reason: collision with root package name */
    public final Wi.f f42714b;

    /* renamed from: c, reason: collision with root package name */
    public final int f42715c;

    /* renamed from: d, reason: collision with root package name */
    public gj.c f42716d;

    /* renamed from: e, reason: collision with root package name */
    public Object f42717e;

    /* renamed from: f, reason: collision with root package name */
    public Throwable f42718f;

    /* renamed from: g, reason: collision with root package name */
    public volatile boolean f42719g;

    /* renamed from: h, reason: collision with root package name */
    public volatile boolean f42720h;

    /* renamed from: i, reason: collision with root package name */
    public int f42721i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f42722j;

    public h(Wi.d dVar, Wi.f fVar, int i10) {
        this.f42713a = dVar;
        this.f42714b = fVar;
        this.f42715c = i10;
    }

    @Override // Xi.b
    public final boolean a() {
        return this.f42720h;
    }

    @Override // gj.InterfaceC3400a
    public final int b() {
        this.f42722j = true;
        return 2;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [Xi.b, java.lang.Object] */
    @Override // Wi.d
    public final void c(Xi.b bVar) {
        if (EnumC1155a.f(this.f42717e, bVar)) {
            this.f42717e = bVar;
            if (bVar instanceof InterfaceC3400a) {
                InterfaceC3400a interfaceC3400a = (InterfaceC3400a) bVar;
                int b7 = interfaceC3400a.b();
                if (b7 == 1) {
                    this.f42721i = b7;
                    this.f42716d = interfaceC3400a;
                    this.f42719g = true;
                    this.f42713a.c(this);
                    if (getAndIncrement() == 0) {
                        this.f42714b.d(this);
                        return;
                    }
                    return;
                }
                if (b7 == 2) {
                    this.f42721i = b7;
                    this.f42716d = interfaceC3400a;
                    this.f42713a.c(this);
                    return;
                }
            }
            this.f42716d = new gj.e(this.f42715c);
            this.f42713a.c(this);
        }
    }

    @Override // gj.c
    public final void clear() {
        this.f42716d.clear();
    }

    public final boolean d(boolean z5, boolean z6, Wi.d dVar) {
        if (this.f42720h) {
            this.f42716d.clear();
            return true;
        }
        if (!z5) {
            return false;
        }
        Throwable th2 = this.f42718f;
        if (th2 != null) {
            this.f42720h = true;
            this.f42716d.clear();
            dVar.onError(th2);
            this.f42714b.dispose();
            return true;
        }
        if (!z6) {
            return false;
        }
        this.f42720h = true;
        dVar.onComplete();
        this.f42714b.dispose();
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [Xi.b, java.lang.Object] */
    @Override // Xi.b
    public final void dispose() {
        if (this.f42720h) {
            return;
        }
        this.f42720h = true;
        this.f42717e.dispose();
        this.f42714b.dispose();
        if (this.f42722j || getAndIncrement() != 0) {
            return;
        }
        this.f42716d.clear();
    }

    @Override // gj.c
    public final boolean isEmpty() {
        return this.f42716d.isEmpty();
    }

    @Override // Wi.d
    public final void onComplete() {
        if (this.f42719g) {
            return;
        }
        this.f42719g = true;
        if (getAndIncrement() == 0) {
            this.f42714b.d(this);
        }
    }

    @Override // Wi.d
    public final void onError(Throwable th2) {
        if (this.f42719g) {
            K0.c.J(th2);
            return;
        }
        this.f42718f = th2;
        this.f42719g = true;
        if (getAndIncrement() == 0) {
            this.f42714b.d(this);
        }
    }

    @Override // Wi.d
    public final void onNext(Object obj) {
        if (this.f42719g) {
            return;
        }
        if (this.f42721i != 2) {
            this.f42716d.offer(obj);
        }
        if (getAndIncrement() == 0) {
            this.f42714b.d(this);
        }
    }

    @Override // gj.c
    public final Object poll() {
        return this.f42716d.poll();
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x0070, code lost:
    
        r3 = addAndGet(-r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0075, code lost:
    
        if (r3 != 0) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:?, code lost:
    
        return;
     */
    /* JADX WARN: Type inference failed for: r1v1, types: [Xi.b, java.lang.Object] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            r7 = this;
            boolean r0 = r7.f42722j
            r1 = 1
            if (r0 == 0) goto L4a
            r0 = r1
        L6:
            boolean r2 = r7.f42720h
            if (r2 == 0) goto Lc
            goto L77
        Lc:
            boolean r2 = r7.f42719g
            java.lang.Throwable r3 = r7.f42718f
            if (r2 == 0) goto L23
            if (r3 == 0) goto L23
            r7.f42720h = r1
            Wi.d r0 = r7.f42713a
            java.lang.Throwable r1 = r7.f42718f
            r0.onError(r1)
            Wi.f r0 = r7.f42714b
            r0.dispose()
            return
        L23:
            Wi.d r3 = r7.f42713a
            r4 = 0
            r3.onNext(r4)
            if (r2 == 0) goto L42
            r7.f42720h = r1
            java.lang.Throwable r0 = r7.f42718f
            if (r0 == 0) goto L37
            Wi.d r1 = r7.f42713a
            r1.onError(r0)
            goto L3c
        L37:
            Wi.d r0 = r7.f42713a
            r0.onComplete()
        L3c:
            Wi.f r0 = r7.f42714b
            r0.dispose()
            return
        L42:
            int r0 = -r0
            int r0 = r7.addAndGet(r0)
            if (r0 != 0) goto L6
            goto L77
        L4a:
            gj.c r0 = r7.f42716d
            Wi.d r2 = r7.f42713a
            r3 = r1
        L4f:
            boolean r4 = r7.f42719g
            boolean r5 = r0.isEmpty()
            boolean r4 = r7.d(r4, r5, r2)
            if (r4 == 0) goto L5c
            goto L77
        L5c:
            boolean r4 = r7.f42719g
            java.lang.Object r5 = r0.poll()     // Catch: java.lang.Throwable -> L7c
            if (r5 != 0) goto L66
            r6 = r1
            goto L67
        L66:
            r6 = 0
        L67:
            boolean r4 = r7.d(r4, r6, r2)
            if (r4 == 0) goto L6e
            goto L77
        L6e:
            if (r6 == 0) goto L78
            int r3 = -r3
            int r3 = r7.addAndGet(r3)
            if (r3 != 0) goto L4f
        L77:
            return
        L78:
            r2.onNext(r5)
            goto L5c
        L7c:
            r3 = move-exception
            com.google.android.gms.internal.auth.AbstractC2083t.O(r3)
            r7.f42720h = r1
            java.lang.Object r1 = r7.f42717e
            r1.dispose()
            r0.clear()
            r2.onError(r3)
            Wi.f r0 = r7.f42714b
            r0.dispose()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: dj.h.run():void");
    }
}
