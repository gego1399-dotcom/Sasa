package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.TypedValue;
import com.talabat.R;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import y.C5276t;

/* loaded from: classes3.dex */
public final class Q0 {

    /* renamed from: g, reason: collision with root package name */
    public static Q0 f20432g;

    /* renamed from: a, reason: collision with root package name */
    public WeakHashMap f20434a;

    /* renamed from: b, reason: collision with root package name */
    public final WeakHashMap f20435b = new WeakHashMap(0);

    /* renamed from: c, reason: collision with root package name */
    public TypedValue f20436c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f20437d;

    /* renamed from: e, reason: collision with root package name */
    public A8.a f20438e;

    /* renamed from: f, reason: collision with root package name */
    public static final PorterDuff.Mode f20431f = PorterDuff.Mode.SRC_IN;

    /* renamed from: h, reason: collision with root package name */
    public static final P0 f20433h = new P0(6);

    public static synchronized Q0 b() {
        Q0 q02;
        synchronized (Q0.class) {
            try {
                if (f20432g == null) {
                    f20432g = new Q0();
                }
                q02 = f20432g;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return q02;
    }

    public static synchronized PorterDuffColorFilter e(int i10, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilter;
        synchronized (Q0.class) {
            P0 p02 = f20433h;
            p02.getClass();
            int i11 = (31 + i10) * 31;
            porterDuffColorFilter = (PorterDuffColorFilter) p02.c(Integer.valueOf(mode.hashCode() + i11));
            if (porterDuffColorFilter == null) {
                porterDuffColorFilter = new PorterDuffColorFilter(i10, mode);
            }
        }
        return porterDuffColorFilter;
    }

    public final Drawable a(Context context, int i10) {
        Drawable drawable;
        if (this.f20436c == null) {
            this.f20436c = new TypedValue();
        }
        TypedValue typedValue = this.f20436c;
        context.getResources().getValue(i10, typedValue, true);
        long j10 = (typedValue.assetCookie << 32) | typedValue.data;
        synchronized (this) {
            C5276t c5276t = (C5276t) this.f20435b.get(context);
            drawable = null;
            if (c5276t != null) {
                WeakReference weakReference = (WeakReference) c5276t.b(j10);
                if (weakReference != null) {
                    Drawable.ConstantState constantState = (Drawable.ConstantState) weakReference.get();
                    if (constantState != null) {
                        drawable = constantState.newDrawable(context.getResources());
                    } else {
                        c5276t.f(j10);
                    }
                }
            }
        }
        if (drawable != null) {
            return drawable;
        }
        LayerDrawable layerDrawable = null;
        if (this.f20438e != null) {
            if (i10 == R.drawable.abc_cab_background_top_material) {
                layerDrawable = new LayerDrawable(new Drawable[]{c(context, R.drawable.abc_cab_background_internal_bg), c(context, 2131230788)});
            } else if (i10 == R.drawable.abc_ratingbar_material) {
                layerDrawable = A8.a.F(this, context, R.dimen.abc_star_big);
            } else if (i10 == R.drawable.abc_ratingbar_indicator_material) {
                layerDrawable = A8.a.F(this, context, R.dimen.abc_star_medium);
            } else if (i10 == R.drawable.abc_ratingbar_small_material) {
                layerDrawable = A8.a.F(this, context, R.dimen.abc_star_small);
            }
        }
        if (layerDrawable == null) {
            return layerDrawable;
        }
        layerDrawable.setChangingConfigurations(typedValue.changingConfigurations);
        synchronized (this) {
            try {
                Drawable.ConstantState constantState2 = layerDrawable.getConstantState();
                if (constantState2 != null) {
                    C5276t c5276t2 = (C5276t) this.f20435b.get(context);
                    if (c5276t2 == null) {
                        c5276t2 = new C5276t((Object) null);
                        this.f20435b.put(context, c5276t2);
                    }
                    c5276t2.e(j10, new WeakReference(constantState2));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return layerDrawable;
    }

    public final synchronized Drawable c(Context context, int i10) {
        return d(context, i10, false);
    }

    public final synchronized Drawable d(Context context, int i10, boolean z5) {
        Drawable a2;
        try {
            if (!this.f20437d) {
                this.f20437d = true;
                Drawable c2 = c(context, R.drawable.abc_vector_test);
                if (c2 == null || (!(c2 instanceof z4.o) && !"android.graphics.drawable.VectorDrawable".equals(c2.getClass().getName()))) {
                    this.f20437d = false;
                    throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
                }
            }
            a2 = a(context, i10);
            if (a2 == null) {
                a2 = context.getDrawable(i10);
            }
            if (a2 != null) {
                a2 = g(context, i10, z5, a2);
            }
            if (a2 != null) {
                AbstractC1249q0.a(a2);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return a2;
    }

    public final synchronized ColorStateList f(Context context, int i10) {
        ColorStateList colorStateList;
        y.V v10;
        WeakHashMap weakHashMap = this.f20434a;
        ColorStateList colorStateList2 = null;
        colorStateList = (weakHashMap == null || (v10 = (y.V) weakHashMap.get(context)) == null) ? null : (ColorStateList) v10.c(i10);
        if (colorStateList == null) {
            A8.a aVar = this.f20438e;
            if (aVar != null) {
                colorStateList2 = aVar.H(context, i10);
            }
            if (colorStateList2 != null) {
                if (this.f20434a == null) {
                    this.f20434a = new WeakHashMap();
                }
                y.V v11 = (y.V) this.f20434a.get(context);
                if (v11 == null) {
                    v11 = new y.V(0);
                    this.f20434a.put(context, v11);
                }
                v11.a(i10, colorStateList2);
            }
            colorStateList = colorStateList2;
        }
        return colorStateList;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00eb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.graphics.drawable.Drawable g(android.content.Context r8, int r9, boolean r10, android.graphics.drawable.Drawable r11) {
        /*
            Method dump skipped, instructions count: 262
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.Q0.g(android.content.Context, int, boolean, android.graphics.drawable.Drawable):android.graphics.drawable.Drawable");
    }
}
