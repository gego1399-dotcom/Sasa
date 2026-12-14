package androidx.compose.ui.semantics;

import S0.AbstractC0863d0;
import a1.C1104d;
import kotlin.Metadata;
import t0.AbstractC4836q;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/semantics/EmptySemanticsElement;", "LS0/d0;", "La1/d;", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class EmptySemanticsElement extends AbstractC0863d0 {

    /* renamed from: a, reason: collision with root package name */
    public final C1104d f21108a;

    public EmptySemanticsElement(C1104d c1104d) {
        this.f21108a = c1104d;
    }

    public final boolean equals(Object obj) {
        return obj == this;
    }

    @Override // S0.AbstractC0863d0
    public final AbstractC4836q h() {
        return this.f21108a;
    }

    public final int hashCode() {
        return System.identityHashCode(this);
    }

    @Override // S0.AbstractC0863d0
    public final /* bridge */ /* synthetic */ void i(AbstractC4836q abstractC4836q) {
    }
}
