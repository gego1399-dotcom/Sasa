package androidx.compose.foundation.gestures;

import A.B;
import F.EnumC0338i0;
import F.y0;
import F.z0;
import G.j;
import S0.AbstractC0863d0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import t0.AbstractC4836q;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/gestures/ScrollableElement;", "LS0/d0;", "LF/y0;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes3.dex */
final class ScrollableElement extends AbstractC0863d0 {

    /* renamed from: a, reason: collision with root package name */
    public final z0 f20707a;

    /* renamed from: b, reason: collision with root package name */
    public final EnumC0338i0 f20708b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f20709c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f20710d;

    /* renamed from: e, reason: collision with root package name */
    public final j f20711e;

    public ScrollableElement(z0 z0Var, EnumC0338i0 enumC0338i0, boolean z5, boolean z6, j jVar) {
        this.f20707a = z0Var;
        this.f20708b = enumC0338i0;
        this.f20709c = z5;
        this.f20710d = z6;
        this.f20711e = jVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ScrollableElement)) {
            return false;
        }
        ScrollableElement scrollableElement = (ScrollableElement) obj;
        return Intrinsics.areEqual(this.f20707a, scrollableElement.f20707a) && this.f20708b == scrollableElement.f20708b && Intrinsics.areEqual(null, null) && this.f20709c == scrollableElement.f20709c && this.f20710d == scrollableElement.f20710d && Intrinsics.areEqual(null, null) && Intrinsics.areEqual(this.f20711e, scrollableElement.f20711e) && Intrinsics.areEqual(null, null);
    }

    @Override // S0.AbstractC0863d0
    public final AbstractC4836q h() {
        boolean z5 = this.f20710d;
        return new y0(null, null, this.f20708b, this.f20707a, this.f20711e, this.f20709c, z5);
    }

    public final int hashCode() {
        int h6 = B.h(B.h((this.f20708b.hashCode() + (this.f20707a.hashCode() * 31)) * 961, 31, this.f20709c), 961, this.f20710d);
        j jVar = this.f20711e;
        return (h6 + (jVar != null ? jVar.hashCode() : 0)) * 31;
    }

    @Override // S0.AbstractC0863d0
    public final void i(AbstractC4836q abstractC4836q) {
        ((y0) abstractC4836q).W0(null, null, this.f20708b, this.f20707a, this.f20711e, this.f20709c, this.f20710d);
    }
}
