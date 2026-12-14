package dj;

import aj.EnumC1155a;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes4.dex */
public final class l extends AtomicReference implements Wi.d, Xi.b {

    /* renamed from: a, reason: collision with root package name */
    public final Wi.d f42734a;

    /* renamed from: b, reason: collision with root package name */
    public final AtomicReference f42735b = new AtomicReference();

    public l(Wi.d dVar) {
        this.f42734a = dVar;
    }

    @Override // Xi.b
    public final boolean a() {
        return ((Xi.b) get()) == EnumC1155a.f19994a;
    }

    @Override // Wi.d
    public final void c(Xi.b bVar) {
        EnumC1155a.e(this.f42735b, bVar);
    }

    @Override // Xi.b
    public final void dispose() {
        EnumC1155a.c(this.f42735b);
        EnumC1155a.c(this);
    }

    @Override // Wi.d
    public final void onComplete() {
        this.f42734a.onComplete();
    }

    @Override // Wi.d
    public final void onError(Throwable th2) {
        this.f42734a.onError(th2);
    }

    @Override // Wi.d
    public final void onNext(Object obj) {
        this.f42734a.onNext(obj);
    }
}
