package Nc;

import C2.AbstractC0226t;
import R1.W;
import android.animation.TimeInterpolator;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.Gravity;
import com.google.android.material.textfield.TextInputLayout;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import java.util.WeakHashMap;
import n2.C4338a;
import zc.AbstractC5415a;

/* loaded from: classes3.dex */
public final class a {

    /* renamed from: A, reason: collision with root package name */
    public CharSequence f10745A;

    /* renamed from: B, reason: collision with root package name */
    public CharSequence f10746B;

    /* renamed from: C, reason: collision with root package name */
    public boolean f10747C;

    /* renamed from: E, reason: collision with root package name */
    public Bitmap f10749E;

    /* renamed from: F, reason: collision with root package name */
    public float f10750F;

    /* renamed from: G, reason: collision with root package name */
    public float f10751G;

    /* renamed from: H, reason: collision with root package name */
    public float f10752H;

    /* renamed from: I, reason: collision with root package name */
    public float f10753I;

    /* renamed from: J, reason: collision with root package name */
    public float f10754J;

    /* renamed from: K, reason: collision with root package name */
    public int f10755K;

    /* renamed from: L, reason: collision with root package name */
    public int[] f10756L;

    /* renamed from: M, reason: collision with root package name */
    public boolean f10757M;

    /* renamed from: N, reason: collision with root package name */
    public final TextPaint f10758N;

    /* renamed from: O, reason: collision with root package name */
    public final TextPaint f10759O;

    /* renamed from: P, reason: collision with root package name */
    public TimeInterpolator f10760P;

    /* renamed from: Q, reason: collision with root package name */
    public TimeInterpolator f10761Q;

    /* renamed from: R, reason: collision with root package name */
    public float f10762R;

    /* renamed from: S, reason: collision with root package name */
    public float f10763S;

    /* renamed from: T, reason: collision with root package name */
    public float f10764T;

    /* renamed from: U, reason: collision with root package name */
    public ColorStateList f10765U;

    /* renamed from: V, reason: collision with root package name */
    public float f10766V;

    /* renamed from: W, reason: collision with root package name */
    public float f10767W;

    /* renamed from: X, reason: collision with root package name */
    public float f10768X;

    /* renamed from: Y, reason: collision with root package name */
    public StaticLayout f10769Y;

    /* renamed from: Z, reason: collision with root package name */
    public float f10770Z;

    /* renamed from: a, reason: collision with root package name */
    public final TextInputLayout f10771a;

    /* renamed from: a0, reason: collision with root package name */
    public float f10772a0;

    /* renamed from: b, reason: collision with root package name */
    public float f10773b;
    public float b0;

    /* renamed from: c, reason: collision with root package name */
    public final Rect f10774c;
    public CharSequence c0;

    /* renamed from: d, reason: collision with root package name */
    public final Rect f10775d;

    /* renamed from: e, reason: collision with root package name */
    public final RectF f10777e;

    /* renamed from: j, reason: collision with root package name */
    public ColorStateList f10784j;

    /* renamed from: k, reason: collision with root package name */
    public ColorStateList f10785k;

    /* renamed from: l, reason: collision with root package name */
    public float f10786l;
    public float m;
    public float n;

    /* renamed from: o, reason: collision with root package name */
    public float f10787o;

    /* renamed from: p, reason: collision with root package name */
    public float f10788p;

    /* renamed from: q, reason: collision with root package name */
    public float f10789q;

    /* renamed from: r, reason: collision with root package name */
    public Typeface f10790r;

    /* renamed from: s, reason: collision with root package name */
    public Typeface f10791s;

    /* renamed from: t, reason: collision with root package name */
    public Typeface f10792t;
    public Typeface u;

    /* renamed from: v, reason: collision with root package name */
    public Typeface f10793v;

    /* renamed from: w, reason: collision with root package name */
    public Typeface f10794w;

    /* renamed from: x, reason: collision with root package name */
    public Typeface f10795x;

    /* renamed from: y, reason: collision with root package name */
    public Qc.a f10796y;

    /* renamed from: f, reason: collision with root package name */
    public int f10779f = 16;

    /* renamed from: g, reason: collision with root package name */
    public int f10781g = 16;

    /* renamed from: h, reason: collision with root package name */
    public float f10782h = 15.0f;

    /* renamed from: i, reason: collision with root package name */
    public float f10783i = 15.0f;

    /* renamed from: z, reason: collision with root package name */
    public final TextUtils.TruncateAt f10797z = TextUtils.TruncateAt.END;

    /* renamed from: D, reason: collision with root package name */
    public final boolean f10748D = true;

    /* renamed from: d0, reason: collision with root package name */
    public final int f10776d0 = 1;

    /* renamed from: e0, reason: collision with root package name */
    public final float f10778e0 = 1.0f;

    /* renamed from: f0, reason: collision with root package name */
    public final int f10780f0 = 1;

    public a(TextInputLayout textInputLayout) {
        this.f10771a = textInputLayout;
        TextPaint textPaint = new TextPaint(129);
        this.f10758N = textPaint;
        this.f10759O = new TextPaint(textPaint);
        this.f10775d = new Rect();
        this.f10774c = new Rect();
        this.f10777e = new RectF();
        g(textInputLayout.getContext().getResources().getConfiguration());
    }

    public static int a(float f6, int i10, int i11) {
        float f10 = 1.0f - f6;
        return Color.argb(Math.round((Color.alpha(i11) * f6) + (Color.alpha(i10) * f10)), Math.round((Color.red(i11) * f6) + (Color.red(i10) * f10)), Math.round((Color.green(i11) * f6) + (Color.green(i10) * f10)), Math.round((Color.blue(i11) * f6) + (Color.blue(i10) * f10)));
    }

    public static float f(float f6, float f10, float f11, TimeInterpolator timeInterpolator) {
        if (timeInterpolator != null) {
            f11 = timeInterpolator.getInterpolation(f11);
        }
        return AbstractC5415a.a(f6, f10, f11);
    }

    public final boolean b(CharSequence charSequence) {
        WeakHashMap weakHashMap = W.f13115a;
        boolean z5 = this.f10771a.getLayoutDirection() == 1;
        if (this.f10748D) {
            return (z5 ? P1.f.f12026d : P1.f.f12025c).g(charSequence, charSequence.length());
        }
        return z5;
    }

    public final void c(float f6, boolean z5) {
        float f10;
        float f11;
        Typeface typeface;
        boolean z6;
        Layout.Alignment alignment;
        if (this.f10745A == null) {
            return;
        }
        float width = this.f10775d.width();
        float width2 = this.f10774c.width();
        if (Math.abs(f6 - 1.0f) < 1.0E-5f) {
            f10 = this.f10783i;
            f11 = this.f10766V;
            this.f10750F = 1.0f;
            typeface = this.f10790r;
        } else {
            float f12 = this.f10782h;
            float f13 = this.f10767W;
            Typeface typeface2 = this.u;
            if (Math.abs(f6 - BitmapDescriptorFactory.HUE_RED) < 1.0E-5f) {
                this.f10750F = 1.0f;
            } else {
                this.f10750F = f(this.f10782h, this.f10783i, f6, this.f10761Q) / this.f10782h;
            }
            float f14 = this.f10783i / this.f10782h;
            width = (z5 || width2 * f14 <= width) ? width2 : Math.min(width / f14, width2);
            f10 = f12;
            f11 = f13;
            typeface = typeface2;
        }
        TextPaint textPaint = this.f10758N;
        if (width > BitmapDescriptorFactory.HUE_RED) {
            boolean z10 = this.f10751G != f10;
            boolean z11 = this.f10768X != f11;
            boolean z12 = this.f10795x != typeface;
            StaticLayout staticLayout = this.f10769Y;
            boolean z13 = z10 || z11 || (staticLayout != null && (width > ((float) staticLayout.getWidth()) ? 1 : (width == ((float) staticLayout.getWidth()) ? 0 : -1)) != 0) || z12 || this.f10757M;
            this.f10751G = f10;
            this.f10768X = f11;
            this.f10795x = typeface;
            this.f10757M = false;
            textPaint.setLinearText(this.f10750F != 1.0f);
            z6 = z13;
        } else {
            z6 = false;
        }
        if (this.f10746B == null || z6) {
            textPaint.setTextSize(this.f10751G);
            textPaint.setTypeface(this.f10795x);
            textPaint.setLetterSpacing(this.f10768X);
            boolean b7 = b(this.f10745A);
            this.f10747C = b7;
            int i10 = this.f10776d0;
            if (i10 <= 1 || b7) {
                i10 = 1;
            }
            if (i10 == 1) {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            } else {
                int absoluteGravity = Gravity.getAbsoluteGravity(this.f10779f, b7 ? 1 : 0) & 7;
                alignment = absoluteGravity != 1 ? absoluteGravity != 5 ? this.f10747C ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL : this.f10747C ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_CENTER;
            }
            f fVar = new f(this.f10745A, textPaint, (int) width);
            fVar.f10815k = this.f10797z;
            fVar.f10814j = b7;
            fVar.f10809e = alignment;
            fVar.f10813i = false;
            fVar.f10810f = i10;
            fVar.f10811g = this.f10778e0;
            fVar.f10812h = this.f10780f0;
            StaticLayout a2 = fVar.a();
            a2.getClass();
            this.f10769Y = a2;
            this.f10746B = a2.getText();
        }
    }

    public final float d() {
        float f6 = this.f10783i;
        TextPaint textPaint = this.f10759O;
        textPaint.setTextSize(f6);
        textPaint.setTypeface(this.f10790r);
        textPaint.setLetterSpacing(this.f10766V);
        return -textPaint.ascent();
    }

    public final int e(ColorStateList colorStateList) {
        if (colorStateList == null) {
            return 0;
        }
        int[] iArr = this.f10756L;
        return iArr != null ? colorStateList.getColorForState(iArr, 0) : colorStateList.getDefaultColor();
    }

    public final void g(Configuration configuration) {
        if (Build.VERSION.SDK_INT >= 31) {
            Typeface typeface = this.f10792t;
            if (typeface != null) {
                this.f10791s = AbstractC0226t.h(configuration, typeface);
            }
            Typeface typeface2 = this.f10794w;
            if (typeface2 != null) {
                this.f10793v = AbstractC0226t.h(configuration, typeface2);
            }
            Typeface typeface3 = this.f10791s;
            if (typeface3 == null) {
                typeface3 = this.f10792t;
            }
            this.f10790r = typeface3;
            Typeface typeface4 = this.f10793v;
            if (typeface4 == null) {
                typeface4 = this.f10794w;
            }
            this.u = typeface4;
            h(true);
        }
    }

    public final void h(boolean z5) {
        float measureText;
        StaticLayout staticLayout;
        TextInputLayout textInputLayout = this.f10771a;
        if ((textInputLayout.getHeight() <= 0 || textInputLayout.getWidth() <= 0) && !z5) {
            return;
        }
        c(1.0f, z5);
        CharSequence charSequence = this.f10746B;
        TextPaint textPaint = this.f10758N;
        if (charSequence != null && (staticLayout = this.f10769Y) != null) {
            this.c0 = TextUtils.ellipsize(charSequence, textPaint, staticLayout.getWidth(), this.f10797z);
        }
        CharSequence charSequence2 = this.c0;
        if (charSequence2 != null) {
            this.f10770Z = textPaint.measureText(charSequence2, 0, charSequence2.length());
        } else {
            this.f10770Z = BitmapDescriptorFactory.HUE_RED;
        }
        int absoluteGravity = Gravity.getAbsoluteGravity(this.f10781g, this.f10747C ? 1 : 0);
        int i10 = absoluteGravity & 112;
        Rect rect = this.f10775d;
        if (i10 == 48) {
            this.m = rect.top;
        } else if (i10 != 80) {
            this.m = rect.centerY() - ((textPaint.descent() - textPaint.ascent()) / 2.0f);
        } else {
            this.m = textPaint.ascent() + rect.bottom;
        }
        int i11 = absoluteGravity & 8388615;
        if (i11 == 1) {
            this.f10787o = rect.centerX() - (this.f10770Z / 2.0f);
        } else if (i11 != 5) {
            this.f10787o = rect.left;
        } else {
            this.f10787o = rect.right - this.f10770Z;
        }
        c(BitmapDescriptorFactory.HUE_RED, z5);
        float height = this.f10769Y != null ? r1.getHeight() : 0.0f;
        StaticLayout staticLayout2 = this.f10769Y;
        if (staticLayout2 == null || this.f10776d0 <= 1) {
            CharSequence charSequence3 = this.f10746B;
            measureText = charSequence3 != null ? textPaint.measureText(charSequence3, 0, charSequence3.length()) : 0.0f;
        } else {
            measureText = staticLayout2.getWidth();
        }
        StaticLayout staticLayout3 = this.f10769Y;
        if (staticLayout3 != null) {
            staticLayout3.getLineCount();
        }
        int absoluteGravity2 = Gravity.getAbsoluteGravity(this.f10779f, this.f10747C ? 1 : 0);
        int i12 = absoluteGravity2 & 112;
        Rect rect2 = this.f10774c;
        if (i12 == 48) {
            this.f10786l = rect2.top;
        } else if (i12 != 80) {
            this.f10786l = rect2.centerY() - (height / 2.0f);
        } else {
            this.f10786l = textPaint.descent() + (rect2.bottom - height);
        }
        int i13 = absoluteGravity2 & 8388615;
        if (i13 == 1) {
            this.n = rect2.centerX() - (measureText / 2.0f);
        } else if (i13 != 5) {
            this.n = rect2.left;
        } else {
            this.n = rect2.right - measureText;
        }
        Bitmap bitmap = this.f10749E;
        if (bitmap != null) {
            bitmap.recycle();
            this.f10749E = null;
        }
        l(this.f10773b);
        float f6 = this.f10773b;
        float f10 = f(rect2.left, rect.left, f6, this.f10760P);
        RectF rectF = this.f10777e;
        rectF.left = f10;
        rectF.top = f(this.f10786l, this.m, f6, this.f10760P);
        rectF.right = f(rect2.right, rect.right, f6, this.f10760P);
        rectF.bottom = f(rect2.bottom, rect.bottom, f6, this.f10760P);
        this.f10788p = f(this.n, this.f10787o, f6, this.f10760P);
        this.f10789q = f(this.f10786l, this.m, f6, this.f10760P);
        l(f6);
        C4338a c4338a = AbstractC5415a.f59144b;
        this.f10772a0 = 1.0f - f(BitmapDescriptorFactory.HUE_RED, 1.0f, 1.0f - f6, c4338a);
        WeakHashMap weakHashMap = W.f13115a;
        textInputLayout.postInvalidateOnAnimation();
        this.b0 = f(1.0f, BitmapDescriptorFactory.HUE_RED, f6, c4338a);
        textInputLayout.postInvalidateOnAnimation();
        ColorStateList colorStateList = this.f10785k;
        ColorStateList colorStateList2 = this.f10784j;
        if (colorStateList != colorStateList2) {
            textPaint.setColor(a(f6, e(colorStateList2), e(this.f10785k)));
        } else {
            textPaint.setColor(e(colorStateList));
        }
        float f11 = this.f10766V;
        float f12 = this.f10767W;
        if (f11 != f12) {
            textPaint.setLetterSpacing(f(f12, f11, f6, c4338a));
        } else {
            textPaint.setLetterSpacing(f11);
        }
        this.f10752H = AbstractC5415a.a(BitmapDescriptorFactory.HUE_RED, this.f10762R, f6);
        this.f10753I = AbstractC5415a.a(BitmapDescriptorFactory.HUE_RED, this.f10763S, f6);
        this.f10754J = AbstractC5415a.a(BitmapDescriptorFactory.HUE_RED, this.f10764T, f6);
        int a2 = a(f6, 0, e(this.f10765U));
        this.f10755K = a2;
        textPaint.setShadowLayer(this.f10752H, this.f10753I, this.f10754J, a2);
        textInputLayout.postInvalidateOnAnimation();
    }

    public final void i(ColorStateList colorStateList) {
        if (this.f10785k == colorStateList && this.f10784j == colorStateList) {
            return;
        }
        this.f10785k = colorStateList;
        this.f10784j = colorStateList;
        h(false);
    }

    public final boolean j(Typeface typeface) {
        Qc.a aVar = this.f10796y;
        if (aVar != null) {
            aVar.f12812c = true;
        }
        if (this.f10792t == typeface) {
            return false;
        }
        this.f10792t = typeface;
        Typeface h6 = AbstractC0226t.h(this.f10771a.getContext().getResources().getConfiguration(), typeface);
        this.f10791s = h6;
        if (h6 == null) {
            h6 = this.f10792t;
        }
        this.f10790r = h6;
        return true;
    }

    public final void k(float f6) {
        if (f6 < BitmapDescriptorFactory.HUE_RED) {
            f6 = 0.0f;
        } else if (f6 > 1.0f) {
            f6 = 1.0f;
        }
        if (f6 != this.f10773b) {
            this.f10773b = f6;
            float f10 = this.f10774c.left;
            Rect rect = this.f10775d;
            float f11 = f(f10, rect.left, f6, this.f10760P);
            RectF rectF = this.f10777e;
            rectF.left = f11;
            rectF.top = f(this.f10786l, this.m, f6, this.f10760P);
            rectF.right = f(r1.right, rect.right, f6, this.f10760P);
            rectF.bottom = f(r1.bottom, rect.bottom, f6, this.f10760P);
            this.f10788p = f(this.n, this.f10787o, f6, this.f10760P);
            this.f10789q = f(this.f10786l, this.m, f6, this.f10760P);
            l(f6);
            C4338a c4338a = AbstractC5415a.f59144b;
            this.f10772a0 = 1.0f - f(BitmapDescriptorFactory.HUE_RED, 1.0f, 1.0f - f6, c4338a);
            WeakHashMap weakHashMap = W.f13115a;
            TextInputLayout textInputLayout = this.f10771a;
            textInputLayout.postInvalidateOnAnimation();
            this.b0 = f(1.0f, BitmapDescriptorFactory.HUE_RED, f6, c4338a);
            textInputLayout.postInvalidateOnAnimation();
            ColorStateList colorStateList = this.f10785k;
            ColorStateList colorStateList2 = this.f10784j;
            TextPaint textPaint = this.f10758N;
            if (colorStateList != colorStateList2) {
                textPaint.setColor(a(f6, e(colorStateList2), e(this.f10785k)));
            } else {
                textPaint.setColor(e(colorStateList));
            }
            float f12 = this.f10766V;
            float f13 = this.f10767W;
            if (f12 != f13) {
                textPaint.setLetterSpacing(f(f13, f12, f6, c4338a));
            } else {
                textPaint.setLetterSpacing(f12);
            }
            this.f10752H = AbstractC5415a.a(BitmapDescriptorFactory.HUE_RED, this.f10762R, f6);
            this.f10753I = AbstractC5415a.a(BitmapDescriptorFactory.HUE_RED, this.f10763S, f6);
            this.f10754J = AbstractC5415a.a(BitmapDescriptorFactory.HUE_RED, this.f10764T, f6);
            int a2 = a(f6, 0, e(this.f10765U));
            this.f10755K = a2;
            textPaint.setShadowLayer(this.f10752H, this.f10753I, this.f10754J, a2);
            textInputLayout.postInvalidateOnAnimation();
        }
    }

    public final void l(float f6) {
        c(f6, false);
        WeakHashMap weakHashMap = W.f13115a;
        this.f10771a.postInvalidateOnAnimation();
    }

    public final void m(Typeface typeface) {
        boolean z5;
        boolean j10 = j(typeface);
        if (this.f10794w != typeface) {
            this.f10794w = typeface;
            Typeface h6 = AbstractC0226t.h(this.f10771a.getContext().getResources().getConfiguration(), typeface);
            this.f10793v = h6;
            if (h6 == null) {
                h6 = this.f10794w;
            }
            this.u = h6;
            z5 = true;
        } else {
            z5 = false;
        }
        if (j10 || z5) {
            h(false);
        }
    }
}
