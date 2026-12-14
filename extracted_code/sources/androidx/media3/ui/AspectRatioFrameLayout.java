package androidx.media3.ui;

import R6.n;
import U3.a;
import U3.e;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;

/* loaded from: classes3.dex */
public final class AspectRatioFrameLayout extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f21870d = 0;

    /* renamed from: a, reason: collision with root package name */
    public final n f21871a;

    /* renamed from: b, reason: collision with root package name */
    public float f21872b;

    /* renamed from: c, reason: collision with root package name */
    public int f21873c;

    public AspectRatioFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f21873c = 0;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, e.f16028a, 0, 0);
            try {
                this.f21873c = obtainStyledAttributes.getInt(0, 0);
            } finally {
                obtainStyledAttributes.recycle();
            }
        }
        this.f21871a = new n(this);
    }

    public int getResizeMode() {
        return this.f21873c;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        float f6;
        float f10;
        super.onMeasure(i10, i11);
        if (this.f21872b <= BitmapDescriptorFactory.HUE_RED) {
            return;
        }
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        float f11 = measuredWidth;
        float f12 = measuredHeight;
        float f13 = (this.f21872b / (f11 / f12)) - 1.0f;
        float abs = Math.abs(f13);
        n nVar = this.f21871a;
        if (abs <= 0.01f) {
            if (nVar.f13773b) {
                return;
            }
            nVar.f13773b = true;
            ((AspectRatioFrameLayout) nVar.f13774c).post(nVar);
            return;
        }
        int i12 = this.f21873c;
        if (i12 != 0) {
            if (i12 != 1) {
                if (i12 == 2) {
                    f6 = this.f21872b;
                } else if (i12 == 4) {
                    if (f13 > BitmapDescriptorFactory.HUE_RED) {
                        f6 = this.f21872b;
                    } else {
                        f10 = this.f21872b;
                    }
                }
                measuredWidth = (int) (f12 * f6);
            } else {
                f10 = this.f21872b;
            }
            measuredHeight = (int) (f11 / f10);
        } else if (f13 > BitmapDescriptorFactory.HUE_RED) {
            f10 = this.f21872b;
            measuredHeight = (int) (f11 / f10);
        } else {
            f6 = this.f21872b;
            measuredWidth = (int) (f12 * f6);
        }
        if (!nVar.f13773b) {
            nVar.f13773b = true;
            ((AspectRatioFrameLayout) nVar.f13774c).post(nVar);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824));
    }

    public void setAspectRatio(float f6) {
        if (this.f21872b != f6) {
            this.f21872b = f6;
            requestLayout();
        }
    }

    public void setAspectRatioListener(a aVar) {
    }

    public void setResizeMode(int i10) {
        if (this.f21873c != i10) {
            this.f21873c = i10;
            requestLayout();
        }
    }
}
