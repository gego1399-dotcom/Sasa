package C4;

import D4.A;
import D4.AbstractC0255c;
import D4.C0254b;
import D4.InterfaceC0259g;
import D4.z;
import Rh.C;
import android.content.Context;
import android.webkit.CookieManager;
import android.webkit.WebView;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.chromium.support_lib_boundary.WebViewCookieManagerBoundaryInterface;

/* loaded from: classes3.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    public static final D4.l f2551a = new D4.l();

    public static List a(CookieManager cookieManager, String str) {
        if (z.f3345I.b()) {
            return ((WebViewCookieManagerBoundaryInterface) Zl.b.m(WebViewCookieManagerBoundaryInterface.class, A.f3291a.f3301a.convertCookieManager(cookieManager))).getCookieInfo(str);
        }
        throw z.a();
    }

    public static boolean b(String str) {
        C0254b c0254b = z.f3348a;
        Set<InterfaceC0259g> unmodifiableSet = Collections.unmodifiableSet(AbstractC0255c.f3304c);
        HashSet hashSet = new HashSet();
        for (InterfaceC0259g interfaceC0259g : unmodifiableSet) {
            if (((AbstractC0255c) interfaceC0259g).f3305a.equals(str)) {
                hashSet.add(interfaceC0259g);
            }
        }
        if (hashSet.isEmpty()) {
            throw new RuntimeException(C.p("Unknown feature ", str));
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            AbstractC0255c abstractC0255c = (AbstractC0255c) ((InterfaceC0259g) it.next());
            if (abstractC0255c.a() || abstractC0255c.b()) {
                return true;
            }
        }
        return false;
    }

    public static boolean c(Context context, String str) {
        C0254b c0254b = z.f3348a;
        Set<D4.p> unmodifiableSet = Collections.unmodifiableSet(D4.p.f3319d);
        HashSet hashSet = new HashSet();
        for (D4.p pVar : unmodifiableSet) {
            if (pVar.f3320a.equals(str)) {
                hashSet.add(pVar);
            }
        }
        if (hashSet.isEmpty()) {
            throw new RuntimeException(C.p("Unknown feature ", str));
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            if (((D4.p) it.next()).a(context)) {
                return true;
            }
        }
        return false;
    }

    public abstract void onMessage(o oVar, n nVar);

    public abstract void onRenderProcessResponsive(WebView webView, y yVar);

    public abstract void onRenderProcessUnresponsive(WebView webView, y yVar);
}
