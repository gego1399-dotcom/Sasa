package androidx.compose.animation;

import A.U;
import A.d0;
import A.e0;
import A.f0;
import B.B0;
import B.I0;
import S0.AbstractC0863d0;
import com.huawei.hms.flutter.map.constants.Param;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t0.AbstractC4836q;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/animation/EnterExitTransitionElement;", "LS0/d0;", "LA/d0;", Param.ANIMATION}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes3.dex */
final /* data */ class EnterExitTransitionElement extends AbstractC0863d0 {

    /* renamed from: a, reason: collision with root package name */
    public final I0 f20651a;

    /* renamed from: b, reason: collision with root package name */
    public final B0 f20652b;

    /* renamed from: c, reason: collision with root package name */
    public final B0 f20653c;

    /* renamed from: d, reason: collision with root package name */
    public final e0 f20654d;

    /* renamed from: e, reason: collision with root package name */
    public final f0 f20655e;

    /* renamed from: f, reason: collision with root package name */
    public final Function0 f20656f;

    /* renamed from: g, reason: collision with root package name */
    public final U f20657g;

    public EnterExitTransitionElement(I0 i02, B0 b0, B0 b02, e0 e0Var, f0 f0Var, Function0 function0, U u) {
        this.f20651a = i02;
        this.f20652b = b0;
        this.f20653c = b02;
        this.f20654d = e0Var;
        this.f20655e = f0Var;
        this.f20656f = function0;
        this.f20657g = u;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EnterExitTransitionElement)) {
            return false;
        }
        EnterExitTransitionElement enterExitTransitionElement = (EnterExitTransitionElement) obj;
        return Intrinsics.areEqual(this.f20651a, enterExitTransitionElement.f20651a) && Intrinsics.areEqual(this.f20652b, enterExitTransitionElement.f20652b) && Intrinsics.areEqual(this.f20653c, enterExitTransitionElement.f20653c) && Intrinsics.areEqual(null, null) && Intrinsics.areEqual(this.f20654d, enterExitTransitionElement.f20654d) && Intrinsics.areEqual(this.f20655e, enterExitTransitionElement.f20655e) && Intrinsics.areEqual(this.f20656f, enterExitTransitionElement.f20656f) && Intrinsics.areEqual(this.f20657g, enterExitTransitionElement.f20657g);
    }

    @Override // S0.AbstractC0863d0
    public final AbstractC4836q h() {
        return new d0(this.f20651a, this.f20652b, this.f20653c, this.f20654d, this.f20655e, this.f20656f, this.f20657g);
    }

    public final int hashCode() {
        int hashCode = this.f20651a.hashCode() * 31;
        B0 b0 = this.f20652b;
        int hashCode2 = (hashCode + (b0 == null ? 0 : b0.hashCode())) * 31;
        B0 b02 = this.f20653c;
        return this.f20657g.hashCode() + ((this.f20656f.hashCode() + ((this.f20655e.f129a.hashCode() + ((this.f20654d.f117a.hashCode() + ((hashCode2 + (b02 != null ? b02.hashCode() : 0)) * 961)) * 31)) * 31)) * 31);
    }

    @Override // S0.AbstractC0863d0
    public final void i(AbstractC4836q abstractC4836q) {
        d0 d0Var = (d0) abstractC4836q;
        d0Var.f106o = this.f20651a;
        d0Var.f107p = this.f20652b;
        d0Var.f108q = this.f20653c;
        d0Var.f109r = this.f20654d;
        d0Var.f110s = this.f20655e;
        d0Var.f111t = this.f20656f;
        d0Var.u = this.f20657g;
    }

    public final String toString() {
        return "EnterExitTransitionElement(transition=" + this.f20651a + ", sizeAnimation=" + this.f20652b + ", offsetAnimation=" + this.f20653c + ", slideAnimation=null, enter=" + this.f20654d + ", exit=" + this.f20655e + ", isEnabled=" + this.f20656f + ", graphicsLayerBlock=" + this.f20657g + ')';
    }
}
