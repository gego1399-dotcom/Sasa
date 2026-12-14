package C4;

import D4.AbstractC0256d;
import D4.AbstractC0257e;
import D4.B;
import D4.C;
import D4.C0254b;
import D4.E;
import D4.z;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Looper;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import com.pichillilorenzo.flutter_inappwebview_android.webview.in_app_webview.InAppWebView;
import com.pichillilorenzo.flutter_inappwebview_android.webview.in_app_webview.InAppWebViewRenderProcessClient;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import org.chromium.support_lib_boundary.ScriptHandlerBoundaryInterface;

/* loaded from: classes3.dex */
public abstract class x {

    /* renamed from: a, reason: collision with root package name */
    public static final Uri f2570a = Uri.parse("*");

    /* renamed from: b, reason: collision with root package name */
    public static final Uri f2571b = Uri.parse("");

    /* renamed from: c, reason: collision with root package name */
    public static final WeakHashMap f2572c = new WeakHashMap();

    public static D4.n a(WebView webView, String str, Set set) {
        if (!z.f3341E.b()) {
            throw z.a();
        }
        C e10 = e(webView);
        return new D4.n((ScriptHandlerBoundaryInterface) Zl.b.m(ScriptHandlerBoundaryInterface.class, e10.f3293a.addDocumentStartJavaScript(str, (String[]) set.toArray(new String[0]))));
    }

    public static void b(WebView webView, String str, Set set, w wVar) {
        if (!z.f3340D.b()) {
            throw z.a();
        }
        C e10 = e(webView);
        e10.f3293a.addWebMessageListener(str, (String[]) set.toArray(new String[0]), new Zl.a(new E(4, wVar)));
    }

    public static void c(WebView webView) {
        if (Build.VERSION.SDK_INT < 28) {
            try {
                Method declaredMethod = WebView.class.getDeclaredMethod("checkThread", null);
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(webView, null);
                return;
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e10) {
                throw new RuntimeException(e10);
            }
        }
        Looper r5 = D0.o.r(webView);
        if (r5 == Looper.myLooper()) {
            return;
        }
        throw new RuntimeException("A WebView method was called on thread '" + Thread.currentThread().getName() + "'. All WebView methods must be called on the same thread. (Expected Looper " + r5 + " called on " + Looper.myLooper() + ", FYI main Looper is " + Looper.getMainLooper() + ")");
    }

    public static PackageInfo d(Context context) {
        PackageInfo currentWebViewPackage = WebView.getCurrentWebViewPackage();
        if (currentWebViewPackage != null) {
            return currentWebViewPackage;
        }
        try {
            String str = (String) Class.forName("android.webkit.WebViewUpdateService").getMethod("getCurrentWebViewPackageName", null).invoke(null, null);
            if (str != null) {
                return context.getPackageManager().getPackageInfo(str, 0);
            }
        } catch (PackageManager.NameNotFoundException | ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
        }
        return null;
    }

    public static C e(WebView webView) {
        if (!z.f3346J.b()) {
            return new C(B.f3292a.createWebView(webView));
        }
        WeakHashMap weakHashMap = f2572c;
        C c2 = (C) weakHashMap.get(webView);
        if (c2 != null) {
            return c2;
        }
        C c4 = new C(B.f3292a.createWebView(webView));
        weakHashMap.put(webView, c4);
        return c4;
    }

    public static Uri f() {
        C0254b c0254b = z.f3353f;
        if (c0254b.a()) {
            return AbstractC0256d.b();
        }
        if (c0254b.b()) {
            return B.f3292a.getStatics().getSafeBrowsingPrivacyPolicyUrl();
        }
        throw z.a();
    }

    public static String g() {
        if (z.f3343G.b()) {
            return B.f3292a.getStatics().getVariationsHeader();
        }
        throw z.a();
    }

    public static boolean h() {
        if (z.f3337A.b()) {
            return B.f3292a.getStatics().isMultiProcessEnabled();
        }
        throw z.a();
    }

    public static void i(WebView webView, n nVar, Uri uri) {
        int i10 = nVar.f2560d;
        if (f2570a.equals(uri)) {
            uri = f2571b;
        }
        C0254b c0254b = z.f3364s;
        if (i10 == 0) {
            webView.postWebMessage(D4.u.b(nVar), uri);
            return;
        }
        if (!c0254b.b() || (i10 != 0 && (i10 != 1 || !z.f3362q.b()))) {
            throw z.a();
        }
        c(webView);
        e(webView).f3293a.postMessageToMainFrame(new Zl.a(new D4.r(nVar)), uri);
    }

    public static void j(HashSet hashSet, ValueCallback valueCallback) {
        C0254b c0254b = z.f3352e;
        C0254b c0254b2 = z.f3351d;
        if (c0254b.b()) {
            B.f3292a.getStatics().setSafeBrowsingAllowlist(hashSet, valueCallback);
            return;
        }
        ArrayList arrayList = new ArrayList(hashSet);
        if (c0254b2.a()) {
            AbstractC0256d.e(arrayList, valueCallback);
        } else {
            if (!c0254b2.b()) {
                throw z.a();
            }
            B.f3292a.getStatics().setSafeBrowsingWhitelist(arrayList, valueCallback);
        }
    }

    public static void k(List list, ValueCallback valueCallback) {
        j(new HashSet(list), valueCallback);
    }

    public static void l(InAppWebView inAppWebView, InAppWebViewRenderProcessClient inAppWebViewRenderProcessClient) {
        C0254b c0254b = z.f3368x;
        if (c0254b.a()) {
            AbstractC0257e.m(inAppWebView, inAppWebViewRenderProcessClient);
        } else {
            if (!c0254b.b()) {
                throw z.a();
            }
            c(inAppWebView);
            e(inAppWebView).f3293a.setWebViewRendererClient(inAppWebViewRenderProcessClient != null ? new Zl.a(new E(0, inAppWebViewRenderProcessClient)) : null);
        }
    }
}
