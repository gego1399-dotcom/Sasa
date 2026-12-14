package V3;

import He.C0436q;
import java.util.List;
import java.util.ListIterator;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public abstract class Y {

    /* renamed from: a, reason: collision with root package name */
    public C0985o f16639a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f16640b;

    public abstract E a();

    public final C0985o b() {
        C0985o c0985o = this.f16639a;
        if (c0985o != null) {
            return c0985o;
        }
        throw new IllegalStateException("You cannot access the Navigator's state until the Navigator is attached");
    }

    public E c(E e10) {
        return e10;
    }

    public void d(List list, O o3) {
        al.e eVar = new al.e(al.m.f2(al.m.n2(CollectionsKt.A(list), new A.P(this, o3)), new C0436q(8)));
        while (eVar.hasNext()) {
            b().f((C0983m) eVar.next());
        }
    }

    public void e(C0983m popUpTo, boolean z5) {
        Intrinsics.d(popUpTo, "popUpTo");
        List list = (List) b().f16686e.f45566a.getValue();
        if (!list.contains(popUpTo)) {
            throw new IllegalStateException(("popBackStack was called with " + popUpTo + " which does not exist in back stack " + list).toString());
        }
        ListIterator listIterator = list.listIterator(list.size());
        C0983m c0983m = null;
        while (f()) {
            c0983m = (C0983m) listIterator.previous();
            if (Intrinsics.areEqual(c0983m, popUpTo)) {
                break;
            }
        }
        if (c0983m != null) {
            b().c(c0983m, z5);
        }
    }

    public boolean f() {
        return true;
    }
}
