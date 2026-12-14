package androidx.lifecycle;

import java.io.Closeable;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import v2.C5017c;

/* loaded from: classes.dex */
public abstract class f0 {
    private final C5017c impl = new C5017c();

    public final void addCloseable(String key, AutoCloseable closeable) {
        AutoCloseable autoCloseable;
        Intrinsics.d(key, "key");
        Intrinsics.d(closeable, "closeable");
        C5017c c5017c = this.impl;
        if (c5017c != null) {
            if (c5017c.f56613d) {
                C5017c.b(closeable);
                return;
            }
            synchronized (c5017c.f56610a) {
                autoCloseable = (AutoCloseable) c5017c.f56611b.put(key, closeable);
            }
            C5017c.b(autoCloseable);
        }
    }

    public final void clear$lifecycle_viewmodel_release() {
        C5017c c5017c = this.impl;
        if (c5017c != null && !c5017c.f56613d) {
            c5017c.f56613d = true;
            synchronized (c5017c.f56610a) {
                try {
                    Iterator it = c5017c.f56611b.values().iterator();
                    while (it.hasNext()) {
                        C5017c.b((AutoCloseable) it.next());
                    }
                    Iterator it2 = c5017c.f56612c.iterator();
                    while (it2.hasNext()) {
                        C5017c.b((AutoCloseable) it2.next());
                    }
                    c5017c.f56612c.clear();
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        onCleared();
    }

    public final <T extends AutoCloseable> T getCloseable(String key) {
        T t9;
        Intrinsics.d(key, "key");
        C5017c c5017c = this.impl;
        if (c5017c == null) {
            return null;
        }
        synchronized (c5017c.f56610a) {
            t9 = (T) c5017c.f56611b.get(key);
        }
        return t9;
    }

    public void onCleared() {
    }

    public void addCloseable(AutoCloseable closeable) {
        Intrinsics.d(closeable, "closeable");
        C5017c c5017c = this.impl;
        if (c5017c != null) {
            c5017c.a(closeable);
        }
    }

    @kotlin.c
    public /* synthetic */ void addCloseable(Closeable closeable) {
        Intrinsics.d(closeable, "closeable");
        C5017c c5017c = this.impl;
        if (c5017c != null) {
            c5017c.a(closeable);
        }
    }
}
