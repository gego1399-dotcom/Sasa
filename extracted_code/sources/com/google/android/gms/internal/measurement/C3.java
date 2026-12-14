package com.google.android.gms.internal.measurement;

import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* loaded from: classes.dex */
public final class C3 implements ThreadFactory {

    /* renamed from: a, reason: collision with root package name */
    public final ThreadFactory f29613a = Executors.defaultThreadFactory();

    public C3(M3 m32) {
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread newThread = this.f29613a.newThread(runnable);
        newThread.setName("ScionFrontendApi");
        return newThread;
    }
}
