package Tc;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;

/* loaded from: classes3.dex */
public final class p extends r {

    /* renamed from: h, reason: collision with root package name */
    public static final RectF f15795h = new RectF();

    /* renamed from: b, reason: collision with root package name */
    public final float f15796b;

    /* renamed from: c, reason: collision with root package name */
    public final float f15797c;

    /* renamed from: d, reason: collision with root package name */
    public final float f15798d;

    /* renamed from: e, reason: collision with root package name */
    public final float f15799e;

    /* renamed from: f, reason: collision with root package name */
    public float f15800f;

    /* renamed from: g, reason: collision with root package name */
    public float f15801g;

    public p(float f6, float f10, float f11, float f12) {
        this.f15796b = f6;
        this.f15797c = f10;
        this.f15798d = f11;
        this.f15799e = f12;
    }

    @Override // Tc.r
    public final void a(Matrix matrix, Path path) {
        Matrix matrix2 = this.f15804a;
        matrix.invert(matrix2);
        path.transform(matrix2);
        float f6 = this.f15798d;
        float f10 = this.f15799e;
        RectF rectF = f15795h;
        rectF.set(this.f15796b, this.f15797c, f6, f10);
        path.arcTo(rectF, this.f15800f, this.f15801g, false);
        path.transform(matrix);
    }
}
