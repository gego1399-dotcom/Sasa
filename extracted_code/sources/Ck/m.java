package Ck;

import Qk.AbstractC0722c;
import Qk.AbstractC0744z;
import Qk.C0725f;
import Qk.P;
import ak.AbstractC1196o;
import ak.InterfaceC1168L;
import ak.InterfaceC1173Q;
import ak.InterfaceC1183b;
import ak.InterfaceC1184c;
import ak.InterfaceC1186e;
import ak.InterfaceC1191j;
import ak.InterfaceC1201t;
import com.google.android.gms.location.LocationRequest;
import dk.K;
import dk.S;
import dk.u;
import g0.AbstractC3328c;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.ServiceLoader;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import zk.C5435f;

/* loaded from: classes4.dex */
public final class m {

    /* renamed from: b, reason: collision with root package name */
    public static final List f2780b = CollectionsKt.G0(ServiceLoader.load(g.class, g.class.getClassLoader()));

    /* renamed from: c, reason: collision with root package name */
    public static final m f2781c;

    /* renamed from: d, reason: collision with root package name */
    public static final d f2782d;

    /* renamed from: a, reason: collision with root package name */
    public final Rk.c f2783a;

    static {
        d dVar = new d();
        f2782d = dVar;
        f2781c = new m(dVar);
    }

    public m(Rk.c cVar) {
        if (cVar != null) {
            this.f2783a = cVar;
        } else {
            a(5);
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0058 A[FALL_THROUGH] */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0035 A[FALL_THROUGH] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0171 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0253 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0266  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ void a(int r25) {
        /*
            Method dump skipped, instructions count: 1320
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Ck.m.a(int):void");
    }

    public static boolean b(AbstractC0744z abstractC0744z, AbstractC0744z abstractC0744z2, P p10) {
        if (abstractC0744z == null) {
            a(46);
            throw null;
        }
        if (abstractC0744z2 == null) {
            a(47);
            throw null;
        }
        if (AbstractC0722c.j(abstractC0744z) && AbstractC0722c.j(abstractC0744z2)) {
            return true;
        }
        return C0725f.g(p10, abstractC0744z.A(), abstractC0744z2.A());
    }

    public static void c(InterfaceC1184c interfaceC1184c, LinkedHashSet linkedHashSet) {
        if (interfaceC1184c == null) {
            a(17);
            throw null;
        }
        if (interfaceC1184c.l() != 2) {
            linkedHashSet.add(interfaceC1184c);
            return;
        }
        if (interfaceC1184c.k().isEmpty()) {
            throw new IllegalStateException("No overridden descriptors found for (fake override) " + interfaceC1184c);
        }
        Iterator it = interfaceC1184c.k().iterator();
        while (it.hasNext()) {
            c((InterfaceC1184c) it.next(), linkedHashSet);
        }
    }

    public static ArrayList d(InterfaceC1183b interfaceC1183b) {
        u A02 = interfaceC1183b.A0();
        ArrayList arrayList = new ArrayList();
        if (A02 != null) {
            arrayList.add(A02.getType());
        }
        Iterator it = interfaceC1183b.o0().iterator();
        while (it.hasNext()) {
            arrayList.add(((S) it.next()).getType());
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x0183, code lost:
    
        if (r1 == false) goto L110;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0185, code lost:
    
        r0 = ak.AbstractC1196o.f20045h;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x018a, code lost:
    
        r12 = ((ak.InterfaceC1184c) s(r11, new Ck.j(0))).I1(r12, r5, r0);
        r13.r(r12, r11);
        r13.b(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x01a0, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0188, code lost:
    
        r0 = ak.AbstractC1196o.f20044g;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void e(java.util.Collection r11, ak.InterfaceC1186e r12, Ck.n r13) {
        /*
            Method dump skipped, instructions count: 441
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Ck.m.e(java.util.Collection, ak.e, Ck.n):void");
    }

    public static ArrayList g(Object obj, LinkedList linkedList, Function1 function1, Function1 function12) {
        if (obj == null) {
            a(99);
            throw null;
        }
        if (function1 == null) {
            a(101);
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(obj);
        InterfaceC1183b interfaceC1183b = (InterfaceC1183b) function1.invoke(obj);
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            InterfaceC1183b interfaceC1183b2 = (InterfaceC1183b) function1.invoke(next);
            if (obj == next) {
                it.remove();
            } else {
                int j10 = j(interfaceC1183b, interfaceC1183b2);
                if (j10 == 1) {
                    arrayList.add(next);
                    it.remove();
                } else if (j10 == 3) {
                    function12.invoke(next);
                    it.remove();
                }
            }
        }
        return arrayList;
    }

    public static l i(InterfaceC1183b interfaceC1183b, InterfaceC1183b interfaceC1183b2) {
        boolean z5;
        if (interfaceC1183b == null) {
            a(40);
            throw null;
        }
        if (interfaceC1183b2 == null) {
            a(41);
            throw null;
        }
        boolean z6 = interfaceC1183b instanceof InterfaceC1201t;
        if ((z6 && !(interfaceC1183b2 instanceof InterfaceC1201t)) || (((z5 = interfaceC1183b instanceof InterfaceC1168L)) && !(interfaceC1183b2 instanceof InterfaceC1168L))) {
            return l.d("Member kind mismatch");
        }
        if (!z6 && !z5) {
            throw new IllegalArgumentException("This type of CallableDescriptor cannot be checked for overridability: " + interfaceC1183b);
        }
        if (!interfaceC1183b.getName().equals(interfaceC1183b2.getName())) {
            return l.d("Name mismatch");
        }
        l d7 = (interfaceC1183b.A0() == null) != (interfaceC1183b2.A0() == null) ? l.d("Receiver presence mismatch") : interfaceC1183b.o0().size() != interfaceC1183b2.o0().size() ? l.d("Value parameter number mismatch") : null;
        if (d7 != null) {
            return d7;
        }
        return null;
    }

    public static int j(InterfaceC1183b interfaceC1183b, InterfaceC1183b interfaceC1183b2) {
        m mVar = f2781c;
        int c2 = mVar.l(interfaceC1183b2, interfaceC1183b, null).c();
        int c4 = mVar.m(interfaceC1183b, interfaceC1183b2, null, false).c();
        if (c2 == 1 && c4 == 1) {
            return 1;
        }
        return (c2 == 3 || c4 == 3) ? 3 : 2;
    }

    public static boolean k(InterfaceC1183b interfaceC1183b, InterfaceC1183b interfaceC1183b2) {
        if (interfaceC1183b == null) {
            a(67);
            throw null;
        }
        if (interfaceC1183b2 == null) {
            a(68);
            throw null;
        }
        AbstractC0744z returnType = interfaceC1183b.getReturnType();
        AbstractC0744z returnType2 = interfaceC1183b2.getReturnType();
        if (!p(interfaceC1183b, interfaceC1183b2)) {
            return false;
        }
        P f6 = f2781c.f(interfaceC1183b.getTypeParameters(), interfaceC1183b2.getTypeParameters());
        if (interfaceC1183b instanceof InterfaceC1201t) {
            return o(interfaceC1183b, returnType, interfaceC1183b2, returnType2, f6);
        }
        if (!(interfaceC1183b instanceof InterfaceC1168L)) {
            throw new IllegalArgumentException("Unexpected callable: " + interfaceC1183b.getClass());
        }
        InterfaceC1168L interfaceC1168L = (InterfaceC1168L) interfaceC1183b;
        InterfaceC1168L interfaceC1168L2 = (InterfaceC1168L) interfaceC1183b2;
        K h6 = interfaceC1168L.h();
        K h10 = interfaceC1168L2.h();
        if ((h6 == null || h10 == null) ? true : p(h6, h10)) {
            return (interfaceC1168L.z0() && interfaceC1168L2.z0()) ? C0725f.g(f6, returnType.A(), returnType2.A()) : (interfaceC1168L.z0() || !interfaceC1168L2.z0()) && o(interfaceC1183b, returnType, interfaceC1183b2, returnType2, f6);
        }
        return false;
    }

    public static boolean o(InterfaceC1183b interfaceC1183b, AbstractC0744z abstractC0744z, InterfaceC1183b interfaceC1183b2, AbstractC0744z abstractC0744z2, P p10) {
        if (interfaceC1183b == null) {
            a(73);
            throw null;
        }
        if (abstractC0744z == null) {
            a(74);
            throw null;
        }
        if (interfaceC1183b2 == null) {
            a(75);
            throw null;
        }
        if (abstractC0744z2 == null) {
            a(76);
            throw null;
        }
        return C0725f.m(C0725f.f13034a, p10, abstractC0744z.A(), abstractC0744z2.A());
    }

    public static boolean p(InterfaceC1183b interfaceC1183b, InterfaceC1183b interfaceC1183b2) {
        if (interfaceC1183b == null) {
            a(69);
            throw null;
        }
        if (interfaceC1183b2 != null) {
            Integer b7 = AbstractC1196o.b(interfaceC1183b.getVisibility(), interfaceC1183b2.getVisibility());
            return b7 == null || b7.intValue() >= 0;
        }
        a(70);
        throw null;
    }

    public static boolean q(InterfaceC1183b interfaceC1183b, InterfaceC1183b interfaceC1183b2) {
        if (interfaceC1183b == null) {
            a(13);
            throw null;
        }
        if (interfaceC1183b2 == null) {
            a(14);
            throw null;
        }
        boolean equals = interfaceC1183b.equals(interfaceC1183b2);
        d dVar = d.f2770a;
        if (!equals && dVar.c(interfaceC1183b.c3(), interfaceC1183b2.c3(), false)) {
            return true;
        }
        InterfaceC1183b c32 = interfaceC1183b2.c3();
        int i10 = f.f2771a;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        f.b(interfaceC1183b.c3(), linkedHashSet);
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            if (dVar.c(c32, (InterfaceC1183b) it.next(), false)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ca  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void r(ak.InterfaceC1184c r6, kotlin.jvm.functions.Function1 r7) {
        /*
            Method dump skipped, instructions count: 298
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Ck.m.r(ak.c, kotlin.jvm.functions.Function1):void");
    }

    public static Object s(Collection collection, Function1 function1) {
        Object obj;
        if (function1 == null) {
            a(79);
            throw null;
        }
        if (collection.size() == 1) {
            Object I10 = CollectionsKt.I(collection);
            if (I10 != null) {
                return I10;
            }
            a(80);
            throw null;
        }
        ArrayList arrayList = new ArrayList(2);
        ArrayList Z10 = CollectionsKt.Z(collection, function1);
        Object I11 = CollectionsKt.I(collection);
        InterfaceC1183b interfaceC1183b = (InterfaceC1183b) function1.invoke(I11);
        for (Object obj2 : collection) {
            InterfaceC1183b interfaceC1183b2 = (InterfaceC1183b) function1.invoke(obj2);
            if (interfaceC1183b2 == null) {
                a(71);
                throw null;
            }
            Iterator it = Z10.iterator();
            while (true) {
                if (!it.hasNext()) {
                    arrayList.add(obj2);
                    break;
                }
                if (!k(interfaceC1183b2, (InterfaceC1183b) it.next())) {
                    break;
                }
            }
            if (k(interfaceC1183b2, interfaceC1183b) && !k(interfaceC1183b, interfaceC1183b2)) {
                I11 = obj2;
            }
        }
        if (arrayList.isEmpty()) {
            if (I11 != null) {
                return I11;
            }
            a(81);
            throw null;
        }
        if (arrayList.size() == 1) {
            Object I12 = CollectionsKt.I(arrayList);
            if (I12 != null) {
                return I12;
            }
            a(82);
            throw null;
        }
        Iterator it2 = arrayList.iterator();
        while (true) {
            if (!it2.hasNext()) {
                obj = null;
                break;
            }
            obj = it2.next();
            if (!AbstractC0722c.k(((InterfaceC1183b) function1.invoke(obj)).getReturnType())) {
                break;
            }
        }
        if (obj != null) {
            return obj;
        }
        Object I13 = CollectionsKt.I(arrayList);
        if (I13 != null) {
            return I13;
        }
        a(84);
        throw null;
    }

    public final P f(List list, List list2) {
        if (list == null) {
            a(42);
            throw null;
        }
        if (list2 == null) {
            a(43);
            throw null;
        }
        boolean isEmpty = list.isEmpty();
        Rk.e eVar = Rk.e.f14587a;
        Rk.f fVar = Rk.f.f14588a;
        Rk.c cVar = this.f2783a;
        if (isEmpty) {
            return new P(true, true, new Y.i((HashMap) null, cVar), eVar, fVar);
        }
        HashMap hashMap = new HashMap();
        for (int i10 = 0; i10 < list.size(); i10++) {
            hashMap.put(((InterfaceC1173Q) list.get(i10)).v(), ((InterfaceC1173Q) list2.get(i10)).v());
        }
        return new P(true, true, new Y.i(hashMap, cVar), eVar, fVar);
    }

    public final void h(C5435f c5435f, Collection collection, Collection collection2, InterfaceC1186e interfaceC1186e, n nVar) {
        Integer b7;
        if (c5435f == null) {
            a(52);
            throw null;
        }
        if (collection == null) {
            a(53);
            throw null;
        }
        if (collection2 == null) {
            a(54);
            throw null;
        }
        if (interfaceC1186e == null) {
            a(55);
            throw null;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(collection);
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            InterfaceC1184c interfaceC1184c = (InterfaceC1184c) it.next();
            if (interfaceC1184c == null) {
                a(59);
                throw null;
            }
            ArrayList arrayList = new ArrayList(collection.size());
            Zk.n nVar2 = new Zk.n();
            Iterator it2 = collection.iterator();
            while (it2.hasNext()) {
                InterfaceC1184c interfaceC1184c2 = (InterfaceC1184c) it2.next();
                int c2 = l(interfaceC1184c2, interfaceC1184c, interfaceC1186e).c();
                boolean z5 = !AbstractC1196o.e(interfaceC1184c2.getVisibility()) && AbstractC1196o.c(AbstractC1196o.f20049l, interfaceC1184c2, interfaceC1184c) == null;
                int d7 = AbstractC3328c.d(c2);
                if (d7 == 0) {
                    if (z5) {
                        nVar2.add(interfaceC1184c2);
                    }
                    arrayList.add(interfaceC1184c2);
                } else if (d7 == 2) {
                    if (z5) {
                        nVar.d(interfaceC1184c2, interfaceC1184c);
                    }
                    arrayList.add(interfaceC1184c2);
                }
            }
            nVar.r(interfaceC1184c, nVar2);
            linkedHashSet.removeAll(arrayList);
        }
        if (linkedHashSet.size() >= 2) {
            InterfaceC1191j j10 = ((InterfaceC1184c) linkedHashSet.iterator().next()).j();
            if (!linkedHashSet.isEmpty()) {
                Iterator it3 = linkedHashSet.iterator();
                while (it3.hasNext()) {
                    if (((InterfaceC1184c) it3.next()).j() != j10) {
                        LinkedList<InterfaceC1184c> linkedList = new LinkedList(linkedHashSet);
                        while (!linkedList.isEmpty()) {
                            linkedList.isEmpty();
                            InterfaceC1184c interfaceC1184c3 = null;
                            for (InterfaceC1184c interfaceC1184c4 : linkedList) {
                                if (interfaceC1184c3 == null || ((b7 = AbstractC1196o.b(interfaceC1184c3.getVisibility(), interfaceC1184c4.getVisibility())) != null && b7.intValue() < 0)) {
                                    interfaceC1184c3 = interfaceC1184c4;
                                }
                            }
                            Intrinsics.checkNotNull(interfaceC1184c3);
                            if (interfaceC1184c3 == null) {
                                a(LocationRequest.PRIORITY_LOW_POWER);
                                throw null;
                            }
                            e(g(interfaceC1184c3, linkedList, new j(1), new k(0, nVar, interfaceC1184c3)), interfaceC1186e, nVar);
                        }
                        return;
                    }
                }
            }
        }
        Iterator it4 = linkedHashSet.iterator();
        while (it4.hasNext()) {
            e(Collections.singleton((InterfaceC1184c) it4.next()), interfaceC1186e, nVar);
        }
    }

    public final l l(InterfaceC1183b interfaceC1183b, InterfaceC1183b interfaceC1183b2, InterfaceC1186e interfaceC1186e) {
        if (interfaceC1183b == null) {
            a(19);
            throw null;
        }
        if (interfaceC1183b2 != null) {
            return m(interfaceC1183b, interfaceC1183b2, interfaceC1186e, false);
        }
        a(20);
        throw null;
    }

    public final l m(InterfaceC1183b interfaceC1183b, InterfaceC1183b interfaceC1183b2, InterfaceC1186e interfaceC1186e, boolean z5) {
        if (interfaceC1183b == null) {
            a(22);
            throw null;
        }
        if (interfaceC1183b2 == null) {
            a(23);
            throw null;
        }
        l n = n(interfaceC1183b, interfaceC1183b2, z5);
        boolean z6 = n.c() == 1;
        List<g> list = f2780b;
        for (g gVar : list) {
            if (gVar.b() != 1 && (!z6 || gVar.b() != 2)) {
                int d7 = AbstractC3328c.d(gVar.a(interfaceC1183b, interfaceC1183b2, interfaceC1186e));
                if (d7 == 0) {
                    z6 = true;
                } else {
                    if (d7 == 1) {
                        return l.b("External condition failed");
                    }
                    if (d7 == 2) {
                        return l.d("External condition");
                    }
                }
            }
        }
        if (!z6) {
            return n;
        }
        for (g gVar2 : list) {
            if (gVar2.b() == 1) {
                int d8 = AbstractC3328c.d(gVar2.a(interfaceC1183b, interfaceC1183b2, interfaceC1186e));
                if (d8 == 0) {
                    throw new IllegalStateException("Contract violation in " + gVar2.getClass().getName() + " condition. It's not supposed to end with success");
                }
                if (d8 == 1) {
                    return l.b("External condition failed");
                }
                if (d8 == 2) {
                    return l.d("External condition");
                }
            }
        }
        l lVar = l.f2778b;
        if (lVar != null) {
            return lVar;
        }
        l.a(0);
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x00af, code lost:
    
        r14.remove();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final Ck.l n(ak.InterfaceC1183b r17, ak.InterfaceC1183b r18, boolean r19) {
        /*
            Method dump skipped, instructions count: 342
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Ck.m.n(ak.b, ak.b, boolean):Ck.l");
    }
}
