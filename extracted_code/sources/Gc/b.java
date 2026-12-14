package Gc;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.recyclerview.widget.T;
import com.google.android.material.carousel.CarouselLayoutManager;

/* loaded from: classes3.dex */
public final class b extends T {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5722a = 1;

    public /* synthetic */ b(Context context) {
        super(context);
    }

    @Override // androidx.recyclerview.widget.T
    public int calculateDxToMakeVisible(View view, int i10) {
        switch (this.f5722a) {
            case 0:
                return 0;
            default:
                return super.calculateDxToMakeVisible(view, i10);
        }
    }

    @Override // androidx.recyclerview.widget.T
    public int calculateDyToMakeVisible(View view, int i10) {
        switch (this.f5722a) {
            case 0:
                return 0;
            default:
                return super.calculateDyToMakeVisible(view, i10);
        }
    }

    @Override // androidx.recyclerview.widget.T
    public float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
        switch (this.f5722a) {
            case 1:
                return 100.0f / displayMetrics.densityDpi;
            default:
                return super.calculateSpeedPerPixel(displayMetrics);
        }
    }

    @Override // androidx.recyclerview.widget.B0
    public PointF computeScrollVectorForPosition(int i10) {
        switch (this.f5722a) {
            case 0:
                return null;
            default:
                return super.computeScrollVectorForPosition(i10);
        }
    }

    public b(CarouselLayoutManager carouselLayoutManager, Context context) {
        super(context);
    }
}
