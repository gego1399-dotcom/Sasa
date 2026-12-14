package Vc;

import Dc.j;
import R1.W;
import Tc.g;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.talabat.R;
import java.util.WeakHashMap;
import x8.AbstractC5192a;
import yc.AbstractC5339a;

/* loaded from: classes3.dex */
public abstract class a extends FrameLayout {

    /* renamed from: i, reason: collision with root package name */
    public static final j f16998i = new j(1);

    /* renamed from: a, reason: collision with root package name */
    public final Tc.j f16999a;

    /* renamed from: b, reason: collision with root package name */
    public int f17000b;

    /* renamed from: c, reason: collision with root package name */
    public final float f17001c;

    /* renamed from: d, reason: collision with root package name */
    public final float f17002d;

    /* renamed from: e, reason: collision with root package name */
    public final int f17003e;

    /* renamed from: f, reason: collision with root package name */
    public final int f17004f;

    /* renamed from: g, reason: collision with root package name */
    public ColorStateList f17005g;

    /* renamed from: h, reason: collision with root package name */
    public PorterDuff.Mode f17006h;

    /* JADX WARN: Multi-variable type inference failed */
    public a(Context context, AttributeSet attributeSet) {
        super(Yc.a.a(context, attributeSet, 0, 0), attributeSet);
        GradientDrawable gradientDrawable;
        Context context2 = getContext();
        TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, AbstractC5339a.f58489B);
        if (obtainStyledAttributes.hasValue(6)) {
            float dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(6, 0);
            WeakHashMap weakHashMap = W.f13115a;
            setElevation(dimensionPixelSize);
        }
        this.f17000b = obtainStyledAttributes.getInt(2, 0);
        if (obtainStyledAttributes.hasValue(8) || obtainStyledAttributes.hasValue(9)) {
            this.f16999a = Tc.j.b(context2, attributeSet, 0, 0).a();
        }
        this.f17001c = obtainStyledAttributes.getFloat(3, 1.0f);
        setBackgroundTintList(kotlin.jvm.internal.j.G(context2, obtainStyledAttributes, 4));
        setBackgroundTintMode(Nc.j.g(obtainStyledAttributes.getInt(5, -1), PorterDuff.Mode.SRC_IN));
        this.f17002d = obtainStyledAttributes.getFloat(1, 1.0f);
        this.f17003e = obtainStyledAttributes.getDimensionPixelSize(0, -1);
        this.f17004f = obtainStyledAttributes.getDimensionPixelSize(7, -1);
        obtainStyledAttributes.recycle();
        setOnTouchListener(f16998i);
        setFocusable(true);
        if (getBackground() == null) {
            int I10 = AbstractC5192a.I(getBackgroundOverlayColorAlpha(), AbstractC5192a.z(this, R.attr.colorSurface), AbstractC5192a.z(this, R.attr.colorOnSurface));
            Tc.j jVar = this.f16999a;
            if (jVar != null) {
                int i10 = b.f17007a;
                g gVar = new g(jVar);
                gVar.k(ColorStateList.valueOf(I10));
                gradientDrawable = gVar;
            } else {
                Resources resources = getResources();
                int i11 = b.f17007a;
                float dimension = resources.getDimension(R.dimen.mtrl_snackbar_background_corner_radius);
                GradientDrawable gradientDrawable2 = new GradientDrawable();
                gradientDrawable2.setShape(0);
                gradientDrawable2.setCornerRadius(dimension);
                gradientDrawable2.setColor(I10);
                gradientDrawable = gradientDrawable2;
            }
            ColorStateList colorStateList = this.f17005g;
            if (colorStateList != null) {
                gradientDrawable.setTintList(colorStateList);
            }
            WeakHashMap weakHashMap2 = W.f13115a;
            setBackground(gradientDrawable);
        }
    }

    private void setBaseTransientBottomBar(b bVar) {
    }

    public float getActionTextColorAlpha() {
        return this.f17002d;
    }

    public int getAnimationMode() {
        return this.f17000b;
    }

    public float getBackgroundOverlayColorAlpha() {
        return this.f17001c;
    }

    public int getMaxInlineActionWidth() {
        return this.f17004f;
    }

    public int getMaxWidth() {
        return this.f17003e;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        WeakHashMap weakHashMap = W.f13115a;
        requestApplyInsets();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z5, int i10, int i11, int i12, int i13) {
        super.onLayout(z5, i10, i11, i12, i13);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        int i12 = this.f17003e;
        if (i12 <= 0 || getMeasuredWidth() <= i12) {
            return;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), i11);
    }

    public void setAnimationMode(int i10) {
        this.f17000b = i10;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable != null && this.f17005g != null) {
            drawable = drawable.mutate();
            drawable.setTintList(this.f17005g);
            drawable.setTintMode(this.f17006h);
        }
        super.setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        this.f17005g = colorStateList;
        if (getBackground() != null) {
            Drawable mutate = getBackground().mutate();
            mutate.setTintList(colorStateList);
            mutate.setTintMode(this.f17006h);
            if (mutate != getBackground()) {
                super.setBackgroundDrawable(mutate);
            }
        }
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        this.f17006h = mode;
        if (getBackground() != null) {
            Drawable mutate = getBackground().mutate();
            mutate.setTintMode(mode);
            if (mutate != getBackground()) {
                super.setBackgroundDrawable(mutate);
            }
        }
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        super.setLayoutParams(layoutParams);
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            new Rect(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
        }
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        setOnTouchListener(onClickListener != null ? null : f16998i);
        super.setOnClickListener(onClickListener);
    }
}
