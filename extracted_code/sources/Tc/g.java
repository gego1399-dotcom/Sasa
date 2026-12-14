package Tc;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Log;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import java.util.BitSet;
import java.util.Objects;
import x8.AbstractC5192a;

/* loaded from: classes3.dex */
public class g extends Drawable implements u {

    /* renamed from: x, reason: collision with root package name */
    public static final Paint f15742x;

    /* renamed from: a, reason: collision with root package name */
    public f f15743a;

    /* renamed from: b, reason: collision with root package name */
    public final s[] f15744b;

    /* renamed from: c, reason: collision with root package name */
    public final s[] f15745c;

    /* renamed from: d, reason: collision with root package name */
    public final BitSet f15746d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f15747e;

    /* renamed from: f, reason: collision with root package name */
    public final Matrix f15748f;

    /* renamed from: g, reason: collision with root package name */
    public final Path f15749g;

    /* renamed from: h, reason: collision with root package name */
    public final Path f15750h;

    /* renamed from: i, reason: collision with root package name */
    public final RectF f15751i;

    /* renamed from: j, reason: collision with root package name */
    public final RectF f15752j;

    /* renamed from: k, reason: collision with root package name */
    public final Region f15753k;

    /* renamed from: l, reason: collision with root package name */
    public final Region f15754l;
    public j m;
    public final Paint n;

    /* renamed from: o, reason: collision with root package name */
    public final Paint f15755o;

    /* renamed from: p, reason: collision with root package name */
    public final Sc.a f15756p;

    /* renamed from: q, reason: collision with root package name */
    public final P2.u f15757q;

    /* renamed from: r, reason: collision with root package name */
    public final l f15758r;

    /* renamed from: s, reason: collision with root package name */
    public PorterDuffColorFilter f15759s;

    /* renamed from: t, reason: collision with root package name */
    public PorterDuffColorFilter f15760t;
    public int u;

    /* renamed from: v, reason: collision with root package name */
    public final RectF f15761v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f15762w;

    static {
        Paint paint = new Paint(1);
        f15742x = paint;
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
    }

    public g() {
        this(new j());
    }

    public final void a(RectF rectF, Path path) {
        f fVar = this.f15743a;
        this.f15758r.a(fVar.f15728a, fVar.f15736i, rectF, this.f15757q, path);
        if (this.f15743a.f15735h != 1.0f) {
            Matrix matrix = this.f15748f;
            matrix.reset();
            float f6 = this.f15743a.f15735h;
            matrix.setScale(f6, f6, rectF.width() / 2.0f, rectF.height() / 2.0f);
            path.transform(matrix);
        }
        path.computeBounds(this.f15761v, true);
    }

    public final int b(int i10) {
        int i11;
        f fVar = this.f15743a;
        float f6 = fVar.m + BitmapDescriptorFactory.HUE_RED + fVar.f15739l;
        Mc.a aVar = fVar.f15729b;
        if (aVar == null || !aVar.f10244a || I1.a.d(i10, 255) != aVar.f10247d) {
            return i10;
        }
        float min = (aVar.f10248e <= BitmapDescriptorFactory.HUE_RED || f6 <= BitmapDescriptorFactory.HUE_RED) ? 0.0f : Math.min(((((float) Math.log1p(f6 / r4)) * 4.5f) + 2.0f) / 100.0f, 1.0f);
        int alpha = Color.alpha(i10);
        int I10 = AbstractC5192a.I(min, I1.a.d(i10, 255), aVar.f10245b);
        if (min > BitmapDescriptorFactory.HUE_RED && (i11 = aVar.f10246c) != 0) {
            I10 = I1.a.b(I1.a.d(i11, Mc.a.f10243f), I10);
        }
        return I1.a.d(I10, alpha);
    }

    public final void c(Canvas canvas) {
        if (this.f15746d.cardinality() > 0) {
            Log.w("g", "Compatibility shadow requested but can't be drawn for all operations in this shape.");
        }
        int i10 = this.f15743a.f15740o;
        Path path = this.f15749g;
        Sc.a aVar = this.f15756p;
        if (i10 != 0) {
            canvas.drawPath(path, aVar.f15078a);
        }
        for (int i11 = 0; i11 < 4; i11++) {
            s sVar = this.f15744b[i11];
            int i12 = this.f15743a.n;
            Matrix matrix = s.f15805b;
            sVar.a(matrix, aVar, i12, canvas);
            this.f15745c[i11].a(matrix, aVar, this.f15743a.n, canvas);
        }
        if (this.f15762w) {
            double d7 = 0;
            int sin = (int) (Math.sin(Math.toRadians(d7)) * this.f15743a.f15740o);
            int cos = (int) (Math.cos(Math.toRadians(d7)) * this.f15743a.f15740o);
            canvas.translate(-sin, -cos);
            canvas.drawPath(path, f15742x);
            canvas.translate(sin, cos);
        }
    }

    public final void d(Canvas canvas, Paint paint, Path path, j jVar, RectF rectF) {
        if (!jVar.d(rectF)) {
            canvas.drawPath(path, paint);
        } else {
            float a2 = jVar.f15769f.a(rectF) * this.f15743a.f15736i;
            canvas.drawRoundRect(rectF, a2, a2, paint);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        PorterDuffColorFilter porterDuffColorFilter = this.f15759s;
        Paint paint = this.n;
        paint.setColorFilter(porterDuffColorFilter);
        int alpha = paint.getAlpha();
        int i10 = this.f15743a.f15738k;
        paint.setAlpha(((i10 + (i10 >>> 7)) * alpha) >>> 8);
        PorterDuffColorFilter porterDuffColorFilter2 = this.f15760t;
        Paint paint2 = this.f15755o;
        paint2.setColorFilter(porterDuffColorFilter2);
        paint2.setStrokeWidth(this.f15743a.f15737j);
        int alpha2 = paint2.getAlpha();
        int i11 = this.f15743a.f15738k;
        paint2.setAlpha(((i11 + (i11 >>> 7)) * alpha2) >>> 8);
        boolean z5 = this.f15747e;
        Path path = this.f15749g;
        if (z5) {
            boolean h6 = h();
            float f6 = BitmapDescriptorFactory.HUE_RED;
            float f10 = -(h6 ? paint2.getStrokeWidth() / 2.0f : 0.0f);
            j jVar = this.f15743a.f15728a;
            Dl.c e10 = jVar.e();
            c cVar = jVar.f15768e;
            if (!(cVar instanceof h)) {
                cVar = new b(f10, cVar);
            }
            e10.f3587e = cVar;
            c cVar2 = jVar.f15769f;
            if (!(cVar2 instanceof h)) {
                cVar2 = new b(f10, cVar2);
            }
            e10.f3588f = cVar2;
            c cVar3 = jVar.f15771h;
            if (!(cVar3 instanceof h)) {
                cVar3 = new b(f10, cVar3);
            }
            e10.f3590h = cVar3;
            c cVar4 = jVar.f15770g;
            if (!(cVar4 instanceof h)) {
                cVar4 = new b(f10, cVar4);
            }
            e10.f3589g = cVar4;
            j a2 = e10.a();
            this.m = a2;
            float f11 = this.f15743a.f15736i;
            RectF f12 = f();
            RectF rectF = this.f15752j;
            rectF.set(f12);
            if (h()) {
                f6 = paint2.getStrokeWidth() / 2.0f;
            }
            rectF.inset(f6, f6);
            this.f15758r.a(a2, f11, rectF, null, this.f15750h);
            a(f(), path);
            this.f15747e = false;
        }
        f fVar = this.f15743a;
        fVar.getClass();
        if (fVar.n > 0) {
            int i12 = Build.VERSION.SDK_INT;
            if (!this.f15743a.f15728a.d(f()) && !path.isConvex() && i12 < 29) {
                canvas.save();
                double d7 = 0;
                canvas.translate((int) (Math.sin(Math.toRadians(d7)) * this.f15743a.f15740o), (int) (Math.cos(Math.toRadians(d7)) * this.f15743a.f15740o));
                if (this.f15762w) {
                    RectF rectF2 = this.f15761v;
                    int width = (int) (rectF2.width() - getBounds().width());
                    int height = (int) (rectF2.height() - getBounds().height());
                    if (width < 0 || height < 0) {
                        throw new IllegalStateException("Invalid shadow bounds. Check that the treatments result in a valid path.");
                    }
                    Bitmap createBitmap = Bitmap.createBitmap(j0.f.c(this.f15743a.n, 2, (int) rectF2.width(), width), j0.f.c(this.f15743a.n, 2, (int) rectF2.height(), height), Bitmap.Config.ARGB_8888);
                    Canvas canvas2 = new Canvas(createBitmap);
                    float f13 = (getBounds().left - this.f15743a.n) - width;
                    float f14 = (getBounds().top - this.f15743a.n) - height;
                    canvas2.translate(-f13, -f14);
                    c(canvas2);
                    canvas.drawBitmap(createBitmap, f13, f14, (Paint) null);
                    createBitmap.recycle();
                    canvas.restore();
                } else {
                    c(canvas);
                    canvas.restore();
                }
            }
        }
        f fVar2 = this.f15743a;
        Paint.Style style = fVar2.f15741p;
        if (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.FILL) {
            d(canvas, paint, path, fVar2.f15728a, f());
        }
        if (h()) {
            e(canvas);
        }
        paint.setAlpha(alpha);
        paint2.setAlpha(alpha2);
    }

    public void e(Canvas canvas) {
        j jVar = this.m;
        RectF f6 = f();
        RectF rectF = this.f15752j;
        rectF.set(f6);
        boolean h6 = h();
        Paint paint = this.f15755o;
        float strokeWidth = h6 ? paint.getStrokeWidth() / 2.0f : BitmapDescriptorFactory.HUE_RED;
        rectF.inset(strokeWidth, strokeWidth);
        d(canvas, paint, this.f15750h, jVar, rectF);
    }

    public final RectF f() {
        Rect bounds = getBounds();
        RectF rectF = this.f15751i;
        rectF.set(bounds);
        return rectF;
    }

    public final float g() {
        return this.f15743a.f15728a.f15768e.a(f());
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f15743a.f15738k;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        return this.f15743a;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        this.f15743a.getClass();
        if (this.f15743a.f15728a.d(f())) {
            outline.setRoundRect(getBounds(), g() * this.f15743a.f15736i);
            return;
        }
        RectF f6 = f();
        Path path = this.f15749g;
        a(f6, path);
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 30) {
            Lc.b.a(outline, path);
            return;
        }
        if (i10 >= 29) {
            try {
                Lc.a.a(outline, path);
            } catch (IllegalArgumentException unused) {
            }
        } else if (path.isConvex()) {
            Lc.a.a(outline, path);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        Rect rect2 = this.f15743a.f15734g;
        if (rect2 == null) {
            return super.getPadding(rect);
        }
        rect.set(rect2);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final Region getTransparentRegion() {
        Rect bounds = getBounds();
        Region region = this.f15753k;
        region.set(bounds);
        RectF f6 = f();
        Path path = this.f15749g;
        a(f6, path);
        Region region2 = this.f15754l;
        region2.setPath(path, region);
        region.op(region2, Region.Op.DIFFERENCE);
        return region;
    }

    public final boolean h() {
        Paint.Style style = this.f15743a.f15741p;
        return (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.STROKE) && this.f15755o.getStrokeWidth() > BitmapDescriptorFactory.HUE_RED;
    }

    public final void i(Context context) {
        this.f15743a.f15729b = new Mc.a(context);
        p();
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        this.f15747e = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        if (super.isStateful()) {
            return true;
        }
        ColorStateList colorStateList = this.f15743a.f15732e;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        this.f15743a.getClass();
        ColorStateList colorStateList2 = this.f15743a.f15731d;
        if (colorStateList2 != null && colorStateList2.isStateful()) {
            return true;
        }
        ColorStateList colorStateList3 = this.f15743a.f15730c;
        return colorStateList3 != null && colorStateList3.isStateful();
    }

    public final void j(float f6) {
        f fVar = this.f15743a;
        if (fVar.m != f6) {
            fVar.m = f6;
            p();
        }
    }

    public final void k(ColorStateList colorStateList) {
        f fVar = this.f15743a;
        if (fVar.f15730c != colorStateList) {
            fVar.f15730c = colorStateList;
            onStateChange(getState());
        }
    }

    public final void l(float f6) {
        f fVar = this.f15743a;
        if (fVar.f15736i != f6) {
            fVar.f15736i = f6;
            this.f15747e = true;
            invalidateSelf();
        }
    }

    public final void m() {
        this.f15756p.a(-12303292);
        this.f15743a.getClass();
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        this.f15743a = new f(this.f15743a);
        return this;
    }

    public final boolean n(int[] iArr) {
        boolean z5;
        Paint paint;
        int color;
        int colorForState;
        Paint paint2;
        int color2;
        int colorForState2;
        if (this.f15743a.f15730c == null || color2 == (colorForState2 = this.f15743a.f15730c.getColorForState(iArr, (color2 = (paint2 = this.n).getColor())))) {
            z5 = false;
        } else {
            paint2.setColor(colorForState2);
            z5 = true;
        }
        if (this.f15743a.f15731d == null || color == (colorForState = this.f15743a.f15731d.getColorForState(iArr, (color = (paint = this.f15755o).getColor())))) {
            return z5;
        }
        paint.setColor(colorForState);
        return true;
    }

    public final boolean o() {
        PorterDuffColorFilter porterDuffColorFilter;
        PorterDuffColorFilter porterDuffColorFilter2 = this.f15759s;
        PorterDuffColorFilter porterDuffColorFilter3 = this.f15760t;
        f fVar = this.f15743a;
        ColorStateList colorStateList = fVar.f15732e;
        PorterDuff.Mode mode = fVar.f15733f;
        if (colorStateList == null || mode == null) {
            int color = this.n.getColor();
            int b7 = b(color);
            this.u = b7;
            porterDuffColorFilter = b7 != color ? new PorterDuffColorFilter(b7, PorterDuff.Mode.SRC_IN) : null;
        } else {
            int b8 = b(colorStateList.getColorForState(getState(), 0));
            this.u = b8;
            porterDuffColorFilter = new PorterDuffColorFilter(b8, mode);
        }
        this.f15759s = porterDuffColorFilter;
        this.f15743a.getClass();
        this.f15760t = null;
        this.f15743a.getClass();
        return (Objects.equals(porterDuffColorFilter2, this.f15759s) && Objects.equals(porterDuffColorFilter3, this.f15760t)) ? false : true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        this.f15747e = true;
        super.onBoundsChange(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        boolean z5 = n(iArr) || o();
        if (z5) {
            invalidateSelf();
        }
        return z5;
    }

    public final void p() {
        f fVar = this.f15743a;
        float f6 = fVar.m + BitmapDescriptorFactory.HUE_RED;
        fVar.n = (int) Math.ceil(0.75f * f6);
        this.f15743a.f15740o = (int) Math.ceil(f6 * 0.25f);
        o();
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        f fVar = this.f15743a;
        if (fVar.f15738k != i10) {
            fVar.f15738k = i10;
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f15743a.getClass();
        super.invalidateSelf();
    }

    @Override // Tc.u
    public final void setShapeAppearanceModel(j jVar) {
        this.f15743a.f15728a = jVar;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i10) {
        setTintList(ColorStateList.valueOf(i10));
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f15743a.f15732e = colorStateList;
        o();
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        f fVar = this.f15743a;
        if (fVar.f15733f != mode) {
            fVar.f15733f = mode;
            o();
            super.invalidateSelf();
        }
    }

    public g(Context context, AttributeSet attributeSet, int i10, int i11) {
        this(j.b(context, attributeSet, i10, i11).a());
    }

    public g(j jVar) {
        this(new f(jVar));
    }

    public g(f fVar) {
        l lVar;
        this.f15744b = new s[4];
        this.f15745c = new s[4];
        this.f15746d = new BitSet(8);
        this.f15748f = new Matrix();
        this.f15749g = new Path();
        this.f15750h = new Path();
        this.f15751i = new RectF();
        this.f15752j = new RectF();
        this.f15753k = new Region();
        this.f15754l = new Region();
        Paint paint = new Paint(1);
        this.n = paint;
        Paint paint2 = new Paint(1);
        this.f15755o = paint2;
        this.f15756p = new Sc.a();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            lVar = k.f15776a;
        } else {
            lVar = new l();
        }
        this.f15758r = lVar;
        this.f15761v = new RectF();
        this.f15762w = true;
        this.f15743a = fVar;
        paint2.setStyle(Paint.Style.STROKE);
        paint.setStyle(Paint.Style.FILL);
        o();
        n(getState());
        this.f15757q = new P2.u(16, this);
    }
}
