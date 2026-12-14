package androidx.compose.ui.platform;

import S0.AbstractC0863d0;
import T0.T0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import t0.AbstractC4836q;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/platform/TestTagElement;", "LS0/d0;", "LT0/T0;", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes3.dex */
final class TestTagElement extends AbstractC0863d0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f21104a;

    public TestTagElement(String str) {
        this.f21104a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TestTagElement)) {
            return false;
        }
        return Intrinsics.areEqual(this.f21104a, ((TestTagElement) obj).f21104a);
    }

    @Override // S0.AbstractC0863d0
    public final AbstractC4836q h() {
        T0 t02 = new T0();
        t02.f15317o = this.f21104a;
        return t02;
    }

    public final int hashCode() {
        return this.f21104a.hashCode();
    }

    @Override // S0.AbstractC0863d0
    public final void i(AbstractC4836q abstractC4836q) {
        ((T0) abstractC4836q).f15317o = this.f21104a;
    }
}
