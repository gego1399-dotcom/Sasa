package M0;

import C2.C0224q;
import Q0.InterfaceC0716w;
import S0.AbstractC0880o;
import S0.AbstractC0881p;
import S0.z0;
import androidx.compose.ui.node.NodeCoordinator;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import t0.AbstractC4836q;
import y.C5248F;
import y.C5276t;
import z0.C5364b;

/* renamed from: M0.m, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0594m extends C0595n {

    /* renamed from: c, reason: collision with root package name */
    public final AbstractC4836q f10001c;

    /* renamed from: d, reason: collision with root package name */
    public final C0224q f10002d;

    /* renamed from: e, reason: collision with root package name */
    public final C5276t f10003e;

    /* renamed from: f, reason: collision with root package name */
    public NodeCoordinator f10004f;

    /* renamed from: g, reason: collision with root package name */
    public C0596o f10005g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f10006h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f10007i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f10008j;

    public C0594m(AbstractC4836q abstractC4836q) {
        this.f10001c = abstractC4836q;
        C0224q c0224q = new C0224q();
        c0224q.f2370c = new long[2];
        this.f10002d = c0224q;
        this.f10003e = new C5276t(2);
        this.f10007i = true;
        this.f10008j = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v0, types: [t0.q] */
    /* JADX WARN: Type inference failed for: r5v1, types: [t0.q] */
    /* JADX WARN: Type inference failed for: r5v37 */
    /* JADX WARN: Type inference failed for: r5v38, types: [t0.q] */
    /* JADX WARN: Type inference failed for: r5v39, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v40 */
    /* JADX WARN: Type inference failed for: r5v41 */
    /* JADX WARN: Type inference failed for: r5v42 */
    /* JADX WARN: Type inference failed for: r5v43 */
    /* JADX WARN: Type inference failed for: r5v44 */
    /* JADX WARN: Type inference failed for: r5v45 */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7, types: [int] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15, types: [j0.e] */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18, types: [j0.e] */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23 */
    @Override // M0.C0595n
    public final boolean a(C5276t c5276t, InterfaceC0716w interfaceC0716w, R6.p pVar, boolean z5) {
        C5276t c5276t2;
        C0224q c0224q;
        Object obj;
        boolean z6;
        boolean z10;
        C0596o c0596o;
        int i10;
        int i11;
        boolean z11;
        int i12;
        boolean z12;
        int i13;
        List list;
        w wVar;
        InterfaceC0716w interfaceC0716w2 = interfaceC0716w;
        boolean a2 = super.a(c5276t, interfaceC0716w, pVar, z5);
        AbstractC0881p abstractC0881p = this.f10001c;
        boolean z13 = true;
        if (abstractC0881p.n) {
            ?? r82 = 0;
            while (abstractC0881p != 0) {
                if (abstractC0881p instanceof z0) {
                    this.f10004f = AbstractC0880o.e((z0) abstractC0881p, 16);
                } else if ((abstractC0881p.f55000c & 16) != 0 && (abstractC0881p instanceof AbstractC0881p)) {
                    AbstractC4836q abstractC4836q = abstractC0881p.f14868p;
                    int i14 = 0;
                    abstractC0881p = abstractC0881p;
                    r82 = r82;
                    while (abstractC4836q != null) {
                        if ((abstractC4836q.f55000c & 16) != 0) {
                            i14++;
                            r82 = r82;
                            if (i14 == 1) {
                                abstractC0881p = abstractC4836q;
                            } else {
                                if (r82 == 0) {
                                    r82 = new j0.e(new AbstractC4836q[16]);
                                }
                                if (abstractC0881p != 0) {
                                    r82.b(abstractC0881p);
                                    abstractC0881p = 0;
                                }
                                r82.b(abstractC4836q);
                            }
                        }
                        abstractC4836q = abstractC4836q.f55003f;
                        abstractC0881p = abstractC0881p;
                        r82 = r82;
                    }
                    if (i14 == 1) {
                    }
                }
                abstractC0881p = AbstractC0880o.b(r82);
            }
            if (this.f10004f != null) {
                int g8 = c5276t.g();
                int i15 = 0;
                while (true) {
                    c5276t2 = this.f10003e;
                    c0224q = this.f10002d;
                    if (i15 >= g8) {
                        break;
                    }
                    long d7 = c5276t.d(i15);
                    w wVar2 = (w) c5276t.h(i15);
                    if (c0224q.c(d7)) {
                        boolean z14 = z13;
                        long j10 = wVar2.f10032g;
                        List list2 = wVar2.f10036k;
                        long j11 = wVar2.f10028c;
                        if ((((j10 & 9223372034707292159L) + 36028792732385279L) & (-9223372034707292160L)) == 0 && (((j11 & 9223372034707292159L) + 36028792732385279L) & (-9223372034707292160L)) == 0) {
                            z12 = z14;
                            z11 = a2;
                            ArrayList arrayList = new ArrayList((list2 == null ? CollectionsKt.emptyList() : list2).size());
                            if (list2 == null) {
                                list2 = CollectionsKt.emptyList();
                            }
                            int size = list2.size();
                            i12 = g8;
                            int i16 = 0;
                            while (i16 < size) {
                                int i17 = size;
                                C0584c c0584c = (C0584c) list2.get(i16);
                                long j12 = d7;
                                List list3 = list2;
                                long j13 = c0584c.f9976b;
                                if ((((j13 & 9223372034707292159L) + 36028792732385279L) & (-9223372034707292160L)) == 0) {
                                    list = list3;
                                    wVar = wVar2;
                                    long j14 = c0584c.f9975a;
                                    i13 = i16;
                                    NodeCoordinator nodeCoordinator = this.f10004f;
                                    Intrinsics.checkNotNull(nodeCoordinator);
                                    arrayList.add(new C0584c(j14, nodeCoordinator.Y0(interfaceC0716w2, j13), c0584c.f9977c));
                                } else {
                                    i13 = i16;
                                    list = list3;
                                    wVar = wVar2;
                                }
                                i16 = i13 + 1;
                                list2 = list;
                                size = i17;
                                d7 = j12;
                                wVar2 = wVar;
                            }
                            long j15 = d7;
                            NodeCoordinator nodeCoordinator2 = this.f10004f;
                            Intrinsics.checkNotNull(nodeCoordinator2);
                            long Y02 = nodeCoordinator2.Y0(interfaceC0716w2, j10);
                            NodeCoordinator nodeCoordinator3 = this.f10004f;
                            Intrinsics.checkNotNull(nodeCoordinator3);
                            w wVar3 = new w(wVar2.f10026a, wVar2.f10027b, nodeCoordinator3.Y0(interfaceC0716w2, j11), wVar2.f10029d, wVar2.f10030e, wVar2.f10031f, Y02, wVar2.f10033h, wVar2.f10034i, arrayList, wVar2.f10035j, wVar2.f10037l);
                            w wVar4 = wVar2.f10038o;
                            if (wVar4 == null) {
                                wVar4 = wVar2;
                            }
                            wVar3.f10038o = wVar4;
                            w wVar5 = wVar2.f10038o;
                            if (wVar5 != null) {
                                wVar2 = wVar5;
                            }
                            wVar3.f10038o = wVar2;
                            c5276t2.e(j15, wVar3);
                        } else {
                            z11 = a2;
                            i12 = g8;
                            z12 = z14;
                        }
                    } else {
                        z11 = a2;
                        i12 = g8;
                        z12 = z13;
                    }
                    i15++;
                    interfaceC0716w2 = interfaceC0716w;
                    z13 = z12;
                    g8 = i12;
                    a2 = z11;
                }
                boolean z15 = a2;
                boolean z16 = z13;
                if (c5276t2.g() == 0) {
                    c0224q.f2369b = 0;
                    this.f10009a.g();
                    return z16;
                }
                int i18 = c0224q.f2369b;
                while (true) {
                    i18--;
                    if (-1 >= i18) {
                        break;
                    }
                    if (c5276t.c(c0224q.f2370c[i18]) < 0 && i18 < (i11 = c0224q.f2369b)) {
                        int i19 = i11 - 1;
                        int i20 = i18;
                        while (i20 < i19) {
                            long[] jArr = c0224q.f2370c;
                            int i21 = i20 + 1;
                            jArr[i20] = jArr[i21];
                            i20 = i21;
                        }
                        c0224q.f2369b--;
                    }
                }
                ArrayList arrayList2 = new ArrayList(c5276t2.g());
                int g9 = c5276t2.g();
                for (int i22 = 0; i22 < g9; i22++) {
                    arrayList2.add(c5276t2.h(i22));
                }
                C0596o c0596o2 = new C0596o(arrayList2, pVar);
                int size2 = arrayList2.size();
                int i23 = 0;
                while (true) {
                    if (i23 >= size2) {
                        obj = null;
                        break;
                    }
                    obj = arrayList2.get(i23);
                    if (pVar.d(((w) obj).f10026a)) {
                        break;
                    }
                    i23++;
                }
                w wVar6 = (w) obj;
                if (wVar6 != null) {
                    boolean z17 = wVar6.f10029d;
                    if (z5) {
                        z6 = false;
                        if (!this.f10007i && (z17 || wVar6.f10033h)) {
                            NodeCoordinator nodeCoordinator4 = this.f10004f;
                            Intrinsics.checkNotNull(nodeCoordinator4);
                            long j16 = nodeCoordinator4.f12599c;
                            long j17 = wVar6.f10028c;
                            float intBitsToFloat = Float.intBitsToFloat((int) (j17 >> 32));
                            float intBitsToFloat2 = Float.intBitsToFloat((int) (j17 & 4294967295L));
                            int i24 = (int) (j16 >> 32);
                            this.f10007i = !((intBitsToFloat2 > ((float) ((int) (j16 & 4294967295L))) ? z16 : false) | (intBitsToFloat > ((float) i24) ? z16 : false) | (intBitsToFloat < BitmapDescriptorFactory.HUE_RED ? z16 : false) | (intBitsToFloat2 < BitmapDescriptorFactory.HUE_RED ? z16 : false));
                        }
                    } else {
                        z6 = false;
                        this.f10007i = false;
                    }
                    boolean z18 = this.f10007i;
                    boolean z19 = this.f10006h;
                    if (z18 == z19 || !((i10 = c0596o2.f10015e) == 3 || i10 == 4 || i10 == 5)) {
                        int i25 = c0596o2.f10015e;
                        if (i25 == 4 && z19 && !this.f10008j) {
                            c0596o2.f10015e = 3;
                        } else if (i25 == 5 && z18 && z17) {
                            c0596o2.f10015e = 3;
                        }
                    } else {
                        c0596o2.f10015e = z18 ? 4 : 5;
                    }
                } else {
                    z6 = false;
                }
                if (!z15 && c0596o2.f10015e == 3 && (c0596o = this.f10005g) != null) {
                    ?? r12 = c0596o.f10011a;
                    int size3 = r12.size();
                    ?? r5 = c0596o2.f10011a;
                    if (size3 == r5.size()) {
                        int size4 = r5.size();
                        for (?? r6 = z6; r6 < size4; r6++) {
                            if (C5364b.b(((w) r12.get(r6)).f10028c, ((w) r5.get(r6)).f10028c)) {
                            }
                        }
                        z10 = z6;
                        this.f10005g = c0596o2;
                        return z10;
                    }
                }
                z10 = z16;
                this.f10005g = c0596o2;
                return z10;
            }
        }
        return true;
    }

    @Override // M0.C0595n
    public final void b(R6.p pVar) {
        super.b(pVar);
        C0596o c0596o = this.f10005g;
        if (c0596o == null) {
            return;
        }
        this.f10006h = this.f10007i;
        List list = c0596o.f10011a;
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            w wVar = (w) list.get(i10);
            boolean z5 = wVar.f10029d;
            long j10 = wVar.f10026a;
            boolean d7 = pVar.d(j10);
            boolean z6 = this.f10007i;
            if ((!z5 && !d7) || (!z5 && !z6)) {
                this.f10002d.e(j10);
            }
        }
        this.f10007i = false;
        this.f10008j = c0596o.f10015e == 5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [t0.q] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v2, types: [t0.q] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [t0.q] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5, types: [j0.e] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [j0.e] */
    public final void c() {
        j0.e eVar = this.f10009a;
        Object[] objArr = eVar.f49735a;
        int i10 = eVar.f49737c;
        for (int i11 = 0; i11 < i10; i11++) {
            ((C0594m) objArr[i11]).c();
        }
        AbstractC0881p abstractC0881p = this.f10001c;
        ?? r32 = 0;
        while (abstractC0881p != 0) {
            if (abstractC0881p instanceof z0) {
                ((z0) abstractC0881p).X();
            } else if ((abstractC0881p.f55000c & 16) != 0 && (abstractC0881p instanceof AbstractC0881p)) {
                AbstractC4836q abstractC4836q = abstractC0881p.f14868p;
                int i12 = 0;
                abstractC0881p = abstractC0881p;
                r32 = r32;
                while (abstractC4836q != null) {
                    if ((abstractC4836q.f55000c & 16) != 0) {
                        i12++;
                        r32 = r32;
                        if (i12 == 1) {
                            abstractC0881p = abstractC4836q;
                        } else {
                            if (r32 == 0) {
                                r32 = new j0.e(new AbstractC4836q[16]);
                            }
                            if (abstractC0881p != 0) {
                                r32.b(abstractC0881p);
                                abstractC0881p = 0;
                            }
                            r32.b(abstractC4836q);
                        }
                    }
                    abstractC4836q = abstractC4836q.f55003f;
                    abstractC0881p = abstractC0881p;
                    r32 = r32;
                }
                if (i12 == 1) {
                }
            }
            abstractC0881p = AbstractC0880o.b(r32);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [t0.q] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [t0.q] */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [j0.e] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [j0.e] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    public final boolean d(R6.p pVar) {
        C5276t c5276t = this.f10003e;
        boolean z5 = false;
        z5 = false;
        if (c5276t.g() != 0) {
            AbstractC4836q abstractC4836q = this.f10001c;
            if (abstractC4836q.n) {
                C0596o c0596o = this.f10005g;
                Intrinsics.checkNotNull(c0596o);
                NodeCoordinator nodeCoordinator = this.f10004f;
                Intrinsics.checkNotNull(nodeCoordinator);
                long j10 = nodeCoordinator.f12599c;
                AbstractC0881p abstractC0881p = abstractC4836q;
                ?? r82 = 0;
                while (abstractC0881p != 0) {
                    if (abstractC0881p instanceof z0) {
                        ((z0) abstractC0881p).f(c0596o, p.f10018c, j10);
                    } else if ((abstractC0881p.f55000c & 16) != 0 && (abstractC0881p instanceof AbstractC0881p)) {
                        AbstractC4836q abstractC4836q2 = abstractC0881p.f14868p;
                        int i10 = 0;
                        abstractC0881p = abstractC0881p;
                        r82 = r82;
                        while (abstractC4836q2 != null) {
                            if ((abstractC4836q2.f55000c & 16) != 0) {
                                i10++;
                                r82 = r82;
                                if (i10 == 1) {
                                    abstractC0881p = abstractC4836q2;
                                } else {
                                    if (r82 == 0) {
                                        r82 = new j0.e(new AbstractC4836q[16]);
                                    }
                                    if (abstractC0881p != 0) {
                                        r82.b(abstractC0881p);
                                        abstractC0881p = 0;
                                    }
                                    r82.b(abstractC4836q2);
                                }
                            }
                            abstractC4836q2 = abstractC4836q2.f55003f;
                            abstractC0881p = abstractC0881p;
                            r82 = r82;
                        }
                        if (i10 == 1) {
                        }
                    }
                    abstractC0881p = AbstractC0880o.b(r82);
                }
                if (abstractC4836q.n) {
                    j0.e eVar = this.f10009a;
                    Object[] objArr = eVar.f49735a;
                    int i11 = eVar.f49737c;
                    for (int i12 = 0; i12 < i11; i12++) {
                        ((C0594m) objArr[i12]).d(pVar);
                    }
                }
                z5 = true;
            }
        }
        b(pVar);
        c5276t.a();
        this.f10004f = null;
        return z5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v2, types: [t0.q] */
    /* JADX WARN: Type inference failed for: r0v3, types: [t0.q] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [t0.q] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5, types: [j0.e] */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v8, types: [j0.e] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [t0.q] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11, types: [t0.q] */
    /* JADX WARN: Type inference failed for: r6v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10, types: [j0.e] */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7, types: [j0.e] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    public final boolean e(R6.p pVar, boolean z5) {
        if (this.f10003e.g() == 0) {
            return false;
        }
        AbstractC0881p abstractC0881p = this.f10001c;
        if (!abstractC0881p.n) {
            return false;
        }
        C0596o c0596o = this.f10005g;
        Intrinsics.checkNotNull(c0596o);
        NodeCoordinator nodeCoordinator = this.f10004f;
        Intrinsics.checkNotNull(nodeCoordinator);
        long j10 = nodeCoordinator.f12599c;
        AbstractC0881p abstractC0881p2 = abstractC0881p;
        ?? r7 = 0;
        while (abstractC0881p2 != 0) {
            if (abstractC0881p2 instanceof z0) {
                ((z0) abstractC0881p2).f(c0596o, p.f10016a, j10);
            } else if ((abstractC0881p2.f55000c & 16) != 0 && (abstractC0881p2 instanceof AbstractC0881p)) {
                AbstractC4836q abstractC4836q = abstractC0881p2.f14868p;
                int i10 = 0;
                abstractC0881p2 = abstractC0881p2;
                r7 = r7;
                while (abstractC4836q != null) {
                    if ((abstractC4836q.f55000c & 16) != 0) {
                        i10++;
                        r7 = r7;
                        if (i10 == 1) {
                            abstractC0881p2 = abstractC4836q;
                        } else {
                            if (r7 == 0) {
                                r7 = new j0.e(new AbstractC4836q[16]);
                            }
                            if (abstractC0881p2 != 0) {
                                r7.b(abstractC0881p2);
                                abstractC0881p2 = 0;
                            }
                            r7.b(abstractC4836q);
                        }
                    }
                    abstractC4836q = abstractC4836q.f55003f;
                    abstractC0881p2 = abstractC0881p2;
                    r7 = r7;
                }
                if (i10 == 1) {
                }
            }
            abstractC0881p2 = AbstractC0880o.b(r7);
        }
        if (abstractC0881p.n) {
            j0.e eVar = this.f10009a;
            Object[] objArr = eVar.f49735a;
            int i11 = eVar.f49737c;
            for (int i12 = 0; i12 < i11; i12++) {
                C0594m c0594m = (C0594m) objArr[i12];
                Intrinsics.checkNotNull(this.f10004f);
                c0594m.e(pVar, z5);
            }
        }
        if (abstractC0881p.n) {
            ?? r14 = 0;
            while (abstractC0881p != 0) {
                if (abstractC0881p instanceof z0) {
                    ((z0) abstractC0881p).f(c0596o, p.f10017b, j10);
                } else if ((abstractC0881p.f55000c & 16) != 0 && (abstractC0881p instanceof AbstractC0881p)) {
                    AbstractC4836q abstractC4836q2 = abstractC0881p.f14868p;
                    int i13 = 0;
                    abstractC0881p = abstractC0881p;
                    r14 = r14;
                    while (abstractC4836q2 != null) {
                        if ((abstractC4836q2.f55000c & 16) != 0) {
                            i13++;
                            r14 = r14;
                            if (i13 == 1) {
                                abstractC0881p = abstractC4836q2;
                            } else {
                                if (r14 == 0) {
                                    r14 = new j0.e(new AbstractC4836q[16]);
                                }
                                if (abstractC0881p != 0) {
                                    r14.b(abstractC0881p);
                                    abstractC0881p = 0;
                                }
                                r14.b(abstractC4836q2);
                            }
                        }
                        abstractC4836q2 = abstractC4836q2.f55003f;
                        abstractC0881p = abstractC0881p;
                        r14 = r14;
                    }
                    if (i13 == 1) {
                    }
                }
                abstractC0881p = AbstractC0880o.b(r14);
            }
        }
        return true;
    }

    public final void f(long j10, C5248F c5248f) {
        C0224q c0224q = this.f10002d;
        if (c0224q.c(j10) && c5248f.c(this) < 0) {
            c0224q.e(j10);
            this.f10003e.f(j10);
        }
        j0.e eVar = this.f10009a;
        Object[] objArr = eVar.f49735a;
        int i10 = eVar.f49737c;
        for (int i11 = 0; i11 < i10; i11++) {
            ((C0594m) objArr[i11]).f(j10, c5248f);
        }
    }

    public final String toString() {
        return "Node(modifierNode=" + this.f10001c + ", children=" + this.f10009a + ", pointerIds=" + this.f10002d + ')';
    }
}
