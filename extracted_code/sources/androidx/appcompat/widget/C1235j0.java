package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.ToggleButton;

/* renamed from: androidx.appcompat.widget.j0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1235j0 extends ToggleButton {

    /* renamed from: a, reason: collision with root package name */
    public final C1251s f20523a;

    /* renamed from: b, reason: collision with root package name */
    public final C1217a0 f20524b;

    /* renamed from: c, reason: collision with root package name */
    public C1263y f20525c;

    public C1235j0(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.buttonStyleToggle);
        X0.a(this, getContext());
        C1251s c1251s = new C1251s(this);
        this.f20523a = c1251s;
        c1251s.d(attributeSet, R.attr.buttonStyleToggle);
        C1217a0 c1217a0 = new C1217a0(this);
        this.f20524b = c1217a0;
        c1217a0.f(attributeSet, R.attr.buttonStyleToggle);
        getEmojiTextViewHelper().b(attributeSet, R.attr.buttonStyleToggle);
    }

    private C1263y getEmojiTextViewHelper() {
        if (this.f20525c == null) {
            this.f20525c = new C1263y(this);
        }
        return this.f20525c;
    }

    @Override // android.widget.ToggleButton, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C1251s c1251s = this.f20523a;
        if (c1251s != null) {
            c1251s.a();
        }
        C1217a0 c1217a0 = this.f20524b;
        if (c1217a0 != null) {
            c1217a0.b();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        C1251s c1251s = this.f20523a;
        if (c1251s != null) {
            return c1251s.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C1251s c1251s = this.f20523a;
        if (c1251s != null) {
            return c1251s.c();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f20524b.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f20524b.e();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z5) {
        super.setAllCaps(z5);
        getEmojiTextViewHelper().c(z5);
    }

    @Override // android.widget.ToggleButton, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C1251s c1251s = this.f20523a;
        if (c1251s != null) {
            c1251s.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        C1251s c1251s = this.f20523a;
        if (c1251s != null) {
            c1251s.f(i10);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C1217a0 c1217a0 = this.f20524b;
        if (c1217a0 != null) {
            c1217a0.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C1217a0 c1217a0 = this.f20524b;
        if (c1217a0 != null) {
            c1217a0.b();
        }
    }

    public void setEmojiCompatEnabled(boolean z5) {
        getEmojiTextViewHelper().d(z5);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().a(inputFilterArr));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C1251s c1251s = this.f20523a;
        if (c1251s != null) {
            c1251s.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C1251s c1251s = this.f20523a;
        if (c1251s != null) {
            c1251s.i(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        C1217a0 c1217a0 = this.f20524b;
        c1217a0.k(colorStateList);
        c1217a0.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        C1217a0 c1217a0 = this.f20524b;
        c1217a0.l(mode);
        c1217a0.b();
    }
}
