package com.shakebugs.shake.internal.view;

import A.AbstractC0032a;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import com.shakebugs.shake.R;
import com.shakebugs.shake.internal.d3;
import com.shakebugs.shake.internal.d4;
import com.shakebugs.shake.internal.view.CanvasElement;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes4.dex */
public class InkView extends View {

    /* renamed from: a, reason: collision with root package name */
    int f41309a;

    /* renamed from: b, reason: collision with root package name */
    float f41310b;

    /* renamed from: c, reason: collision with root package name */
    float f41311c;

    /* renamed from: d, reason: collision with root package name */
    float f41312d;

    /* renamed from: e, reason: collision with root package name */
    float f41313e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f41314f;

    /* renamed from: g, reason: collision with root package name */
    final ArrayList f41315g;

    /* renamed from: h, reason: collision with root package name */
    final ArrayList f41316h;

    /* renamed from: i, reason: collision with root package name */
    final ArrayList f41317i;

    /* renamed from: j, reason: collision with root package name */
    float f41318j;

    /* renamed from: k, reason: collision with root package name */
    Bitmap f41319k;

    /* renamed from: l, reason: collision with root package name */
    Canvas f41320l;
    Paint m;
    RectF n;

    /* renamed from: o, reason: collision with root package name */
    final ArrayList f41321o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f41322p;

    public InkView(Context context) {
        this(context, 3);
    }

    private void b() {
        Iterator it = this.f41317i.iterator();
        while (it.hasNext()) {
            CanvasElement canvasElement = (CanvasElement) it.next();
            CanvasElement.Type type = canvasElement.f41298a;
            if (type == CanvasElement.Type.DRAW_CIRCLE) {
                float width = this.f41319k.getWidth() / canvasElement.f41304g;
                Paint paint = new Paint(canvasElement.f41307j);
                paint.setColor(canvasElement.f41306i);
                paint.setStrokeWidth(paint.getStrokeWidth() * width);
                this.f41320l.drawCircle(canvasElement.f41299b * width, canvasElement.f41300c * width, canvasElement.f41303f * width, paint);
            } else if (type == CanvasElement.Type.DRAW_LINE) {
                float width2 = this.f41319k.getWidth() / canvasElement.f41304g;
                Paint paint2 = new Paint(canvasElement.f41307j);
                paint2.setColor(canvasElement.f41306i);
                paint2.setStrokeWidth(paint2.getStrokeWidth() * width2);
                this.f41320l.drawLine(canvasElement.f41299b * width2, canvasElement.f41300c * width2, canvasElement.f41301d * width2, canvasElement.f41302e * width2, paint2);
            }
        }
    }

    private void c(int i10) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(this.f41313e);
        setBackground(gradientDrawable);
        setClipToOutline(true);
        setFlags(i10);
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.f41318j = (displayMetrics.xdpi + displayMetrics.ydpi) / 2.0f;
        Paint paint = new Paint();
        this.m = paint;
        paint.setStrokeCap(Paint.Cap.ROUND);
        this.m.setAntiAlias(true);
        setColor(-16777216);
        setMaxStrokeWidth(5.0f);
        setMinStrokeWidth(1.5f);
        setSmoothingRatio(0.75f);
        this.n = new RectF();
        this.f41314f = true;
        this.f41322p = true;
    }

    public void a() {
        Bitmap bitmap = this.f41319k;
        if (bitmap != null) {
            bitmap.recycle();
        }
        if (getWidth() > 0 && getHeight() > 0) {
            this.f41319k = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
            this.f41320l = new Canvas(this.f41319k);
        }
        Iterator it = this.f41321o.iterator();
        if (it.hasNext()) {
            d3.a(it.next());
            throw null;
        }
        this.f41317i.clear();
        invalidate();
        this.f41322p = true;
    }

    public Bitmap getBitmap() {
        return a(0);
    }

    public float getBorderRadius() {
        return this.f41313e;
    }

    public int getColor() {
        return this.m.getColor();
    }

    public float getDensity() {
        return this.f41318j;
    }

    public ArrayList<CanvasElement> getDrawings() {
        return this.f41317i;
    }

    public float getSmoothingRatio() {
        return this.f41312d;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (getWidth() <= 0 || getHeight() <= 0) {
            super.onDraw(canvas);
            return;
        }
        if (this.f41319k == null) {
            this.f41319k = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
            this.f41320l = new Canvas(this.f41319k);
            b();
        }
        canvas.drawBitmap(this.f41319k, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, (Paint) null);
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        if (i10 == 0 || i11 == 0) {
            return;
        }
        super.onSizeChanged(i10, i11, i12, i13);
        this.f41319k = null;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.f41314f) {
            return false;
        }
        if (this.f41320l == null) {
            return true;
        }
        int action = motionEvent.getAction();
        this.f41322p = false;
        if (action == 0) {
            d4.a("Drawing...");
            a(a(motionEvent.getX(), motionEvent.getY(), motionEvent.getEventTime()));
            Iterator it = this.f41321o.iterator();
            if (it.hasNext()) {
                d3.a(it.next());
                throw null;
            }
        } else if (action == 2) {
            c cVar = (c) j0.f.d(1, this.f41315g);
            float x10 = motionEvent.getX();
            float y6 = motionEvent.getY();
            if (cVar.f41337a != x10 || cVar.f41338b != y6) {
                a(a(motionEvent.getX(), motionEvent.getY(), motionEvent.getEventTime()));
            }
        }
        if (action == 1) {
            if (this.f41315g.size() == 1) {
                b((c) this.f41315g.get(0));
            } else if (this.f41315g.size() == 2) {
                ((c) this.f41315g.get(1)).b((c) this.f41315g.get(0), null);
                a((c) this.f41315g.get(0), (c) this.f41315g.get(1));
            }
            this.f41316h.addAll(this.f41315g);
            this.f41315g.clear();
        }
        return true;
    }

    public void setBorderRadius(float f6) {
        this.f41313e = f6;
    }

    public void setColor(int i10) {
        this.m.setColor(i10);
    }

    public void setDrawingEnabled(boolean z5) {
        this.f41314f = z5;
    }

    public void setDrawings(ArrayList<CanvasElement> arrayList) {
        this.f41317i.clear();
        this.f41317i.addAll(arrayList);
        invalidate();
    }

    public void setFlags(int i10) {
        this.f41309a = i10;
    }

    public void setMaxStrokeWidth(float f6) {
        this.f41310b = TypedValue.applyDimension(1, f6, getResources().getDisplayMetrics());
    }

    public void setMinStrokeWidth(float f6) {
        this.f41311c = TypedValue.applyDimension(1, f6, getResources().getDisplayMetrics());
    }

    public void setSmoothingRatio(float f6) {
        this.f41312d = Math.max(Math.min(f6, 1.0f), BitmapDescriptorFactory.HUE_RED);
    }

    public InkView(Context context, int i10) {
        super(context);
        this.f41315g = new ArrayList();
        this.f41316h = new ArrayList();
        this.f41317i = new ArrayList();
        this.f41321o = new ArrayList();
        c(i10);
    }

    public InkView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public InkView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f41315g = new ArrayList();
        this.f41316h = new ArrayList();
        this.f41317i = new ArrayList();
        this.f41321o = new ArrayList();
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.shake_sdk_InkView, i10, 0);
        int i11 = obtainStyledAttributes.getInt(R.styleable.shake_sdk_InkView_shake_sdk_inkFlags, 3);
        obtainStyledAttributes.recycle();
        c(i11);
    }

    public Bitmap a(int i10) {
        Bitmap createBitmap = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        if (i10 != 0) {
            canvas.drawColor(i10);
        }
        canvas.drawBitmap(this.f41319k, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, (Paint) null);
        return createBitmap;
    }

    public boolean b(int i10) {
        return (i10 & this.f41309a) > 0;
    }

    public void b(c cVar) {
        this.m.setStyle(Paint.Style.FILL);
        this.f41320l.drawCircle(cVar.f41337a, cVar.f41338b, this.m.getStrokeWidth() / 2.0f, this.m);
        this.f41317i.add(new CanvasElement(cVar.f41337a, cVar.f41338b, this.m.getStrokeWidth() / 2.0f, this.m, this.f41319k.getWidth(), this.f41319k.getHeight(), getColor()));
        invalidate();
    }

    public void a(c cVar) {
        this.f41315g.add(cVar);
        int size = this.f41315g.size();
        if (size == 1) {
            int size2 = this.f41316h.size();
            float c2 = size2 > 0 ? ((c) this.f41316h.get(size2 - 1)).c(cVar) / 2.0f : BitmapDescriptorFactory.HUE_RED;
            cVar.f41343g = c2;
            this.m.setStrokeWidth(a(c2));
            return;
        }
        if (size == 2) {
            c cVar2 = (c) this.f41315g.get(0);
            float c4 = cVar2.c(cVar);
            cVar.f41343g = c4;
            cVar2.f41343g = (c4 / 2.0f) + cVar2.f41343g;
            cVar2.b(null, cVar);
            this.m.setStrokeWidth(a(cVar2.f41343g));
            return;
        }
        if (size == 3) {
            c cVar3 = (c) this.f41315g.get(0);
            c cVar4 = (c) this.f41315g.get(1);
            cVar4.b(cVar3, cVar);
            cVar.f41343g = cVar4.c(cVar);
            a(cVar3, cVar4);
            this.f41316h.add((c) this.f41315g.remove(0));
        }
    }

    public c a(float f6, float f10, long j10) {
        if (this.f41316h.size() == 0) {
            return new c(this, f6, f10, j10);
        }
        c cVar = (c) this.f41316h.remove(0);
        cVar.f41337a = f6;
        cVar.f41338b = f10;
        cVar.f41344h = j10;
        cVar.f41343g = BitmapDescriptorFactory.HUE_RED;
        cVar.f41339c = f6;
        cVar.f41340d = f10;
        cVar.f41341e = f6;
        cVar.f41342f = f10;
        return cVar;
    }

    public float a(float f6) {
        if (b(2)) {
            float f10 = this.f41310b;
            return f10 - (Math.min(f6 / 7.0f, 1.0f) * (f10 - this.f41311c));
        }
        return this.f41310b;
    }

    public void a(c cVar, c cVar2) {
        float f6;
        this.n.left = Math.min(cVar.f41337a, cVar2.f41337a);
        this.n.right = Math.max(cVar.f41337a, cVar2.f41337a);
        this.n.top = Math.min(cVar.f41338b, cVar2.f41338b);
        this.n.bottom = Math.max(cVar.f41338b, cVar2.f41338b);
        this.m.setStyle(Paint.Style.STROKE);
        float min = Math.min(((Math.abs((cVar2.f41343g - cVar.f41343g) / (cVar2.f41344h - cVar.f41344h)) * 0.1f) / 3.0f) + 0.22f, 1.0f);
        float a2 = a(cVar2.f41343g);
        float strokeWidth = this.m.getStrokeWidth();
        float a10 = AbstractC0032a.a(1.0f, min, strokeWidth, a2 * min);
        float f10 = a10 - strokeWidth;
        if (b(1)) {
            int sqrt = (int) (Math.sqrt(Math.pow(cVar2.f41338b - cVar.f41338b, 2.0d) + Math.pow(cVar2.f41337a - cVar.f41337a, 2.0d)) / 5.0d);
            float f11 = 1.0f / (sqrt + 1);
            float f12 = f11 * f11;
            float f13 = f12 * f11;
            float f14 = f11 * 3.0f;
            float f15 = f12 * 3.0f;
            float f16 = f12 * 6.0f;
            float f17 = 6.0f * f13;
            float f18 = cVar.f41337a;
            float f19 = cVar.f41341e;
            float f20 = cVar2.f41339c;
            float f21 = (f18 - (f19 * 2.0f)) + f20;
            f6 = 2.0f;
            float f22 = cVar.f41338b;
            float f23 = cVar.f41342f;
            float f24 = f22 - (f23 * 2.0f);
            float f25 = cVar2.f41340d;
            float f26 = f24 + f25;
            float f27 = (((f19 - f20) * 3.0f) - f18) + cVar2.f41337a;
            float f28 = (((f23 - f25) * 3.0f) - f22) + cVar2.f41338b;
            float f29 = (f27 * f13) + (f21 * f15) + ((f19 - f18) * f14);
            float f30 = (f13 * f28) + (f15 * f26) + ((f23 - f22) * f14);
            float f31 = f27 * f17;
            float f32 = (f21 * f16) + f31;
            float f33 = f28 * f17;
            float f34 = (f26 * f16) + f33;
            int i10 = 0;
            float f35 = f18;
            float f36 = f29;
            float f37 = f32;
            float f38 = f34;
            float f39 = f30;
            float f40 = f22;
            while (true) {
                int i11 = i10 + 1;
                if (i10 >= sqrt) {
                    break;
                }
                float f41 = f35 + f36;
                float f42 = f40 + f39;
                this.m.setStrokeWidth(((i11 * f10) / sqrt) + strokeWidth);
                this.f41320l.drawLine(f35, f40, f41, f42, this.m);
                float f43 = f33;
                this.f41317i.add(new CanvasElement(f35, f40, f41, f42, this.m, this.f41319k.getWidth(), this.f41319k.getHeight(), getColor()));
                f36 += f37;
                f39 += f38;
                f37 += f31;
                f38 += f43;
                RectF rectF = this.n;
                rectF.left = Math.min(rectF.left, f41);
                RectF rectF2 = this.n;
                rectF2.right = Math.max(rectF2.right, f41);
                RectF rectF3 = this.n;
                rectF3.top = Math.min(rectF3.top, f42);
                RectF rectF4 = this.n;
                rectF4.bottom = Math.max(rectF4.bottom, f42);
                i10 = i11;
                f35 = f41;
                f40 = f42;
                f33 = f43;
            }
            this.m.setStrokeWidth(a10);
            this.f41320l.drawLine(f35, f40, cVar2.f41337a, cVar2.f41338b, this.m);
            this.f41317i.add(new CanvasElement(f35, f40, cVar2.f41337a, cVar2.f41338b, this.m, this.f41319k.getWidth(), this.f41319k.getHeight(), getColor()));
        } else {
            f6 = 2.0f;
            this.f41320l.drawLine(cVar.f41337a, cVar.f41338b, cVar2.f41337a, cVar2.f41338b, this.m);
            this.m.setStrokeWidth(a10);
            this.f41317i.add(new CanvasElement(cVar.f41337a, cVar.f41338b, cVar2.f41337a, cVar2.f41338b, this.m, this.f41319k.getWidth(), this.f41319k.getHeight(), getColor()));
        }
        RectF rectF5 = this.n;
        float f44 = rectF5.left;
        float f45 = this.f41310b / f6;
        invalidate((int) (f44 - f45), (int) (rectF5.top - f45), (int) (rectF5.right + f45), (int) (rectF5.bottom + f45));
    }
}
