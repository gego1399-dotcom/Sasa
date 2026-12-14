package r0;

import com.google.firebase.messaging.C2637g;
import dc.C2936u;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import mi.K0;
import oi.C4527c;
import p0.C4556a;
import y.C5253K;

/* loaded from: classes3.dex */
public abstract class n {

    /* renamed from: a, reason: collision with root package name */
    public static final K0 f54458a = new K0(9);

    /* renamed from: b, reason: collision with root package name */
    public static final C2637g f54459b = new C2637g(18);

    /* renamed from: c, reason: collision with root package name */
    public static final Object f54460c = new Object();

    /* renamed from: d, reason: collision with root package name */
    public static l f54461d;

    /* renamed from: e, reason: collision with root package name */
    public static long f54462e;

    /* renamed from: f, reason: collision with root package name */
    public static final C2936u f54463f;

    /* renamed from: g, reason: collision with root package name */
    public static final E6.m f54464g;

    /* renamed from: h, reason: collision with root package name */
    public static List f54465h;

    /* renamed from: i, reason: collision with root package name */
    public static List f54466i;

    /* renamed from: j, reason: collision with root package name */
    public static final C4676a f54467j;

    /* renamed from: k, reason: collision with root package name */
    public static final C4556a f54468k;

    /* JADX WARN: Type inference failed for: r5v0, types: [java.io.Serializable, long[]] */
    /* JADX WARN: Type inference failed for: r5v1, types: [int[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r5v2, types: [int[], java.io.Serializable] */
    static {
        l lVar = l.f54453e;
        f54461d = lVar;
        long j10 = 1;
        f54462e = j10 + j10;
        C2936u c2936u = new C2936u();
        c2936u.f42265c = new long[16];
        c2936u.f42266d = new int[16];
        ?? r5 = new int[16];
        int i10 = 0;
        while (i10 < 16) {
            int i11 = i10 + 1;
            r5[i10] = i11;
            i10 = i11;
        }
        c2936u.f42267e = r5;
        f54463f = c2936u;
        E6.m mVar = new E6.m();
        mVar.f4071b = new int[16];
        mVar.f4072c = new Zf.a[16];
        f54464g = mVar;
        f54465h = CollectionsKt.emptyList();
        f54466i = CollectionsKt.emptyList();
        long j11 = f54462e;
        f54462e = j10 + j11;
        C4676a c4676a = new C4676a(j11, lVar, null, new K0(8));
        f54461d = f54461d.t(c4676a.f54444b);
        f54467j = c4676a;
        f54468k = new C4556a(0);
    }

    public static final void a() {
        f(f54458a);
    }

    public static final Function1 b(Function1 function1, Function1 function12) {
        return (function1 == null || function12 == null || function1 == function12) ? function1 == null ? function12 : function1 : new C4527c(function1, function12, 2);
    }

    public static final HashMap c(long j10, C4677b c4677b, l lVar) {
        long[] jArr;
        l lVar2;
        long[] jArr2;
        l lVar3;
        int i10;
        x s6;
        long j11 = j10;
        C5253K x10 = c4677b.x();
        if (x10 != null) {
            l s10 = c4677b.d().t(c4677b.g()).s(c4677b.f54434j);
            Object[] objArr = x10.f57877b;
            long[] jArr3 = x10.f57876a;
            int length = jArr3.length - 2;
            if (length >= 0) {
                int i11 = 0;
                HashMap hashMap = null;
                while (true) {
                    long j12 = jArr3[i11];
                    if ((((~j12) << 7) & j12 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i12 = 8;
                        int i13 = 8 - ((~(i11 - length)) >>> 31);
                        int i14 = 0;
                        while (i14 < i13) {
                            if ((j12 & 255) < 128) {
                                v vVar = (v) objArr[(i11 << 3) + i14];
                                x n = vVar.n();
                                jArr2 = jArr3;
                                i10 = i12;
                                x s11 = s(n, j11, lVar);
                                if (s11 == null || (s6 = s(n, j11, s10)) == null || Intrinsics.areEqual(s11, s6)) {
                                    lVar3 = s10;
                                } else {
                                    lVar3 = s10;
                                    x s12 = s(n, c4677b.g(), c4677b.d());
                                    if (s12 == null) {
                                        r();
                                        throw null;
                                    }
                                    x f6 = vVar.f(s6, s11, s12);
                                    if (f6 == null) {
                                        return null;
                                    }
                                    if (hashMap == null) {
                                        hashMap = new HashMap();
                                    }
                                    hashMap.put(s11, f6);
                                    hashMap = hashMap;
                                }
                            } else {
                                jArr2 = jArr3;
                                lVar3 = s10;
                                i10 = i12;
                            }
                            j12 >>= i10;
                            i14++;
                            j11 = j10;
                            i12 = i10;
                            jArr3 = jArr2;
                            s10 = lVar3;
                        }
                        jArr = jArr3;
                        lVar2 = s10;
                        if (i13 != i12) {
                            return hashMap;
                        }
                    } else {
                        jArr = jArr3;
                        lVar2 = s10;
                    }
                    if (i11 == length) {
                        return hashMap;
                    }
                    i11++;
                    j11 = j10;
                    jArr3 = jArr;
                    s10 = lVar2;
                }
            }
        }
        return null;
    }

    public static final void d(AbstractC4681f abstractC4681f) {
        long j10;
        if (f54461d.r(abstractC4681f.g())) {
            return;
        }
        StringBuilder sb2 = new StringBuilder("Snapshot is not open: snapshotId=");
        sb2.append(abstractC4681f.g());
        sb2.append(", disposed=");
        sb2.append(abstractC4681f.f54445c);
        sb2.append(", applied=");
        C4677b c4677b = abstractC4681f instanceof C4677b ? (C4677b) abstractC4681f : null;
        sb2.append(c4677b != null ? Boolean.valueOf(c4677b.m) : "read-only");
        sb2.append(", lowestPin=");
        synchronized (f54460c) {
            C2936u c2936u = f54463f;
            j10 = c2936u.f42263a > 0 ? ((long[]) c2936u.f42265c)[0] : -1L;
        }
        sb2.append(j10);
        throw new IllegalStateException(sb2.toString().toString());
    }

    public static final l e(l lVar, long j10, long j11) {
        while (Intrinsics.f(j10, j11) < 0) {
            lVar = lVar.t(j10);
            j10++;
        }
        return lVar;
    }

    public static final Object f(Function1 function1) {
        C5253K c5253k;
        Object v10;
        C4676a c4676a = f54467j;
        synchronized (f54460c) {
            try {
                c5253k = c4676a.f54432h;
                if (c5253k != null) {
                    f54468k.addAndGet(1);
                }
                v10 = v(c4676a, function1);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (c5253k != null) {
            try {
                List list = f54465h;
                int size = list.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ((Function2) list.get(i10)).invoke(new j0.i(c5253k), c4676a);
                }
            } finally {
                f54468k.addAndGet(-1);
            }
        }
        synchronized (f54460c) {
            try {
                g();
                if (c5253k != null) {
                    Object[] objArr = c5253k.f57877b;
                    long[] jArr = c5253k.f57876a;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i11 = 0;
                        while (true) {
                            long j10 = jArr[i11];
                            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i12 = 8 - ((~(i11 - length)) >>> 31);
                                for (int i13 = 0; i13 < i12; i13++) {
                                    if ((255 & j10) < 128) {
                                        q((v) objArr[(i11 << 3) + i13]);
                                    }
                                    j10 >>= 8;
                                }
                                if (i12 != 8) {
                                    break;
                                }
                            }
                            if (i11 == length) {
                                break;
                            }
                            i11++;
                        }
                    }
                    Unit unit = Unit.INSTANCE;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        return v10;
    }

    public static final void g() {
        E6.m mVar = f54464g;
        int i10 = mVar.f4070a;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            if (i11 >= i10) {
                break;
            }
            Zf.a aVar = ((Zf.a[]) mVar.f4072c)[i11];
            Object obj = aVar != null ? aVar.get() : null;
            if (obj != null && p((v) obj)) {
                if (i12 != i11) {
                    ((Zf.a[]) mVar.f4072c)[i12] = aVar;
                    int[] iArr = (int[]) mVar.f4071b;
                    iArr[i12] = iArr[i11];
                }
                i12++;
            }
            i11++;
        }
        for (int i13 = i12; i13 < i10; i13++) {
            ((Zf.a[]) mVar.f4072c)[i13] = null;
            ((int[]) mVar.f4071b)[i13] = 0;
        }
        if (i12 != i10) {
            mVar.f4070a = i12;
        }
    }

    public static final AbstractC4681f h(AbstractC4681f abstractC4681f, Function1 function1, boolean z5) {
        boolean z6 = abstractC4681f instanceof C4677b;
        if (z6 || abstractC4681f == null) {
            return new z(z6 ? (C4677b) abstractC4681f : null, function1, null, false, z5);
        }
        return new C4675A(abstractC4681f, function1, false, z5);
    }

    public static final x i(x xVar) {
        x s6;
        AbstractC4681f k10 = k();
        x s10 = s(xVar, k10.g(), k10.d());
        if (s10 != null) {
            return s10;
        }
        synchronized (f54460c) {
            AbstractC4681f k11 = k();
            s6 = s(xVar, k11.g(), k11.d());
        }
        if (s6 != null) {
            return s6;
        }
        r();
        throw null;
    }

    public static final x j(x xVar, AbstractC4681f abstractC4681f) {
        x s6;
        x s10 = s(xVar, abstractC4681f.g(), abstractC4681f.d());
        if (s10 != null) {
            return s10;
        }
        synchronized (f54460c) {
            s6 = s(xVar, abstractC4681f.g(), abstractC4681f.d());
        }
        if (s6 != null) {
            return s6;
        }
        r();
        throw null;
    }

    public static final AbstractC4681f k() {
        AbstractC4681f abstractC4681f = (AbstractC4681f) f54459b.get();
        return abstractC4681f == null ? f54467j : abstractC4681f;
    }

    public static final Function1 l(Function1 function1, Function1 function12, boolean z5) {
        if (!z5) {
            function12 = null;
        }
        return (function1 == null || function12 == null || function1 == function12) ? function1 == null ? function12 : function1 : new C4527c(function1, function12, 1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0044, code lost:
    
        r3 = r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final r0.x m(r0.x r10, r0.v r11) {
        /*
            r0.x r0 = r11.n()
            long r1 = r0.n.f54462e
            dc.u r3 = r0.n.f54463f
            int r4 = r3.f42263a
            if (r4 <= 0) goto L14
            java.io.Serializable r1 = r3.f42265c
            long[] r1 = (long[]) r1
            r2 = 0
            r2 = r1[r2]
            r1 = r2
        L14:
            r3 = 1
            long r3 = (long) r3
            long r1 = r1 - r3
            r3 = 0
            r4 = r3
        L19:
            if (r0 == 0) goto L4b
            long r5 = r0.f54497a
            r7 = 0
            int r9 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r9 != 0) goto L24
            goto L44
        L24:
            int r7 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r7 == 0) goto L48
            int r7 = kotlin.jvm.internal.Intrinsics.f(r5, r1)
            if (r7 > 0) goto L48
            r0.l r7 = r0.l.f54453e
            boolean r5 = r7.r(r5)
            if (r5 != 0) goto L48
            if (r4 != 0) goto L3a
            r4 = r0
            goto L48
        L3a:
            long r1 = r0.f54497a
            long r5 = r4.f54497a
            int r1 = kotlin.jvm.internal.Intrinsics.f(r1, r5)
            if (r1 >= 0) goto L46
        L44:
            r3 = r0
            goto L4b
        L46:
            r3 = r4
            goto L4b
        L48:
            r0.x r0 = r0.f54498b
            goto L19
        L4b:
            r0 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            if (r3 == 0) goto L55
            r3.f54497a = r0
            return r3
        L55:
            r0.x r10 = r10.b(r0)
            r0.x r0 = r11.n()
            r10.f54498b = r0
            r11.r(r10)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: r0.n.m(r0.x, r0.v):r0.x");
    }

    public static final void n(AbstractC4681f abstractC4681f, v vVar) {
        abstractC4681f.t(abstractC4681f.h() + 1);
        Function1 i10 = abstractC4681f.i();
        if (i10 != null) {
            i10.invoke(vVar);
        }
    }

    public static final x o(x xVar, w wVar, AbstractC4681f abstractC4681f, x xVar2) {
        x m;
        if (abstractC4681f.f()) {
            abstractC4681f.n(wVar);
        }
        long g8 = abstractC4681f.g();
        if (xVar2.f54497a == g8) {
            return xVar2;
        }
        synchronized (f54460c) {
            m = m(xVar, wVar);
        }
        m.f54497a = g8;
        if (xVar2.f54497a != 1) {
            abstractC4681f.n(wVar);
        }
        return m;
    }

    public static final boolean p(v vVar) {
        x xVar;
        long j10 = f54462e;
        C2936u c2936u = f54463f;
        if (c2936u.f42263a > 0) {
            j10 = ((long[]) c2936u.f42265c)[0];
        }
        x xVar2 = null;
        x xVar3 = null;
        int i10 = 0;
        for (x n = vVar.n(); n != null; n = n.f54498b) {
            long j11 = n.f54497a;
            if (j11 != 0) {
                if (Intrinsics.f(j11, j10) >= 0) {
                    i10++;
                } else if (xVar2 == null) {
                    i10++;
                    xVar2 = n;
                } else {
                    if (Intrinsics.f(n.f54497a, xVar2.f54497a) < 0) {
                        xVar = xVar2;
                        xVar2 = n;
                    } else {
                        xVar = n;
                    }
                    if (xVar3 == null) {
                        xVar3 = vVar.n();
                        x xVar4 = xVar3;
                        while (true) {
                            if (xVar3 == null) {
                                xVar3 = xVar4;
                                break;
                            }
                            if (Intrinsics.f(xVar3.f54497a, j10) >= 0) {
                                break;
                            }
                            if (Intrinsics.f(xVar4.f54497a, xVar3.f54497a) < 0) {
                                xVar4 = xVar3;
                            }
                            xVar3 = xVar3.f54498b;
                        }
                    }
                    xVar2.f54497a = 0L;
                    xVar2.a(xVar3);
                    xVar2 = xVar;
                }
            }
        }
        return i10 > 1;
    }

    public static final void q(v vVar) {
        if (p(vVar)) {
            E6.m mVar = f54464g;
            int i10 = mVar.f4070a;
            int identityHashCode = System.identityHashCode(vVar);
            int i11 = -1;
            if (i10 > 0) {
                int i12 = mVar.f4070a - 1;
                int i13 = 0;
                while (true) {
                    if (i13 > i12) {
                        i11 = -(i13 + 1);
                        break;
                    }
                    int i14 = (i13 + i12) >>> 1;
                    int i15 = ((int[]) mVar.f4071b)[i14];
                    if (i15 < identityHashCode) {
                        i13 = i14 + 1;
                    } else if (i15 > identityHashCode) {
                        i12 = i14 - 1;
                    } else {
                        Zf.a aVar = ((Zf.a[]) mVar.f4072c)[i14];
                        if (vVar != (aVar != null ? aVar.get() : null)) {
                            for (int i16 = i14 - 1; -1 < i16 && ((int[]) mVar.f4071b)[i16] == identityHashCode; i16--) {
                                Zf.a aVar2 = ((Zf.a[]) mVar.f4072c)[i16];
                                if ((aVar2 != null ? aVar2.get() : null) == vVar) {
                                    i11 = i16;
                                    break;
                                }
                            }
                            i14++;
                            int i17 = mVar.f4070a;
                            while (true) {
                                if (i14 >= i17) {
                                    i11 = -(mVar.f4070a + 1);
                                    break;
                                } else {
                                    if (((int[]) mVar.f4071b)[i14] != identityHashCode) {
                                        i11 = -(i14 + 1);
                                        break;
                                    }
                                    Zf.a aVar3 = ((Zf.a[]) mVar.f4072c)[i14];
                                    if ((aVar3 != null ? aVar3.get() : null) == vVar) {
                                        break;
                                    } else {
                                        i14++;
                                    }
                                }
                            }
                        }
                        i11 = i14;
                    }
                }
                if (i11 >= 0) {
                    return;
                }
            }
            int i18 = -(i11 + 1);
            Zf.a[] aVarArr = (Zf.a[]) mVar.f4072c;
            int length = aVarArr.length;
            if (i10 == length) {
                int i19 = length * 2;
                Zf.a[] aVarArr2 = new Zf.a[i19];
                int[] iArr = new int[i19];
                int i20 = i18 + 1;
                System.arraycopy(aVarArr, i18, aVarArr2, i20, i10 - i18);
                System.arraycopy((Zf.a[]) mVar.f4072c, 0, aVarArr2, 0, i18);
                ArraysKt.v(i20, i18, (int[]) mVar.f4071b, iArr, i10);
                ArraysKt.z(0, i18, (int[]) mVar.f4071b, iArr, 6);
                mVar.f4072c = aVarArr2;
                mVar.f4071b = iArr;
            } else {
                int i21 = i18 + 1;
                System.arraycopy(aVarArr, i18, aVarArr, i21, i10 - i18);
                int[] iArr2 = (int[]) mVar.f4071b;
                ArraysKt.v(i21, i18, iArr2, iArr2, i10);
            }
            ((Zf.a[]) mVar.f4072c)[i18] = new Zf.a(vVar);
            ((int[]) mVar.f4071b)[i18] = identityHashCode;
            mVar.f4070a++;
        }
    }

    public static final void r() {
        throw new IllegalStateException("Reading a state that was created after the snapshot was taken or in a snapshot that has not yet been applied");
    }

    public static final x s(x xVar, long j10, l lVar) {
        x xVar2 = null;
        while (xVar != null) {
            long j11 = xVar.f54497a;
            if (j11 != 0 && Intrinsics.f(j11, j10) <= 0 && !lVar.r(j11) && (xVar2 == null || Intrinsics.f(xVar2.f54497a, xVar.f54497a) < 0)) {
                xVar2 = xVar;
            }
            xVar = xVar.f54498b;
        }
        if (xVar2 != null) {
            return xVar2;
        }
        return null;
    }

    public static final x t(x xVar, v vVar) {
        x s6;
        AbstractC4681f k10 = k();
        Function1 e10 = k10.e();
        if (e10 != null) {
            e10.invoke(vVar);
        }
        x s10 = s(xVar, k10.g(), k10.d());
        if (s10 != null) {
            return s10;
        }
        synchronized (f54460c) {
            AbstractC4681f k11 = k();
            x n = vVar.n();
            Intrinsics.b(n, "null cannot be cast to non-null type T of androidx.compose.runtime.snapshots.SnapshotKt.readable");
            s6 = s(n, k11.g(), k11.d());
            if (s6 == null) {
                r();
                throw null;
            }
        }
        return s6;
    }

    public static final void u(int i10) {
        C2936u c2936u = f54463f;
        int i11 = ((int[]) c2936u.f42267e)[i10];
        c2936u.b(i11, c2936u.f42263a - 1);
        c2936u.f42263a--;
        long[] jArr = (long[]) c2936u.f42265c;
        long j10 = jArr[i11];
        int i12 = i11;
        while (i12 > 0) {
            int i13 = ((i12 + 1) >> 1) - 1;
            if (Intrinsics.f(jArr[i13], j10) <= 0) {
                break;
            }
            c2936u.b(i13, i12);
            i12 = i13;
        }
        long[] jArr2 = (long[]) c2936u.f42265c;
        int i14 = c2936u.f42263a >> 1;
        while (i11 < i14) {
            int i15 = (i11 + 1) << 1;
            int i16 = i15 - 1;
            if (i15 < c2936u.f42263a && Intrinsics.f(jArr2[i15], jArr2[i16]) < 0) {
                if (Intrinsics.f(jArr2[i15], jArr2[i11]) >= 0) {
                    break;
                }
                c2936u.b(i15, i11);
                i11 = i15;
            } else {
                if (Intrinsics.f(jArr2[i16], jArr2[i11]) >= 0) {
                    break;
                }
                c2936u.b(i16, i11);
                i11 = i16;
            }
        }
        ((int[]) c2936u.f42267e)[i10] = c2936u.f42264b;
        c2936u.f42264b = i10;
    }

    public static final Object v(C4676a c4676a, Function1 function1) {
        long j10 = c4676a.f54444b;
        Object invoke = function1.invoke(f54461d.n(j10));
        long j11 = f54462e;
        f54462e = 1 + j11;
        l n = f54461d.n(j10);
        f54461d = n;
        c4676a.f54444b = j11;
        c4676a.f54443a = n;
        c4676a.f54431g = 0;
        c4676a.f54432h = null;
        c4676a.o();
        f54461d = f54461d.t(j11);
        return invoke;
    }

    public static final x w(x xVar, v vVar, AbstractC4681f abstractC4681f) {
        x s6;
        if (abstractC4681f.f()) {
            abstractC4681f.n(vVar);
        }
        long g8 = abstractC4681f.g();
        x s10 = s(xVar, g8, abstractC4681f.d());
        if (s10 == null) {
            r();
            throw null;
        }
        if (s10.f54497a == abstractC4681f.g()) {
            return s10;
        }
        synchronized (f54460c) {
            s6 = s(vVar.n(), g8, abstractC4681f.d());
            if (s6 == null) {
                r();
                throw null;
            }
            if (s6.f54497a != g8) {
                x m = m(s6, vVar);
                m.a(s6);
                m.f54497a = abstractC4681f.g();
                s6 = m;
            }
        }
        if (s10.f54497a != 1) {
            abstractC4681f.n(vVar);
        }
        return s6;
    }
}
