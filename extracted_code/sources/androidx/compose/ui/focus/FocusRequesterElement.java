package androidx.compose.ui.focus;

import S0.AbstractC0863d0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import t0.AbstractC4836q;
import y0.q;
import y0.s;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/focus/FocusRequesterElement;", "LS0/d0;", "Ly0/s;", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes3.dex */
final /* data */ class FocusRequesterElement extends AbstractC0863d0 {

    /* renamed from: a, reason: collision with root package name */
    public final q f20887a;

    public FocusRequesterElement(q qVar) {
        this.f20887a = qVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FocusRequesterElement) && Intrinsics.areEqual(this.f20887a, ((FocusRequesterElement) obj).f20887a);
    }

    @Override // S0.AbstractC0863d0
    public final AbstractC4836q h() {
        s sVar = new s();
        sVar.f58021o = this.f20887a;
        return sVar;
    }

    public final int hashCode() {
        return this.f20887a.hashCode();
    }

    @Override // S0.AbstractC0863d0
    public final void i(AbstractC4836q abstractC4836q) {
        s sVar = (s) abstractC4836q;
        sVar.f58021o.f58020a.m(sVar);
        q qVar = this.f20887a;
        sVar.f58021o = qVar;
        qVar.f58020a.b(sVar);
    }

    public final String toString() {
        return "FocusRequesterElement(focusRequester=" + this.f20887a + ')';
    }
}
