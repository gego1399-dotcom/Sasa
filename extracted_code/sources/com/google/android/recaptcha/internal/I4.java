package com.google.android.recaptcha.internal;

import dl.C3056n;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.Result;
import kotlin.ResultKt;
import org.chromium.net.CronetException;
import org.chromium.net.UrlRequest;
import org.chromium.net.UrlResponseInfo;

/* loaded from: classes3.dex */
public final class I4 extends UrlRequest.Callback {

    /* renamed from: a, reason: collision with root package name */
    public final C3056n f31778a;

    /* renamed from: b, reason: collision with root package name */
    public final D f31779b;

    public I4(C3056n c3056n) {
        this.f31778a = c3056n;
        C c2 = E.f31594b;
        this.f31779b = new D();
    }

    @Override // org.chromium.net.UrlRequest.Callback
    public final void onFailed(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo, CronetException cronetException) {
        urlResponseInfo.getUrl();
        Result.Companion companion = Result.INSTANCE;
        this.f31778a.resumeWith(Result.m66constructorimpl(ResultKt.createFailure(cronetException)));
    }

    @Override // org.chromium.net.UrlRequest.Callback
    public final void onReadCompleted(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo, ByteBuffer byteBuffer) {
        urlResponseInfo.getUrl();
        byteBuffer.flip();
        byte[] bArr = new byte[byteBuffer.remaining()];
        byteBuffer.get(bArr);
        this.f31779b.write(bArr);
        byteBuffer.clear();
        urlRequest.read(byteBuffer);
    }

    @Override // org.chromium.net.UrlRequest.Callback
    public final void onRedirectReceived(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo, String str) {
        urlResponseInfo.getUrl();
        urlRequest.followRedirect();
    }

    @Override // org.chromium.net.UrlRequest.Callback
    public final void onResponseStarted(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo) {
        urlResponseInfo.getUrl();
        urlRequest.read(ByteBuffer.allocateDirect(65536));
    }

    @Override // org.chromium.net.UrlRequest.Callback
    public final void onSucceeded(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo) {
        E D10;
        urlResponseInfo.getUrl();
        D d7 = this.f31779b;
        synchronized (d7) {
            try {
                int i10 = d7.f31577e;
                byte[] bArr = d7.f31576d;
                if (i10 >= bArr.length) {
                    d7.f31574b.add(new C(d7.f31576d));
                    d7.f31576d = D.f31572f;
                } else if (i10 > 0) {
                    d7.f31574b.add(new C(Arrays.copyOf(bArr, i10)));
                }
                d7.f31575c += d7.f31577e;
                int i11 = 0;
                d7.f31577e = 0;
                ArrayList arrayList = d7.f31574b;
                if (arrayList == null) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        it.next();
                        i11++;
                    }
                } else {
                    i11 = arrayList.size();
                }
                D10 = i11 == 0 ? E.f31594b : E.D(arrayList.iterator(), i11);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f31778a.resumeWith(Result.m66constructorimpl(new H4(urlResponseInfo, D10.L())));
    }
}
