package androidx.compose.foundation.lazy.layout;

import L.Q;
import L.z;
import S0.AbstractC0863d0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import t0.AbstractC4836q;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0083\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/lazy/layout/TraversablePrefetchStateModifierElement;", "LS0/d0;", "LL/Q;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes3.dex */
final /* data */ class TraversablePrefetchStateModifierElement extends AbstractC0863d0 {

    /* renamed from: a, reason: collision with root package name */
    public final z f20755a;

    public TraversablePrefetchStateModifierElement(z zVar) {
        this.f20755a = zVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof TraversablePrefetchStateModifierElement) && Intrinsics.areEqual(this.f20755a, ((TraversablePrefetchStateModifierElement) obj).f20755a);
    }

    @Override // S0.AbstractC0863d0
    public final AbstractC4836q h() {
        Q q5 = new Q();
        q5.f9443o = this.f20755a;
        return q5;
    }

    public final int hashCode() {
        return this.f20755a.hashCode();
    }

    @Override // S0.AbstractC0863d0
    public final void i(AbstractC4836q abstractC4836q) {
        ((Q) abstractC4836q).f9443o = this.f20755a;
    }

    public final String toString() {
        return "TraversablePrefetchStateModifierElement(prefetchState=" + this.f20755a + ')';
    }
}
