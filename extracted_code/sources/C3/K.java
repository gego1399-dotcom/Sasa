package c3;

import I2.v0;
import a4.C1123a;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import z2.C5387m;

/* loaded from: classes3.dex */
public final class K implements InterfaceC1548A, InterfaceC1581z {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC1548A[] f23277a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean[] f23278b;

    /* renamed from: c, reason: collision with root package name */
    public final IdentityHashMap f23279c;

    /* renamed from: d, reason: collision with root package name */
    public final C1123a f23280d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f23281e = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    public final HashMap f23282f = new HashMap();

    /* renamed from: g, reason: collision with root package name */
    public InterfaceC1581z f23283g;

    /* renamed from: h, reason: collision with root package name */
    public n0 f23284h;

    /* renamed from: i, reason: collision with root package name */
    public InterfaceC1548A[] f23285i;

    /* renamed from: j, reason: collision with root package name */
    public C1570n f23286j;

    public K(C1123a c1123a, long[] jArr, InterfaceC1548A... interfaceC1548AArr) {
        this.f23280d = c1123a;
        this.f23277a = interfaceC1548AArr;
        c1123a.getClass();
        hd.F f6 = hd.J.f46228b;
        hd.l0 l0Var = hd.l0.f46302e;
        this.f23286j = new C1570n(l0Var, l0Var);
        this.f23279c = new IdentityHashMap();
        this.f23285i = new InterfaceC1548A[0];
        this.f23278b = new boolean[interfaceC1548AArr.length];
        for (int i10 = 0; i10 < interfaceC1548AArr.length; i10++) {
            long j10 = jArr[i10];
            if (j10 != 0) {
                this.f23278b[i10] = true;
                this.f23277a[i10] = new l0(interfaceC1548AArr[i10], j10);
            }
        }
    }

    @Override // c3.InterfaceC1548A
    public final long b(long j10, v0 v0Var) {
        InterfaceC1548A[] interfaceC1548AArr = this.f23285i;
        return (interfaceC1548AArr.length > 0 ? interfaceC1548AArr[0] : this.f23277a[0]).b(j10, v0Var);
    }

    @Override // c3.g0
    public final boolean c(I2.W w6) {
        ArrayList arrayList = this.f23281e;
        if (arrayList.isEmpty()) {
            return this.f23286j.c(w6);
        }
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((InterfaceC1548A) arrayList.get(i10)).c(w6);
        }
        return false;
    }

    @Override // c3.g0
    public final long d() {
        return this.f23286j.d();
    }

    @Override // c3.InterfaceC1548A
    public final long f(long j10) {
        long f6 = this.f23285i[0].f(j10);
        int i10 = 1;
        while (true) {
            InterfaceC1548A[] interfaceC1548AArr = this.f23285i;
            if (i10 >= interfaceC1548AArr.length) {
                return f6;
            }
            if (interfaceC1548AArr[i10].f(f6) != f6) {
                throw new IllegalStateException("Unexpected child seekToUs result.");
            }
            i10++;
        }
    }

    @Override // c3.InterfaceC1548A
    public final long h() {
        long j10 = -9223372036854775807L;
        for (InterfaceC1548A interfaceC1548A : this.f23285i) {
            long h6 = interfaceC1548A.h();
            if (h6 != -9223372036854775807L) {
                if (j10 == -9223372036854775807L) {
                    for (InterfaceC1548A interfaceC1548A2 : this.f23285i) {
                        if (interfaceC1548A2 == interfaceC1548A) {
                            break;
                        }
                        if (interfaceC1548A2.f(h6) != h6) {
                            throw new IllegalStateException("Unexpected child seekToUs result.");
                        }
                    }
                    j10 = h6;
                } else if (h6 != j10) {
                    throw new IllegalStateException("Conflicting discontinuities.");
                }
            } else if (j10 != -9223372036854775807L && interfaceC1548A.f(j10) != j10) {
                throw new IllegalStateException("Unexpected child seekToUs result.");
            }
        }
        return j10;
    }

    @Override // c3.InterfaceC1548A
    public final long i(f3.t[] tVarArr, boolean[] zArr, e0[] e0VarArr, boolean[] zArr2, long j10) {
        IdentityHashMap identityHashMap;
        int[] iArr;
        int[] iArr2 = new int[tVarArr.length];
        int[] iArr3 = new int[tVarArr.length];
        int i10 = 0;
        int i11 = 0;
        while (true) {
            int length = tVarArr.length;
            identityHashMap = this.f23279c;
            if (i11 >= length) {
                break;
            }
            e0 e0Var = e0VarArr[i11];
            Integer num = e0Var == null ? null : (Integer) identityHashMap.get(e0Var);
            iArr2[i11] = num == null ? -1 : num.intValue();
            f3.t tVar = tVarArr[i11];
            if (tVar != null) {
                String str = tVar.n().f58808b;
                iArr3[i11] = Integer.parseInt(str.substring(0, str.indexOf(":")));
            } else {
                iArr3[i11] = -1;
            }
            i11++;
        }
        identityHashMap.clear();
        int length2 = tVarArr.length;
        e0[] e0VarArr2 = new e0[length2];
        e0[] e0VarArr3 = new e0[tVarArr.length];
        f3.t[] tVarArr2 = new f3.t[tVarArr.length];
        InterfaceC1548A[] interfaceC1548AArr = this.f23277a;
        ArrayList arrayList = new ArrayList(interfaceC1548AArr.length);
        long j11 = j10;
        int i12 = 0;
        while (i12 < interfaceC1548AArr.length) {
            int i13 = i10;
            while (i13 < tVarArr.length) {
                e0VarArr3[i13] = iArr2[i13] == i12 ? e0VarArr[i13] : null;
                if (iArr3[i13] == i12) {
                    f3.t tVar2 = tVarArr[i13];
                    tVar2.getClass();
                    iArr = iArr2;
                    z2.S s6 = (z2.S) this.f23282f.get(tVar2.n());
                    s6.getClass();
                    tVarArr2[i13] = new J(tVar2, s6);
                } else {
                    iArr = iArr2;
                    tVarArr2[i13] = null;
                }
                i13++;
                iArr2 = iArr;
            }
            int[] iArr4 = iArr2;
            InterfaceC1548A[] interfaceC1548AArr2 = interfaceC1548AArr;
            int i14 = i12;
            long i15 = interfaceC1548AArr2[i12].i(tVarArr2, zArr, e0VarArr3, zArr2, j11);
            if (i14 == 0) {
                j11 = i15;
            } else if (i15 != j11) {
                throw new IllegalStateException("Children enabled at different positions.");
            }
            boolean z5 = false;
            for (int i16 = 0; i16 < tVarArr.length; i16++) {
                if (iArr3[i16] == i14) {
                    e0 e0Var2 = e0VarArr3[i16];
                    e0Var2.getClass();
                    e0VarArr2[i16] = e0VarArr3[i16];
                    identityHashMap.put(e0Var2, Integer.valueOf(i14));
                    z5 = true;
                } else if (iArr4[i16] == i14) {
                    P4.y.x(e0VarArr3[i16] == null);
                }
            }
            if (z5) {
                arrayList.add(interfaceC1548AArr2[i14]);
            }
            i12 = i14 + 1;
            interfaceC1548AArr = interfaceC1548AArr2;
            iArr2 = iArr4;
            i10 = 0;
        }
        int i17 = i10;
        System.arraycopy(e0VarArr2, i17, e0VarArr, i17, length2);
        this.f23285i = (InterfaceC1548A[]) arrayList.toArray(new InterfaceC1548A[i17]);
        AbstractList b0 = A2.k.b0(arrayList, new H3.a(6));
        this.f23280d.getClass();
        this.f23286j = new C1570n(arrayList, b0);
        return j11;
    }

    @Override // c3.g0
    public final boolean isLoading() {
        return this.f23286j.isLoading();
    }

    @Override // c3.f0
    public final void j(g0 g0Var) {
        InterfaceC1581z interfaceC1581z = this.f23283g;
        interfaceC1581z.getClass();
        interfaceC1581z.j(this);
    }

    @Override // c3.InterfaceC1548A
    public final void k(InterfaceC1581z interfaceC1581z, long j10) {
        this.f23283g = interfaceC1581z;
        ArrayList arrayList = this.f23281e;
        InterfaceC1548A[] interfaceC1548AArr = this.f23277a;
        Collections.addAll(arrayList, interfaceC1548AArr);
        for (InterfaceC1548A interfaceC1548A : interfaceC1548AArr) {
            interfaceC1548A.k(this, j10);
        }
    }

    @Override // c3.InterfaceC1548A
    public final void l() {
        for (InterfaceC1548A interfaceC1548A : this.f23277a) {
            interfaceC1548A.l();
        }
    }

    @Override // c3.InterfaceC1581z
    public final void o(InterfaceC1548A interfaceC1548A) {
        ArrayList arrayList = this.f23281e;
        arrayList.remove(interfaceC1548A);
        if (arrayList.isEmpty()) {
            InterfaceC1548A[] interfaceC1548AArr = this.f23277a;
            int i10 = 0;
            for (InterfaceC1548A interfaceC1548A2 : interfaceC1548AArr) {
                i10 += interfaceC1548A2.r().f23489a;
            }
            z2.S[] sArr = new z2.S[i10];
            int i11 = 0;
            for (int i12 = 0; i12 < interfaceC1548AArr.length; i12++) {
                n0 r5 = interfaceC1548AArr[i12].r();
                int i13 = r5.f23489a;
                int i14 = 0;
                while (i14 < i13) {
                    z2.S a2 = r5.a(i14);
                    int i15 = a2.f58807a;
                    androidx.media3.common.b[] bVarArr = new androidx.media3.common.b[i15];
                    for (int i16 = 0; i16 < i15; i16++) {
                        androidx.media3.common.b bVar = a2.f58810d[i16];
                        C5387m a10 = bVar.a();
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(i12);
                        sb2.append(":");
                        String str = bVar.f21797a;
                        if (str == null) {
                            str = "";
                        }
                        sb2.append(str);
                        a10.f58915a = sb2.toString();
                        bVarArr[i16] = new androidx.media3.common.b(a10);
                    }
                    z2.S s6 = new z2.S(i12 + ":" + a2.f58808b, bVarArr);
                    this.f23282f.put(s6, a2);
                    sArr[i11] = s6;
                    i14++;
                    i11++;
                }
            }
            this.f23284h = new n0(sArr);
            InterfaceC1581z interfaceC1581z = this.f23283g;
            interfaceC1581z.getClass();
            interfaceC1581z.o(this);
        }
    }

    @Override // c3.InterfaceC1548A
    public final n0 r() {
        n0 n0Var = this.f23284h;
        n0Var.getClass();
        return n0Var;
    }

    @Override // c3.g0
    public final long s() {
        return this.f23286j.s();
    }

    @Override // c3.InterfaceC1548A
    public final void u(long j10, boolean z5) {
        for (InterfaceC1548A interfaceC1548A : this.f23285i) {
            interfaceC1548A.u(j10, z5);
        }
    }

    @Override // c3.g0
    public final void v(long j10) {
        this.f23286j.v(j10);
    }
}
