package A1;

import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;

/* loaded from: classes3.dex */
public abstract class r extends b {

    /* renamed from: g, reason: collision with root package name */
    public boolean f517g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f518h;

    @Override // A1.b
    public void e(AttributeSet attributeSet) {
        super.e(attributeSet);
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, q.f509b);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = obtainStyledAttributes.getIndex(i10);
                if (index == 6) {
                    this.f517g = true;
                } else if (index == 13) {
                    this.f518h = true;
                }
            }
        }
    }

    public abstract void h(y1.g gVar, int i10, int i11);

    @Override // A1.b, android.view.View
    public final void onAttachedToWindow() {
        ViewParent parent;
        super.onAttachedToWindow();
        if ((this.f517g || this.f518h) && (parent = getParent()) != null && (parent instanceof ConstraintLayout)) {
            ConstraintLayout constraintLayout = (ConstraintLayout) parent;
            int visibility = getVisibility();
            float elevation = getElevation();
            for (int i10 = 0; i10 < this.f340b; i10++) {
                View view = (View) constraintLayout.f21116a.get(this.f339a[i10]);
                if (view != null) {
                    if (this.f517g) {
                        view.setVisibility(visibility);
                    }
                    if (this.f518h && elevation > BitmapDescriptorFactory.HUE_RED) {
                        view.setTranslationZ(view.getTranslationZ() + elevation);
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public void setElevation(float f6) {
        super.setElevation(f6);
        c();
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
        c();
    }
}
