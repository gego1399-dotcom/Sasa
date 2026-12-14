package R1;

import android.os.Build;
import android.view.View;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import com.talabat.R;

/* loaded from: classes3.dex */
public final class m0 {

    /* renamed from: a, reason: collision with root package name */
    public AbstractC0768l0 f13183a;

    public m0(int i10, Interpolator interpolator, long j10) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.f13183a = new C0766k0(AbstractC0762i0.b(i10, interpolator, j10));
        } else {
            this.f13183a = new C0760h0(i10, interpolator, j10);
        }
    }

    public static void a(View view, AbstractC0752d0 abstractC0752d0) {
        if (Build.VERSION.SDK_INT >= 30) {
            C0766k0.h(view, abstractC0752d0);
            return;
        }
        PathInterpolator pathInterpolator = C0760h0.f13165e;
        View.OnApplyWindowInsetsListener viewOnApplyWindowInsetsListenerC0758g0 = abstractC0752d0 != null ? new ViewOnApplyWindowInsetsListenerC0758g0(view, abstractC0752d0) : null;
        view.setTag(R.id.tag_window_insets_animation_callback, viewOnApplyWindowInsetsListenerC0758g0);
        if (view.getTag(R.id.tag_compat_insets_dispatch) == null && view.getTag(R.id.tag_on_apply_window_listener) == null) {
            view.setOnApplyWindowInsetsListener(viewOnApplyWindowInsetsListenerC0758g0);
        }
    }
}
