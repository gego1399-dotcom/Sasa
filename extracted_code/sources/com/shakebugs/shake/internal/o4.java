package com.shakebugs.shake.internal;

import com.shakebugs.shake.internal.domain.models.NetworkRequest;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: classes4.dex */
public class o4 {

    /* renamed from: a, reason: collision with root package name */
    private final InterfaceC2758k1 f40893a;

    /* renamed from: b, reason: collision with root package name */
    private final InterfaceC2803w1 f40894b;

    /* renamed from: c, reason: collision with root package name */
    private final b6 f40895c;

    /* renamed from: d, reason: collision with root package name */
    private final ExecutorService f40896d = Executors.newCachedThreadPool();

    /* renamed from: e, reason: collision with root package name */
    private final q6 f40897e;

    /* renamed from: f, reason: collision with root package name */
    private final q7 f40898f;

    public o4(InterfaceC2758k1 interfaceC2758k1, InterfaceC2803w1 interfaceC2803w1, b6 b6Var, q6 q6Var, q7 q7Var) {
        this.f40893a = interfaceC2758k1;
        this.f40894b = interfaceC2803w1;
        this.f40895c = b6Var;
        this.f40897e = q6Var;
        this.f40898f = q7Var;
    }

    public List a() {
        return this.f40893a.s();
    }

    public void a(NetworkRequest networkRequest, boolean z5) {
        if (networkRequest == null || !this.f40894b.k()) {
            return;
        }
        this.f40896d.execute(new androidx.lifecycle.e0(this, networkRequest, z5));
    }

    public void a(HttpURLConnection httpURLConnection, String str, String str2) {
        String str3;
        if (this.f40894b.k()) {
            String url = httpURLConnection.getURL().toString();
            try {
                str3 = String.valueOf(httpURLConnection.getResponseCode());
            } catch (IOException e10) {
                d4.a("Failed retrieving response code", e10);
                str3 = "";
            }
            String requestMethod = httpURLConnection.getRequestMethod();
            Map<String, String> a2 = r4.a(httpURLConnection.getHeaderFields());
            Map<String, String> a10 = r4.a(httpURLConnection.getRequestProperties());
            NetworkRequest networkRequest = new NetworkRequest();
            networkRequest.setUrl(url);
            networkRequest.setStatusCode(str3);
            networkRequest.setMethod(requestMethod);
            networkRequest.setRequestBody(str);
            networkRequest.setRequestHeaders(a10);
            networkRequest.setResponseBody(str2);
            networkRequest.setResponseHeaders(a2);
            networkRequest.setTimestamp(C2762l1.a());
            a(networkRequest, true);
        }
    }
}
