package S0;

import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.NodeCoordinator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* renamed from: S0.a0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0857a0 extends Lambda implements Function0 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f14749c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C0859b0 f14750d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0857a0(C0859b0 c0859b0, int i10) {
        super(0);
        this.f14749c = i10;
        this.f14750d = c0859b0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Q0.a0 placementScope;
        switch (this.f14749c) {
            case 0:
                C0859b0 c0859b0 = this.f14750d;
                O o3 = c0859b0.f14762f;
                o3.f14685i = 0;
                j0.e A9 = o3.f14677a.A();
                Object[] objArr = A9.f49735a;
                int i10 = A9.f49737c;
                for (int i11 = 0; i11 < i10; i11++) {
                    C0859b0 c0859b02 = ((LayoutNode) objArr[i11]).f20939F.f14690p;
                    c0859b02.f14764h = c0859b02.f14765i;
                    c0859b02.f14765i = Integer.MAX_VALUE;
                    c0859b02.f14774t = false;
                    if (c0859b02.f14768l == I.f14658b) {
                        c0859b02.f14768l = I.f14659c;
                    }
                }
                c0859b0.N(C0866f.f14792j);
                c0859b0.C().v0().b();
                LayoutNode layoutNode = o3.f14677a;
                j0.e A10 = layoutNode.A();
                Object[] objArr2 = A10.f49735a;
                int i12 = A10.f49737c;
                for (int i13 = 0; i13 < i12; i13++) {
                    LayoutNode layoutNode2 = (LayoutNode) objArr2[i13];
                    O o10 = layoutNode2.f20939F;
                    if (o10.f14690p.f14764h != layoutNode2.w()) {
                        layoutNode.R();
                        layoutNode.D();
                        if (layoutNode2.w() == Integer.MAX_VALUE) {
                            if (o10.f14679c) {
                                X x10 = o10.f14691q;
                                Intrinsics.checkNotNull(x10);
                                x10.h0(false);
                            }
                            o10.f14690p.m0();
                        }
                    }
                }
                c0859b0.N(C0866f.f14793k);
                break;
            case 1:
                C0859b0 c0859b03 = this.f14750d;
                c0859b03.f14762f.a().L(c0859b03.f14752B);
                break;
            default:
                C0859b0 c0859b04 = this.f14750d;
                O o11 = c0859b04.f14762f;
                NodeCoordinator nodeCoordinator = o11.a().f20992r;
                if (nodeCoordinator == null || (placementScope = nodeCoordinator.f21013l) == null) {
                    placementScope = N.a(o11.f14677a).getPlacementScope();
                }
                Function1 function1 = c0859b04.f14757G;
                if (function1 == null) {
                    NodeCoordinator a2 = o11.a();
                    long j10 = c0859b04.f14758H;
                    float f6 = c0859b04.f14759I;
                    placementScope.getClass();
                    Q0.a0.a(placementScope, a2);
                    a2.Z(q1.n.c(j10, a2.f12601e), f6, null);
                } else {
                    NodeCoordinator a10 = o11.a();
                    long j11 = c0859b04.f14758H;
                    float f10 = c0859b04.f14759I;
                    placementScope.getClass();
                    Q0.a0.a(placementScope, a10);
                    a10.Z(q1.n.c(j11, a10.f12601e), f10, function1);
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
