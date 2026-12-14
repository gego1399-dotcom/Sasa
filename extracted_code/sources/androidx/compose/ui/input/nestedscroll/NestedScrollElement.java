package androidx.compose.ui.input.nestedscroll;

import A.D;
import L0.d;
import L0.g;
import S0.AbstractC0863d0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import t0.AbstractC4836q;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/input/nestedscroll/NestedScrollElement;", "LS0/d0;", "LL0/g;", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes3.dex */
final class NestedScrollElement extends AbstractC0863d0 {

    /* renamed from: a, reason: collision with root package name */
    public final L0.a f20914a;

    /* renamed from: b, reason: collision with root package name */
    public final d f20915b;

    public NestedScrollElement(L0.a aVar, d dVar) {
        this.f20914a = aVar;
        this.f20915b = dVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof NestedScrollElement)) {
            return false;
        }
        NestedScrollElement nestedScrollElement = (NestedScrollElement) obj;
        return Intrinsics.areEqual(nestedScrollElement.f20914a, this.f20914a) && Intrinsics.areEqual(nestedScrollElement.f20915b, this.f20915b);
    }

    @Override // S0.AbstractC0863d0
    public final AbstractC4836q h() {
        return new g(this.f20914a, this.f20915b);
    }

    public final int hashCode() {
        int hashCode = this.f20914a.hashCode() * 31;
        d dVar = this.f20915b;
        return hashCode + (dVar != null ? dVar.hashCode() : 0);
    }

    @Override // S0.AbstractC0863d0
    public final void i(AbstractC4836q abstractC4836q) {
        g gVar = (g) abstractC4836q;
        gVar.f9530o = this.f20914a;
        d dVar = gVar.f9531p;
        if (dVar.f9520a == gVar) {
            dVar.f9520a = null;
        }
        d dVar2 = this.f20915b;
        if (dVar2 == null) {
            gVar.f9531p = new d();
        } else if (!Intrinsics.areEqual(dVar2, dVar)) {
            gVar.f9531p = dVar2;
        }
        if (gVar.n) {
            d dVar3 = gVar.f9531p;
            dVar3.f9520a = gVar;
            dVar3.f9521b = null;
            gVar.f9532q = null;
            dVar3.f9522c = new D(9, gVar);
            gVar.f9531p.f9523d = gVar.y0();
        }
    }
}
