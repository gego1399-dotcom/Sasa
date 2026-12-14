package Qc;

import C2.AbstractC0226t;
import H1.l;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.util.TypedValue;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.k;
import yc.AbstractC5339a;

/* loaded from: classes3.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final ColorStateList f12819a;

    /* renamed from: b, reason: collision with root package name */
    public final String f12820b;

    /* renamed from: c, reason: collision with root package name */
    public final int f12821c;

    /* renamed from: d, reason: collision with root package name */
    public final int f12822d;

    /* renamed from: e, reason: collision with root package name */
    public final float f12823e;

    /* renamed from: f, reason: collision with root package name */
    public final float f12824f;

    /* renamed from: g, reason: collision with root package name */
    public final float f12825g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f12826h;

    /* renamed from: i, reason: collision with root package name */
    public final float f12827i;

    /* renamed from: j, reason: collision with root package name */
    public final ColorStateList f12828j;

    /* renamed from: k, reason: collision with root package name */
    public float f12829k;

    /* renamed from: l, reason: collision with root package name */
    public final int f12830l;
    public boolean m = false;
    public Typeface n;

    public d(Context context, int i10) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i10, AbstractC5339a.f58490C);
        this.f12829k = obtainStyledAttributes.getDimension(0, BitmapDescriptorFactory.HUE_RED);
        this.f12828j = j.G(context, obtainStyledAttributes, 3);
        j.G(context, obtainStyledAttributes, 4);
        j.G(context, obtainStyledAttributes, 5);
        this.f12821c = obtainStyledAttributes.getInt(2, 0);
        this.f12822d = obtainStyledAttributes.getInt(1, 1);
        int i11 = obtainStyledAttributes.hasValue(12) ? 12 : 10;
        this.f12830l = obtainStyledAttributes.getResourceId(i11, 0);
        this.f12820b = obtainStyledAttributes.getString(i11);
        obtainStyledAttributes.getBoolean(14, false);
        this.f12819a = j.G(context, obtainStyledAttributes, 6);
        this.f12823e = obtainStyledAttributes.getFloat(7, BitmapDescriptorFactory.HUE_RED);
        this.f12824f = obtainStyledAttributes.getFloat(8, BitmapDescriptorFactory.HUE_RED);
        this.f12825g = obtainStyledAttributes.getFloat(9, BitmapDescriptorFactory.HUE_RED);
        obtainStyledAttributes.recycle();
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(i10, AbstractC5339a.u);
        this.f12826h = obtainStyledAttributes2.hasValue(0);
        this.f12827i = obtainStyledAttributes2.getFloat(0, BitmapDescriptorFactory.HUE_RED);
        obtainStyledAttributes2.recycle();
    }

    public final void a() {
        String str;
        Typeface typeface = this.n;
        int i10 = this.f12821c;
        if (typeface == null && (str = this.f12820b) != null) {
            this.n = Typeface.create(str, i10);
        }
        if (this.n == null) {
            int i11 = this.f12822d;
            if (i11 == 1) {
                this.n = Typeface.SANS_SERIF;
            } else if (i11 == 2) {
                this.n = Typeface.SERIF;
            } else if (i11 != 3) {
                this.n = Typeface.DEFAULT;
            } else {
                this.n = Typeface.MONOSPACE;
            }
            this.n = Typeface.create(this.n, i10);
        }
    }

    public final Typeface b(Context context) {
        if (this.m) {
            return this.n;
        }
        if (!context.isRestricted()) {
            try {
                Typeface b7 = l.b(context, this.f12830l);
                this.n = b7;
                if (b7 != null) {
                    this.n = Typeface.create(b7, this.f12821c);
                }
            } catch (Resources.NotFoundException | UnsupportedOperationException | Exception unused) {
            }
        }
        a();
        this.m = true;
        return this.n;
    }

    public final void c(Context context, k kVar) {
        if (d(context)) {
            b(context);
        } else {
            a();
        }
        int i10 = this.f12830l;
        if (i10 == 0) {
            this.m = true;
        }
        if (this.m) {
            kVar.N(this.n, true);
            return;
        }
        try {
            b bVar = new b(this, kVar);
            ThreadLocal threadLocal = l.f6078a;
            if (context.isRestricted()) {
                bVar.a(-4);
            } else {
                l.c(context, i10, new TypedValue(), 0, bVar, false, false);
            }
        } catch (Resources.NotFoundException unused) {
            this.m = true;
            kVar.M(1);
        } catch (Exception unused2) {
            this.m = true;
            kVar.M(-3);
        }
    }

    public final boolean d(Context context) {
        Typeface typeface = null;
        int i10 = this.f12830l;
        if (i10 != 0) {
            ThreadLocal threadLocal = l.f6078a;
            if (!context.isRestricted()) {
                typeface = l.c(context, i10, new TypedValue(), 0, null, false, true);
            }
        }
        return typeface != null;
    }

    public final void e(Context context, TextPaint textPaint, k kVar) {
        f(context, textPaint, kVar);
        ColorStateList colorStateList = this.f12828j;
        textPaint.setColor(colorStateList != null ? colorStateList.getColorForState(textPaint.drawableState, colorStateList.getDefaultColor()) : -16777216);
        ColorStateList colorStateList2 = this.f12819a;
        textPaint.setShadowLayer(this.f12825g, this.f12823e, this.f12824f, colorStateList2 != null ? colorStateList2.getColorForState(textPaint.drawableState, colorStateList2.getDefaultColor()) : 0);
    }

    public final void f(Context context, TextPaint textPaint, k kVar) {
        if (d(context)) {
            g(context, textPaint, b(context));
            return;
        }
        a();
        g(context, textPaint, this.n);
        c(context, new c(this, context, textPaint, kVar));
    }

    public final void g(Context context, TextPaint textPaint, Typeface typeface) {
        Typeface h6 = AbstractC0226t.h(context.getResources().getConfiguration(), typeface);
        if (h6 != null) {
            typeface = h6;
        }
        textPaint.setTypeface(typeface);
        int i10 = (~typeface.getStyle()) & this.f12821c;
        textPaint.setFakeBoldText((i10 & 1) != 0);
        textPaint.setTextSkewX((i10 & 2) != 0 ? -0.25f : BitmapDescriptorFactory.HUE_RED);
        textPaint.setTextSize(this.f12829k);
        if (this.f12826h) {
            textPaint.setLetterSpacing(this.f12827i);
        }
    }
}
