package z1;

import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: z1.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C5370c extends l {

    /* renamed from: k, reason: collision with root package name */
    public final ArrayList f58683k;

    /* renamed from: l, reason: collision with root package name */
    public int f58684l;

    public C5370c(y1.d dVar, int i10) {
        super(dVar);
        y1.d dVar2;
        ArrayList arrayList = new ArrayList();
        this.f58683k = arrayList;
        this.f58707f = i10;
        y1.d dVar3 = this.f58703b;
        y1.d k10 = dVar3.k(i10);
        while (true) {
            dVar2 = dVar3;
            dVar3 = k10;
            if (dVar3 == null) {
                break;
            } else {
                k10 = dVar3.k(this.f58707f);
            }
        }
        this.f58703b = dVar2;
        int i11 = this.f58707f;
        arrayList.add(i11 == 0 ? dVar2.f58089d : i11 == 1 ? dVar2.f58090e : null);
        y1.d j10 = dVar2.j(this.f58707f);
        while (j10 != null) {
            int i12 = this.f58707f;
            arrayList.add(i12 == 0 ? j10.f58089d : i12 == 1 ? j10.f58090e : null);
            j10 = j10.j(this.f58707f);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            l lVar = (l) it.next();
            int i13 = this.f58707f;
            if (i13 == 0) {
                lVar.f58703b.f58087b = this;
            } else if (i13 == 1) {
                lVar.f58703b.f58088c = this;
            }
        }
        if (this.f58707f == 0 && ((y1.e) this.f58703b.f58067I).f58113h0 && arrayList.size() > 1) {
            this.f58703b = ((l) j0.f.d(1, arrayList)).f58703b;
        }
        this.f58684l = this.f58707f == 0 ? this.f58703b.f58082X : this.f58703b.f58083Y;
    }

    /* JADX WARN: Code restructure failed: missing block: B:116:0x019a, code lost:
    
        if (r1 != r10) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x01bf, code lost:
    
        r3.d(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x01bc, code lost:
    
        r14 = r14 + 1;
        r10 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x01ba, code lost:
    
        if (r1 != r10) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:296:0x03b1, code lost:
    
        r2 = r2 - r13;
     */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00df  */
    @Override // z1.InterfaceC5371d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(z1.InterfaceC5371d r28) {
        /*
            Method dump skipped, instructions count: 976
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: z1.C5370c.a(z1.d):void");
    }

    @Override // z1.l
    public final void d() {
        ArrayList arrayList = this.f58683k;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((l) it.next()).d();
        }
        int size = arrayList.size();
        if (size < 1) {
            return;
        }
        y1.d dVar = ((l) arrayList.get(0)).f58703b;
        y1.d dVar2 = ((l) arrayList.get(size - 1)).f58703b;
        int i10 = this.f58707f;
        e eVar = this.f58710i;
        e eVar2 = this.f58709h;
        if (i10 == 0) {
            y1.c cVar = dVar.f58106x;
            y1.c cVar2 = dVar2.f58108z;
            e i11 = l.i(cVar, 0);
            int c2 = cVar.c();
            y1.d m = m();
            if (m != null) {
                c2 = m.f58106x.c();
            }
            if (i11 != null) {
                l.b(eVar2, i11, c2);
            }
            e i12 = l.i(cVar2, 0);
            int c4 = cVar2.c();
            y1.d n = n();
            if (n != null) {
                c4 = n.f58108z.c();
            }
            if (i12 != null) {
                l.b(eVar, i12, -c4);
            }
        } else {
            y1.c cVar3 = dVar.f58107y;
            y1.c cVar4 = dVar2.f58059A;
            e i13 = l.i(cVar3, 1);
            int c10 = cVar3.c();
            y1.d m6 = m();
            if (m6 != null) {
                c10 = m6.f58107y.c();
            }
            if (i13 != null) {
                l.b(eVar2, i13, c10);
            }
            e i14 = l.i(cVar4, 1);
            int c11 = cVar4.c();
            y1.d n3 = n();
            if (n3 != null) {
                c11 = n3.f58059A.c();
            }
            if (i14 != null) {
                l.b(eVar, i14, -c11);
            }
        }
        eVar2.f58685a = this;
        eVar.f58685a = this;
    }

    @Override // z1.l
    public final void e() {
        int i10 = 0;
        while (true) {
            ArrayList arrayList = this.f58683k;
            if (i10 >= arrayList.size()) {
                return;
            }
            ((l) arrayList.get(i10)).e();
            i10++;
        }
    }

    @Override // z1.l
    public final void f() {
        this.f58704c = null;
        Iterator it = this.f58683k.iterator();
        while (it.hasNext()) {
            ((l) it.next()).f();
        }
    }

    @Override // z1.l
    public final long j() {
        ArrayList arrayList = this.f58683k;
        int size = arrayList.size();
        long j10 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            j10 = r5.f58710i.f58690f + ((l) arrayList.get(i10)).j() + j10 + r5.f58709h.f58690f;
        }
        return j10;
    }

    @Override // z1.l
    public final boolean k() {
        ArrayList arrayList = this.f58683k;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (!((l) arrayList.get(i10)).k()) {
                return false;
            }
        }
        return true;
    }

    public final y1.d m() {
        int i10 = 0;
        while (true) {
            ArrayList arrayList = this.f58683k;
            if (i10 >= arrayList.size()) {
                return null;
            }
            y1.d dVar = ((l) arrayList.get(i10)).f58703b;
            if (dVar.f58080V != 8) {
                return dVar;
            }
            i10++;
        }
    }

    public final y1.d n() {
        ArrayList arrayList = this.f58683k;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            y1.d dVar = ((l) arrayList.get(size)).f58703b;
            if (dVar.f58080V != 8) {
                return dVar;
            }
        }
        return null;
    }

    public final String toString() {
        String concat = "ChainRun ".concat(this.f58707f == 0 ? "horizontal : " : "vertical : ");
        Iterator it = this.f58683k.iterator();
        while (it.hasNext()) {
            l lVar = (l) it.next();
            concat = j0.f.h(j0.f.h(concat, "<") + lVar, "> ");
        }
        return concat;
    }
}
