package com.google.android.gms.common.util.concurrent;

import ac.HandlerC1144e;
import android.os.Looper;
import java.util.concurrent.Executor;

/* loaded from: classes3.dex */
public class HandlerExecutor implements Executor {

    /* renamed from: a, reason: collision with root package name */
    public final HandlerC1144e f29271a;

    public HandlerExecutor(Looper looper) {
        this.f29271a = new HandlerC1144e(looper, 2);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f29271a.post(runnable);
    }
}
