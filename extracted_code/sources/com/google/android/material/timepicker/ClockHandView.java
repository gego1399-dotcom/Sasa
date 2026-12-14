package com.google.android.material.timepicker;

import R1.W;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import com.talabat.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import yc.AbstractC5339a;
import zc.AbstractC5415a;

/* loaded from: classes3.dex */
class ClockHandView extends View {

    /* renamed from: a, reason: collision with root package name */
    public final ValueAnimator f31478a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f31479b;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f31480c;

    /* renamed from: d, reason: collision with root package name */
    public final int f31481d;

    /* renamed from: e, reason: collision with root package name */
    public final float f31482e;

    /* renamed from: f, reason: collision with root package name */
    public final Paint f31483f;

    /* renamed from: g, reason: collision with root package name */
    public final RectF f31484g;

    /* renamed from: h, reason: collision with root package name */
    public final int f31485h;

    /* renamed from: i, reason: collision with root package name */
    public float f31486i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f31487j;

    /* renamed from: k, reason: collision with root package name */
    public double f31488k;

    /* renamed from: l, reason: collision with root package name */
    public int f31489l;
    public int m;

    public ClockHandView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.materialClockStyle);
        this.f31478a = new ValueAnimator();
        this.f31480c = new ArrayList();
        Paint paint = new Paint();
        this.f31483f = paint;
        this.f31484g = new RectF();
        this.m = 1;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC5339a.f58501h, R.attr.materialClockStyle, R.style.Widget_MaterialComponents_TimePicker_Clock);
        Ol.d.L(context, R.attr.motionDurationLong2, 200);
        Ol.d.M(context, R.attr.motionEasingEmphasizedInterpolator, AbstractC5415a.f59144b);
        this.f31489l = obtainStyledAttributes.getDimensionPixelSize(1, 0);
        this.f31481d = obtainStyledAttributes.getDimensionPixelSize(2, 0);
        this.f31485h = getResources().getDimensionPixelSize(R.dimen.material_clock_hand_stroke_width);
        this.f31482e = r4.getDimensionPixelSize(R.dimen.material_clock_hand_center_dot_radius);
        int color = obtainStyledAttributes.getColor(0, 0);
        paint.setAntiAlias(true);
        paint.setColor(color);
        b(BitmapDescriptorFactory.HUE_RED);
        ViewConfiguration.get(context).getScaledTouchSlop();
        WeakHashMap weakHashMap = W.f13115a;
        setImportantForAccessibility(2);
        obtainStyledAttributes.recycle();
    }

    public final int a(int i10) {
        return i10 == 2 ? Math.round(this.f31489l * 0.66f) : this.f31489l;
    }

    public final void b(float f6) {
        ValueAnimator valueAnimator = this.f31478a;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float f10 = f6 % 360.0f;
        this.f31486i = f10;
        this.f31488k = Math.toRadians(f10 - 90.0f);
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        float a2 = a(this.m);
        float cos = (((float) Math.cos(this.f31488k)) * a2) + width;
        float sin = (a2 * ((float) Math.sin(this.f31488k))) + height;
        float f11 = this.f31481d;
        this.f31484g.set(cos - f11, sin - f11, cos + f11, sin + f11);
        Iterator it = this.f31480c.iterator();
        while (it.hasNext()) {
            ClockFaceView clockFaceView = (ClockFaceView) ((d) it.next());
            if (Math.abs(clockFaceView.f31469F - f10) > 0.001f) {
                clockFaceView.f31469F = f10;
                clockFaceView.f();
            }
        }
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        float f6 = width;
        float a2 = a(this.m);
        float cos = (((float) Math.cos(this.f31488k)) * a2) + f6;
        float f10 = height;
        float sin = (a2 * ((float) Math.sin(this.f31488k))) + f10;
        Paint paint = this.f31483f;
        paint.setStrokeWidth(BitmapDescriptorFactory.HUE_RED);
        canvas.drawCircle(cos, sin, this.f31481d, paint);
        double sin2 = Math.sin(this.f31488k);
        paint.setStrokeWidth(this.f31485h);
        canvas.drawLine(f6, f10, width + ((int) (Math.cos(this.f31488k) * r2)), height + ((int) (r2 * sin2)), paint);
        canvas.drawCircle(f6, f10, this.f31482e, paint);
    }

    @Override // android.view.View
    public final void onLayout(boolean z5, int i10, int i11, int i12, int i13) {
        super.onLayout(z5, i10, i11, i12, i13);
        if (this.f31478a.isRunning()) {
            return;
        }
        b(this.f31486i);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z5;
        boolean z6;
        int actionMasked = motionEvent.getActionMasked();
        float x10 = motionEvent.getX();
        float y6 = motionEvent.getY();
        boolean z10 = false;
        if (actionMasked == 0) {
            this.f31487j = false;
            z5 = true;
            z6 = false;
        } else if (actionMasked == 1 || actionMasked == 2) {
            z6 = this.f31487j;
            if (this.f31479b) {
                this.m = ((float) Math.hypot((double) (x10 - ((float) (getWidth() / 2))), (double) (y6 - ((float) (getHeight() / 2))))) <= ((float) a(2)) + TypedValue.applyDimension(1, (float) 12, getContext().getResources().getDisplayMetrics()) ? 2 : 1;
            }
            z5 = false;
        } else {
            z6 = false;
            z5 = false;
        }
        boolean z11 = this.f31487j;
        int degrees = (int) Math.toDegrees(Math.atan2(y6 - (getHeight() / 2), x10 - (getWidth() / 2)));
        int i10 = degrees + 90;
        if (i10 < 0) {
            i10 = degrees + 450;
        }
        float f6 = i10;
        boolean z12 = this.f31486i != f6;
        if (!z5 || !z12) {
            if (z12 || z6) {
                b(f6);
            }
            this.f31487j = z11 | z10;
            return true;
        }
        z10 = true;
        this.f31487j = z11 | z10;
        return true;
    }
}
