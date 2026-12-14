package io.sentry.android.replay.util;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class d implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final String f48948a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Runnable f48949b;

    public d(Runnable delegate, String taskName) {
        Intrinsics.d(taskName, "taskName");
        Intrinsics.d(delegate, "delegate");
        this.f48948a = taskName;
        this.f48949b = delegate;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f48949b.run();
    }
}
