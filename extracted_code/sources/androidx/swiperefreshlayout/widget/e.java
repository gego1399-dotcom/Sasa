package androidx.swiperefreshlayout.widget;

import A.AbstractC0032a;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.animation.LinearInterpolator;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import n2.C4338a;

/* loaded from: classes3.dex */
public final class e extends Drawable implements Animatable {

    /* renamed from: g, reason: collision with root package name */
    public static final LinearInterpolator f22553g = new LinearInterpolator();

    /* renamed from: h, reason: collision with root package name */
    public static final C4338a f22554h = new C4338a(1);

    /* renamed from: i, reason: collision with root package name */
    public static final int[] f22555i = {-16777216};

    /* renamed from: a, reason: collision with root package name */
    public final d f22556a;

    /* renamed from: b, reason: collision with root package name */
    public float f22557b;

    /* renamed from: c, reason: collision with root package name */
    public final Resources f22558c;

    /* renamed from: d, reason: collision with root package name */
    public final ValueAnimator f22559d;

    /* renamed from: e, reason: collision with root package name */
    public float f22560e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f22561f;

    public e(Context context) {
        context.getClass();
        this.f22558c = context.getResources();
        d dVar = new d();
        this.f22556a = dVar;
        dVar.f22543i = f22555i;
        dVar.a(0);
        dVar.f22542h = 2.5f;
        dVar.f22536b.setStrokeWidth(2.5f);
        invalidateSelf();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(BitmapDescriptorFactory.HUE_RED, 1.0f);
        ofFloat.addUpdateListener(new b(this, dVar));
        ofFloat.setRepeatCount(-1);
        ofFloat.setRepeatMode(1);
        ofFloat.setInterpolator(f22553g);
        ofFloat.addListener(new c(this, dVar));
        this.f22559d = ofFloat;
    }

    public static void d(float f6, d dVar) {
        if (f6 <= 0.75f) {
            dVar.u = dVar.f22543i[dVar.f22544j];
            return;
        }
        float f10 = (f6 - 0.75f) / 0.25f;
        int[] iArr = dVar.f22543i;
        int i10 = dVar.f22544j;
        int i11 = iArr[i10];
        int i12 = iArr[(i10 + 1) % iArr.length];
        dVar.u = ((((i11 >> 24) & 255) + ((int) ((((i12 >> 24) & 255) - r1) * f10))) << 24) | ((((i11 >> 16) & 255) + ((int) ((((i12 >> 16) & 255) - r3) * f10))) << 16) | ((((i11 >> 8) & 255) + ((int) ((((i12 >> 8) & 255) - r4) * f10))) << 8) | ((i11 & 255) + ((int) (f10 * ((i12 & 255) - r2))));
    }

    public final void a(float f6, d dVar, boolean z5) {
        float interpolation;
        float f10;
        if (this.f22561f) {
            d(f6, dVar);
            float floor = (float) (Math.floor(dVar.m / 0.8f) + 1.0d);
            float f11 = dVar.f22545k;
            float f12 = dVar.f22546l;
            dVar.f22539e = (((f12 - 0.01f) - f11) * f6) + f11;
            dVar.f22540f = f12;
            float f13 = dVar.m;
            dVar.f22541g = AbstractC0032a.a(floor, f13, f6, f13);
            return;
        }
        if (f6 != 1.0f || z5) {
            float f14 = dVar.m;
            C4338a c4338a = f22554h;
            if (f6 < 0.5f) {
                interpolation = dVar.f22545k;
                f10 = (c4338a.getInterpolation(f6 / 0.5f) * 0.79f) + 0.01f + interpolation;
            } else {
                float f15 = dVar.f22545k + 0.79f;
                interpolation = f15 - (((1.0f - c4338a.getInterpolation((f6 - 0.5f) / 0.5f)) * 0.79f) + 0.01f);
                f10 = f15;
            }
            float f16 = (0.20999998f * f6) + f14;
            float f17 = (f6 + this.f22560e) * 216.0f;
            dVar.f22539e = interpolation;
            dVar.f22540f = f10;
            dVar.f22541g = f16;
            this.f22557b = f17;
        }
    }

    public final void b(float f6, float f10, float f11, float f12) {
        float f13 = this.f22558c.getDisplayMetrics().density;
        float f14 = f10 * f13;
        d dVar = this.f22556a;
        dVar.f22542h = f14;
        dVar.f22536b.setStrokeWidth(f14);
        dVar.f22549q = f6 * f13;
        dVar.a(0);
        dVar.f22550r = (int) (f11 * f13);
        dVar.f22551s = (int) (f12 * f13);
    }

    public final void c(int i10) {
        if (i10 == 0) {
            b(11.0f, 3.0f, 12.0f, 6.0f);
        } else {
            b(7.5f, 2.5f, 10.0f, 5.0f);
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        canvas.save();
        canvas.rotate(this.f22557b, bounds.exactCenterX(), bounds.exactCenterY());
        d dVar = this.f22556a;
        Paint paint = dVar.f22536b;
        RectF rectF = dVar.f22535a;
        float f6 = dVar.f22549q;
        float f10 = (dVar.f22542h / 2.0f) + f6;
        if (f6 <= BitmapDescriptorFactory.HUE_RED) {
            f10 = (Math.min(bounds.width(), bounds.height()) / 2.0f) - Math.max((dVar.f22550r * dVar.f22548p) / 2.0f, dVar.f22542h / 2.0f);
        }
        rectF.set(bounds.centerX() - f10, bounds.centerY() - f10, bounds.centerX() + f10, bounds.centerY() + f10);
        float f11 = dVar.f22539e;
        float f12 = dVar.f22541g;
        float f13 = (f11 + f12) * 360.0f;
        float f14 = ((dVar.f22540f + f12) * 360.0f) - f13;
        paint.setColor(dVar.u);
        paint.setAlpha(dVar.f22552t);
        float f15 = dVar.f22542h / 2.0f;
        rectF.inset(f15, f15);
        canvas.drawCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, dVar.f22538d);
        float f16 = -f15;
        rectF.inset(f16, f16);
        canvas.drawArc(rectF, f13, f14, false, paint);
        Paint paint2 = dVar.f22537c;
        if (dVar.n) {
            Path path = dVar.f22547o;
            if (path == null) {
                Path path2 = new Path();
                dVar.f22547o = path2;
                path2.setFillType(Path.FillType.EVEN_ODD);
            } else {
                path.reset();
            }
            float min = Math.min(rectF.width(), rectF.height()) / 2.0f;
            float f17 = (dVar.f22550r * dVar.f22548p) / 2.0f;
            dVar.f22547o.moveTo(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED);
            dVar.f22547o.lineTo(dVar.f22550r * dVar.f22548p, BitmapDescriptorFactory.HUE_RED);
            Path path3 = dVar.f22547o;
            float f18 = dVar.f22550r;
            float f19 = dVar.f22548p;
            path3.lineTo((f18 * f19) / 2.0f, dVar.f22551s * f19);
            dVar.f22547o.offset((rectF.centerX() + min) - f17, (dVar.f22542h / 2.0f) + rectF.centerY());
            dVar.f22547o.close();
            paint2.setColor(dVar.u);
            paint2.setAlpha(dVar.f22552t);
            canvas.save();
            canvas.rotate(f13 + f14, rectF.centerX(), rectF.centerY());
            canvas.drawPath(dVar.f22547o, paint2);
            canvas.restore();
        }
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f22556a.f22552t;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return this.f22559d.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i10) {
        this.f22556a.f22552t = i10;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f22556a.f22536b.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        this.f22559d.cancel();
        d dVar = this.f22556a;
        float f6 = dVar.f22539e;
        dVar.f22545k = f6;
        float f10 = dVar.f22540f;
        dVar.f22546l = f10;
        dVar.m = dVar.f22541g;
        if (f10 != f6) {
            this.f22561f = true;
            this.f22559d.setDuration(666L);
            this.f22559d.start();
            return;
        }
        dVar.a(0);
        dVar.f22545k = BitmapDescriptorFactory.HUE_RED;
        dVar.f22546l = BitmapDescriptorFactory.HUE_RED;
        dVar.m = BitmapDescriptorFactory.HUE_RED;
        dVar.f22539e = BitmapDescriptorFactory.HUE_RED;
        dVar.f22540f = BitmapDescriptorFactory.HUE_RED;
        dVar.f22541g = BitmapDescriptorFactory.HUE_RED;
        this.f22559d.setDuration(1332L);
        this.f22559d.start();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        this.f22559d.cancel();
        this.f22557b = BitmapDescriptorFactory.HUE_RED;
        d dVar = this.f22556a;
        if (dVar.n) {
            dVar.n = false;
        }
        dVar.a(0);
        dVar.f22545k = BitmapDescriptorFactory.HUE_RED;
        dVar.f22546l = BitmapDescriptorFactory.HUE_RED;
        dVar.m = BitmapDescriptorFactory.HUE_RED;
        dVar.f22539e = BitmapDescriptorFactory.HUE_RED;
        dVar.f22540f = BitmapDescriptorFactory.HUE_RED;
        dVar.f22541g = BitmapDescriptorFactory.HUE_RED;
        invalidateSelf();
    }
}
