package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;

/* renamed from: androidx.appcompat.widget.u, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1255u {

    /* renamed from: b, reason: collision with root package name */
    public static final PorterDuff.Mode f20605b = PorterDuff.Mode.SRC_IN;

    /* renamed from: c, reason: collision with root package name */
    public static C1255u f20606c;

    /* renamed from: a, reason: collision with root package name */
    public Q0 f20607a;

    public static synchronized C1255u a() {
        C1255u c1255u;
        synchronized (C1255u.class) {
            try {
                if (f20606c == null) {
                    d();
                }
                c1255u = f20606c;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c1255u;
    }

    public static synchronized PorterDuffColorFilter c(int i10, PorterDuff.Mode mode) {
        PorterDuffColorFilter e10;
        synchronized (C1255u.class) {
            e10 = Q0.e(i10, mode);
        }
        return e10;
    }

    public static synchronized void d() {
        synchronized (C1255u.class) {
            if (f20606c == null) {
                C1255u c1255u = new C1255u();
                f20606c = c1255u;
                c1255u.f20607a = Q0.b();
                Q0 q02 = f20606c.f20607a;
                A8.a aVar = new A8.a(5);
                synchronized (q02) {
                    q02.f20438e = aVar;
                }
            }
        }
    }

    public static void e(Drawable drawable, Z0 z02, int[] iArr) {
        PorterDuff.Mode mode = Q0.f20431f;
        int[] state = drawable.getState();
        if (drawable.mutate() == drawable) {
            if ((drawable instanceof LayerDrawable) && drawable.isStateful()) {
                drawable.setState(new int[0]);
                drawable.setState(state);
            }
            boolean z5 = z02.f20474d;
            if (!z5 && !z02.f20473c) {
                drawable.clearColorFilter();
                return;
            }
            PorterDuffColorFilter porterDuffColorFilter = null;
            ColorStateList colorStateList = z5 ? z02.f20471a : null;
            PorterDuff.Mode mode2 = z02.f20473c ? z02.f20472b : Q0.f20431f;
            if (colorStateList != null && mode2 != null) {
                porterDuffColorFilter = Q0.e(colorStateList.getColorForState(iArr, 0), mode2);
            }
            drawable.setColorFilter(porterDuffColorFilter);
        }
    }

    public final synchronized Drawable b(Context context, int i10) {
        return this.f20607a.c(context, i10);
    }
}
