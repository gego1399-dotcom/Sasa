package S0;

import A0.InterfaceC0074s;
import androidx.compose.ui.node.NodeCoordinator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* renamed from: S0.i0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0873i0 extends Lambda implements Function0 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f14830c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ NodeCoordinator f14831d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0873i0(NodeCoordinator nodeCoordinator, int i10) {
        super(0);
        this.f14830c = i10;
        this.f14831d = nodeCoordinator;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f14830c) {
            case 0:
                NodeCoordinator nodeCoordinator = this.f14831d;
                InterfaceC0074s interfaceC0074s = nodeCoordinator.f20985F;
                Intrinsics.checkNotNull(interfaceC0074s);
                nodeCoordinator.J0(interfaceC0074s, nodeCoordinator.f20984E);
                break;
            default:
                NodeCoordinator nodeCoordinator2 = this.f14831d.f20992r;
                if (nodeCoordinator2 != null) {
                    nodeCoordinator2.W0();
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
