package Tc;

import android.graphics.Matrix;
import android.graphics.Path;

/* loaded from: classes3.dex */
public final class q extends r {

    /* renamed from: b, reason: collision with root package name */
    public float f15802b;

    /* renamed from: c, reason: collision with root package name */
    public float f15803c;

    @Override // Tc.r
    public final void a(Matrix matrix, Path path) {
        Matrix matrix2 = this.f15804a;
        matrix.invert(matrix2);
        path.transform(matrix2);
        path.lineTo(this.f15802b, this.f15803c);
        path.transform(matrix);
    }
}
