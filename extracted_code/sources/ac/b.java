package Ac;

import Rh.C;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import com.braze.ui.inappmessage.listeners.SwipeDismissTouchListener;
import com.google.android.material.appbar.AppBarLayout;
import io.flutter.plugin.platform.y;
import java.util.Iterator;
import l.C4093L;

/* loaded from: classes3.dex */
public final /* synthetic */ class b implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f722a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f723b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f724c;

    public /* synthetic */ b(int i10, Object obj, Object obj2) {
        this.f722a = i10;
        this.f723b = obj;
        this.f724c = obj2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i10 = this.f722a;
        Object obj = this.f724c;
        Object obj2 = this.f723b;
        switch (i10) {
            case 0:
                AppBarLayout appBarLayout = (AppBarLayout) obj2;
                int i11 = AppBarLayout.f31092y;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((Tc.g) obj).j(floatValue);
                Drawable drawable = appBarLayout.u;
                if (drawable instanceof Tc.g) {
                    ((Tc.g) drawable).j(floatValue);
                }
                Iterator it = appBarLayout.f31107q.iterator();
                if (it.hasNext()) {
                    throw C.h(it);
                }
                return;
            case 1:
                ((View) ((C4093L) ((y) obj2).f47495b).f51043d.getParent()).invalidate();
                return;
            default:
                ((SwipeDismissTouchListener) obj2).lambda$performDismiss$0((ViewGroup.LayoutParams) obj, valueAnimator);
                return;
        }
    }
}
