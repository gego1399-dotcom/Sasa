package Oc;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.res.Resources;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import com.talabat.R;
import n2.C4338a;
import zc.AbstractC5415a;

/* loaded from: classes3.dex */
public final class g extends a {

    /* renamed from: g, reason: collision with root package name */
    public final float f11276g;

    /* renamed from: h, reason: collision with root package name */
    public final float f11277h;

    public g(View view) {
        super(view);
        Resources resources = view.getResources();
        this.f11276g = resources.getDimension(R.dimen.m3_back_progress_bottom_container_max_scale_x_distance);
        this.f11277h = resources.getDimension(R.dimen.m3_back_progress_bottom_container_max_scale_y_distance);
    }

    public final AnimatorSet a() {
        AnimatorSet animatorSet = new AnimatorSet();
        View view = this.f11266b;
        animatorSet.playTogether(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_Y, 1.0f));
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                animatorSet.playTogether(ObjectAnimator.ofFloat(viewGroup.getChildAt(i10), (Property<View, Float>) View.SCALE_Y, 1.0f));
            }
        }
        animatorSet.setInterpolator(new C4338a(1));
        return animatorSet;
    }

    public final void b(float f6) {
        float interpolation = this.f11265a.getInterpolation(f6);
        View view = this.f11266b;
        float width = view.getWidth();
        float height = view.getHeight();
        if (width <= BitmapDescriptorFactory.HUE_RED || height <= BitmapDescriptorFactory.HUE_RED) {
            return;
        }
        float f10 = this.f11276g / width;
        float f11 = this.f11277h / height;
        float a2 = 1.0f - AbstractC5415a.a(BitmapDescriptorFactory.HUE_RED, f10, interpolation);
        float a10 = 1.0f - AbstractC5415a.a(BitmapDescriptorFactory.HUE_RED, f11, interpolation);
        view.setScaleX(a2);
        view.setPivotY(height);
        view.setScaleY(a10);
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                View childAt = viewGroup.getChildAt(i10);
                childAt.setPivotY(-childAt.getTop());
                childAt.setScaleY(a10 != BitmapDescriptorFactory.HUE_RED ? a2 / a10 : 1.0f);
            }
        }
    }
}
