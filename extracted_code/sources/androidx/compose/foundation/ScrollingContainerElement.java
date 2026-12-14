package androidx.compose.foundation;

import A.B;
import D.C0240m;
import D.y0;
import F.C0343l;
import F.EnumC0338i0;
import F.z0;
import G.j;
import S0.AbstractC0863d0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import t0.AbstractC4836q;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/ScrollingContainerElement;", "LS0/d0;", "LD/y0;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes3.dex */
final class ScrollingContainerElement extends AbstractC0863d0 {

    /* renamed from: a, reason: collision with root package name */
    public final z0 f20685a;

    /* renamed from: b, reason: collision with root package name */
    public final EnumC0338i0 f20686b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f20687c;

    /* renamed from: d, reason: collision with root package name */
    public final C0343l f20688d;

    /* renamed from: e, reason: collision with root package name */
    public final j f20689e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f20690f;

    /* renamed from: g, reason: collision with root package name */
    public final C0240m f20691g;

    public ScrollingContainerElement(C0240m c0240m, C0343l c0343l, EnumC0338i0 enumC0338i0, z0 z0Var, j jVar, boolean z5, boolean z6) {
        this.f20685a = z0Var;
        this.f20686b = enumC0338i0;
        this.f20687c = z5;
        this.f20688d = c0343l;
        this.f20689e = jVar;
        this.f20690f = z6;
        this.f20691g = c0240m;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ScrollingContainerElement.class != obj.getClass()) {
            return false;
        }
        ScrollingContainerElement scrollingContainerElement = (ScrollingContainerElement) obj;
        return Intrinsics.areEqual(this.f20685a, scrollingContainerElement.f20685a) && this.f20686b == scrollingContainerElement.f20686b && this.f20687c == scrollingContainerElement.f20687c && Intrinsics.areEqual(this.f20688d, scrollingContainerElement.f20688d) && Intrinsics.areEqual(this.f20689e, scrollingContainerElement.f20689e) && Intrinsics.areEqual(null, null) && this.f20690f == scrollingContainerElement.f20690f && Intrinsics.areEqual(this.f20691g, scrollingContainerElement.f20691g);
    }

    @Override // S0.AbstractC0863d0
    public final AbstractC4836q h() {
        y0 y0Var = new y0();
        y0Var.f3037q = this.f20685a;
        y0Var.f3038r = this.f20686b;
        y0Var.f3039s = this.f20687c;
        y0Var.f3040t = this.f20688d;
        y0Var.u = this.f20689e;
        y0Var.f3041v = this.f20690f;
        y0Var.f3042w = this.f20691g;
        return y0Var;
    }

    public final int hashCode() {
        int h6 = B.h(B.h((this.f20686b.hashCode() + (this.f20685a.hashCode() * 31)) * 31, 31, this.f20687c), 31, false);
        C0343l c0343l = this.f20688d;
        int hashCode = (h6 + (c0343l != null ? c0343l.hashCode() : 0)) * 31;
        j jVar = this.f20689e;
        int h10 = B.h((hashCode + (jVar != null ? jVar.hashCode() : 0)) * 961, 31, this.f20690f);
        C0240m c0240m = this.f20691g;
        return h10 + (c0240m != null ? c0240m.hashCode() : 0);
    }

    @Override // S0.AbstractC0863d0
    public final void i(AbstractC4836q abstractC4836q) {
        ((y0) abstractC4836q).P0(this.f20691g, this.f20688d, this.f20686b, this.f20685a, this.f20689e, this.f20690f, this.f20687c);
    }
}
