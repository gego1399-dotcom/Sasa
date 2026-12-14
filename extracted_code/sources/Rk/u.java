package Rk;

import A.D;
import Qk.AbstractC0722c;
import Qk.AbstractC0744z;
import Qk.C;
import Qk.C0725f;
import Qk.C0730k;
import Qk.C0743y;
import Qk.F;
import Qk.M;
import Qk.Q;
import Qk.e0;
import Rd.A0;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    public static final u f14615a = new u();

    public static ArrayList a(AbstractCollection abstractCollection, Function2 function2) {
        ArrayList arrayList = new ArrayList(abstractCollection);
        Iterator it = arrayList.iterator();
        Intrinsics.c(it, "filteredTypes.iterator()");
        while (it.hasNext()) {
            F upper = (F) it.next();
            if (!arrayList.isEmpty()) {
                Iterator it2 = arrayList.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    F lower = (F) it2.next();
                    if (lower != upper) {
                        Intrinsics.c(lower, "lower");
                        Intrinsics.c(upper, "upper");
                        if (((Boolean) function2.invoke(lower, upper)).booleanValue()) {
                            it.remove();
                            break;
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v7, types: [Qk.M, Wk.d, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9, types: [Qk.M] */
    /* JADX WARN: Type inference failed for: r2v10, types: [Qk.F, Qk.z, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v20, types: [Qk.F] */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.util.LinkedHashSet, java.util.Set] */
    public final F b(ArrayList arrayList) {
        int collectionSizeOrDefault;
        F f6;
        F a2;
        int collectionSizeOrDefault2;
        arrayList.size();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            F f10 = (F) it.next();
            if (f10.x() instanceof C0743y) {
                Collection k10 = f10.x().k();
                Intrinsics.c(k10, "type.constructor.supertypes");
                Collection<AbstractC0744z> collection = k10;
                collectionSizeOrDefault2 = CollectionsKt__IterablesKt.collectionSizeOrDefault(collection, 10);
                ArrayList arrayList3 = new ArrayList(collectionSizeOrDefault2);
                for (AbstractC0744z it2 : collection) {
                    Intrinsics.c(it2, "it");
                    F z5 = AbstractC0722c.z(it2);
                    if (f10.y()) {
                        z5 = z5.B(true);
                    }
                    arrayList3.add(z5);
                }
                arrayList2.addAll(arrayList3);
            } else {
                arrayList2.add(f10);
            }
        }
        Iterator it3 = arrayList2.iterator();
        s sVar = s.f14609a;
        while (it3.hasNext()) {
            sVar = sVar.a((e0) it3.next());
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it4 = arrayList2.iterator();
        while (it4.hasNext()) {
            F f11 = (F) it4.next();
            if (sVar == s.f14612d) {
                if (f11 instanceof h) {
                    h hVar = (h) f11;
                    f11 = new h(hVar.f14590b, hVar.f14591c, hVar.f14592d, hVar.f14593e, hVar.f14594f, true);
                }
                Intrinsics.d(f11, "<this>");
                F o3 = C0725f.o(f11, false);
                f11 = (o3 == null && (o3 = AbstractC0722c.n(f11)) == null) ? f11.B(false) : o3;
            }
            linkedHashSet.add(f11);
        }
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10);
        ArrayList arrayList4 = new ArrayList(collectionSizeOrDefault);
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            arrayList4.add(((F) it5.next()).w());
        }
        Iterator it6 = arrayList4.iterator();
        if (!it6.hasNext()) {
            throw new UnsupportedOperationException("Empty collection can't be reduced.");
        }
        ?? next = it6.next();
        while (true) {
            f6 = null;
            if (!it6.hasNext()) {
                break;
            }
            M other = (M) it6.next();
            next = (M) next;
            next.getClass();
            io.sentry.internal.debugmeta.b bVar = M.f12994b;
            Intrinsics.d(other, "other");
            if (!next.isEmpty() || !other.isEmpty()) {
                ArrayList arrayList5 = new ArrayList();
                Collection values = ((ConcurrentHashMap) bVar.f49152b).values();
                Intrinsics.c(values, "idPerType.values");
                Iterator it7 = values.iterator();
                while (it7.hasNext()) {
                    int intValue = ((Number) it7.next()).intValue();
                    C0730k c0730k = (C0730k) next.f18049a.get(intValue);
                    C0730k c0730k2 = (C0730k) other.f18049a.get(intValue);
                    if (c0730k != null) {
                        if (!Intrinsics.areEqual(c0730k2, c0730k)) {
                            c0730k = null;
                        }
                        c0730k2 = c0730k;
                    } else if (c0730k2 == null || !Intrinsics.areEqual(c0730k, c0730k2)) {
                        c0730k2 = null;
                    }
                    A0.c(arrayList5, c0730k2);
                }
                next = io.sentry.internal.debugmeta.b.E(arrayList5);
            }
        }
        M m = (M) next;
        if (linkedHashSet.size() == 1) {
            a2 = (F) CollectionsKt.q0(linkedHashSet);
        } else {
            new D(21, linkedHashSet);
            ArrayList a10 = a(linkedHashSet, new t(2, 0, this));
            a10.isEmpty();
            if (!a10.isEmpty()) {
                Iterator it8 = a10.iterator();
                if (!it8.hasNext()) {
                    throw new UnsupportedOperationException("Empty collection can't be reduced.");
                }
                F next2 = it8.next();
                while (it8.hasNext()) {
                    F f12 = (F) it8.next();
                    next2 = next2;
                    if (next2 != 0 && f12 != null) {
                        Q x10 = next2.x();
                        Q x11 = f12.x();
                        boolean z6 = x10 instanceof Ek.n;
                        if (z6 && (x11 instanceof Ek.n)) {
                            Ek.n nVar = new Ek.n(CollectionsKt.L0(((Ek.n) x10).f4303a, ((Ek.n) x11).f4303a));
                            M.f12994b.getClass();
                            M attributes = M.f12995c;
                            Intrinsics.d(attributes, "attributes");
                            next2 = C.d(Sk.i.b(2, new String[]{"unknown integer literal type"}, true), attributes, nVar, CollectionsKt.emptyList(), false);
                        } else if (z6) {
                            if (((Ek.n) x10).f4303a.contains(f12)) {
                                next2 = f12;
                            }
                        } else if ((x11 instanceof Ek.n) && ((Ek.n) x11).f4303a.contains(next2)) {
                        }
                    }
                    next2 = 0;
                }
                f6 = next2;
            }
            if (f6 != null) {
                a2 = f6;
            } else {
                k.f14603b.getClass();
                ArrayList a11 = a(a10, new t(2, 1, j.f14602b));
                a11.isEmpty();
                a2 = a11.size() < 2 ? (F) CollectionsKt.q0(a11) : new C0743y(linkedHashSet).a();
            }
        }
        return a2.E(m);
    }
}
