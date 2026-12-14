package dj;

import aj.EnumC1155a;
import aj.EnumC1156b;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes4.dex */
public final class n extends AtomicReference implements Xi.b, Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final Wi.d f42738a;

    public n(Wi.d dVar) {
        this.f42738a = dVar;
    }

    @Override // Xi.b
    public final boolean a() {
        return get() == EnumC1155a.f19994a;
    }

    @Override // Xi.b
    public final void dispose() {
        EnumC1155a.c(this);
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (a()) {
            return;
        }
        Wi.d dVar = this.f42738a;
        dVar.onNext(0L);
        lazySet(EnumC1156b.f19996a);
        dVar.onComplete();
    }
}
