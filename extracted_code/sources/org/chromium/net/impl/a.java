package org.chromium.net.impl;

import org.chromium.net.RequestFinishedInfo;
import org.chromium.net.UrlResponseInfo;
import org.chromium.net.impl.VersionSafeCallbacks;

/* loaded from: classes4.dex */
public final /* synthetic */ class a implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f53612a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f53613b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f53614c;

    public /* synthetic */ a(int i10, Object obj, Object obj2) {
        this.f53612a = i10;
        this.f53613b = obj;
        this.f53614c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f53612a) {
            case 0:
                AndroidHttpEngineWrapper.lambda$reportRequestFinished$1((VersionSafeCallbacks.RequestFinishedInfoListener) this.f53613b, (RequestFinishedInfo) this.f53614c);
                break;
            case 1:
                ((JavaUrlRequest) this.f53613b).lambda$fireRedirectReceived$5((UrlResponseInfo) this.f53614c);
                break;
            default:
                ((JavaUrlRequest) this.f53613b).lambda$read$12((b) this.f53614c);
                break;
        }
    }
}
