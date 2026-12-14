package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.CheckBox;
import com.talabat.R;
import oi.C4529e;

/* loaded from: classes3.dex */
public class AppCompatCheckBox extends CheckBox implements W1.h {

    /* renamed from: a, reason: collision with root package name */
    public final C4529e f20321a;

    /* renamed from: b, reason: collision with root package name */
    public final C1251s f20322b;

    /* renamed from: c, reason: collision with root package name */
    public final C1217a0 f20323c;

    /* renamed from: d, reason: collision with root package name */
    public C1263y f20324d;

    public AppCompatCheckBox(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.checkboxStyle);
    }

    private C1263y getEmojiTextViewHelper() {
        if (this.f20324d == null) {
            this.f20324d = new C1263y(this);
        }
        return this.f20324d;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        C1251s c1251s = this.f20322b;
        if (c1251s != null) {
            c1251s.a();
        }
        C1217a0 c1217a0 = this.f20323c;
        if (c1217a0 != null) {
            c1217a0.b();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        C1251s c1251s = this.f20322b;
        if (c1251s != null) {
            return c1251s.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C1251s c1251s = this.f20322b;
        if (c1251s != null) {
            return c1251s.c();
        }
        return null;
    }

    @Override // W1.h
    public ColorStateList getSupportButtonTintList() {
        C4529e c4529e = this.f20321a;
        if (c4529e != null) {
            return (ColorStateList) c4529e.f53560e;
        }
        return null;
    }

    public PorterDuff.Mode getSupportButtonTintMode() {
        C4529e c4529e = this.f20321a;
        if (c4529e != null) {
            return (PorterDuff.Mode) c4529e.f53561f;
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f20323c.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f20323c.e();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z5) {
        super.setAllCaps(z5);
        getEmojiTextViewHelper().c(z5);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C1251s c1251s = this.f20322b;
        if (c1251s != null) {
            c1251s.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        C1251s c1251s = this.f20322b;
        if (c1251s != null) {
            c1251s.f(i10);
        }
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        super.setButtonDrawable(drawable);
        C4529e c4529e = this.f20321a;
        if (c4529e != null) {
            if (c4529e.f53558c) {
                c4529e.f53558c = false;
            } else {
                c4529e.f53558c = true;
                c4529e.a();
            }
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C1217a0 c1217a0 = this.f20323c;
        if (c1217a0 != null) {
            c1217a0.b();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C1217a0 c1217a0 = this.f20323c;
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
        C1251s c1251s = this.f20322b;
        if (c1251s != null) {
            c1251s.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C1251s c1251s = this.f20322b;
        if (c1251s != null) {
            c1251s.i(mode);
        }
    }

    @Override // W1.h
    public void setSupportButtonTintList(ColorStateList colorStateList) {
        C4529e c4529e = this.f20321a;
        if (c4529e != null) {
            c4529e.f53560e = colorStateList;
            c4529e.f53556a = true;
            c4529e.a();
        }
    }

    @Override // W1.h
    public void setSupportButtonTintMode(PorterDuff.Mode mode) {
        C4529e c4529e = this.f20321a;
        if (c4529e != null) {
            c4529e.f53561f = mode;
            c4529e.f53557b = true;
            c4529e.a();
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        C1217a0 c1217a0 = this.f20323c;
        c1217a0.k(colorStateList);
        c1217a0.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        C1217a0 c1217a0 = this.f20323c;
        c1217a0.l(mode);
        c1217a0.b();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppCompatCheckBox(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Y0.a(context);
        X0.a(this, getContext());
        C4529e c4529e = new C4529e(this);
        this.f20321a = c4529e;
        c4529e.e(attributeSet, i10);
        C1251s c1251s = new C1251s(this);
        this.f20322b = c1251s;
        c1251s.d(attributeSet, i10);
        C1217a0 c1217a0 = new C1217a0(this);
        this.f20323c = c1217a0;
        c1217a0.f(attributeSet, i10);
        getEmojiTextViewHelper().b(attributeSet, i10);
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(int i10) {
        setButtonDrawable(Hf.c.D(getContext(), i10));
    }
}
