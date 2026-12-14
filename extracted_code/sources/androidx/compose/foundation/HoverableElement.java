package androidx.compose.foundation;

import D.T;
import G.j;
import S0.AbstractC0863d0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import t0.AbstractC4836q;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/HoverableElement;", "LS0/d0;", "LD/T;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes3.dex */
final class HoverableElement extends AbstractC0863d0 {

    /* renamed from: a, reason: collision with root package name */
    public final j f20679a;

    public HoverableElement(j jVar) {
        this.f20679a = jVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof HoverableElement) && Intrinsics.areEqual(((HoverableElement) obj).f20679a, this.f20679a);
    }

    @Override // S0.AbstractC0863d0
    public final AbstractC4836q h() {
        T t9 = new T();
        t9.f2860o = this.f20679a;
        return t9;
    }

    public final int hashCode() {
        return this.f20679a.hashCode() * 31;
    }

    @Override // S0.AbstractC0863d0
    public final void i(AbstractC4836q abstractC4836q) {
        T t9 = (T) abstractC4836q;
        j jVar = t9.f2860o;
        j jVar2 = this.f20679a;
        if (Intrinsics.areEqual(jVar, jVar2)) {
            return;
        }
        t9.M0();
        t9.f2860o = jVar2;
    }
}
