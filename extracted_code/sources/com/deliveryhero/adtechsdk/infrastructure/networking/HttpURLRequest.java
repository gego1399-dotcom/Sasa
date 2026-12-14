package com.deliveryhero.adtechsdk.infrastructure.networking;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\b\n\u0002\b\r\b\u0010\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e¨\u0006\u0016"}, d2 = {"Lcom/deliveryhero/adtechsdk/infrastructure/networking/HttpURLRequest;", "", "url", "", "method", "Lcom/deliveryhero/adtechsdk/infrastructure/networking/URLRequestMethod;", "headers", "", "timeout", "", "body", "<init>", "(Ljava/lang/String;Lcom/deliveryhero/adtechsdk/infrastructure/networking/URLRequestMethod;Ljava/util/Map;ILjava/lang/String;)V", "getUrl", "()Ljava/lang/String;", "getMethod", "()Lcom/deliveryhero/adtechsdk/infrastructure/networking/URLRequestMethod;", "getHeaders", "()Ljava/util/Map;", "getTimeout", "()I", "getBody", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public class HttpURLRequest {
    private final String body;
    private final Map<String, String> headers;
    private final URLRequestMethod method;
    private final int timeout;
    private final String url;

    public HttpURLRequest(String url, URLRequestMethod method, Map<String, String> headers, int i10, String str) {
        Intrinsics.d(url, "url");
        Intrinsics.d(method, "method");
        Intrinsics.d(headers, "headers");
        this.url = url;
        this.method = method;
        this.headers = headers;
        this.timeout = i10;
        this.body = str;
    }

    public final String getBody() {
        return this.body;
    }

    public final Map<String, String> getHeaders() {
        return this.headers;
    }

    public final URLRequestMethod getMethod() {
        return this.method;
    }

    public final int getTimeout() {
        return this.timeout;
    }

    public final String getUrl() {
        return this.url;
    }

    public /* synthetic */ HttpURLRequest(String str, URLRequestMethod uRLRequestMethod, Map map, int i10, String str2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, uRLRequestMethod, map, i10, (i11 & 16) != 0 ? null : str2);
    }
}
