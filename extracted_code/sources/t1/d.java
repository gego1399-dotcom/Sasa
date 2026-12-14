package t1;

import Q0.M;
import Q0.N;
import Q0.O;
import Q0.r;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.node.LayoutNode;
import java.util.List;
import kotlin.collections.t;
import kotlin.jvm.internal.Intrinsics;
import q1.C4631c;

/* loaded from: classes3.dex */
public final class d implements M {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q f55022a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LayoutNode f55023b;

    public d(q qVar, LayoutNode layoutNode) {
        this.f55022a = qVar;
        this.f55023b = layoutNode;
    }

    @Override // Q0.M
    public final int c(r rVar, List list, int i10) {
        q qVar = this.f55022a;
        ViewGroup.LayoutParams layoutParams = qVar.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams);
        qVar.measure(h.d(qVar, 0, i10, layoutParams.width), View.MeasureSpec.makeMeasureSpec(0, 0));
        return qVar.getMeasuredHeight();
    }

    @Override // Q0.M
    public final int d(r rVar, List list, int i10) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        q qVar = this.f55022a;
        ViewGroup.LayoutParams layoutParams = qVar.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams);
        qVar.measure(makeMeasureSpec, h.d(qVar, 0, i10, layoutParams.height));
        return qVar.getMeasuredWidth();
    }

    @Override // Q0.M
    public final int e(r rVar, List list, int i10) {
        q qVar = this.f55022a;
        ViewGroup.LayoutParams layoutParams = qVar.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams);
        qVar.measure(h.d(qVar, 0, i10, layoutParams.width), View.MeasureSpec.makeMeasureSpec(0, 0));
        return qVar.getMeasuredHeight();
    }

    @Override // Q0.M
    public final N f(O o3, List list, long j10) {
        q qVar = this.f55022a;
        int childCount = qVar.getChildCount();
        t tVar = t.f50853a;
        if (childCount == 0) {
            return o3.Q(C4631c.j(j10), C4631c.i(j10), tVar, C4842b.f55015e);
        }
        if (C4631c.j(j10) != 0) {
            qVar.getChildAt(0).setMinimumWidth(C4631c.j(j10));
        }
        if (C4631c.i(j10) != 0) {
            qVar.getChildAt(0).setMinimumHeight(C4631c.i(j10));
        }
        int j11 = C4631c.j(j10);
        int h6 = C4631c.h(j10);
        ViewGroup.LayoutParams layoutParams = qVar.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams);
        int d7 = h.d(qVar, j11, h6, layoutParams.width);
        int i10 = C4631c.i(j10);
        int g8 = C4631c.g(j10);
        ViewGroup.LayoutParams layoutParams2 = qVar.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams2);
        qVar.measure(d7, h.d(qVar, i10, g8, layoutParams2.height));
        return o3.Q(qVar.getMeasuredWidth(), qVar.getMeasuredHeight(), tVar, new c(qVar, this.f55023b, 1));
    }

    @Override // Q0.M
    public final int j(r rVar, List list, int i10) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        q qVar = this.f55022a;
        ViewGroup.LayoutParams layoutParams = qVar.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams);
        qVar.measure(makeMeasureSpec, h.d(qVar, 0, i10, layoutParams.height));
        return qVar.getMeasuredWidth();
    }
}
