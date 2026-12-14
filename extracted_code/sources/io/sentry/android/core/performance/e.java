package io.sentry.android.core.performance;

import android.os.MessageQueue;
import android.os.SystemClock;

/* loaded from: classes4.dex */
public final /* synthetic */ class e implements MessageQueue.IdleHandler {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f48596a;

    @Override // android.os.MessageQueue.IdleHandler
    public final boolean queueIdle() {
        h hVar = this.f48596a;
        hVar.f48604c = SystemClock.uptimeMillis();
        hVar.f48615p.set(false);
        hVar.d();
        return false;
    }
}
