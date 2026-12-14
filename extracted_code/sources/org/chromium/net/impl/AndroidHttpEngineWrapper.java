package org.chromium.net.impl;

import Rh.C;
import android.net.Network;
import android.net.http.BidirectionalStream;
import android.net.http.HttpEngine;
import android.net.http.UrlRequest;
import android.util.Log;
import com.adjust.sdk.Constants;
import java.io.IOException;
import java.net.Proxy;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLStreamHandlerFactory;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import org.chromium.net.BidirectionalStream;
import org.chromium.net.ExperimentalBidirectionalStream;
import org.chromium.net.ExperimentalUrlRequest;
import org.chromium.net.RequestFinishedInfo;
import org.chromium.net.UploadDataProvider;
import org.chromium.net.UrlRequest;
import org.chromium.net.impl.VersionSafeCallbacks;

/* loaded from: classes4.dex */
class AndroidHttpEngineWrapper extends CronetEngineBase {
    private static final String TAG = "HttpEngineWrapper";
    private static boolean sGlobalMetricsUnsupportedLogged;
    private static boolean sNetlogUnsupportedLogged;
    private final HttpEngine mBackend;
    private final Map<RequestFinishedInfo.Listener, VersionSafeCallbacks.RequestFinishedInfoListener> mFinishedListenerMap = Collections.synchronizedMap(new HashMap());

    public AndroidHttpEngineWrapper(HttpEngine httpEngine) {
        this.mBackend = httpEngine;
    }

    private Network getNetwork(long j10) {
        if (j10 == -1) {
            return null;
        }
        return Network.fromNetworkHandle(j10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ URLConnection lambda$openConnection$0(URL url) throws IOException {
        return this.mBackend.openConnection(url);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$reportRequestFinished$1(VersionSafeCallbacks.RequestFinishedInfoListener requestFinishedInfoListener, RequestFinishedInfo requestFinishedInfo) {
        try {
            requestFinishedInfoListener.onRequestFinished(requestFinishedInfo);
        } catch (Exception e10) {
            Log.e(TAG, "Exception thrown from observation task", e10);
        }
    }

    @Override // org.chromium.net.CronetEngine
    public void addRequestFinishedListener(RequestFinishedInfo.Listener listener) {
        this.mFinishedListenerMap.put(listener, new VersionSafeCallbacks.RequestFinishedInfoListener(listener));
    }

    @Override // org.chromium.net.CronetEngine
    public void bindToNetwork(long j10) {
        this.mBackend.bindToNetwork(getNetwork(j10));
    }

    @Override // org.chromium.net.impl.CronetEngineBase
    public ExperimentalBidirectionalStream createBidirectionalStream(String str, BidirectionalStream.Callback callback, Executor executor, String str2, List<Map.Entry<String, String>> list, int i10, boolean z5, Collection<Object> collection, boolean z6, int i11, boolean z10, int i12, long j10) {
        AndroidBidirectionalStreamCallbackWrapper androidBidirectionalStreamCallbackWrapper = new AndroidBidirectionalStreamCallbackWrapper(callback);
        BidirectionalStream.Builder newBidirectionalStreamBuilder = this.mBackend.newBidirectionalStreamBuilder(str, executor, androidBidirectionalStreamCallbackWrapper);
        newBidirectionalStreamBuilder.setHttpMethod(str2);
        for (Map.Entry<String, String> entry : list) {
            newBidirectionalStreamBuilder.addHeader(entry.getKey(), entry.getValue());
        }
        newBidirectionalStreamBuilder.setPriority(i10);
        newBidirectionalStreamBuilder.setDelayRequestHeadersUntilFirstFlushEnabled(z5);
        if (z6) {
            newBidirectionalStreamBuilder.setTrafficStatsTag(i11);
        }
        if (z10) {
            newBidirectionalStreamBuilder.setTrafficStatsUid(i12);
        }
        return AndroidBidirectionalStreamWrapper.createAndAddToCallback(newBidirectionalStreamBuilder.build(), androidBidirectionalStreamCallbackWrapper, this, str, collection);
    }

    @Override // org.chromium.net.impl.CronetEngineBase
    public ExperimentalUrlRequest createRequest(String str, UrlRequest.Callback callback, Executor executor, int i10, Collection<Object> collection, boolean z5, boolean z6, boolean z10, boolean z11, int i11, boolean z12, int i12, RequestFinishedInfo.Listener listener, int i13, long j10, String str2, ArrayList<Map.Entry<String, String>> arrayList, UploadDataProvider uploadDataProvider, Executor executor2, byte[] bArr, ByteBuffer byteBuffer, String str3) {
        AndroidUrlRequestCallbackWrapper androidUrlRequestCallbackWrapper = new AndroidUrlRequestCallbackWrapper(callback);
        UrlRequest.Builder newUrlRequestBuilder = this.mBackend.newUrlRequestBuilder(str, executor, androidUrlRequestCallbackWrapper);
        newUrlRequestBuilder.setPriority(i10);
        if (z5) {
            newUrlRequestBuilder.setCacheDisabled(z5);
        }
        if (z10) {
            newUrlRequestBuilder.setDirectExecutorAllowed(z10);
        }
        if (z11) {
            newUrlRequestBuilder.setTrafficStatsTag(i11);
        }
        if (z12) {
            newUrlRequestBuilder.setTrafficStatsTag(i12);
        }
        newUrlRequestBuilder.bindToNetwork(getNetwork(j10));
        newUrlRequestBuilder.setHttpMethod(str2);
        Iterator<Map.Entry<String, String>> it = arrayList.iterator();
        while (it.hasNext()) {
            Map.Entry<String, String> next = it.next();
            newUrlRequestBuilder.addHeader(next.getKey(), next.getValue());
        }
        if (uploadDataProvider != null) {
            newUrlRequestBuilder.setUploadDataProvider(new AndroidUploadDataProviderWrapper(uploadDataProvider), executor2);
        }
        return AndroidUrlRequestWrapper.createAndAddToCallback(newUrlRequestBuilder.build(), androidUrlRequestCallbackWrapper, this, str, collection, listener);
    }

    @Override // org.chromium.net.CronetEngine
    public URLStreamHandlerFactory createURLStreamHandlerFactory() {
        return this.mBackend.createUrlStreamHandlerFactory();
    }

    @Override // org.chromium.net.CronetEngine
    public byte[] getGlobalMetricsDeltas() {
        if (!sGlobalMetricsUnsupportedLogged) {
            sGlobalMetricsUnsupportedLogged = true;
        }
        return new byte[0];
    }

    @Override // org.chromium.net.CronetEngine
    public String getVersionString() {
        return HttpEngine.getVersionString();
    }

    @Override // org.chromium.net.impl.CronetEngineBase, org.chromium.net.ExperimentalCronetEngine, org.chromium.net.CronetEngine
    public /* bridge */ /* synthetic */ UrlRequest.Builder newUrlRequestBuilder(String str, UrlRequest.Callback callback, Executor executor) {
        return super.newUrlRequestBuilder(str, callback, executor);
    }

    @Override // org.chromium.net.CronetEngine
    public URLConnection openConnection(URL url) throws IOException {
        return (URLConnection) CronetExceptionTranslationUtils.executeTranslatingCronetExceptions(new b(0, this, url), IOException.class);
    }

    @Override // org.chromium.net.CronetEngine
    public void removeRequestFinishedListener(RequestFinishedInfo.Listener listener) {
        this.mFinishedListenerMap.remove(listener);
    }

    public void reportRequestFinished(RequestFinishedInfo requestFinishedInfo, VersionSafeCallbacks.RequestFinishedInfoListener requestFinishedInfoListener) {
        ArrayList arrayList = new ArrayList();
        synchronized (this.mFinishedListenerMap) {
            arrayList.addAll(this.mFinishedListenerMap.values());
        }
        if (requestFinishedInfoListener != null) {
            arrayList.add(requestFinishedInfoListener);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            VersionSafeCallbacks.RequestFinishedInfoListener requestFinishedInfoListener2 = (VersionSafeCallbacks.RequestFinishedInfoListener) it.next();
            try {
                requestFinishedInfoListener2.getExecutor().execute(new a(0, requestFinishedInfoListener2, requestFinishedInfo));
            } catch (RejectedExecutionException e10) {
                Log.e(TAG, "Exception posting task to executor", e10);
            }
        }
    }

    @Override // org.chromium.net.CronetEngine
    public void shutdown() {
        this.mBackend.shutdown();
    }

    @Override // org.chromium.net.CronetEngine
    public void startNetLogToFile(String str, boolean z5) {
        if (sNetlogUnsupportedLogged) {
            return;
        }
        sNetlogUnsupportedLogged = true;
    }

    @Override // org.chromium.net.CronetEngine
    public void stopNetLog() {
    }

    @Override // org.chromium.net.impl.CronetEngineBase, org.chromium.net.ExperimentalCronetEngine, org.chromium.net.CronetEngine
    public ExperimentalBidirectionalStream.Builder newBidirectionalStreamBuilder(String str, BidirectionalStream.Callback callback, Executor executor) {
        return new BidirectionalStreamBuilderImpl(str, callback, executor, this);
    }

    @Override // org.chromium.net.ExperimentalCronetEngine
    public URLConnection openConnection(URL url, Proxy proxy) throws IOException {
        if (proxy.type() != Proxy.Type.DIRECT) {
            throw new UnsupportedOperationException();
        }
        String protocol = url.getProtocol();
        if ("http".equals(protocol) || Constants.SCHEME.equals(protocol)) {
            return openConnection(url);
        }
        throw new UnsupportedOperationException(C.p("Unexpected protocol:", protocol));
    }
}
