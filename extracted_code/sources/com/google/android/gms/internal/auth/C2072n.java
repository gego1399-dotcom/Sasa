package com.google.android.gms.internal.auth;

import com.google.android.gms.auth.api.proxy.ProxyApi;
import com.google.android.gms.auth.api.proxy.ProxyResponse;
import com.google.android.gms.common.api.Status;

/* renamed from: com.google.android.gms.internal.auth.n, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2072n implements ProxyApi.ProxyResult {

    /* renamed from: a, reason: collision with root package name */
    public final Status f29417a;

    /* renamed from: b, reason: collision with root package name */
    public final ProxyResponse f29418b;

    public C2072n(Status status) {
        this.f29417a = status;
    }

    @Override // com.google.android.gms.auth.api.proxy.ProxyApi.ProxyResult
    public final ProxyResponse getResponse() {
        return this.f29418b;
    }

    @Override // Fb.k
    public final Status getStatus() {
        return this.f29417a;
    }

    public C2072n(ProxyResponse proxyResponse) {
        this.f29418b = proxyResponse;
        this.f29417a = Status.RESULT_SUCCESS;
    }
}
