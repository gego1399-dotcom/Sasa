package androidx.compose.ui.graphics;

import A0.C0072p;
import S0.AbstractC0863d0;
import S0.AbstractC0880o;
import androidx.compose.ui.node.NodeCoordinator;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import t0.AbstractC4836q;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/graphics/BlockGraphicsLayerElement;", "LS0/d0;", "LA0/p;", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes3.dex */
final class BlockGraphicsLayerElement extends AbstractC0863d0 {

    /* renamed from: a, reason: collision with root package name */
    public final Function1 f20889a;

    public BlockGraphicsLayerElement(Function1 function1) {
        this.f20889a = function1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof BlockGraphicsLayerElement) {
            return this.f20889a == ((BlockGraphicsLayerElement) obj).f20889a;
        }
        return false;
    }

    @Override // S0.AbstractC0863d0
    public final AbstractC4836q h() {
        return new C0072p(this.f20889a);
    }

    public final int hashCode() {
        return this.f20889a.hashCode();
    }

    @Override // S0.AbstractC0863d0
    public final void i(AbstractC4836q abstractC4836q) {
        C0072p c0072p = (C0072p) abstractC4836q;
        c0072p.f317o = this.f20889a;
        NodeCoordinator nodeCoordinator = AbstractC0880o.e(c0072p, 2).f20991q;
        if (nodeCoordinator != null) {
            nodeCoordinator.o1(c0072p.f317o, true);
        }
    }
}
