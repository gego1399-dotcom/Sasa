package org.chromium.net.impl;

import org.chromium.net.impl.JavaUrlRequest;
import org.chromium.net.impl.JavaUrlRequestUtils;
import org.chromium.net.impl.VersionSafeCallbacks;

/* loaded from: classes4.dex */
public final /* synthetic */ class o implements JavaUrlRequestUtils.CheckedRunnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f53652a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f53653b;

    public /* synthetic */ o(int i10, Object obj) {
        this.f53652a = i10;
        this.f53653b = obj;
    }

    @Override // org.chromium.net.impl.JavaUrlRequestUtils.CheckedRunnable
    /* renamed from: run */
    public final void mo79run() {
        switch (this.f53652a) {
            case 0:
                ((JavaUrlRequest.AsyncUrlRequestCallback) this.f53653b).lambda$onResponseStarted$2();
                break;
            default:
                ((VersionSafeCallbacks.UploadDataProviderWrapper) this.f53653b).close();
                break;
        }
    }
}
