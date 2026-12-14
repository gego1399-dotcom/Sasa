package androidx.compose.foundation.layout;

import A.AbstractC0032a;
import I.C0468k;
import S0.AbstractC0863d0;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import t0.AbstractC4836q;
import t0.C4822c;
import t0.C4829j;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/layout/BoxChildDataElement;", "LS0/d0;", "LI/k;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes3.dex */
final class BoxChildDataElement extends AbstractC0863d0 {

    /* renamed from: a, reason: collision with root package name */
    public final Function1 f20716a;

    public BoxChildDataElement(Function1 function1) {
        this.f20716a = function1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof BoxChildDataElement ? (BoxChildDataElement) obj : null) == null) {
            return false;
        }
        C4829j c4829j = C4822c.f54972b;
        return Intrinsics.areEqual(c4829j, c4829j);
    }

    @Override // S0.AbstractC0863d0
    public final AbstractC4836q h() {
        C4829j c4829j = C4822c.f54972b;
        C0468k c0468k = new C0468k();
        c0468k.f6832o = c4829j;
        return c0468k;
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + AbstractC0032a.c(-1.0f, Float.hashCode(BitmapDescriptorFactory.HUE_RED) * 31, 31);
    }

    @Override // S0.AbstractC0863d0
    public final void i(AbstractC4836q abstractC4836q) {
        ((C0468k) abstractC4836q).f6832o = C4822c.f54972b;
    }
}
