package jj;

import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes4.dex */
public final class b extends d {

    /* renamed from: c, reason: collision with root package name */
    public static final C3958a[] f50147c = new C3958a[0];

    /* renamed from: d, reason: collision with root package name */
    public static final C3958a[] f50148d = new C3958a[0];

    /* renamed from: a, reason: collision with root package name */
    public final AtomicReference f50149a = new AtomicReference(f50148d);

    /* renamed from: b, reason: collision with root package name */
    public Throwable f50150b;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // Wi.b
    public final void b(Wi.d dVar) {
        C3958a c3958a = new C3958a(dVar, this);
        dVar.c(c3958a);
        while (true) {
            AtomicReference atomicReference = this.f50149a;
            C3958a[] c3958aArr = (C3958a[]) atomicReference.get();
            if (c3958aArr == f50147c) {
                Throwable th2 = this.f50150b;
                if (th2 != null) {
                    dVar.onError(th2);
                    return;
                } else {
                    dVar.onComplete();
                    return;
                }
            }
            int length = c3958aArr.length;
            C3958a[] c3958aArr2 = new C3958a[length + 1];
            System.arraycopy(c3958aArr, 0, c3958aArr2, 0, length);
            c3958aArr2[length] = c3958a;
            while (!atomicReference.compareAndSet(c3958aArr, c3958aArr2)) {
                if (atomicReference.get() != c3958aArr) {
                    break;
                }
            }
            if (c3958a.get()) {
                d(c3958a);
                return;
            }
            return;
        }
    }

    @Override // Wi.d
    public final void c(Xi.b bVar) {
        if (this.f50149a.get() == f50147c) {
            bVar.dispose();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d(C3958a c3958a) {
        C3958a[] c3958aArr;
        while (true) {
            AtomicReference atomicReference = this.f50149a;
            C3958a[] c3958aArr2 = (C3958a[]) atomicReference.get();
            if (c3958aArr2 == f50147c || c3958aArr2 == (c3958aArr = f50148d)) {
                return;
            }
            int length = c3958aArr2.length;
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    i10 = -1;
                    break;
                } else if (c3958aArr2[i10] == c3958a) {
                    break;
                } else {
                    i10++;
                }
            }
            if (i10 < 0) {
                return;
            }
            if (length != 1) {
                c3958aArr = new C3958a[length - 1];
                System.arraycopy(c3958aArr2, 0, c3958aArr, 0, i10);
                System.arraycopy(c3958aArr2, i10 + 1, c3958aArr, i10, (length - i10) - 1);
            }
            while (!atomicReference.compareAndSet(c3958aArr2, c3958aArr)) {
                if (atomicReference.get() != c3958aArr2) {
                    break;
                }
            }
            return;
        }
    }

    @Override // Wi.d
    public final void onComplete() {
        AtomicReference atomicReference = this.f50149a;
        Object obj = atomicReference.get();
        Object obj2 = f50147c;
        if (obj == obj2) {
            return;
        }
        C3958a[] c3958aArr = (C3958a[]) atomicReference.getAndSet(obj2);
        for (C3958a c3958a : c3958aArr) {
            if (!c3958a.get()) {
                c3958a.f50145a.onComplete();
            }
        }
    }

    @Override // Wi.d
    public final void onError(Throwable th2) {
        if (th2 == null) {
            throw fj.c.a("onError called with a null Throwable.");
        }
        Throwable th3 = fj.c.f44773a;
        AtomicReference atomicReference = this.f50149a;
        Object obj = atomicReference.get();
        Object obj2 = f50147c;
        if (obj == obj2) {
            K0.c.J(th2);
            return;
        }
        this.f50150b = th2;
        C3958a[] c3958aArr = (C3958a[]) atomicReference.getAndSet(obj2);
        for (C3958a c3958a : c3958aArr) {
            if (c3958a.get()) {
                K0.c.J(th2);
            } else {
                c3958a.f50145a.onError(th2);
            }
        }
    }

    @Override // Wi.d
    public final void onNext(Object obj) {
        if (obj == null) {
            throw fj.c.a("onNext called with a null value.");
        }
        Throwable th2 = fj.c.f44773a;
        for (C3958a c3958a : (C3958a[]) this.f50149a.get()) {
            if (!c3958a.get()) {
                c3958a.f50145a.onNext(obj);
            }
        }
    }
}
