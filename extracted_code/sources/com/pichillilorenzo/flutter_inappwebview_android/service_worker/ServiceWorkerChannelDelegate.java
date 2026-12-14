package com.pichillilorenzo.flutter_inappwebview_android.service_worker;

import C4.d;
import C4.j;
import D4.E;
import com.pichillilorenzo.flutter_inappwebview_android.Util;
import com.pichillilorenzo.flutter_inappwebview_android.types.BaseCallbackResultImpl;
import com.pichillilorenzo.flutter_inappwebview_android.types.ChannelDelegateImpl;
import com.pichillilorenzo.flutter_inappwebview_android.types.SyncBaseCallbackResultImpl;
import com.pichillilorenzo.flutter_inappwebview_android.types.WebResourceRequestExt;
import com.pichillilorenzo.flutter_inappwebview_android.types.WebResourceResponseExt;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.Map;

/* loaded from: classes.dex */
public class ServiceWorkerChannelDelegate extends ChannelDelegateImpl {
    private ServiceWorkerManager serviceWorkerManager;

    /* loaded from: classes4.dex */
    public static class ShouldInterceptRequestCallback extends BaseCallbackResultImpl<WebResourceResponseExt> {
        @Override // com.pichillilorenzo.flutter_inappwebview_android.types.BaseCallbackResultImpl, com.pichillilorenzo.flutter_inappwebview_android.types.ICallbackResult
        public WebResourceResponseExt decodeResult(Object obj) {
            return WebResourceResponseExt.fromMap((Map) obj);
        }
    }

    /* loaded from: classes4.dex */
    public static class SyncShouldInterceptRequestCallback extends SyncBaseCallbackResultImpl<WebResourceResponseExt> {
        @Override // com.pichillilorenzo.flutter_inappwebview_android.types.BaseCallbackResultImpl, com.pichillilorenzo.flutter_inappwebview_android.types.ICallbackResult
        public WebResourceResponseExt decodeResult(Object obj) {
            return new ShouldInterceptRequestCallback().decodeResult(obj);
        }
    }

    public ServiceWorkerChannelDelegate(ServiceWorkerManager serviceWorkerManager, MethodChannel methodChannel) {
        super(methodChannel);
        this.serviceWorkerManager = serviceWorkerManager;
    }

    @Override // com.pichillilorenzo.flutter_inappwebview_android.types.ChannelDelegateImpl, com.pichillilorenzo.flutter_inappwebview_android.types.Disposable
    public void dispose() {
        super.dispose();
        this.serviceWorkerManager = null;
    }

    @Override // com.pichillilorenzo.flutter_inappwebview_android.types.ChannelDelegateImpl, com.pichillilorenzo.flutter_inappwebview_android.types.IChannelDelegate, io.flutter.plugin.common.d
    public void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        E b7;
        ServiceWorkerManager.init();
        j jVar = ServiceWorkerManager.serviceWorkerController;
        b7 = jVar != null ? jVar.b() : null;
        String str = methodCall.f47337a;
        str.getClass();
        switch (str) {
            case "getAllowContentAccess":
                if (b7 != null && d.b("SERVICE_WORKER_CONTENT_ACCESS")) {
                    result.success(Boolean.valueOf(b7.b()));
                    break;
                } else {
                    result.success(Boolean.FALSE);
                    break;
                }
            case "setServiceWorkerClient":
                if (this.serviceWorkerManager == null) {
                    result.success(Boolean.FALSE);
                    break;
                } else {
                    this.serviceWorkerManager.setServiceWorkerClient((Boolean) methodCall.a("isNull"));
                    result.success(Boolean.TRUE);
                    break;
                }
            case "getCacheMode":
                if (b7 != null && d.b("SERVICE_WORKER_CACHE_MODE")) {
                    result.success(Integer.valueOf(b7.e()));
                    break;
                } else {
                    result.success(null);
                    break;
                }
                break;
            case "getAllowFileAccess":
                if (b7 != null && d.b("SERVICE_WORKER_FILE_ACCESS")) {
                    result.success(Boolean.valueOf(b7.c()));
                    break;
                } else {
                    result.success(Boolean.FALSE);
                    break;
                }
            case "setCacheMode":
                if (b7 != null && d.b("SERVICE_WORKER_CACHE_MODE")) {
                    b7.q(((Integer) methodCall.a("mode")).intValue());
                }
                result.success(Boolean.TRUE);
                break;
            case "setBlockNetworkLoads":
                if (b7 != null && d.b("SERVICE_WORKER_BLOCK_NETWORK_LOADS")) {
                    b7.p(((Boolean) methodCall.a("flag")).booleanValue());
                }
                result.success(Boolean.TRUE);
                break;
            case "setAllowContentAccess":
                if (b7 != null && d.b("SERVICE_WORKER_CONTENT_ACCESS")) {
                    b7.n(((Boolean) methodCall.a("allow")).booleanValue());
                }
                result.success(Boolean.TRUE);
                break;
            case "setAllowFileAccess":
                if (b7 != null && d.b("SERVICE_WORKER_FILE_ACCESS")) {
                    b7.o(((Boolean) methodCall.a("allow")).booleanValue());
                }
                result.success(Boolean.TRUE);
                break;
            case "getBlockNetworkLoads":
                if (b7 != null && d.b("SERVICE_WORKER_BLOCK_NETWORK_LOADS")) {
                    result.success(Boolean.valueOf(b7.d()));
                    break;
                } else {
                    result.success(Boolean.FALSE);
                    break;
                }
                break;
            default:
                result.notImplemented();
                break;
        }
    }

    public void shouldInterceptRequest(WebResourceRequestExt webResourceRequestExt, ShouldInterceptRequestCallback shouldInterceptRequestCallback) {
        MethodChannel channel = getChannel();
        if (channel == null) {
            return;
        }
        channel.a("shouldInterceptRequest", webResourceRequestExt.toMap(), shouldInterceptRequestCallback);
    }

    public WebResourceResponseExt shouldInterceptRequest(WebResourceRequestExt webResourceRequestExt) {
        MethodChannel channel = getChannel();
        if (channel == null) {
            return null;
        }
        return (WebResourceResponseExt) Util.invokeMethodAndWaitResult(channel, "shouldInterceptRequest", webResourceRequestExt.toMap(), new SyncShouldInterceptRequestCallback());
    }
}
