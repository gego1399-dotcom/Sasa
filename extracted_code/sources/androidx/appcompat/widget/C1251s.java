package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import java.util.WeakHashMap;
import k.AbstractC3997a;

/* renamed from: androidx.appcompat.widget.s, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1251s {

    /* renamed from: a, reason: collision with root package name */
    public final View f20591a;

    /* renamed from: d, reason: collision with root package name */
    public Z0 f20594d;

    /* renamed from: e, reason: collision with root package name */
    public Z0 f20595e;

    /* renamed from: f, reason: collision with root package name */
    public Z0 f20596f;

    /* renamed from: c, reason: collision with root package name */
    public int f20593c = -1;

    /* renamed from: b, reason: collision with root package name */
    public final C1255u f20592b = C1255u.a();

    public C1251s(View view) {
        this.f20591a = view;
    }

    public final void a() {
        View view = this.f20591a;
        Drawable background = view.getBackground();
        if (background != null) {
            if (this.f20594d != null) {
                if (this.f20596f == null) {
                    this.f20596f = new Z0();
                }
                Z0 z02 = this.f20596f;
                z02.f20471a = null;
                z02.f20474d = false;
                z02.f20472b = null;
                z02.f20473c = false;
                WeakHashMap weakHashMap = R1.W.f13115a;
                ColorStateList backgroundTintList = view.getBackgroundTintList();
                if (backgroundTintList != null) {
                    z02.f20474d = true;
                    z02.f20471a = backgroundTintList;
                }
                PorterDuff.Mode backgroundTintMode = view.getBackgroundTintMode();
                if (backgroundTintMode != null) {
                    z02.f20473c = true;
                    z02.f20472b = backgroundTintMode;
                }
                if (z02.f20474d || z02.f20473c) {
                    C1255u.e(background, z02, view.getDrawableState());
                    return;
                }
            }
            Z0 z03 = this.f20595e;
            if (z03 != null) {
                C1255u.e(background, z03, view.getDrawableState());
                return;
            }
            Z0 z04 = this.f20594d;
            if (z04 != null) {
                C1255u.e(background, z04, view.getDrawableState());
            }
        }
    }

    public final ColorStateList b() {
        Z0 z02 = this.f20595e;
        if (z02 != null) {
            return z02.f20471a;
        }
        return null;
    }

    public final PorterDuff.Mode c() {
        Z0 z02 = this.f20595e;
        if (z02 != null) {
            return z02.f20472b;
        }
        return null;
    }

    public final void d(AttributeSet attributeSet, int i10) {
        ColorStateList f6;
        View view = this.f20591a;
        Context context = view.getContext();
        int[] iArr = AbstractC3997a.f50302z;
        com.google.android.gms.auth.api.signin.internal.i J10 = com.google.android.gms.auth.api.signin.internal.i.J(context, attributeSet, iArr, i10);
        TypedArray typedArray = (TypedArray) J10.f28678c;
        View view2 = this.f20591a;
        R1.W.k(view2, view2.getContext(), iArr, attributeSet, (TypedArray) J10.f28678c, i10);
        try {
            if (typedArray.hasValue(0)) {
                this.f20593c = typedArray.getResourceId(0, -1);
                C1255u c1255u = this.f20592b;
                Context context2 = view.getContext();
                int i11 = this.f20593c;
                synchronized (c1255u) {
                    f6 = c1255u.f20607a.f(context2, i11);
                }
                if (f6 != null) {
                    g(f6);
                }
            }
            if (typedArray.hasValue(1)) {
                view.setBackgroundTintList(J10.x(1));
            }
            if (typedArray.hasValue(2)) {
                view.setBackgroundTintMode(AbstractC1249q0.c(typedArray.getInt(2, -1), null));
            }
            J10.K();
        } catch (Throwable th2) {
            J10.K();
            throw th2;
        }
    }

    public final void e() {
        this.f20593c = -1;
        g(null);
        a();
    }

    public final void f(int i10) {
        ColorStateList colorStateList;
        this.f20593c = i10;
        C1255u c1255u = this.f20592b;
        if (c1255u != null) {
            Context context = this.f20591a.getContext();
            synchronized (c1255u) {
                colorStateList = c1255u.f20607a.f(context, i10);
            }
        } else {
            colorStateList = null;
        }
        g(colorStateList);
        a();
    }

    public final void g(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.f20594d == null) {
                this.f20594d = new Z0();
            }
            Z0 z02 = this.f20594d;
            z02.f20471a = colorStateList;
            z02.f20474d = true;
        } else {
            this.f20594d = null;
        }
        a();
    }

    public final void h(ColorStateList colorStateList) {
        if (this.f20595e == null) {
            this.f20595e = new Z0();
        }
        Z0 z02 = this.f20595e;
        z02.f20471a = colorStateList;
        z02.f20474d = true;
        a();
    }

    public final void i(PorterDuff.Mode mode) {
        if (this.f20595e == null) {
            this.f20595e = new Z0();
        }
        Z0 z02 = this.f20595e;
        z02.f20472b = mode;
        z02.f20473c = true;
        a();
    }
}
