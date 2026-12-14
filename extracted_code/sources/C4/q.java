package C4;

import D4.A;
import D4.AbstractC0257e;
import D4.C0254b;
import D4.E;
import D4.z;
import android.os.Build;
import android.util.Log;
import android.webkit.WebSettings;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* loaded from: classes3.dex */
public abstract class q {
    public static E a(WebSettings webSettings) {
        try {
            return new E(5, (WebSettingsBoundaryInterface) Zl.b.m(WebSettingsBoundaryInterface.class, A.f3291a.f3301a.convertSettings(webSettings)));
        } catch (ClassCastException e10) {
            if (Build.VERSION.SDK_INT != 30 || !"android.webkit.WebSettingsWrapper".equals(webSettings.getClass().getCanonicalName())) {
                throw e10;
            }
            Log.e("WebSettingsCompat", "Error converting WebSettings to Chrome implementation. All AndroidX method calls on this WebSettings instance will be no-op calls. See https://crbug.com/388824130 for more info.", e10);
            return new D4.w(5, null);
        }
    }

    public static void b(WebSettings webSettings, int i10) {
        C0254b c0254b = z.f3338B;
        if (c0254b.a()) {
            AbstractC0257e.l(webSettings, i10);
        } else {
            if (!c0254b.b()) {
                throw z.a();
            }
            a(webSettings).s(i10);
        }
    }

    public static void c(WebSettings webSettings, int i10) {
        if (!z.f3339C.b()) {
            throw z.a();
        }
        a(webSettings).t(i10);
    }

    public static void d(WebSettings webSettings, boolean z5) {
        if (!z.f3347K.b()) {
            throw z.a();
        }
        a(webSettings).u(z5);
    }
}
