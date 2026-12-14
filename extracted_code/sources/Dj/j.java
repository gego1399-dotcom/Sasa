package dj;

import a.AbstractC1046a;
import aj.EnumC1155a;
import fj.C3316a;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes4.dex */
public final class j extends AtomicInteger implements Wi.d, Xi.b {

    /* renamed from: a, reason: collision with root package name */
    public final Wi.d f42724a;

    /* renamed from: d, reason: collision with root package name */
    public final jj.c f42727d;

    /* renamed from: g, reason: collision with root package name */
    public final Wi.c f42730g;

    /* renamed from: h, reason: collision with root package name */
    public volatile boolean f42731h;

    /* renamed from: b, reason: collision with root package name */
    public final AtomicInteger f42725b = new AtomicInteger();

    /* renamed from: c, reason: collision with root package name */
    public final C3316a f42726c = new C3316a();

    /* renamed from: e, reason: collision with root package name */
    public final i f42728e = new i(this);

    /* renamed from: f, reason: collision with root package name */
    public final AtomicReference f42729f = new AtomicReference();

    public j(Wi.d dVar, jj.c cVar, Wi.c cVar2) {
        this.f42724a = dVar;
        this.f42727d = cVar;
        this.f42730g = cVar2;
    }

    @Override // Xi.b
    public final boolean a() {
        return ((Xi.b) this.f42729f.get()) == EnumC1155a.f19994a;
    }

    @Override // Wi.d
    public final void c(Xi.b bVar) {
        EnumC1155a.d(this.f42729f, bVar);
    }

    public final void d() {
        if (this.f42725b.getAndIncrement() == 0) {
            while (!a()) {
                if (!this.f42731h) {
                    this.f42731h = true;
                    ((Wi.b) this.f42730g).a(this);
                }
                if (this.f42725b.decrementAndGet() == 0) {
                    return;
                }
            }
        }
    }

    @Override // Xi.b
    public final void dispose() {
        EnumC1155a.c(this.f42729f);
        EnumC1155a.c(this.f42728e);
    }

    @Override // Wi.d
    public final void onComplete() {
        EnumC1155a.c(this.f42728e);
        AbstractC1046a.M(this.f42724a, this, this.f42726c);
    }

    @Override // Wi.d
    public final void onError(Throwable th2) {
        EnumC1155a.d(this.f42729f, null);
        this.f42731h = false;
        this.f42727d.onNext(th2);
    }

    @Override // Wi.d
    public final void onNext(Object obj) {
        if (get() == 0 && compareAndSet(0, 1)) {
            Wi.d dVar = this.f42724a;
            dVar.onNext(obj);
            if (decrementAndGet() != 0) {
                this.f42726c.b(dVar);
            }
        }
    }
}
