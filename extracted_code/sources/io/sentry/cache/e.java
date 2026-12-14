package io.sentry.cache;

import io.sentry.Breadcrumb;
import io.sentry.SentryLevel;
import io.sentry.android.core.SentryAndroidOptions;
import java.io.IOException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final /* synthetic */ class e implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49027a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ PersistingScopeObserver f49028b;

    public /* synthetic */ e(PersistingScopeObserver persistingScopeObserver, int i10) {
        this.f49027a = i10;
        this.f49028b = persistingScopeObserver;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean isEmpty;
        boolean isEmpty2;
        switch (this.f49027a) {
            case 0:
                PersistingScopeObserver persistingScopeObserver = this.f49028b;
                ConcurrentLinkedQueue concurrentLinkedQueue = persistingScopeObserver.f49013d;
                ConcurrentHashMap concurrentHashMap = persistingScopeObserver.f49012c;
                AtomicBoolean atomicBoolean = persistingScopeObserver.f49014e;
                try {
                    try {
                        new e(persistingScopeObserver, 1).run();
                    } catch (Throwable th2) {
                        persistingScopeObserver.f49010a.getLogger().j(SentryLevel.ERROR, "Serialization task failed", th2);
                    }
                    if (isEmpty) {
                        if (isEmpty2) {
                            return;
                        }
                    }
                    return;
                } finally {
                    atomicBoolean.set(false);
                    if (!concurrentHashMap.isEmpty() || !concurrentLinkedQueue.isEmpty()) {
                        persistingScopeObserver.l();
                    }
                }
            default:
                PersistingScopeObserver persistingScopeObserver2 = this.f49028b;
                SentryAndroidOptions sentryAndroidOptions = persistingScopeObserver2.f49010a;
                ConcurrentHashMap concurrentHashMap2 = persistingScopeObserver2.f49012c;
                for (String str : concurrentHashMap2.keySet()) {
                    Object remove = concurrentHashMap2.remove(str);
                    if (remove != null) {
                        if (remove == PersistingScopeObserver.f49008g) {
                            persistingScopeObserver2.i(str);
                        } else {
                            b.d(sentryAndroidOptions, remove, ".scope-cache", str);
                        }
                    }
                }
                io.sentry.cache.tape.e eVar = (io.sentry.cache.tape.e) persistingScopeObserver2.f49011b.a();
                boolean z5 = false;
                while (true) {
                    Object poll = persistingScopeObserver2.f49013d.poll();
                    if (poll == null) {
                        if (z5) {
                            try {
                                eVar.x0();
                                return;
                            } catch (IOException e10) {
                                sentryAndroidOptions.getLogger().j(SentryLevel.ERROR, "Failed to sync breadcrumbs file queue", e10);
                                return;
                            }
                        }
                        return;
                    }
                    try {
                        if (poll == PersistingScopeObserver.f49009h) {
                            eVar.clear();
                        } else {
                            eVar.f((Breadcrumb) poll);
                        }
                        z5 = true;
                    } catch (IOException e11) {
                        sentryAndroidOptions.getLogger().j(SentryLevel.ERROR, "Failed to apply breadcrumb change to file queue", e11);
                    }
                }
        }
    }
}
