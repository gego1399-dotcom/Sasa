package com.google.android.gms.common.providers;

import java.util.concurrent.ScheduledExecutorService;

@Deprecated
/* loaded from: classes3.dex */
public class PooledExecutorsProvider {

    /* renamed from: a, reason: collision with root package name */
    public static a f29157a;

    public interface PooledExecutorFactory {
        @Deprecated
        ScheduledExecutorService newSingleThreadScheduledExecutor();
    }

    private PooledExecutorsProvider() {
    }

    @Deprecated
    public static synchronized PooledExecutorFactory getInstance() {
        a aVar;
        synchronized (PooledExecutorsProvider.class) {
            try {
                if (f29157a == null) {
                    f29157a = new a();
                }
                aVar = f29157a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return aVar;
    }
}
