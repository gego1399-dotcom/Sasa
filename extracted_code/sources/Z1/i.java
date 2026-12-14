package z1;

import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class i extends l {

    /* renamed from: k, reason: collision with root package name */
    public static final int[] f58697k = new int[2];

    public static void m(int[] iArr, int i10, int i11, int i12, int i13, float f6, int i14) {
        int i15 = i11 - i10;
        int i16 = i13 - i12;
        if (i14 != -1) {
            if (i14 == 0) {
                iArr[0] = (int) ((i16 * f6) + 0.5f);
                iArr[1] = i16;
                return;
            } else {
                if (i14 != 1) {
                    return;
                }
                iArr[0] = i15;
                iArr[1] = (int) ((i15 * f6) + 0.5f);
                return;
            }
        }
        int i17 = (int) ((i16 * f6) + 0.5f);
        int i18 = (int) ((i15 / f6) + 0.5f);
        if (i17 <= i15) {
            iArr[0] = i17;
            iArr[1] = i16;
        } else if (i18 <= i16) {
            iArr[0] = i15;
            iArr[1] = i18;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:154:0x023d, code lost:
    
        if (r5 != 1) goto L125;
     */
    /* JADX WARN: Removed duplicated region for block: B:120:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x02a4  */
    @Override // z1.InterfaceC5371d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(z1.InterfaceC5371d r24) {
        /*
            Method dump skipped, instructions count: 895
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: z1.i.a(z1.d):void");
    }

    @Override // z1.l
    public final void d() {
        y1.d dVar;
        y1.d dVar2;
        y1.d dVar3;
        y1.d dVar4;
        y1.d dVar5 = this.f58703b;
        boolean z5 = dVar5.f58085a;
        f fVar = this.f58706e;
        if (z5) {
            fVar.d(dVar5.l());
        }
        boolean z6 = fVar.f58694j;
        ArrayList arrayList = fVar.f58695k;
        ArrayList arrayList2 = fVar.f58696l;
        e eVar = this.f58710i;
        e eVar2 = this.f58709h;
        if (!z6) {
            y1.d dVar6 = this.f58703b;
            int i10 = dVar6.c0[0];
            this.f58705d = i10;
            if (i10 != 3) {
                if (i10 == 4 && (((dVar4 = dVar6.f58067I) != null && dVar4.c0[0] == 1) || dVar4.c0[0] == 4)) {
                    int l10 = dVar4.l();
                    i iVar = dVar4.f58089d;
                    int c2 = (l10 - this.f58703b.f58106x.c()) - this.f58703b.f58108z.c();
                    l.b(eVar2, iVar.f58709h, this.f58703b.f58106x.c());
                    l.b(eVar, iVar.f58710i, -this.f58703b.f58108z.c());
                    fVar.d(c2);
                    return;
                }
                if (i10 == 1) {
                    fVar.d(dVar6.l());
                }
            }
        } else if (this.f58705d == 4 && (((dVar2 = (dVar = this.f58703b).f58067I) != null && dVar2.c0[0] == 1) || dVar2.c0[0] == 4)) {
            l.b(eVar2, dVar2.f58089d.f58709h, dVar.f58106x.c());
            l.b(eVar, dVar2.f58089d.f58710i, -this.f58703b.f58108z.c());
            return;
        }
        if (fVar.f58694j) {
            y1.d dVar7 = this.f58703b;
            if (dVar7.f58085a) {
                y1.c[] cVarArr = dVar7.f58064F;
                y1.c cVar = cVarArr[0];
                y1.c cVar2 = cVar.f58055d;
                if (cVar2 != null && cVarArr[1].f58055d != null) {
                    if (dVar7.q()) {
                        eVar2.f58690f = this.f58703b.f58064F[0].c();
                        eVar.f58690f = -this.f58703b.f58064F[1].c();
                        return;
                    }
                    e h6 = l.h(this.f58703b.f58064F[0]);
                    if (h6 != null) {
                        l.b(eVar2, h6, this.f58703b.f58064F[0].c());
                    }
                    e h10 = l.h(this.f58703b.f58064F[1]);
                    if (h10 != null) {
                        l.b(eVar, h10, -this.f58703b.f58064F[1].c());
                    }
                    eVar2.f58686b = true;
                    eVar.f58686b = true;
                    return;
                }
                if (cVar2 != null) {
                    e h11 = l.h(cVar);
                    if (h11 != null) {
                        l.b(eVar2, h11, this.f58703b.f58064F[0].c());
                        l.b(eVar, eVar2, fVar.f58691g);
                        return;
                    }
                    return;
                }
                y1.c cVar3 = cVarArr[1];
                if (cVar3.f58055d != null) {
                    e h12 = l.h(cVar3);
                    if (h12 != null) {
                        l.b(eVar, h12, -this.f58703b.f58064F[1].c());
                        l.b(eVar2, eVar, -fVar.f58691g);
                        return;
                    }
                    return;
                }
                if ((dVar7 instanceof y1.i) || dVar7.f58067I == null || dVar7.g(7).f58055d != null) {
                    return;
                }
                y1.d dVar8 = this.f58703b;
                l.b(eVar2, dVar8.f58067I.f58089d.f58709h, dVar8.m());
                l.b(eVar, eVar2, fVar.f58691g);
                return;
            }
        }
        if (this.f58705d == 3) {
            y1.d dVar9 = this.f58703b;
            int i11 = dVar9.f58095j;
            k kVar = dVar9.f58090e;
            if (i11 == 2) {
                y1.d dVar10 = dVar9.f58067I;
                if (dVar10 != null) {
                    f fVar2 = dVar10.f58090e.f58706e;
                    arrayList2.add(fVar2);
                    fVar2.f58695k.add(fVar);
                    fVar.f58686b = true;
                    arrayList.add(eVar2);
                    arrayList.add(eVar);
                }
            } else if (i11 == 3) {
                if (dVar9.f58096k == 3) {
                    eVar2.f58685a = this;
                    eVar.f58685a = this;
                    kVar.f58709h.f58685a = this;
                    kVar.f58710i.f58685a = this;
                    fVar.f58685a = this;
                    if (dVar9.r()) {
                        arrayList2.add(this.f58703b.f58090e.f58706e);
                        this.f58703b.f58090e.f58706e.f58695k.add(fVar);
                        k kVar2 = this.f58703b.f58090e;
                        kVar2.f58706e.f58685a = this;
                        arrayList2.add(kVar2.f58709h);
                        arrayList2.add(this.f58703b.f58090e.f58710i);
                        this.f58703b.f58090e.f58709h.f58695k.add(fVar);
                        this.f58703b.f58090e.f58710i.f58695k.add(fVar);
                    } else if (this.f58703b.q()) {
                        this.f58703b.f58090e.f58706e.f58696l.add(fVar);
                        arrayList.add(this.f58703b.f58090e.f58706e);
                    } else {
                        this.f58703b.f58090e.f58706e.f58696l.add(fVar);
                    }
                } else {
                    f fVar3 = kVar.f58706e;
                    arrayList2.add(fVar3);
                    fVar3.f58695k.add(fVar);
                    this.f58703b.f58090e.f58709h.f58695k.add(fVar);
                    this.f58703b.f58090e.f58710i.f58695k.add(fVar);
                    fVar.f58686b = true;
                    arrayList.add(eVar2);
                    arrayList.add(eVar);
                    eVar2.f58696l.add(fVar);
                    eVar.f58696l.add(fVar);
                }
            }
        }
        y1.d dVar11 = this.f58703b;
        y1.c[] cVarArr2 = dVar11.f58064F;
        y1.c cVar4 = cVarArr2[0];
        y1.c cVar5 = cVar4.f58055d;
        if (cVar5 != null && cVarArr2[1].f58055d != null) {
            if (dVar11.q()) {
                eVar2.f58690f = this.f58703b.f58064F[0].c();
                eVar.f58690f = -this.f58703b.f58064F[1].c();
                return;
            }
            e h13 = l.h(this.f58703b.f58064F[0]);
            e h14 = l.h(this.f58703b.f58064F[1]);
            h13.b(this);
            h14.b(this);
            this.f58711j = 4;
            return;
        }
        if (cVar5 != null) {
            e h15 = l.h(cVar4);
            if (h15 != null) {
                l.b(eVar2, h15, this.f58703b.f58064F[0].c());
                c(eVar, eVar2, 1, fVar);
                return;
            }
            return;
        }
        y1.c cVar6 = cVarArr2[1];
        if (cVar6.f58055d != null) {
            e h16 = l.h(cVar6);
            if (h16 != null) {
                l.b(eVar, h16, -this.f58703b.f58064F[1].c());
                c(eVar2, eVar, -1, fVar);
                return;
            }
            return;
        }
        if ((dVar11 instanceof y1.i) || (dVar3 = dVar11.f58067I) == null) {
            return;
        }
        l.b(eVar2, dVar3.f58089d.f58709h, dVar11.m());
        c(eVar, eVar2, 1, fVar);
    }

    @Override // z1.l
    public final void e() {
        e eVar = this.f58709h;
        if (eVar.f58694j) {
            this.f58703b.f58072N = eVar.f58691g;
        }
    }

    @Override // z1.l
    public final void f() {
        this.f58704c = null;
        this.f58709h.c();
        this.f58710i.c();
        this.f58706e.c();
        this.f58708g = false;
    }

    @Override // z1.l
    public final boolean k() {
        return this.f58705d != 3 || this.f58703b.f58095j == 0;
    }

    public final void n() {
        this.f58708g = false;
        e eVar = this.f58709h;
        eVar.c();
        eVar.f58694j = false;
        e eVar2 = this.f58710i;
        eVar2.c();
        eVar2.f58694j = false;
        this.f58706e.f58694j = false;
    }

    public final String toString() {
        return "HorizontalRun " + this.f58703b.f58081W;
    }
}
