package y1;

import A.B;

/* loaded from: classes3.dex */
public final class a extends i {

    /* renamed from: f0, reason: collision with root package name */
    public int f58034f0;

    /* renamed from: g0, reason: collision with root package name */
    public boolean f58035g0;

    /* renamed from: h0, reason: collision with root package name */
    public int f58036h0;

    @Override // y1.d
    public final void a(x1.e eVar) {
        boolean z5;
        int i10;
        int i11;
        c[] cVarArr = this.f58064F;
        c cVar = this.f58106x;
        cVarArr[0] = cVar;
        int i12 = 2;
        c cVar2 = this.f58107y;
        cVarArr[2] = cVar2;
        c cVar3 = this.f58108z;
        cVarArr[1] = cVar3;
        c cVar4 = this.f58059A;
        cVarArr[3] = cVar4;
        for (c cVar5 : cVarArr) {
            cVar5.f58058g = eVar.j(cVar5);
        }
        int i13 = this.f58034f0;
        if (i13 < 0 || i13 >= 4) {
            return;
        }
        c cVar6 = cVarArr[i13];
        for (int i14 = 0; i14 < this.f58182e0; i14++) {
            d dVar = this.f58181d0[i14];
            if ((this.f58035g0 || dVar.b()) && ((((i11 = this.f58034f0) == 0 || i11 == 1) && dVar.c0[0] == 3 && dVar.f58106x.f58055d != null && dVar.f58108z.f58055d != null) || ((i11 == 2 || i11 == 3) && dVar.c0[1] == 3 && dVar.f58107y.f58055d != null && dVar.f58059A.f58055d != null))) {
                z5 = true;
                break;
            }
        }
        z5 = false;
        boolean z6 = cVar.e() || cVar3.e();
        boolean z10 = cVar2.e() || cVar4.e();
        int i15 = !(!z5 && (((i10 = this.f58034f0) == 0 && z6) || ((i10 == 2 && z10) || ((i10 == 1 && z6) || (i10 == 3 && z10))))) ? 4 : 5;
        int i16 = 0;
        while (i16 < this.f58182e0) {
            d dVar2 = this.f58181d0[i16];
            if (this.f58035g0 || dVar2.b()) {
                x1.h j10 = eVar.j(dVar2.f58064F[this.f58034f0]);
                c[] cVarArr2 = dVar2.f58064F;
                int i17 = this.f58034f0;
                c cVar7 = cVarArr2[i17];
                cVar7.f58058g = j10;
                c cVar8 = cVar7.f58055d;
                int i18 = (cVar8 == null || cVar8.f58053b != this) ? 0 : cVar7.f58056e;
                if (i17 == 0 || i17 == i12) {
                    x1.h hVar = cVar6.f58058g;
                    int i19 = this.f58036h0 - i18;
                    x1.c k10 = eVar.k();
                    x1.h l10 = eVar.l();
                    l10.f57355d = 0;
                    k10.c(hVar, j10, l10, i19);
                    eVar.c(k10);
                } else {
                    x1.h hVar2 = cVar6.f58058g;
                    int i20 = this.f58036h0 + i18;
                    x1.c k11 = eVar.k();
                    x1.h l11 = eVar.l();
                    l11.f57355d = 0;
                    k11.b(hVar2, j10, l11, i20);
                    eVar.c(k11);
                }
                eVar.e(cVar6.f58058g, j10, this.f58036h0 + i18, i15);
            }
            i16++;
            i12 = 2;
        }
        int i21 = this.f58034f0;
        if (i21 == 0) {
            eVar.e(cVar3.f58058g, cVar.f58058g, 0, 8);
            eVar.e(cVar.f58058g, this.f58067I.f58108z.f58058g, 0, 4);
            eVar.e(cVar.f58058g, this.f58067I.f58106x.f58058g, 0, 0);
            return;
        }
        if (i21 == 1) {
            eVar.e(cVar.f58058g, cVar3.f58058g, 0, 8);
            eVar.e(cVar.f58058g, this.f58067I.f58106x.f58058g, 0, 4);
            eVar.e(cVar.f58058g, this.f58067I.f58108z.f58058g, 0, 0);
        } else if (i21 == 2) {
            eVar.e(cVar4.f58058g, cVar2.f58058g, 0, 8);
            eVar.e(cVar2.f58058g, this.f58067I.f58059A.f58058g, 0, 4);
            eVar.e(cVar2.f58058g, this.f58067I.f58107y.f58058g, 0, 0);
        } else if (i21 == 3) {
            eVar.e(cVar2.f58058g, cVar4.f58058g, 0, 8);
            eVar.e(cVar2.f58058g, this.f58067I.f58107y.f58058g, 0, 4);
            eVar.e(cVar2.f58058g, this.f58067I.f58059A.f58058g, 0, 0);
        }
    }

    @Override // y1.d
    public final boolean b() {
        return true;
    }

    @Override // y1.d
    public final String toString() {
        String q5 = B.q(new StringBuilder("[Barrier] "), this.f58081W, " {");
        for (int i10 = 0; i10 < this.f58182e0; i10++) {
            d dVar = this.f58181d0[i10];
            if (i10 > 0) {
                q5 = j0.f.h(q5, ", ");
            }
            StringBuilder m = j0.f.m(q5);
            m.append(dVar.f58081W);
            q5 = m.toString();
        }
        return j0.f.h(q5, "}");
    }
}
