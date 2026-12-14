package org.chromium.net.impl;

import org.chromium.net.impl.JavaUrlRequest;

/* loaded from: classes4.dex */
public final /* synthetic */ class q implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f53656a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f53657b;

    public /* synthetic */ q(int i10, Object obj) {
        this.f53656a = i10;
        this.f53657b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f53656a) {
            case 0:
                ((JavaUrlRequest.AsyncUrlRequestCallback) this.f53657b).lambda$maybeReportMetrics$4();
                break;
            case 1:
                ((JavaUrlRequest.SerializingExecutor) this.f53657b).runTasks();
                break;
            default:
                ((JavaUploadDataSinkBase) this.f53657b).lambda$readFromProvider$2();
                break;
        }
    }
}
