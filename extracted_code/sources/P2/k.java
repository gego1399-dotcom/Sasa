package P2;

import C2.P;
import F2.F;
import Fi.N;
import I2.V;
import I2.W;
import I2.v0;
import P4.y;
import a4.C1123a;
import android.net.Uri;
import android.util.SparseArray;
import androidx.media3.common.StreamKey;
import androidx.room.I;
import c3.C1570n;
import c3.InterfaceC1548A;
import c3.InterfaceC1581z;
import c3.n0;
import hd.AbstractC3588u;
import hd.J;
import hd.l0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import z2.C5387m;
import z2.D;
import z2.E;
import z2.S;

/* loaded from: classes3.dex */
public final class k implements InterfaceC1548A, R2.t {

    /* renamed from: a, reason: collision with root package name */
    public final c f12093a;

    /* renamed from: b, reason: collision with root package name */
    public final R2.c f12094b;

    /* renamed from: c, reason: collision with root package name */
    public final N f12095c;

    /* renamed from: d, reason: collision with root package name */
    public final F f12096d;

    /* renamed from: e, reason: collision with root package name */
    public final O2.i f12097e;

    /* renamed from: f, reason: collision with root package name */
    public final O2.e f12098f;

    /* renamed from: g, reason: collision with root package name */
    public final x5.f f12099g;

    /* renamed from: h, reason: collision with root package name */
    public final O2.e f12100h;

    /* renamed from: i, reason: collision with root package name */
    public final g3.b f12101i;

    /* renamed from: j, reason: collision with root package name */
    public final IdentityHashMap f12102j;

    /* renamed from: k, reason: collision with root package name */
    public final u f12103k;

    /* renamed from: l, reason: collision with root package name */
    public final C1123a f12104l;
    public final boolean m;
    public final int n;

    /* renamed from: o, reason: collision with root package name */
    public final J2.i f12105o;

    /* renamed from: p, reason: collision with root package name */
    public final N f12106p = new N(29, this);

    /* renamed from: q, reason: collision with root package name */
    public InterfaceC1581z f12107q;

    /* renamed from: r, reason: collision with root package name */
    public int f12108r;

    /* renamed from: s, reason: collision with root package name */
    public n0 f12109s;

    /* renamed from: t, reason: collision with root package name */
    public q[] f12110t;
    public q[] u;

    /* renamed from: v, reason: collision with root package name */
    public int[][] f12111v;

    /* renamed from: w, reason: collision with root package name */
    public int f12112w;

    /* renamed from: x, reason: collision with root package name */
    public C1570n f12113x;

    public k(c cVar, R2.c cVar2, N n, F f6, O2.i iVar, O2.e eVar, x5.f fVar, O2.e eVar2, g3.b bVar, C1123a c1123a, boolean z5, int i10, J2.i iVar2) {
        this.f12093a = cVar;
        this.f12094b = cVar2;
        this.f12095c = n;
        this.f12096d = f6;
        this.f12097e = iVar;
        this.f12098f = eVar;
        this.f12099g = fVar;
        this.f12100h = eVar2;
        this.f12101i = bVar;
        this.f12104l = c1123a;
        this.m = z5;
        this.n = i10;
        this.f12105o = iVar2;
        c1123a.getClass();
        hd.F f10 = J.f46228b;
        l0 l0Var = l0.f46302e;
        this.f12113x = new C1570n(l0Var, l0Var);
        this.f12102j = new IdentityHashMap();
        this.f12103k = new u(0, (byte) 0);
        this.f12110t = new q[0];
        this.u = new q[0];
        this.f12111v = new int[0][];
    }

    public static androidx.media3.common.b m(androidx.media3.common.b bVar, androidx.media3.common.b bVar2, boolean z5) {
        D d7;
        int i10;
        String str;
        String str2;
        J j10;
        int i11;
        int i12;
        String str3;
        hd.F f6 = J.f46228b;
        l0 l0Var = l0.f46302e;
        if (bVar2 != null) {
            str2 = bVar2.f21807k;
            d7 = bVar2.f21808l;
            i11 = bVar2.f21786F;
            i10 = bVar2.f21801e;
            i12 = bVar2.f21802f;
            str = bVar2.f21800d;
            str3 = bVar2.f21798b;
            j10 = bVar2.f21799c;
        } else {
            String x10 = P.x(1, bVar.f21807k);
            d7 = bVar.f21808l;
            if (z5) {
                i11 = bVar.f21786F;
                i10 = bVar.f21801e;
                i12 = bVar.f21802f;
                str = bVar.f21800d;
                str3 = bVar.f21798b;
                str2 = x10;
                j10 = bVar.f21799c;
            } else {
                i10 = 0;
                str = null;
                str2 = x10;
                j10 = l0Var;
                i11 = -1;
                i12 = 0;
                str3 = null;
            }
        }
        String e10 = E.e(str2);
        int i13 = z5 ? bVar.f21804h : -1;
        int i14 = z5 ? bVar.f21805i : -1;
        C5387m c5387m = new C5387m();
        c5387m.f58915a = bVar.f21797a;
        c5387m.f58916b = str3;
        c5387m.f58917c = J.D(j10);
        c5387m.f58926l = E.p(bVar.m);
        c5387m.m = E.p(e10);
        c5387m.f58924j = str2;
        c5387m.f58925k = d7;
        c5387m.f58922h = i13;
        c5387m.f58923i = i14;
        c5387m.f58905E = i11;
        c5387m.f58919e = i10;
        c5387m.f58920f = i12;
        c5387m.f58918d = str;
        return new androidx.media3.common.b(c5387m);
    }

    @Override // R2.t
    public final void a() {
        for (q qVar : this.f12110t) {
            g3.p pVar = qVar.f12172j;
            i iVar = qVar.f12166d;
            ArrayList arrayList = qVar.n;
            if (!arrayList.isEmpty()) {
                j jVar = (j) AbstractC3588u.i(arrayList);
                int b7 = iVar.b(jVar);
                int i10 = jVar.f12082o;
                if (b7 == 1) {
                    if (!jVar.g()) {
                        y.x(i10 != -1);
                        R2.l a2 = iVar.f12056g.a(false, iVar.f12054e[iVar.f12057h.a(jVar.f41767d)]);
                        a2.getClass();
                        J j10 = a2.f13332r;
                        int i11 = (int) (jVar.f41809j - a2.f13327k);
                        jVar.f12078K = i11 < 0 ? 0L : ((R2.g) (i11 < j10.size() ? ((R2.i) j10.get(i11)).m : a2.f13333s).get(i10)).f13306c;
                    }
                } else if (b7 == 0) {
                    qVar.f12178r.post(new Aa.c(25, qVar, jVar));
                } else if (b7 == 2 && !qVar.f12158T && pVar.d()) {
                    pVar.b();
                }
            }
        }
        this.f12107q.j(this);
    }

    @Override // c3.InterfaceC1548A
    public final long b(long j10, v0 v0Var) {
        q[] qVarArr = this.u;
        int length = qVarArr.length;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                break;
            }
            q qVar = qVarArr[i10];
            if (qVar.f12139A == 2) {
                i iVar = qVar.f12166d;
                R2.c cVar = iVar.f12056g;
                int d7 = iVar.f12065r.d();
                Uri[] uriArr = iVar.f12054e;
                R2.l a2 = (d7 >= uriArr.length || d7 == -1) ? null : cVar.a(true, uriArr[iVar.f12065r.r()]);
                if (a2 != null) {
                    J j11 = a2.f13332r;
                    if (!j11.isEmpty()) {
                        long j12 = a2.f13324h - cVar.n;
                        long j13 = j10 - j12;
                        int d8 = P.d(j11, Long.valueOf(j13), true);
                        long j14 = ((R2.i) j11.get(d8)).f13308e;
                        return v0Var.a(j13, j14, (!a2.f13357c || d8 == j11.size() - 1) ? j14 : ((R2.i) j11.get(d8 + 1)).f13308e) + j12;
                    }
                }
            } else {
                i10++;
            }
        }
        return j10;
    }

    @Override // c3.g0
    public final boolean c(W w6) {
        if (this.f12109s != null) {
            return this.f12113x.c(w6);
        }
        for (q qVar : this.f12110t) {
            if (!qVar.f12142D) {
                V v10 = new V();
                v10.f7105a = qVar.f12154P;
                qVar.c(new W(v10));
            }
        }
        return false;
    }

    @Override // c3.g0
    public final long d() {
        return this.f12113x.d();
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x007f, code lost:
    
        if ((r4 == null ? R2.b.a(r4, r13) : false) == false) goto L40;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0052 A[SYNTHETIC] */
    @Override // R2.t
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean e(android.net.Uri r17, C3.h r18, boolean r19) {
        /*
            r16 = this;
            r0 = r16
            r1 = r17
            P2.q[] r2 = r0.f12110t
            int r3 = r2.length
            r6 = 0
            r7 = 1
        L9:
            if (r6 >= r3) goto L87
            r8 = r2[r6]
            P2.i r9 = r8.f12166d
            android.net.Uri[] r10 = r9.f12054e
            boolean r11 = C2.P.m(r10, r1)
            if (r11 != 0) goto L1c
            r8 = r18
        L19:
            r4 = 1
            goto L83
        L1c:
            r11 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r19 != 0) goto L3e
            x5.f r8 = r8.f12171i
            f3.t r13 = r9.f12065r
            g3.h r13 = kc.d.s(r13)
            r8.getClass()
            r8 = r18
            S3.f r13 = x5.f.f(r13, r8)
            if (r13 == 0) goto L40
            int r14 = r13.f14990b
            r15 = 2
            if (r14 != r15) goto L40
            long r13 = r13.f14989a
            goto L41
        L3e:
            r8 = r18
        L40:
            r13 = r11
        L41:
            r15 = 0
        L42:
            int r4 = r10.length
            r5 = -1
            if (r15 >= r4) goto L52
            r4 = r10[r15]
            boolean r4 = r4.equals(r1)
            if (r4 == 0) goto L4f
            goto L53
        L4f:
            int r15 = r15 + 1
            goto L42
        L52:
            r15 = r5
        L53:
            if (r15 != r5) goto L56
            goto L81
        L56:
            f3.t r4 = r9.f12065r
            int r4 = r4.l(r15)
            if (r4 != r5) goto L5f
            goto L81
        L5f:
            r9.f12062o = r1
            int r5 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            if (r5 == 0) goto L82
            f3.t r5 = r9.f12065r
            boolean r4 = r5.h(r4, r13)
            if (r4 == 0) goto L82
            R2.c r4 = r9.f12056g
            java.util.HashMap r4 = r4.f13250d
            java.lang.Object r4 = r4.get(r1)
            R2.b r4 = (R2.b) r4
            if (r4 == 0) goto L7e
            boolean r4 = R2.b.a(r4, r13)
            goto L7f
        L7e:
            r4 = 0
        L7f:
            if (r4 == 0) goto L82
        L81:
            goto L19
        L82:
            r4 = 0
        L83:
            r7 = r7 & r4
            int r6 = r6 + 1
            goto L9
        L87:
            c3.z r1 = r0.f12107q
            r1.j(r0)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: P2.k.e(android.net.Uri, C3.h, boolean):boolean");
    }

    @Override // c3.InterfaceC1548A
    public final long f(long j10) {
        q[] qVarArr = this.u;
        if (qVarArr.length > 0) {
            boolean J10 = qVarArr[0].J(j10, false);
            int i10 = 1;
            while (true) {
                q[] qVarArr2 = this.u;
                if (i10 >= qVarArr2.length) {
                    break;
                }
                qVarArr2[i10].J(j10, J10);
                i10++;
            }
            if (J10) {
                ((SparseArray) this.f12103k.f12196b).clear();
            }
        }
        return j10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v2, types: [int] */
    /* JADX WARN: Type inference failed for: r14v8 */
    @Override // c3.InterfaceC1548A
    public final List g(ArrayList arrayList) {
        int[] iArr;
        n0 n0Var;
        int i10;
        k kVar = this;
        R2.o oVar = kVar.f12094b.f13256j;
        oVar.getClass();
        List list = oVar.f13348e;
        boolean isEmpty = list.isEmpty();
        boolean z5 = !isEmpty;
        int i11 = 0;
        if (isEmpty) {
            iArr = new int[0];
            n0Var = n0.f23488d;
            i10 = 0;
        } else {
            q qVar = kVar.f12110t[0];
            iArr = kVar.f12111v[0];
            qVar.m();
            n0Var = qVar.f12147I;
            i10 = qVar.f12150L;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        boolean z6 = false;
        boolean z10 = false;
        while (it.hasNext()) {
            f3.t tVar = (f3.t) it.next();
            S n = tVar.n();
            int b7 = n0Var.b(n);
            if (b7 == -1) {
                ?? r14 = z5;
                while (true) {
                    q[] qVarArr = kVar.f12110t;
                    if (r14 < qVarArr.length) {
                        q qVar2 = qVarArr[r14];
                        qVar2.m();
                        n0 n0Var2 = qVar2.f12147I;
                        int b8 = n0Var2.b(n);
                        if (b8 != -1) {
                            int i12 = n0Var2.a(b8).f58809c != 1 ? 2 : 1;
                            int[] iArr2 = kVar.f12111v[r14];
                            for (int i13 = 0; i13 < tVar.length(); i13++) {
                                arrayList2.add(new StreamKey(0, i12, iArr2[tVar.f(i13)]));
                            }
                        } else {
                            kVar = this;
                            r14++;
                        }
                    }
                }
            } else if (b7 == i10) {
                for (int i14 = i11; i14 < tVar.length(); i14++) {
                    arrayList2.add(new StreamKey(i11, i11, iArr[tVar.f(i14)]));
                }
                z10 = true;
            } else {
                z6 = true;
            }
            kVar = this;
            i11 = 0;
        }
        if (z6 && !z10) {
            int i15 = iArr[0];
            int i16 = ((R2.n) list.get(i15)).f13341b.f21806j;
            for (int i17 = 1; i17 < iArr.length; i17++) {
                int i18 = ((R2.n) list.get(iArr[i17])).f13341b.f21806j;
                if (i18 < i16) {
                    i15 = iArr[i17];
                    i16 = i18;
                }
            }
            arrayList2.add(new StreamKey(0, 0, i15));
        }
        return arrayList2;
    }

    @Override // c3.InterfaceC1548A
    public final long h() {
        return -9223372036854775807L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:188:0x011e, code lost:
    
        if (r44 != r3.f12154P) goto L60;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:113:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0310 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01ac  */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v19 */
    /* JADX WARN: Type inference failed for: r29v0 */
    /* JADX WARN: Type inference failed for: r30v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v49 */
    /* JADX WARN: Type inference failed for: r7v5, types: [int] */
    /* JADX WARN: Type inference failed for: r7v50 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v39 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    @Override // c3.InterfaceC1548A
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long i(f3.t[] r40, boolean[] r41, c3.e0[] r42, boolean[] r43, long r44) {
        /*
            Method dump skipped, instructions count: 855
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: P2.k.i(f3.t[], boolean[], c3.e0[], boolean[], long):long");
    }

    @Override // c3.g0
    public final boolean isLoading() {
        return this.f12113x.isLoading();
    }

    public final q j(String str, int i10, Uri[] uriArr, androidx.media3.common.b[] bVarArr, androidx.media3.common.b bVar, List list, Map map, long j10) {
        return new q(str, i10, this.f12106p, new i(this.f12093a, this.f12094b, uriArr, bVarArr, this.f12095c, this.f12096d, this.f12103k, list, this.f12105o), map, this.f12101i, j10, bVar, this.f12097e, this.f12098f, this.f12099g, this.f12100h, this.n, null);
    }

    @Override // c3.InterfaceC1548A
    public final void k(InterfaceC1581z interfaceC1581z, long j10) {
        c cVar;
        boolean z5;
        List list;
        List list2;
        HashSet hashSet;
        int i10;
        HashSet hashSet2;
        int i11;
        boolean z6;
        c cVar2;
        int i12;
        boolean z10;
        Uri[] uriArr;
        this.f12107q = interfaceC1581z;
        R2.c cVar3 = this.f12094b;
        cVar3.getClass();
        cVar3.f13251e.add(this);
        R2.o oVar = cVar3.f13256j;
        oVar.getClass();
        List list3 = oVar.f13349f;
        List list4 = oVar.f13348e;
        Map map = Collections.EMPTY_MAP;
        boolean isEmpty = list4.isEmpty();
        List list5 = oVar.f13350g;
        int i13 = 0;
        this.f12108r = 0;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        c cVar4 = this.f12093a;
        boolean z11 = this.m;
        if (isEmpty) {
            cVar = cVar4;
            z5 = z11;
            list = list3;
            list2 = list5;
        } else {
            androidx.media3.common.b bVar = oVar.f13351h;
            int size = list4.size();
            int[] iArr = new int[size];
            int i14 = 0;
            int i15 = 0;
            while (true) {
                list2 = list5;
                if (i14 >= list4.size()) {
                    break;
                }
                androidx.media3.common.b bVar2 = ((R2.n) list4.get(i14)).f13341b;
                int i16 = bVar2.f21815v;
                String str = bVar2.f21807k;
                if (i16 > 0 || P.x(2, str) != null) {
                    iArr[i14] = 2;
                    i15++;
                } else if (P.x(1, str) != null) {
                    iArr[i14] = 1;
                    i13++;
                } else {
                    iArr[i14] = -1;
                }
                i14++;
                list5 = list2;
            }
            if (i15 > 0) {
                z10 = false;
                cVar2 = cVar4;
                i12 = i15;
                z6 = true;
            } else if (i13 < size) {
                z6 = false;
                cVar2 = cVar4;
                i12 = size - i13;
                z10 = true;
            } else {
                z6 = false;
                cVar2 = cVar4;
                i12 = size;
                z10 = false;
            }
            Uri[] uriArr2 = new Uri[i12];
            androidx.media3.common.b[] bVarArr = new androidx.media3.common.b[i12];
            int[] iArr2 = new int[i12];
            int i17 = 0;
            int i18 = 0;
            while (i17 < list4.size()) {
                if (z6) {
                    uriArr = uriArr2;
                    if (iArr[i17] != 2) {
                        i17++;
                        uriArr2 = uriArr;
                    }
                } else {
                    uriArr = uriArr2;
                }
                if (!z10 || iArr[i17] != 1) {
                    R2.n nVar = (R2.n) list4.get(i17);
                    uriArr[i18] = nVar.f13340a;
                    bVarArr[i18] = nVar.f13341b;
                    iArr2[i18] = i17;
                    i18++;
                }
                i17++;
                uriArr2 = uriArr;
            }
            Uri[] uriArr3 = uriArr2;
            String str2 = bVarArr[0].f21807k;
            int w6 = P.w(2, str2);
            int w10 = P.w(1, str2);
            boolean z12 = (w10 == 1 || (w10 == 0 && list3.isEmpty())) && w6 <= 1 && w10 + w6 > 0;
            c cVar5 = cVar2;
            list = list3;
            z5 = z11;
            q j11 = j("main", (z6 || w10 <= 0) ? 0 : 1, uriArr3, bVarArr, oVar.f13351h, oVar.f13352i, map, j10);
            arrayList.add(j11);
            arrayList2.add(iArr2);
            if (z5 && z12) {
                ArrayList arrayList3 = new ArrayList();
                if (w6 > 0) {
                    androidx.media3.common.b[] bVarArr2 = new androidx.media3.common.b[i12];
                    int i19 = 0;
                    while (i19 < i12) {
                        androidx.media3.common.b bVar3 = bVarArr[i19];
                        String x10 = P.x(2, bVar3.f21807k);
                        String e10 = E.e(x10);
                        C5387m c5387m = new C5387m();
                        c5387m.f58915a = bVar3.f21797a;
                        c5387m.f58916b = bVar3.f21798b;
                        c5387m.f58917c = J.D(bVar3.f21799c);
                        c5387m.f58926l = E.p(bVar3.m);
                        c5387m.m = E.p(e10);
                        c5387m.f58924j = x10;
                        c5387m.f58925k = bVar3.f21808l;
                        c5387m.f58922h = bVar3.f21804h;
                        c5387m.f58923i = bVar3.f21805i;
                        c5387m.f58932t = bVar3.u;
                        c5387m.u = bVar3.f21815v;
                        c5387m.f58935x = bVar3.f21818y;
                        c5387m.f58919e = bVar3.f21801e;
                        c5387m.f58920f = bVar3.f21802f;
                        bVarArr2[i19] = new androidx.media3.common.b(c5387m);
                        i19++;
                        bVarArr = bVarArr;
                    }
                    androidx.media3.common.b[] bVarArr3 = bVarArr;
                    arrayList3.add(new S("main", bVarArr2));
                    if (w10 > 0 && (bVar != null || list.isEmpty())) {
                        arrayList3.add(new S("main:audio", m(bVarArr3[0], bVar, false)));
                    }
                    List list6 = oVar.f13352i;
                    if (list6 != null) {
                        for (int i20 = 0; i20 < list6.size(); i20++) {
                            arrayList3.add(new S(j0.f.f(i20, "main:cc:"), cVar5.b((androidx.media3.common.b) list6.get(i20))));
                        }
                    }
                    cVar = cVar5;
                } else {
                    cVar = cVar5;
                    androidx.media3.common.b[] bVarArr4 = new androidx.media3.common.b[i12];
                    for (int i21 = 0; i21 < i12; i21++) {
                        bVarArr4[i21] = m(bVarArr[i21], bVar, true);
                    }
                    arrayList3.add(new S("main", bVarArr4));
                }
                C5387m c5387m2 = new C5387m();
                c5387m2.f58915a = "ID3";
                c5387m2.m = E.p("application/id3");
                S s6 = new S("main:id3", new androidx.media3.common.b(c5387m2));
                arrayList3.add(s6);
                j11.H((S[]) arrayList3.toArray(new S[0]), arrayList3.indexOf(s6));
            } else {
                cVar = cVar5;
            }
        }
        ArrayList arrayList4 = new ArrayList(list.size());
        ArrayList arrayList5 = new ArrayList(list.size());
        ArrayList arrayList6 = new ArrayList(list.size());
        HashSet hashSet3 = new HashSet();
        int i22 = 0;
        while (i22 < list.size()) {
            List list7 = list;
            String str3 = ((R2.m) list7.get(i22)).f13339c;
            if (hashSet3.add(str3)) {
                arrayList4.clear();
                arrayList5.clear();
                arrayList6.clear();
                boolean z13 = true;
                for (int i23 = 0; i23 < list7.size(); i23++) {
                    if (str3.equals(((R2.m) list7.get(i23)).f13339c)) {
                        R2.m mVar = (R2.m) list7.get(i23);
                        arrayList6.add(Integer.valueOf(i23));
                        Uri uri = mVar.f13337a;
                        androidx.media3.common.b bVar4 = mVar.f13338b;
                        arrayList4.add(uri);
                        arrayList5.add(bVar4);
                        z13 &= P.w(1, bVar4.f21807k) == 1;
                    }
                }
                String concat = "audio:".concat(str3);
                String str4 = P.f2293a;
                list = list7;
                hashSet2 = hashSet3;
                i11 = i22;
                q j12 = j(concat, 1, (Uri[]) arrayList4.toArray(new Uri[0]), (androidx.media3.common.b[]) arrayList5.toArray(new androidx.media3.common.b[0]), null, Collections.EMPTY_LIST, map, j10);
                arrayList2.add(I.P1(arrayList6));
                arrayList.add(j12);
                if (z5 && z13) {
                    j12.H(new S[]{new S(concat, (androidx.media3.common.b[]) arrayList5.toArray(new androidx.media3.common.b[0]))}, new int[0]);
                }
            } else {
                hashSet2 = hashSet3;
                i11 = i22;
                list = list7;
            }
            i22 = i11 + 1;
            hashSet3 = hashSet2;
        }
        this.f12112w = arrayList.size();
        ArrayList arrayList7 = new ArrayList(list2.size());
        ArrayList arrayList8 = new ArrayList(list2.size());
        ArrayList arrayList9 = new ArrayList(list2.size());
        HashSet hashSet4 = new HashSet();
        int i24 = 0;
        while (i24 < list2.size()) {
            List list8 = list2;
            String str5 = ((R2.m) list8.get(i24)).f13339c;
            if (hashSet4.add(str5)) {
                arrayList7.clear();
                arrayList8.clear();
                arrayList9.clear();
                for (int i25 = 0; i25 < list8.size(); i25++) {
                    if (str5.equals(((R2.m) list8.get(i25)).f13339c)) {
                        R2.m mVar2 = (R2.m) list8.get(i25);
                        arrayList9.add(Integer.valueOf(i25));
                        arrayList7.add(mVar2.f13337a);
                        arrayList8.add(mVar2.f13338b);
                    }
                }
                String concat2 = "subtitle:".concat(str5);
                androidx.media3.common.b[] bVarArr5 = (androidx.media3.common.b[]) arrayList8.toArray(new androidx.media3.common.b[0]);
                String str6 = P.f2293a;
                Uri[] uriArr4 = (Uri[]) arrayList7.toArray(new Uri[0]);
                hd.F f6 = J.f46228b;
                list2 = list8;
                hashSet = hashSet4;
                i10 = i24;
                q j13 = j(concat2, 3, uriArr4, bVarArr5, null, l0.f46302e, map, j10);
                arrayList2.add(I.P1(arrayList9));
                arrayList.add(j13);
                int length = bVarArr5.length;
                androidx.media3.common.b[] bVarArr6 = new androidx.media3.common.b[length];
                for (int i26 = 0; i26 < length; i26++) {
                    bVarArr6[i26] = cVar.b(bVarArr5[i26]);
                }
                j13.H(new S[]{new S(concat2, bVarArr6)}, new int[0]);
            } else {
                hashSet = hashSet4;
                i10 = i24;
                list2 = list8;
            }
            i24 = i10 + 1;
            hashSet4 = hashSet;
        }
        this.f12110t = (q[]) arrayList.toArray(new q[0]);
        this.f12111v = (int[][]) arrayList2.toArray(new int[0][]);
        this.f12108r = this.f12110t.length;
        for (int i27 = 0; i27 < this.f12112w; i27++) {
            this.f12110t[i27].f12166d.f12061l = true;
        }
        for (q qVar : this.f12110t) {
            if (!qVar.f12142D) {
                V v10 = new V();
                v10.f7105a = qVar.f12154P;
                qVar.c(new W(v10));
            }
        }
        this.u = this.f12110t;
    }

    @Override // c3.InterfaceC1548A
    public final void l() {
        for (q qVar : this.f12110t) {
            qVar.G();
            if (qVar.f12158T && !qVar.f12142D) {
                throw z2.F.a(null, "Loading finished before preparation is complete.");
            }
        }
    }

    @Override // c3.InterfaceC1548A
    public final n0 r() {
        n0 n0Var = this.f12109s;
        n0Var.getClass();
        return n0Var;
    }

    @Override // c3.g0
    public final long s() {
        return this.f12113x.s();
    }

    @Override // c3.InterfaceC1548A
    public final void u(long j10, boolean z5) {
        for (q qVar : this.u) {
            if (qVar.f12141C && !qVar.E()) {
                int length = qVar.f12181v.length;
                for (int i10 = 0; i10 < length; i10++) {
                    qVar.f12181v[i10].j(j10, z5, qVar.f12152N[i10]);
                }
            }
        }
    }

    @Override // c3.g0
    public final void v(long j10) {
        this.f12113x.v(j10);
    }
}
