package org.chromium.net.impl;

import org.chromium.net.UrlResponseInfo;
import org.chromium.net.impl.JavaUrlRequest;

/* loaded from: classes4.dex */
public final /* synthetic */ class n implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f53649a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ JavaUrlRequest.AsyncUrlRequestCallback f53650b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ UrlResponseInfo f53651c;

    public /* synthetic */ n(JavaUrlRequest.AsyncUrlRequestCallback asyncUrlRequestCallback, UrlResponseInfo urlResponseInfo, int i10) {
        this.f53649a = i10;
        this.f53650b = asyncUrlRequestCallback;
        this.f53651c = urlResponseInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f53649a) {
            case 0:
                this.f53650b.lambda$onSucceeded$6(this.f53651c);
                break;
            default:
                this.f53650b.lambda$onCanceled$5(this.f53651c);
                break;
        }
    }
}
