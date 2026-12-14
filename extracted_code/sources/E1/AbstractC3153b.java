package e1;

import B.F;
import android.graphics.RectF;
import android.text.GraphemeClusterSegmentFinder;
import android.text.Layout;
import android.text.SegmentFinder;
import dc.C2912h0;
import f1.C3247a;

/* renamed from: e1.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC3153b {
    public static int[] a(C3168q c3168q, RectF rectF, int i10, final F f6) {
        SegmentFinder graphemeClusterSegmentFinder;
        if (i10 == 1) {
            graphemeClusterSegmentFinder = new C3247a(new C2912h0(4, c3168q.f43892f.getText(), c3168q.j(), false));
        } else {
            graphemeClusterSegmentFinder = new GraphemeClusterSegmentFinder(c3168q.f43892f.getText(), c3168q.f43887a);
        }
        return c3168q.f43892f.getRangeForRect(rectF, graphemeClusterSegmentFinder, new Layout.TextInclusionStrategy() { // from class: e1.a
            @Override // android.text.Layout.TextInclusionStrategy
            public final boolean isSegmentInside(RectF rectF2, RectF rectF3) {
                return ((Boolean) F.this.invoke(rectF2, rectF3)).booleanValue();
            }
        });
    }
}
