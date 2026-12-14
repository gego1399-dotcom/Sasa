package androidx.compose.foundation.selection;

import A.B;
import D.b0;
import G.j;
import S0.AbstractC0863d0;
import S0.AbstractC0882q;
import a1.C1108h;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t0.AbstractC4836q;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/selection/SelectableElement;", "LS0/d0;", "LN/a;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes3.dex */
final class SelectableElement extends AbstractC0863d0 {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f20773a;

    /* renamed from: b, reason: collision with root package name */
    public final j f20774b;

    /* renamed from: c, reason: collision with root package name */
    public final b0 f20775c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f20776d;

    /* renamed from: e, reason: collision with root package name */
    public final C1108h f20777e;

    /* renamed from: f, reason: collision with root package name */
    public final Function0 f20778f;

    public SelectableElement(boolean z5, j jVar, b0 b0Var, boolean z6, C1108h c1108h, Function0 function0) {
        this.f20773a = z5;
        this.f20774b = jVar;
        this.f20775c = b0Var;
        this.f20776d = z6;
        this.f20777e = c1108h;
        this.f20778f = function0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || SelectableElement.class != obj.getClass()) {
            return false;
        }
        SelectableElement selectableElement = (SelectableElement) obj;
        return this.f20773a == selectableElement.f20773a && Intrinsics.areEqual(this.f20774b, selectableElement.f20774b) && Intrinsics.areEqual(this.f20775c, selectableElement.f20775c) && this.f20776d == selectableElement.f20776d && Intrinsics.areEqual(this.f20777e, selectableElement.f20777e) && this.f20778f == selectableElement.f20778f;
    }

    @Override // S0.AbstractC0863d0
    public final AbstractC4836q h() {
        N.a aVar = new N.a(this.f20774b, this.f20775c, false, this.f20776d, null, this.f20777e, this.f20778f);
        aVar.f10464L = this.f20773a;
        return aVar;
    }

    public final int hashCode() {
        int hashCode = Boolean.hashCode(this.f20773a) * 31;
        j jVar = this.f20774b;
        int hashCode2 = (hashCode + (jVar != null ? jVar.hashCode() : 0)) * 31;
        b0 b0Var = this.f20775c;
        return this.f20778f.hashCode() + B.e(this.f20777e.f19627a, B.h(B.h((hashCode2 + (b0Var != null ? b0Var.hashCode() : 0)) * 31, 31, false), 31, this.f20776d), 31);
    }

    @Override // S0.AbstractC0863d0
    public final void i(AbstractC4836q abstractC4836q) {
        N.a aVar = (N.a) abstractC4836q;
        boolean z5 = aVar.f10464L;
        boolean z6 = this.f20773a;
        if (z5 != z6) {
            aVar.f10464L = z6;
            AbstractC0882q.k(aVar);
        }
        aVar.W0(this.f20774b, this.f20775c, false, this.f20776d, null, this.f20777e, this.f20778f);
    }
}
