package ej;

import A.B;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes4.dex */
public final class k extends AtomicLong implements ThreadFactory {

    /* renamed from: a, reason: collision with root package name */
    public final String f44218a;

    /* renamed from: b, reason: collision with root package name */
    public final int f44219b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f44220c;

    public k(String str) {
        this(str, 5, false);
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        String str = this.f44218a + '-' + incrementAndGet();
        Thread aVar = this.f44220c ? new H6.a(runnable, str) : new Thread(runnable, str);
        aVar.setPriority(this.f44219b);
        aVar.setDaemon(true);
        return aVar;
    }

    @Override // java.util.concurrent.atomic.AtomicLong
    public final String toString() {
        return B.q(new StringBuilder("RxThreadFactory["), this.f44218a, "]");
    }

    public k(String str, int i10, boolean z5) {
        this.f44218a = str;
        this.f44219b = i10;
        this.f44220c = z5;
    }
}
