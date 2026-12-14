package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import com.talabat.R;

/* loaded from: classes3.dex */
public class AppCompatButton extends Button {
    private C1263y mAppCompatEmojiTextHelper;
    private final C1251s mBackgroundTintHelper;
    private final C1217a0 mTextHelper;

    public AppCompatButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.buttonStyle);
    }

    private C1263y getEmojiTextViewHelper() {
        if (this.mAppCompatEmojiTextHelper == null) {
            this.mAppCompatEmojiTextHelper = new C1263y(this);
        }
        return this.mAppCompatEmojiTextHelper;
    }

    @Override // android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        C1251s c1251s = this.mBackgroundTintHelper;
        if (c1251s != null) {
            c1251s.a();
        }
        C1217a0 c1217a0 = this.mTextHelper;
        if (c1217a0 != null) {
            c1217a0.b();
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (p1.f20583c) {
            return super.getAutoSizeMaxTextSize();
        }
        C1217a0 c1217a0 = this.mTextHelper;
        if (c1217a0 != null) {
            return Math.round(c1217a0.f20486i.f20512e);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeMinTextSize() {
        if (p1.f20583c) {
            return super.getAutoSizeMinTextSize();
        }
        C1217a0 c1217a0 = this.mTextHelper;
        if (c1217a0 != null) {
            return Math.round(c1217a0.f20486i.f20511d);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeStepGranularity() {
        if (p1.f20583c) {
            return super.getAutoSizeStepGranularity();
        }
        C1217a0 c1217a0 = this.mTextHelper;
        if (c1217a0 != null) {
            return Math.round(c1217a0.f20486i.f20510c);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
        if (p1.f20583c) {
            return super.getAutoSizeTextAvailableSizes();
        }
        C1217a0 c1217a0 = this.mTextHelper;
        return c1217a0 != null ? c1217a0.f20486i.f20513f : new int[0];
    }

    @Override // android.widget.TextView
    public int getAutoSizeTextType() {
        if (p1.f20583c) {
            return super.getAutoSizeTextType() == 1 ? 1 : 0;
        }
        C1217a0 c1217a0 = this.mTextHelper;
        if (c1217a0 != null) {
            return c1217a0.f20486i.f20508a;
        }
        return 0;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return Cm.l.L(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        C1251s c1251s = this.mBackgroundTintHelper;
        if (c1251s != null) {
            return c1251s.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C1251s c1251s = this.mBackgroundTintHelper;
        if (c1251s != null) {
            return c1251s.c();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.mTextHelper.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.mTextHelper.e();
    }

    public boolean isEmojiCompatEnabled() {
        return ((Qb.a) getEmojiTextViewHelper().f20629b.f47495b).t();
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(Button.class.getName());
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(Button.class.getName());
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z5, int i10, int i11, int i12, int i13) {
        super.onLayout(z5, i10, i11, i12, i13);
        C1217a0 c1217a0 = this.mTextHelper;
        if (c1217a0 == null || p1.f20583c) {
            return;
        }
        c1217a0.f20486i.a();
    }

    @Override // android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        super.onTextChanged(charSequence, i10, i11, i12);
        C1217a0 c1217a0 = this.mTextHelper;
        if (c1217a0 == null || p1.f20583c || !c1217a0.f20486i.f()) {
            return;
        }
        this.mTextHelper.f20486i.a();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z5) {
        super.setAllCaps(z5);
        getEmojiTextViewHelper().c(z5);
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithConfiguration(int i10, int i11, int i12, int i13) throws IllegalArgumentException {
        if (p1.f20583c) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i10, i11, i12, i13);
            return;
        }
        C1217a0 c1217a0 = this.mTextHelper;
        if (c1217a0 != null) {
            c1217a0.h(i10, i11, i12, i13);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i10) throws IllegalArgumentException {
        if (p1.f20583c) {
            super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i10);
            return;
        }
        C1217a0 c1217a0 = this.mTextHelper;
        if (c1217a0 != null) {
            c1217a0.i(iArr, i10);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeWithDefaults(int i10) {
        if (p1.f20583c) {
            super.setAutoSizeTextTypeWithDefaults(i10);
            return;
        }
        C1217a0 c1217a0 = this.mTextHelper;
        if (c1217a0 != null) {
            c1217a0.j(i10);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C1251s c1251s = this.mBackgroundTintHelper;
        if (c1251s != null) {
            c1251s.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        C1251s c1251s = this.mBackgroundTintHelper;
        if (c1251s != null) {
            c1251s.f(i10);
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(Cm.l.M(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z5) {
        getEmojiTextViewHelper().d(z5);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().a(inputFilterArr));
    }

    public void setSupportAllCaps(boolean z5) {
        C1217a0 c1217a0 = this.mTextHelper;
        if (c1217a0 != null) {
            c1217a0.f20478a.setAllCaps(z5);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C1251s c1251s = this.mBackgroundTintHelper;
        if (c1251s != null) {
            c1251s.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C1251s c1251s = this.mBackgroundTintHelper;
        if (c1251s != null) {
            c1251s.i(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        this.mTextHelper.k(colorStateList);
        this.mTextHelper.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        this.mTextHelper.l(mode);
        this.mTextHelper.b();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i10) {
        super.setTextAppearance(context, i10);
        C1217a0 c1217a0 = this.mTextHelper;
        if (c1217a0 != null) {
            c1217a0.g(context, i10);
        }
    }

    @Override // android.widget.TextView
    public void setTextSize(int i10, float f6) {
        boolean z5 = p1.f20583c;
        if (z5) {
            super.setTextSize(i10, f6);
            return;
        }
        C1217a0 c1217a0 = this.mTextHelper;
        if (c1217a0 != null) {
            C1233i0 c1233i0 = c1217a0.f20486i;
            if (z5 || c1233i0.f()) {
                return;
            }
            c1233i0.g(f6, i10);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppCompatButton(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Y0.a(context);
        X0.a(this, getContext());
        C1251s c1251s = new C1251s(this);
        this.mBackgroundTintHelper = c1251s;
        c1251s.d(attributeSet, i10);
        C1217a0 c1217a0 = new C1217a0(this);
        this.mTextHelper = c1217a0;
        c1217a0.f(attributeSet, i10);
        c1217a0.b();
        getEmojiTextViewHelper().b(attributeSet, i10);
    }
}
