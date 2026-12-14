package y0;

import S0.AbstractC0880o;
import androidx.compose.ui.node.LayoutNode;
import java.util.Comparator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class z implements Comparator {

    /* renamed from: a, reason: collision with root package name */
    public static final z f58033a = new z();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.lang.Object, java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.lang.Object, java.lang.Object[]] */
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        x xVar = (x) obj;
        x xVar2 = (x) obj2;
        int i10 = 0;
        if (g.h(xVar) && g.h(xVar2)) {
            LayoutNode g8 = AbstractC0880o.g(xVar);
            LayoutNode g9 = AbstractC0880o.g(xVar2);
            if (!Intrinsics.areEqual(g8, g9)) {
                LayoutNode[] layoutNodeArr = new LayoutNode[16];
                int i11 = 0;
                while (g8 != null) {
                    int i12 = i11 + 1;
                    if (layoutNodeArr.length < i12) {
                        int length = layoutNodeArr.length;
                        ?? r5 = new Object[Math.max(i12, length * 2)];
                        System.arraycopy(layoutNodeArr, 0, r5, 0, length);
                        layoutNodeArr = r5;
                    }
                    if (i11 != 0) {
                        System.arraycopy(layoutNodeArr, 0, layoutNodeArr, 0 + 1, i11 + 0);
                    }
                    layoutNodeArr[0] = g8;
                    i11++;
                    g8 = g8.v();
                }
                LayoutNode[] layoutNodeArr2 = new LayoutNode[16];
                int i13 = 0;
                while (g9 != null) {
                    int i14 = i13 + 1;
                    if (layoutNodeArr2.length < i14) {
                        int length2 = layoutNodeArr2.length;
                        ?? r52 = new Object[Math.max(i14, length2 * 2)];
                        System.arraycopy(layoutNodeArr2, 0, r52, 0, length2);
                        layoutNodeArr2 = r52;
                    }
                    if (i13 != 0) {
                        System.arraycopy(layoutNodeArr2, 0, layoutNodeArr2, 0 + 1, i13 + 0);
                    }
                    layoutNodeArr2[0] = g9;
                    i13++;
                    g9 = g9.v();
                }
                int min = Math.min(i11 - 1, i13 - 1);
                if (min >= 0) {
                    while (Intrinsics.areEqual(layoutNodeArr[i10], layoutNodeArr2[i10])) {
                        if (i10 != min) {
                            i10++;
                        }
                    }
                    return Intrinsics.e(layoutNodeArr[i10].w(), layoutNodeArr2[i10].w());
                }
                throw new IllegalStateException("Could not find a common ancestor between the two FocusModifiers.");
            }
        } else {
            if (g.h(xVar)) {
                return -1;
            }
            if (g.h(xVar2)) {
                return 1;
            }
        }
        return 0;
    }
}
