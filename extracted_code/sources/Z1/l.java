package z1;

import g0.AbstractC3328c;

/* loaded from: classes3.dex */
public abstract class l implements InterfaceC5371d {

    /* renamed from: a, reason: collision with root package name */
    public int f58702a;

    /* renamed from: b, reason: collision with root package name */
    public y1.d f58703b;

    /* renamed from: c, reason: collision with root package name */
    public j f58704c;

    /* renamed from: d, reason: collision with root package name */
    public int f58705d;

    /* renamed from: e, reason: collision with root package name */
    public final f f58706e = new f(this);

    /* renamed from: f, reason: collision with root package name */
    public int f58707f = 0;

    /* renamed from: g, reason: collision with root package name */
    public boolean f58708g = false;

    /* renamed from: h, reason: collision with root package name */
    public final e f58709h = new e(this);

    /* renamed from: i, reason: collision with root package name */
    public final e f58710i = new e(this);

    /* renamed from: j, reason: collision with root package name */
    public int f58711j = 1;

    public l(y1.d dVar) {
        this.f58703b = dVar;
    }

    public static void b(e eVar, e eVar2, int i10) {
        eVar.f58696l.add(eVar2);
        eVar.f58690f = i10;
        eVar2.f58695k.add(eVar);
    }

    public static e h(y1.c cVar) {
        y1.c cVar2 = cVar.f58055d;
        if (cVar2 == null) {
            return null;
        }
        y1.d dVar = cVar2.f58053b;
        i iVar = dVar.f58089d;
        k kVar = dVar.f58090e;
        int d7 = AbstractC3328c.d(cVar2.f58054c);
        if (d7 == 1) {
            return iVar.f58709h;
        }
        if (d7 == 2) {
            return kVar.f58709h;
        }
        if (d7 == 3) {
            return iVar.f58710i;
        }
        if (d7 == 4) {
            return kVar.f58710i;
        }
        if (d7 != 5) {
            return null;
        }
        return kVar.f58700k;
    }

    public static e i(y1.c cVar, int i10) {
        y1.c cVar2 = cVar.f58055d;
        if (cVar2 == null) {
            return null;
        }
        y1.d dVar = cVar2.f58053b;
        l lVar = i10 == 0 ? dVar.f58089d : dVar.f58090e;
        int d7 = AbstractC3328c.d(cVar2.f58054c);
        if (d7 == 1 || d7 == 2) {
            return lVar.f58709h;
        }
        if (d7 == 3 || d7 == 4) {
            return lVar.f58710i;
        }
        return null;
    }

    public final void c(e eVar, e eVar2, int i10, f fVar) {
        eVar.f58696l.add(eVar2);
        eVar.f58696l.add(this.f58706e);
        eVar.f58692h = i10;
        eVar.f58693i = fVar;
        eVar2.f58695k.add(eVar);
        fVar.f58695k.add(eVar);
    }

    public abstract void d();

    public abstract void e();

    public abstract void f();

    public final int g(int i10, int i11) {
        if (i11 == 0) {
            y1.d dVar = this.f58703b;
            int i12 = dVar.n;
            int max = Math.max(dVar.m, i10);
            if (i12 > 0) {
                max = Math.min(i12, i10);
            }
            if (max != i10) {
                return max;
            }
        } else {
            y1.d dVar2 = this.f58703b;
            int i13 = dVar2.f58100q;
            int max2 = Math.max(dVar2.f58099p, i10);
            if (i13 > 0) {
                max2 = Math.min(i13, i10);
            }
            if (max2 != i10) {
                return max2;
            }
        }
        return i10;
    }

    public long j() {
        if (this.f58706e.f58694j) {
            return r0.f58691g;
        }
        return 0L;
    }

    public abstract boolean k();

    public final void l(y1.c cVar, y1.c cVar2, int i10) {
        e h6 = h(cVar);
        e h10 = h(cVar2);
        if (h6.f58694j && h10.f58694j) {
            int c2 = cVar.c() + h6.f58691g;
            int c4 = h10.f58691g - cVar2.c();
            int i11 = c4 - c2;
            f fVar = this.f58706e;
            if (!fVar.f58694j && this.f58705d == 3) {
                int i12 = this.f58702a;
                if (i12 == 0) {
                    fVar.d(g(i11, i10));
                } else if (i12 == 1) {
                    fVar.d(Math.min(g(fVar.m, i10), i11));
                } else if (i12 == 2) {
                    y1.d dVar = this.f58703b;
                    y1.d dVar2 = dVar.f58067I;
                    if (dVar2 != null) {
                        if ((i10 == 0 ? dVar2.f58089d : dVar2.f58090e).f58706e.f58694j) {
                            fVar.d(g((int) ((r6.f58691g * (i10 == 0 ? dVar.f58098o : dVar.f58101r)) + 0.5f), i10));
                        }
                    }
                } else if (i12 == 3) {
                    y1.d dVar3 = this.f58703b;
                    l lVar = dVar3.f58089d;
                    l lVar2 = dVar3.f58090e;
                    if (lVar.f58705d != 3 || lVar.f58702a != 3 || lVar2.f58705d != 3 || lVar2.f58702a != 3) {
                        if (i10 == 0) {
                            lVar = lVar2;
                        }
                        if (lVar.f58706e.f58694j) {
                            float f6 = dVar3.f58070L;
                            fVar.d(i10 == 1 ? (int) ((r6.f58691g / f6) + 0.5f) : (int) ((f6 * r6.f58691g) + 0.5f));
                        }
                    }
                }
            }
            if (fVar.f58694j) {
                int i13 = fVar.f58691g;
                e eVar = this.f58710i;
                e eVar2 = this.f58709h;
                if (i13 == i11) {
                    eVar2.d(c2);
                    eVar.d(c4);
                    return;
                }
                y1.d dVar4 = this.f58703b;
                float f10 = i10 == 0 ? dVar4.f58077S : dVar4.f58078T;
                if (h6 == h10) {
                    c2 = h6.f58691g;
                    c4 = h10.f58691g;
                    f10 = 0.5f;
                }
                eVar2.d((int) ((((c4 - c2) - i13) * f10) + c2 + 0.5f));
                eVar.d(eVar2.f58691g + fVar.f58691g);
            }
        }
    }
}
