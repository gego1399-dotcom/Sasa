package A;

import B.AbstractC0130d;
import B.C0149m0;
import B.Q0;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import t0.C4822c;
import t0.C4828i;

/* loaded from: classes3.dex */
public abstract class Z {

    /* renamed from: a, reason: collision with root package name */
    public static final Q0 f89a = new Q0(G.f25i, G.f26j);

    /* renamed from: b, reason: collision with root package name */
    public static final C0149m0 f90b = AbstractC0130d.i(400.0f, null, 5);

    /* renamed from: c, reason: collision with root package name */
    public static final C0149m0 f91c;

    /* renamed from: d, reason: collision with root package name */
    public static final C0149m0 f92d;

    static {
        long j10 = 1;
        long j11 = (j10 & 4294967295L) | (j10 << 32);
        f91c = AbstractC0130d.i(400.0f, new q1.n(j11), 1);
        f92d = AbstractC0130d.i(400.0f, new q1.r(j11), 1);
    }

    public static e0 a(C0149m0 c0149m0, int i10) {
        if ((i10 & 1) != 0) {
            long j10 = 1;
            c0149m0 = AbstractC0130d.i(400.0f, new q1.r((j10 & 4294967295L) | (j10 << 32)), 1);
        }
        G g8 = G.m;
        C4828i c4828i = C4822c.f54982l;
        return new e0(new u0((g0) null, new O(Intrinsics.areEqual(c4828i, C4822c.f54980j) ? C4822c.f54972b : Intrinsics.areEqual(c4828i, c4828i) ? C4822c.f54978h : C4822c.f54975e, new Y(0, g8), c0149m0), (l0) null, (LinkedHashMap) null, 59));
    }

    public static e0 b(B.A a2, int i10) {
        if ((i10 & 1) != 0) {
            a2 = AbstractC0130d.i(400.0f, null, 5);
        }
        return new e0(new u0(new g0(a2), (O) null, (l0) null, (LinkedHashMap) null, 62));
    }

    public static f0 c(B.A a2, int i10) {
        if ((i10 & 1) != 0) {
            a2 = AbstractC0130d.i(400.0f, null, 5);
        }
        return new f0(new u0(new g0(a2), (O) null, (l0) null, (LinkedHashMap) null, 62));
    }

    public static f0 d(C0149m0 c0149m0, int i10) {
        if ((i10 & 1) != 0) {
            long j10 = 1;
            c0149m0 = AbstractC0130d.i(400.0f, new q1.r((j10 & 4294967295L) | (j10 << 32)), 1);
        }
        G g8 = G.f29o;
        C4828i c4828i = C4822c.f54982l;
        return new f0(new u0((g0) null, new O(Intrinsics.areEqual(c4828i, C4822c.f54980j) ? C4822c.f54972b : Intrinsics.areEqual(c4828i, c4828i) ? C4822c.f54978h : C4822c.f54975e, new Y(1, g8), c0149m0), (l0) null, (LinkedHashMap) null, 59));
    }
}
