package d1;

import A0.P;
import com.google.android.recaptcha.internal.I7;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import h1.AbstractC3530i;
import h1.InterfaceC3529h;
import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import o1.C4464a;
import o1.C4468e;
import o1.C4472i;
import o1.C4475l;
import q1.InterfaceC4633e;
import s1.AbstractC4768a;

/* loaded from: classes3.dex */
public abstract class D {

    /* renamed from: a, reason: collision with root package name */
    public static final I7 f41601a = new I7(new x(12), new y(8));

    /* renamed from: b, reason: collision with root package name */
    public static final I7 f41602b = new I7(new x(13), new y(9));

    /* renamed from: c, reason: collision with root package name */
    public static final I7 f41603c = new I7(new x(14), new y(10));

    public static C2830a a(String str, M m, long j10, InterfaceC4633e interfaceC4633e, InterfaceC3529h interfaceC3529h, List list, int i10, int i11) {
        if ((i11 & 32) != 0) {
            list = CollectionsKt.emptyList();
        }
        return new C2830a(new l1.d(str, m, list, CollectionsKt.emptyList(), interfaceC3529h, interfaceC4633e), i10, 1, j10);
    }

    public static final long b(int i10, int i11) {
        if (i10 < 0 || i11 < 0) {
            j1.a.a("start and end cannot be negative. [start: " + i10 + ", end: " + i11 + ']');
        }
        long j10 = (i11 & 4294967295L) | (i10 << 32);
        int i12 = L.f41646c;
        return j10;
    }

    public static final long c(int i10, long j10) {
        int i11 = L.f41646c;
        int i12 = (int) (j10 >> 32);
        int i13 = i12 < 0 ? 0 : i12;
        if (i13 > i10) {
            i13 = i10;
        }
        int i14 = (int) (4294967295L & j10);
        int i15 = i14 >= 0 ? i14 : 0;
        if (i15 <= i10) {
            i10 = i15;
        }
        return (i13 == i12 && i10 == i14) ? j10 : b(i13, i10);
    }

    public static final int d(int i10, List list) {
        int i11;
        int i12 = ((p) CollectionsKt.V(list)).f41701c;
        if (i10 > ((p) CollectionsKt.V(list)).f41701c) {
            j1.a.a("Index " + i10 + " should be less or equal than last line's end " + i12);
        }
        int size = list.size() - 1;
        int i13 = 0;
        while (true) {
            if (i13 > size) {
                i11 = -(i13 + 1);
                break;
            }
            i11 = (i13 + size) >>> 1;
            p pVar = (p) list.get(i11);
            char c2 = pVar.f41700b > i10 ? (char) 1 : pVar.f41701c <= i10 ? (char) 65535 : (char) 0;
            if (c2 >= 0) {
                if (c2 <= 0) {
                    break;
                }
                size = i11 - 1;
            } else {
                i13 = i11 + 1;
            }
        }
        if (i11 >= 0 && i11 < list.size()) {
            return i11;
        }
        StringBuilder l10 = j0.f.l(i11, "Found paragraph index ", " should be in range [0, ");
        l10.append(list.size());
        l10.append(").\nDebug info: index=");
        l10.append(i10);
        l10.append(", paragraphs=[");
        l10.append(AbstractC4768a.a(list, null, new ci.r(15), 31));
        l10.append(']');
        j1.a.a(l10.toString());
        return i11;
    }

    public static final int e(int i10, List list) {
        int size = list.size() - 1;
        int i11 = 0;
        while (i11 <= size) {
            int i12 = (i11 + size) >>> 1;
            p pVar = (p) list.get(i12);
            char c2 = pVar.f41702d > i10 ? (char) 1 : pVar.f41703e <= i10 ? (char) 65535 : (char) 0;
            if (c2 < 0) {
                i11 = i12 + 1;
            } else {
                if (c2 <= 0) {
                    return i12;
                }
                size = i12 - 1;
            }
        }
        return -(i11 + 1);
    }

    public static final int f(ArrayList arrayList, float f6) {
        if (f6 <= BitmapDescriptorFactory.HUE_RED) {
            return 0;
        }
        if (f6 >= ((p) CollectionsKt.V(arrayList)).f41705g) {
            return CollectionsKt.O(arrayList);
        }
        int size = arrayList.size() - 1;
        int i10 = 0;
        while (i10 <= size) {
            int i11 = (i10 + size) >>> 1;
            p pVar = (p) arrayList.get(i11);
            char c2 = pVar.f41704f > f6 ? (char) 1 : pVar.f41705g <= f6 ? (char) 65535 : (char) 0;
            if (c2 < 0) {
                i10 = i11 + 1;
            } else {
                if (c2 <= 0) {
                    return i11;
                }
                size = i11 - 1;
            }
        }
        return -(i10 + 1);
    }

    public static final void g(ArrayList arrayList, long j10, Function1 function1) {
        int size = arrayList.size();
        for (int d7 = d(L.f(j10), arrayList); d7 < size; d7++) {
            p pVar = (p) arrayList.get(d7);
            if (pVar.f41700b >= L.e(j10)) {
                return;
            }
            if (pVar.f41700b != pVar.f41701c) {
                function1.invoke(pVar);
            }
        }
    }

    public static final M h(M m, q1.t tVar) {
        E e10 = m.f41649a;
        o1.o oVar = F.f41621d;
        o1.o oVar2 = e10.f41604a;
        oVar2.getClass();
        if (Intrinsics.areEqual(oVar2, o1.n.f53344a)) {
            oVar2 = F.f41621d;
        }
        o1.o oVar3 = oVar2;
        long j10 = e10.f41605b;
        q1.x[] xVarArr = q1.v.f54263b;
        if ((j10 & 1095216660480L) == 0) {
            j10 = F.f41618a;
        }
        long j11 = j10;
        h1.s sVar = e10.f41606c;
        if (sVar == null) {
            sVar = h1.s.f46066f;
        }
        h1.s sVar2 = sVar;
        h1.o oVar4 = e10.f41607d;
        h1.o oVar5 = new h1.o(oVar4 != null ? oVar4.f46059a : 0);
        h1.p pVar = e10.f41608e;
        h1.p pVar2 = new h1.p(pVar != null ? pVar.f46060a : 65535);
        AbstractC3530i abstractC3530i = e10.f41609f;
        if (abstractC3530i == null) {
            abstractC3530i = AbstractC3530i.f46042a;
        }
        AbstractC3530i abstractC3530i2 = abstractC3530i;
        String str = e10.f41610g;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        long j12 = e10.f41611h;
        if ((j12 & 1095216660480L) == 0) {
            j12 = F.f41619b;
        }
        long j13 = j12;
        C4464a c4464a = e10.f41612i;
        C4464a c4464a2 = new C4464a(c4464a != null ? c4464a.f53319a : BitmapDescriptorFactory.HUE_RED);
        o1.p pVar3 = e10.f41613j;
        if (pVar3 == null) {
            pVar3 = o1.p.f53345c;
        }
        o1.p pVar4 = pVar3;
        k1.b bVar = e10.f41614k;
        if (bVar == null) {
            k1.b bVar2 = k1.b.f50307c;
            bVar = k1.c.f50310a.j();
        }
        k1.b bVar3 = bVar;
        long j14 = e10.f41615l;
        if (j14 == 16) {
            j14 = F.f41620c;
        }
        long j15 = j14;
        C4475l c4475l = e10.m;
        if (c4475l == null) {
            c4475l = C4475l.f53339b;
        }
        C4475l c4475l2 = c4475l;
        P p10 = e10.n;
        if (p10 == null) {
            p10 = P.f264d;
        }
        P p11 = p10;
        v vVar = e10.f41616o;
        C0.e eVar = e10.f41617p;
        if (eVar == null) {
            eVar = C0.g.f2206a;
        }
        E e11 = new E(oVar3, j11, sVar2, oVar5, pVar2, abstractC3530i2, str2, j13, c4464a2, pVar4, bVar3, j15, c4475l2, p11, vVar, eVar);
        s sVar3 = m.f41650b;
        int i10 = t.f41719b;
        int i11 = sVar3.f41709a;
        int i12 = 5;
        if (i11 == Integer.MIN_VALUE) {
            i11 = 5;
        }
        int i13 = sVar3.f41710b;
        if (i13 == 3) {
            int ordinal = tVar.ordinal();
            if (ordinal == 0) {
                i12 = 4;
            } else if (ordinal != 1) {
                throw new NoWhenBranchMatchedException();
            }
        } else if (i13 == Integer.MIN_VALUE) {
            int ordinal2 = tVar.ordinal();
            if (ordinal2 == 0) {
                i12 = 1;
            } else {
                if (ordinal2 != 1) {
                    throw new NoWhenBranchMatchedException();
                }
                i12 = 2;
            }
        } else {
            i12 = i13;
        }
        long j16 = sVar3.f41711c;
        if ((j16 & 1095216660480L) == 0) {
            j16 = t.f41718a;
        }
        o1.q qVar = sVar3.f41712d;
        if (qVar == null) {
            qVar = o1.q.f53348c;
        }
        u uVar = sVar3.f41713e;
        o1.q qVar2 = qVar;
        C4472i c4472i = sVar3.f41714f;
        int i14 = sVar3.f41715g;
        if (i14 == 0) {
            i14 = C4468e.f53324b;
        }
        int i15 = sVar3.f41716h;
        if (i15 == Integer.MIN_VALUE) {
            i15 = 1;
        }
        o1.s sVar4 = sVar3.f41717i;
        if (sVar4 == null) {
            sVar4 = o1.s.f53352c;
        }
        return new M(e11, new s(i11, i12, j16, qVar2, uVar, c4472i, i14, i15, sVar4), m.f41651c);
    }
}
