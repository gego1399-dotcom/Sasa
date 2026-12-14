package androidx.compose.foundation.layout;

import I.A;
import I.EnumC0480x;
import S0.AbstractC0863d0;
import kotlin.Metadata;
import t0.AbstractC4836q;

/* JADX INFO: Access modifiers changed from: package-private */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/layout/FillElement;", "LS0/d0;", "LI/A;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class FillElement extends AbstractC0863d0 {

    /* renamed from: a, reason: collision with root package name */
    public final EnumC0480x f20717a;

    public FillElement(EnumC0480x enumC0480x) {
        this.f20717a = enumC0480x;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FillElement) {
            return this.f20717a == ((FillElement) obj).f20717a;
        }
        return false;
    }

    @Override // S0.AbstractC0863d0
    public final AbstractC4836q h() {
        A a2 = new A();
        a2.f6710o = this.f20717a;
        a2.f6711p = 1.0f;
        return a2;
    }

    public final int hashCode() {
        return Float.hashCode(1.0f) + (this.f20717a.hashCode() * 31);
    }

    @Override // S0.AbstractC0863d0
    public final void i(AbstractC4836q abstractC4836q) {
        A a2 = (A) abstractC4836q;
        a2.f6710o = this.f20717a;
        a2.f6711p = 1.0f;
    }
}
