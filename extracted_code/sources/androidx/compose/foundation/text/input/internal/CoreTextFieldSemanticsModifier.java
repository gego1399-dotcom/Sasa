package androidx.compose.foundation.text.input.internal;

import A.B;
import P.Z;
import S0.AbstractC0863d0;
import S0.AbstractC0882q;
import Y.c;
import Y.e;
import a0.C1067V;
import d1.L;
import i1.C3641D;
import i1.k;
import i1.q;
import i1.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import t0.AbstractC4836q;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/text/input/internal/CoreTextFieldSemanticsModifier;", "LS0/d0;", "LY/e;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class CoreTextFieldSemanticsModifier extends AbstractC0863d0 {

    /* renamed from: a, reason: collision with root package name */
    public final C3641D f20803a;

    /* renamed from: b, reason: collision with root package name */
    public final w f20804b;

    /* renamed from: c, reason: collision with root package name */
    public final Z f20805c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f20806d;

    /* renamed from: e, reason: collision with root package name */
    public final q f20807e;

    /* renamed from: f, reason: collision with root package name */
    public final C1067V f20808f;

    /* renamed from: g, reason: collision with root package name */
    public final k f20809g;

    /* renamed from: h, reason: collision with root package name */
    public final y0.q f20810h;

    public CoreTextFieldSemanticsModifier(C3641D c3641d, w wVar, Z z5, boolean z6, q qVar, C1067V c1067v, k kVar, y0.q qVar2) {
        this.f20803a = c3641d;
        this.f20804b = wVar;
        this.f20805c = z5;
        this.f20806d = z6;
        this.f20807e = qVar;
        this.f20808f = c1067v;
        this.f20809g = kVar;
        this.f20810h = qVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CoreTextFieldSemanticsModifier)) {
            return false;
        }
        CoreTextFieldSemanticsModifier coreTextFieldSemanticsModifier = (CoreTextFieldSemanticsModifier) obj;
        return Intrinsics.areEqual(this.f20803a, coreTextFieldSemanticsModifier.f20803a) && Intrinsics.areEqual(this.f20804b, coreTextFieldSemanticsModifier.f20804b) && Intrinsics.areEqual(this.f20805c, coreTextFieldSemanticsModifier.f20805c) && this.f20806d == coreTextFieldSemanticsModifier.f20806d && Intrinsics.areEqual(this.f20807e, coreTextFieldSemanticsModifier.f20807e) && Intrinsics.areEqual(this.f20808f, coreTextFieldSemanticsModifier.f20808f) && Intrinsics.areEqual(this.f20809g, coreTextFieldSemanticsModifier.f20809g) && Intrinsics.areEqual(this.f20810h, coreTextFieldSemanticsModifier.f20810h);
    }

    @Override // S0.AbstractC0863d0
    public final AbstractC4836q h() {
        e eVar = new e();
        eVar.f18521q = this.f20803a;
        eVar.f18522r = this.f20804b;
        eVar.f18523s = this.f20805c;
        eVar.f18524t = this.f20806d;
        eVar.u = this.f20807e;
        C1067V c1067v = this.f20808f;
        eVar.f18525v = c1067v;
        eVar.f18526w = this.f20809g;
        eVar.f18527x = this.f20810h;
        c1067v.f19486f = new c(eVar, 4);
        return eVar;
    }

    public final int hashCode() {
        return this.f20810h.hashCode() + ((this.f20809g.hashCode() + ((this.f20808f.hashCode() + ((this.f20807e.hashCode() + B.h(B.h(B.h((this.f20805c.hashCode() + ((this.f20804b.hashCode() + (this.f20803a.hashCode() * 31)) * 31)) * 31, 31, false), 31, this.f20806d), 31, false)) * 31)) * 31)) * 31);
    }

    @Override // S0.AbstractC0863d0
    public final void i(AbstractC4836q abstractC4836q) {
        e eVar = (e) abstractC4836q;
        boolean z5 = eVar.f18524t;
        k kVar = eVar.f18526w;
        C1067V c1067v = eVar.f18525v;
        eVar.f18521q = this.f20803a;
        w wVar = this.f20804b;
        eVar.f18522r = wVar;
        eVar.f18523s = this.f20805c;
        boolean z6 = this.f20806d;
        eVar.f18524t = z6;
        eVar.u = this.f20807e;
        C1067V c1067v2 = this.f20808f;
        eVar.f18525v = c1067v2;
        k kVar2 = this.f20809g;
        eVar.f18526w = kVar2;
        eVar.f18527x = this.f20810h;
        if (z6 != z5 || z6 != z5 || !Intrinsics.areEqual(kVar2, kVar) || !L.c(wVar.f46638b)) {
            AbstractC0882q.k(eVar);
        }
        if (Intrinsics.areEqual(c1067v2, c1067v)) {
            return;
        }
        c1067v2.f19486f = new c(eVar, 0);
    }

    public final String toString() {
        return "CoreTextFieldSemanticsModifier(transformedText=" + this.f20803a + ", value=" + this.f20804b + ", state=" + this.f20805c + ", readOnly=false, enabled=" + this.f20806d + ", isPassword=false, offsetMapping=" + this.f20807e + ", manager=" + this.f20808f + ", imeOptions=" + this.f20809g + ", focusRequester=" + this.f20810h + ')';
    }
}
