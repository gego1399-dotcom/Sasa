package T0;

import android.graphics.Matrix;
import android.view.View;
import android.view.ViewParent;

/* renamed from: T0.n0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0918n0 implements InterfaceC0916m0 {

    /* renamed from: a, reason: collision with root package name */
    public final Matrix f15417a = new Matrix();

    /* renamed from: b, reason: collision with root package name */
    public final int[] f15418b = new int[2];

    @Override // T0.InterfaceC0916m0
    public void u(View view, float[] fArr) {
        Matrix matrix = this.f15417a;
        matrix.reset();
        view.transformMatrixToGlobal(matrix);
        ViewParent parent = view.getParent();
        while (parent instanceof View) {
            view = parent;
            parent = view.getParent();
        }
        int[] iArr = this.f15418b;
        view.getLocationOnScreen(iArr);
        int i10 = iArr[0];
        int i11 = iArr[1];
        view.getLocationInWindow(iArr);
        matrix.postTranslate(iArr[0] - i10, iArr[1] - i11);
        A0.M.t(matrix, fArr);
    }
}
