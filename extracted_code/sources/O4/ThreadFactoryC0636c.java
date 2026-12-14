package O4;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: O4.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ThreadFactoryC0636c implements ThreadFactory {

    /* renamed from: a, reason: collision with root package name */
    public final AtomicInteger f11111a = new AtomicInteger(0);

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f11112b;

    public ThreadFactoryC0636c(boolean z5) {
        this.f11112b = z5;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Intrinsics.d(runnable, "runnable");
        StringBuilder m = j0.f.m(this.f11112b ? "WM.task-" : "androidx.work-");
        m.append(this.f11111a.incrementAndGet());
        return new Thread(runnable, m.toString());
    }
}
