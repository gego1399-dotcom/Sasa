package androidx.compose.foundation.relocation;

import M.b;
import M.c;
import S0.AbstractC0863d0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import t0.AbstractC4836q;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/relocation/BringIntoViewRequesterElement;", "LS0/d0;", "LM/c;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes3.dex */
final class BringIntoViewRequesterElement extends AbstractC0863d0 {

    /* renamed from: a, reason: collision with root package name */
    public final b f20772a;

    public BringIntoViewRequesterElement(b bVar) {
        this.f20772a = bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof BringIntoViewRequesterElement) {
            return Intrinsics.areEqual(this.f20772a, ((BringIntoViewRequesterElement) obj).f20772a);
        }
        return false;
    }

    @Override // S0.AbstractC0863d0
    public final AbstractC4836q h() {
        c cVar = new c();
        cVar.f9922o = this.f20772a;
        return cVar;
    }

    public final int hashCode() {
        return this.f20772a.hashCode();
    }

    @Override // S0.AbstractC0863d0
    public final void i(AbstractC4836q abstractC4836q) {
        c cVar = (c) abstractC4836q;
        b bVar = cVar.f9922o;
        if (bVar != null) {
            bVar.f9921a.m(cVar);
        }
        b bVar2 = this.f20772a;
        if (bVar2 != null) {
            bVar2.f9921a.b(cVar);
        }
        cVar.f9922o = bVar2;
    }
}
