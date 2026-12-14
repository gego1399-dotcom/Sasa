package D4;

import C2.P;
import K2.C0537b;
import K2.C0541f;
import S0.u0;
import android.app.ForegroundServiceStartNotAllowedException;
import android.app.Notification;
import android.content.res.ColorStateList;
import android.graphics.Insets;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.ColorStateListDrawable;
import android.graphics.drawable.Drawable;
import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.os.Build;
import android.os.Trace;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.contentcapture.ContentCaptureSession;
import android.webkit.WebSettings;
import androidx.compose.ui.node.LayoutNode;
import androidx.work.impl.foreground.SystemForegroundService;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import com.pichillilorenzo.flutter_inappwebview_android.webview.in_app_webview.InAppWebView;
import hd.J;
import hd.l0;
import io.sentry.ILogger;
import io.sentry.m1;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import z2.C5379e;

/* renamed from: D4.e, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC0257e {
    public static void a(AudioAttributes.Builder builder) {
        builder.setHapticChannelsMuted(true);
    }

    public static final void b(View view, ViewTreeObserver.OnDrawListener listener) {
        Intrinsics.d(listener, "listener");
        if (view == null || view.getViewTreeObserver() == null || !view.getViewTreeObserver().isAlive()) {
            return;
        }
        try {
            view.getViewTreeObserver().addOnDrawListener(listener);
        } catch (IllegalStateException unused) {
        }
    }

    public static ColorStateList c(Drawable drawable) {
        if (drawable instanceof ColorDrawable) {
            return ColorStateList.valueOf(((ColorDrawable) drawable).getColor());
        }
        if (Build.VERSION.SDK_INT < 29 || !(drawable instanceof ColorStateListDrawable)) {
            return null;
        }
        return ((ColorStateListDrawable) drawable).getColorStateList();
    }

    public static ContentCaptureSession d(View view) {
        return view.getContentCaptureSession();
    }

    public static l0 e(C5379e c5379e) {
        hd.E z5 = J.z();
        cc.i it = C0537b.f8970e.keySet().iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            int intValue = num.intValue();
            if (Build.VERSION.SDK_INT >= P.t(intValue) && AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setChannelMask(12).setEncoding(intValue).setSampleRate(48000).build(), c5379e.a())) {
                z5.b(num);
            }
        }
        z5.b(2);
        return z5.g();
    }

    public static int f(int i10, int i11, C5379e c5379e) {
        for (int i12 = 10; i12 > 0; i12--) {
            int u = P.u(i12);
            if (u != 0 && AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setEncoding(i10).setSampleRate(i11).setChannelMask(u).build(), c5379e.a())) {
                return i12;
            }
        }
        return 0;
    }

    public static C0541f g(AudioFormat audioFormat, AudioAttributes audioAttributes, boolean z5) {
        if (!AudioManager.isOffloadedPlaybackSupported(audioFormat, audioAttributes)) {
            return C0541f.f8987d;
        }
        E3.f fVar = new E3.f();
        fVar.f3796a = true;
        fVar.f3798c = z5;
        return fVar.b();
    }

    public static final Pair h(View view) {
        if (view.isAttachedToWindow() && view.getWindowVisibility() == 0) {
            Object obj = view;
            while (obj instanceof View) {
                float transitionAlpha = Build.VERSION.SDK_INT >= 29 ? ((View) obj).getTransitionAlpha() : 1.0f;
                View view2 = (View) obj;
                if (view2.getAlpha() <= BitmapDescriptorFactory.HUE_RED || transitionAlpha <= BitmapDescriptorFactory.HUE_RED || view2.getVisibility() != 0) {
                    return new Pair(Boolean.FALSE, null);
                }
                obj = view2.getParent();
            }
            Rect rect = new Rect();
            return new Pair(Boolean.valueOf(view.getGlobalVisibleRect(rect, new Point())), rect);
        }
        return new Pair(Boolean.FALSE, null);
    }

    public static Insets i(int i10, int i11, int i12, int i13) {
        return Insets.of(i10, i11, i12, i13);
    }

    public static final void j(View view, io.sentry.android.replay.C c2) {
        if (view == null || view.getViewTreeObserver() == null || !view.getViewTreeObserver().isAlive()) {
            return;
        }
        try {
            view.getViewTreeObserver().removeOnPreDrawListener(c2);
        } catch (IllegalStateException unused) {
        }
    }

    public static void k(AudioAttributes.Builder builder) {
        builder.setAllowedCapturePolicy(1);
    }

    public static void l(WebSettings webSettings, int i10) {
        webSettings.setForceDark(i10);
    }

    public static void m(InAppWebView inAppWebView, C4.d dVar) {
        inAppWebView.setWebViewRenderProcessClient(dVar != null ? new F(dVar) : null);
    }

    public static void n(SystemForegroundService systemForegroundService, int i10, Notification notification, int i11) {
        systemForegroundService.startForeground(i10, notification, i11);
    }

    public static void o(SystemForegroundService systemForegroundService, int i10, Notification notification, int i11) {
        try {
            systemForegroundService.startForeground(i10, notification, i11);
        } catch (ForegroundServiceStartNotAllowedException e10) {
            O4.y c2 = O4.y.c();
            String str = SystemForegroundService.f22608e;
            if (c2.f11161a <= 5) {
                Log.w(str, "Unable to start foreground service", e10);
            }
        } catch (SecurityException e11) {
            O4.y c4 = O4.y.c();
            String str2 = SystemForegroundService.f22608e;
            if (c4.f11161a <= 5) {
                Log.w(str2, "Unable to start foreground service", e11);
            }
        }
    }

    public static final void p(long j10, String str) {
        if (Build.VERSION.SDK_INT >= 29) {
            Trace.setCounter(str, j10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void q(View view, io.sentry.android.replay.viewhierarchy.g gVar, m1 options, ILogger logger, List list) {
        boolean equalsIgnoreCase;
        LayoutNode root;
        Intrinsics.d(options, "options");
        Intrinsics.d(logger, "logger");
        if (view instanceof ViewGroup) {
            Object obj = io.sentry.android.replay.viewhierarchy.b.f48965a;
            int i10 = 0;
            if (StringsKt.w1(view.getClass().getName(), "AndroidComposeView", false)) {
                try {
                    u0 u0Var = view instanceof u0 ? (u0) view : null;
                    if (u0Var != null && (root = u0Var.getRoot()) != null) {
                        io.sentry.android.replay.viewhierarchy.b.b(root, gVar, true, options, logger);
                        return;
                    }
                } finally {
                    if (equalsIgnoreCase) {
                    }
                }
            }
            ViewGroup viewGroup = (ViewGroup) view;
            if (viewGroup.getChildCount() == 0) {
                return;
            }
            ArrayList arrayList = new ArrayList(viewGroup.getChildCount());
            int childCount = viewGroup.getChildCount();
            while (i10 < childCount) {
                View childAt = viewGroup.getChildAt(i10);
                if (childAt != null) {
                    viewGroup.indexOfChild(childAt);
                    io.sentry.android.replay.viewhierarchy.g H4 = io.sentry.config.a.H(childAt, gVar, options);
                    arrayList.add(H4);
                    if (list != null && (H4 instanceof io.sentry.android.replay.viewhierarchy.e) && H4.f48977e) {
                        list.add(H4);
                    }
                    q(childAt, H4, options, logger, list);
                }
                i10++;
            }
            gVar.f48979g = arrayList;
        }
    }
}
