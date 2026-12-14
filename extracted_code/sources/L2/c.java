package L2;

import B.V0;
import C2.P;
import F2.F;
import F2.InterfaceC0374g;
import F2.InterfaceC0375h;
import I2.W;
import I2.v0;
import P4.y;
import Rh.C;
import a4.C1123a;
import android.util.Pair;
import android.util.SparseArray;
import androidx.media3.common.StreamKey;
import androidx.room.I;
import c3.C1570n;
import c3.C1573q;
import c3.InterfaceC1548A;
import c3.InterfaceC1581z;
import c3.d0;
import c3.e0;
import c3.f0;
import c3.g0;
import c3.n0;
import d3.AbstractC2850a;
import d3.C2856g;
import d3.C2858i;
import d3.InterfaceC2857h;
import f3.t;
import hd.AbstractC3588u;
import hd.J;
import hd.l0;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import z2.C5387m;
import z2.E;
import z2.S;

/* loaded from: classes3.dex */
public final class c implements InterfaceC1548A, f0, InterfaceC2857h {

    /* renamed from: a, reason: collision with root package name */
    public final int f9550a;

    /* renamed from: b, reason: collision with root package name */
    public final E6.m f9551b;

    /* renamed from: c, reason: collision with root package name */
    public final F f9552c;

    /* renamed from: d, reason: collision with root package name */
    public final O2.i f9553d;

    /* renamed from: e, reason: collision with root package name */
    public final x5.f f9554e;

    /* renamed from: f, reason: collision with root package name */
    public final V0 f9555f;

    /* renamed from: g, reason: collision with root package name */
    public final long f9556g;

    /* renamed from: h, reason: collision with root package name */
    public final g3.q f9557h;

    /* renamed from: i, reason: collision with root package name */
    public final g3.b f9558i;

    /* renamed from: j, reason: collision with root package name */
    public final n0 f9559j;

    /* renamed from: k, reason: collision with root package name */
    public final b[] f9560k;

    /* renamed from: l, reason: collision with root package name */
    public final C1123a f9561l;
    public final q m;

    /* renamed from: o, reason: collision with root package name */
    public final O2.e f9562o;

    /* renamed from: p, reason: collision with root package name */
    public final O2.e f9563p;

    /* renamed from: q, reason: collision with root package name */
    public InterfaceC1581z f9564q;

    /* renamed from: t, reason: collision with root package name */
    public C1570n f9567t;
    public M2.c u;

    /* renamed from: v, reason: collision with root package name */
    public int f9568v;

    /* renamed from: w, reason: collision with root package name */
    public List f9569w;

    /* renamed from: y, reason: collision with root package name */
    public long f9571y;

    /* renamed from: z, reason: collision with root package name */
    public static final Pattern f9549z = Pattern.compile("CC([1-4])=(.+)");

    /* renamed from: A, reason: collision with root package name */
    public static final Pattern f9548A = Pattern.compile("([1-4])=lang:(\\w+)(,.+)?");

    /* renamed from: x, reason: collision with root package name */
    public boolean f9570x = true;

    /* renamed from: r, reason: collision with root package name */
    public C2858i[] f9565r = new C2858i[0];

    /* renamed from: s, reason: collision with root package name */
    public n[] f9566s = new n[0];
    public final IdentityHashMap n = new IdentityHashMap();

    public c(int i10, M2.c cVar, V0 v02, int i11, E6.m mVar, F f6, O2.i iVar, O2.e eVar, x5.f fVar, O2.e eVar2, long j10, g3.q qVar, g3.b bVar, C1123a c1123a, e eVar3, J2.i iVar2) {
        int i12;
        int i13;
        int[][] iArr;
        boolean[] zArr;
        androidx.media3.common.b[][] bVarArr;
        androidx.media3.common.b[] bVarArr2;
        M2.f e10;
        Integer num;
        this.f9550a = i10;
        this.u = cVar;
        this.f9555f = v02;
        this.f9568v = i11;
        this.f9551b = mVar;
        this.f9552c = f6;
        this.f9553d = iVar;
        this.f9563p = eVar;
        this.f9554e = fVar;
        this.f9562o = eVar2;
        this.f9556g = j10;
        this.f9557h = qVar;
        this.f9558i = bVar;
        this.f9561l = c1123a;
        boolean z5 = true;
        this.m = new q(cVar, eVar3, bVar);
        int i14 = 0;
        c1123a.getClass();
        hd.F f10 = J.f46228b;
        l0 l0Var = l0.f46302e;
        this.f9567t = new C1570n(l0Var, l0Var);
        M2.h b7 = cVar.b(i11);
        List list = b7.f10097d;
        this.f9569w = list;
        List list2 = b7.f10096c;
        int size = list2.size();
        HashMap hashMap = new HashMap(AbstractC3588u.b(size));
        ArrayList arrayList = new ArrayList(size);
        SparseArray sparseArray = new SparseArray(size);
        for (int i15 = 0; i15 < size; i15++) {
            hashMap.put(Long.valueOf(((M2.a) list2.get(i15)).f10053a), Integer.valueOf(i15));
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Integer.valueOf(i15));
            arrayList.add(arrayList2);
            sparseArray.put(i15, arrayList2);
        }
        int i16 = 0;
        while (i16 < size) {
            M2.a aVar = (M2.a) list2.get(i16);
            List list3 = aVar.f10057e;
            List list4 = aVar.f10058f;
            boolean z6 = z5;
            M2.f e11 = e("http://dashif.org/guidelines/trickmode", list3);
            e11 = e11 == null ? e("http://dashif.org/guidelines/trickmode", list4) : e11;
            int intValue = (e11 == null || (num = (Integer) hashMap.get(Long.valueOf(Long.parseLong(e11.f10088b)))) == null || !a(aVar, (M2.a) list2.get(num.intValue()))) ? i16 : num.intValue();
            if (intValue == i16 && (e10 = e("urn:mpeg:dash:adaptation-set-switching:2016", list4)) != null) {
                String str = e10.f10088b;
                String str2 = P.f2293a;
                String[] split = str.split(",", -1);
                int length = split.length;
                for (int i17 = i14; i17 < length; i17++) {
                    Integer num2 = (Integer) hashMap.get(Long.valueOf(Long.parseLong(split[i17])));
                    if (num2 != null && a(aVar, (M2.a) list2.get(num2.intValue()))) {
                        intValue = Math.min(intValue, num2.intValue());
                    }
                }
            }
            if (intValue != i16) {
                List list5 = (List) sparseArray.get(i16);
                List list6 = (List) sparseArray.get(intValue);
                list6.addAll(list5);
                sparseArray.put(i16, list6);
                arrayList.remove(list5);
            }
            i16++;
            z5 = z6;
            i14 = 0;
        }
        boolean z10 = z5;
        int size2 = arrayList.size();
        int[][] iArr2 = new int[size2][];
        for (int i18 = 0; i18 < size2; i18++) {
            int[] P12 = I.P1((Collection) arrayList.get(i18));
            iArr2[i18] = P12;
            Arrays.sort(P12);
        }
        boolean[] zArr2 = new boolean[size2];
        androidx.media3.common.b[][] bVarArr3 = new androidx.media3.common.b[size2][];
        int i19 = 0;
        int i20 = 0;
        while (i19 < size2) {
            int[] iArr3 = iArr2[i19];
            int length2 = iArr3.length;
            int i21 = 0;
            while (true) {
                if (i21 >= length2) {
                    iArr = iArr2;
                    break;
                }
                List list7 = ((M2.a) list2.get(iArr3[i21])).f10055c;
                iArr = iArr2;
                for (int i22 = 0; i22 < list7.size(); i22++) {
                    if (!((M2.m) list7.get(i22)).f10113d.isEmpty()) {
                        zArr2[i19] = z10;
                        i20++;
                        break;
                    }
                }
                i21++;
                iArr2 = iArr;
            }
            int[] iArr4 = iArr[i19];
            int length3 = iArr4.length;
            int i23 = 0;
            while (true) {
                if (i23 >= length3) {
                    zArr = zArr2;
                    bVarArr = bVarArr3;
                    bVarArr2 = new androidx.media3.common.b[0];
                    break;
                }
                int i24 = iArr4[i23];
                M2.a aVar2 = (M2.a) list2.get(i24);
                List list8 = ((M2.a) list2.get(i24)).f10056d;
                int[] iArr5 = iArr4;
                int i25 = 0;
                while (i25 < list8.size()) {
                    M2.f fVar2 = (M2.f) list8.get(i25);
                    zArr = zArr2;
                    bVarArr = bVarArr3;
                    if ("urn:scte:dash:cc:cea-608:2015".equals(fVar2.f10087a)) {
                        C5387m c5387m = new C5387m();
                        c5387m.m = E.p("application/cea-608");
                        c5387m.f58915a = C.l(aVar2.f10053a, ":cea608", new StringBuilder());
                        bVarArr2 = p(fVar2, f9549z, new androidx.media3.common.b(c5387m));
                        break;
                    }
                    if ("urn:scte:dash:cc:cea-708:2015".equals(fVar2.f10087a)) {
                        C5387m c5387m2 = new C5387m();
                        c5387m2.m = E.p("application/cea-708");
                        c5387m2.f58915a = C.l(aVar2.f10053a, ":cea708", new StringBuilder());
                        bVarArr2 = p(fVar2, f9548A, new androidx.media3.common.b(c5387m2));
                        break;
                    }
                    i25++;
                    bVarArr3 = bVarArr;
                    zArr2 = zArr;
                }
                i23++;
                iArr4 = iArr5;
            }
            bVarArr[i19] = bVarArr2;
            if (bVarArr2.length != 0) {
                i20++;
            }
            i19++;
            bVarArr3 = bVarArr;
            iArr2 = iArr;
            zArr2 = zArr;
        }
        int[][] iArr6 = iArr2;
        boolean[] zArr3 = zArr2;
        androidx.media3.common.b[][] bVarArr4 = bVarArr3;
        int size3 = list.size() + i20 + size2;
        S[] sArr = new S[size3];
        b[] bVarArr5 = new b[size3];
        int i26 = 0;
        int i27 = 0;
        while (i26 < size2) {
            int[] iArr7 = iArr6[i26];
            ArrayList arrayList3 = new ArrayList();
            for (int i28 : iArr7) {
                arrayList3.addAll(((M2.a) list2.get(i28)).f10055c);
            }
            int size4 = arrayList3.size();
            androidx.media3.common.b[] bVarArr6 = new androidx.media3.common.b[size4];
            int i29 = 0;
            while (i29 < size4) {
                int i30 = size2;
                androidx.media3.common.b bVar2 = ((M2.m) arrayList3.get(i29)).f10110a;
                int i31 = i27;
                C5387m a2 = bVar2.a();
                a2.f58914N = iVar.d(bVar2);
                bVarArr6[i29] = new androidx.media3.common.b(a2);
                i29++;
                size2 = i30;
                i27 = i31;
            }
            int i32 = size2;
            int i33 = i27;
            M2.a aVar3 = (M2.a) list2.get(iArr7[0]);
            long j11 = aVar3.f10053a;
            String l10 = j11 != -1 ? Long.toString(j11) : j0.f.f(i26, "unset:");
            int i34 = i33 + 1;
            if (zArr3[i26]) {
                i12 = i33 + 2;
            } else {
                i12 = i34;
                i34 = -1;
            }
            if (bVarArr4[i26].length != 0) {
                i13 = i12 + 1;
            } else {
                i13 = i12;
                i12 = -1;
            }
            n(mVar, bVarArr6);
            List list9 = list2;
            sArr[i33] = new S(l10, bVarArr6);
            int i35 = aVar3.f10054b;
            hd.F f11 = J.f46228b;
            l0 l0Var2 = l0.f46302e;
            b bVar3 = new b(i35, 0, iArr7, i33, i34, i12, -1, l0Var2);
            int i36 = i33;
            bVarArr5[i36] = bVar3;
            int i37 = -1;
            if (i34 != -1) {
                String h6 = j0.f.h(l10, ":emsg");
                C5387m c5387m3 = new C5387m();
                c5387m3.f58915a = h6;
                c5387m3.m = E.p("application/x-emsg");
                sArr[i34] = new S(h6, new androidx.media3.common.b(c5387m3));
                b bVar4 = new b(5, 1, iArr7, i36, -1, -1, -1, l0Var2);
                i36 = i36;
                bVarArr5[i34] = bVar4;
                i37 = -1;
            }
            if (i12 != i37) {
                String h10 = j0.f.h(l10, ":cc");
                bVarArr5[i12] = new b(3, 1, iArr7, i36, -1, -1, -1, J.E(bVarArr4[i26]));
                n(mVar, bVarArr4[i26]);
                sArr[i12] = new S(h10, bVarArr4[i26]);
            }
            i26++;
            size2 = i32;
            i27 = i13;
            list2 = list9;
        }
        int i38 = 0;
        while (i38 < list.size()) {
            M2.g gVar = (M2.g) list.get(i38);
            C5387m c5387m4 = new C5387m();
            c5387m4.f58915a = gVar.a();
            c5387m4.m = E.p("application/x-emsg");
            sArr[i27] = new S(gVar.a() + ":" + i38, new androidx.media3.common.b(c5387m4));
            hd.F f12 = J.f46228b;
            bVarArr5[i27] = new b(5, 2, new int[0], -1, -1, -1, i38, l0.f46302e);
            i38++;
            i27++;
        }
        Pair create = Pair.create(new n0(sArr), bVarArr5);
        this.f9559j = (n0) create.first;
        this.f9560k = (b[]) create.second;
    }

    public static boolean a(M2.a aVar, M2.a aVar2) {
        int i10 = aVar.f10054b;
        List list = aVar.f10055c;
        int i11 = aVar2.f10054b;
        List list2 = aVar2.f10055c;
        if (i10 == i11) {
            if (list.isEmpty() || list2.isEmpty()) {
                return true;
            }
            androidx.media3.common.b bVar = ((M2.m) list.get(0)).f10110a;
            androidx.media3.common.b bVar2 = ((M2.m) list2.get(0)).f10110a;
            int i12 = bVar.f21802f & (-16385);
            int i13 = bVar2.f21802f & (-16385);
            if (Objects.equals(bVar.f21800d, bVar2.f21800d) && i12 == i13) {
                return true;
            }
        }
        return false;
    }

    public static M2.f e(String str, List list) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            M2.f fVar = (M2.f) list.get(i10);
            if (str.equals(fVar.f10087a)) {
                return fVar;
            }
        }
        return null;
    }

    public static void n(E6.m mVar, androidx.media3.common.b[] bVarArr) {
        for (int i10 = 0; i10 < bVarArr.length; i10++) {
            androidx.media3.common.b bVar = bVarArr[i10];
            Dc.c cVar = (Dc.c) mVar.f4072c;
            if (cVar.f3497b && ((io.sentry.util.g) cVar.f3498c).j(bVar)) {
                C5387m a2 = bVar.a();
                String str = bVar.f21807k;
                a2.m = E.p("application/x-media3-cues");
                a2.f58911K = ((io.sentry.util.g) cVar.f3498c).e(bVar);
                StringBuilder sb2 = new StringBuilder();
                sb2.append(bVar.n);
                sb2.append(str != null ? " ".concat(str) : "");
                a2.f58924j = sb2.toString();
                a2.f58930r = Long.MAX_VALUE;
                bVar = new androidx.media3.common.b(a2);
            }
            bVarArr[i10] = bVar;
        }
    }

    public static androidx.media3.common.b[] p(M2.f fVar, Pattern pattern, androidx.media3.common.b bVar) {
        String str = fVar.f10088b;
        if (str == null) {
            return new androidx.media3.common.b[]{bVar};
        }
        String str2 = P.f2293a;
        String[] split = str.split(";", -1);
        androidx.media3.common.b[] bVarArr = new androidx.media3.common.b[split.length];
        for (int i10 = 0; i10 < split.length; i10++) {
            Matcher matcher = pattern.matcher(split[i10]);
            if (!matcher.matches()) {
                return new androidx.media3.common.b[]{bVar};
            }
            int parseInt = Integer.parseInt(matcher.group(1));
            C5387m a2 = bVar.a();
            a2.f58915a = bVar.f21797a + ":" + parseInt;
            a2.f58910J = parseInt;
            a2.f58918d = matcher.group(2);
            bVarArr[i10] = new androidx.media3.common.b(a2);
        }
        return bVarArr;
    }

    @Override // c3.InterfaceC1548A
    public final long b(long j10, v0 v0Var) {
        for (C2858i c2858i : this.f9565r) {
            if (c2858i.f41778a == 2) {
                return c2858i.f41782e.b(j10, v0Var);
            }
        }
        return j10;
    }

    @Override // c3.g0
    public final boolean c(W w6) {
        return this.f9567t.c(w6);
    }

    @Override // c3.g0
    public final long d() {
        return this.f9567t.d();
    }

    @Override // c3.InterfaceC1548A
    public final long f(long j10) {
        for (C2858i c2858i : this.f9565r) {
            c2858i.C(j10);
        }
        for (n nVar : this.f9566s) {
            int b7 = P.b(nVar.f9642c, j10, true);
            nVar.f9646g = b7;
            nVar.f9647h = (nVar.f9643d && b7 == nVar.f9642c.length) ? j10 : -9223372036854775807L;
        }
        return j10;
    }

    @Override // c3.InterfaceC1548A
    public final List g(ArrayList arrayList) {
        List list = this.u.b(this.f9568v).f10096c;
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            t tVar = (t) it.next();
            b bVar = this.f9560k[this.f9559j.b(tVar.n())];
            if (bVar.f9542c == 0) {
                int[] iArr = bVar.f9540a;
                int length = tVar.length();
                int[] iArr2 = new int[length];
                for (int i10 = 0; i10 < tVar.length(); i10++) {
                    iArr2[i10] = tVar.f(i10);
                }
                Arrays.sort(iArr2);
                int size = ((M2.a) list.get(iArr[0])).f10055c.size();
                int i11 = 0;
                int i12 = 0;
                for (int i13 = 0; i13 < length; i13++) {
                    int i14 = iArr2[i13];
                    while (true) {
                        int i15 = i12 + size;
                        if (i14 >= i15) {
                            i11++;
                            size = ((M2.a) list.get(iArr[i11])).f10055c.size();
                            i12 = i15;
                        }
                    }
                    arrayList2.add(new StreamKey(this.f9568v, iArr[i11], i14 - i12));
                }
            }
        }
        return arrayList2;
    }

    @Override // c3.InterfaceC1548A
    public final long h() {
        C2858i[] c2858iArr = this.f9565r;
        int length = c2858iArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            C2858i c2858i = c2858iArr[i10];
            c2858i.getClass();
            try {
                if (c2858i.f41798x) {
                    return this.f9571y;
                }
            } finally {
                c2858i.f41798x = false;
            }
        }
        return -9223372036854775807L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v12, types: [hd.J] */
    /* JADX WARN: Type inference failed for: r29v0 */
    /* JADX WARN: Type inference failed for: r29v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r29v2 */
    /* JADX WARN: Type inference failed for: r31v0 */
    /* JADX WARN: Type inference failed for: r31v1, types: [L2.p] */
    /* JADX WARN: Type inference failed for: r31v2 */
    /* JADX WARN: Type inference failed for: r6v2, types: [boolean] */
    @Override // c3.InterfaceC1548A
    public final long i(t[] tVarArr, boolean[] zArr, e0[] e0VarArr, boolean[] zArr2, long j10) {
        int i10;
        S s6;
        boolean z5;
        int[] iArr;
        int[] iArr2;
        int i11;
        int i12;
        int i13;
        S s10;
        l0 l0Var;
        int i14;
        ?? r31;
        boolean z6;
        t[] tVarArr2 = tVarArr;
        int[] iArr3 = new int[tVarArr2.length];
        int i15 = 0;
        int i16 = 0;
        while (true) {
            i10 = -1;
            if (i16 >= tVarArr2.length) {
                break;
            }
            t tVar = tVarArr2[i16];
            if (tVar != null) {
                iArr3[i16] = this.f9559j.b(tVar.n());
            } else {
                iArr3[i16] = -1;
            }
            i16++;
        }
        int i17 = 0;
        while (true) {
            s6 = null;
            if (i17 >= tVarArr2.length) {
                break;
            }
            if (tVarArr2[i17] == null || !zArr[i17]) {
                e0 e0Var = e0VarArr[i17];
                if (e0Var instanceof C2858i) {
                    ((C2858i) e0Var).B(this);
                } else if (e0Var instanceof C2856g) {
                    C2856g c2856g = (C2856g) e0Var;
                    C2858i c2858i = c2856g.f41777e;
                    boolean[] zArr3 = c2858i.f41781d;
                    int i18 = c2856g.f41775c;
                    y.x(zArr3[i18]);
                    c2858i.f41781d[i18] = false;
                }
                e0VarArr[i17] = null;
            }
            i17++;
        }
        int i19 = 0;
        while (true) {
            z5 = true;
            if (i19 >= tVarArr2.length) {
                break;
            }
            e0 e0Var2 = e0VarArr[i19];
            if ((e0Var2 instanceof C1573q) || (e0Var2 instanceof C2856g)) {
                int m = m(i19, iArr3);
                if (m == -1) {
                    z6 = e0VarArr[i19] instanceof C1573q;
                } else {
                    e0 e0Var3 = e0VarArr[i19];
                    z6 = (e0Var3 instanceof C2856g) && ((C2856g) e0Var3).f41773a == e0VarArr[m];
                }
                if (!z6) {
                    e0 e0Var4 = e0VarArr[i19];
                    if (e0Var4 instanceof C2856g) {
                        C2856g c2856g2 = (C2856g) e0Var4;
                        C2858i c2858i2 = c2856g2.f41777e;
                        boolean[] zArr4 = c2858i2.f41781d;
                        int i20 = c2856g2.f41775c;
                        y.x(zArr4[i20]);
                        c2858i2.f41781d[i20] = false;
                    }
                    e0VarArr[i19] = null;
                }
            }
            i19++;
        }
        int i21 = 0;
        while (i21 < tVarArr2.length) {
            t tVar2 = tVarArr2[i21];
            if (tVar2 == null) {
                iArr2 = iArr3;
                i11 = i15;
                i12 = i21;
            } else {
                e0 e0Var5 = e0VarArr[i21];
                if (e0Var5 == null) {
                    zArr2[i21] = z5;
                    b bVar = this.f9560k[iArr3[i21]];
                    int i22 = bVar.f9542c;
                    if (i22 == 0) {
                        int i23 = bVar.f9545f;
                        ?? r29 = i23 != i10 ? z5 ? 1 : 0 : i15;
                        if (r29 != 0) {
                            s10 = this.f9559j.a(i23);
                            i13 = z5 ? 1 : 0;
                        } else {
                            i13 = i15;
                            s10 = s6;
                        }
                        int i24 = bVar.f9546g;
                        if (i24 != i10) {
                            l0Var = this.f9560k[i24].f9547h;
                        } else {
                            hd.F f6 = J.f46228b;
                            l0Var = l0.f46302e;
                        }
                        int size = l0Var.size() + i13;
                        androidx.media3.common.b[] bVarArr = new androidx.media3.common.b[size];
                        int[] iArr4 = new int[size];
                        if (r29 != 0) {
                            bVarArr[i15] = s10.f58810d[i15];
                            iArr4[i15] = 5;
                            i14 = z5 ? 1 : 0;
                        } else {
                            i14 = i15;
                        }
                        ArrayList arrayList = new ArrayList();
                        for (int i25 = i15; i25 < l0Var.size(); i25++) {
                            androidx.media3.common.b bVar2 = (androidx.media3.common.b) l0Var.get(i25);
                            bVarArr[i14] = bVar2;
                            iArr4[i14] = 3;
                            arrayList.add(bVar2);
                            i14 += z5 ? 1 : 0;
                        }
                        if (!this.u.f10066d || r29 == 0) {
                            r31 = s6;
                        } else {
                            q qVar = this.m;
                            r31 = new p(qVar, qVar.f9655a);
                        }
                        E6.m mVar = this.f9551b;
                        g3.q qVar2 = this.f9557h;
                        M2.c cVar = this.u;
                        V0 v02 = this.f9555f;
                        int i26 = this.f9568v;
                        int[] iArr5 = bVar.f9540a;
                        int i27 = bVar.f9541b;
                        long j11 = this.f9556g;
                        int[] iArr6 = iArr3;
                        F f10 = this.f9552c;
                        i12 = i21;
                        InterfaceC0375h a2 = ((InterfaceC0374g) mVar.f4071b).a();
                        if (f10 != null) {
                            a2.o(f10);
                        }
                        m mVar2 = new m((Dc.c) mVar.f4072c, qVar2, cVar, v02, i26, iArr5, tVar2, i27, a2, j11, mVar.f4070a, r29, arrayList, r31);
                        Object obj = r31;
                        iArr2 = iArr6;
                        s6 = null;
                        C2858i c2858i3 = new C2858i(bVar.f9541b, iArr4, bVarArr, mVar2, this, this.f9558i, j10, this.f9553d, this.f9563p, this.f9554e, this.f9562o, this.f9570x, null);
                        synchronized (this) {
                            this.n.put(c2858i3, obj);
                        }
                        e0VarArr[i12] = c2858i3;
                    } else {
                        iArr2 = iArr3;
                        i12 = i21;
                        if (i22 == 2) {
                            i11 = 0;
                            e0VarArr[i12] = new n((M2.g) this.f9569w.get(bVar.f9543d), tVar2.n().f58810d[0], this.u.f10066d);
                        }
                    }
                    i11 = 0;
                } else {
                    iArr2 = iArr3;
                    i11 = i15;
                    i12 = i21;
                    if (e0Var5 instanceof C2858i) {
                        ((m) ((C2858i) e0Var5).f41782e).f9637j = tVar2;
                    }
                }
            }
            i21 = i12 + 1;
            tVarArr2 = tVarArr;
            i15 = i11;
            iArr3 = iArr2;
            i10 = -1;
            z5 = true;
        }
        int[] iArr7 = iArr3;
        ?? r6 = i15;
        int i28 = r6 == true ? 1 : 0;
        while (i28 < tVarArr.length) {
            if (e0VarArr[i28] != null || tVarArr[i28] == null) {
                iArr = iArr7;
            } else {
                iArr = iArr7;
                b bVar3 = this.f9560k[iArr[i28]];
                if (bVar3.f9542c != 1) {
                    continue;
                } else {
                    int m6 = m(i28, iArr);
                    if (m6 != -1) {
                        C2858i c2858i4 = (C2858i) e0VarArr[m6];
                        int i29 = bVar3.f9541b;
                        boolean[] zArr5 = c2858i4.f41781d;
                        d0[] d0VarArr = c2858i4.n;
                        for (int i30 = r6 == true ? 1 : 0; i30 < d0VarArr.length; i30++) {
                            if (c2858i4.f41779b[i30] == i29) {
                                y.x(!zArr5[i30]);
                                zArr5[i30] = true;
                                d0VarArr[i30].G(j10, true);
                                e0VarArr[i28] = new C2856g(c2858i4, c2858i4, d0VarArr[i30], i30);
                            }
                        }
                        throw new IllegalStateException();
                    }
                    e0VarArr[i28] = new C1573q();
                }
            }
            i28++;
            iArr7 = iArr;
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int length = e0VarArr.length;
        for (int i31 = r6 == true ? 1 : 0; i31 < length; i31++) {
            e0 e0Var6 = e0VarArr[i31];
            if (e0Var6 instanceof C2858i) {
                arrayList2.add((C2858i) e0Var6);
            } else if (e0Var6 instanceof n) {
                arrayList3.add((n) e0Var6);
            }
        }
        C2858i[] c2858iArr = new C2858i[arrayList2.size()];
        this.f9565r = c2858iArr;
        arrayList2.toArray(c2858iArr);
        n[] nVarArr = new n[arrayList3.size()];
        this.f9566s = nVarArr;
        arrayList3.toArray(nVarArr);
        C1123a c1123a = this.f9561l;
        AbstractList b0 = A2.k.b0(arrayList2, new H3.a(3));
        c1123a.getClass();
        this.f9567t = new C1570n(arrayList2, b0);
        if (this.f9570x) {
            this.f9570x = r6;
            this.f9571y = j10;
        }
        return j10;
    }

    @Override // c3.g0
    public final boolean isLoading() {
        return this.f9567t.isLoading();
    }

    @Override // c3.f0
    public final void j(g0 g0Var) {
        this.f9564q.j(this);
    }

    @Override // c3.InterfaceC1548A
    public final void k(InterfaceC1581z interfaceC1581z, long j10) {
        this.f9564q = interfaceC1581z;
        interfaceC1581z.o(this);
    }

    @Override // c3.InterfaceC1548A
    public final void l() {
        this.f9557h.a();
    }

    public final int m(int i10, int[] iArr) {
        int i11 = iArr[i10];
        if (i11 != -1) {
            b[] bVarArr = this.f9560k;
            int i12 = bVarArr[i11].f9544e;
            for (int i13 = 0; i13 < iArr.length; i13++) {
                int i14 = iArr[i13];
                if (i14 == i12 && bVarArr[i14].f9542c == 0) {
                    return i13;
                }
            }
        }
        return -1;
    }

    @Override // c3.InterfaceC1548A
    public final n0 r() {
        return this.f9559j;
    }

    @Override // c3.g0
    public final long s() {
        return this.f9567t.s();
    }

    @Override // c3.InterfaceC1548A
    public final void u(long j10, boolean z5) {
        for (C2858i c2858i : this.f9565r) {
            c2858i.u(j10, z5);
        }
    }

    @Override // c3.g0
    public final void v(long j10) {
        int i10;
        C2858i[] c2858iArr = this.f9565r;
        int length = c2858iArr.length;
        int i11 = 0;
        while (i11 < length) {
            C2858i c2858i = c2858iArr[i11];
            if (!c2858i.f41786i.d()) {
                long d7 = this.u.d(this.f9568v);
                d0 d0Var = c2858i.m;
                y.x(!c2858i.f41786i.d());
                if (!c2858i.y() && d7 != -9223372036854775807L && !c2858i.f41788k.isEmpty()) {
                    AbstractC2850a w6 = c2858i.w();
                    long j11 = w6.f41741l;
                    if (j11 == -9223372036854775807L) {
                        j11 = w6.f41771h;
                    }
                    if (j11 > d7) {
                        long q5 = d0Var.q();
                        if (q5 > d7) {
                            d0Var.l(Math.max(d7, d0Var.r() + 1));
                            d0[] d0VarArr = c2858i.n;
                            int length2 = d0VarArr.length;
                            int i12 = 0;
                            while (i12 < length2) {
                                d0 d0Var2 = d0VarArr[i12];
                                d0Var2.l(Math.max(d7, d0Var2.r() + 1));
                                i12++;
                                i11 = i11;
                            }
                            i10 = i11;
                            c2858i.f41784g.i(c2858i.f41778a, d7, q5);
                            i11 = i10 + 1;
                        }
                    }
                }
            }
            i10 = i11;
            i11 = i10 + 1;
        }
        this.f9567t.v(j10);
    }
}
