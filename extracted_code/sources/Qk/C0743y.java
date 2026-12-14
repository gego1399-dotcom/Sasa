package Qk;

import ak.InterfaceC1188g;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: Qk.y, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0743y implements Q, Tk.f {

    /* renamed from: a, reason: collision with root package name */
    public AbstractC0744z f13062a;

    /* renamed from: b, reason: collision with root package name */
    public final LinkedHashSet f13063b;

    /* renamed from: c, reason: collision with root package name */
    public final int f13064c;

    public C0743y(AbstractCollection typesToIntersect) {
        Intrinsics.d(typesToIntersect, "typesToIntersect");
        typesToIntersect.isEmpty();
        LinkedHashSet linkedHashSet = new LinkedHashSet(typesToIntersect);
        this.f13063b = linkedHashSet;
        this.f13064c = linkedHashSet.hashCode();
    }

    public final F a() {
        M.f12994b.getClass();
        return C.e(M.f12995c, this, CollectionsKt.emptyList(), false, Mj.a.v("member scope for intersection type", this.f13063b), new A.P(12, this));
    }

    public final String b(Function1 getProperTypeRelatedToStringify) {
        Intrinsics.d(getProperTypeRelatedToStringify, "getProperTypeRelatedToStringify");
        return CollectionsKt.T(CollectionsKt.w0(this.f13063b, new Ec.d(1, getProperTypeRelatedToStringify)), " & ", "{", "}", new A.Y(2, getProperTypeRelatedToStringify), 24);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0743y)) {
            return false;
        }
        return Intrinsics.areEqual(this.f13063b, ((C0743y) obj).f13063b);
    }

    @Override // Qk.Q
    public final List getParameters() {
        return CollectionsKt.emptyList();
    }

    public final int hashCode() {
        return this.f13064c;
    }

    @Override // Qk.Q
    public final Xj.h i() {
        Xj.h i10 = ((AbstractC0744z) this.f13063b.iterator().next()).x().i();
        Intrinsics.c(i10, "intersectedTypes.iterato…xt().constructor.builtIns");
        return i10;
    }

    @Override // Qk.Q
    public final InterfaceC1188g j() {
        return null;
    }

    @Override // Qk.Q
    public final Collection k() {
        return this.f13063b;
    }

    @Override // Qk.Q
    public final boolean l() {
        return false;
    }

    public final String toString() {
        return b(C0742x.f13061c);
    }
}
