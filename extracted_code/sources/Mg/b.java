package Mg;

import A.AbstractC0032a;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class b extends Drawable {

    /* renamed from: a, reason: collision with root package name */
    public final Paint f10276a;

    /* renamed from: b, reason: collision with root package name */
    public final Paint f10277b;

    /* renamed from: c, reason: collision with root package name */
    public final Paint f10278c;

    public b() {
        Paint paint = new Paint(1);
        paint.setColor(-1);
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        this.f10276a = paint;
        Paint paint2 = new Paint(1);
        paint2.setColor(Color.rgb(229, 229, 229));
        paint2.setStrokeWidth(1.0f);
        paint2.setStyle(Paint.Style.STROKE);
        this.f10277b = paint2;
        Paint paint3 = new Paint(1);
        paint3.setColor(Color.rgb(38, 38, 38));
        paint3.setStyle(style);
        this.f10278c = paint3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Intrinsics.d(canvas, "canvas");
        float exactCenterX = getBounds().exactCenterX();
        float exactCenterY = getBounds().exactCenterY();
        float min = Math.min(getBounds().width(), getBounds().height()) / 2.0f;
        canvas.drawCircle(exactCenterX, exactCenterY, min, this.f10276a);
        Paint paint = this.f10277b;
        canvas.drawCircle(exactCenterX, exactCenterY, min - (paint.getStrokeWidth() / 2), paint);
        float min2 = Math.min(getBounds().width(), getBounds().height()) / 32.0f;
        Path path = new Path();
        float f6 = min2 * 8.0f;
        float f10 = ((12.4611f * min2) + exactCenterX) - f6;
        float m = AbstractC0032a.m(min2, 3.87522f, exactCenterY, f6);
        path.moveTo(f10, m);
        float f11 = ((12.7352f * min2) + exactCenterX) - f6;
        float m6 = AbstractC0032a.m(min2, 4.14639f, exactCenterY, f6);
        float m8 = AbstractC0032a.m(min2, 4.58958f, exactCenterY, f6);
        path.cubicTo(f11, m6, f11, m8, f10, AbstractC0032a.m(min2, 4.86367f, exactCenterY, f6));
        path.lineTo(AbstractC0032a.m(min2, 8.98845f, exactCenterX, f6), AbstractC0032a.m(min2, 8.33633f, exactCenterY, f6));
        float f12 = ((12.4582f * min2) + exactCenterX) - f6;
        path.lineTo(f12, AbstractC0032a.m(min2, 11.8061f, exactCenterY, f6));
        float m10 = AbstractC0032a.m(min2, 12.0772f, exactCenterY, f6);
        float m11 = AbstractC0032a.m(min2, 12.7294f, exactCenterX, f6);
        float m12 = AbstractC0032a.m(min2, 12.5204f, exactCenterY, f6);
        float m13 = AbstractC0032a.m(min2, 12.7945f, exactCenterY, f6);
        path.cubicTo(((12.7323f * min2) + exactCenterX) - f6, m10, m11, m12, f12, m13);
        float m14 = AbstractC0032a.m(min2, 12.187f, exactCenterX, f6);
        float m15 = AbstractC0032a.m(min2, 13.0686f, exactCenterY, f6);
        float m16 = AbstractC0032a.m(min2, 11.7438f, exactCenterX, f6);
        path.cubicTo(m14, m15, m16, m15, AbstractC0032a.m(min2, 11.4698f, exactCenterX, f6), m13);
        path.lineTo(AbstractC0032a.m(min2, 7.9971f, exactCenterX, f6), AbstractC0032a.m(min2, 9.32186f, exactCenterY, f6));
        float m17 = AbstractC0032a.m(min2, 12.7916f, exactCenterY, f6);
        path.lineTo(((4.52735f * min2) + exactCenterX) - f6, m17);
        float f13 = ((4.25618f * min2) + exactCenterX) - f6;
        float m18 = AbstractC0032a.m(min2, 13.0657f, exactCenterY, f6);
        float m19 = AbstractC0032a.m(min2, 3.81299f, exactCenterX, f6);
        float m20 = AbstractC0032a.m(min2, 13.0628f, exactCenterY, f6);
        float m21 = AbstractC0032a.m(min2, 3.5389f, exactCenterX, f6);
        path.cubicTo(f13, m18, m19, m20, m21, m17);
        float m22 = AbstractC0032a.m(min2, 3.26482f, exactCenterX, f6);
        path.cubicTo(m22, m12, m22, m10, m21, AbstractC0032a.m(min2, 11.8032f, exactCenterY, f6));
        path.lineTo(AbstractC0032a.m(min2, 7.01157f, exactCenterX, f6), AbstractC0032a.m(min2, 8.3305f, exactCenterY, f6));
        float f14 = ((3.54182f * min2) + exactCenterX) - f6;
        path.lineTo(f14, AbstractC0032a.m(min2, 4.86075f, exactCenterY, f6));
        float m23 = AbstractC0032a.m(min2, 3.27066f, exactCenterX, f6);
        float m24 = AbstractC0032a.m(min2, 3.87231f, exactCenterY, f6);
        path.cubicTo(((3.26774f * min2) + exactCenterX) - f6, m8, m23, m6, f14, m24);
        float m25 = AbstractC0032a.m(min2, 3.59823f, exactCenterY, f6);
        path.cubicTo(m19, m25, f13, m25, AbstractC0032a.m(min2, 4.53026f, exactCenterX, f6), m24);
        path.lineTo(AbstractC0032a.m(min2, 8.00293f, exactCenterX, f6), AbstractC0032a.m(min2, 7.34497f, exactCenterY, f6));
        path.lineTo(((11.4727f * min2) + exactCenterX) - f6, m);
        path.cubicTo(m16, ((3.60114f * min2) + exactCenterY) - f6, m14, AbstractC0032a.m(min2, 3.60406f, exactCenterY, f6), f10, m);
        path.close();
        canvas.drawPath(path, this.f10278c);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i10) {
        this.f10276a.setAlpha(i10);
        this.f10277b.setAlpha(i10);
        this.f10278c.setAlpha(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f10276a.setColorFilter(colorFilter);
        this.f10277b.setColorFilter(colorFilter);
        this.f10278c.setColorFilter(colorFilter);
    }
}
