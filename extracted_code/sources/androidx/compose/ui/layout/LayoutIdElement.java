package androidx.compose.ui.layout;

import Q0.C0717x;
import S0.AbstractC0863d0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import t0.AbstractC4836q;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/layout/LayoutIdElement;", "LS0/d0;", "LQ0/x;", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes3.dex */
final /* data */ class LayoutIdElement extends AbstractC0863d0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f20923a;

    public LayoutIdElement(String str) {
        this.f20923a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LayoutIdElement) && Intrinsics.areEqual(this.f20923a, ((LayoutIdElement) obj).f20923a);
    }

    @Override // S0.AbstractC0863d0
    public final AbstractC4836q h() {
        C0717x c0717x = new C0717x();
        c0717x.f12700o = this.f20923a;
        return c0717x;
    }

    public final int hashCode() {
        return this.f20923a.hashCode();
    }

    @Override // S0.AbstractC0863d0
    public final void i(AbstractC4836q abstractC4836q) {
        ((C0717x) abstractC4836q).f12700o = this.f20923a;
    }

    public final String toString() {
        return "LayoutIdElement(layoutId=" + ((Object) this.f20923a) + ')';
    }
}
