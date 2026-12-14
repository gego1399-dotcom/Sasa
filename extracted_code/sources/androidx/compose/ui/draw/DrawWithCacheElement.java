package androidx.compose.ui.draw;

import S0.AbstractC0863d0;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import t0.AbstractC4836q;
import x0.b;
import x0.c;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/draw/DrawWithCacheElement;", "LS0/d0;", "Lx0/b;", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes3.dex */
final class DrawWithCacheElement extends AbstractC0863d0 {

    /* renamed from: a, reason: collision with root package name */
    public final Function1 f20871a;

    public DrawWithCacheElement(Function1 function1) {
        this.f20871a = function1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof DrawWithCacheElement) {
            return this.f20871a == ((DrawWithCacheElement) obj).f20871a;
        }
        return false;
    }

    @Override // S0.AbstractC0863d0
    public final AbstractC4836q h() {
        return new b(new c(), this.f20871a);
    }

    public final int hashCode() {
        return this.f20871a.hashCode();
    }

    @Override // S0.AbstractC0863d0
    public final void i(AbstractC4836q abstractC4836q) {
        b bVar = (b) abstractC4836q;
        bVar.f57307r = this.f20871a;
        bVar.K0();
    }
}
