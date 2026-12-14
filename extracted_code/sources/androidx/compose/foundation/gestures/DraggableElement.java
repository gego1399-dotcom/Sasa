package androidx.compose.foundation.gestures;

import A.B;
import B.C0157q0;
import F.EnumC0338i0;
import F.K;
import F.N;
import F.O;
import G.j;
import Kj.n;
import S0.AbstractC0863d0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import t0.AbstractC4836q;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/gestures/DraggableElement;", "LS0/d0;", "LF/N;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class DraggableElement extends AbstractC0863d0 {

    /* renamed from: i, reason: collision with root package name */
    public static final C0157q0 f20698i = new C0157q0(29);

    /* renamed from: a, reason: collision with root package name */
    public final O f20699a;

    /* renamed from: b, reason: collision with root package name */
    public final EnumC0338i0 f20700b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f20701c;

    /* renamed from: d, reason: collision with root package name */
    public final j f20702d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f20703e;

    /* renamed from: f, reason: collision with root package name */
    public final n f20704f;

    /* renamed from: g, reason: collision with root package name */
    public final n f20705g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f20706h;

    public DraggableElement(O o3, EnumC0338i0 enumC0338i0, boolean z5, j jVar, boolean z6, K k10, n nVar, boolean z10) {
        this.f20699a = o3;
        this.f20700b = enumC0338i0;
        this.f20701c = z5;
        this.f20702d = jVar;
        this.f20703e = z6;
        this.f20704f = k10;
        this.f20705g = nVar;
        this.f20706h = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || DraggableElement.class != obj.getClass()) {
            return false;
        }
        DraggableElement draggableElement = (DraggableElement) obj;
        return Intrinsics.areEqual(this.f20699a, draggableElement.f20699a) && this.f20700b == draggableElement.f20700b && this.f20701c == draggableElement.f20701c && Intrinsics.areEqual(this.f20702d, draggableElement.f20702d) && this.f20703e == draggableElement.f20703e && Intrinsics.areEqual(this.f20704f, draggableElement.f20704f) && Intrinsics.areEqual(this.f20705g, draggableElement.f20705g) && this.f20706h == draggableElement.f20706h;
    }

    @Override // S0.AbstractC0863d0
    public final AbstractC4836q h() {
        C0157q0 c0157q0 = f20698i;
        boolean z5 = this.f20701c;
        j jVar = this.f20702d;
        EnumC0338i0 enumC0338i0 = this.f20700b;
        N n = new N(c0157q0, z5, jVar, enumC0338i0);
        n.f4575z = this.f20699a;
        n.f4570A = enumC0338i0;
        n.f4571B = this.f20703e;
        n.f4572C = this.f20704f;
        n.f4573D = this.f20705g;
        n.f4574E = this.f20706h;
        return n;
    }

    public final int hashCode() {
        int h6 = B.h((this.f20700b.hashCode() + (this.f20699a.hashCode() * 31)) * 31, 31, this.f20701c);
        j jVar = this.f20702d;
        return Boolean.hashCode(this.f20706h) + ((this.f20705g.hashCode() + ((this.f20704f.hashCode() + B.h((h6 + (jVar != null ? jVar.hashCode() : 0)) * 31, 31, this.f20703e)) * 31)) * 31);
    }

    @Override // S0.AbstractC0863d0
    public final void i(AbstractC4836q abstractC4836q) {
        boolean z5;
        boolean z6;
        N n = (N) abstractC4836q;
        O o3 = n.f4575z;
        O o10 = this.f20699a;
        if (Intrinsics.areEqual(o3, o10)) {
            z5 = false;
        } else {
            n.f4575z = o10;
            z5 = true;
        }
        EnumC0338i0 enumC0338i0 = n.f4570A;
        EnumC0338i0 enumC0338i02 = this.f20700b;
        if (enumC0338i0 != enumC0338i02) {
            n.f4570A = enumC0338i02;
            z5 = true;
        }
        boolean z10 = n.f4574E;
        boolean z11 = this.f20706h;
        if (z10 != z11) {
            n.f4574E = z11;
            z6 = true;
        } else {
            z6 = z5;
        }
        n.f4572C = this.f20704f;
        n.f4573D = this.f20705g;
        n.f4571B = this.f20703e;
        n.V0(f20698i, this.f20701c, this.f20702d, enumC0338i02, z6);
    }
}
