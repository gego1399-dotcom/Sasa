package androidx.compose.foundation.layout;

import I.n0;
import S0.AbstractC0863d0;
import kotlin.Metadata;
import q1.i;
import t0.AbstractC4836q;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/layout/UnspecifiedConstraintsElement;", "LS0/d0;", "LI/n0;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes3.dex */
final class UnspecifiedConstraintsElement extends AbstractC0863d0 {

    /* renamed from: a, reason: collision with root package name */
    public final float f20734a;

    /* renamed from: b, reason: collision with root package name */
    public final float f20735b;

    public UnspecifiedConstraintsElement(float f6, float f10) {
        this.f20734a = f6;
        this.f20735b = f10;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof UnspecifiedConstraintsElement)) {
            return false;
        }
        UnspecifiedConstraintsElement unspecifiedConstraintsElement = (UnspecifiedConstraintsElement) obj;
        return i.a(this.f20734a, unspecifiedConstraintsElement.f20734a) && i.a(this.f20735b, unspecifiedConstraintsElement.f20735b);
    }

    @Override // S0.AbstractC0863d0
    public final AbstractC4836q h() {
        n0 n0Var = new n0();
        n0Var.f6849o = this.f20734a;
        n0Var.f6850p = this.f20735b;
        return n0Var;
    }

    public final int hashCode() {
        return Float.hashCode(this.f20735b) + (Float.hashCode(this.f20734a) * 31);
    }

    @Override // S0.AbstractC0863d0
    public final void i(AbstractC4836q abstractC4836q) {
        n0 n0Var = (n0) abstractC4836q;
        n0Var.f6849o = this.f20734a;
        n0Var.f6850p = this.f20735b;
    }
}
