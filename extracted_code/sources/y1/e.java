package y1;

import Vl.o;
import com.google.firebase.messaging.C2637g;
import de.C2959j;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import z1.C5369b;
import z1.C5370c;
import z1.k;
import z1.l;

/* loaded from: classes3.dex */
public final class e extends d {

    /* renamed from: d0, reason: collision with root package name */
    public ArrayList f58109d0 = new ArrayList();

    /* renamed from: e0, reason: collision with root package name */
    public final C2637g f58110e0 = new C2637g(this);

    /* renamed from: f0, reason: collision with root package name */
    public final o f58111f0;

    /* renamed from: g0, reason: collision with root package name */
    public A1.e f58112g0;

    /* renamed from: h0, reason: collision with root package name */
    public boolean f58113h0;

    /* renamed from: i0, reason: collision with root package name */
    public final x1.e f58114i0;

    /* renamed from: j0, reason: collision with root package name */
    public int f58115j0;

    /* renamed from: k0, reason: collision with root package name */
    public int f58116k0;

    /* renamed from: l0, reason: collision with root package name */
    public int f58117l0;

    /* renamed from: m0, reason: collision with root package name */
    public int f58118m0;

    /* renamed from: n0, reason: collision with root package name */
    public b[] f58119n0;

    /* renamed from: o0, reason: collision with root package name */
    public b[] f58120o0;

    /* renamed from: p0, reason: collision with root package name */
    public int f58121p0;

    /* renamed from: q0, reason: collision with root package name */
    public boolean f58122q0;

    /* renamed from: r0, reason: collision with root package name */
    public boolean f58123r0;

    public e() {
        o oVar = new o();
        oVar.f17171b = true;
        oVar.f17172c = true;
        oVar.f17175f = new ArrayList();
        new ArrayList();
        oVar.f17176g = null;
        oVar.f17177h = new C5369b();
        oVar.f17178i = new ArrayList();
        oVar.f17173d = this;
        oVar.f17174e = this;
        this.f58111f0 = oVar;
        this.f58112g0 = null;
        this.f58113h0 = false;
        this.f58114i0 = new x1.e();
        this.f58117l0 = 0;
        this.f58118m0 = 0;
        this.f58119n0 = new b[4];
        this.f58120o0 = new b[4];
        this.f58121p0 = 263;
        this.f58122q0 = false;
        this.f58123r0 = false;
    }

    public final void B(d dVar, int i10) {
        if (i10 == 0) {
            int i11 = this.f58117l0 + 1;
            b[] bVarArr = this.f58120o0;
            if (i11 >= bVarArr.length) {
                this.f58120o0 = (b[]) Arrays.copyOf(bVarArr, bVarArr.length * 2);
            }
            b[] bVarArr2 = this.f58120o0;
            int i12 = this.f58117l0;
            bVarArr2[i12] = new b(dVar, 0, this.f58113h0);
            this.f58117l0 = i12 + 1;
            return;
        }
        if (i10 == 1) {
            int i13 = this.f58118m0 + 1;
            b[] bVarArr3 = this.f58119n0;
            if (i13 >= bVarArr3.length) {
                this.f58119n0 = (b[]) Arrays.copyOf(bVarArr3, bVarArr3.length * 2);
            }
            b[] bVarArr4 = this.f58119n0;
            int i14 = this.f58118m0;
            bVarArr4[i14] = new b(dVar, 1, this.f58113h0);
            this.f58118m0 = i14 + 1;
        }
    }

    public final void C(x1.e eVar) {
        int i10;
        int i11;
        a(eVar);
        int size = this.f58109d0.size();
        char c2 = 0;
        int i12 = 0;
        boolean z5 = false;
        while (true) {
            i10 = 1;
            if (i12 >= size) {
                break;
            }
            d dVar = (d) this.f58109d0.get(i12);
            boolean[] zArr = dVar.f58066H;
            zArr[0] = false;
            zArr[1] = false;
            if (dVar instanceof a) {
                z5 = true;
            }
            i12++;
        }
        if (z5) {
            for (int i13 = 0; i13 < size; i13++) {
                d dVar2 = (d) this.f58109d0.get(i13);
                if (dVar2 instanceof a) {
                    a aVar = (a) dVar2;
                    for (int i14 = 0; i14 < aVar.f58182e0; i14++) {
                        d dVar3 = aVar.f58181d0[i14];
                        int i15 = aVar.f58034f0;
                        if (i15 == 0 || i15 == 1) {
                            dVar3.f58066H[0] = true;
                        } else if (i15 == 2 || i15 == 3) {
                            dVar3.f58066H[1] = true;
                        }
                    }
                }
            }
        }
        for (int i16 = 0; i16 < size; i16++) {
            d dVar4 = (d) this.f58109d0.get(i16);
            dVar4.getClass();
            if ((dVar4 instanceof g) || (dVar4 instanceof h)) {
                dVar4.a(eVar);
            }
        }
        int i17 = 0;
        while (i17 < size) {
            d dVar5 = (d) this.f58109d0.get(i17);
            if (dVar5 instanceof e) {
                int[] iArr = dVar5.c0;
                int i18 = iArr[c2];
                int i19 = iArr[i10];
                if (i18 == 2) {
                    dVar5.w(i10);
                }
                if (i19 == 2) {
                    dVar5.x(i10);
                }
                dVar5.a(eVar);
                if (i18 == 2) {
                    dVar5.w(i18);
                }
                if (i19 == 2) {
                    dVar5.x(i19);
                }
                i11 = i10;
            } else {
                dVar5.f58093h = -1;
                c cVar = dVar5.f58060B;
                int[] iArr2 = dVar5.c0;
                c cVar2 = dVar5.f58059A;
                c cVar3 = dVar5.f58107y;
                c cVar4 = dVar5.f58108z;
                c cVar5 = dVar5.f58106x;
                dVar5.f58094i = -1;
                int[] iArr3 = this.c0;
                i11 = i10;
                if (iArr3[c2] != 2 && iArr2[c2] == 4) {
                    int i20 = cVar5.f58056e;
                    int l10 = l() - cVar4.f58056e;
                    cVar5.f58058g = eVar.j(cVar5);
                    cVar4.f58058g = eVar.j(cVar4);
                    eVar.d(cVar5.f58058g, i20);
                    eVar.d(cVar4.f58058g, l10);
                    dVar5.f58093h = 2;
                    dVar5.f58072N = i20;
                    int i21 = l10 - i20;
                    dVar5.f58068J = i21;
                    int i22 = dVar5.f58075Q;
                    if (i21 < i22) {
                        dVar5.f58068J = i22;
                    }
                }
                if (iArr3[i11] != 2 && iArr2[i11] == 4) {
                    int i23 = cVar3.f58056e;
                    int i24 = i() - cVar2.f58056e;
                    cVar3.f58058g = eVar.j(cVar3);
                    cVar2.f58058g = eVar.j(cVar2);
                    eVar.d(cVar3.f58058g, i23);
                    eVar.d(cVar2.f58058g, i24);
                    if (dVar5.f58074P > 0 || dVar5.f58080V == 8) {
                        x1.h j10 = eVar.j(cVar);
                        cVar.f58058g = j10;
                        eVar.d(j10, dVar5.f58074P + i23);
                    }
                    dVar5.f58094i = 2;
                    dVar5.f58073O = i23;
                    int i25 = i24 - i23;
                    dVar5.f58069K = i25;
                    int i26 = dVar5.f58076R;
                    if (i25 < i26) {
                        dVar5.f58069K = i26;
                    }
                }
                if (!(dVar5 instanceof g) && !(dVar5 instanceof h)) {
                    dVar5.a(eVar);
                }
            }
            i17++;
            i10 = i11;
            c2 = 0;
        }
        int i27 = i10;
        if (this.f58117l0 > 0) {
            j.a(this, eVar, 0);
        }
        if (this.f58118m0 > 0) {
            j.a(this, eVar, i27);
        }
    }

    public final boolean D(int i10, boolean z5) {
        boolean z6;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        o oVar = this.f58111f0;
        ArrayList arrayList = (ArrayList) oVar.f17175f;
        e eVar = (e) oVar.f17173d;
        int h6 = eVar.h(0);
        int[] iArr = eVar.c0;
        k kVar = eVar.f58090e;
        z1.i iVar = eVar.f58089d;
        int h10 = eVar.h(1);
        int m = eVar.m();
        int n = eVar.n();
        if (z5 && (h6 == 2 || h10 == 2)) {
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z13 = z5;
                    break;
                }
                l lVar = (l) it.next();
                if (lVar.f58707f == i10 && !lVar.k()) {
                    z13 = false;
                    break;
                }
            }
            if (i10 == 0) {
                if (z13 && h6 == 2) {
                    eVar.w(1);
                    eVar.y(oVar.d(eVar, 0));
                    iVar.f58706e.d(eVar.l());
                }
            } else if (z13 && h10 == 2) {
                eVar.x(1);
                eVar.v(oVar.d(eVar, 1));
                kVar.f58706e.d(eVar.i());
            }
        }
        if (i10 == 0) {
            z10 = false;
            int i11 = iArr[0];
            if (i11 == 1 || i11 == 4) {
                int l10 = eVar.l() + m;
                iVar.f58710i.d(l10);
                iVar.f58706e.d(l10 - m);
                z6 = true;
                z11 = true;
            } else {
                z6 = true;
                z11 = z10;
            }
        } else {
            z6 = true;
            z10 = false;
            int i12 = iArr[1];
            if (i12 == 1 || i12 == 4) {
                int i13 = eVar.i() + n;
                kVar.f58710i.d(i13);
                kVar.f58706e.d(i13 - n);
                z11 = true;
            }
            z11 = z10;
        }
        oVar.g();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            l lVar2 = (l) it2.next();
            if (lVar2.f58707f == i10 && (lVar2.f58703b != eVar || lVar2.f58708g)) {
                lVar2.e();
            }
        }
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            l lVar3 = (l) it3.next();
            if (lVar3.f58707f == i10 && (z11 || lVar3.f58703b != eVar)) {
                if (!lVar3.f58709h.f58694j || !lVar3.f58710i.f58694j || (!(lVar3 instanceof C5370c) && !lVar3.f58706e.f58694j)) {
                    z12 = z10;
                    break;
                }
            }
        }
        z12 = z6;
        eVar.w(h6);
        eVar.x(h10);
        return z12;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0115  */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r19v2 */
    /* JADX WARN: Type inference failed for: r19v3 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v36 */
    /* JADX WARN: Type inference failed for: r2v39 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void E() {
        /*
            Method dump skipped, instructions count: 532
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: y1.e.E():void");
    }

    @Override // y1.d
    public final void s() {
        this.f58114i0.r();
        this.f58115j0 = 0;
        this.f58116k0 = 0;
        this.f58109d0.clear();
        super.s();
    }

    @Override // y1.d
    public final void u(C2959j c2959j) {
        super.u(c2959j);
        int size = this.f58109d0.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((d) this.f58109d0.get(i10)).u(c2959j);
        }
    }

    @Override // y1.d
    public final void z(boolean z5, boolean z6) {
        super.z(z5, z6);
        int size = this.f58109d0.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((d) this.f58109d0.get(i10)).z(z5, z6);
        }
    }
}
