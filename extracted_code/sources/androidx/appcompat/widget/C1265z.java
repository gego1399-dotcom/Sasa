package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageButton;
import android.widget.ImageView;
import com.talabat.R;

/* renamed from: androidx.appcompat.widget.z, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public class C1265z extends ImageButton {
    private final C1251s mBackgroundTintHelper;
    private boolean mHasLevel;
    private final A mImageHelper;

    public C1265z(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.imageButtonStyle);
    }

    @Override // android.widget.ImageView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        C1251s c1251s = this.mBackgroundTintHelper;
        if (c1251s != null) {
            c1251s.a();
        }
        A a2 = this.mImageHelper;
        if (a2 != null) {
            a2.a();
        }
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

    public ColorStateList getSupportImageTintList() {
        Z0 z02;
        A a2 = this.mImageHelper;
        if (a2 == null || (z02 = a2.f20243b) == null) {
            return null;
        }
        return z02.f20471a;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        Z0 z02;
        A a2 = this.mImageHelper;
        if (a2 == null || (z02 = a2.f20243b) == null) {
            return null;
        }
        return z02.f20472b;
    }

    @Override // android.widget.ImageView, android.view.View
    public boolean hasOverlappingRendering() {
        return !(this.mImageHelper.f20242a.getBackground() instanceof RippleDrawable) && super.hasOverlappingRendering();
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

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        A a2 = this.mImageHelper;
        if (a2 != null) {
            a2.a();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        A a2 = this.mImageHelper;
        if (a2 != null && drawable != null && !this.mHasLevel) {
            a2.f20244c = drawable.getLevel();
        }
        super.setImageDrawable(drawable);
        A a10 = this.mImageHelper;
        if (a10 != null) {
            a10.a();
            if (this.mHasLevel) {
                return;
            }
            A a11 = this.mImageHelper;
            ImageView imageView = a11.f20242a;
            if (imageView.getDrawable() != null) {
                imageView.getDrawable().setLevel(a11.f20244c);
            }
        }
    }

    @Override // android.widget.ImageView
    public void setImageLevel(int i10) {
        super.setImageLevel(i10);
        this.mHasLevel = true;
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i10) {
        A a2 = this.mImageHelper;
        ImageView imageView = a2.f20242a;
        if (i10 != 0) {
            Drawable D10 = Hf.c.D(imageView.getContext(), i10);
            if (D10 != null) {
                AbstractC1249q0.a(D10);
            }
            imageView.setImageDrawable(D10);
        } else {
            imageView.setImageDrawable(null);
        }
        a2.a();
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        A a2 = this.mImageHelper;
        if (a2 != null) {
            a2.a();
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

    public void setSupportImageTintList(ColorStateList colorStateList) {
        A a2 = this.mImageHelper;
        if (a2 != null) {
            if (a2.f20243b == null) {
                a2.f20243b = new Z0();
            }
            Z0 z02 = a2.f20243b;
            z02.f20471a = colorStateList;
            z02.f20474d = true;
            a2.a();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        A a2 = this.mImageHelper;
        if (a2 != null) {
            if (a2.f20243b == null) {
                a2.f20243b = new Z0();
            }
            Z0 z02 = a2.f20243b;
            z02.f20472b = mode;
            z02.f20473c = true;
            a2.a();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1265z(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Y0.a(context);
        this.mHasLevel = false;
        X0.a(this, getContext());
        C1251s c1251s = new C1251s(this);
        this.mBackgroundTintHelper = c1251s;
        c1251s.d(attributeSet, i10);
        A a2 = new A(this);
        this.mImageHelper = a2;
        a2.b(attributeSet, i10);
    }
}
