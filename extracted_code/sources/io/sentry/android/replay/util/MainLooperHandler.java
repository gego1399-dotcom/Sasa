package io.sentry.android.replay.util;

import android.os.Handler;
import android.os.Looper;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class MainLooperHandler {

    /* renamed from: a, reason: collision with root package name */
    public final Handler f48936a;

    public MainLooperHandler() {
        Looper mainLooper = Looper.getMainLooper();
        Intrinsics.c(mainLooper, "getMainLooper(...)");
        this.f48936a = new Handler(mainLooper);
    }

    public final boolean a(Runnable runnable) {
        Intrinsics.d(runnable, "runnable");
        return this.f48936a.post(runnable);
    }
}
