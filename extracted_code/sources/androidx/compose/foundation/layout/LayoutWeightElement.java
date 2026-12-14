package androidx.compose.foundation.layout;

import I.Y;
import S0.AbstractC0863d0;
import kotlin.Metadata;
import t0.AbstractC4836q;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/layout/LayoutWeightElement;", "LS0/d0;", "LI/Y;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class LayoutWeightElement extends AbstractC0863d0 {

    /* renamed from: a, reason: collision with root package name */
    public final float f20720a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f20721b;

    public LayoutWeightElement(float f6, boolean z5) {
        this.f20720a = f6;
        this.f20721b = z5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        LayoutWeightElement layoutWeightElement = obj instanceof LayoutWeightElement ? (LayoutWeightElement) obj : null;
        return layoutWeightElement != null && this.f20720a == layoutWeightElement.f20720a && this.f20721b == layoutWeightElement.f20721b;
    }

    @Override // S0.AbstractC0863d0
    public final AbstractC4836q h() {
        Y y6 = new Y();
        y6.f6778o = this.f20720a;
        y6.f6779p = this.f20721b;
        return y6;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f20721b) + (Float.hashCode(this.f20720a) * 31);
    }

    @Override // S0.AbstractC0863d0
    public final void i(AbstractC4836q abstractC4836q) {
        Y y6 = (Y) abstractC4836q;
        y6.f6778o = this.f20720a;
        y6.f6779p = this.f20721b;
    }
}
