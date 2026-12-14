package androidx.cardview.widget;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* loaded from: classes3.dex */
public final class e extends Drawable {

    /* renamed from: a, reason: collision with root package name */
    public float f20636a;

    /* renamed from: b, reason: collision with root package name */
    public final Paint f20637b;

    /* renamed from: c, reason: collision with root package name */
    public final RectF f20638c;

    /* renamed from: d, reason: collision with root package name */
    public final Rect f20639d;

    /* renamed from: e, reason: collision with root package name */
    public float f20640e;

    /* renamed from: h, reason: collision with root package name */
    public ColorStateList f20643h;

    /* renamed from: i, reason: collision with root package name */
    public PorterDuffColorFilter f20644i;

    /* renamed from: j, reason: collision with root package name */
    public ColorStateList f20645j;

    /* renamed from: f, reason: collision with root package name */
    public boolean f20641f = false;

    /* renamed from: g, reason: collision with root package name */
    public boolean f20642g = true;

    /* renamed from: k, reason: collision with root package name */
    public PorterDuff.Mode f20646k = PorterDuff.Mode.SRC_IN;

    public e(ColorStateList colorStateList, float f6) {
        this.f20636a = f6;
        Paint paint = new Paint(5);
        this.f20637b = paint;
        colorStateList = colorStateList == null ? ColorStateList.valueOf(0) : colorStateList;
        this.f20643h = colorStateList;
        paint.setColor(colorStateList.getColorForState(getState(), this.f20643h.getDefaultColor()));
        this.f20638c = new RectF();
        this.f20639d = new Rect();
    }

    public final PorterDuffColorFilter a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    public final void b(Rect rect) {
        if (rect == null) {
            rect = getBounds();
        }
        float f6 = rect.left;
        float f10 = rect.top;
        float f11 = rect.right;
        float f12 = rect.bottom;
        RectF rectF = this.f20638c;
        rectF.set(f6, f10, f11, f12);
        Rect rect2 = this.f20639d;
        rect2.set(rect);
        if (this.f20641f) {
            rect2.inset((int) Math.ceil(f.a(this.f20640e, this.f20636a, this.f20642g)), (int) Math.ceil(f.b(this.f20640e, this.f20636a, this.f20642g)));
            rectF.set(rect2);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        boolean z5;
        PorterDuffColorFilter porterDuffColorFilter = this.f20644i;
        Paint paint = this.f20637b;
        if (porterDuffColorFilter == null || paint.getColorFilter() != null) {
            z5 = false;
        } else {
            paint.setColorFilter(this.f20644i);
            z5 = true;
        }
        RectF rectF = this.f20638c;
        float f6 = this.f20636a;
        canvas.drawRoundRect(rectF, f6, f6, paint);
        if (z5) {
            paint.setColorFilter(null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        outline.setRoundRect(this.f20639d, this.f20636a);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        ColorStateList colorStateList = this.f20645j;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        ColorStateList colorStateList2 = this.f20643h;
        return (colorStateList2 != null && colorStateList2.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        b(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        PorterDuff.Mode mode;
        ColorStateList colorStateList = this.f20643h;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        Paint paint = this.f20637b;
        boolean z5 = colorForState != paint.getColor();
        if (z5) {
            paint.setColor(colorForState);
        }
        ColorStateList colorStateList2 = this.f20645j;
        if (colorStateList2 == null || (mode = this.f20646k) == null) {
            return z5;
        }
        this.f20644i = a(colorStateList2, mode);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i10) {
        this.f20637b.setAlpha(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f20637b.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        this.f20645j = colorStateList;
        this.f20644i = a(colorStateList, this.f20646k);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        this.f20646k = mode;
        this.f20644i = a(this.f20645j, mode);
        invalidateSelf();
    }
}
