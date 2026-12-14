package q9;

import I.C0473p;
import Na.X;
import R1.N;
import R1.W;
import android.R;
import android.app.Activity;
import android.os.Build;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.CookieManager;
import android.webkit.WebSettings;
import android.widget.FrameLayout;
import android.window.OnBackInvokedCallback;
import androidx.lifecycle.InterfaceC1349x;
import com.google.android.recaptcha.internal.C2546t2;
import com.huawei.hms.android.SystemUtils;
import com.oppwa.mobile.connect.checkout.uicomponent.UiComponentContainer;
import com.shakebugs.shake.internal.O2;
import e.InterfaceC3078D;
import j6.C3927b;
import java.net.URI;
import java.util.ArrayList;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import mi.C4315u0;
import s9.C4792a;
import u9.C4915b;

/* loaded from: classes3.dex */
public final class n implements InterfaceC4650a {

    /* renamed from: a, reason: collision with root package name */
    public final Activity f54344a;

    /* renamed from: b, reason: collision with root package name */
    public final P8.b f54345b;

    /* renamed from: c, reason: collision with root package name */
    public final C0473p f54346c;

    /* renamed from: d, reason: collision with root package name */
    public final u9.d f54347d;

    /* renamed from: e, reason: collision with root package name */
    public X f54348e;

    /* renamed from: f, reason: collision with root package name */
    public C2546t2 f54349f;

    /* renamed from: g, reason: collision with root package name */
    public final AtomicBoolean f54350g;

    /* renamed from: h, reason: collision with root package name */
    public final int f54351h;

    /* renamed from: i, reason: collision with root package name */
    public final ArrayList f54352i;

    public n(Activity activity, m9.g processResultUseCase, C0473p c0473p, u9.d dVar) {
        Intrinsics.d(processResultUseCase, "processResultUseCase");
        this.f54344a = activity;
        this.f54345b = processResultUseCase;
        this.f54346c = c0473p;
        this.f54347d = dVar;
        this.f54350g = new AtomicBoolean(false);
        this.f54351h = Build.VERSION.SDK_INT;
        this.f54352i = new ArrayList();
    }

    public static Unit b(n nVar, k kVar) {
        nVar.f54344a.getOnBackInvokedDispatcher().unregisterOnBackInvokedCallback(kVar);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // q9.InterfaceC4650a
    public final void a(C4792a c4792a) {
        String str = c4792a.f54857a;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        u9.d dVar = this.f54347d;
        dVar.f55440c = elapsedRealtime;
        String str2 = SystemUtils.UNKNOWN;
        try {
            String host = new URI(str).getHost();
            if (host != null) {
                if (host.length() == 0) {
                    host = null;
                }
                if (host != null) {
                    str2 = host;
                }
            }
        } catch (Exception unused) {
        }
        dVar.f55441d = str2;
        dVar.f55442e = 0L;
        dVar.f55443f = 0L;
        dVar.f55444g = false;
        dVar.f55445h = false;
        dVar.f55446i = null;
        Activity activity = this.f54344a;
        Activity activity2 = (activity.isFinishing() || activity.isDestroyed()) ? null : activity;
        ViewGroup viewGroup = activity2 != null ? (ViewGroup) activity2.findViewById(R.id.content) : null;
        if (viewGroup == null) {
            this.f54346c.invoke(dVar.b(UiComponentContainer.RESULT_ERROR, "host_activity_unavailable"));
            return;
        }
        final X x10 = new X(activity, 2);
        WebSettings settings = x10.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setAllowFileAccess(false);
        settings.setAllowContentAccess(false);
        settings.setMixedContentMode(2);
        settings.setCacheMode(2);
        CookieManager.getInstance().setAcceptThirdPartyCookies(x10, true);
        x10.setRendererPriorityPolicy(2, false);
        x10.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        x10.setBackgroundColor(-1);
        x10.setFocusableInTouchMode(true);
        x10.requestFocus();
        x10.setWebViewClient(new C4915b(new W7.h(21, this, c4792a), new com.deliveryhero.perseus.e(26, this), dVar));
        x10.setWebChromeClient(new ii.i(dVar));
        x10.loadUrl(str);
        this.f54348e = x10;
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        FrameLayout frameLayout = new FrameLayout(x10.getContext());
        frameLayout.addView(x10, layoutParams);
        viewGroup.addView(frameLayout, layoutParams);
        frameLayout.setFitsSystemWindows(true);
        C4315u0 c4315u0 = new C4315u0(17);
        WeakHashMap weakHashMap = W.f13115a;
        N.c(frameLayout, c4315u0);
        frameLayout.requestApplyInsets();
        this.f54349f = new C2546t2(activity, new O2(1, this, n.class, "handleHostActivityDestroyed", "handleHostActivityDestroyed(Lcom/checkout/components/redirecthandler/webview/HostActivityDestructionCause;)V", 0, 23));
        x10.setOnKeyListener(new View.OnKeyListener() { // from class: q9.i
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i10, KeyEvent keyEvent) {
                if (i10 != 4 || keyEvent.getAction() != 1) {
                    return false;
                }
                X x11 = x10;
                if (x11.canGoBack()) {
                    x11.goBack();
                    return true;
                }
                n nVar = n.this;
                nVar.f54346c.invoke(nVar.f54347d.b("dismissed", "user_back_press"));
                nVar.c();
                return true;
            }
        });
        boolean z5 = activity instanceof InterfaceC3078D;
        ArrayList arrayList = this.f54352i;
        if (z5) {
            m mVar = new m(this, x10);
            ((InterfaceC3078D) activity).getOnBackPressedDispatcher().a((InterfaceC1349x) activity, mVar);
            arrayList.add(new com.deliveryhero.perseus.e(25, mVar));
        }
        if (this.f54351h >= 33) {
            OnBackInvokedCallback onBackInvokedCallback = new OnBackInvokedCallback() { // from class: q9.k
                public final void onBackInvoked() {
                    X x11 = x10;
                    if (x11.canGoBack()) {
                        x11.goBack();
                        return;
                    }
                    n nVar = n.this;
                    nVar.f54346c.invoke(nVar.f54347d.b("dismissed", "user_back_press"));
                    nVar.c();
                }
            };
            activity.getOnBackInvokedDispatcher().registerOnBackInvokedCallback(1000000, onBackInvokedCallback);
            arrayList.add(new C3927b(9, this, onBackInvokedCallback));
        }
    }

    public final void c() {
        C2546t2 c2546t2 = this.f54349f;
        if (c2546t2 != null) {
            ((Activity) c2546t2.f32654b).getApplication().unregisterActivityLifecycleCallbacks(c2546t2);
        }
        this.f54349f = null;
        ArrayList arrayList = this.f54352i;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            ((Function0) obj).invoke();
        }
        arrayList.clear();
        X x10 = this.f54348e;
        if (x10 != null) {
            ViewParent parent = x10.getParent();
            FrameLayout frameLayout = parent instanceof FrameLayout ? (FrameLayout) parent : null;
            if (frameLayout != null) {
                WeakHashMap weakHashMap = W.f13115a;
                N.c(frameLayout, null);
            }
            if (frameLayout != null) {
                frameLayout.removeView(x10);
            }
            ViewParent parent2 = frameLayout != null ? frameLayout.getParent() : null;
            ViewGroup viewGroup = parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null;
            if (viewGroup != null) {
                viewGroup.removeView(frameLayout);
            }
            x10.destroy();
            if (frameLayout != null) {
                frameLayout.removeAllViews();
            }
            this.f54348e = null;
        }
    }
}
