package androidx.compose.foundation.lazy.layout;

import A.B;
import F.C0321a;
import F.EnumC0338i0;
import K.f;
import L.C0568k;
import S0.AbstractC0863d0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import t0.AbstractC4836q;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsModifierElement;", "LS0/d0;", "LL/k;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes3.dex */
final class LazyLayoutBeyondBoundsModifierElement extends AbstractC0863d0 {

    /* renamed from: a, reason: collision with root package name */
    public final f f20747a;

    /* renamed from: b, reason: collision with root package name */
    public final C0321a f20748b;

    /* renamed from: c, reason: collision with root package name */
    public final EnumC0338i0 f20749c;

    public LazyLayoutBeyondBoundsModifierElement(f fVar, C0321a c0321a, EnumC0338i0 enumC0338i0) {
        this.f20747a = fVar;
        this.f20748b = c0321a;
        this.f20749c = enumC0338i0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LazyLayoutBeyondBoundsModifierElement)) {
            return false;
        }
        LazyLayoutBeyondBoundsModifierElement lazyLayoutBeyondBoundsModifierElement = (LazyLayoutBeyondBoundsModifierElement) obj;
        return Intrinsics.areEqual(this.f20747a, lazyLayoutBeyondBoundsModifierElement.f20747a) && Intrinsics.areEqual(this.f20748b, lazyLayoutBeyondBoundsModifierElement.f20748b) && this.f20749c == lazyLayoutBeyondBoundsModifierElement.f20749c;
    }

    @Override // S0.AbstractC0863d0
    public final AbstractC4836q h() {
        C0568k c0568k = new C0568k();
        c0568k.f9473o = this.f20747a;
        c0568k.f9474p = this.f20748b;
        c0568k.f9475q = this.f20749c;
        return c0568k;
    }

    public final int hashCode() {
        return this.f20749c.hashCode() + B.h((this.f20748b.hashCode() + (this.f20747a.hashCode() * 31)) * 31, 31, false);
    }

    @Override // S0.AbstractC0863d0
    public final void i(AbstractC4836q abstractC4836q) {
        C0568k c0568k = (C0568k) abstractC4836q;
        c0568k.f9473o = this.f20747a;
        c0568k.f9474p = this.f20748b;
        c0568k.f9475q = this.f20749c;
    }
}
