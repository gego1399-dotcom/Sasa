package androidx.compose.ui.semantics;

import S0.AbstractC0863d0;
import a1.C1103c;
import a1.C1111k;
import a1.InterfaceC1114n;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import t0.AbstractC4836q;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/semantics/AppendedSemanticsElement;", "LS0/d0;", "La1/c;", "La1/n;", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class AppendedSemanticsElement extends AbstractC0863d0 implements InterfaceC1114n {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f21105a;

    /* renamed from: b, reason: collision with root package name */
    public final Function1 f21106b;

    public AppendedSemanticsElement(Function1 function1, boolean z5) {
        this.f21105a = z5;
        this.f21106b = function1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AppendedSemanticsElement)) {
            return false;
        }
        AppendedSemanticsElement appendedSemanticsElement = (AppendedSemanticsElement) obj;
        return this.f21105a == appendedSemanticsElement.f21105a && this.f21106b == appendedSemanticsElement.f21106b;
    }

    @Override // a1.InterfaceC1114n
    public final C1111k g() {
        C1111k c1111k = new C1111k();
        c1111k.f19657c = this.f21105a;
        this.f21106b.invoke(c1111k);
        return c1111k;
    }

    @Override // S0.AbstractC0863d0
    public final AbstractC4836q h() {
        return new C1103c(this.f21105a, false, this.f21106b);
    }

    public final int hashCode() {
        return this.f21106b.hashCode() + (Boolean.hashCode(this.f21105a) * 31);
    }

    @Override // S0.AbstractC0863d0
    public final void i(AbstractC4836q abstractC4836q) {
        C1103c c1103c = (C1103c) abstractC4836q;
        c1103c.f19618o = this.f21105a;
        c1103c.f19620q = this.f21106b;
    }
}
