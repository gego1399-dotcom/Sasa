package androidx.compose.foundation.lazy.layout;

import A.B;
import F.EnumC0338i0;
import L.F;
import S0.AbstractC0863d0;
import S0.AbstractC0882q;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t0.AbstractC4836q;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/lazy/layout/LazyLayoutSemanticsModifier;", "LS0/d0;", "LL/F;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes3.dex */
final class LazyLayoutSemanticsModifier extends AbstractC0863d0 {

    /* renamed from: a, reason: collision with root package name */
    public final Function0 f20751a;

    /* renamed from: b, reason: collision with root package name */
    public final K.e f20752b;

    /* renamed from: c, reason: collision with root package name */
    public final EnumC0338i0 f20753c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f20754d;

    public LazyLayoutSemanticsModifier(Function0 function0, K.e eVar, EnumC0338i0 enumC0338i0, boolean z5) {
        this.f20751a = function0;
        this.f20752b = eVar;
        this.f20753c = enumC0338i0;
        this.f20754d = z5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LazyLayoutSemanticsModifier)) {
            return false;
        }
        LazyLayoutSemanticsModifier lazyLayoutSemanticsModifier = (LazyLayoutSemanticsModifier) obj;
        return this.f20751a == lazyLayoutSemanticsModifier.f20751a && Intrinsics.areEqual(this.f20752b, lazyLayoutSemanticsModifier.f20752b) && this.f20753c == lazyLayoutSemanticsModifier.f20753c && this.f20754d == lazyLayoutSemanticsModifier.f20754d;
    }

    @Override // S0.AbstractC0863d0
    public final AbstractC4836q h() {
        return new F(this.f20751a, this.f20752b, this.f20753c, this.f20754d);
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + B.h((this.f20753c.hashCode() + ((this.f20752b.hashCode() + (this.f20751a.hashCode() * 31)) * 31)) * 31, 31, this.f20754d);
    }

    @Override // S0.AbstractC0863d0
    public final void i(AbstractC4836q abstractC4836q) {
        F f6 = (F) abstractC4836q;
        f6.f9408o = this.f20751a;
        f6.f9409p = this.f20752b;
        EnumC0338i0 enumC0338i0 = f6.f9410q;
        EnumC0338i0 enumC0338i02 = this.f20753c;
        if (enumC0338i0 != enumC0338i02) {
            f6.f9410q = enumC0338i02;
            AbstractC0882q.k(f6);
        }
        boolean z5 = f6.f9411r;
        boolean z6 = this.f20754d;
        if (z5 == z6) {
            return;
        }
        f6.f9411r = z6;
        f6.K0();
        AbstractC0882q.k(f6);
    }
}
