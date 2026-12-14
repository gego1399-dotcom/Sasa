package S0;

import androidx.compose.ui.node.LayoutNode;
import java.util.Comparator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class q0 implements Comparator {

    /* renamed from: b, reason: collision with root package name */
    public static final q0 f14872b = new q0(0);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14873a;

    public /* synthetic */ q0(int i10) {
        this.f14873a = i10;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f14873a) {
            case 0:
                LayoutNode layoutNode = (LayoutNode) obj;
                LayoutNode layoutNode2 = (LayoutNode) obj2;
                int e10 = Intrinsics.e(layoutNode2.f20962o, layoutNode.f20962o);
                return e10 != 0 ? e10 : Intrinsics.e(layoutNode.hashCode(), layoutNode2.hashCode());
            default:
                LayoutNode layoutNode3 = (LayoutNode) obj;
                LayoutNode layoutNode4 = (LayoutNode) obj2;
                int e11 = Intrinsics.e(layoutNode3.f20962o, layoutNode4.f20962o);
                return e11 != 0 ? e11 : Intrinsics.e(layoutNode3.hashCode(), layoutNode4.hashCode());
        }
    }
}
