package Ok;

import Mk.C;
import Qk.F;
import ak.AbstractC1196o;
import ak.AbstractC1204w;
import ak.C1195n;
import ak.C1202u;
import ak.C1207z;
import ak.InterfaceC1160D;
import ak.InterfaceC1170N;
import ak.InterfaceC1186e;
import ak.InterfaceC1188g;
import ak.InterfaceC1191j;
import bk.C1535g;
import dk.C3013i;
import dk.S;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import uk.C4991j;
import uk.C4993l;
import uk.Q;
import wk.AbstractC5125d;
import wk.InterfaceC5126e;
import zk.C5435f;

/* loaded from: classes4.dex */
public final class h extends Lambda implements Function0 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f11497c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f11498d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h(j jVar, int i10) {
        super(0);
        this.f11497c = i10;
        this.f11498d = jVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v55, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v56, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v61, types: [java.util.ArrayList] */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int collectionSizeOrDefault;
        Object obj;
        C1195n c1195n;
        Object obj2;
        Tk.d dVar;
        int collectionSizeOrDefault2;
        ?? r12;
        int collectionSizeOrDefault3;
        int collectionSizeOrDefault4;
        int i10 = this.f11497c;
        int i11 = 2;
        int i12 = 1;
        j jVar = this.f11498d;
        switch (i10) {
            case 0:
                return AbstractC1204w.c(jVar);
            case 1:
                return CollectionsKt.G0(((Mk.i) jVar.f11509l.f1728b).f10376e.v(jVar.f11517w));
            case 2:
                C4991j c4991j = jVar.f11502e;
                if ((c4991j.f56307c & 4) != 4) {
                    return null;
                }
                InterfaceC1188g b7 = jVar.x().b(jc.g.y((InterfaceC5126e) jVar.f11509l.f1729c, c4991j.f56310f), ik.b.f47209g);
                if (b7 instanceof InterfaceC1186e) {
                    return (InterfaceC1186e) b7;
                }
                return null;
            case 3:
                B9.g gVar = jVar.f11509l;
                List list = jVar.f11502e.f56318p;
                Intrinsics.c(list, "classProto.constructorList");
                ArrayList arrayList = new ArrayList();
                for (Object obj3 : list) {
                    if (AbstractC5125d.m.e(((C4993l) obj3).f56336d).booleanValue()) {
                        arrayList.add(obj3);
                    }
                }
                collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10);
                ArrayList arrayList2 = new ArrayList(collectionSizeOrDefault);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    C4993l it2 = (C4993l) it.next();
                    Mk.s sVar = (Mk.s) gVar.f1736j;
                    Intrinsics.c(it2, "it");
                    arrayList2.add(sVar.d(it2, false));
                }
                return CollectionsKt.h0(CollectionsKt.h0(arrayList2, CollectionsKt.X(jVar.i0())), ((Mk.i) gVar.f1728b).n.c(jVar));
            case 4:
                j jVar2 = this.f11498d;
                int i13 = jVar2.f11508k;
                if (!Re.j.g(i13)) {
                    List list2 = jVar2.f11502e.f56318p;
                    Intrinsics.c(list2, "classProto.constructorList");
                    Iterator it3 = list2.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            obj = it3.next();
                            if (!AbstractC5125d.m.e(((C4993l) obj).f56336d).booleanValue()) {
                            }
                        } else {
                            obj = null;
                        }
                    }
                    C4993l c4993l = (C4993l) obj;
                    if (c4993l != null) {
                        return ((Mk.s) jVar2.f11509l.f1736j).d(c4993l, true);
                    }
                    return null;
                }
                Ck.e eVar = new Ck.e(jVar2, null, C1535g.f23178a, true, 1, InterfaceC1170N.f20014i0);
                List list3 = Collections.EMPTY_LIST;
                int i14 = Ck.f.f2771a;
                if (i13 == 3 || Re.j.g(i13)) {
                    c1195n = AbstractC1196o.f20038a;
                    if (c1195n == null) {
                        Ck.f.a(49);
                        throw null;
                    }
                } else if (Ck.f.q(jVar2)) {
                    c1195n = AbstractC1196o.f20038a;
                    if (c1195n == null) {
                        Ck.f.a(51);
                        throw null;
                    }
                } else if (Ck.f.k(jVar2)) {
                    c1195n = AbstractC1196o.f20047j;
                    if (c1195n == null) {
                        Ck.f.a(52);
                        throw null;
                    }
                } else {
                    c1195n = AbstractC1196o.f20042e;
                    if (c1195n == null) {
                        Ck.f.a(53);
                        throw null;
                    }
                }
                eVar.r3(list3, c1195n);
                eVar.f42888g = jVar2.m();
                return eVar;
            case 5:
                int i15 = jVar.f11506i;
                if (i15 != 2) {
                    return CollectionsKt.emptyList();
                }
                List<Integer> fqNames = jVar.f11502e.u;
                Intrinsics.c(fqNames, "fqNames");
                if (fqNames.isEmpty()) {
                    if (i15 != 2) {
                        return CollectionsKt.emptyList();
                    }
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    InterfaceC1191j interfaceC1191j = jVar.f11512q;
                    if (interfaceC1191j instanceof InterfaceC1160D) {
                        Ck.n.c(jVar, linkedHashSet, ((InterfaceC1160D) interfaceC1191j).n0(), false);
                    }
                    Ck.n.c(jVar, linkedHashSet, jVar.L0(), true);
                    return CollectionsKt.w0(linkedHashSet, new Ck.i(i12));
                }
                ArrayList arrayList3 = new ArrayList();
                for (Integer index : fqNames) {
                    B9.g gVar2 = jVar.f11509l;
                    Mk.i iVar = (Mk.i) gVar2.f1728b;
                    InterfaceC5126e interfaceC5126e = (InterfaceC5126e) gVar2.f1729c;
                    Intrinsics.c(index, "index");
                    InterfaceC1186e b8 = iVar.b(jc.g.w(interfaceC5126e, index.intValue()));
                    if (b8 != null) {
                        arrayList3.add(b8);
                    }
                }
                return arrayList3;
            default:
                B9.g gVar3 = jVar.f11509l;
                if (!jVar.isInline() && !jVar.q()) {
                    return null;
                }
                C4991j c4991j2 = jVar.f11502e;
                InterfaceC5126e nameResolver = (InterfaceC5126e) gVar3.f1729c;
                I3.k typeTable = (I3.k) gVar3.f1731e;
                Nk.b bVar = new Nk.b(i12, i12, (C) gVar3.f1735i);
                Nk.b bVar2 = new Nk.b(i12, i11, jVar);
                Intrinsics.d(c4991j2, "<this>");
                Intrinsics.d(nameResolver, "nameResolver");
                Intrinsics.d(typeTable, "typeTable");
                if (c4991j2.f56327z.size() > 0) {
                    List multiFieldValueClassUnderlyingNameList = c4991j2.f56327z;
                    Intrinsics.c(multiFieldValueClassUnderlyingNameList, "multiFieldValueClassUnderlyingNameList");
                    List<Integer> list4 = multiFieldValueClassUnderlyingNameList;
                    collectionSizeOrDefault2 = CollectionsKt__IterablesKt.collectionSizeOrDefault(list4, 10);
                    ArrayList arrayList4 = new ArrayList(collectionSizeOrDefault2);
                    for (Integer it4 : list4) {
                        Intrinsics.c(it4, "it");
                        arrayList4.add(jc.g.y(nameResolver, it4.intValue()));
                    }
                    Pair pair = new Pair(Integer.valueOf(c4991j2.f56299C.size()), Integer.valueOf(c4991j2.f56298B.size()));
                    if (Intrinsics.areEqual(pair, new Pair(Integer.valueOf(arrayList4.size()), 0))) {
                        List multiFieldValueClassUnderlyingTypeIdList = c4991j2.f56299C;
                        Intrinsics.c(multiFieldValueClassUnderlyingTypeIdList, "multiFieldValueClassUnderlyingTypeIdList");
                        List<Integer> list5 = multiFieldValueClassUnderlyingTypeIdList;
                        collectionSizeOrDefault4 = CollectionsKt__IterablesKt.collectionSizeOrDefault(list5, 10);
                        r12 = new ArrayList(collectionSizeOrDefault4);
                        for (Integer it5 : list5) {
                            Intrinsics.c(it5, "it");
                            r12.add(typeTable.b(it5.intValue()));
                        }
                    } else {
                        if (!Intrinsics.areEqual(pair, new Pair(0, Integer.valueOf(arrayList4.size())))) {
                            throw new IllegalStateException(("class " + jc.g.y(nameResolver, c4991j2.f56309e) + " has illegal multi-field value class representation").toString());
                        }
                        r12 = c4991j2.f56298B;
                    }
                    Intrinsics.c(r12, "when (typeIdCount to typ…epresentation\")\n        }");
                    Iterable iterable = (Iterable) r12;
                    collectionSizeOrDefault3 = CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10);
                    ArrayList arrayList5 = new ArrayList(collectionSizeOrDefault3);
                    Iterator it6 = iterable.iterator();
                    while (it6.hasNext()) {
                        arrayList5.add(bVar.invoke(it6.next()));
                    }
                    obj2 = new C1207z(CollectionsKt.O0(arrayList4, arrayList5));
                } else if ((c4991j2.f56307c & 8) == 8) {
                    C5435f y6 = jc.g.y(nameResolver, c4991j2.f56324w);
                    int i16 = c4991j2.f56307c;
                    Q b10 = (i16 & 16) == 16 ? c4991j2.f56325x : (i16 & 32) == 32 ? typeTable.b(c4991j2.f56326y) : null;
                    if ((b10 == null || (dVar = (Tk.d) bVar.invoke(b10)) == null) && (dVar = (Tk.d) bVar2.invoke(y6)) == null) {
                        throw new IllegalStateException(("cannot determine underlying type for value class " + jc.g.y(nameResolver, c4991j2.f56309e) + " with property " + y6).toString());
                    }
                    obj2 = new C1202u(y6, dVar);
                } else {
                    obj2 = null;
                }
                if (obj2 != null) {
                    return obj2;
                }
                if (jVar.f11503f.a(1, 5, 1)) {
                    return null;
                }
                C3013i i02 = jVar.i0();
                if (i02 == null) {
                    throw new IllegalStateException(("Inline class has no primary constructor: " + jVar).toString());
                }
                List o02 = i02.o0();
                Intrinsics.c(o02, "constructor.valueParameters");
                C5435f name = ((S) CollectionsKt.J(o02)).getName();
                Intrinsics.c(name, "constructor.valueParameters.first().name");
                F z5 = jVar.z(name);
                if (z5 != null) {
                    return new C1202u(name, z5);
                }
                throw new IllegalStateException(("Value class has no underlying property: " + jVar).toString());
        }
    }
}
