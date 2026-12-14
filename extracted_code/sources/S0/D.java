package S0;

import Q0.C0707m;
import androidx.compose.ui.node.NodeCoordinator;
import kotlin.jvm.internal.Intrinsics;
import q1.C4631c;

/* loaded from: classes3.dex */
public final class D extends T {

    /* renamed from: v, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.node.b f14642v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D(androidx.compose.ui.node.b bVar) {
        super(bVar);
        this.f14642v = bVar;
    }

    @Override // Q0.L
    public final int E(int i10) {
        androidx.compose.ui.node.b bVar = this.f14642v;
        C c2 = bVar.f21004R;
        NodeCoordinator nodeCoordinator = bVar.f20991q;
        Intrinsics.checkNotNull(nodeCoordinator);
        T N02 = nodeCoordinator.N0();
        Intrinsics.checkNotNull(N02);
        return c2.C(this, N02, i10);
    }

    @Override // Q0.L
    public final int I(int i10) {
        androidx.compose.ui.node.b bVar = this.f14642v;
        C c2 = bVar.f21004R;
        NodeCoordinator nodeCoordinator = bVar.f20991q;
        Intrinsics.checkNotNull(nodeCoordinator);
        T N02 = nodeCoordinator.N0();
        Intrinsics.checkNotNull(N02);
        return c2.r(this, N02, i10);
    }

    @Override // Q0.L
    public final Q0.b0 L(long j10) {
        e0(j10);
        new C4631c(j10);
        androidx.compose.ui.node.b bVar = this.f14642v;
        C c2 = bVar.f21004R;
        NodeCoordinator nodeCoordinator = bVar.f20991q;
        Intrinsics.checkNotNull(nodeCoordinator);
        T N02 = nodeCoordinator.N0();
        Intrinsics.checkNotNull(N02);
        T.E0(this, c2.c(this, N02, j10));
        return this;
    }

    @Override // Q0.L
    public final int b(int i10) {
        androidx.compose.ui.node.b bVar = this.f14642v;
        C c2 = bVar.f21004R;
        NodeCoordinator nodeCoordinator = bVar.f20991q;
        Intrinsics.checkNotNull(nodeCoordinator);
        T N02 = nodeCoordinator.N0();
        Intrinsics.checkNotNull(N02);
        return c2.W(this, N02, i10);
    }

    @Override // androidx.compose.ui.node.c
    public final int k0(C0707m c0707m) {
        int b7 = AbstractC0882q.b(this, c0707m);
        this.u.h(b7, c0707m);
        return b7;
    }

    @Override // Q0.L
    public final int x(int i10) {
        androidx.compose.ui.node.b bVar = this.f14642v;
        C c2 = bVar.f21004R;
        NodeCoordinator nodeCoordinator = bVar.f20991q;
        Intrinsics.checkNotNull(nodeCoordinator);
        T N02 = nodeCoordinator.N0();
        Intrinsics.checkNotNull(N02);
        return c2.e0(this, N02, i10);
    }
}
