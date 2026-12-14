package I;

import A.AbstractC0032a;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import q1.C4631c;
import t0.C4829j;

/* renamed from: I.q, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0474q implements Q0.M {

    /* renamed from: a, reason: collision with root package name */
    public final C4829j f6866a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f6867b;

    public C0474q(C4829j c4829j, boolean z5) {
        this.f6866a = c4829j;
        this.f6867b = z5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0474q)) {
            return false;
        }
        C0474q c0474q = (C0474q) obj;
        return Intrinsics.areEqual(this.f6866a, c0474q.f6866a) && this.f6867b == c0474q.f6867b;
    }

    @Override // Q0.M
    public final Q0.N f(final Q0.O o3, List list, long j10) {
        boolean isEmpty = list.isEmpty();
        kotlin.collections.t tVar = kotlin.collections.t.f50853a;
        if (isEmpty) {
            return o3.Q(C4631c.j(j10), C4631c.i(j10), tVar, new F.Z(9));
        }
        long j11 = this.f6867b ? j10 : j10 & (-8589934589L);
        if (list.size() == 1) {
            final Q0.L l10 = (Q0.L) list.get(0);
            l10.j();
            final Q0.b0 L10 = l10.L(j11);
            final int max = Math.max(C4631c.j(j10), L10.f12597a);
            final int max2 = Math.max(C4631c.i(j10), L10.f12598b);
            return o3.Q(max, max2, tVar, new Function1() { // from class: I.o
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    AbstractC0471n.b((Q0.a0) obj, Q0.b0.this, l10, o3.getLayoutDirection(), max, max2, this.f6866a);
                    return Unit.INSTANCE;
                }
            });
        }
        Q0.b0[] b0VarArr = new Q0.b0[list.size()];
        kotlin.jvm.internal.u uVar = new kotlin.jvm.internal.u();
        uVar.f50900a = C4631c.j(j10);
        kotlin.jvm.internal.u uVar2 = new kotlin.jvm.internal.u();
        uVar2.f50900a = C4631c.i(j10);
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            Q0.L l11 = (Q0.L) list.get(i10);
            l11.j();
            Q0.b0 L11 = l11.L(j11);
            b0VarArr[i10] = L11;
            uVar.f50900a = Math.max(uVar.f50900a, L11.f12597a);
            uVar2.f50900a = Math.max(uVar2.f50900a, L11.f12598b);
        }
        return o3.Q(uVar.f50900a, uVar2.f50900a, tVar, new C0473p(b0VarArr, list, o3, uVar, uVar2, this, 0));
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f6867b) + (this.f6866a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BoxMeasurePolicy(alignment=");
        sb2.append(this.f6866a);
        sb2.append(", propagateMinConstraints=");
        return AbstractC0032a.h(sb2, this.f6867b, ')');
    }
}
