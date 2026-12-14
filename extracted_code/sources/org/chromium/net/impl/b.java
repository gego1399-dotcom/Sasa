package org.chromium.net.impl;

import android.net.http.UrlResponseInfo;
import java.net.URL;
import java.net.URLConnection;
import java.nio.ByteBuffer;
import org.chromium.net.impl.CronetExceptionTranslationUtils;
import org.chromium.net.impl.JavaUrlRequestUtils;

/* loaded from: classes4.dex */
public final /* synthetic */ class b implements CronetExceptionTranslationUtils.CronetWork, JavaUrlRequestUtils.CheckedRunnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f53615a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f53616b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f53617c;

    public /* synthetic */ b(int i10, Object obj, Object obj2) {
        this.f53615a = i10;
        this.f53616b = obj;
        this.f53617c = obj2;
    }

    @Override // org.chromium.net.impl.CronetExceptionTranslationUtils.CronetWork
    public Object run() {
        URLConnection lambda$openConnection$0;
        Object lambda$onResponseStarted$1;
        switch (this.f53615a) {
            case 0:
                lambda$openConnection$0 = ((AndroidHttpEngineWrapper) this.f53616b).lambda$openConnection$0((URL) this.f53617c);
                return lambda$openConnection$0;
            default:
                lambda$onResponseStarted$1 = ((AndroidUrlRequestCallbackWrapper) this.f53616b).lambda$onResponseStarted$1((UrlResponseInfo) this.f53617c);
                return lambda$onResponseStarted$1;
        }
    }

    @Override // org.chromium.net.impl.JavaUrlRequestUtils.CheckedRunnable
    /* renamed from: run, reason: collision with other method in class */
    public void mo79run() {
        ((JavaUrlRequest) this.f53616b).lambda$read$11((ByteBuffer) this.f53617c);
    }
}
