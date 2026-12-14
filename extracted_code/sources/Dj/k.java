package dj;

import gj.InterfaceC3400a;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes4.dex */
public final class k extends AtomicInteger implements InterfaceC3400a, Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final Wi.d f42732a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f42733b;

    public k(Wi.d dVar, Object obj) {
        this.f42732a = dVar;
        this.f42733b = obj;
    }

    @Override // Xi.b
    public final boolean a() {
        return get() == 3;
    }

    @Override // gj.InterfaceC3400a
    public final int b() {
        lazySet(1);
        return 1;
    }

    @Override // gj.c
    public final void clear() {
        lazySet(3);
    }

    @Override // Xi.b
    public final void dispose() {
        set(3);
    }

    @Override // gj.c
    public final boolean isEmpty() {
        return get() != 1;
    }

    @Override // gj.c
    public final boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // gj.c
    public final Object poll() {
        if (get() != 1) {
            return null;
        }
        lazySet(3);
        return this.f42733b;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (get() == 0 && compareAndSet(0, 2)) {
            Object obj = this.f42733b;
            Wi.d dVar = this.f42732a;
            dVar.onNext(obj);
            if (get() == 2) {
                lazySet(3);
                dVar.onComplete();
            }
        }
    }
}
