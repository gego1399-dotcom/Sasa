package M;

import M0.C0585d;
import androidx.compose.ui.node.NodeCoordinator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.k;

/* loaded from: classes3.dex */
public final /* synthetic */ class d extends i implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f9923a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ NodeCoordinator f9924b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0585d f9925c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(f fVar, NodeCoordinator nodeCoordinator, C0585d c0585d) {
        super(0, k.class, "localRect", "bringIntoView$localRect(Landroidx/compose/foundation/relocation/BringIntoViewResponderNode;Landroidx/compose/ui/layout/LayoutCoordinates;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/geometry/Rect;", 0);
        this.f9923a = fVar;
        this.f9924b = nodeCoordinator;
        this.f9925c = c0585d;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return f.K0(this.f9923a, this.f9924b, this.f9925c);
    }
}
