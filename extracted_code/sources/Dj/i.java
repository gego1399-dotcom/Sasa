package dj;

import a.AbstractC1046a;
import aj.EnumC1155a;
import fj.C3316a;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes4.dex */
public final class i extends AtomicReference implements Wi.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f42723a;

    public i(j jVar) {
        this.f42723a = jVar;
    }

    @Override // Wi.d
    public final void c(Xi.b bVar) {
        EnumC1155a.e(this, bVar);
    }

    @Override // Wi.d
    public final void onComplete() {
        j jVar = this.f42723a;
        EnumC1155a.c(jVar.f42729f);
        AbstractC1046a.M(jVar.f42724a, jVar, jVar.f42726c);
    }

    @Override // Wi.d
    public final void onError(Throwable th2) {
        j jVar = this.f42723a;
        EnumC1155a.c(jVar.f42729f);
        Wi.d dVar = jVar.f42724a;
        C3316a c3316a = jVar.f42726c;
        if (c3316a.a(th2) && jVar.getAndIncrement() == 0) {
            c3316a.b(dVar);
        }
    }

    @Override // Wi.d
    public final void onNext(Object obj) {
        this.f42723a.d();
    }
}
