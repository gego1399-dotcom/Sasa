package androidx.compose.animation;

import A.q0;
import B.A;
import S0.AbstractC0863d0;
import com.huawei.hms.flutter.map.constants.Param;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import t0.AbstractC4836q;
import t0.C4822c;
import t0.C4829j;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/animation/SizeAnimationModifierElement;", "LS0/d0;", "LA/q0;", Param.ANIMATION}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes3.dex */
final /* data */ class SizeAnimationModifierElement extends AbstractC0863d0 {

    /* renamed from: a, reason: collision with root package name */
    public final A f20658a;

    public SizeAnimationModifierElement(A a2) {
        this.f20658a = a2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SizeAnimationModifierElement) || !Intrinsics.areEqual(this.f20658a, ((SizeAnimationModifierElement) obj).f20658a)) {
            return false;
        }
        C4829j c4829j = C4822c.f54971a;
        return Intrinsics.areEqual(c4829j, c4829j) && Intrinsics.areEqual(null, null);
    }

    @Override // S0.AbstractC0863d0
    public final AbstractC4836q h() {
        return new q0(this.f20658a);
    }

    public final int hashCode() {
        return (Float.hashCode(-1.0f) + (Float.hashCode(-1.0f) * 31) + (this.f20658a.hashCode() * 31)) * 31;
    }

    @Override // S0.AbstractC0863d0
    public final void i(AbstractC4836q abstractC4836q) {
        ((q0) abstractC4836q).f192o = this.f20658a;
    }

    public final String toString() {
        return "SizeAnimationModifierElement(animationSpec=" + this.f20658a + ", alignment=" + C4822c.f54971a + ", finishedListener=null)";
    }
}
