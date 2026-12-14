package com.google.android.gms.auth.api.proxy;

import Fb.k;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;

/* loaded from: classes3.dex */
public interface ProxyApi {

    public interface ProxyResult extends k {
        ProxyResponse getResponse();
    }

    public interface SpatulaHeaderResult extends k {
        String getSpatulaHeader();
    }

    @Deprecated
    PendingResult<SpatulaHeaderResult> getSpatulaHeader(GoogleApiClient googleApiClient);

    @Deprecated
    PendingResult<ProxyResult> performProxyRequest(GoogleApiClient googleApiClient, ProxyRequest proxyRequest);
}
