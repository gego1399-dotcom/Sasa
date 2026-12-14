package P2;

import C2.AbstractC0209b;
import C2.P;
import Fi.N;
import I2.V;
import I2.W;
import P4.y;
import android.net.Uri;
import android.os.Handler;
import android.util.SparseIntArray;
import androidx.media3.common.DrmInitData;
import c3.C1558b;
import c3.C1575t;
import c3.c0;
import c3.g0;
import c3.n0;
import d3.AbstractC2855f;
import h3.ExecutorC3544a;
import hd.AbstractC3588u;
import hd.J;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import k3.F;
import z2.C5387m;
import z2.D;
import z2.E;
import z2.S;

/* loaded from: classes3.dex */
public final class q implements g3.i, g3.m, g0, k3.p, c0 {

    /* renamed from: Z, reason: collision with root package name */
    public static final Set f12138Z = Collections.unmodifiableSet(new HashSet(Arrays.asList(1, 2, 5)));

    /* renamed from: A, reason: collision with root package name */
    public int f12139A;

    /* renamed from: B, reason: collision with root package name */
    public int f12140B;

    /* renamed from: C, reason: collision with root package name */
    public boolean f12141C;

    /* renamed from: D, reason: collision with root package name */
    public boolean f12142D;

    /* renamed from: E, reason: collision with root package name */
    public int f12143E;

    /* renamed from: F, reason: collision with root package name */
    public androidx.media3.common.b f12144F;

    /* renamed from: G, reason: collision with root package name */
    public androidx.media3.common.b f12145G;

    /* renamed from: H, reason: collision with root package name */
    public boolean f12146H;

    /* renamed from: I, reason: collision with root package name */
    public n0 f12147I;

    /* renamed from: J, reason: collision with root package name */
    public Set f12148J;

    /* renamed from: K, reason: collision with root package name */
    public int[] f12149K;

    /* renamed from: L, reason: collision with root package name */
    public int f12150L;

    /* renamed from: M, reason: collision with root package name */
    public boolean f12151M;

    /* renamed from: N, reason: collision with root package name */
    public boolean[] f12152N;

    /* renamed from: O, reason: collision with root package name */
    public boolean[] f12153O;

    /* renamed from: P, reason: collision with root package name */
    public long f12154P;

    /* renamed from: Q, reason: collision with root package name */
    public long f12155Q;

    /* renamed from: R, reason: collision with root package name */
    public boolean f12156R;

    /* renamed from: S, reason: collision with root package name */
    public boolean f12157S;

    /* renamed from: T, reason: collision with root package name */
    public boolean f12158T;

    /* renamed from: V, reason: collision with root package name */
    public boolean f12159V;

    /* renamed from: W, reason: collision with root package name */
    public long f12160W;

    /* renamed from: X, reason: collision with root package name */
    public DrmInitData f12161X;

    /* renamed from: Y, reason: collision with root package name */
    public j f12162Y;

    /* renamed from: a, reason: collision with root package name */
    public final String f12163a;

    /* renamed from: b, reason: collision with root package name */
    public final int f12164b;

    /* renamed from: c, reason: collision with root package name */
    public final N f12165c;

    /* renamed from: d, reason: collision with root package name */
    public final i f12166d;

    /* renamed from: e, reason: collision with root package name */
    public final g3.b f12167e;

    /* renamed from: f, reason: collision with root package name */
    public final androidx.media3.common.b f12168f;

    /* renamed from: g, reason: collision with root package name */
    public final O2.i f12169g;

    /* renamed from: h, reason: collision with root package name */
    public final O2.e f12170h;

    /* renamed from: i, reason: collision with root package name */
    public final x5.f f12171i;

    /* renamed from: j, reason: collision with root package name */
    public final g3.p f12172j;

    /* renamed from: k, reason: collision with root package name */
    public final O2.e f12173k;

    /* renamed from: l, reason: collision with root package name */
    public final int f12174l;
    public final R6.p m;
    public final ArrayList n;

    /* renamed from: o, reason: collision with root package name */
    public final List f12175o;

    /* renamed from: p, reason: collision with root package name */
    public final n f12176p;

    /* renamed from: q, reason: collision with root package name */
    public final n f12177q;

    /* renamed from: r, reason: collision with root package name */
    public final Handler f12178r;

    /* renamed from: s, reason: collision with root package name */
    public final ArrayList f12179s;

    /* renamed from: t, reason: collision with root package name */
    public final Map f12180t;
    public AbstractC2855f u;

    /* renamed from: v, reason: collision with root package name */
    public p[] f12181v;

    /* renamed from: w, reason: collision with root package name */
    public int[] f12182w;

    /* renamed from: x, reason: collision with root package name */
    public final HashSet f12183x;

    /* renamed from: y, reason: collision with root package name */
    public final SparseIntArray f12184y;

    /* renamed from: z, reason: collision with root package name */
    public o f12185z;

    /* JADX WARN: Type inference failed for: r2v13, types: [P2.n] */
    /* JADX WARN: Type inference failed for: r2v14, types: [P2.n] */
    public q(String str, int i10, N n, i iVar, Map map, g3.b bVar, long j10, androidx.media3.common.b bVar2, O2.i iVar2, O2.e eVar, x5.f fVar, O2.e eVar2, int i11, ExecutorC3544a executorC3544a) {
        this.f12163a = str;
        this.f12164b = i10;
        this.f12165c = n;
        this.f12166d = iVar;
        this.f12180t = map;
        this.f12167e = bVar;
        this.f12168f = bVar2;
        this.f12169g = iVar2;
        this.f12170h = eVar;
        this.f12171i = fVar;
        this.f12173k = eVar2;
        this.f12174l = i11;
        this.f12172j = executorC3544a != null ? new g3.p(executorC3544a) : new g3.p("Loader:HlsSampleStreamWrapper");
        final int i12 = 0;
        R6.p pVar = new R6.p(5, (byte) 0);
        pVar.f13781c = null;
        pVar.f13780b = false;
        pVar.f13782d = null;
        this.m = pVar;
        this.f12182w = new int[0];
        Set set = f12138Z;
        this.f12183x = new HashSet(set.size());
        this.f12184y = new SparseIntArray(set.size());
        this.f12181v = new p[0];
        this.f12153O = new boolean[0];
        this.f12152N = new boolean[0];
        ArrayList arrayList = new ArrayList();
        this.n = arrayList;
        this.f12175o = Collections.unmodifiableList(arrayList);
        this.f12179s = new ArrayList();
        this.f12176p = new Runnable(this) { // from class: P2.n

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ q f12128b;

            {
                this.f12128b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (i12) {
                    case 0:
                        this.f12128b.F();
                        break;
                    default:
                        q qVar = this.f12128b;
                        qVar.f12141C = true;
                        qVar.F();
                        break;
                }
            }
        };
        final int i13 = 1;
        this.f12177q = new Runnable(this) { // from class: P2.n

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ q f12128b;

            {
                this.f12128b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (i13) {
                    case 0:
                        this.f12128b.F();
                        break;
                    default:
                        q qVar = this.f12128b;
                        qVar.f12141C = true;
                        qVar.F();
                        break;
                }
            }
        };
        this.f12178r = P.q(null);
        this.f12154P = j10;
        this.f12155Q = j10;
    }

    public static int D(int i10) {
        if (i10 == 1) {
            return 2;
        }
        if (i10 != 2) {
            return i10 != 3 ? 0 : 1;
        }
        return 3;
    }

    public static k3.m w(int i10, int i11) {
        AbstractC0209b.g("HlsSampleStreamWrapper", "Unmapped track with id " + i10 + " of type " + i11);
        return new k3.m();
    }

    public static androidx.media3.common.b z(androidx.media3.common.b bVar, androidx.media3.common.b bVar2, boolean z5) {
        String c2;
        if (bVar == null) {
            return bVar2;
        }
        String str = bVar.f21807k;
        String str2 = bVar2.n;
        int i10 = E.i(str2);
        if (P.w(i10, str) == 1) {
            c2 = P.x(i10, str);
            str2 = E.e(c2);
        } else {
            c2 = E.c(str, str2);
        }
        C5387m a2 = bVar2.a();
        a2.f58915a = bVar.f21797a;
        a2.f58916b = bVar.f21798b;
        a2.f58917c = J.D(bVar.f21799c);
        a2.f58918d = bVar.f21800d;
        a2.f58919e = bVar.f21801e;
        a2.f58920f = bVar.f21802f;
        a2.f58922h = z5 ? bVar.f21804h : -1;
        a2.f58923i = z5 ? bVar.f21805i : -1;
        a2.f58924j = c2;
        if (i10 == 2) {
            a2.f58932t = bVar.u;
            a2.u = bVar.f21815v;
            a2.f58935x = bVar.f21818y;
        }
        if (str2 != null) {
            a2.m = E.p(str2);
        }
        int i11 = bVar.f21786F;
        if (i11 != -1 && i10 == 1) {
            a2.f58905E = i11;
        }
        D d7 = bVar.f21808l;
        if (d7 != null) {
            D d8 = bVar2.f21808l;
            if (d8 != null) {
                d7 = d8.b(d7);
            }
            a2.f58925k = d7;
        }
        return new androidx.media3.common.b(a2);
    }

    public final void A(int i10) {
        ArrayList arrayList;
        y.x(!this.f12172j.d());
        while (true) {
            arrayList = this.n;
            if (i10 >= arrayList.size()) {
                i10 = -1;
                break;
            } else if (n(i10)) {
                break;
            } else {
                i10++;
            }
        }
        if (i10 == -1) {
            return;
        }
        long j10 = C().f41771h;
        j jVar = (j) arrayList.get(i10);
        P.W(i10, arrayList.size(), arrayList);
        for (int i11 = 0; i11 < this.f12181v.length; i11++) {
            this.f12181v[i11].n(jVar.f(i11));
        }
        if (arrayList.isEmpty()) {
            this.f12155Q = this.f12154P;
        } else {
            ((j) AbstractC3588u.i(arrayList)).f12077J = true;
        }
        this.f12158T = false;
        this.f12173k.i(this.f12139A, jVar.f41770g, j10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [P2.p[]] */
    /* JADX WARN: Type inference failed for: r1v1, types: [P2.p[]] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [k3.F] */
    /* JADX WARN: Type inference failed for: r5v4, types: [P2.p, c3.d0] */
    /* JADX WARN: Type inference failed for: r5v6, types: [k3.m] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    @Override // k3.p
    public final F B(int i10, int i11) {
        Integer valueOf = Integer.valueOf(i11);
        Set set = f12138Z;
        boolean contains = set.contains(valueOf);
        HashSet hashSet = this.f12183x;
        SparseIntArray sparseIntArray = this.f12184y;
        ?? r5 = 0;
        r5 = 0;
        if (contains) {
            y.k(set.contains(Integer.valueOf(i11)));
            int i12 = sparseIntArray.get(i11, -1);
            if (i12 != -1) {
                if (hashSet.add(Integer.valueOf(i11))) {
                    this.f12182w[i12] = i10;
                }
                r5 = this.f12182w[i12] == i10 ? this.f12181v[i12] : w(i10, i11);
            }
        } else {
            int i13 = 0;
            while (true) {
                ?? r12 = this.f12181v;
                if (i13 >= r12.length) {
                    break;
                }
                if (this.f12182w[i13] == i10) {
                    r5 = r12[i13];
                    break;
                }
                i13++;
            }
        }
        if (r5 == 0) {
            if (this.f12159V) {
                return w(i10, i11);
            }
            int length = this.f12181v.length;
            boolean z5 = i11 == 1 || i11 == 2;
            r5 = new p(this.f12167e, this.f12169g, this.f12170h, this.f12180t);
            r5.f23432t = this.f12154P;
            if (z5) {
                r5.f12137I = this.f12161X;
                r5.f23437z = true;
            }
            long j10 = this.f12160W;
            if (r5.f23413F != j10) {
                r5.f23413F = j10;
                r5.f23437z = true;
            }
            if (this.f12162Y != null) {
                r5.f23410C = r6.f12080k;
            }
            r5.f23420f = this;
            int i14 = length + 1;
            int[] copyOf = Arrays.copyOf(this.f12182w, i14);
            this.f12182w = copyOf;
            copyOf[length] = i10;
            p[] pVarArr = this.f12181v;
            String str = P.f2293a;
            ?? copyOf2 = Arrays.copyOf(pVarArr, pVarArr.length + 1);
            copyOf2[pVarArr.length] = r5;
            this.f12181v = (p[]) copyOf2;
            boolean[] copyOf3 = Arrays.copyOf(this.f12153O, i14);
            this.f12153O = copyOf3;
            copyOf3[length] = z5;
            this.f12151M |= z5;
            hashSet.add(Integer.valueOf(i11));
            sparseIntArray.append(i11, length);
            if (D(i11) > D(this.f12139A)) {
                this.f12140B = length;
                this.f12139A = i11;
            }
            this.f12152N = Arrays.copyOf(this.f12152N, i14);
        }
        if (i11 != 5) {
            return r5;
        }
        if (this.f12185z == null) {
            this.f12185z = new o(r5, this.f12174l);
        }
        return this.f12185z;
    }

    public final j C() {
        return (j) j0.f.d(1, this.n);
    }

    public final boolean E() {
        return this.f12155Q != -9223372036854775807L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void F() {
        int i10;
        if (!this.f12146H && this.f12149K == null && this.f12141C) {
            int i11 = 0;
            for (p pVar : this.f12181v) {
                if (pVar.w() == null) {
                    return;
                }
            }
            n0 n0Var = this.f12147I;
            if (n0Var != null) {
                int i12 = n0Var.f23489a;
                int[] iArr = new int[i12];
                this.f12149K = iArr;
                Arrays.fill(iArr, -1);
                for (int i13 = 0; i13 < i12; i13++) {
                    int i14 = 0;
                    while (true) {
                        p[] pVarArr = this.f12181v;
                        if (i14 < pVarArr.length) {
                            androidx.media3.common.b w6 = pVarArr[i14].w();
                            w6.getClass();
                            androidx.media3.common.b bVar = this.f12147I.a(i13).f58810d[0];
                            String str = w6.n;
                            String str2 = bVar.n;
                            int i15 = E.i(str);
                            if (i15 == 3) {
                                if (Objects.equals(str, str2)) {
                                    if ((!"application/cea-608".equals(str) && !"application/cea-708".equals(str)) || w6.f21791K == bVar.f21791K) {
                                        break;
                                    }
                                } else {
                                    continue;
                                }
                                i14++;
                            } else if (i15 == E.i(str2)) {
                                break;
                            } else {
                                i14++;
                            }
                        }
                    }
                    this.f12149K[i13] = i14;
                }
                Iterator it = this.f12179s.iterator();
                while (it.hasNext()) {
                    ((m) it.next()).b();
                }
                return;
            }
            int length = this.f12181v.length;
            int i16 = 0;
            int i17 = -1;
            int i18 = -2;
            while (true) {
                int i19 = 1;
                if (i16 >= length) {
                    break;
                }
                androidx.media3.common.b w10 = this.f12181v[i16].w();
                w10.getClass();
                String str3 = w10.n;
                if (E.o(str3)) {
                    i19 = 2;
                } else if (!E.k(str3)) {
                    i19 = E.n(str3) ? 3 : -2;
                }
                if (D(i19) > D(i18)) {
                    i17 = i16;
                    i18 = i19;
                } else if (i19 == i18 && i17 != -1) {
                    i17 = -1;
                }
                i16++;
            }
            S s6 = this.f12166d.f12057h;
            int i20 = s6.f58807a;
            this.f12150L = -1;
            this.f12149K = new int[length];
            for (int i21 = 0; i21 < length; i21++) {
                this.f12149K[i21] = i21;
            }
            S[] sArr = new S[length];
            int i22 = 0;
            while (i22 < length) {
                androidx.media3.common.b w11 = this.f12181v[i22].w();
                w11.getClass();
                String str4 = this.f12163a;
                androidx.media3.common.b bVar2 = this.f12168f;
                if (i22 == i17) {
                    androidx.media3.common.b[] bVarArr = new androidx.media3.common.b[i20];
                    for (int i23 = i11; i23 < i20; i23++) {
                        androidx.media3.common.b bVar3 = s6.f58810d[i23];
                        if (i18 == 1 && bVar2 != null) {
                            bVar3 = bVar3.d(bVar2);
                        }
                        bVarArr[i23] = i20 == 1 ? w11.d(bVar3) : z(bVar3, w11, true);
                    }
                    sArr[i22] = new S(str4, bVarArr);
                    this.f12150L = i22;
                    i10 = 0;
                } else {
                    if (i18 != 2 || !E.k(w11.n)) {
                        bVar2 = null;
                    }
                    StringBuilder o3 = j0.f.o(str4, ":muxed:");
                    o3.append(i22 < i17 ? i22 : i22 - 1);
                    i10 = 0;
                    sArr[i22] = new S(o3.toString(), z(bVar2, w11, false));
                }
                i22++;
                i11 = i10;
            }
            int i24 = i11;
            this.f12147I = x(sArr);
            y.x(this.f12148J == null ? 1 : i24);
            this.f12148J = Collections.EMPTY_SET;
            this.f12142D = true;
            this.f12165c.w();
        }
    }

    public final void G() {
        this.f12172j.a();
        i iVar = this.f12166d;
        C1558b c1558b = iVar.n;
        if (c1558b != null) {
            throw c1558b;
        }
        Uri uri = iVar.f12062o;
        if (uri == null || !uri.equals(iVar.f12063p)) {
            return;
        }
        R2.c cVar = iVar.f12056g;
        R2.b bVar = (R2.b) cVar.f13250d.get(iVar.f12062o);
        bVar.f13235b.a();
        IOException iOException = bVar.f13243j;
        if (iOException != null) {
            throw iOException;
        }
    }

    public final void H(S[] sArr, int... iArr) {
        this.f12147I = x(sArr);
        this.f12148J = new HashSet();
        for (int i10 : iArr) {
            this.f12148J.add(this.f12147I.a(i10));
        }
        this.f12150L = 0;
        this.f12178r.post(new A2.b(13, this.f12165c));
        this.f12142D = true;
    }

    public final void I() {
        for (p pVar : this.f12181v) {
            pVar.E(this.f12156R);
        }
        this.f12156R = false;
    }

    public final boolean J(long j10, boolean z5) {
        j jVar;
        boolean z6;
        boolean G5;
        this.f12154P = j10;
        if (E()) {
            this.f12155Q = j10;
            return true;
        }
        boolean z10 = this.f12166d.f12064q;
        ArrayList arrayList = this.n;
        if (z10) {
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                jVar = (j) arrayList.get(i10);
                if (jVar.f41770g == j10) {
                    break;
                }
            }
        }
        jVar = null;
        if (this.f12141C && !z5 && !arrayList.isEmpty()) {
            int length = this.f12181v.length;
            for (int i11 = 0; i11 < length; i11++) {
                p pVar = this.f12181v[i11];
                if (jVar != null) {
                    G5 = pVar.F(jVar.f(i11));
                } else {
                    long d7 = d();
                    G5 = pVar.G(j10, d7 == Long.MIN_VALUE || j10 < d7);
                }
                if (!G5 && (this.f12153O[i11] || !this.f12151M)) {
                    z6 = false;
                    break;
                }
            }
            z6 = true;
            if (z6) {
                return false;
            }
        }
        this.f12155Q = j10;
        this.f12158T = false;
        arrayList.clear();
        g3.p pVar2 = this.f12172j;
        if (!pVar2.d()) {
            pVar2.f45188c = null;
            I();
            return true;
        }
        if (this.f12141C) {
            for (p pVar3 : this.f12181v) {
                pVar3.k();
            }
        }
        pVar2.b();
        return true;
    }

    @Override // c3.c0
    public final void a() {
        this.f12178r.post(this.f12176p);
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0356  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x03b8  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0428  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0400  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x03a3  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x02dc  */
    @Override // c3.g0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean c(I2.W r75) {
        /*
            Method dump skipped, instructions count: 1343
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: P2.q.c(I2.W):boolean");
    }

    @Override // c3.g0
    public final long d() {
        if (E()) {
            return this.f12155Q;
        }
        if (this.f12158T) {
            return Long.MIN_VALUE;
        }
        return C().f41771h;
    }

    @Override // g3.i
    public final void e(g3.l lVar, long j10, long j11, int i10) {
        C1575t c1575t;
        AbstractC2855f abstractC2855f = (AbstractC2855f) lVar;
        if (i10 == 0) {
            long j12 = abstractC2855f.f41764a;
            c1575t = new C1575t(j10, abstractC2855f.f41765b);
        } else {
            long j13 = abstractC2855f.f41764a;
            F2.l lVar2 = abstractC2855f.f41765b;
            F2.D d7 = abstractC2855f.f41772i;
            c1575t = new C1575t(lVar2, d7.f4793c, d7.f4794d, j10, j11, d7.f4792b);
        }
        this.f12173k.h(c1575t, abstractC2855f.f41766c, this.f12164b, abstractC2855f.f41767d, abstractC2855f.f41768e, abstractC2855f.f41769f, abstractC2855f.f41770g, abstractC2855f.f41771h, i10);
    }

    @Override // c3.g0
    public final boolean isLoading() {
        return this.f12172j.d();
    }

    @Override // g3.m
    public final void j() {
        for (p pVar : this.f12181v) {
            pVar.D();
        }
    }

    public final void m() {
        y.x(this.f12142D);
        this.f12147I.getClass();
        this.f12148J.getClass();
    }

    public final boolean n(int i10) {
        int i11 = i10;
        while (true) {
            ArrayList arrayList = this.n;
            if (i11 >= arrayList.size()) {
                j jVar = (j) arrayList.get(i10);
                for (int i12 = 0; i12 < this.f12181v.length; i12++) {
                    if (this.f12181v[i12].t() > jVar.f(i12)) {
                        return false;
                    }
                }
                return true;
            }
            if (((j) arrayList.get(i11)).f12079L) {
                return false;
            }
            i11++;
        }
    }

    @Override // g3.i
    public final g3.j o(g3.l lVar, long j10, long j11, IOException iOException, int i10) {
        boolean z5;
        g3.j jVar;
        int i11;
        AbstractC2855f abstractC2855f = (AbstractC2855f) lVar;
        boolean z6 = abstractC2855f instanceof j;
        if (z6 && !((j) abstractC2855f).g() && (iOException instanceof F2.y) && ((i11 = ((F2.y) iOException).f4887c) == 410 || i11 == 404)) {
            return g3.p.f45183d;
        }
        long j12 = abstractC2855f.f41772i.f4792b;
        F2.l lVar2 = abstractC2855f.f41765b;
        F2.D d7 = abstractC2855f.f41772i;
        C1575t c1575t = new C1575t(lVar2, d7.f4793c, d7.f4794d, j10, j11, j12);
        P.e0(abstractC2855f.f41770g);
        P.e0(abstractC2855f.f41771h);
        C3.h hVar = new C3.h(i10, 9, iOException);
        i iVar = this.f12166d;
        g3.h s6 = kc.d.s(iVar.f12065r);
        this.f12171i.getClass();
        S3.f f6 = x5.f.f(s6, hVar);
        if (f6 == null || f6.f14990b != 2) {
            z5 = false;
        } else {
            long j13 = f6.f14989a;
            f3.t tVar = iVar.f12065r;
            z5 = tVar.h(tVar.l(iVar.f12057h.a(abstractC2855f.f41767d)), j13);
        }
        if (z5) {
            if (z6 && j12 == 0) {
                ArrayList arrayList = this.n;
                y.x(((j) arrayList.remove(arrayList.size() - 1)) == abstractC2855f);
                if (arrayList.isEmpty()) {
                    this.f12155Q = this.f12154P;
                } else {
                    ((j) AbstractC3588u.i(arrayList)).f12077J = true;
                }
            }
            jVar = g3.p.f45184e;
        } else {
            long i12 = x5.f.i(hVar);
            jVar = i12 != -9223372036854775807L ? new g3.j(0, i12) : g3.p.f45185f;
        }
        g3.j jVar2 = jVar;
        boolean a2 = jVar2.a();
        this.f12173k.f(c1575t, abstractC2855f.f41766c, this.f12164b, abstractC2855f.f41767d, abstractC2855f.f41768e, abstractC2855f.f41769f, abstractC2855f.f41770g, abstractC2855f.f41771h, iOException, !a2);
        if (!a2) {
            this.u = null;
        }
        if (z5) {
            if (!this.f12142D) {
                V v10 = new V();
                v10.f7105a = this.f12154P;
                c(new W(v10));
                return jVar2;
            }
            this.f12165c.j(this);
        }
        return jVar2;
    }

    @Override // g3.i
    public final void p(g3.l lVar, long j10, long j11, boolean z5) {
        AbstractC2855f abstractC2855f = (AbstractC2855f) lVar;
        this.u = null;
        long j12 = abstractC2855f.f41764a;
        F2.l lVar2 = abstractC2855f.f41765b;
        F2.D d7 = abstractC2855f.f41772i;
        C1575t c1575t = new C1575t(lVar2, d7.f4793c, d7.f4794d, j10, j11, d7.f4792b);
        this.f12171i.getClass();
        this.f12173k.c(c1575t, abstractC2855f.f41766c, this.f12164b, abstractC2855f.f41767d, abstractC2855f.f41768e, abstractC2855f.f41769f, abstractC2855f.f41770g, abstractC2855f.f41771h);
        if (z5) {
            return;
        }
        if (E() || this.f12143E == 0) {
            I();
        }
        if (this.f12143E > 0) {
            this.f12165c.j(this);
        }
    }

    @Override // k3.p
    public final void q(k3.y yVar) {
    }

    @Override // c3.g0
    public final long s() {
        if (this.f12158T) {
            return Long.MIN_VALUE;
        }
        if (E()) {
            return this.f12155Q;
        }
        long j10 = this.f12154P;
        j C9 = C();
        if (!C9.f12075H) {
            ArrayList arrayList = this.n;
            C9 = arrayList.size() > 1 ? (j) j0.f.d(2, arrayList) : null;
        }
        if (C9 != null) {
            j10 = Math.max(j10, C9.f41771h);
        }
        if (this.f12141C) {
            for (p pVar : this.f12181v) {
                j10 = Math.max(j10, pVar.q());
            }
        }
        return j10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // g3.i
    public final void t(g3.l lVar, long j10, long j11) {
        AbstractC2855f abstractC2855f = (AbstractC2855f) lVar;
        this.u = null;
        if (abstractC2855f instanceof e) {
            e eVar = (e) abstractC2855f;
            byte[] bArr = eVar.f12040j;
            i iVar = this.f12166d;
            iVar.m = bArr;
            N n = iVar.f12059j;
            Uri uri = eVar.f41765b.f4842a;
            byte[] bArr2 = eVar.f12042l;
            bArr2.getClass();
            d dVar = (d) n.f5207b;
            uri.getClass();
        }
        long j12 = abstractC2855f.f41764a;
        F2.l lVar2 = abstractC2855f.f41765b;
        F2.D d7 = abstractC2855f.f41772i;
        C1575t c1575t = new C1575t(lVar2, d7.f4793c, d7.f4794d, j10, j11, d7.f4792b);
        this.f12171i.getClass();
        this.f12173k.e(c1575t, abstractC2855f.f41766c, this.f12164b, abstractC2855f.f41767d, abstractC2855f.f41768e, abstractC2855f.f41769f, abstractC2855f.f41770g, abstractC2855f.f41771h);
        if (this.f12142D) {
            this.f12165c.j(this);
            return;
        }
        V v10 = new V();
        v10.f7105a = this.f12154P;
        c(new W(v10));
    }

    @Override // c3.g0
    public final void v(long j10) {
        g3.p pVar = this.f12172j;
        if (pVar.c() || E()) {
            return;
        }
        boolean d7 = pVar.d();
        i iVar = this.f12166d;
        List list = this.f12175o;
        if (d7) {
            this.u.getClass();
            if (iVar.n != null ? false : iVar.f12065r.m(j10, this.u, list)) {
                pVar.b();
                return;
            }
            return;
        }
        int size = list.size();
        while (size > 0 && iVar.b((j) list.get(size - 1)) == 2) {
            size--;
        }
        if (size < list.size()) {
            A(size);
        }
        int size2 = (iVar.n != null || iVar.f12065r.length() < 2) ? list.size() : iVar.f12065r.q(j10, list);
        if (size2 < this.n.size()) {
            A(size2);
        }
    }

    public final n0 x(S[] sArr) {
        for (int i10 = 0; i10 < sArr.length; i10++) {
            S s6 = sArr[i10];
            androidx.media3.common.b[] bVarArr = new androidx.media3.common.b[s6.f58807a];
            for (int i11 = 0; i11 < s6.f58807a; i11++) {
                androidx.media3.common.b bVar = s6.f58810d[i11];
                int d7 = this.f12169g.d(bVar);
                C5387m a2 = bVar.a();
                a2.f58914N = d7;
                bVarArr[i11] = new androidx.media3.common.b(a2);
            }
            sArr[i10] = new S(s6.f58808b, bVarArr);
        }
        return new n0(sArr);
    }

    @Override // k3.p
    public final void y() {
        this.f12159V = true;
        this.f12178r.post(this.f12177q);
    }
}
