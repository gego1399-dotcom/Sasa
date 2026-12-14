package am;

import a0.C1053G;
import h0.P0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class q {

    /* renamed from: a, reason: collision with root package name */
    public static final o f20149a = new o();

    /* renamed from: b, reason: collision with root package name */
    public static final P0 f20150b = new P0(new C1053G(13));

    static {
        int i10 = p.f20148a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r10v14, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v19 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v23 */
    /* JADX WARN: Type inference failed for: r10v24 */
    /* JADX WARN: Type inference failed for: r10v25 */
    /* JADX WARN: Type inference failed for: r10v26 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4, types: [java.util.List] */
    public static final r a(m mVar, n environment) {
        Intrinsics.d(mVar, "<this>");
        String str = mVar.f20142a;
        Intrinsics.d(environment, "environment");
        List G02 = CollectionsKt.G0(mVar.f20143b);
        i iVar = environment.f20144a;
        l lVar = environment.f20145b;
        List list = G02;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            Set set = ((r) obj).f20151a;
            if (!(set instanceof Collection) || !set.isEmpty()) {
                Iterator it = set.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (Intrinsics.areEqual((k) it.next(), iVar)) {
                        arrayList.add(obj);
                        break;
                    }
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            Set set2 = ((r) next).f20151a;
            if (!(set2 instanceof Collection) || !set2.isEmpty()) {
                Iterator it3 = set2.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        break;
                    }
                    if (Intrinsics.areEqual((k) it3.next(), lVar)) {
                        arrayList2.add(next);
                        break;
                    }
                }
            }
        }
        if (arrayList2.isEmpty()) {
            arrayList2 = new ArrayList();
            Iterator it4 = arrayList.iterator();
            while (it4.hasNext()) {
                Object next2 = it4.next();
                Set set3 = ((r) next2).f20151a;
                if (!(set3 instanceof Collection) || !set3.isEmpty()) {
                    Iterator it5 = set3.iterator();
                    while (it5.hasNext()) {
                        if (((k) it5.next()) instanceof l) {
                            break;
                        }
                    }
                }
                arrayList2.add(next2);
            }
            if (arrayList2.isEmpty()) {
                arrayList2 = new ArrayList();
                for (Object obj2 : list) {
                    Set<k> set4 = ((r) obj2).f20151a;
                    if (!(set4 instanceof Collection) || !set4.isEmpty()) {
                        for (k kVar : set4) {
                            if (!(kVar instanceof i) && !(kVar instanceof l)) {
                            }
                        }
                    }
                    arrayList2.add(obj2);
                }
            }
        }
        if (arrayList2.size() == 1) {
            return (r) CollectionsKt.J(arrayList2);
        }
        EnumC1211C enumC1211C = environment.f20146c;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : arrayList2) {
            Set set5 = ((r) obj3).f20151a;
            if (!(set5 instanceof Collection) || !set5.isEmpty()) {
                Iterator it6 = set5.iterator();
                while (true) {
                    if (!it6.hasNext()) {
                        break;
                    }
                    if (Intrinsics.areEqual((k) it6.next(), enumC1211C)) {
                        arrayList3.add(obj3);
                        break;
                    }
                }
            }
        }
        if (arrayList3.isEmpty()) {
            arrayList3 = new ArrayList();
            for (Object obj4 : arrayList2) {
                Set set6 = ((r) obj4).f20151a;
                if (!(set6 instanceof Collection) || !set6.isEmpty()) {
                    Iterator it7 = set6.iterator();
                    while (it7.hasNext()) {
                        if (((k) it7.next()).getClass() == EnumC1211C.class) {
                            break;
                        }
                    }
                }
                arrayList3.add(obj4);
            }
        }
        if (arrayList3.size() == 1) {
            return (r) CollectionsKt.J(arrayList3);
        }
        int i10 = environment.f20147d.f20124a;
        List emptyList = CollectionsKt.emptyList();
        Dj.b bVar = EnumC1212a.f20123j;
        ArrayList arrayList4 = new ArrayList();
        Iterator it8 = bVar.iterator();
        while (it8.hasNext()) {
            Object next3 = it8.next();
            if (((EnumC1212a) next3).f20124a >= i10) {
                arrayList4.add(next3);
            }
        }
        Iterator it9 = CollectionsKt.w0(arrayList4, new C1.g(9)).iterator();
        Iterable iterable = emptyList;
        while (true) {
            if (!it9.hasNext()) {
                break;
            }
            EnumC1212a enumC1212a = (EnumC1212a) it9.next();
            ArrayList arrayList5 = new ArrayList();
            for (Object obj5 : arrayList3) {
                Set set7 = ((r) obj5).f20151a;
                if (!(set7 instanceof Collection) || !set7.isEmpty()) {
                    Iterator it10 = set7.iterator();
                    while (true) {
                        if (!it10.hasNext()) {
                            break;
                        }
                        if (((k) it10.next()) == enumC1212a) {
                            arrayList5.add(obj5);
                            break;
                        }
                    }
                }
            }
            if (!arrayList5.isEmpty()) {
                iterable = arrayList5;
                break;
            }
            iterable = arrayList5;
        }
        if (iterable.isEmpty()) {
            ArrayList e02 = CollectionsKt.e0(EnumC1212a.f20123j, EnumC1212a.f20116c);
            ArrayList arrayList6 = new ArrayList();
            Iterator it11 = e02.iterator();
            while (it11.hasNext()) {
                Object next4 = it11.next();
                if (((EnumC1212a) next4).f20124a < i10) {
                    arrayList6.add(next4);
                }
            }
            Iterator it12 = CollectionsKt.w0(arrayList6, new C1.g(10)).iterator();
            iterable = iterable;
            while (true) {
                if (!it12.hasNext()) {
                    break;
                }
                EnumC1212a enumC1212a2 = (EnumC1212a) it12.next();
                ArrayList arrayList7 = new ArrayList();
                for (Object obj6 : arrayList3) {
                    Set set8 = ((r) obj6).f20151a;
                    if (!(set8 instanceof Collection) || !set8.isEmpty()) {
                        Iterator it13 = set8.iterator();
                        while (true) {
                            if (!it13.hasNext()) {
                                break;
                            }
                            if (((k) it13.next()) == enumC1212a2) {
                                arrayList7.add(obj6);
                                break;
                            }
                        }
                    }
                }
                if (!arrayList7.isEmpty()) {
                    iterable = arrayList7;
                    break;
                }
                iterable = arrayList7;
            }
            if (iterable.isEmpty()) {
                iterable = new ArrayList();
                for (Object obj7 : arrayList3) {
                    Set set9 = ((r) obj7).f20151a;
                    if (!(set9 instanceof Collection) || !set9.isEmpty()) {
                        Iterator it14 = set9.iterator();
                        while (it14.hasNext()) {
                            if (((k) it14.next()) instanceof EnumC1212a) {
                                break;
                            }
                        }
                    }
                    iterable.add(obj7);
                }
                if (iterable.isEmpty()) {
                    iterable = new ArrayList();
                    for (Object obj8 : arrayList3) {
                        Set set10 = ((r) obj8).f20151a;
                        if (!(set10 instanceof Collection) || !set10.isEmpty()) {
                            Iterator it15 = set10.iterator();
                            while (true) {
                                if (!it15.hasNext()) {
                                    break;
                                }
                                if (((k) it15.next()) == EnumC1212a.f20116c) {
                                    iterable.add(obj8);
                                    break;
                                }
                            }
                        }
                    }
                }
            }
        }
        if (iterable.size() == 1) {
            return (r) CollectionsKt.J(iterable);
        }
        if (!iterable.isEmpty()) {
            throw new IllegalStateException(Re.j.p("Resource with ID='", str, "' has more than one file: ", CollectionsKt.T(iterable, null, null, null, new W4.p(16), 31)));
        }
        throw new IllegalStateException(("Resource with ID='" + str + "' not found").toString());
    }
}
