package androidx.compose.material3.internal;

import F.EnumC0338i0;
import S0.AbstractC0863d0;
import f0.C3245m;
import f0.p;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import t0.AbstractC4836q;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002¨\u0006\u0004"}, d2 = {"Landroidx/compose/material3/internal/DraggableAnchorsElement;", "T", "LS0/d0;", "Lf0/p;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes3.dex */
final class DraggableAnchorsElement<T> extends AbstractC0863d0 {

    /* renamed from: a, reason: collision with root package name */
    public final C3245m f20851a;

    /* renamed from: b, reason: collision with root package name */
    public final Function2 f20852b;

    public DraggableAnchorsElement(C3245m c3245m, Function2 function2) {
        EnumC0338i0 enumC0338i0 = EnumC0338i0.f4684a;
        this.f20851a = c3245m;
        this.f20852b = function2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DraggableAnchorsElement)) {
            return false;
        }
        DraggableAnchorsElement draggableAnchorsElement = (DraggableAnchorsElement) obj;
        if (!Intrinsics.areEqual(this.f20851a, draggableAnchorsElement.f20851a) || this.f20852b != draggableAnchorsElement.f20852b) {
            return false;
        }
        EnumC0338i0 enumC0338i0 = EnumC0338i0.f4684a;
        return true;
    }

    @Override // S0.AbstractC0863d0
    public final AbstractC4836q h() {
        EnumC0338i0 enumC0338i0 = EnumC0338i0.f4684a;
        p pVar = new p();
        pVar.f44372o = this.f20851a;
        pVar.f44373p = this.f20852b;
        pVar.f44374q = enumC0338i0;
        return pVar;
    }

    public final int hashCode() {
        return EnumC0338i0.f4684a.hashCode() + ((this.f20852b.hashCode() + (this.f20851a.hashCode() * 31)) * 31);
    }

    @Override // S0.AbstractC0863d0
    public final void i(AbstractC4836q abstractC4836q) {
        p pVar = (p) abstractC4836q;
        pVar.f44372o = this.f20851a;
        pVar.f44373p = this.f20852b;
        pVar.f44374q = EnumC0338i0.f4684a;
    }
}
