package z1;

/* loaded from: classes3.dex */
public final class g extends l {
    @Override // z1.InterfaceC5371d
    public final void a(InterfaceC5371d interfaceC5371d) {
        e eVar = this.f58709h;
        if (eVar.f58687c && !eVar.f58694j) {
            eVar.d((int) ((((e) eVar.f58696l.get(0)).f58691g * ((y1.h) this.f58703b).f58176d0) + 0.5f));
        }
    }

    @Override // z1.l
    public final void d() {
        y1.d dVar = this.f58703b;
        y1.h hVar = (y1.h) dVar;
        int i10 = hVar.f58177e0;
        int i11 = hVar.f58178f0;
        int i12 = hVar.f58180h0;
        e eVar = this.f58709h;
        if (i12 == 1) {
            if (i10 != -1) {
                eVar.f58696l.add(dVar.f58067I.f58089d.f58709h);
                this.f58703b.f58067I.f58089d.f58709h.f58695k.add(eVar);
                eVar.f58690f = i10;
            } else if (i11 != -1) {
                eVar.f58696l.add(dVar.f58067I.f58089d.f58710i);
                this.f58703b.f58067I.f58089d.f58710i.f58695k.add(eVar);
                eVar.f58690f = -i11;
            } else {
                eVar.f58686b = true;
                eVar.f58696l.add(dVar.f58067I.f58089d.f58710i);
                this.f58703b.f58067I.f58089d.f58710i.f58695k.add(eVar);
            }
            m(this.f58703b.f58089d.f58709h);
            m(this.f58703b.f58089d.f58710i);
            return;
        }
        if (i10 != -1) {
            eVar.f58696l.add(dVar.f58067I.f58090e.f58709h);
            this.f58703b.f58067I.f58090e.f58709h.f58695k.add(eVar);
            eVar.f58690f = i10;
        } else if (i11 != -1) {
            eVar.f58696l.add(dVar.f58067I.f58090e.f58710i);
            this.f58703b.f58067I.f58090e.f58710i.f58695k.add(eVar);
            eVar.f58690f = -i11;
        } else {
            eVar.f58686b = true;
            eVar.f58696l.add(dVar.f58067I.f58090e.f58710i);
            this.f58703b.f58067I.f58090e.f58710i.f58695k.add(eVar);
        }
        m(this.f58703b.f58090e.f58709h);
        m(this.f58703b.f58090e.f58710i);
    }

    @Override // z1.l
    public final void e() {
        y1.d dVar = this.f58703b;
        int i10 = ((y1.h) dVar).f58180h0;
        e eVar = this.f58709h;
        if (i10 == 1) {
            dVar.f58072N = eVar.f58691g;
        } else {
            dVar.f58073O = eVar.f58691g;
        }
    }

    @Override // z1.l
    public final void f() {
        this.f58709h.c();
    }

    @Override // z1.l
    public final boolean k() {
        return false;
    }

    public final void m(e eVar) {
        e eVar2 = this.f58709h;
        eVar2.f58695k.add(eVar);
        eVar.f58696l.add(eVar2);
    }
}
