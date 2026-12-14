package org.chromium.net.impl;

import java.io.Serializable;
import org.chromium.net.CronetException;
import org.chromium.net.UrlResponseInfo;
import org.chromium.net.impl.JavaUrlRequest;
import org.chromium.net.impl.JavaUrlRequestUtils;

/* loaded from: classes4.dex */
public final /* synthetic */ class l implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f53642a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f53643b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f53644c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Serializable f53645d;

    public /* synthetic */ l(int i10, Object obj, Object obj2, String str) {
        this.f53642a = i10;
        this.f53644c = obj;
        this.f53645d = str;
        this.f53643b = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f53642a) {
            case 0:
                ((JavaUrlRequest) this.f53644c).lambda$fireRedirectReceived$6((String) this.f53645d, (UrlResponseInfo) this.f53643b);
                break;
            case 1:
                ((JavaUrlRequest.AsyncUrlRequestCallback) this.f53644c).lambda$onFailed$7((UrlResponseInfo) this.f53643b, (CronetException) this.f53645d);
                break;
            default:
                ((JavaUploadDataSinkBase) this.f53644c).lambda$executeOnUploadExecutor$5((String) this.f53645d, (JavaUrlRequestUtils.CheckedRunnable) this.f53643b);
                break;
        }
    }

    public /* synthetic */ l(JavaUrlRequest.AsyncUrlRequestCallback asyncUrlRequestCallback, UrlResponseInfo urlResponseInfo, CronetException cronetException) {
        this.f53642a = 1;
        this.f53644c = asyncUrlRequestCallback;
        this.f53643b = urlResponseInfo;
        this.f53645d = cronetException;
    }
}
