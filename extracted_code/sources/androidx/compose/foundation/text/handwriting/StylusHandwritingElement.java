package androidx.compose.foundation.text.handwriting;

import S0.AbstractC0863d0;
import X.b;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import t0.AbstractC4836q;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/text/handwriting/StylusHandwritingElement;", "LS0/d0;", "LX/b;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes3.dex */
final class StylusHandwritingElement extends AbstractC0863d0 {

    /* renamed from: a, reason: collision with root package name */
    public final Function0 f20801a;

    public StylusHandwritingElement(Function0 function0) {
        this.f20801a = function0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof StylusHandwritingElement) {
            return this.f20801a == ((StylusHandwritingElement) obj).f20801a;
        }
        return false;
    }

    @Override // S0.AbstractC0863d0
    public final AbstractC4836q h() {
        return new b(this.f20801a);
    }

    public final int hashCode() {
        return this.f20801a.hashCode();
    }

    @Override // S0.AbstractC0863d0
    public final void i(AbstractC4836q abstractC4836q) {
        ((b) abstractC4836q).f18147q = this.f20801a;
    }
}
