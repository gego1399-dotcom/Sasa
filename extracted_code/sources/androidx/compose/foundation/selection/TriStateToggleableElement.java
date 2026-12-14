package androidx.compose.foundation.selection;

import A.B;
import D.b0;
import G.j;
import S0.AbstractC0863d0;
import S0.AbstractC0882q;
import a1.C1108h;
import c1.EnumC1547a;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t0.AbstractC4836q;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/selection/TriStateToggleableElement;", "LS0/d0;", "LN/b;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes3.dex */
final class TriStateToggleableElement extends AbstractC0863d0 {

    /* renamed from: a, reason: collision with root package name */
    public final EnumC1547a f20779a;

    /* renamed from: b, reason: collision with root package name */
    public final j f20780b;

    /* renamed from: c, reason: collision with root package name */
    public final b0 f20781c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f20782d;

    /* renamed from: e, reason: collision with root package name */
    public final C1108h f20783e;

    /* renamed from: f, reason: collision with root package name */
    public final Function0 f20784f;

    public TriStateToggleableElement(EnumC1547a enumC1547a, j jVar, b0 b0Var, boolean z5, C1108h c1108h, Function0 function0) {
        this.f20779a = enumC1547a;
        this.f20780b = jVar;
        this.f20781c = b0Var;
        this.f20782d = z5;
        this.f20783e = c1108h;
        this.f20784f = function0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || TriStateToggleableElement.class != obj.getClass()) {
            return false;
        }
        TriStateToggleableElement triStateToggleableElement = (TriStateToggleableElement) obj;
        return this.f20779a == triStateToggleableElement.f20779a && Intrinsics.areEqual(this.f20780b, triStateToggleableElement.f20780b) && Intrinsics.areEqual(this.f20781c, triStateToggleableElement.f20781c) && this.f20782d == triStateToggleableElement.f20782d && Intrinsics.areEqual(this.f20783e, triStateToggleableElement.f20783e) && this.f20784f == triStateToggleableElement.f20784f;
    }

    @Override // S0.AbstractC0863d0
    public final AbstractC4836q h() {
        N.b bVar = new N.b(this.f20780b, this.f20781c, false, this.f20782d, null, this.f20783e, this.f20784f);
        bVar.f10465L = this.f20779a;
        return bVar;
    }

    public final int hashCode() {
        int hashCode = this.f20779a.hashCode() * 31;
        j jVar = this.f20780b;
        int hashCode2 = (hashCode + (jVar != null ? jVar.hashCode() : 0)) * 31;
        b0 b0Var = this.f20781c;
        return this.f20784f.hashCode() + B.e(this.f20783e.f19627a, B.h(B.h((hashCode2 + (b0Var != null ? b0Var.hashCode() : 0)) * 31, 31, false), 31, this.f20782d), 31);
    }

    @Override // S0.AbstractC0863d0
    public final void i(AbstractC4836q abstractC4836q) {
        N.b bVar = (N.b) abstractC4836q;
        EnumC1547a enumC1547a = bVar.f10465L;
        EnumC1547a enumC1547a2 = this.f20779a;
        if (enumC1547a != enumC1547a2) {
            bVar.f10465L = enumC1547a2;
            AbstractC0882q.k(bVar);
        }
        bVar.W0(this.f20780b, this.f20781c, false, this.f20782d, null, this.f20783e, this.f20784f);
    }
}
