package com.google.android.gms.internal.auth;

import com.google.android.gms.auth.api.proxy.ProxyClient;
import com.google.android.gms.auth.api.proxy.ProxyRequest;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.common.api.internal.TaskApiCall;
import com.google.android.gms.tasks.Task;

/* renamed from: com.google.android.gms.internal.auth.i, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2062i extends GoogleApi implements ProxyClient {
    @Override // com.google.android.gms.auth.api.proxy.ProxyClient
    public final Task getSpatulaHeader() {
        return doRead(TaskApiCall.builder().run(new J()).setMethodKey(1520).build());
    }

    @Override // com.google.android.gms.auth.api.proxy.ProxyClient
    public final Task performProxyRequest(ProxyRequest proxyRequest) {
        return doWrite(TaskApiCall.builder().run(new C2065j0(this, proxyRequest, 1)).setMethodKey(1518).build());
    }
}
