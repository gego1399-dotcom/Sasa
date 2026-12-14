package androidx.compose.foundation.layout;

import I.O;
import S0.AbstractC0863d0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import t0.AbstractC4836q;
import t0.C4827h;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/layout/HorizontalAlignElement;", "LS0/d0;", "LI/O;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class HorizontalAlignElement extends AbstractC0863d0 {

    /* renamed from: a, reason: collision with root package name */
    public final C4827h f20718a;

    public HorizontalAlignElement(C4827h c4827h) {
        this.f20718a = c4827h;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        HorizontalAlignElement horizontalAlignElement = obj instanceof HorizontalAlignElement ? (HorizontalAlignElement) obj : null;
        if (horizontalAlignElement == null) {
            return false;
        }
        return Intrinsics.areEqual(this.f20718a, horizontalAlignElement.f20718a);
    }

    @Override // S0.AbstractC0863d0
    public final AbstractC4836q h() {
        O o3 = new O();
        o3.f6753o = this.f20718a;
        return o3;
    }

    public final int hashCode() {
        return Float.hashCode(this.f20718a.f54987a);
    }

    @Override // S0.AbstractC0863d0
    public final void i(AbstractC4836q abstractC4836q) {
        ((O) abstractC4836q).f6753o = this.f20718a;
    }
}
