package z4;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import java.util.ArrayList;
import y.C5263f;

/* loaded from: classes3.dex */
public final class l {

    /* renamed from: p, reason: collision with root package name */
    public static final Matrix f59026p = new Matrix();

    /* renamed from: a, reason: collision with root package name */
    public final Path f59027a;

    /* renamed from: b, reason: collision with root package name */
    public final Path f59028b;

    /* renamed from: c, reason: collision with root package name */
    public final Matrix f59029c;

    /* renamed from: d, reason: collision with root package name */
    public Paint f59030d;

    /* renamed from: e, reason: collision with root package name */
    public Paint f59031e;

    /* renamed from: f, reason: collision with root package name */
    public PathMeasure f59032f;

    /* renamed from: g, reason: collision with root package name */
    public final i f59033g;

    /* renamed from: h, reason: collision with root package name */
    public float f59034h;

    /* renamed from: i, reason: collision with root package name */
    public float f59035i;

    /* renamed from: j, reason: collision with root package name */
    public float f59036j;

    /* renamed from: k, reason: collision with root package name */
    public float f59037k;

    /* renamed from: l, reason: collision with root package name */
    public int f59038l;
    public String m;
    public Boolean n;

    /* renamed from: o, reason: collision with root package name */
    public final C5263f f59039o;

    public l() {
        this.f59029c = new Matrix();
        this.f59034h = BitmapDescriptorFactory.HUE_RED;
        this.f59035i = BitmapDescriptorFactory.HUE_RED;
        this.f59036j = BitmapDescriptorFactory.HUE_RED;
        this.f59037k = BitmapDescriptorFactory.HUE_RED;
        this.f59038l = 255;
        this.m = null;
        this.n = null;
        this.f59039o = new C5263f(0);
        this.f59033g = new i();
        this.f59027a = new Path();
        this.f59028b = new Path();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(i iVar, Matrix matrix, Canvas canvas, int i10, int i11) {
        int i12;
        float f6;
        int i13;
        float f10;
        Matrix matrix2 = iVar.f59012a;
        ArrayList arrayList = iVar.f59013b;
        matrix2.set(matrix);
        Matrix matrix3 = iVar.f59012a;
        matrix3.preConcat(iVar.f59021j);
        canvas.save();
        char c2 = 0;
        int i14 = 0;
        while (i14 < arrayList.size()) {
            j jVar = (j) arrayList.get(i14);
            if (jVar instanceof i) {
                a((i) jVar, matrix3, canvas, i10, i11);
            } else if (jVar instanceof k) {
                k kVar = (k) jVar;
                float f11 = i10 / this.f59036j;
                float f12 = i11 / this.f59037k;
                float min = Math.min(f11, f12);
                Matrix matrix4 = this.f59029c;
                matrix4.set(matrix3);
                matrix4.postScale(f11, f12);
                float[] fArr = {BitmapDescriptorFactory.HUE_RED, 1.0f, 1.0f, BitmapDescriptorFactory.HUE_RED};
                matrix3.mapVectors(fArr);
                float hypot = (float) Math.hypot(fArr[c2], fArr[1]);
                boolean z5 = c2;
                i12 = i14;
                float hypot2 = (float) Math.hypot(fArr[2], fArr[3]);
                float f13 = (fArr[z5 ? 1 : 0] * fArr[3]) - (fArr[1] * fArr[2]);
                float max = Math.max(hypot, hypot2);
                float abs = max > BitmapDescriptorFactory.HUE_RED ? Math.abs(f13) / max : 0.0f;
                if (abs != BitmapDescriptorFactory.HUE_RED) {
                    Path path = this.f59027a;
                    path.reset();
                    I1.c[] cVarArr = kVar.f59023a;
                    if (cVarArr != null) {
                        I1.c.b(cVarArr, path);
                    }
                    Path path2 = this.f59028b;
                    path2.reset();
                    if (kVar instanceof g) {
                        path2.setFillType(kVar.f59025c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                        path2.addPath(path, matrix4);
                        canvas.clipPath(path2);
                    } else {
                        h hVar = (h) kVar;
                        float f14 = hVar.f59008i;
                        if (f14 != BitmapDescriptorFactory.HUE_RED || hVar.f59009j != 1.0f) {
                            float f15 = hVar.f59010k;
                            float f16 = (f14 + f15) % 1.0f;
                            float f17 = (hVar.f59009j + f15) % 1.0f;
                            if (this.f59032f == null) {
                                this.f59032f = new PathMeasure();
                            }
                            this.f59032f.setPath(path, z5);
                            float length = this.f59032f.getLength();
                            float f18 = f16 * length;
                            float f19 = f17 * length;
                            path.reset();
                            if (f18 > f19) {
                                this.f59032f.getSegment(f18, length, path, true);
                                PathMeasure pathMeasure = this.f59032f;
                                f6 = BitmapDescriptorFactory.HUE_RED;
                                pathMeasure.getSegment(BitmapDescriptorFactory.HUE_RED, f19, path, true);
                            } else {
                                f6 = 0.0f;
                                this.f59032f.getSegment(f18, f19, path, true);
                            }
                            path.rLineTo(f6, f6);
                        }
                        path2.addPath(path, matrix4);
                        E6.m mVar = hVar.f59005f;
                        if (((Shader) mVar.f4071b) == null && mVar.f4070a == 0) {
                            f10 = 255.0f;
                            i13 = 16777215;
                        } else {
                            if (this.f59031e == null) {
                                i13 = 16777215;
                                Paint paint = new Paint(1);
                                this.f59031e = paint;
                                paint.setStyle(Paint.Style.FILL);
                            } else {
                                i13 = 16777215;
                            }
                            Paint paint2 = this.f59031e;
                            Shader shader = (Shader) mVar.f4071b;
                            if (shader != null) {
                                shader.setLocalMatrix(matrix4);
                                paint2.setShader(shader);
                                paint2.setAlpha(Math.round(hVar.f59007h * 255.0f));
                                f10 = 255.0f;
                            } else {
                                paint2.setShader(null);
                                paint2.setAlpha(255);
                                int i15 = mVar.f4070a;
                                float f20 = hVar.f59007h;
                                PorterDuff.Mode mode = o.f59053j;
                                f10 = 255.0f;
                                paint2.setColor((i15 & i13) | (((int) (Color.alpha(i15) * f20)) << 24));
                            }
                            paint2.setColorFilter(null);
                            path2.setFillType(hVar.f59025c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                            canvas.drawPath(path2, paint2);
                        }
                        E6.m mVar2 = hVar.f59003d;
                        if (((Shader) mVar2.f4071b) != null || mVar2.f4070a != 0) {
                            if (this.f59030d == null) {
                                Paint paint3 = new Paint(1);
                                this.f59030d = paint3;
                                paint3.setStyle(Paint.Style.STROKE);
                            }
                            Paint paint4 = this.f59030d;
                            Paint.Join join = hVar.m;
                            if (join != null) {
                                paint4.setStrokeJoin(join);
                            }
                            Paint.Cap cap = hVar.f59011l;
                            if (cap != null) {
                                paint4.setStrokeCap(cap);
                            }
                            paint4.setStrokeMiter(hVar.n);
                            Shader shader2 = (Shader) mVar2.f4071b;
                            if (shader2 != null) {
                                shader2.setLocalMatrix(matrix4);
                                paint4.setShader(shader2);
                                paint4.setAlpha(Math.round(hVar.f59006g * f10));
                            } else {
                                paint4.setShader(null);
                                paint4.setAlpha(255);
                                int i16 = mVar2.f4070a;
                                float f21 = hVar.f59006g;
                                PorterDuff.Mode mode2 = o.f59053j;
                                paint4.setColor((i16 & i13) | (((int) (Color.alpha(i16) * f21)) << 24));
                            }
                            paint4.setColorFilter(null);
                            paint4.setStrokeWidth(hVar.f59004e * min * abs);
                            canvas.drawPath(path2, paint4);
                        }
                    }
                }
                i14 = i12 + 1;
                c2 = 0;
            }
            i12 = i14;
            i14 = i12 + 1;
            c2 = 0;
        }
        canvas.restore();
    }

    public float getAlpha() {
        return getRootAlpha() / 255.0f;
    }

    public int getRootAlpha() {
        return this.f59038l;
    }

    public void setAlpha(float f6) {
        setRootAlpha((int) (f6 * 255.0f));
    }

    public void setRootAlpha(int i10) {
        this.f59038l = i10;
    }

    public l(l lVar) {
        this.f59029c = new Matrix();
        this.f59034h = BitmapDescriptorFactory.HUE_RED;
        this.f59035i = BitmapDescriptorFactory.HUE_RED;
        this.f59036j = BitmapDescriptorFactory.HUE_RED;
        this.f59037k = BitmapDescriptorFactory.HUE_RED;
        this.f59038l = 255;
        this.m = null;
        this.n = null;
        C5263f c5263f = new C5263f(0);
        this.f59039o = c5263f;
        this.f59033g = new i(lVar.f59033g, c5263f);
        this.f59027a = new Path(lVar.f59027a);
        this.f59028b = new Path(lVar.f59028b);
        this.f59034h = lVar.f59034h;
        this.f59035i = lVar.f59035i;
        this.f59036j = lVar.f59036j;
        this.f59037k = lVar.f59037k;
        this.f59038l = lVar.f59038l;
        this.m = lVar.m;
        String str = lVar.m;
        if (str != null) {
            c5263f.put(str, this);
        }
        this.n = lVar.n;
    }
}
