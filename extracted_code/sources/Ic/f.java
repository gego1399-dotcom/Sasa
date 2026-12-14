package Ic;

import Nc.h;
import P2.u;
import Tc.g;
import Tc.j;
import Tc.l;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import com.google.android.material.chip.Chip;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import zc.C5416b;

/* loaded from: classes3.dex */
public final class f extends g implements Drawable.Callback, Nc.g {

    /* renamed from: v1, reason: collision with root package name */
    public static final int[] f7809v1 = {R.attr.state_enabled};

    /* renamed from: w1, reason: collision with root package name */
    public static final ShapeDrawable f7810w1 = new ShapeDrawable(new OvalShape());

    /* renamed from: A, reason: collision with root package name */
    public float f7811A;

    /* renamed from: B, reason: collision with root package name */
    public float f7812B;

    /* renamed from: C, reason: collision with root package name */
    public ColorStateList f7813C;

    /* renamed from: D, reason: collision with root package name */
    public float f7814D;

    /* renamed from: E, reason: collision with root package name */
    public ColorStateList f7815E;

    /* renamed from: F, reason: collision with root package name */
    public CharSequence f7816F;

    /* renamed from: G, reason: collision with root package name */
    public boolean f7817G;

    /* renamed from: H, reason: collision with root package name */
    public Drawable f7818H;

    /* renamed from: I, reason: collision with root package name */
    public ColorStateList f7819I;

    /* renamed from: J, reason: collision with root package name */
    public float f7820J;

    /* renamed from: K, reason: collision with root package name */
    public boolean f7821K;

    /* renamed from: L, reason: collision with root package name */
    public boolean f7822L;

    /* renamed from: M, reason: collision with root package name */
    public Drawable f7823M;

    /* renamed from: N, reason: collision with root package name */
    public RippleDrawable f7824N;

    /* renamed from: O, reason: collision with root package name */
    public ColorStateList f7825O;

    /* renamed from: O0, reason: collision with root package name */
    public float f7826O0;

    /* renamed from: P, reason: collision with root package name */
    public float f7827P;

    /* renamed from: P0, reason: collision with root package name */
    public float f7828P0;

    /* renamed from: Q, reason: collision with root package name */
    public SpannableStringBuilder f7829Q;

    /* renamed from: Q0, reason: collision with root package name */
    public float f7830Q0;

    /* renamed from: R, reason: collision with root package name */
    public boolean f7831R;

    /* renamed from: R0, reason: collision with root package name */
    public float f7832R0;

    /* renamed from: S, reason: collision with root package name */
    public boolean f7833S;

    /* renamed from: S0, reason: collision with root package name */
    public float f7834S0;

    /* renamed from: T, reason: collision with root package name */
    public Drawable f7835T;

    /* renamed from: T0, reason: collision with root package name */
    public float f7836T0;

    /* renamed from: U0, reason: collision with root package name */
    public final Context f7837U0;

    /* renamed from: V, reason: collision with root package name */
    public ColorStateList f7838V;
    public final Paint V0;

    /* renamed from: W, reason: collision with root package name */
    public C5416b f7839W;

    /* renamed from: W0, reason: collision with root package name */
    public final Paint.FontMetrics f7840W0;

    /* renamed from: X, reason: collision with root package name */
    public C5416b f7841X;

    /* renamed from: X0, reason: collision with root package name */
    public final RectF f7842X0;

    /* renamed from: Y, reason: collision with root package name */
    public float f7843Y;

    /* renamed from: Y0, reason: collision with root package name */
    public final PointF f7844Y0;

    /* renamed from: Z, reason: collision with root package name */
    public float f7845Z;

    /* renamed from: Z0, reason: collision with root package name */
    public final Path f7846Z0;

    /* renamed from: a1, reason: collision with root package name */
    public final h f7847a1;

    /* renamed from: b1, reason: collision with root package name */
    public int f7848b1;

    /* renamed from: c1, reason: collision with root package name */
    public int f7849c1;

    /* renamed from: d1, reason: collision with root package name */
    public int f7850d1;

    /* renamed from: e1, reason: collision with root package name */
    public int f7851e1;

    /* renamed from: f1, reason: collision with root package name */
    public int f7852f1;

    /* renamed from: g1, reason: collision with root package name */
    public int f7853g1;

    /* renamed from: h1, reason: collision with root package name */
    public boolean f7854h1;

    /* renamed from: i1, reason: collision with root package name */
    public int f7855i1;

    /* renamed from: j1, reason: collision with root package name */
    public int f7856j1;

    /* renamed from: k1, reason: collision with root package name */
    public ColorFilter f7857k1;

    /* renamed from: l1, reason: collision with root package name */
    public PorterDuffColorFilter f7858l1;

    /* renamed from: m1, reason: collision with root package name */
    public ColorStateList f7859m1;

    /* renamed from: n1, reason: collision with root package name */
    public PorterDuff.Mode f7860n1;

    /* renamed from: o1, reason: collision with root package name */
    public int[] f7861o1;
    public ColorStateList p1;

    /* renamed from: q1, reason: collision with root package name */
    public WeakReference f7862q1;

    /* renamed from: r1, reason: collision with root package name */
    public TextUtils.TruncateAt f7863r1;

    /* renamed from: s1, reason: collision with root package name */
    public boolean f7864s1;

    /* renamed from: t1, reason: collision with root package name */
    public int f7865t1;

    /* renamed from: u1, reason: collision with root package name */
    public boolean f7866u1;

    /* renamed from: y, reason: collision with root package name */
    public ColorStateList f7867y;

    /* renamed from: z, reason: collision with root package name */
    public ColorStateList f7868z;

    public f(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, com.talabat.R.attr.chipStyle, com.talabat.R.style.Widget_MaterialComponents_Chip_Action);
        this.f7812B = -1.0f;
        this.V0 = new Paint(1);
        this.f7840W0 = new Paint.FontMetrics();
        this.f7842X0 = new RectF();
        this.f7844Y0 = new PointF();
        this.f7846Z0 = new Path();
        this.f7856j1 = 255;
        this.f7860n1 = PorterDuff.Mode.SRC_IN;
        this.f7862q1 = new WeakReference(null);
        i(context);
        this.f7837U0 = context;
        h hVar = new h(this);
        this.f7847a1 = hVar;
        this.f7816F = "";
        hVar.f10816a.density = context.getResources().getDisplayMetrics().density;
        int[] iArr = f7809v1;
        setState(iArr);
        if (!Arrays.equals(this.f7861o1, iArr)) {
            this.f7861o1 = iArr;
            if (W()) {
                y(getState(), iArr);
            }
        }
        this.f7864s1 = true;
        int[] iArr2 = Rc.a.f13927a;
        f7810w1.setTint(-1);
    }

    public static void X(Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    public static boolean v(ColorStateList colorStateList) {
        return colorStateList != null && colorStateList.isStateful();
    }

    public static boolean w(Drawable drawable) {
        return drawable != null && drawable.isStateful();
    }

    public final void A(Drawable drawable) {
        if (this.f7835T != drawable) {
            float s6 = s();
            this.f7835T = drawable;
            float s10 = s();
            X(this.f7835T);
            q(this.f7835T);
            invalidateSelf();
            if (s6 != s10) {
                x();
            }
        }
    }

    public final void B(ColorStateList colorStateList) {
        Drawable drawable;
        if (this.f7838V != colorStateList) {
            this.f7838V = colorStateList;
            if (this.f7833S && (drawable = this.f7835T) != null && this.f7831R) {
                drawable.setTintList(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public final void C(boolean z5) {
        if (this.f7833S != z5) {
            boolean U10 = U();
            this.f7833S = z5;
            boolean U11 = U();
            if (U10 != U11) {
                if (U11) {
                    q(this.f7835T);
                } else {
                    X(this.f7835T);
                }
                invalidateSelf();
                x();
            }
        }
    }

    public final void D(float f6) {
        if (this.f7812B != f6) {
            this.f7812B = f6;
            Dl.c e10 = this.f15743a.f15728a.e();
            e10.f3587e = new Tc.a(f6);
            e10.f3588f = new Tc.a(f6);
            e10.f3589g = new Tc.a(f6);
            e10.f3590h = new Tc.a(f6);
            setShapeAppearanceModel(e10.a());
        }
    }

    public final void E(Drawable drawable) {
        Drawable drawable2 = this.f7818H;
        if (drawable2 == null) {
            drawable2 = null;
        }
        if (drawable2 != drawable) {
            float s6 = s();
            this.f7818H = drawable != null ? drawable.mutate() : null;
            float s10 = s();
            X(drawable2);
            if (V()) {
                q(this.f7818H);
            }
            invalidateSelf();
            if (s6 != s10) {
                x();
            }
        }
    }

    public final void F(float f6) {
        if (this.f7820J != f6) {
            float s6 = s();
            this.f7820J = f6;
            float s10 = s();
            invalidateSelf();
            if (s6 != s10) {
                x();
            }
        }
    }

    public final void G(ColorStateList colorStateList) {
        this.f7821K = true;
        if (this.f7819I != colorStateList) {
            this.f7819I = colorStateList;
            if (V()) {
                this.f7818H.setTintList(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public final void H(boolean z5) {
        if (this.f7817G != z5) {
            boolean V10 = V();
            this.f7817G = z5;
            boolean V11 = V();
            if (V10 != V11) {
                if (V11) {
                    q(this.f7818H);
                } else {
                    X(this.f7818H);
                }
                invalidateSelf();
                x();
            }
        }
    }

    public final void I(ColorStateList colorStateList) {
        if (this.f7813C != colorStateList) {
            this.f7813C = colorStateList;
            if (this.f7866u1) {
                Tc.f fVar = this.f15743a;
                if (fVar.f15731d != colorStateList) {
                    fVar.f15731d = colorStateList;
                    onStateChange(getState());
                }
            }
            onStateChange(getState());
        }
    }

    public final void J(float f6) {
        if (this.f7814D != f6) {
            this.f7814D = f6;
            this.V0.setStrokeWidth(f6);
            if (this.f7866u1) {
                this.f15743a.f15737j = f6;
                invalidateSelf();
            }
            invalidateSelf();
        }
    }

    public final void K(Drawable drawable) {
        Drawable drawable2 = this.f7823M;
        if (drawable2 == null) {
            drawable2 = null;
        }
        if (drawable2 != drawable) {
            float t9 = t();
            this.f7823M = drawable != null ? drawable.mutate() : null;
            int[] iArr = Rc.a.f13927a;
            this.f7824N = new RippleDrawable(Rc.a.a(this.f7815E), this.f7823M, f7810w1);
            float t10 = t();
            X(drawable2);
            if (W()) {
                q(this.f7823M);
            }
            invalidateSelf();
            if (t9 != t10) {
                x();
            }
        }
    }

    public final void L(float f6) {
        if (this.f7834S0 != f6) {
            this.f7834S0 = f6;
            invalidateSelf();
            if (W()) {
                x();
            }
        }
    }

    public final void M(float f6) {
        if (this.f7827P != f6) {
            this.f7827P = f6;
            invalidateSelf();
            if (W()) {
                x();
            }
        }
    }

    public final void N(float f6) {
        if (this.f7832R0 != f6) {
            this.f7832R0 = f6;
            invalidateSelf();
            if (W()) {
                x();
            }
        }
    }

    public final void O(ColorStateList colorStateList) {
        if (this.f7825O != colorStateList) {
            this.f7825O = colorStateList;
            if (W()) {
                this.f7823M.setTintList(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public final void P(boolean z5) {
        if (this.f7822L != z5) {
            boolean W5 = W();
            this.f7822L = z5;
            boolean W10 = W();
            if (W5 != W10) {
                if (W10) {
                    q(this.f7823M);
                } else {
                    X(this.f7823M);
                }
                invalidateSelf();
                x();
            }
        }
    }

    public final void Q(float f6) {
        if (this.f7826O0 != f6) {
            float s6 = s();
            this.f7826O0 = f6;
            float s10 = s();
            invalidateSelf();
            if (s6 != s10) {
                x();
            }
        }
    }

    public final void R(float f6) {
        if (this.f7845Z != f6) {
            float s6 = s();
            this.f7845Z = f6;
            float s10 = s();
            invalidateSelf();
            if (s6 != s10) {
                x();
            }
        }
    }

    public final void S(ColorStateList colorStateList) {
        if (this.f7815E != colorStateList) {
            this.f7815E = colorStateList;
            this.p1 = null;
            onStateChange(getState());
        }
    }

    public final void T(Qc.d dVar) {
        h hVar = this.f7847a1;
        b bVar = hVar.f10817b;
        TextPaint textPaint = hVar.f10816a;
        if (hVar.f10821f != dVar) {
            hVar.f10821f = dVar;
            if (dVar != null) {
                Context context = this.f7837U0;
                dVar.f(context, textPaint, bVar);
                Nc.g gVar = (Nc.g) hVar.f10820e.get();
                if (gVar != null) {
                    textPaint.drawableState = gVar.getState();
                }
                dVar.e(context, textPaint, bVar);
                hVar.f10819d = true;
            }
            Nc.g gVar2 = (Nc.g) hVar.f10820e.get();
            if (gVar2 != null) {
                f fVar = (f) gVar2;
                fVar.x();
                fVar.invalidateSelf();
                fVar.onStateChange(gVar2.getState());
            }
        }
    }

    public final boolean U() {
        return this.f7833S && this.f7835T != null && this.f7854h1;
    }

    public final boolean V() {
        return this.f7817G && this.f7818H != null;
    }

    public final boolean W() {
        return this.f7822L && this.f7823M != null;
    }

    @Override // Tc.g, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int i10;
        Canvas canvas2;
        int i11;
        int i12;
        Rect bounds = getBounds();
        if (bounds.isEmpty() || (i10 = this.f7856j1) == 0) {
            return;
        }
        if (i10 < 255) {
            canvas2 = canvas;
            i11 = canvas2.saveLayerAlpha(bounds.left, bounds.top, bounds.right, bounds.bottom, i10);
        } else {
            canvas2 = canvas;
            i11 = 0;
        }
        boolean z5 = this.f7866u1;
        Paint paint = this.V0;
        RectF rectF = this.f7842X0;
        if (!z5) {
            paint.setColor(this.f7848b1);
            paint.setStyle(Paint.Style.FILL);
            rectF.set(bounds);
            canvas2.drawRoundRect(rectF, u(), u(), paint);
        }
        if (!this.f7866u1) {
            paint.setColor(this.f7849c1);
            paint.setStyle(Paint.Style.FILL);
            ColorFilter colorFilter = this.f7857k1;
            if (colorFilter == null) {
                colorFilter = this.f7858l1;
            }
            paint.setColorFilter(colorFilter);
            rectF.set(bounds);
            canvas2.drawRoundRect(rectF, u(), u(), paint);
        }
        if (this.f7866u1) {
            super.draw(canvas);
        }
        if (this.f7814D > BitmapDescriptorFactory.HUE_RED && !this.f7866u1) {
            paint.setColor(this.f7851e1);
            paint.setStyle(Paint.Style.STROKE);
            if (!this.f7866u1) {
                ColorFilter colorFilter2 = this.f7857k1;
                if (colorFilter2 == null) {
                    colorFilter2 = this.f7858l1;
                }
                paint.setColorFilter(colorFilter2);
            }
            float f6 = bounds.left;
            float f10 = this.f7814D / 2.0f;
            rectF.set(f6 + f10, bounds.top + f10, bounds.right - f10, bounds.bottom - f10);
            float f11 = this.f7812B - (this.f7814D / 2.0f);
            canvas2.drawRoundRect(rectF, f11, f11, paint);
        }
        paint.setColor(this.f7852f1);
        paint.setStyle(Paint.Style.FILL);
        rectF.set(bounds);
        if (this.f7866u1) {
            RectF rectF2 = new RectF(bounds);
            Tc.f fVar = this.f15743a;
            j jVar = fVar.f15728a;
            float f12 = fVar.f15736i;
            u uVar = this.f15757q;
            l lVar = this.f15758r;
            Path path = this.f7846Z0;
            lVar.a(jVar, f12, rectF2, uVar, path);
            d(canvas2, paint, path, this.f15743a.f15728a, f());
        } else {
            canvas2.drawRoundRect(rectF, u(), u(), paint);
        }
        if (V()) {
            r(bounds, rectF);
            float f13 = rectF.left;
            float f14 = rectF.top;
            canvas2.translate(f13, f14);
            this.f7818H.setBounds(0, 0, (int) rectF.width(), (int) rectF.height());
            this.f7818H.draw(canvas2);
            canvas2.translate(-f13, -f14);
        }
        if (U()) {
            r(bounds, rectF);
            float f15 = rectF.left;
            float f16 = rectF.top;
            canvas2.translate(f15, f16);
            this.f7835T.setBounds(0, 0, (int) rectF.width(), (int) rectF.height());
            this.f7835T.draw(canvas2);
            canvas2.translate(-f15, -f16);
        }
        if (this.f7864s1 && this.f7816F != null) {
            PointF pointF = this.f7844Y0;
            pointF.set(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED);
            Paint.Align align = Paint.Align.LEFT;
            CharSequence charSequence = this.f7816F;
            h hVar = this.f7847a1;
            if (charSequence != null) {
                float s6 = s() + this.f7843Y + this.f7828P0;
                if (getLayoutDirection() == 0) {
                    pointF.x = bounds.left + s6;
                } else {
                    pointF.x = bounds.right - s6;
                    align = Paint.Align.RIGHT;
                }
                float centerY = bounds.centerY();
                TextPaint textPaint = hVar.f10816a;
                Paint.FontMetrics fontMetrics = this.f7840W0;
                textPaint.getFontMetrics(fontMetrics);
                pointF.y = centerY - ((fontMetrics.descent + fontMetrics.ascent) / 2.0f);
            }
            rectF.setEmpty();
            if (this.f7816F != null) {
                float s10 = s() + this.f7843Y + this.f7828P0;
                float t9 = t() + this.f7836T0 + this.f7830Q0;
                if (getLayoutDirection() == 0) {
                    rectF.left = bounds.left + s10;
                    rectF.right = bounds.right - t9;
                } else {
                    rectF.left = bounds.left + t9;
                    rectF.right = bounds.right - s10;
                }
                rectF.top = bounds.top;
                rectF.bottom = bounds.bottom;
            }
            Qc.d dVar = hVar.f10821f;
            TextPaint textPaint2 = hVar.f10816a;
            if (dVar != null) {
                textPaint2.drawableState = getState();
                hVar.f10821f.e(this.f7837U0, textPaint2, hVar.f10817b);
            }
            textPaint2.setTextAlign(align);
            boolean z6 = Math.round(hVar.a(this.f7816F.toString())) > Math.round(rectF.width());
            if (z6) {
                int save = canvas2.save();
                canvas2.clipRect(rectF);
                i12 = save;
            } else {
                i12 = 0;
            }
            CharSequence charSequence2 = this.f7816F;
            if (z6 && this.f7863r1 != null) {
                charSequence2 = TextUtils.ellipsize(charSequence2, textPaint2, rectF.width(), this.f7863r1);
            }
            canvas.drawText(charSequence2, 0, charSequence2.length(), pointF.x, pointF.y, textPaint2);
            canvas2 = canvas;
            if (z6) {
                canvas2.restoreToCount(i12);
            }
        }
        if (W()) {
            rectF.setEmpty();
            if (W()) {
                float f17 = this.f7836T0 + this.f7834S0;
                if (getLayoutDirection() == 0) {
                    float f18 = bounds.right - f17;
                    rectF.right = f18;
                    rectF.left = f18 - this.f7827P;
                } else {
                    float f19 = bounds.left + f17;
                    rectF.left = f19;
                    rectF.right = f19 + this.f7827P;
                }
                float exactCenterY = bounds.exactCenterY();
                float f20 = this.f7827P;
                float f21 = exactCenterY - (f20 / 2.0f);
                rectF.top = f21;
                rectF.bottom = f21 + f20;
            }
            float f22 = rectF.left;
            float f23 = rectF.top;
            canvas2.translate(f22, f23);
            this.f7823M.setBounds(0, 0, (int) rectF.width(), (int) rectF.height());
            int[] iArr = Rc.a.f13927a;
            this.f7824N.setBounds(this.f7823M.getBounds());
            this.f7824N.jumpToCurrentState();
            this.f7824N.draw(canvas2);
            canvas2.translate(-f22, -f23);
        }
        if (this.f7856j1 < 255) {
            canvas2.restoreToCount(i11);
        }
    }

    @Override // Tc.g, android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f7856j1;
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        return this.f7857k1;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return (int) this.f7811A;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return Math.min(Math.round(t() + this.f7847a1.a(this.f7816F.toString()) + s() + this.f7843Y + this.f7828P0 + this.f7830Q0 + this.f7836T0), this.f7865t1);
    }

    @Override // Tc.g, android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // Tc.g, android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        Outline outline2;
        if (this.f7866u1) {
            super.getOutline(outline);
            return;
        }
        Rect bounds = getBounds();
        if (bounds.isEmpty()) {
            outline2 = outline;
            outline2.setRoundRect(0, 0, getIntrinsicWidth(), (int) this.f7811A, this.f7812B);
        } else {
            outline.setRoundRect(bounds, this.f7812B);
            outline2 = outline;
        }
        outline2.setAlpha(this.f7856j1 / 255.0f);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // Tc.g, android.graphics.drawable.Drawable
    public final boolean isStateful() {
        ColorStateList colorStateList;
        if (v(this.f7867y) || v(this.f7868z) || v(this.f7813C)) {
            return true;
        }
        Qc.d dVar = this.f7847a1.f10821f;
        if (dVar == null || (colorStateList = dVar.f12828j) == null || !colorStateList.isStateful()) {
            return (this.f7833S && this.f7835T != null && this.f7831R) || w(this.f7818H) || w(this.f7835T) || v(this.f7859m1);
        }
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLayoutDirectionChanged(int i10) {
        boolean onLayoutDirectionChanged = super.onLayoutDirectionChanged(i10);
        if (V()) {
            onLayoutDirectionChanged |= this.f7818H.setLayoutDirection(i10);
        }
        if (U()) {
            onLayoutDirectionChanged |= this.f7835T.setLayoutDirection(i10);
        }
        if (W()) {
            onLayoutDirectionChanged |= this.f7823M.setLayoutDirection(i10);
        }
        if (!onLayoutDirectionChanged) {
            return true;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i10) {
        boolean onLevelChange = super.onLevelChange(i10);
        if (V()) {
            onLevelChange |= this.f7818H.setLevel(i10);
        }
        if (U()) {
            onLevelChange |= this.f7835T.setLevel(i10);
        }
        if (W()) {
            onLevelChange |= this.f7823M.setLevel(i10);
        }
        if (onLevelChange) {
            invalidateSelf();
        }
        return onLevelChange;
    }

    @Override // Tc.g, android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        if (this.f7866u1) {
            super.onStateChange(iArr);
        }
        return y(iArr, this.f7861o1);
    }

    public final void q(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        drawable.setCallback(this);
        drawable.setLayoutDirection(getLayoutDirection());
        drawable.setLevel(getLevel());
        drawable.setVisible(isVisible(), false);
        if (drawable == this.f7823M) {
            if (drawable.isStateful()) {
                drawable.setState(this.f7861o1);
            }
            drawable.setTintList(this.f7825O);
            return;
        }
        Drawable drawable2 = this.f7818H;
        if (drawable == drawable2 && this.f7821K) {
            drawable2.setTintList(this.f7819I);
        }
        if (drawable.isStateful()) {
            drawable.setState(getState());
        }
    }

    public final void r(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (V() || U()) {
            float f6 = this.f7843Y + this.f7845Z;
            Drawable drawable = this.f7854h1 ? this.f7835T : this.f7818H;
            float f10 = this.f7820J;
            if (f10 <= BitmapDescriptorFactory.HUE_RED && drawable != null) {
                f10 = drawable.getIntrinsicWidth();
            }
            if (getLayoutDirection() == 0) {
                float f11 = rect.left + f6;
                rectF.left = f11;
                rectF.right = f11 + f10;
            } else {
                float f12 = rect.right - f6;
                rectF.right = f12;
                rectF.left = f12 - f10;
            }
            Drawable drawable2 = this.f7854h1 ? this.f7835T : this.f7818H;
            float f13 = this.f7820J;
            if (f13 <= BitmapDescriptorFactory.HUE_RED && drawable2 != null) {
                f13 = (float) Math.ceil(TypedValue.applyDimension(1, 24, this.f7837U0.getResources().getDisplayMetrics()));
                if (drawable2.getIntrinsicHeight() <= f13) {
                    f13 = drawable2.getIntrinsicHeight();
                }
            }
            float exactCenterY = rect.exactCenterY() - (f13 / 2.0f);
            rectF.top = exactCenterY;
            rectF.bottom = exactCenterY + f13;
        }
    }

    public final float s() {
        if (!V() && !U()) {
            return BitmapDescriptorFactory.HUE_RED;
        }
        float f6 = this.f7845Z;
        Drawable drawable = this.f7854h1 ? this.f7835T : this.f7818H;
        float f10 = this.f7820J;
        if (f10 <= BitmapDescriptorFactory.HUE_RED && drawable != null) {
            f10 = drawable.getIntrinsicWidth();
        }
        return f10 + f6 + this.f7826O0;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j10) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j10);
        }
    }

    @Override // Tc.g, android.graphics.drawable.Drawable
    public final void setAlpha(int i10) {
        if (this.f7856j1 != i10) {
            this.f7856j1 = i10;
            invalidateSelf();
        }
    }

    @Override // Tc.g, android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        if (this.f7857k1 != colorFilter) {
            this.f7857k1 = colorFilter;
            invalidateSelf();
        }
    }

    @Override // Tc.g, android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        if (this.f7859m1 != colorStateList) {
            this.f7859m1 = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // Tc.g, android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        if (this.f7860n1 != mode) {
            this.f7860n1 = mode;
            ColorStateList colorStateList = this.f7859m1;
            this.f7858l1 = (colorStateList == null || mode == null) ? null : new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z5, boolean z6) {
        boolean visible = super.setVisible(z5, z6);
        if (V()) {
            visible |= this.f7818H.setVisible(z5, z6);
        }
        if (U()) {
            visible |= this.f7835T.setVisible(z5, z6);
        }
        if (W()) {
            visible |= this.f7823M.setVisible(z5, z6);
        }
        if (visible) {
            invalidateSelf();
        }
        return visible;
    }

    public final float t() {
        return W() ? this.f7832R0 + this.f7827P + this.f7834S0 : BitmapDescriptorFactory.HUE_RED;
    }

    public final float u() {
        return this.f7866u1 ? g() : this.f7812B;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }

    public final void x() {
        e eVar = (e) this.f7862q1.get();
        if (eVar != null) {
            Chip chip = (Chip) eVar;
            chip.b(chip.f31249p);
            chip.requestLayout();
            chip.invalidateOutline();
        }
    }

    public final boolean y(int[] iArr, int[] iArr2) {
        boolean z5;
        boolean z6;
        ColorStateList colorStateList;
        boolean onStateChange = super.onStateChange(iArr);
        ColorStateList colorStateList2 = this.f7867y;
        int b7 = b(colorStateList2 != null ? colorStateList2.getColorForState(iArr, this.f7848b1) : 0);
        boolean z10 = true;
        if (this.f7848b1 != b7) {
            this.f7848b1 = b7;
            onStateChange = true;
        }
        ColorStateList colorStateList3 = this.f7868z;
        int b8 = b(colorStateList3 != null ? colorStateList3.getColorForState(iArr, this.f7849c1) : 0);
        if (this.f7849c1 != b8) {
            this.f7849c1 = b8;
            onStateChange = true;
        }
        int b10 = I1.a.b(b8, b7);
        if ((this.f7850d1 != b10) | (this.f15743a.f15730c == null)) {
            this.f7850d1 = b10;
            k(ColorStateList.valueOf(b10));
            onStateChange = true;
        }
        ColorStateList colorStateList4 = this.f7813C;
        int colorForState = colorStateList4 != null ? colorStateList4.getColorForState(iArr, this.f7851e1) : 0;
        if (this.f7851e1 != colorForState) {
            this.f7851e1 = colorForState;
            onStateChange = true;
        }
        int colorForState2 = (this.p1 == null || !Rc.a.b(iArr)) ? 0 : this.p1.getColorForState(iArr, this.f7852f1);
        if (this.f7852f1 != colorForState2) {
            this.f7852f1 = colorForState2;
        }
        Qc.d dVar = this.f7847a1.f10821f;
        int colorForState3 = (dVar == null || (colorStateList = dVar.f12828j) == null) ? 0 : colorStateList.getColorForState(iArr, this.f7853g1);
        if (this.f7853g1 != colorForState3) {
            this.f7853g1 = colorForState3;
            onStateChange = true;
        }
        int[] state = getState();
        if (state != null) {
            int length = state.length;
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    break;
                }
                if (state[i10] != 16842912) {
                    i10++;
                } else if (this.f7831R) {
                    z5 = true;
                }
            }
        }
        z5 = false;
        if (this.f7854h1 == z5 || this.f7835T == null) {
            z6 = false;
        } else {
            float s6 = s();
            this.f7854h1 = z5;
            if (s6 != s()) {
                onStateChange = true;
                z6 = true;
            } else {
                z6 = false;
                onStateChange = true;
            }
        }
        ColorStateList colorStateList5 = this.f7859m1;
        int colorForState4 = colorStateList5 != null ? colorStateList5.getColorForState(iArr, this.f7855i1) : 0;
        if (this.f7855i1 != colorForState4) {
            this.f7855i1 = colorForState4;
            ColorStateList colorStateList6 = this.f7859m1;
            PorterDuff.Mode mode = this.f7860n1;
            this.f7858l1 = (colorStateList6 == null || mode == null) ? null : new PorterDuffColorFilter(colorStateList6.getColorForState(getState(), 0), mode);
        } else {
            z10 = onStateChange;
        }
        if (w(this.f7818H)) {
            z10 |= this.f7818H.setState(iArr);
        }
        if (w(this.f7835T)) {
            z10 |= this.f7835T.setState(iArr);
        }
        if (w(this.f7823M)) {
            int[] iArr3 = new int[iArr.length + iArr2.length];
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            System.arraycopy(iArr2, 0, iArr3, iArr.length, iArr2.length);
            z10 |= this.f7823M.setState(iArr3);
        }
        int[] iArr4 = Rc.a.f13927a;
        if (w(this.f7824N)) {
            z10 |= this.f7824N.setState(iArr2);
        }
        if (z10) {
            invalidateSelf();
        }
        if (z6) {
            x();
        }
        return z10;
    }

    public final void z(boolean z5) {
        if (this.f7831R != z5) {
            this.f7831R = z5;
            float s6 = s();
            if (!z5 && this.f7854h1) {
                this.f7854h1 = false;
            }
            float s10 = s();
            invalidateSelf();
            if (s6 != s10) {
                x();
            }
        }
    }
}
