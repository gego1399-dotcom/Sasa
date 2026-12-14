package S0;

import androidx.compose.ui.node.NodeCoordinator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes3.dex */
public final class W extends Lambda implements Function0 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ X f14717c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u0 f14718d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f14719e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public W(X x10, u0 u0Var, long j10) {
        super(0);
        this.f14717c = x10;
        this.f14718d = u0Var;
        this.f14719e = j10;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        T N02;
        O o3 = this.f14717c.f14720f;
        Q0.a0 a0Var = null;
        if (AbstractC0882q.o(o3.f14677a) || o3.f14679c) {
            NodeCoordinator nodeCoordinator = o3.a().f20992r;
            if (nodeCoordinator != null) {
                a0Var = nodeCoordinator.f21013l;
            }
        } else {
            NodeCoordinator nodeCoordinator2 = o3.a().f20992r;
            if (nodeCoordinator2 != null && (N02 = nodeCoordinator2.N0()) != null) {
                a0Var = N02.f21013l;
            }
        }
        if (a0Var == null) {
            a0Var = this.f14718d.getPlacementScope();
        }
        T N03 = o3.a().N0();
        Intrinsics.checkNotNull(N03);
        Q0.a0.g(a0Var, N03, this.f14719e);
        return Unit.INSTANCE;
    }
}
