package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.MultiAutoCompleteTextView;

/* loaded from: classes3.dex */
public final class B extends MultiAutoCompleteTextView {

    /* renamed from: d, reason: collision with root package name */
    public static final int[] f20335d = {R.attr.popupBackground};

    /* renamed from: a, reason: collision with root package name */
    public final C1251s f20336a;

    /* renamed from: b, reason: collision with root package name */
    public final C1217a0 f20337b;

    /* renamed from: c, reason: collision with root package name */
    public final C1261x f20338c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, com.talabat.R.attr.autoCompleteTextViewStyle);
        Y0.a(context);
        X0.a(this, getContext());
        com.google.android.gms.auth.api.signin.internal.i J10 = com.google.android.gms.auth.api.signin.internal.i.J(getContext(), attributeSet, f20335d, com.talabat.R.attr.autoCompleteTextViewStyle);
        if (((TypedArray) J10.f28678c).hasValue(0)) {
            setDropDownBackgroundDrawable(J10.z(0));
        }
        J10.K();
        C1251s c1251s = new C1251s(this);
        this.f20336a = c1251s;
        c1251s.d(attributeSet, com.talabat.R.attr.autoCompleteTextViewStyle);
        C1217a0 c1217a0 = new C1217a0(this);
        this.f20337b = c1217a0;
        c1217a0.f(attributeSet, com.talabat.R.attr.autoCompleteTextViewStyle);
        c1217a0.b();
        C1261x c1261x = new C1261x(this);
        this.f20338c = c1261x;
        c1261x.b(attributeSet, com.talabat.R.attr.autoCompleteTextViewStyle);
        KeyListener keyListener = getKeyListener();
        if (keyListener instanceof NumberKeyListener) {
            return;
        }
        boolean isFocusable = isFocusable();
        boolean isClickable = isClickable();
        boolean isLongClickable = isLongClickable();
        int inputType = getInputType();
        KeyListener a2 = c1261x.a(keyListener);
        if (a2 == keyListener) {
            return;
        }
        super.setKeyListener(a2);
        setRawInputType(inputType);
        setFocusable(isFocusable);
        setClickable(isClickable);
        setLongClickable(isLongClickable);
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C1251s c1251s = this.f20336a;
        if (c1251s != null) {
            c1251s.a();
        }
        C1217a0 c1217a0 = this.f20337b;
        if (c1217a0 != null) {
            c1217a0.b();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        C1251s c1251s = this.f20336a;
        if (c1251s != null) {
            return c1251s.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C1251s c1251s = this.f20336a;
        if (c1251s != null) {
            return c1251s.c();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f20337b.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f20337b.e();
    }

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        Ol.d.F(onCreateInputConnection, editorInfo, this);
        return this.f20338c.c(onCreateInputConnection, editorInfo);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C1251s c1251s = this.f20336a;
        if (c1251s != null) {
            c1251s.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        C1251s c1251s = this.f20336a;
        if (c1251s != null) {
            c1251s.f(i10);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C1217a0 c1217a0 = this.f20337b;
        if (c1217a0 != null) {
            c1217a0.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C1217a0 c1217a0 = this.f20337b;
        if (c1217a0 != null) {
            c1217a0.b();
        }
    }

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundResource(int i10) {
        setDropDownBackgroundDrawable(Hf.c.D(getContext(), i10));
    }

    public void setEmojiCompatEnabled(boolean z5) {
        this.f20338c.d(z5);
    }

    @Override // android.widget.TextView
    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.f20338c.a(keyListener));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C1251s c1251s = this.f20336a;
        if (c1251s != null) {
            c1251s.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C1251s c1251s = this.f20336a;
        if (c1251s != null) {
            c1251s.i(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        C1217a0 c1217a0 = this.f20337b;
        c1217a0.k(colorStateList);
        c1217a0.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        C1217a0 c1217a0 = this.f20337b;
        c1217a0.l(mode);
        c1217a0.b();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i10) {
        super.setTextAppearance(context, i10);
        C1217a0 c1217a0 = this.f20337b;
        if (c1217a0 != null) {
            c1217a0.g(context, i10);
        }
    }
}
