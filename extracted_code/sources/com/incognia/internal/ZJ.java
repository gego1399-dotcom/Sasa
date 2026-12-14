package com.incognia.internal;

import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class ZJ implements d7p {

    /* renamed from: W, reason: collision with root package name */
    public final AtomicInteger f36831W = new AtomicInteger(0);

    /* renamed from: b, reason: collision with root package name */
    public final Runnable f36832b;

    public ZJ(Runnable runnable) {
        this.f36832b = runnable;
    }

    @Override // com.incognia.internal.d7p
    public final void run() {
        if (this.f36831W.compareAndSet(0, 1)) {
            try {
                this.f36832b.run();
            } finally {
                this.f36831W.set(2);
            }
        }
    }
}
