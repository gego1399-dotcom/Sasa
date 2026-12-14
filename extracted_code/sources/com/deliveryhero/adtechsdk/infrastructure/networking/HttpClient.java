package com.deliveryhero.adtechsdk.infrastructure.networking;

import Vb.c;
import dl.AbstractC3026C;
import dl.J;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URLConnection;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.a;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0086@¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/deliveryhero/adtechsdk/infrastructure/networking/HttpClient;", "", "Ldl/C;", "ioDispatcher", "Lcom/deliveryhero/adtechsdk/infrastructure/networking/HttpUrlFactory;", "httpUrlFactory", "<init>", "(Ldl/C;Lcom/deliveryhero/adtechsdk/infrastructure/networking/HttpUrlFactory;)V", "Lcom/deliveryhero/adtechsdk/infrastructure/networking/HttpURLRequest;", "urlRequest", "", "executeRequest", "(Lcom/deliveryhero/adtechsdk/infrastructure/networking/HttpURLRequest;)Ljava/lang/String;", "fetch", "(Lcom/deliveryhero/adtechsdk/infrastructure/networking/HttpURLRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ldl/C;", "Lcom/deliveryhero/adtechsdk/infrastructure/networking/HttpUrlFactory;", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes.dex */
public final class HttpClient {
    private final HttpUrlFactory httpUrlFactory;
    private final AbstractC3026C ioDispatcher;

    public HttpClient(AbstractC3026C ioDispatcher, HttpUrlFactory httpUrlFactory) {
        Intrinsics.d(ioDispatcher, "ioDispatcher");
        Intrinsics.d(httpUrlFactory, "httpUrlFactory");
        this.ioDispatcher = ioDispatcher;
        this.httpUrlFactory = httpUrlFactory;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String executeRequest(HttpURLRequest urlRequest) {
        HttpURLConnection httpURLConnection;
        HttpURLConnection httpURLConnection2 = null;
        try {
            try {
                URLConnection openConnection = this.httpUrlFactory.buildUrl(urlRequest.getUrl()).openConnection();
                Intrinsics.b(openConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                httpURLConnection = (HttpURLConnection) openConnection;
            } catch (IOException e10) {
                e = e10;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            httpURLConnection.setRequestMethod(urlRequest.getMethod().name());
            httpURLConnection.setReadTimeout(urlRequest.getTimeout());
            httpURLConnection.setConnectTimeout(urlRequest.getTimeout());
            for (Map.Entry<String, String> entry : urlRequest.getHeaders().entrySet()) {
                httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
            }
            if (urlRequest.getMethod() == URLRequestMethod.POST) {
                httpURLConnection.setDoOutput(true);
                OutputStream outputStream = httpURLConnection.getOutputStream();
                Intrinsics.c(outputStream, "getOutputStream(...)");
                byte[] bytes = String.valueOf(urlRequest.getBody()).getBytes(a.f50919a);
                Intrinsics.c(bytes, "getBytes(...)");
                outputStream.write(bytes);
                outputStream.flush();
            }
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode < 200 || responseCode >= 300) {
                throw new HttpException(responseCode);
            }
            String O6 = c.O(new InputStreamReader(httpURLConnection.getInputStream()));
            httpURLConnection.disconnect();
            return O6;
        } catch (IOException e11) {
            e = e11;
            httpURLConnection2 = httpURLConnection;
            throw new NetworkTransportException(e);
        } catch (Throwable th3) {
            th = th3;
            httpURLConnection2 = httpURLConnection;
            if (httpURLConnection2 != null) {
                httpURLConnection2.disconnect();
            }
            throw th;
        }
    }

    public final Object fetch(HttpURLRequest httpURLRequest, Continuation<? super String> continuation) {
        return J.C(this.ioDispatcher, new HttpClient$fetch$2(this, httpURLRequest, null), continuation);
    }
}
