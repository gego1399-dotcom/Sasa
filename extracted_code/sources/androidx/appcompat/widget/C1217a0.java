package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.widget.TextView;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import k.AbstractC3997a;

/* renamed from: androidx.appcompat.widget.a0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1217a0 {

    /* renamed from: a, reason: collision with root package name */
    public final TextView f20478a;

    /* renamed from: b, reason: collision with root package name */
    public Z0 f20479b;

    /* renamed from: c, reason: collision with root package name */
    public Z0 f20480c;

    /* renamed from: d, reason: collision with root package name */
    public Z0 f20481d;

    /* renamed from: e, reason: collision with root package name */
    public Z0 f20482e;

    /* renamed from: f, reason: collision with root package name */
    public Z0 f20483f;

    /* renamed from: g, reason: collision with root package name */
    public Z0 f20484g;

    /* renamed from: h, reason: collision with root package name */
    public Z0 f20485h;

    /* renamed from: i, reason: collision with root package name */
    public final C1233i0 f20486i;

    /* renamed from: j, reason: collision with root package name */
    public int f20487j = 0;

    /* renamed from: k, reason: collision with root package name */
    public int f20488k = -1;

    /* renamed from: l, reason: collision with root package name */
    public Typeface f20489l;
    public boolean m;

    public C1217a0(TextView textView) {
        this.f20478a = textView;
        this.f20486i = new C1233i0(textView);
    }

    public static Z0 c(Context context, C1255u c1255u, int i10) {
        ColorStateList f6;
        synchronized (c1255u) {
            f6 = c1255u.f20607a.f(context, i10);
        }
        if (f6 == null) {
            return null;
        }
        Z0 z02 = new Z0();
        z02.f20474d = true;
        z02.f20471a = f6;
        return z02;
    }

    public final void a(Drawable drawable, Z0 z02) {
        if (drawable == null || z02 == null) {
            return;
        }
        C1255u.e(drawable, z02, this.f20478a.getDrawableState());
    }

    public final void b() {
        Z0 z02 = this.f20479b;
        TextView textView = this.f20478a;
        if (z02 != null || this.f20480c != null || this.f20481d != null || this.f20482e != null) {
            Drawable[] compoundDrawables = textView.getCompoundDrawables();
            a(compoundDrawables[0], this.f20479b);
            a(compoundDrawables[1], this.f20480c);
            a(compoundDrawables[2], this.f20481d);
            a(compoundDrawables[3], this.f20482e);
        }
        if (this.f20483f == null && this.f20484g == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative = textView.getCompoundDrawablesRelative();
        a(compoundDrawablesRelative[0], this.f20483f);
        a(compoundDrawablesRelative[2], this.f20484g);
    }

    public final ColorStateList d() {
        Z0 z02 = this.f20485h;
        if (z02 != null) {
            return z02.f20471a;
        }
        return null;
    }

    public final PorterDuff.Mode e() {
        Z0 z02 = this.f20485h;
        if (z02 != null) {
            return z02.f20472b;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:167:0x0398  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x039d  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x03a4  */
    /* JADX WARN: Removed duplicated region for block: B:182:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void f(android.util.AttributeSet r27, int r28) {
        /*
            Method dump skipped, instructions count: 969
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.C1217a0.f(android.util.AttributeSet, int):void");
    }

    public final void g(Context context, int i10) {
        String string;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i10, AbstractC3997a.f50299w);
        com.google.android.gms.auth.api.signin.internal.i iVar = new com.google.android.gms.auth.api.signin.internal.i(context, obtainStyledAttributes);
        boolean hasValue = obtainStyledAttributes.hasValue(14);
        TextView textView = this.f20478a;
        if (hasValue) {
            textView.setAllCaps(obtainStyledAttributes.getBoolean(14, false));
        }
        if (obtainStyledAttributes.hasValue(0) && obtainStyledAttributes.getDimensionPixelSize(0, -1) == 0) {
            textView.setTextSize(0, BitmapDescriptorFactory.HUE_RED);
        }
        m(context, iVar);
        if (obtainStyledAttributes.hasValue(13) && (string = obtainStyledAttributes.getString(13)) != null) {
            Y.d(textView, string);
        }
        iVar.K();
        Typeface typeface = this.f20489l;
        if (typeface != null) {
            textView.setTypeface(typeface, this.f20487j);
        }
    }

    public final void h(int i10, int i11, int i12, int i13) {
        C1233i0 c1233i0 = this.f20486i;
        if (c1233i0.j()) {
            DisplayMetrics displayMetrics = c1233i0.f20517j.getResources().getDisplayMetrics();
            c1233i0.k(TypedValue.applyDimension(i13, i10, displayMetrics), TypedValue.applyDimension(i13, i11, displayMetrics), TypedValue.applyDimension(i13, i12, displayMetrics));
            if (c1233i0.h()) {
                c1233i0.a();
            }
        }
    }

    public final void i(int[] iArr, int i10) {
        C1233i0 c1233i0 = this.f20486i;
        if (c1233i0.j()) {
            int length = iArr.length;
            if (length > 0) {
                int[] iArr2 = new int[length];
                if (i10 == 0) {
                    iArr2 = Arrays.copyOf(iArr, length);
                } else {
                    DisplayMetrics displayMetrics = c1233i0.f20517j.getResources().getDisplayMetrics();
                    for (int i11 = 0; i11 < length; i11++) {
                        iArr2[i11] = Math.round(TypedValue.applyDimension(i10, iArr[i11], displayMetrics));
                    }
                }
                c1233i0.f20513f = C1233i0.b(iArr2);
                if (!c1233i0.i()) {
                    throw new IllegalArgumentException("None of the preset sizes is valid: " + Arrays.toString(iArr));
                }
            } else {
                c1233i0.f20514g = false;
            }
            if (c1233i0.h()) {
                c1233i0.a();
            }
        }
    }

    public final void j(int i10) {
        C1233i0 c1233i0 = this.f20486i;
        if (c1233i0.j()) {
            if (i10 == 0) {
                c1233i0.f20508a = 0;
                c1233i0.f20511d = -1.0f;
                c1233i0.f20512e = -1.0f;
                c1233i0.f20510c = -1.0f;
                c1233i0.f20513f = new int[0];
                c1233i0.f20509b = false;
                return;
            }
            if (i10 != 1) {
                throw new IllegalArgumentException(j0.f.f(i10, "Unknown auto-size text type: "));
            }
            DisplayMetrics displayMetrics = c1233i0.f20517j.getResources().getDisplayMetrics();
            c1233i0.k(TypedValue.applyDimension(2, 12.0f, displayMetrics), TypedValue.applyDimension(2, 112.0f, displayMetrics), 1.0f);
            if (c1233i0.h()) {
                c1233i0.a();
            }
        }
    }

    public final void k(ColorStateList colorStateList) {
        if (this.f20485h == null) {
            this.f20485h = new Z0();
        }
        Z0 z02 = this.f20485h;
        z02.f20471a = colorStateList;
        z02.f20474d = colorStateList != null;
        this.f20479b = z02;
        this.f20480c = z02;
        this.f20481d = z02;
        this.f20482e = z02;
        this.f20483f = z02;
        this.f20484g = z02;
    }

    public final void l(PorterDuff.Mode mode) {
        if (this.f20485h == null) {
            this.f20485h = new Z0();
        }
        Z0 z02 = this.f20485h;
        z02.f20472b = mode;
        z02.f20473c = mode != null;
        this.f20479b = z02;
        this.f20480c = z02;
        this.f20481d = z02;
        this.f20482e = z02;
        this.f20483f = z02;
        this.f20484g = z02;
    }

    public final void m(Context context, com.google.android.gms.auth.api.signin.internal.i iVar) {
        String string;
        int i10 = this.f20487j;
        TypedArray typedArray = (TypedArray) iVar.f28678c;
        this.f20487j = typedArray.getInt(2, i10);
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 28) {
            int i12 = typedArray.getInt(11, -1);
            this.f20488k = i12;
            if (i12 != -1) {
                this.f20487j &= 2;
            }
        }
        if (!typedArray.hasValue(10) && !typedArray.hasValue(12)) {
            if (typedArray.hasValue(1)) {
                this.m = false;
                int i13 = typedArray.getInt(1, 1);
                if (i13 == 1) {
                    this.f20489l = Typeface.SANS_SERIF;
                    return;
                } else if (i13 == 2) {
                    this.f20489l = Typeface.SERIF;
                    return;
                } else {
                    if (i13 != 3) {
                        return;
                    }
                    this.f20489l = Typeface.MONOSPACE;
                    return;
                }
            }
            return;
        }
        this.f20489l = null;
        int i14 = typedArray.hasValue(12) ? 12 : 10;
        int i15 = this.f20488k;
        int i16 = this.f20487j;
        if (!context.isRestricted()) {
            try {
                Typeface B10 = iVar.B(i14, this.f20487j, new W(this, i15, i16, new WeakReference(this.f20478a)));
                if (B10 != null) {
                    if (i11 < 28 || this.f20488k == -1) {
                        this.f20489l = B10;
                    } else {
                        this.f20489l = Z.a(Typeface.create(B10, 0), this.f20488k, (this.f20487j & 2) != 0);
                    }
                }
                this.m = this.f20489l == null;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.f20489l != null || (string = typedArray.getString(i14)) == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 28 || this.f20488k == -1) {
            this.f20489l = Typeface.create(string, this.f20487j);
        } else {
            this.f20489l = Z.a(Typeface.create(string, 0), this.f20488k, (this.f20487j & 2) != 0);
        }
    }
}
