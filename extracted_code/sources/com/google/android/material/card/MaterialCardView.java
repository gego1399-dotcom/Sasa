package com.google.android.material.card;

import Fc.a;
import Fc.d;
import Hf.c;
import Tc.f;
import Tc.g;
import Tc.j;
import Tc.u;
import Zl.b;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Checkable;
import androidx.cardview.widget.CardView;

/* loaded from: classes3.dex */
public class MaterialCardView extends CardView implements Checkable, u {
    private static final String ACCESSIBILITY_CLASS_NAME = "androidx.cardview.widget.CardView";
    public static final int CHECKED_ICON_GRAVITY_BOTTOM_END = 8388693;
    public static final int CHECKED_ICON_GRAVITY_BOTTOM_START = 8388691;
    public static final int CHECKED_ICON_GRAVITY_TOP_END = 8388661;
    public static final int CHECKED_ICON_GRAVITY_TOP_START = 8388659;
    private static final String LOG_TAG = "MaterialCardView";
    private final d cardViewHelper;
    private boolean checked;
    private boolean dragged;
    private boolean isParentCardViewDoneInitializing;
    private a onCheckedChangeListener;
    private static final int[] CHECKABLE_STATE_SET = {R.attr.state_checkable};
    private static final int[] CHECKED_STATE_SET = {R.attr.state_checked};
    private static final int[] DRAGGED_STATE_SET = {com.talabat.R.attr.state_dragged};
    private static final int DEF_STYLE_RES = com.talabat.R.style.Widget_MaterialComponents_CardView;

    public MaterialCardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.talabat.R.attr.materialCardViewStyle);
    }

    private RectF getBoundsAsRectF() {
        RectF rectF = new RectF();
        rectF.set(this.cardViewHelper.f5118c.getBounds());
        return rectF;
    }

    public final void b() {
        d dVar;
        RippleDrawable rippleDrawable;
        if (Build.VERSION.SDK_INT <= 26 || (rippleDrawable = (dVar = this.cardViewHelper).f5128o) == null) {
            return;
        }
        Rect bounds = rippleDrawable.getBounds();
        int i10 = bounds.bottom;
        dVar.f5128o.setBounds(bounds.left, bounds.top, bounds.right, i10 - 1);
        dVar.f5128o.setBounds(bounds.left, bounds.top, bounds.right, i10);
    }

    @Override // androidx.cardview.widget.CardView
    public ColorStateList getCardBackgroundColor() {
        return this.cardViewHelper.f5118c.f15743a.f15730c;
    }

    public ColorStateList getCardForegroundColor() {
        return this.cardViewHelper.f5119d.f15743a.f15730c;
    }

    public float getCardViewRadius() {
        return super.getRadius();
    }

    public Drawable getCheckedIcon() {
        return this.cardViewHelper.f5125j;
    }

    public int getCheckedIconGravity() {
        return this.cardViewHelper.f5122g;
    }

    public int getCheckedIconMargin() {
        return this.cardViewHelper.f5120e;
    }

    public int getCheckedIconSize() {
        return this.cardViewHelper.f5121f;
    }

    public ColorStateList getCheckedIconTint() {
        return this.cardViewHelper.f5127l;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingBottom() {
        return this.cardViewHelper.f5117b.bottom;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingLeft() {
        return this.cardViewHelper.f5117b.left;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingRight() {
        return this.cardViewHelper.f5117b.right;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingTop() {
        return this.cardViewHelper.f5117b.top;
    }

    public float getProgress() {
        return this.cardViewHelper.f5118c.f15743a.f15736i;
    }

    @Override // androidx.cardview.widget.CardView
    public float getRadius() {
        return this.cardViewHelper.f5118c.g();
    }

    public ColorStateList getRippleColor() {
        return this.cardViewHelper.f5126k;
    }

    public j getShapeAppearanceModel() {
        return this.cardViewHelper.m;
    }

    @Deprecated
    public int getStrokeColor() {
        ColorStateList colorStateList = this.cardViewHelper.n;
        if (colorStateList == null) {
            return -1;
        }
        return colorStateList.getDefaultColor();
    }

    public ColorStateList getStrokeColorStateList() {
        return this.cardViewHelper.n;
    }

    public int getStrokeWidth() {
        return this.cardViewHelper.f5123h;
    }

    public boolean isCheckable() {
        d dVar = this.cardViewHelper;
        return dVar != null && dVar.f5132s;
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.checked;
    }

    public boolean isDragged() {
        return this.dragged;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.cardViewHelper.k();
        b.H(this, this.cardViewHelper.f5118c);
    }

    @Override // android.view.ViewGroup, android.view.View
    public int[] onCreateDrawableState(int i10) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i10 + 3);
        if (isCheckable()) {
            View.mergeDrawableStates(onCreateDrawableState, CHECKABLE_STATE_SET);
        }
        if (isChecked()) {
            View.mergeDrawableStates(onCreateDrawableState, CHECKED_STATE_SET);
        }
        if (isDragged()) {
            View.mergeDrawableStates(onCreateDrawableState, DRAGGED_STATE_SET);
        }
        return onCreateDrawableState;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(ACCESSIBILITY_CLASS_NAME);
        accessibilityEvent.setChecked(isChecked());
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(ACCESSIBILITY_CLASS_NAME);
        accessibilityNodeInfo.setCheckable(isCheckable());
        accessibilityNodeInfo.setClickable(isClickable());
        accessibilityNodeInfo.setChecked(isChecked());
    }

    @Override // androidx.cardview.widget.CardView, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        this.cardViewHelper.e(getMeasuredWidth(), getMeasuredHeight());
    }

    public void setAncestorContentPadding(int i10, int i11, int i12, int i13) {
        super.setContentPadding(i10, i11, i12, i13);
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (this.isParentCardViewDoneInitializing) {
            d dVar = this.cardViewHelper;
            if (!dVar.f5131r) {
                dVar.f5131r = true;
            }
            super.setBackgroundDrawable(drawable);
        }
    }

    public void setBackgroundInternal(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardBackgroundColor(int i10) {
        d dVar = this.cardViewHelper;
        dVar.f5118c.k(ColorStateList.valueOf(i10));
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardElevation(float f6) {
        super.setCardElevation(f6);
        d dVar = this.cardViewHelper;
        dVar.f5118c.j(dVar.f5116a.getCardElevation());
    }

    public void setCardForegroundColor(ColorStateList colorStateList) {
        g gVar = this.cardViewHelper.f5119d;
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        gVar.k(colorStateList);
    }

    public void setCheckable(boolean z5) {
        this.cardViewHelper.f5132s = z5;
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z5) {
        if (this.checked != z5) {
            toggle();
        }
    }

    public void setCheckedIcon(Drawable drawable) {
        this.cardViewHelper.g(drawable);
    }

    public void setCheckedIconGravity(int i10) {
        d dVar = this.cardViewHelper;
        if (dVar.f5122g != i10) {
            dVar.f5122g = i10;
            MaterialCardView materialCardView = dVar.f5116a;
            dVar.e(materialCardView.getMeasuredWidth(), materialCardView.getMeasuredHeight());
        }
    }

    public void setCheckedIconMargin(int i10) {
        this.cardViewHelper.f5120e = i10;
    }

    public void setCheckedIconMarginResource(int i10) {
        if (i10 != -1) {
            this.cardViewHelper.f5120e = getResources().getDimensionPixelSize(i10);
        }
    }

    public void setCheckedIconResource(int i10) {
        this.cardViewHelper.g(c.D(getContext(), i10));
    }

    public void setCheckedIconSize(int i10) {
        this.cardViewHelper.f5121f = i10;
    }

    public void setCheckedIconSizeResource(int i10) {
        if (i10 != 0) {
            this.cardViewHelper.f5121f = getResources().getDimensionPixelSize(i10);
        }
    }

    public void setCheckedIconTint(ColorStateList colorStateList) {
        d dVar = this.cardViewHelper;
        dVar.f5127l = colorStateList;
        Drawable drawable = dVar.f5125j;
        if (drawable != null) {
            drawable.setTintList(colorStateList);
        }
    }

    @Override // android.view.View
    public void setClickable(boolean z5) {
        super.setClickable(z5);
        d dVar = this.cardViewHelper;
        if (dVar != null) {
            dVar.k();
        }
    }

    @Override // androidx.cardview.widget.CardView
    public void setContentPadding(int i10, int i11, int i12, int i13) {
        d dVar = this.cardViewHelper;
        dVar.f5117b.set(i10, i11, i12, i13);
        dVar.l();
    }

    public void setDragged(boolean z5) {
        if (this.dragged != z5) {
            this.dragged = z5;
            refreshDrawableState();
            b();
            invalidate();
        }
    }

    @Override // androidx.cardview.widget.CardView
    public void setMaxCardElevation(float f6) {
        super.setMaxCardElevation(f6);
        this.cardViewHelper.m();
    }

    public void setOnCheckedChangeListener(a aVar) {
    }

    @Override // androidx.cardview.widget.CardView
    public void setPreventCornerOverlap(boolean z5) {
        super.setPreventCornerOverlap(z5);
        this.cardViewHelper.m();
        this.cardViewHelper.l();
    }

    public void setProgress(float f6) {
        d dVar = this.cardViewHelper;
        dVar.f5118c.l(f6);
        g gVar = dVar.f5119d;
        if (gVar != null) {
            gVar.l(f6);
        }
        g gVar2 = dVar.f5130q;
        if (gVar2 != null) {
            gVar2.l(f6);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x004f, code lost:
    
        if (r4.f15743a.f15728a.d(r4.f()) == false) goto L8;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x005a  */
    @Override // androidx.cardview.widget.CardView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setRadius(float r4) {
        /*
            r3 = this;
            super.setRadius(r4)
            Fc.d r0 = r3.cardViewHelper
            Tc.j r1 = r0.m
            Dl.c r1 = r1.e()
            Tc.a r2 = new Tc.a
            r2.<init>(r4)
            r1.f3587e = r2
            Tc.a r2 = new Tc.a
            r2.<init>(r4)
            r1.f3588f = r2
            Tc.a r2 = new Tc.a
            r2.<init>(r4)
            r1.f3589g = r2
            Tc.a r2 = new Tc.a
            r2.<init>(r4)
            r1.f3590h = r2
            Tc.j r4 = r1.a()
            r0.h(r4)
            android.graphics.drawable.Drawable r4 = r0.f5124i
            r4.invalidateSelf()
            boolean r4 = r0.i()
            if (r4 != 0) goto L51
            com.google.android.material.card.MaterialCardView r4 = r0.f5116a
            boolean r4 = r4.getPreventCornerOverlap()
            if (r4 == 0) goto L54
            Tc.g r4 = r0.f5118c
            Tc.f r1 = r4.f15743a
            Tc.j r1 = r1.f15728a
            android.graphics.RectF r4 = r4.f()
            boolean r4 = r1.d(r4)
            if (r4 != 0) goto L54
        L51:
            r0.l()
        L54:
            boolean r4 = r0.i()
            if (r4 == 0) goto L5d
            r0.m()
        L5d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.card.MaterialCardView.setRadius(float):void");
    }

    public void setRippleColor(ColorStateList colorStateList) {
        d dVar = this.cardViewHelper;
        dVar.f5126k = colorStateList;
        int[] iArr = Rc.a.f13927a;
        RippleDrawable rippleDrawable = dVar.f5128o;
        if (rippleDrawable != null) {
            rippleDrawable.setColor(colorStateList);
        }
    }

    public void setRippleColorResource(int i10) {
        d dVar = this.cardViewHelper;
        ColorStateList e10 = F1.b.e(getContext(), i10);
        dVar.f5126k = e10;
        int[] iArr = Rc.a.f13927a;
        RippleDrawable rippleDrawable = dVar.f5128o;
        if (rippleDrawable != null) {
            rippleDrawable.setColor(e10);
        }
    }

    @Override // Tc.u
    public void setShapeAppearanceModel(j jVar) {
        setClipToOutline(jVar.d(getBoundsAsRectF()));
        this.cardViewHelper.h(jVar);
    }

    public void setStrokeColor(int i10) {
        setStrokeColor(ColorStateList.valueOf(i10));
    }

    public void setStrokeWidth(int i10) {
        d dVar = this.cardViewHelper;
        if (i10 != dVar.f5123h) {
            dVar.f5123h = i10;
            g gVar = dVar.f5119d;
            ColorStateList colorStateList = dVar.n;
            gVar.f15743a.f15737j = i10;
            gVar.invalidateSelf();
            f fVar = gVar.f15743a;
            if (fVar.f15731d != colorStateList) {
                fVar.f15731d = colorStateList;
                gVar.onStateChange(gVar.getState());
            }
        }
        invalidate();
    }

    @Override // androidx.cardview.widget.CardView
    public void setUseCompatPadding(boolean z5) {
        super.setUseCompatPadding(z5);
        this.cardViewHelper.m();
        this.cardViewHelper.l();
    }

    @Override // android.widget.Checkable
    public void toggle() {
        if (isCheckable() && isEnabled()) {
            this.checked = !this.checked;
            refreshDrawableState();
            b();
            this.cardViewHelper.f(this.checked, true);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public MaterialCardView(android.content.Context r8, android.util.AttributeSet r9, int r10) {
        /*
            Method dump skipped, instructions count: 278
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.card.MaterialCardView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        d dVar = this.cardViewHelper;
        if (dVar.n != colorStateList) {
            dVar.n = colorStateList;
            g gVar = dVar.f5119d;
            gVar.f15743a.f15737j = dVar.f5123h;
            gVar.invalidateSelf();
            f fVar = gVar.f15743a;
            if (fVar.f15731d != colorStateList) {
                fVar.f15731d = colorStateList;
                gVar.onStateChange(gVar.getState());
            }
        }
        invalidate();
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardBackgroundColor(ColorStateList colorStateList) {
        this.cardViewHelper.f5118c.k(colorStateList);
    }
}
