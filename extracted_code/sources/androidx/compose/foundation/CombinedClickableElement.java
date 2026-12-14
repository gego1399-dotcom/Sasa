package androidx.compose.foundation;

import A.B;
import D.C;
import G.j;
import M0.O;
import S0.AbstractC0863d0;
import S0.AbstractC0882q;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t0.AbstractC4836q;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/CombinedClickableElement;", "LS0/d0;", "LD/C;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes3.dex */
final class CombinedClickableElement extends AbstractC0863d0 {

    /* renamed from: a, reason: collision with root package name */
    public final j f20676a;

    /* renamed from: b, reason: collision with root package name */
    public final Function0 f20677b;

    public CombinedClickableElement(j jVar, Function0 function0) {
        this.f20676a = jVar;
        this.f20677b = function0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || CombinedClickableElement.class != obj.getClass()) {
            return false;
        }
        CombinedClickableElement combinedClickableElement = (CombinedClickableElement) obj;
        return Intrinsics.areEqual(this.f20676a, combinedClickableElement.f20676a) && Intrinsics.areEqual(null, null) && Intrinsics.areEqual(null, null) && Intrinsics.areEqual(null, null) && this.f20677b == combinedClickableElement.f20677b && Intrinsics.areEqual(null, null);
    }

    @Override // S0.AbstractC0863d0
    public final AbstractC4836q h() {
        return new C(this.f20676a, this.f20677b);
    }

    public final int hashCode() {
        j jVar = this.f20676a;
        return Boolean.hashCode(true) + ((this.f20677b.hashCode() + B.h(B.h((jVar != null ? jVar.hashCode() : 0) * 961, 31, false), 29791, true)) * 923521);
    }

    @Override // S0.AbstractC0863d0
    public final void i(AbstractC4836q abstractC4836q) {
        O o3;
        C c2 = (C) abstractC4836q;
        c2.getClass();
        if (!Intrinsics.areEqual(null, null)) {
            AbstractC0882q.k(c2);
        }
        boolean z5 = !c2.f2931v;
        c2.W0(this.f20676a, null, false, true, null, null, this.f20677b);
        if (!z5 || (o3 = c2.f2935z) == null) {
            return;
        }
        o3.M0();
        Unit unit = Unit.INSTANCE;
    }
}
