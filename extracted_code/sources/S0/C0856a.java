package S0;

import Q0.C0707m;
import androidx.compose.ui.node.NodeCoordinator;
import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* renamed from: S0.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0856a extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ L f14748c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0856a(L l10) {
        super(1);
        this.f14748c = l10;
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [Q0.b0, S0.b] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        L l10;
        InterfaceC0858b interfaceC0858b = (InterfaceC0858b) obj;
        if (interfaceC0858b.t()) {
            if (interfaceC0858b.a().f14665b) {
                interfaceC0858b.r();
            }
            Iterator it = interfaceC0858b.a().f14672i.entrySet().iterator();
            while (true) {
                boolean hasNext = it.hasNext();
                l10 = this.f14748c;
                if (!hasNext) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                L.a(l10, (C0707m) entry.getKey(), ((Number) entry.getValue()).intValue(), interfaceC0858b.C());
            }
            NodeCoordinator nodeCoordinator = interfaceC0858b.C().f20992r;
            Intrinsics.checkNotNull(nodeCoordinator);
            while (!Intrinsics.areEqual(nodeCoordinator, l10.f14664a.C())) {
                for (C0707m c0707m : l10.b(nodeCoordinator).keySet()) {
                    L.a(l10, c0707m, l10.c(nodeCoordinator, c0707m), nodeCoordinator);
                }
                nodeCoordinator = nodeCoordinator.f20992r;
                Intrinsics.checkNotNull(nodeCoordinator);
            }
        }
        return Unit.INSTANCE;
    }
}
