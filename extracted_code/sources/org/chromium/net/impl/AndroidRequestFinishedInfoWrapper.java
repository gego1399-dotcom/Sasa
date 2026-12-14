package org.chromium.net.impl;

import java.util.Collection;
import org.chromium.net.CronetException;
import org.chromium.net.RequestFinishedInfo;
import org.chromium.net.UrlResponseInfo;
import org.chromium.net.impl.VersionSafeCallbacks;

/* loaded from: classes4.dex */
class AndroidRequestFinishedInfoWrapper extends RequestFinishedInfoImpl {
    private static final String TAG = "RequestFinishedInfoImpl";
    private static boolean sListenerSupportLimitedLogged;

    private AndroidRequestFinishedInfoWrapper(String str, Collection<Object> collection, RequestFinishedInfo.Metrics metrics, int i10, UrlResponseInfo urlResponseInfo, CronetException cronetException) {
        super(str, collection, metrics, i10, urlResponseInfo, cronetException);
    }

    public static void reportFinished(AndroidHttpEngineWrapper androidHttpEngineWrapper, String str, Collection<Object> collection, VersionSafeCallbacks.RequestFinishedInfoListener requestFinishedInfoListener, int i10, UrlResponseInfo urlResponseInfo, CronetException cronetException) {
        androidHttpEngineWrapper.reportRequestFinished(new AndroidRequestFinishedInfoWrapper(str, collection, CronetMetrics.empty(), i10, urlResponseInfo, cronetException), requestFinishedInfoListener);
    }

    @Override // org.chromium.net.impl.RequestFinishedInfoImpl, org.chromium.net.RequestFinishedInfo
    public RequestFinishedInfo.Metrics getMetrics() {
        if (!sListenerSupportLimitedLogged) {
            sListenerSupportLimitedLogged = true;
        }
        return super.getMetrics();
    }
}
