package androidx.compose.foundation.layout;

import I.V;
import I.W;
import S0.AbstractC0863d0;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import t0.AbstractC4836q;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/layout/IntrinsicWidthElement;", "LS0/d0;", "LI/W;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes3.dex */
final class IntrinsicWidthElement extends AbstractC0863d0 {

    /* renamed from: a, reason: collision with root package name */
    public final Function1 f20719a;

    public IntrinsicWidthElement(Function1 function1) {
        V v10 = V.f6771a;
        this.f20719a = function1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof IntrinsicWidthElement ? (IntrinsicWidthElement) obj : null) == null) {
            return false;
        }
        V v10 = V.f6771a;
        return true;
    }

    @Override // S0.AbstractC0863d0
    public final AbstractC4836q h() {
        V v10 = V.f6772b;
        W w6 = new W();
        w6.f6774o = v10;
        w6.f6775p = true;
        return w6;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + (V.f6772b.hashCode() * 31);
    }

    @Override // S0.AbstractC0863d0
    public final void i(AbstractC4836q abstractC4836q) {
        W w6 = (W) abstractC4836q;
        w6.f6774o = V.f6772b;
        w6.f6775p = true;
    }
}
