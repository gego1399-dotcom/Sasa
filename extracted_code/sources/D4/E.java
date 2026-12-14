package D4;

import android.content.Context;
import android.net.Uri;
import android.util.TypedValue;
import android.webkit.ServiceWorkerWebSettings;
import android.webkit.WebView;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import java.util.WeakHashMap;
import java.util.zip.GZIPInputStream;
import org.chromium.support_lib_boundary.JsReplyProxyBoundaryInterface;
import org.chromium.support_lib_boundary.ProxyControllerBoundaryInterface;
import org.chromium.support_lib_boundary.StaticsBoundaryInterface;
import org.chromium.support_lib_boundary.TracingControllerBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessageBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessageCallbackBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessageListenerBoundaryInterface;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewRendererBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewRendererClientBoundaryInterface;
import org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface;

/* loaded from: classes3.dex */
public class E implements WebViewRendererClientBoundaryInterface, WebMessageCallbackBoundaryInterface, WebMessageListenerBoundaryInterface, D {

    /* renamed from: c, reason: collision with root package name */
    public static final String[] f3294c = {"WEB_VIEW_RENDERER_CLIENT_BASIC_USAGE"};

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3295a;

    /* renamed from: b, reason: collision with root package name */
    public Object f3296b;

    public /* synthetic */ E() {
        this.f3295a = 2;
    }

    public static String f(File file) {
        String canonicalPath = file.getCanonicalPath();
        return !canonicalPath.endsWith("/") ? canonicalPath.concat("/") : canonicalPath;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x005d, code lost:
    
        if (r5.equals("mhtml") == false) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String j(java.lang.String r5) {
        /*
            Method dump skipped, instructions count: 1128
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: D4.E.j(java.lang.String):java.lang.String");
    }

    @Override // D4.D
    public String[] a() {
        return ((WebViewProviderFactoryBoundaryInterface) this.f3296b).getSupportedFeatures();
    }

    public boolean b() {
        z.f3356i.getClass();
        return i().getAllowContentAccess();
    }

    public boolean c() {
        z.f3357j.getClass();
        return i().getAllowFileAccess();
    }

    @Override // D4.D
    public WebViewProviderBoundaryInterface createWebView(WebView webView) {
        return (WebViewProviderBoundaryInterface) Zl.b.m(WebViewProviderBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.f3296b).createWebView(webView));
    }

    public boolean d() {
        z.f3358k.getClass();
        return i().getBlockNetworkLoads();
    }

    public int e() {
        z.f3355h.getClass();
        return i().getCacheMode();
    }

    public boolean g() {
        return ((WebSettingsBoundaryInterface) this.f3296b).getEnterpriseAuthenticationAppLinkPolicyEnabled();
    }

    @Override // D4.D
    public ProxyControllerBoundaryInterface getProxyController() {
        return (ProxyControllerBoundaryInterface) Zl.b.m(ProxyControllerBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.f3296b).getProxyController());
    }

    @Override // D4.D
    public StaticsBoundaryInterface getStatics() {
        return (StaticsBoundaryInterface) Zl.b.m(StaticsBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.f3296b).getStatics());
    }

    @Override // org.chromium.support_lib_boundary.FeatureFlagHolderBoundaryInterface
    public String[] getSupportedFeatures() {
        switch (this.f3295a) {
            case 0:
                return f3294c;
            case 3:
                return new String[]{"WEB_MESSAGE_CALLBACK_ON_MESSAGE"};
            default:
                return new String[]{"WEB_MESSAGE_LISTENER", "WEB_MESSAGE_ARRAY_BUFFER"};
        }
    }

    @Override // D4.D
    public TracingControllerBoundaryInterface getTracingController() {
        return (TracingControllerBoundaryInterface) Zl.b.m(TracingControllerBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.f3296b).getTracingController());
    }

    @Override // D4.D
    public WebkitToCompatConverterBoundaryInterface getWebkitToCompatConverter() {
        return (WebkitToCompatConverterBoundaryInterface) Zl.b.m(WebkitToCompatConverterBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.f3296b).getWebkitToCompatConverter());
    }

    public int h() {
        return ((WebSettingsBoundaryInterface) this.f3296b).getForceDark();
    }

    public ServiceWorkerWebSettings i() {
        if (((ServiceWorkerWebSettings) this.f3296b) == null) {
            H h6 = A.f3291a;
            this.f3296b = (ServiceWorkerWebSettings) h6.f3301a.convertServiceWorkerSettings(Proxy.getInvocationHandler(null));
        }
        return (ServiceWorkerWebSettings) this.f3296b;
    }

    public boolean k() {
        return ((WebSettingsBoundaryInterface) this.f3296b).isAlgorithmicDarkeningAllowed();
    }

    public InputStream l(String str) {
        Context context = (Context) this.f3296b;
        if (str.length() > 1 && str.charAt(0) == '/') {
            str = str.substring(1);
        }
        String[] split = str.split("/", -1);
        if (split.length != 2) {
            throw new IllegalArgumentException("Incorrect resource path: ".concat(str));
        }
        String str2 = split[0];
        String str3 = split[1];
        int lastIndexOf = str3.lastIndexOf(46);
        if (lastIndexOf != -1) {
            str3 = str3.substring(0, lastIndexOf);
        }
        int identifier = context.getResources().getIdentifier(str3, str2, context.getPackageName());
        TypedValue typedValue = new TypedValue();
        context.getResources().getValue(identifier, typedValue, true);
        int i10 = typedValue.type;
        if (i10 != 3) {
            throw new IOException(String.format("Expected %s resource to be of TYPE_STRING but was %d", str, Integer.valueOf(i10)));
        }
        InputStream openRawResource = context.getResources().openRawResource(identifier);
        return str.endsWith(".svgz") ? new GZIPInputStream(openRawResource) : openRawResource;
    }

    public void m(boolean z5) {
        ((WebSettingsBoundaryInterface) this.f3296b).setAlgorithmicDarkeningAllowed(z5);
    }

    public void n(boolean z5) {
        z.f3356i.getClass();
        i().setAllowContentAccess(z5);
    }

    public void o(boolean z5) {
        z.f3357j.getClass();
        i().setAllowFileAccess(z5);
    }

    @Override // org.chromium.support_lib_boundary.WebMessageCallbackBoundaryInterface
    public void onMessage(InvocationHandler invocationHandler, InvocationHandler invocationHandler2) {
        C4.n a2 = r.a((WebMessageBoundaryInterface) Zl.b.m(WebMessageBoundaryInterface.class, invocationHandler2));
        if (a2 != null) {
            ((C4.d) this.f3296b).onMessage(new u(invocationHandler), a2);
        }
    }

    @Override // org.chromium.support_lib_boundary.WebMessageListenerBoundaryInterface
    public void onPostMessage(WebView webView, InvocationHandler invocationHandler, Uri uri, boolean z5, InvocationHandler invocationHandler2) {
        C4.n a2 = r.a((WebMessageBoundaryInterface) Zl.b.m(WebMessageBoundaryInterface.class, invocationHandler));
        if (a2 != null) {
            JsReplyProxyBoundaryInterface jsReplyProxyBoundaryInterface = (JsReplyProxyBoundaryInterface) Zl.b.m(JsReplyProxyBoundaryInterface.class, invocationHandler2);
            ((C4.w) this.f3296b).onPostMessage(webView, a2, uri, z5, (k) jsReplyProxyBoundaryInterface.getOrCreatePeer(new j(0, jsReplyProxyBoundaryInterface)));
        }
    }

    @Override // org.chromium.support_lib_boundary.WebViewRendererClientBoundaryInterface
    public void onRendererResponsive(WebView webView, InvocationHandler invocationHandler) {
        WeakHashMap weakHashMap = G.f3298c;
        WebViewRendererBoundaryInterface webViewRendererBoundaryInterface = (WebViewRendererBoundaryInterface) Zl.b.m(WebViewRendererBoundaryInterface.class, invocationHandler);
        ((C4.d) this.f3296b).onRenderProcessResponsive(webView, (G) webViewRendererBoundaryInterface.getOrCreatePeer(new j(1, webViewRendererBoundaryInterface)));
    }

    @Override // org.chromium.support_lib_boundary.WebViewRendererClientBoundaryInterface
    public void onRendererUnresponsive(WebView webView, InvocationHandler invocationHandler) {
        WeakHashMap weakHashMap = G.f3298c;
        WebViewRendererBoundaryInterface webViewRendererBoundaryInterface = (WebViewRendererBoundaryInterface) Zl.b.m(WebViewRendererBoundaryInterface.class, invocationHandler);
        ((C4.d) this.f3296b).onRenderProcessUnresponsive(webView, (G) webViewRendererBoundaryInterface.getOrCreatePeer(new j(1, webViewRendererBoundaryInterface)));
    }

    public void p(boolean z5) {
        z.f3358k.getClass();
        i().setBlockNetworkLoads(z5);
    }

    public void q(int i10) {
        z.f3355h.getClass();
        i().setCacheMode(i10);
    }

    public void r(boolean z5) {
        ((WebSettingsBoundaryInterface) this.f3296b).setEnterpriseAuthenticationAppLinkPolicyEnabled(z5);
    }

    public void s(int i10) {
        ((WebSettingsBoundaryInterface) this.f3296b).setForceDark(i10);
    }

    public void t(int i10) {
        ((WebSettingsBoundaryInterface) this.f3296b).setForceDarkBehavior(i10);
    }

    public void u(boolean z5) {
        ((WebSettingsBoundaryInterface) this.f3296b).setPaymentRequestEnabled(z5);
    }

    public /* synthetic */ E(int i10, Object obj) {
        this.f3295a = i10;
        this.f3296b = obj;
    }
}
