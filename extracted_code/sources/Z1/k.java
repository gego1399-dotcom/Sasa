package z1;

import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import g0.AbstractC3328c;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class k extends l {

    /* renamed from: k, reason: collision with root package name */
    public e f58700k;

    /* renamed from: l, reason: collision with root package name */
    public C5368a f58701l;

    @Override // z1.InterfaceC5371d
    public final void a(InterfaceC5371d interfaceC5371d) {
        float f6;
        float f10;
        float f11;
        int i10;
        if (AbstractC3328c.d(this.f58711j) == 3) {
            y1.d dVar = this.f58703b;
            l(dVar.f58107y, dVar.f58059A, 1);
            return;
        }
        f fVar = this.f58706e;
        if (fVar.f58687c && !fVar.f58694j && this.f58705d == 3) {
            y1.d dVar2 = this.f58703b;
            int i11 = dVar2.f58096k;
            if (i11 == 2) {
                y1.d dVar3 = dVar2.f58067I;
                if (dVar3 != null) {
                    if (dVar3.f58090e.f58706e.f58694j) {
                        fVar.d((int) ((r5.f58691g * dVar2.f58101r) + 0.5f));
                    }
                }
            } else if (i11 == 3) {
                f fVar2 = dVar2.f58089d.f58706e;
                if (fVar2.f58694j) {
                    int i12 = dVar2.f58071M;
                    if (i12 == -1) {
                        f6 = fVar2.f58691g;
                        f10 = dVar2.f58070L;
                    } else if (i12 == 0) {
                        f11 = fVar2.f58691g * dVar2.f58070L;
                        i10 = (int) (f11 + 0.5f);
                        fVar.d(i10);
                    } else if (i12 != 1) {
                        i10 = 0;
                        fVar.d(i10);
                    } else {
                        f6 = fVar2.f58691g;
                        f10 = dVar2.f58070L;
                    }
                    f11 = f6 / f10;
                    i10 = (int) (f11 + 0.5f);
                    fVar.d(i10);
                }
            }
        }
        e eVar = this.f58709h;
        boolean z5 = eVar.f58687c;
        ArrayList arrayList = eVar.f58696l;
        if (z5) {
            e eVar2 = this.f58710i;
            boolean z6 = eVar2.f58687c;
            ArrayList arrayList2 = eVar2.f58696l;
            if (z6) {
                if (eVar.f58694j && eVar2.f58694j && fVar.f58694j) {
                    return;
                }
                if (!fVar.f58694j && this.f58705d == 3) {
                    y1.d dVar4 = this.f58703b;
                    if (dVar4.f58095j == 0 && !dVar4.r()) {
                        e eVar3 = (e) arrayList.get(0);
                        e eVar4 = (e) arrayList2.get(0);
                        int i13 = eVar3.f58691g + eVar.f58690f;
                        int i14 = eVar4.f58691g + eVar2.f58690f;
                        eVar.d(i13);
                        eVar2.d(i14);
                        fVar.d(i14 - i13);
                        return;
                    }
                }
                if (!fVar.f58694j && this.f58705d == 3 && this.f58702a == 1 && arrayList.size() > 0 && arrayList2.size() > 0) {
                    e eVar5 = (e) arrayList.get(0);
                    int i15 = (((e) arrayList2.get(0)).f58691g + eVar2.f58690f) - (eVar5.f58691g + eVar.f58690f);
                    int i16 = fVar.m;
                    if (i15 < i16) {
                        fVar.d(i15);
                    } else {
                        fVar.d(i16);
                    }
                }
                if (fVar.f58694j && arrayList.size() > 0 && arrayList2.size() > 0) {
                    e eVar6 = (e) arrayList.get(0);
                    e eVar7 = (e) arrayList2.get(0);
                    int i17 = eVar6.f58691g;
                    int i18 = eVar.f58690f + i17;
                    int i19 = eVar7.f58691g;
                    int i20 = eVar2.f58690f + i19;
                    float f12 = this.f58703b.f58078T;
                    if (eVar6 == eVar7) {
                        f12 = 0.5f;
                    } else {
                        i17 = i18;
                        i19 = i20;
                    }
                    eVar.d((int) ((((i19 - i17) - fVar.f58691g) * f12) + i17 + 0.5f));
                    eVar2.d(eVar.f58691g + fVar.f58691g);
                }
            }
        }
    }

    @Override // z1.l
    public final void d() {
        y1.d dVar;
        y1.d dVar2;
        y1.d dVar3;
        y1.d dVar4;
        e eVar = this.f58700k;
        y1.d dVar5 = this.f58703b;
        boolean z5 = dVar5.f58085a;
        f fVar = this.f58706e;
        if (z5) {
            fVar.d(dVar5.i());
        }
        boolean z6 = fVar.f58694j;
        ArrayList arrayList = fVar.f58695k;
        ArrayList arrayList2 = fVar.f58696l;
        e eVar2 = this.f58710i;
        e eVar3 = this.f58709h;
        if (!z6) {
            y1.d dVar6 = this.f58703b;
            this.f58705d = dVar6.c0[1];
            if (dVar6.f58105w) {
                this.f58701l = new C5368a(this);
            }
            int i10 = this.f58705d;
            if (i10 != 3) {
                if (i10 == 4 && (dVar4 = this.f58703b.f58067I) != null) {
                    k kVar = dVar4.f58090e;
                    if (dVar4.c0[1] == 1) {
                        int i11 = (dVar4.i() - this.f58703b.f58107y.c()) - this.f58703b.f58059A.c();
                        l.b(eVar3, kVar.f58709h, this.f58703b.f58107y.c());
                        l.b(eVar2, kVar.f58710i, -this.f58703b.f58059A.c());
                        fVar.d(i11);
                        return;
                    }
                }
                if (i10 == 1) {
                    fVar.d(this.f58703b.i());
                }
            }
        } else if (this.f58705d == 4 && (dVar2 = (dVar = this.f58703b).f58067I) != null) {
            k kVar2 = dVar2.f58090e;
            if (dVar2.c0[1] == 1) {
                l.b(eVar3, kVar2.f58709h, dVar.f58107y.c());
                l.b(eVar2, kVar2.f58710i, -this.f58703b.f58059A.c());
                return;
            }
        }
        boolean z10 = fVar.f58694j;
        if (z10) {
            y1.d dVar7 = this.f58703b;
            if (dVar7.f58085a) {
                y1.c[] cVarArr = dVar7.f58064F;
                y1.c cVar = cVarArr[2];
                y1.c cVar2 = cVar.f58055d;
                if (cVar2 != null && cVarArr[3].f58055d != null) {
                    if (dVar7.r()) {
                        eVar3.f58690f = this.f58703b.f58064F[2].c();
                        eVar2.f58690f = -this.f58703b.f58064F[3].c();
                    } else {
                        e h6 = l.h(this.f58703b.f58064F[2]);
                        if (h6 != null) {
                            l.b(eVar3, h6, this.f58703b.f58064F[2].c());
                        }
                        e h10 = l.h(this.f58703b.f58064F[3]);
                        if (h10 != null) {
                            l.b(eVar2, h10, -this.f58703b.f58064F[3].c());
                        }
                        eVar3.f58686b = true;
                        eVar2.f58686b = true;
                    }
                    y1.d dVar8 = this.f58703b;
                    if (dVar8.f58105w) {
                        l.b(eVar, eVar3, dVar8.f58074P);
                        return;
                    }
                    return;
                }
                if (cVar2 != null) {
                    e h11 = l.h(cVar);
                    if (h11 != null) {
                        l.b(eVar3, h11, this.f58703b.f58064F[2].c());
                        l.b(eVar2, eVar3, fVar.f58691g);
                        y1.d dVar9 = this.f58703b;
                        if (dVar9.f58105w) {
                            l.b(eVar, eVar3, dVar9.f58074P);
                            return;
                        }
                        return;
                    }
                    return;
                }
                y1.c cVar3 = cVarArr[3];
                if (cVar3.f58055d != null) {
                    e h12 = l.h(cVar3);
                    if (h12 != null) {
                        l.b(eVar2, h12, -this.f58703b.f58064F[3].c());
                        l.b(eVar3, eVar2, -fVar.f58691g);
                    }
                    y1.d dVar10 = this.f58703b;
                    if (dVar10.f58105w) {
                        l.b(eVar, eVar3, dVar10.f58074P);
                        return;
                    }
                    return;
                }
                y1.c cVar4 = cVarArr[4];
                if (cVar4.f58055d != null) {
                    e h13 = l.h(cVar4);
                    if (h13 != null) {
                        l.b(eVar, h13, 0);
                        l.b(eVar3, eVar, -this.f58703b.f58074P);
                        l.b(eVar2, eVar3, fVar.f58691g);
                        return;
                    }
                    return;
                }
                if ((dVar7 instanceof y1.i) || dVar7.f58067I == null || dVar7.g(7).f58055d != null) {
                    return;
                }
                y1.d dVar11 = this.f58703b;
                l.b(eVar3, dVar11.f58067I.f58090e.f58709h, dVar11.n());
                l.b(eVar2, eVar3, fVar.f58691g);
                y1.d dVar12 = this.f58703b;
                if (dVar12.f58105w) {
                    l.b(eVar, eVar3, dVar12.f58074P);
                    return;
                }
                return;
            }
        }
        if (z10 || this.f58705d != 3) {
            fVar.b(this);
        } else {
            y1.d dVar13 = this.f58703b;
            int i12 = dVar13.f58096k;
            if (i12 == 2) {
                y1.d dVar14 = dVar13.f58067I;
                if (dVar14 != null) {
                    f fVar2 = dVar14.f58090e.f58706e;
                    arrayList2.add(fVar2);
                    fVar2.f58695k.add(fVar);
                    fVar.f58686b = true;
                    arrayList.add(eVar3);
                    arrayList.add(eVar2);
                }
            } else if (i12 == 3 && !dVar13.r()) {
                y1.d dVar15 = this.f58703b;
                if (dVar15.f58095j != 3) {
                    f fVar3 = dVar15.f58089d.f58706e;
                    arrayList2.add(fVar3);
                    fVar3.f58695k.add(fVar);
                    fVar.f58686b = true;
                    arrayList.add(eVar3);
                    arrayList.add(eVar2);
                }
            }
        }
        y1.d dVar16 = this.f58703b;
        y1.c[] cVarArr2 = dVar16.f58064F;
        y1.c cVar5 = cVarArr2[2];
        y1.c cVar6 = cVar5.f58055d;
        if (cVar6 != null && cVarArr2[3].f58055d != null) {
            if (dVar16.r()) {
                eVar3.f58690f = this.f58703b.f58064F[2].c();
                eVar2.f58690f = -this.f58703b.f58064F[3].c();
            } else {
                e h14 = l.h(this.f58703b.f58064F[2]);
                e h15 = l.h(this.f58703b.f58064F[3]);
                h14.b(this);
                h15.b(this);
                this.f58711j = 4;
            }
            if (this.f58703b.f58105w) {
                c(eVar, eVar3, 1, this.f58701l);
            }
        } else if (cVar6 != null) {
            e h16 = l.h(cVar5);
            if (h16 != null) {
                l.b(eVar3, h16, this.f58703b.f58064F[2].c());
                c(eVar2, eVar3, 1, fVar);
                if (this.f58703b.f58105w) {
                    c(eVar, eVar3, 1, this.f58701l);
                }
                if (this.f58705d == 3) {
                    y1.d dVar17 = this.f58703b;
                    if (dVar17.f58070L > BitmapDescriptorFactory.HUE_RED) {
                        i iVar = dVar17.f58089d;
                        if (iVar.f58705d == 3) {
                            iVar.f58706e.f58695k.add(fVar);
                            arrayList2.add(this.f58703b.f58089d.f58706e);
                            fVar.f58685a = this;
                        }
                    }
                }
            }
        } else {
            y1.c cVar7 = cVarArr2[3];
            if (cVar7.f58055d != null) {
                e h17 = l.h(cVar7);
                if (h17 != null) {
                    l.b(eVar2, h17, -this.f58703b.f58064F[3].c());
                    c(eVar3, eVar2, -1, fVar);
                    if (this.f58703b.f58105w) {
                        c(eVar, eVar3, 1, this.f58701l);
                    }
                }
            } else {
                y1.c cVar8 = cVarArr2[4];
                if (cVar8.f58055d != null) {
                    e h18 = l.h(cVar8);
                    if (h18 != null) {
                        l.b(eVar, h18, 0);
                        c(eVar3, eVar, -1, this.f58701l);
                        c(eVar2, eVar3, 1, fVar);
                    }
                } else if (!(dVar16 instanceof y1.i) && (dVar3 = dVar16.f58067I) != null) {
                    l.b(eVar3, dVar3.f58090e.f58709h, dVar16.n());
                    c(eVar2, eVar3, 1, fVar);
                    if (this.f58703b.f58105w) {
                        c(eVar, eVar3, 1, this.f58701l);
                    }
                    if (this.f58705d == 3) {
                        y1.d dVar18 = this.f58703b;
                        if (dVar18.f58070L > BitmapDescriptorFactory.HUE_RED) {
                            i iVar2 = dVar18.f58089d;
                            if (iVar2.f58705d == 3) {
                                iVar2.f58706e.f58695k.add(fVar);
                                arrayList2.add(this.f58703b.f58089d.f58706e);
                                fVar.f58685a = this;
                            }
                        }
                    }
                }
            }
        }
        if (arrayList2.size() == 0) {
            fVar.f58687c = true;
        }
    }

    @Override // z1.l
    public final void e() {
        e eVar = this.f58709h;
        if (eVar.f58694j) {
            this.f58703b.f58073O = eVar.f58691g;
        }
    }

    @Override // z1.l
    public final void f() {
        this.f58704c = null;
        this.f58709h.c();
        this.f58710i.c();
        this.f58700k.c();
        this.f58706e.c();
        this.f58708g = false;
    }

    @Override // z1.l
    public final boolean k() {
        return this.f58705d != 3 || this.f58703b.f58096k == 0;
    }

    public final void m() {
        this.f58708g = false;
        e eVar = this.f58709h;
        eVar.c();
        eVar.f58694j = false;
        e eVar2 = this.f58710i;
        eVar2.c();
        eVar2.f58694j = false;
        e eVar3 = this.f58700k;
        eVar3.c();
        eVar3.f58694j = false;
        this.f58706e.f58694j = false;
    }

    public final String toString() {
        return "VerticalRun " + this.f58703b.f58081W;
    }
}
