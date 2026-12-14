package f3;

import C2.AbstractC0209b;
import C2.I;
import C2.P;
import android.os.SystemClock;
import com.google.android.recaptcha.internal.C2406d5;
import hd.AbstractC3588u;
import hd.E;
import hd.J;
import hd.g0;
import hd.h0;
import hd.j0;
import hd.l0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.TreeMap;
import z2.S;

/* renamed from: f3.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3261b extends AbstractC3262c {

    /* renamed from: g, reason: collision with root package name */
    public final g3.d f44418g;

    /* renamed from: h, reason: collision with root package name */
    public final long f44419h;

    /* renamed from: i, reason: collision with root package name */
    public final long f44420i;

    /* renamed from: j, reason: collision with root package name */
    public final long f44421j;

    /* renamed from: k, reason: collision with root package name */
    public final int f44422k;

    /* renamed from: l, reason: collision with root package name */
    public final int f44423l;
    public final float m;
    public final float n;

    /* renamed from: o, reason: collision with root package name */
    public final J f44424o;

    /* renamed from: p, reason: collision with root package name */
    public final I f44425p;

    /* renamed from: q, reason: collision with root package name */
    public float f44426q;

    /* renamed from: r, reason: collision with root package name */
    public int f44427r;

    /* renamed from: s, reason: collision with root package name */
    public int f44428s;

    /* renamed from: t, reason: collision with root package name */
    public long f44429t;
    public d3.m u;

    public C3261b(S s6, int[] iArr, g3.d dVar, long j10, long j11, long j12, J j13) {
        super(0, s6, iArr);
        if (j12 < j10) {
            AbstractC0209b.g("AdaptiveTrackSelection", "Adjusting minDurationToRetainAfterDiscardMs to be at least minDurationForQualityIncreaseMs");
            j12 = j10;
        }
        this.f44418g = dVar;
        this.f44419h = j10 * 1000;
        this.f44420i = j11 * 1000;
        this.f44421j = j12 * 1000;
        this.f44422k = 1279;
        this.f44423l = 719;
        this.m = 0.7f;
        this.n = 0.75f;
        this.f44424o = J.D(j13);
        this.f44425p = I.f2278a;
        this.f44426q = 1.0f;
        this.f44428s = 0;
        this.f44429t = -9223372036854775807L;
    }

    public static l0 v(r[] rVarArr) {
        int i10;
        long j10;
        int i11;
        int[] iArr;
        int i12;
        ArrayList arrayList = new ArrayList();
        int i13 = 0;
        int i14 = 0;
        while (true) {
            i10 = 1;
            if (i14 >= rVarArr.length) {
                break;
            }
            r rVar = rVarArr[i14];
            if (rVar == null || rVar.f44526b.length <= 1) {
                arrayList.add(null);
            } else {
                E z5 = J.z();
                z5.b(new C3260a(0L, 0L));
                arrayList.add(z5);
            }
            i14++;
        }
        int length = rVarArr.length;
        long[][] jArr = new long[length][];
        int i15 = 0;
        while (true) {
            j10 = -1;
            if (i15 >= rVarArr.length) {
                break;
            }
            r rVar2 = rVarArr[i15];
            if (rVar2 == null) {
                jArr[i15] = new long[0];
            } else {
                int[] iArr2 = rVar2.f44526b;
                jArr[i15] = new long[iArr2.length];
                for (int i16 = 0; i16 < iArr2.length; i16++) {
                    long j11 = rVar2.f44525a.f58810d[iArr2[i16]].f21806j;
                    long[] jArr2 = jArr[i15];
                    if (j11 == -1) {
                        j11 = 0;
                    }
                    jArr2[i16] = j11;
                }
                Arrays.sort(jArr[i15]);
            }
            i15++;
        }
        int[] iArr3 = new int[length];
        long[] jArr3 = new long[length];
        for (int i17 = 0; i17 < length; i17++) {
            long[] jArr4 = jArr[i17];
            jArr3[i17] = jArr4.length == 0 ? 0L : jArr4[0];
        }
        w(arrayList, jArr3);
        Vb.c.i(2, "expectedValuesPerKey");
        TreeMap treeMap = new TreeMap(j0.f46294a);
        g0 g0Var = new g0();
        h0 h0Var = new h0(treeMap);
        h0Var.f46290f = g0Var;
        int i18 = 0;
        while (i18 < length) {
            long[] jArr5 = jArr[i18];
            if (jArr5.length <= i10) {
                i11 = i13;
                i12 = i10;
                iArr = iArr3;
            } else {
                int length2 = jArr5.length;
                double[] dArr = new double[length2];
                int i19 = i13;
                while (true) {
                    long[] jArr6 = jArr[i18];
                    i11 = i13;
                    double d7 = 0.0d;
                    if (i19 >= jArr6.length) {
                        break;
                    }
                    int i20 = i10;
                    int[] iArr4 = iArr3;
                    long j12 = jArr6[i19];
                    if (j12 != j10) {
                        d7 = Math.log(j12);
                    }
                    dArr[i19] = d7;
                    i19++;
                    i10 = i20;
                    i13 = i11;
                    iArr3 = iArr4;
                }
                int i21 = i10;
                iArr = iArr3;
                int i22 = length2 - 1;
                double d8 = dArr[i22] - dArr[i11];
                int i23 = i11;
                while (i23 < i22) {
                    double d10 = dArr[i23];
                    i23++;
                    Double valueOf = Double.valueOf(d8 == 0.0d ? 1.0d : (((d10 + dArr[i23]) * 0.5d) - dArr[i11]) / d8);
                    int i24 = i21;
                    Integer valueOf2 = Integer.valueOf(i18);
                    Collection collection = (Collection) h0Var.f46288d.get(valueOf);
                    if (collection == null) {
                        Collection g8 = h0Var.g();
                        if (!g8.add(valueOf2)) {
                            throw new AssertionError("New Collection violated the Collection spec");
                        }
                        h0Var.f46289e++;
                        h0Var.f46288d.put(valueOf, g8);
                    } else if (collection.add(valueOf2)) {
                        h0Var.f46289e++;
                    }
                    i21 = i24;
                }
                i12 = i21;
            }
            i18++;
            i13 = i11;
            iArr3 = iArr;
            i10 = i12;
            j10 = -1;
        }
        int i25 = i13;
        int[] iArr5 = iArr3;
        Collection collection2 = h0Var.f46307b;
        if (collection2 == null) {
            collection2 = new C2406d5(1, h0Var);
            h0Var.f46307b = collection2;
        }
        J D10 = J.D(collection2);
        for (int i26 = i25; i26 < D10.size(); i26++) {
            int intValue = ((Integer) D10.get(i26)).intValue();
            int i27 = iArr5[intValue] + 1;
            iArr5[intValue] = i27;
            jArr3[intValue] = jArr[intValue][i27];
            w(arrayList, jArr3);
        }
        for (int i28 = i25; i28 < rVarArr.length; i28++) {
            if (arrayList.get(i28) != null) {
                jArr3[i28] = jArr3[i28] * 2;
            }
        }
        w(arrayList, jArr3);
        E z6 = J.z();
        for (int i29 = i25; i29 < arrayList.size(); i29++) {
            E e10 = (E) arrayList.get(i29);
            z6.b(e10 == null ? l0.f46302e : e10.g());
        }
        return z6.g();
    }

    public static void w(ArrayList arrayList, long[] jArr) {
        long j10 = 0;
        for (long j11 : jArr) {
            j10 += j11;
        }
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            E e10 = (E) arrayList.get(i10);
            if (e10 != null) {
                e10.b(new C3260a(j10, jArr[i10]));
            }
        }
    }

    public static long y(List list) {
        if (!list.isEmpty()) {
            d3.m mVar = (d3.m) AbstractC3588u.i(list);
            long j10 = mVar.f41770g;
            if (j10 != -9223372036854775807L) {
                long j11 = mVar.f41771h;
                if (j11 != -9223372036854775807L) {
                    return j11 - j10;
                }
            }
        }
        return -9223372036854775807L;
    }

    @Override // f3.t
    public final void b(long j10, long j11, long j12, List list, d3.n[] nVarArr) {
        long y6;
        this.f44425p.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        int i10 = this.f44427r;
        if (i10 >= nVarArr.length || !nVarArr[i10].next()) {
            int length = nVarArr.length;
            int i11 = 0;
            while (true) {
                if (i11 >= length) {
                    y6 = y(list);
                    break;
                }
                d3.n nVar = nVarArr[i11];
                if (nVar.next()) {
                    y6 = nVar.d() - nVar.c();
                    break;
                }
                i11++;
            }
        } else {
            d3.n nVar2 = nVarArr[this.f44427r];
            y6 = nVar2.d() - nVar2.c();
        }
        int i12 = this.f44428s;
        if (i12 == 0) {
            this.f44428s = 1;
            this.f44427r = x(elapsedRealtime);
            return;
        }
        int i13 = this.f44427r;
        int c2 = list.isEmpty() ? -1 : c(((d3.m) AbstractC3588u.i(list)).f41767d);
        if (c2 != -1) {
            i12 = ((d3.m) AbstractC3588u.i(list)).f41768e;
            i13 = c2;
        }
        int x10 = x(elapsedRealtime);
        if (x10 != i13 && !a(i13, elapsedRealtime)) {
            androidx.media3.common.b[] bVarArr = this.f44433d;
            androidx.media3.common.b bVar = bVarArr[i13];
            androidx.media3.common.b bVar2 = bVarArr[x10];
            long j13 = this.f44419h;
            if (j12 != -9223372036854775807L) {
                j13 = Math.min((long) ((y6 != -9223372036854775807L ? j12 - y6 : j12) * this.n), j13);
            }
            int i14 = bVar2.f21806j;
            int i15 = bVar.f21806j;
            if ((i14 > i15 && j11 < j13) || (i14 < i15 && j11 >= this.f44420i)) {
                x10 = i13;
            }
        }
        if (x10 != i13) {
            i12 = 3;
        }
        this.f44428s = i12;
        this.f44427r = x10;
    }

    @Override // f3.t
    public final int d() {
        return this.f44427r;
    }

    @Override // f3.AbstractC3262c, f3.t
    public final void g() {
        this.u = null;
    }

    @Override // f3.AbstractC3262c, f3.t
    public final void i(float f6) {
        this.f44426q = f6;
    }

    @Override // f3.t
    public final Object j() {
        return null;
    }

    @Override // f3.AbstractC3262c, f3.t
    public final void p() {
        this.f44429t = -9223372036854775807L;
        this.u = null;
    }

    @Override // f3.AbstractC3262c, f3.t
    public final int q(long j10, List list) {
        int i10;
        int i11;
        this.f44425p.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j11 = this.f44429t;
        if (j11 != -9223372036854775807L && elapsedRealtime - j11 < 1000 && (list.isEmpty() || ((d3.m) AbstractC3588u.i(list)).equals(this.u))) {
            return list.size();
        }
        this.f44429t = elapsedRealtime;
        this.u = list.isEmpty() ? null : (d3.m) AbstractC3588u.i(list);
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        long F5 = P.F(this.f44426q, ((d3.m) list.get(size - 1)).f41770g - j10);
        long j12 = this.f44421j;
        if (F5 >= j12) {
            y(list);
            androidx.media3.common.b bVar = this.f44433d[x(elapsedRealtime)];
            for (int i12 = 0; i12 < size; i12++) {
                d3.m mVar = (d3.m) list.get(i12);
                androidx.media3.common.b bVar2 = mVar.f41767d;
                if (P.F(this.f44426q, mVar.f41770g - j10) >= j12 && bVar2.f21806j < bVar.f21806j && (i10 = bVar2.f21815v) != -1 && i10 <= this.f44423l && (i11 = bVar2.u) != -1 && i11 <= this.f44422k && i10 < bVar.f21815v) {
                    return i12;
                }
            }
        }
        return size;
    }

    @Override // f3.t
    public final int t() {
        return this.f44428s;
    }

    public final int x(long j10) {
        long c2 = (long) (((long) (this.f44418g.c() * this.m)) / this.f44426q);
        J j11 = this.f44424o;
        if (!j11.isEmpty()) {
            int i10 = 1;
            while (i10 < j11.size() - 1 && ((C3260a) j11.get(i10)).f44416a < c2) {
                i10++;
            }
            C3260a c3260a = (C3260a) j11.get(i10 - 1);
            C3260a c3260a2 = (C3260a) j11.get(i10);
            long j12 = c3260a.f44416a;
            long j13 = c3260a.f44417b;
            c2 = ((long) (((c2 - j12) / (c3260a2.f44416a - j12)) * (c3260a2.f44417b - j13))) + j13;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < this.f44431b; i12++) {
            if (j10 == Long.MIN_VALUE || !a(i12, j10)) {
                if (this.f44433d[i12].f21806j <= c2) {
                    return i12;
                }
                i11 = i12;
            }
        }
        return i11;
    }
}
