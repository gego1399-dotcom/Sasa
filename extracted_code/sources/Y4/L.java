package y4;

import android.graphics.Matrix;
import android.view.View;

/* loaded from: classes3.dex */
public final class L extends K {
    @Override // qd.AbstractC4660e
    public final float h(View view) {
        return view.getTransitionAlpha();
    }

    @Override // qd.AbstractC4660e
    public final void k(View view, float f6) {
        view.setTransitionAlpha(f6);
    }

    @Override // y4.K, qd.AbstractC4660e
    public final void l(View view, int i10) {
        view.setTransitionVisibility(i10);
    }

    @Override // y4.K
    public final void n(View view, int i10, int i11, int i12, int i13) {
        view.setLeftTopRightBottom(i10, i11, i12, i13);
    }

    @Override // y4.K
    public final void o(View view, Matrix matrix) {
        view.transformMatrixToGlobal(matrix);
    }

    @Override // y4.K
    public final void p(View view, Matrix matrix) {
        view.transformMatrixToLocal(matrix);
    }
}
