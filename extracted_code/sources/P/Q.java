package P;

import Q0.InterfaceC0718y;
import i1.C3641D;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import q1.C4631c;

/* loaded from: classes3.dex */
public final class Q implements InterfaceC0718y {

    /* renamed from: a, reason: collision with root package name */
    public final w0 f11687a;

    /* renamed from: b, reason: collision with root package name */
    public final int f11688b;

    /* renamed from: c, reason: collision with root package name */
    public final C3641D f11689c;

    /* renamed from: d, reason: collision with root package name */
    public final Function0 f11690d;

    public Q(w0 w0Var, int i10, C3641D c3641d, Function0 function0) {
        this.f11687a = w0Var;
        this.f11688b = i10;
        this.f11689c = c3641d;
        this.f11690d = function0;
    }

    @Override // Q0.InterfaceC0718y
    public final Q0.N c(Q0.O o3, Q0.L l10, long j10) {
        long j11;
        if (l10.I(C4631c.g(j10)) < C4631c.h(j10)) {
            j11 = j10;
        } else {
            j11 = j10;
            j10 = C4631c.a(j11, 0, Integer.MAX_VALUE, 0, 0, 13);
        }
        Q0.b0 L10 = l10.L(j10);
        int min = Math.min(L10.f12597a, C4631c.h(j11));
        return o3.Q(min, L10.f12598b, kotlin.collections.t.f50853a, new I.h0(this, o3, L10, min, 1));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Q)) {
            return false;
        }
        Q q5 = (Q) obj;
        return Intrinsics.areEqual(this.f11687a, q5.f11687a) && this.f11688b == q5.f11688b && Intrinsics.areEqual(this.f11689c, q5.f11689c) && Intrinsics.areEqual(this.f11690d, q5.f11690d);
    }

    public final int hashCode() {
        return this.f11690d.hashCode() + ((this.f11689c.hashCode() + A.B.e(this.f11688b, this.f11687a.hashCode() * 31, 31)) * 31);
    }

    public final String toString() {
        return "HorizontalScrollLayoutModifier(scrollerPosition=" + this.f11687a + ", cursorOffset=" + this.f11688b + ", transformedText=" + this.f11689c + ", textLayoutResultProvider=" + this.f11690d + ')';
    }
}
