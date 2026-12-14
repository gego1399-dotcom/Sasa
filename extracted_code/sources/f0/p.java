package f0;

import A.C0043l;
import F.EnumC0338i0;
import M0.C0585d;
import Q0.O;
import Q0.b0;
import h0.H0;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import nl.C4452c;
import q1.C4631c;
import t0.AbstractC4836q;

/* loaded from: classes3.dex */
public final class p extends AbstractC4836q implements S0.C {

    /* renamed from: o, reason: collision with root package name */
    public C3245m f44372o;

    /* renamed from: p, reason: collision with root package name */
    public Function2 f44373p;

    /* renamed from: q, reason: collision with root package name */
    public EnumC0338i0 f44374q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f44375r;

    @Override // t0.AbstractC4836q
    public final void D0() {
        this.f44375r = false;
    }

    @Override // S0.C
    public final Q0.N c(O o3, Q0.L l10, long j10) {
        b0 L10 = l10.L(j10);
        if (!o3.B() || !this.f44375r) {
            Pair pair = (Pair) this.f44373p.invoke(new q1.r((L10.f12598b & 4294967295L) | (L10.f12597a << 32)), new C4631c(j10));
            C3245m c3245m = this.f44372o;
            v vVar = (v) pair.getFirst();
            Object second = pair.getSecond();
            if (!Intrinsics.areEqual(c3245m.d(), vVar)) {
                ((H0) c3245m.m).setValue(vVar);
                u uVar = c3245m.f44362e;
                C0585d c0585d = new C0585d(29, c3245m, second);
                C4452c c4452c = uVar.f44398b;
                boolean tryLock = c4452c.tryLock();
                if (tryLock) {
                    try {
                        c0585d.invoke();
                    } finally {
                        c4452c.c(null);
                    }
                }
                if (!tryLock) {
                    c3245m.i(second);
                }
            }
        }
        this.f44375r = o3.B() || this.f44375r;
        return o3.Q(L10.f12597a, L10.f12598b, kotlin.collections.t.f50853a, new C0043l(o3, this, L10, 7));
    }
}
