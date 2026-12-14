package androidx.compose.foundation;

import D.K;
import G.j;
import S0.AbstractC0863d0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import t0.AbstractC4836q;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/FocusableElement;", "LS0/d0;", "LD/K;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes3.dex */
final class FocusableElement extends AbstractC0863d0 {

    /* renamed from: a, reason: collision with root package name */
    public final j f20678a;

    public FocusableElement(j jVar) {
        this.f20678a = jVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FocusableElement) {
            return Intrinsics.areEqual(this.f20678a, ((FocusableElement) obj).f20678a);
        }
        return false;
    }

    @Override // S0.AbstractC0863d0
    public final AbstractC4836q h() {
        return new K(this.f20678a, 1, null);
    }

    public final int hashCode() {
        j jVar = this.f20678a;
        if (jVar != null) {
            return jVar.hashCode();
        }
        return 0;
    }

    @Override // S0.AbstractC0863d0
    public final void i(AbstractC4836q abstractC4836q) {
        ((K) abstractC4836q).P0(this.f20678a);
    }
}
