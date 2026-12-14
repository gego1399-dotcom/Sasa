package al;

import He.C0436q;
import Rh.C;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public abstract class m extends o {
    public static k a2(Iterator it) {
        Intrinsics.d(it, "<this>");
        return b2(new r(0, it));
    }

    public static k b2(k kVar) {
        return kVar instanceof C1208a ? kVar : new C1208a(kVar);
    }

    public static int c2(k kVar) {
        Iterator it = kVar.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            it.next();
            i10++;
            if (i10 < 0) {
                CollectionsKt.B0();
                throw null;
            }
        }
        return i10;
    }

    public static k d2(k kVar, int i10) {
        if (i10 >= 0) {
            return i10 == 0 ? kVar : kVar instanceof c ? ((c) kVar).a(i10) : new b(kVar, i10);
        }
        throw new IllegalArgumentException(C.j(i10, "Requested element count ", " is less than zero.").toString());
    }

    public static f e2(k kVar, Function1 predicate) {
        Intrinsics.d(predicate, "predicate");
        return new f(kVar, true, predicate);
    }

    public static f f2(k kVar, Function1 predicate) {
        Intrinsics.d(predicate, "predicate");
        return new f(kVar, false, predicate);
    }

    public static Object g2(k kVar) {
        Iterator it = kVar.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }

    public static h h2(k kVar, Function1 transform) {
        Intrinsics.d(transform, "transform");
        return new h(kVar, transform, u.f20098a);
    }

    public static final h i2(k kVar) {
        W4.p pVar = new W4.p(13);
        if (!(kVar instanceof x)) {
            return new h(kVar, new W4.p(14), pVar);
        }
        x xVar = (x) kVar;
        return new h(xVar.f20104a, xVar.f20105b, pVar);
    }

    public static k j2(Function0 function0) {
        return b2(new j(function0, new q(0, function0)));
    }

    public static k k2(Function1 nextFunction, Object obj) {
        Intrinsics.d(nextFunction, "nextFunction");
        return obj == null ? d.f20061a : new j(new p(0, obj), nextFunction);
    }

    public static String l2(k kVar, String str) {
        Intrinsics.d(kVar, "<this>");
        StringBuilder sb2 = new StringBuilder();
        sb2.append((CharSequence) "");
        int i10 = 0;
        for (Object obj : kVar) {
            i10++;
            if (i10 > 1) {
                sb2.append((CharSequence) str);
            }
            za.f.v(sb2, obj, null);
        }
        sb2.append((CharSequence) "");
        return sb2.toString();
    }

    public static Object m2(k kVar) {
        Iterator it = kVar.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException("Sequence is empty.");
        }
        Object next = it.next();
        while (it.hasNext()) {
            next = it.next();
        }
        return next;
    }

    public static x n2(k kVar, Function1 transform) {
        Intrinsics.d(transform, "transform");
        return new x(kVar, transform);
    }

    public static f o2(k kVar, Function1 transform) {
        Intrinsics.d(transform, "transform");
        return f2(new x(kVar, transform), new C0436q(8));
    }

    public static List p2(k kVar) {
        Intrinsics.d(kVar, "<this>");
        Iterator it = kVar.iterator();
        if (!it.hasNext()) {
            return CollectionsKt.emptyList();
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return kotlin.collections.o.h(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }
}
