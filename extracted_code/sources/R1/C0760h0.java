package R1;

import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.PathInterpolator;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import com.talabat.R;
import java.util.List;
import n2.C4338a;

/* renamed from: R1.h0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0760h0 extends AbstractC0768l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final PathInterpolator f13165e = new PathInterpolator(BitmapDescriptorFactory.HUE_RED, 1.1f, BitmapDescriptorFactory.HUE_RED, 1.0f);

    /* renamed from: f, reason: collision with root package name */
    public static final C4338a f13166f = new C4338a(0);

    /* renamed from: g, reason: collision with root package name */
    public static final DecelerateInterpolator f13167g = new DecelerateInterpolator(1.5f);

    /* renamed from: h, reason: collision with root package name */
    public static final AccelerateInterpolator f13168h = new AccelerateInterpolator(1.5f);

    public static void f(View view, m0 m0Var) {
        AbstractC0752d0 k10 = k(view);
        if (k10 != null) {
            k10.d(m0Var);
            if (k10.f13136a == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                f(viewGroup.getChildAt(i10), m0Var);
            }
        }
    }

    public static void g(View view, m0 m0Var, H0 h02, boolean z5) {
        AbstractC0752d0 k10 = k(view);
        if (k10 != null) {
            k10.f13137b = h02;
            if (!z5) {
                k10.e(m0Var);
                z5 = k10.f13136a == 0;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                g(viewGroup.getChildAt(i10), m0Var, h02, z5);
            }
        }
    }

    public static void h(View view, H0 h02, List list) {
        AbstractC0752d0 k10 = k(view);
        if (k10 != null) {
            h02 = k10.f(h02, list);
            if (k10.f13136a == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                h(viewGroup.getChildAt(i10), h02, list);
            }
        }
    }

    public static void i(View view, m0 m0Var, io.sentry.internal.debugmeta.b bVar) {
        AbstractC0752d0 k10 = k(view);
        if (k10 != null) {
            k10.g(m0Var, bVar);
            if (k10.f13136a == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                i(viewGroup.getChildAt(i10), m0Var, bVar);
            }
        }
    }

    public static WindowInsets j(View view, WindowInsets windowInsets) {
        return view.getTag(R.id.tag_on_apply_window_listener) != null ? windowInsets : view.onApplyWindowInsets(windowInsets);
    }

    public static AbstractC0752d0 k(View view) {
        Object tag = view.getTag(R.id.tag_window_insets_animation_callback);
        if (tag instanceof ViewOnApplyWindowInsetsListenerC0758g0) {
            return ((ViewOnApplyWindowInsetsListenerC0758g0) tag).f13155a;
        }
        return null;
    }
}
