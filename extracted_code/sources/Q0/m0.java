package Q0;

import androidx.compose.ui.node.LayoutNode;
import h0.AbstractC3510v;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes3.dex */
public final class m0 extends Lambda implements Function2 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f12635c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n0 f12636d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m0(n0 n0Var, int i10) {
        super(2);
        this.f12635c = i10;
        this.f12636d = n0Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f12635c) {
            case 0:
                this.f12636d.a().f12562b = (AbstractC3510v) obj2;
                break;
            case 1:
                I a2 = this.f12636d.a();
                ((LayoutNode) obj).h0(new F(a2, (Function2) obj2, a2.f12574p));
                break;
            default:
                LayoutNode layoutNode = (LayoutNode) obj;
                n0 n0Var = this.f12636d;
                q0 q0Var = n0Var.f12639a;
                I i10 = layoutNode.f20940G;
                if (i10 == null) {
                    i10 = new I(layoutNode, q0Var);
                    layoutNode.f20940G = i10;
                }
                n0Var.f12640b = i10;
                n0Var.a().e();
                I a10 = n0Var.a();
                if (a10.f12563c != q0Var) {
                    a10.f12563c = q0Var;
                    a10.f(false);
                    LayoutNode.a0(a10.f12561a, false, 7);
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
