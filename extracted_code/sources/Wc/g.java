package Wc;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* loaded from: classes3.dex */
public final class g extends Tc.g {

    /* renamed from: z, reason: collision with root package name */
    public static final /* synthetic */ int f17874z = 0;

    /* renamed from: y, reason: collision with root package name */
    public f f17875y;

    @Override // Tc.g
    public final void e(Canvas canvas) {
        if (this.f17875y.f17873q.isEmpty()) {
            super.e(canvas);
            return;
        }
        canvas.save();
        canvas.clipOutRect(this.f17875y.f17873q);
        super.e(canvas);
        canvas.restore();
    }

    @Override // Tc.g, android.graphics.drawable.Drawable
    public final Drawable mutate() {
        this.f17875y = new f(this.f17875y);
        return this;
    }

    public final void q(float f6, float f10, float f11, float f12) {
        RectF rectF = this.f17875y.f17873q;
        if (f6 == rectF.left && f10 == rectF.top && f11 == rectF.right && f12 == rectF.bottom) {
            return;
        }
        rectF.set(f6, f10, f11, f12);
        invalidateSelf();
    }
}
