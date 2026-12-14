package z1;

import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes3.dex */
public final class h extends l {
    @Override // z1.InterfaceC5371d
    public final void a(InterfaceC5371d interfaceC5371d) {
        y1.a aVar = (y1.a) this.f58703b;
        int i10 = aVar.f58034f0;
        e eVar = this.f58709h;
        Iterator it = eVar.f58696l.iterator();
        int i11 = 0;
        int i12 = -1;
        while (it.hasNext()) {
            int i13 = ((e) it.next()).f58691g;
            if (i12 == -1 || i13 < i12) {
                i12 = i13;
            }
            if (i11 < i13) {
                i11 = i13;
            }
        }
        if (i10 == 0 || i10 == 2) {
            eVar.d(i12 + aVar.f58036h0);
        } else {
            eVar.d(i11 + aVar.f58036h0);
        }
    }

    @Override // z1.l
    public final void d() {
        y1.d dVar = this.f58703b;
        if (dVar instanceof y1.a) {
            e eVar = this.f58709h;
            eVar.f58686b = true;
            ArrayList arrayList = eVar.f58696l;
            y1.a aVar = (y1.a) dVar;
            int i10 = aVar.f58034f0;
            boolean z5 = aVar.f58035g0;
            int i11 = 0;
            if (i10 == 0) {
                eVar.f58689e = 4;
                while (i11 < aVar.f58182e0) {
                    y1.d dVar2 = aVar.f58181d0[i11];
                    if (z5 || dVar2.f58080V != 8) {
                        e eVar2 = dVar2.f58089d.f58709h;
                        eVar2.f58695k.add(eVar);
                        arrayList.add(eVar2);
                    }
                    i11++;
                }
                m(this.f58703b.f58089d.f58709h);
                m(this.f58703b.f58089d.f58710i);
                return;
            }
            if (i10 == 1) {
                eVar.f58689e = 5;
                while (i11 < aVar.f58182e0) {
                    y1.d dVar3 = aVar.f58181d0[i11];
                    if (z5 || dVar3.f58080V != 8) {
                        e eVar3 = dVar3.f58089d.f58710i;
                        eVar3.f58695k.add(eVar);
                        arrayList.add(eVar3);
                    }
                    i11++;
                }
                m(this.f58703b.f58089d.f58709h);
                m(this.f58703b.f58089d.f58710i);
                return;
            }
            if (i10 == 2) {
                eVar.f58689e = 6;
                while (i11 < aVar.f58182e0) {
                    y1.d dVar4 = aVar.f58181d0[i11];
                    if (z5 || dVar4.f58080V != 8) {
                        e eVar4 = dVar4.f58090e.f58709h;
                        eVar4.f58695k.add(eVar);
                        arrayList.add(eVar4);
                    }
                    i11++;
                }
                m(this.f58703b.f58090e.f58709h);
                m(this.f58703b.f58090e.f58710i);
                return;
            }
            if (i10 != 3) {
                return;
            }
            eVar.f58689e = 7;
            while (i11 < aVar.f58182e0) {
                y1.d dVar5 = aVar.f58181d0[i11];
                if (z5 || dVar5.f58080V != 8) {
                    e eVar5 = dVar5.f58090e.f58710i;
                    eVar5.f58695k.add(eVar);
                    arrayList.add(eVar5);
                }
                i11++;
            }
            m(this.f58703b.f58090e.f58709h);
            m(this.f58703b.f58090e.f58710i);
        }
    }

    @Override // z1.l
    public final void e() {
        y1.d dVar = this.f58703b;
        if (dVar instanceof y1.a) {
            int i10 = ((y1.a) dVar).f58034f0;
            e eVar = this.f58709h;
            if (i10 == 0 || i10 == 1) {
                dVar.f58072N = eVar.f58691g;
            } else {
                dVar.f58073O = eVar.f58691g;
            }
        }
    }

    @Override // z1.l
    public final void f() {
        this.f58704c = null;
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
