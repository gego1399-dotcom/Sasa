package P;

import Q0.InterfaceC0718y;
import i1.C3641D;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import q1.C4631c;

/* loaded from: classes3.dex */
public final class F0 implements InterfaceC0718y {

    /* renamed from: a, reason: collision with root package name */
    public final w0 f11633a;

    /* renamed from: b, reason: collision with root package name */
    public final int f11634b;

    /* renamed from: c, reason: collision with root package name */
    public final C3641D f11635c;

    /* renamed from: d, reason: collision with root package name */
    public final Function0 f11636d;

    public F0(w0 w0Var, int i10, C3641D c3641d, Function0 function0) {
        this.f11633a = w0Var;
        this.f11634b = i10;
        this.f11635c = c3641d;
        this.f11636d = function0;
    }

    @Override // Q0.InterfaceC0718y
    public final Q0.N c(Q0.O o3, Q0.L l10, long j10) {
        Q0.b0 L10 = l10.L(C4631c.a(j10, 0, 0, 0, Integer.MAX_VALUE, 7));
        int min = Math.min(L10.f12598b, C4631c.g(j10));
        return o3.Q(L10.f12597a, min, kotlin.collections.t.f50853a, new D.t0(this, L10, min, 1));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof F0)) {
            return false;
        }
        F0 f02 = (F0) obj;
        return Intrinsics.areEqual(this.f11633a, f02.f11633a) && this.f11634b == f02.f11634b && Intrinsics.areEqual(this.f11635c, f02.f11635c) && Intrinsics.areEqual(this.f11636d, f02.f11636d);
    }

    public final int hashCode() {
        return this.f11636d.hashCode() + ((this.f11635c.hashCode() + A.B.e(this.f11634b, this.f11633a.hashCode() * 31, 31)) * 31);
    }

    public final String toString() {
        return "VerticalScrollLayoutModifier(scrollerPosition=" + this.f11633a + ", cursorOffset=" + this.f11634b + ", transformedText=" + this.f11635c + ", textLayoutResultProvider=" + this.f11636d + ')';
    }
}
