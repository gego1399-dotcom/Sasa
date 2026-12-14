package io.sentry.android.core;

import android.os.Debug;
import io.sentry.C3886t0;

/* renamed from: io.sentry.android.core.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3823m implements io.sentry.C {
    @Override // io.sentry.C
    public final void a() {
    }

    @Override // io.sentry.C
    public final void b(C3886t0 c3886t0) {
        long freeMemory = Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory();
        long nativeHeapSize = Debug.getNativeHeapSize() - Debug.getNativeHeapFreeSize();
        c3886t0.i(freeMemory);
        c3886t0.j(nativeHeapSize);
    }
}
