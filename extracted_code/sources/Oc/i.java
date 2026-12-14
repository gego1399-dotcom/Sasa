package Oc;

import R1.W;
import android.content.res.Resources;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import com.talabat.R;
import java.util.WeakHashMap;
import zc.AbstractC5415a;

/* loaded from: classes3.dex */
public final class i extends a {

    /* renamed from: g, reason: collision with root package name */
    public final float f11281g;

    /* renamed from: h, reason: collision with root package name */
    public final float f11282h;

    /* renamed from: i, reason: collision with root package name */
    public final float f11283i;

    public i(View view) {
        super(view);
        Resources resources = view.getResources();
        this.f11281g = resources.getDimension(R.dimen.m3_back_progress_side_container_max_scale_x_distance_shrink);
        this.f11282h = resources.getDimension(R.dimen.m3_back_progress_side_container_max_scale_x_distance_grow);
        this.f11283i = resources.getDimension(R.dimen.m3_back_progress_side_container_max_scale_y_distance);
    }

    public final void a(float f6, boolean z5, int i10) {
        float interpolation = this.f11265a.getInterpolation(f6);
        WeakHashMap weakHashMap = W.f13115a;
        View view = this.f11266b;
        boolean z6 = (Gravity.getAbsoluteGravity(i10, view.getLayoutDirection()) & 3) == 3;
        boolean z10 = z5 == z6;
        int width = view.getWidth();
        int height = view.getHeight();
        float f10 = width;
        if (f10 > BitmapDescriptorFactory.HUE_RED) {
            float f11 = height;
            if (f11 <= BitmapDescriptorFactory.HUE_RED) {
                return;
            }
            float f12 = this.f11281g / f10;
            float f13 = this.f11282h / f10;
            float f14 = this.f11283i / f11;
            if (z6) {
                f10 = 0.0f;
            }
            view.setPivotX(f10);
            if (!z10) {
                f13 = -f12;
            }
            float a2 = AbstractC5415a.a(BitmapDescriptorFactory.HUE_RED, f13, interpolation);
            float f15 = a2 + 1.0f;
            view.setScaleX(f15);
            float a10 = 1.0f - AbstractC5415a.a(BitmapDescriptorFactory.HUE_RED, f14, interpolation);
            view.setScaleY(a10);
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i11 = 0; i11 < viewGroup.getChildCount(); i11++) {
                    View childAt = viewGroup.getChildAt(i11);
                    childAt.setPivotX(z6 ? childAt.getWidth() + (width - childAt.getRight()) : -childAt.getLeft());
                    childAt.setPivotY(-childAt.getTop());
                    float f16 = z10 ? 1.0f - a2 : 1.0f;
                    float f17 = a10 != BitmapDescriptorFactory.HUE_RED ? (f15 / a10) * f16 : 1.0f;
                    childAt.setScaleX(f16);
                    childAt.setScaleY(f17);
                }
            }
        }
    }
}
