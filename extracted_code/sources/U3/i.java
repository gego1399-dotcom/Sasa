package U3;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;

/* loaded from: classes3.dex */
public final class i {

    /* renamed from: A, reason: collision with root package name */
    public int f16038A;

    /* renamed from: B, reason: collision with root package name */
    public int f16039B;

    /* renamed from: C, reason: collision with root package name */
    public int f16040C;

    /* renamed from: D, reason: collision with root package name */
    public int f16041D;

    /* renamed from: E, reason: collision with root package name */
    public StaticLayout f16042E;

    /* renamed from: F, reason: collision with root package name */
    public StaticLayout f16043F;

    /* renamed from: G, reason: collision with root package name */
    public int f16044G;

    /* renamed from: H, reason: collision with root package name */
    public int f16045H;

    /* renamed from: I, reason: collision with root package name */
    public int f16046I;

    /* renamed from: J, reason: collision with root package name */
    public Rect f16047J;

    /* renamed from: a, reason: collision with root package name */
    public final float f16048a;

    /* renamed from: b, reason: collision with root package name */
    public final float f16049b;

    /* renamed from: c, reason: collision with root package name */
    public final float f16050c;

    /* renamed from: d, reason: collision with root package name */
    public final float f16051d;

    /* renamed from: e, reason: collision with root package name */
    public final float f16052e;

    /* renamed from: f, reason: collision with root package name */
    public final TextPaint f16053f;

    /* renamed from: g, reason: collision with root package name */
    public final Paint f16054g;

    /* renamed from: h, reason: collision with root package name */
    public final Paint f16055h;

    /* renamed from: i, reason: collision with root package name */
    public CharSequence f16056i;

    /* renamed from: j, reason: collision with root package name */
    public Layout.Alignment f16057j;

    /* renamed from: k, reason: collision with root package name */
    public Bitmap f16058k;

    /* renamed from: l, reason: collision with root package name */
    public float f16059l;
    public int m;
    public int n;

    /* renamed from: o, reason: collision with root package name */
    public float f16060o;

    /* renamed from: p, reason: collision with root package name */
    public int f16061p;

    /* renamed from: q, reason: collision with root package name */
    public float f16062q;

    /* renamed from: r, reason: collision with root package name */
    public float f16063r;

    /* renamed from: s, reason: collision with root package name */
    public int f16064s;

    /* renamed from: t, reason: collision with root package name */
    public int f16065t;
    public int u;

    /* renamed from: v, reason: collision with root package name */
    public int f16066v;

    /* renamed from: w, reason: collision with root package name */
    public int f16067w;

    /* renamed from: x, reason: collision with root package name */
    public float f16068x;

    /* renamed from: y, reason: collision with root package name */
    public float f16069y;

    /* renamed from: z, reason: collision with root package name */
    public float f16070z;

    public i(Context context) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(null, new int[]{R.attr.lineSpacingExtra, R.attr.lineSpacingMultiplier}, 0, 0);
        this.f16052e = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.f16051d = obtainStyledAttributes.getFloat(1, 1.0f);
        obtainStyledAttributes.recycle();
        float round = Math.round((context.getResources().getDisplayMetrics().densityDpi * 2.0f) / 160.0f);
        this.f16048a = round;
        this.f16049b = round;
        this.f16050c = round;
        TextPaint textPaint = new TextPaint();
        this.f16053f = textPaint;
        textPaint.setAntiAlias(true);
        textPaint.setSubpixelText(true);
        Paint paint = new Paint();
        this.f16054g = paint;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        Paint paint2 = new Paint();
        this.f16055h = paint2;
        paint2.setAntiAlias(true);
        paint2.setFilterBitmap(true);
    }

    public final void a(Canvas canvas, boolean z5) {
        Canvas canvas2;
        if (!z5) {
            this.f16047J.getClass();
            this.f16058k.getClass();
            canvas.drawBitmap(this.f16058k, (Rect) null, this.f16047J, this.f16055h);
            return;
        }
        StaticLayout staticLayout = this.f16042E;
        StaticLayout staticLayout2 = this.f16043F;
        if (staticLayout == null || staticLayout2 == null) {
            return;
        }
        int save = canvas.save();
        canvas.translate(this.f16044G, this.f16045H);
        if (Color.alpha(this.u) > 0) {
            int i10 = this.u;
            Paint paint = this.f16054g;
            paint.setColor(i10);
            canvas2 = canvas;
            canvas2.drawRect(-this.f16046I, BitmapDescriptorFactory.HUE_RED, staticLayout.getWidth() + this.f16046I, staticLayout.getHeight(), paint);
        } else {
            canvas2 = canvas;
        }
        int i11 = this.f16067w;
        TextPaint textPaint = this.f16053f;
        if (i11 == 1) {
            textPaint.setStrokeJoin(Paint.Join.ROUND);
            textPaint.setStrokeWidth(this.f16048a);
            textPaint.setColor(this.f16066v);
            textPaint.setStyle(Paint.Style.FILL_AND_STROKE);
            staticLayout2.draw(canvas2);
        } else {
            float f6 = this.f16049b;
            if (i11 == 2) {
                float f10 = this.f16050c;
                textPaint.setShadowLayer(f6, f10, f10, this.f16066v);
            } else if (i11 == 3 || i11 == 4) {
                boolean z6 = i11 == 3;
                int i12 = z6 ? -1 : this.f16066v;
                int i13 = z6 ? this.f16066v : -1;
                float f11 = f6 / 2.0f;
                textPaint.setColor(this.f16064s);
                textPaint.setStyle(Paint.Style.FILL);
                float f12 = -f11;
                textPaint.setShadowLayer(f6, f12, f12, i12);
                staticLayout2.draw(canvas2);
                textPaint.setShadowLayer(f6, f11, f11, i13);
            }
        }
        textPaint.setColor(this.f16064s);
        textPaint.setStyle(Paint.Style.FILL);
        staticLayout.draw(canvas2);
        textPaint.setShadowLayer(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, 0);
        canvas2.restoreToCount(save);
    }
}
