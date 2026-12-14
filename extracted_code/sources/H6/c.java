package H6;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import md.K;

/* loaded from: classes3.dex */
public final class c implements ThreadFactory {

    /* renamed from: a, reason: collision with root package name */
    public final b f6178a;

    /* renamed from: b, reason: collision with root package name */
    public final String f6179b;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f6181d;

    /* renamed from: e, reason: collision with root package name */
    public final AtomicInteger f6182e = new AtomicInteger();

    /* renamed from: c, reason: collision with root package name */
    public final d f6180c = d.f6183a;

    public c(b bVar, String str, boolean z5) {
        this.f6178a = bVar;
        this.f6179b = str;
        this.f6181d = z5;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        K k10 = new K(10, this, runnable, false);
        this.f6178a.getClass();
        a aVar = new a(k10);
        aVar.setName("glide-" + this.f6179b + "-thread-" + this.f6182e.getAndIncrement());
        return aVar;
    }
}
