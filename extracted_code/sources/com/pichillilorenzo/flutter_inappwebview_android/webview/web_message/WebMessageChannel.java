package com.pichillilorenzo.flutter_inappwebview_android.webview.web_message;

import A.B;
import C4.d;
import C4.n;
import C4.o;
import C4.x;
import D4.E;
import D4.t;
import D4.u;
import D4.z;
import Rh.C;
import Zl.a;
import android.net.Uri;
import android.webkit.ValueCallback;
import com.pichillilorenzo.flutter_inappwebview_android.types.Disposable;
import com.pichillilorenzo.flutter_inappwebview_android.types.WebMessageCompatExt;
import com.pichillilorenzo.flutter_inappwebview_android.types.WebMessagePort;
import com.pichillilorenzo.flutter_inappwebview_android.types.WebMessagePortCompatExt;
import com.pichillilorenzo.flutter_inappwebview_android.webview.InAppWebViewInterface;
import com.pichillilorenzo.flutter_inappwebview_android.webview.in_app_webview.InAppWebView;
import io.flutter.plugin.common.MethodChannel;
import io.sentry.protocol.User;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes4.dex */
public class WebMessageChannel implements Disposable {
    protected static final String LOG_TAG = "WebMessageChannel";
    public static final String METHOD_CHANNEL_NAME_PREFIX = "com.pichillilorenzo/flutter_inappwebview_web_message_channel_";
    public WebMessageChannelChannelDelegate channelDelegate;
    public final List<o> compatPorts;

    /* renamed from: id, reason: collision with root package name */
    public String f40028id;
    public final List<WebMessagePort> ports;
    public InAppWebViewInterface webView;

    public WebMessageChannel(String str, InAppWebViewInterface inAppWebViewInterface) {
        o[] oVarArr;
        this.f40028id = str;
        this.channelDelegate = new WebMessageChannelChannelDelegate(this, new MethodChannel(inAppWebViewInterface.getPlugin().messenger, C.p(METHOD_CHANNEL_NAME_PREFIX, str)));
        if (inAppWebViewInterface instanceof InAppWebView) {
            Uri uri = x.f2570a;
            android.webkit.WebMessagePort[] createWebMessageChannel = ((InAppWebView) inAppWebViewInterface).createWebMessageChannel();
            if (createWebMessageChannel == null) {
                oVarArr = null;
            } else {
                o[] oVarArr2 = new o[createWebMessageChannel.length];
                for (int i10 = 0; i10 < createWebMessageChannel.length; i10++) {
                    oVarArr2[i10] = new u(createWebMessageChannel[i10]);
                }
                oVarArr = oVarArr2;
            }
            this.compatPorts = new ArrayList(Arrays.asList(oVarArr));
            this.ports = new ArrayList();
        } else {
            this.ports = Arrays.asList(new WebMessagePort("port1", this), new WebMessagePort("port2", this));
            this.compatPorts = new ArrayList();
        }
        this.webView = inAppWebViewInterface;
    }

    public void closeForInAppWebView(Integer num, MethodChannel.Result result) {
        if (this.webView == null || this.compatPorts.size() <= 0 || !d.b("WEB_MESSAGE_PORT_CLOSE")) {
            result.success(Boolean.TRUE);
            return;
        }
        try {
            ((u) this.compatPorts.get(num.intValue())).d().close();
            result.success(Boolean.TRUE);
        } catch (Exception e10) {
            result.error(LOG_TAG, e10.getMessage(), null);
        }
    }

    @Override // com.pichillilorenzo.flutter_inappwebview_android.types.Disposable
    public void dispose() {
        if (d.b("WEB_MESSAGE_PORT_CLOSE")) {
            Iterator<o> it = this.compatPorts.iterator();
            while (it.hasNext()) {
                try {
                    ((u) it.next()).d().close();
                } catch (Exception unused) {
                }
            }
        }
        WebMessageChannelChannelDelegate webMessageChannelChannelDelegate = this.channelDelegate;
        if (webMessageChannelChannelDelegate != null) {
            webMessageChannelChannelDelegate.dispose();
            this.channelDelegate = null;
        }
        this.compatPorts.clear();
        this.webView = null;
    }

    public void initJsInstance(InAppWebViewInterface inAppWebViewInterface, final ValueCallback<WebMessageChannel> valueCallback) {
        if (inAppWebViewInterface != null) {
            inAppWebViewInterface.evaluateJavascript(B.q(new StringBuilder("(function() {window.flutter_inappwebview._webMessageChannels['"), this.f40028id, "'] = new MessageChannel();})();"), null, new ValueCallback<String>() { // from class: com.pichillilorenzo.flutter_inappwebview_android.webview.web_message.WebMessageChannel.1
                @Override // android.webkit.ValueCallback
                public void onReceiveValue(String str) {
                    valueCallback.onReceiveValue(this);
                }
            });
        } else {
            valueCallback.onReceiveValue(this);
        }
    }

    public void onMessage(int i10, WebMessageCompatExt webMessageCompatExt) {
        WebMessageChannelChannelDelegate webMessageChannelChannelDelegate = this.channelDelegate;
        if (webMessageChannelChannelDelegate != null) {
            webMessageChannelChannelDelegate.onMessage(i10, webMessageCompatExt);
        }
    }

    public void postMessageForInAppWebView(Integer num, WebMessageCompatExt webMessageCompatExt, MethodChannel.Result result) {
        if (this.webView == null || this.compatPorts.size() <= 0 || !d.b("WEB_MESSAGE_PORT_POST_MESSAGE")) {
            result.success(Boolean.TRUE);
            return;
        }
        o oVar = this.compatPorts.get(num.intValue());
        ArrayList arrayList = new ArrayList();
        List<WebMessagePortCompatExt> ports = webMessageCompatExt.getPorts();
        if (ports != null) {
            for (WebMessagePortCompatExt webMessagePortCompatExt : ports) {
                WebMessageChannel webMessageChannel = this.webView.getWebMessageChannels().get(webMessagePortCompatExt.getWebMessageChannelId());
                if (webMessageChannel != null) {
                    arrayList.add(webMessageChannel.compatPorts.get(webMessagePortCompatExt.getIndex()));
                }
            }
        }
        Object data = webMessageCompatExt.getData();
        try {
            if (d.b("WEB_MESSAGE_ARRAY_BUFFER") && data != null && webMessageCompatExt.getType() == 1) {
                oVar.a(new n((byte[]) data, (o[]) arrayList.toArray(new o[0])));
            } else {
                oVar.a(new n(data != null ? data.toString() : null, (o[]) arrayList.toArray(new o[0])));
            }
            result.success(Boolean.TRUE);
        } catch (Exception e10) {
            result.error(LOG_TAG, e10.getMessage(), null);
        }
    }

    public void setWebMessageCallbackForInAppWebView(final int i10, MethodChannel.Result result) {
        if (this.webView == null || this.compatPorts.size() <= 0 || !d.b("WEB_MESSAGE_PORT_SET_MESSAGE_CALLBACK")) {
            result.success(Boolean.TRUE);
            return;
        }
        o oVar = this.compatPorts.get(i10);
        try {
            d dVar = new d() { // from class: com.pichillilorenzo.flutter_inappwebview_android.webview.web_message.WebMessageChannel.2
                @Override // C4.d
                public void onMessage(o oVar2, n nVar) {
                    this.onMessage(i10, nVar != null ? WebMessageCompatExt.fromMapWebMessageCompat(nVar) : null);
                }
            };
            u uVar = (u) oVar;
            uVar.getClass();
            if (z.f3363r.b()) {
                uVar.c().setWebMessageCallback(new a(new E(3, dVar)));
            } else {
                uVar.d().setWebMessageCallback(new t(dVar));
            }
            result.success(Boolean.TRUE);
        } catch (Exception e10) {
            result.error(LOG_TAG, e10.getMessage(), null);
        }
    }

    public Map<String, Object> toMap() {
        HashMap hashMap = new HashMap();
        hashMap.put(User.JsonKeys.ID, this.f40028id);
        return hashMap;
    }
}
