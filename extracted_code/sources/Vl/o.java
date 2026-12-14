package Vl;

import A.AbstractC0032a;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import z1.C5368a;
import z1.C5369b;
import z1.C5370c;
import z1.InterfaceC5371d;

/* loaded from: classes4.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17170a = 1;

    /* renamed from: b, reason: collision with root package name */
    public boolean f17171b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f17172c;

    /* renamed from: d, reason: collision with root package name */
    public Object f17173d;

    /* renamed from: e, reason: collision with root package name */
    public Object f17174e;

    /* renamed from: f, reason: collision with root package name */
    public Serializable f17175f;

    /* renamed from: g, reason: collision with root package name */
    public Object f17176g;

    /* renamed from: h, reason: collision with root package name */
    public Object f17177h;

    /* renamed from: i, reason: collision with root package name */
    public Object f17178i;

    public /* synthetic */ o() {
    }

    public void a(z1.e eVar, int i10, ArrayList arrayList, z1.j jVar) {
        z1.l lVar = eVar.f58688d;
        z1.j jVar2 = lVar.f58704c;
        z1.e eVar2 = lVar.f58710i;
        z1.e eVar3 = lVar.f58709h;
        if (jVar2 == null) {
            y1.e eVar4 = (y1.e) this.f17173d;
            if (lVar == eVar4.f58089d || lVar == eVar4.f58090e) {
                return;
            }
            if (jVar == null) {
                jVar = new z1.j();
                jVar.f58698a = null;
                jVar.f58699b = new ArrayList();
                jVar.f58698a = lVar;
                arrayList.add(jVar);
            }
            lVar.f58704c = jVar;
            jVar.f58699b.add(lVar);
            Iterator it = eVar3.f58695k.iterator();
            while (it.hasNext()) {
                InterfaceC5371d interfaceC5371d = (InterfaceC5371d) it.next();
                if (interfaceC5371d instanceof z1.e) {
                    a((z1.e) interfaceC5371d, i10, arrayList, jVar);
                }
            }
            Iterator it2 = eVar2.f58695k.iterator();
            while (it2.hasNext()) {
                InterfaceC5371d interfaceC5371d2 = (InterfaceC5371d) it2.next();
                if (interfaceC5371d2 instanceof z1.e) {
                    a((z1.e) interfaceC5371d2, i10, arrayList, jVar);
                }
            }
            if (i10 == 1 && (lVar instanceof z1.k)) {
                Iterator it3 = ((z1.k) lVar).f58700k.f58695k.iterator();
                while (it3.hasNext()) {
                    InterfaceC5371d interfaceC5371d3 = (InterfaceC5371d) it3.next();
                    if (interfaceC5371d3 instanceof z1.e) {
                        a((z1.e) interfaceC5371d3, i10, arrayList, jVar);
                    }
                }
            }
            Iterator it4 = eVar3.f58696l.iterator();
            while (it4.hasNext()) {
                a((z1.e) it4.next(), i10, arrayList, jVar);
            }
            Iterator it5 = eVar2.f58696l.iterator();
            while (it5.hasNext()) {
                a((z1.e) it5.next(), i10, arrayList, jVar);
            }
            if (i10 == 1 && (lVar instanceof z1.k)) {
                Iterator it6 = ((z1.k) lVar).f58700k.f58696l.iterator();
                while (it6.hasNext()) {
                    a((z1.e) it6.next(), i10, arrayList, jVar);
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x023a, code lost:
    
        if (r4[3].f58055d != null) goto L133;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x023d, code lost:
    
        r4 = r7;
        r3 = 1;
        r6 = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0241, code lost:
    
        f(r10, 0, r7, 0, r9);
        r0.d(r9.l());
        r11.d(r9.i());
        r9.f58085a = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x019f, code lost:
    
        r10 = r5;
        r4 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x00e5, code lost:
    
        if (r15 != 3) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x00e7, code lost:
    
        if (r3 != r10) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x00e9, code lost:
    
        f(r10, 0, r10, 0, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x00f2, code lost:
    
        r8 = r9.i();
        f(1, (int) ((r8 * r9.f58070L) + 0.5f), 1, r8, r9);
        r0.d(r9.l());
        r11.d(r9.i());
        r9.f58085a = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0121, code lost:
    
        if (r15 != 1) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x0123, code lost:
    
        f(r10, 0, r3, 0, r9);
        r0.m = r9.l();
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x0134, code lost:
    
        if (r15 != 2) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x0136, code lost:
    
        r5 = r2[0];
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x0138, code lost:
    
        if (r5 == 1) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x013b, code lost:
    
        if (r5 != 4) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x013e, code lost:
    
        r7 = r3;
        r3 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x0141, code lost:
    
        r5 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x0142, code lost:
    
        r6 = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x0144, code lost:
    
        f(1, (int) ((r12 * r25.l()) + 0.5f), r3, r9.i(), r9);
        r0.d(r9.l());
        r11.d(r9.i());
        r9.f58085a = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x016a, code lost:
    
        r7 = r3;
        r3 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x0172, code lost:
    
        if (r4[0].f58055d == null) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x0178, code lost:
    
        if (r4[1].f58055d != null) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x017a, code lost:
    
        f(r10, 0, r7, 0, r9);
        r0.d(r9.l());
        r11.d(r9.i());
        r9.f58085a = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x0194, code lost:
    
        r7 = r3;
        r5 = r10;
        r3 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x00cc, code lost:
    
        if (r3 == 2) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00c3, code lost:
    
        if (r13 == 2) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00d6, code lost:
    
        if (r13 != 3) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00d8, code lost:
    
        if (r3 == r10) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00db, code lost:
    
        if (r3 != 1) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00de, code lost:
    
        r7 = r3;
        r3 = 1;
        r6 = 3;
        r5 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0198, code lost:
    
        if (r7 != r6) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x019a, code lost:
    
        if (r13 == r5) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x019c, code lost:
    
        if (r13 != r3) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x01a5, code lost:
    
        if (r1 != r6) goto L116;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x01a7, code lost:
    
        if (r13 != r5) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x01a9, code lost:
    
        f(r5, 0, r5, 0, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x01b1, code lost:
    
        r6 = r9.l();
        r1 = r9.f58070L;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x01ba, code lost:
    
        if (r9.f58071M != (-1)) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x01bc, code lost:
    
        r1 = 1.0f / r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x01be, code lost:
    
        f(r3, r6, r3, (int) ((r6 * r1) + 0.5f), r9);
        r0.d(r9.l());
        r11.d(r9.i());
        r9.f58085a = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x01dd, code lost:
    
        r10 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x01df, code lost:
    
        if (r1 != 1) goto L119;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x01e1, code lost:
    
        f(r13, 0, r10, 0, r9);
        r11.m = r9.i();
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x01f2, code lost:
    
        r5 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x01f6, code lost:
    
        if (r1 != 2) goto L128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x01f8, code lost:
    
        r4 = r2[1];
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x01fa, code lost:
    
        if (r4 == r3) goto L127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x01fd, code lost:
    
        if (r4 != 4) goto L126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0200, code lost:
    
        r13 = r5;
        r4 = r7;
        r6 = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01a1, code lost:
    
        r5 = r3;
        r3 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x025c, code lost:
    
        if (r13 != r6) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x025e, code lost:
    
        if (r4 != r6) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0260, code lost:
    
        if (r15 == r3) goto L150;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0262, code lost:
    
        if (r1 != r3) goto L140;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0266, code lost:
    
        if (r1 != 2) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0268, code lost:
    
        if (r15 != 2) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x026a, code lost:
    
        r1 = r2[0];
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x026c, code lost:
    
        if (r1 == r5) goto L146;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x026e, code lost:
    
        if (r1 != r5) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0270, code lost:
    
        r1 = r2[r3];
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0272, code lost:
    
        if (r1 == r5) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0274, code lost:
    
        if (r1 != r5) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0276, code lost:
    
        f(r5, (int) ((r12 * r25.l()) + 0.5f), r5, (int) ((r14 * r25.i()) + 0.5f), r9);
        r0.d(r9.l());
        r11.d(r9.i());
        r9.f58085a = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x02a1, code lost:
    
        f(r10, 0, r10, 0, r9);
        r0.m = r9.l();
        r11.m = r9.i();
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0204, code lost:
    
        f(r5, r9.l(), r3, (int) ((r14 * r25.i()) + 0.5f), r9);
        r0.d(r9.l());
        r11.d(r9.i());
        r9.f58085a = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x022a, code lost:
    
        r13 = r5;
        r5 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0232, code lost:
    
        if (r4[2].f58055d == null) goto L134;
     */
    /* JADX WARN: Removed duplicated region for block: B:136:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x02e6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void b(y1.e r25) {
        /*
            Method dump skipped, instructions count: 771
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Vl.o.b(y1.e):void");
    }

    public void c() {
        y1.e eVar = (y1.e) this.f17173d;
        ArrayList arrayList = (ArrayList) this.f17178i;
        ArrayList arrayList2 = (ArrayList) this.f17175f;
        arrayList2.clear();
        y1.e eVar2 = (y1.e) this.f17174e;
        eVar2.f58089d.f();
        z1.k kVar = eVar2.f58090e;
        kVar.f();
        arrayList2.add(eVar2.f58089d);
        arrayList2.add(kVar);
        Iterator it = eVar2.f58109d0.iterator();
        HashSet hashSet = null;
        while (it.hasNext()) {
            y1.d dVar = (y1.d) it.next();
            if (dVar instanceof y1.h) {
                z1.g gVar = new z1.g(dVar);
                dVar.f58089d.f();
                dVar.f58090e.f();
                gVar.f58707f = ((y1.h) dVar).f58180h0;
                arrayList2.add(gVar);
            } else {
                if (dVar.q()) {
                    if (dVar.f58087b == null) {
                        dVar.f58087b = new C5370c(dVar, 0);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(dVar.f58087b);
                } else {
                    arrayList2.add(dVar.f58089d);
                }
                if (dVar.r()) {
                    if (dVar.f58088c == null) {
                        dVar.f58088c = new C5370c(dVar, 1);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(dVar.f58088c);
                } else {
                    arrayList2.add(dVar.f58090e);
                }
                if (dVar instanceof y1.i) {
                    arrayList2.add(new z1.h(dVar));
                }
            }
        }
        if (hashSet != null) {
            arrayList2.addAll(hashSet);
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            ((z1.l) it2.next()).f();
        }
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            z1.l lVar = (z1.l) it3.next();
            if (lVar.f58703b != eVar2) {
                lVar.d();
            }
        }
        arrayList.clear();
        e(eVar.f58089d, 0, arrayList);
        e(eVar.f58090e, 1, arrayList);
        this.f17171b = false;
    }

    public int d(y1.e eVar, int i10) {
        ArrayList arrayList;
        int i11;
        long max;
        float f6;
        y1.e eVar2 = eVar;
        ArrayList arrayList2 = (ArrayList) this.f17178i;
        int size = arrayList2.size();
        long j10 = 0;
        int i12 = 0;
        long j11 = 0;
        while (i12 < size) {
            z1.l lVar = ((z1.j) arrayList2.get(i12)).f58698a;
            if (!(lVar instanceof C5370c) ? !(i10 != 0 ? (lVar instanceof z1.k) : (lVar instanceof z1.i)) : ((C5370c) lVar).f58707f != i10) {
                z1.e eVar3 = (i10 == 0 ? eVar2.f58089d : eVar2.f58090e).f58709h;
                z1.e eVar4 = (i10 == 0 ? eVar2.f58089d : eVar2.f58090e).f58710i;
                z1.e eVar5 = lVar.f58709h;
                z1.e eVar6 = lVar.f58710i;
                boolean contains = eVar5.f58696l.contains(eVar3);
                boolean contains2 = eVar6.f58696l.contains(eVar4);
                long j12 = lVar.j();
                if (contains && contains2) {
                    long b7 = z1.j.b(eVar5, j10);
                    long a2 = z1.j.a(eVar6, j10);
                    long j13 = b7 - j12;
                    int i13 = eVar6.f58690f;
                    arrayList = arrayList2;
                    i11 = size;
                    if (j13 >= (-i13)) {
                        j13 += i13;
                    }
                    long j14 = eVar5.f58690f;
                    long j15 = ((-a2) - j12) - j14;
                    if (j15 >= j14) {
                        j15 -= j14;
                    }
                    y1.d dVar = lVar.f58703b;
                    if (i10 == 0) {
                        f6 = dVar.f58077S;
                    } else if (i10 == 1) {
                        f6 = dVar.f58078T;
                    } else {
                        dVar.getClass();
                        f6 = -1.0f;
                    }
                    float f10 = f6 > BitmapDescriptorFactory.HUE_RED ? (long) ((j13 / (1.0f - f6)) + (j15 / f6)) : 0L;
                    max = (eVar5.f58690f + ((((long) ((f10 * f6) + 0.5f)) + j12) + ((long) AbstractC0032a.a(1.0f, f6, f10, 0.5f)))) - eVar6.f58690f;
                } else {
                    arrayList = arrayList2;
                    i11 = size;
                    max = contains ? Math.max(z1.j.b(eVar5, eVar5.f58690f), eVar5.f58690f + j12) : contains2 ? Math.max(-z1.j.a(eVar6, eVar6.f58690f), (-eVar6.f58690f) + j12) : (lVar.j() + eVar5.f58690f) - eVar6.f58690f;
                }
            } else {
                arrayList = arrayList2;
                i11 = size;
                max = j10;
            }
            j11 = Math.max(j11, max);
            i12++;
            eVar2 = eVar;
            arrayList2 = arrayList;
            size = i11;
            j10 = 0;
        }
        return (int) j11;
    }

    public void e(z1.l lVar, int i10, ArrayList arrayList) {
        z1.e eVar = lVar.f58709h;
        z1.e eVar2 = lVar.f58710i;
        Iterator it = eVar.f58695k.iterator();
        while (it.hasNext()) {
            InterfaceC5371d interfaceC5371d = (InterfaceC5371d) it.next();
            if (interfaceC5371d instanceof z1.e) {
                a((z1.e) interfaceC5371d, i10, arrayList, null);
            } else if (interfaceC5371d instanceof z1.l) {
                a(((z1.l) interfaceC5371d).f58709h, i10, arrayList, null);
            }
        }
        Iterator it2 = eVar2.f58695k.iterator();
        while (it2.hasNext()) {
            InterfaceC5371d interfaceC5371d2 = (InterfaceC5371d) it2.next();
            if (interfaceC5371d2 instanceof z1.e) {
                a((z1.e) interfaceC5371d2, i10, arrayList, null);
            } else if (interfaceC5371d2 instanceof z1.l) {
                a(((z1.l) interfaceC5371d2).f58710i, i10, arrayList, null);
            }
        }
        if (i10 == 1) {
            Iterator it3 = ((z1.k) lVar).f58700k.f58695k.iterator();
            while (it3.hasNext()) {
                InterfaceC5371d interfaceC5371d3 = (InterfaceC5371d) it3.next();
                if (interfaceC5371d3 instanceof z1.e) {
                    a((z1.e) interfaceC5371d3, i10, arrayList, null);
                }
            }
        }
    }

    public void f(int i10, int i11, int i12, int i13, y1.d dVar) {
        C5369b c5369b = (C5369b) this.f17177h;
        c5369b.f58673a = i10;
        c5369b.f58674b = i12;
        c5369b.f58675c = i11;
        c5369b.f58676d = i13;
        ((A1.e) this.f17176g).a(dVar, c5369b);
        dVar.y(c5369b.f58677e);
        dVar.v(c5369b.f58678f);
        dVar.f58105w = c5369b.f58680h;
        int i14 = c5369b.f58679g;
        dVar.f58074P = i14;
        dVar.f58105w = i14 > 0;
    }

    public void g() {
        C5368a c5368a;
        o oVar = this;
        Iterator it = ((y1.e) oVar.f17173d).f58109d0.iterator();
        while (it.hasNext()) {
            y1.d dVar = (y1.d) it.next();
            boolean z5 = dVar.f58085a;
            z1.i iVar = dVar.f58089d;
            z1.k kVar = dVar.f58090e;
            if (!z5) {
                int[] iArr = dVar.c0;
                int i10 = iArr[0];
                int i11 = iArr[1];
                int i12 = dVar.f58095j;
                int i13 = dVar.f58096k;
                boolean z6 = false;
                boolean z10 = i10 == 2 || (i10 == 3 && i12 == 1);
                if (i11 == 2 || (i11 == 3 && i13 == 1)) {
                    z6 = true;
                }
                z1.f fVar = iVar.f58706e;
                z1.f fVar2 = iVar.f58706e;
                boolean z11 = fVar.f58694j;
                z1.f fVar3 = kVar.f58706e;
                z1.f fVar4 = kVar.f58706e;
                boolean z12 = fVar3.f58694j;
                boolean z13 = z10;
                if (z11 && z12) {
                    oVar.f(1, fVar.f58691g, 1, fVar3.f58691g, dVar);
                    dVar.f58085a = true;
                } else if (z11 && z6) {
                    f(1, fVar.f58691g, 2, fVar3.f58691g, dVar);
                    if (i11 == 3) {
                        fVar4.m = dVar.i();
                    } else {
                        fVar4.d(dVar.i());
                        dVar.f58085a = true;
                    }
                } else if (z12 && z13) {
                    f(2, fVar.f58691g, 1, fVar3.f58691g, dVar);
                    if (i10 == 3) {
                        fVar2.m = dVar.l();
                    } else {
                        fVar2.d(dVar.l());
                        dVar.f58085a = true;
                    }
                }
                if (dVar.f58085a && (c5368a = kVar.f58701l) != null) {
                    c5368a.d(dVar.f58074P);
                }
                oVar = this;
            }
        }
    }

    public String toString() {
        switch (this.f17170a) {
            case 0:
                Map map = (Map) this.f17178i;
                Long l10 = (Long) this.f17177h;
                Long l11 = (Long) this.f17176g;
                Long l12 = (Long) this.f17175f;
                Long l13 = (Long) this.f17174e;
                ArrayList arrayList = new ArrayList();
                if (this.f17171b) {
                    arrayList.add("isRegularFile");
                }
                if (this.f17172c) {
                    arrayList.add("isDirectory");
                }
                if (l13 != null) {
                    arrayList.add("byteCount=" + l13);
                }
                if (l12 != null) {
                    arrayList.add("createdAt=" + l12);
                }
                if (l11 != null) {
                    arrayList.add("lastModifiedAt=" + l11);
                }
                if (l10 != null) {
                    arrayList.add("lastAccessedAt=" + l10);
                }
                if (!map.isEmpty()) {
                    arrayList.add("extras=" + map);
                }
                return CollectionsKt.T(arrayList, ", ", "FileMetadata(", ")", null, 56);
            default:
                return super.toString();
        }
    }

    public o(boolean z5, boolean z6, A a2, Long l10, Long l11, Long l12, Long l13, Map extras) {
        Intrinsics.d(extras, "extras");
        this.f17171b = z5;
        this.f17172c = z6;
        this.f17173d = a2;
        this.f17174e = l10;
        this.f17175f = l11;
        this.f17176g = l12;
        this.f17177h = l13;
        this.f17178i = kotlin.collections.y.y(extras);
    }

    public /* synthetic */ o(boolean z5, boolean z6, A a2, Long l10, Long l11, Long l12, Long l13) {
        this(z5, z6, a2, l10, l11, l12, l13, kotlin.collections.t.f50853a);
    }
}
