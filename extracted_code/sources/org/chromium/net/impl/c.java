package org.chromium.net.impl;

import android.net.http.UrlResponseInfo;
import java.nio.ByteBuffer;
import org.chromium.net.impl.CronetExceptionTranslationUtils;
import org.chromium.net.impl.JavaUrlRequest;
import org.chromium.net.impl.JavaUrlRequestUtils;

/* loaded from: classes4.dex */
public final /* synthetic */ class c implements CronetExceptionTranslationUtils.CronetWork, JavaUrlRequestUtils.CheckedRunnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f53618a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f53619b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f53620c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Comparable f53621d;

    public /* synthetic */ c(Object obj, Object obj2, Comparable comparable, int i10) {
        this.f53618a = i10;
        this.f53619b = obj;
        this.f53620c = obj2;
        this.f53621d = comparable;
    }

    @Override // org.chromium.net.impl.CronetExceptionTranslationUtils.CronetWork
    public Object run() {
        Object lambda$onReadCompleted$2;
        Object lambda$onRedirectReceived$0;
        switch (this.f53618a) {
            case 0:
                lambda$onReadCompleted$2 = ((AndroidUrlRequestCallbackWrapper) this.f53619b).lambda$onReadCompleted$2((UrlResponseInfo) this.f53620c, (ByteBuffer) this.f53621d);
                return lambda$onReadCompleted$2;
            default:
                lambda$onRedirectReceived$0 = ((AndroidUrlRequestCallbackWrapper) this.f53619b).lambda$onRedirectReceived$0((UrlResponseInfo) this.f53620c, (String) this.f53621d);
                return lambda$onRedirectReceived$0;
        }
    }

    @Override // org.chromium.net.impl.JavaUrlRequestUtils.CheckedRunnable
    /* renamed from: run */
    public void mo79run() {
        switch (this.f53618a) {
            case 2:
                ((JavaUrlRequest.AsyncUrlRequestCallback) this.f53619b).lambda$onReadCompleted$3((org.chromium.net.UrlResponseInfo) this.f53620c, (ByteBuffer) this.f53621d);
                break;
            default:
                ((JavaUrlRequest.AsyncUrlRequestCallback) this.f53619b).lambda$onRedirectReceived$1((org.chromium.net.UrlResponseInfo) this.f53620c, (String) this.f53621d);
                break;
        }
    }
}
