package com.shakebugs.shake.internal;

import com.shakebugs.shake.internal.domain.models.NetworkRequest;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class q6 {

    /* renamed from: a, reason: collision with root package name */
    public static final a f41009a = new a(null);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    private final void b(NetworkRequest networkRequest) {
        String requestBody = networkRequest.getRequestBody();
        if (requestBody == null || AbstractC2754j1.a(requestBody)) {
            return;
        }
        networkRequest.setRequestBody("Binary data");
    }

    private final void c(NetworkRequest networkRequest) {
        String requestBody = networkRequest.getRequestBody();
        if (requestBody == null) {
            return;
        }
        networkRequest.setRequestBody(t8.a(requestBody, 102400));
    }

    private final void d(NetworkRequest networkRequest) {
        String responseBody = networkRequest.getResponseBody();
        if (responseBody == null || AbstractC2754j1.a(responseBody)) {
            return;
        }
        networkRequest.setResponseBody("Binary data");
    }

    private final void e(NetworkRequest networkRequest) {
        String responseBody = networkRequest.getResponseBody();
        if (responseBody == null) {
            return;
        }
        networkRequest.setResponseBody(t8.a(responseBody, 1048576));
    }

    public final void a(NetworkRequest networkRequest) {
        Intrinsics.d(networkRequest, "networkRequest");
        c(networkRequest);
        e(networkRequest);
        b(networkRequest);
        d(networkRequest);
    }
}
