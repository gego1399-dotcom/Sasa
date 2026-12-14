package dj;

import aj.EnumC1155a;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes4.dex */
public final class p extends AtomicBoolean implements Wi.d, Xi.b {

    /* renamed from: a, reason: collision with root package name */
    public final Wi.d f42741a;

    /* renamed from: b, reason: collision with root package name */
    public final Wi.g f42742b;

    /* renamed from: c, reason: collision with root package name */
    public Object f42743c;

    public p(Wi.d dVar, Wi.g gVar) {
        this.f42741a = dVar;
        this.f42742b = gVar;
    }

    @Override // Xi.b
    public final boolean a() {
        return get();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [Xi.b, java.lang.Object] */
    @Override // Wi.d
    public final void c(Xi.b bVar) {
        if (EnumC1155a.f(this.f42743c, bVar)) {
            this.f42743c = bVar;
            this.f42741a.c(this);
        }
    }

    @Override // Xi.b
    public final void dispose() {
        if (compareAndSet(false, true)) {
            this.f42742b.b(new Dc.f(29, this));
        }
    }

    @Override // Wi.d
    public final void onComplete() {
        if (get()) {
            return;
        }
        this.f42741a.onComplete();
    }

    @Override // Wi.d
    public final void onError(Throwable th2) {
        if (get()) {
            K0.c.J(th2);
        } else {
            this.f42741a.onError(th2);
        }
    }

    @Override // Wi.d
    public final void onNext(Object obj) {
        if (get()) {
            return;
        }
        this.f42741a.onNext(obj);
    }
}
