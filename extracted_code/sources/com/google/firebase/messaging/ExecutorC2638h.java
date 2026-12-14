package com.google.firebase.messaging;

import java.util.concurrent.Executor;

/* renamed from: com.google.firebase.messaging.h, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class ExecutorC2638h implements Executor {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33121a;

    public /* synthetic */ ExecutorC2638h(int i10) {
        this.f33121a = i10;
    }

    private final void a(Runnable runnable) {
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f33121a) {
            case 0:
                runnable.run();
                break;
            case 1:
                break;
            default:
                runnable.run();
                break;
        }
    }
}
