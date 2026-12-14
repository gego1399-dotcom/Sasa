package R1;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import com.talabat.R;

/* loaded from: classes3.dex */
public abstract class N {
    public static void a(WindowInsets windowInsets, View view) {
        View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = (View.OnApplyWindowInsetsListener) view.getTag(R.id.tag_window_insets_animation_callback);
        if (onApplyWindowInsetsListener != null) {
            onApplyWindowInsetsListener.onApplyWindowInsets(view, windowInsets);
        }
    }

    public static H0 b(View view, H0 h02, Rect rect) {
        WindowInsets f6 = h02.f();
        if (f6 != null) {
            return H0.g(view, view.computeSystemWindowInsets(f6, rect));
        }
        rect.setEmpty();
        return h02;
    }

    public static void c(View view, InterfaceC0779x interfaceC0779x) {
        M m = interfaceC0779x != null ? new M(view, interfaceC0779x) : null;
        if (Build.VERSION.SDK_INT < 30) {
            view.setTag(R.id.tag_on_apply_window_listener, m);
        }
        if (view.getTag(R.id.tag_compat_insets_dispatch) != null) {
            return;
        }
        if (m != null) {
            view.setOnApplyWindowInsetsListener(m);
        } else {
            view.setOnApplyWindowInsetsListener((View.OnApplyWindowInsetsListener) view.getTag(R.id.tag_window_insets_animation_callback));
        }
    }
}
