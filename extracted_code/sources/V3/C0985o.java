package V3;

import M0.C0585d;
import androidx.lifecycle.EnumC1343q;
import androidx.lifecycle.m0;
import gl.C3434V;
import gl.j0;
import gl.l0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: V3.o, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0985o {

    /* renamed from: a, reason: collision with root package name */
    public final ReentrantLock f16682a;

    /* renamed from: b, reason: collision with root package name */
    public final l0 f16683b;

    /* renamed from: c, reason: collision with root package name */
    public final l0 f16684c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f16685d;

    /* renamed from: e, reason: collision with root package name */
    public final C3434V f16686e;

    /* renamed from: f, reason: collision with root package name */
    public final C3434V f16687f;

    /* renamed from: g, reason: collision with root package name */
    public final Y f16688g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ AbstractC0990u f16689h;

    public C0985o(L l10, Y navigator) {
        Intrinsics.d(navigator, "navigator");
        this.f16689h = l10;
        this.f16682a = new ReentrantLock(true);
        l0 c2 = gl.a0.c(CollectionsKt.emptyList());
        this.f16683b = c2;
        l0 c4 = gl.a0.c(kotlin.collections.u.f50854a);
        this.f16684c = c4;
        this.f16686e = new C3434V(c2);
        this.f16687f = new C3434V(c4);
        this.f16688g = navigator;
    }

    public final void a(C0983m backStackEntry) {
        Intrinsics.d(backStackEntry, "backStackEntry");
        ReentrantLock reentrantLock = this.f16682a;
        reentrantLock.lock();
        try {
            l0 l0Var = this.f16683b;
            l0Var.i(CollectionsKt.plus((Collection) l0Var.getValue(), backStackEntry));
            Unit unit = Unit.INSTANCE;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void b(C0983m entry) {
        C0992w c0992w;
        Intrinsics.d(entry, "entry");
        String backStackEntryId = entry.f16674f;
        AbstractC0990u abstractC0990u = this.f16689h;
        LinkedHashMap linkedHashMap = abstractC0990u.f16734z;
        l0 l0Var = abstractC0990u.f16720i;
        boolean areEqual = Intrinsics.areEqual(linkedHashMap.get(entry), Boolean.TRUE);
        l0 l0Var2 = this.f16684c;
        l0Var2.j(null, kotlin.collections.G.n((Set) l0Var2.getValue(), entry));
        abstractC0990u.f16734z.remove(entry);
        kotlin.collections.m mVar = abstractC0990u.f16718g;
        if (mVar.contains(entry)) {
            if (this.f16685d) {
                return;
            }
            abstractC0990u.s();
            l0 l0Var3 = abstractC0990u.f16719h;
            ArrayList I02 = CollectionsKt.I0(mVar);
            l0Var3.getClass();
            l0Var3.j(null, I02);
            ArrayList p10 = abstractC0990u.p();
            l0Var.getClass();
            l0Var.j(null, p10);
            return;
        }
        abstractC0990u.r(entry);
        if (entry.f16676h.f21754d.compareTo(EnumC1343q.f21742c) >= 0) {
            entry.b(EnumC1343q.f21740a);
        }
        if (mVar == null || !mVar.isEmpty()) {
            Iterator it = mVar.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((C0983m) it.next()).f16674f, backStackEntryId)) {
                    break;
                }
            }
        }
        if (!areEqual && (c0992w = abstractC0990u.f16725p) != null) {
            Intrinsics.d(backStackEntryId, "backStackEntryId");
            m0 m0Var = (m0) c0992w.f16737y.remove(backStackEntryId);
            if (m0Var != null) {
                m0Var.a();
            }
        }
        abstractC0990u.s();
        ArrayList p11 = abstractC0990u.p();
        l0Var.getClass();
        l0Var.j(null, p11);
    }

    public final void c(C0983m popUpTo, boolean z5) {
        Intrinsics.d(popUpTo, "popUpTo");
        AbstractC0990u abstractC0990u = this.f16689h;
        Y b7 = abstractC0990u.f16730v.b(popUpTo.f16670b.f16574a);
        abstractC0990u.f16734z.put(popUpTo, Boolean.valueOf(z5));
        if (!Intrinsics.areEqual(b7, this.f16688g)) {
            Object obj = abstractC0990u.f16731w.get(b7);
            Intrinsics.checkNotNull(obj);
            ((C0985o) obj).c(popUpTo, z5);
            return;
        }
        C0986p c0986p = abstractC0990u.f16733y;
        if (c0986p != null) {
            c0986p.invoke(popUpTo);
            d(popUpTo);
            return;
        }
        C0585d c0585d = new C0585d(this, popUpTo, z5);
        kotlin.collections.m mVar = abstractC0990u.f16718g;
        int indexOf = mVar.indexOf(popUpTo);
        if (indexOf < 0) {
            popUpTo.toString();
            return;
        }
        int i10 = indexOf + 1;
        if (i10 != mVar.f50849c) {
            abstractC0990u.m(((C0983m) mVar.get(i10)).f16670b.f16579f, true, false);
        }
        AbstractC0990u.o(abstractC0990u, popUpTo);
        c0585d.invoke();
        abstractC0990u.t();
        abstractC0990u.b();
    }

    public final void d(C0983m popUpTo) {
        Intrinsics.d(popUpTo, "popUpTo");
        ReentrantLock reentrantLock = this.f16682a;
        reentrantLock.lock();
        try {
            l0 l0Var = this.f16683b;
            Iterable iterable = (Iterable) l0Var.getValue();
            ArrayList arrayList = new ArrayList();
            for (Object obj : iterable) {
                if (Intrinsics.areEqual((C0983m) obj, popUpTo)) {
                    break;
                } else {
                    arrayList.add(obj);
                }
            }
            l0Var.getClass();
            l0Var.j(null, arrayList);
            Unit unit = Unit.INSTANCE;
            reentrantLock.unlock();
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public final void e(C0983m popUpTo, boolean z5) {
        Object obj;
        Intrinsics.d(popUpTo, "popUpTo");
        l0 l0Var = this.f16684c;
        Iterable iterable = (Iterable) l0Var.getValue();
        boolean z6 = iterable instanceof Collection;
        C3434V c3434v = this.f16686e;
        if (!z6 || !((Collection) iterable).isEmpty()) {
            Iterator it = iterable.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (((C0983m) it.next()) == popUpTo) {
                    Iterable iterable2 = (Iterable) c3434v.f45566a.getValue();
                    if ((iterable2 instanceof Collection) && ((Collection) iterable2).isEmpty()) {
                        return;
                    }
                    Iterator it2 = iterable2.iterator();
                    while (it2.hasNext()) {
                        if (((C0983m) it2.next()) == popUpTo) {
                        }
                    }
                    return;
                }
            }
        }
        l0Var.j(null, kotlin.collections.G.r((Set) l0Var.getValue(), popUpTo));
        j0 j0Var = c3434v.f45566a;
        j0 j0Var2 = c3434v.f45566a;
        List list = (List) j0Var.getValue();
        ListIterator listIterator = list.listIterator(list.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                obj = null;
                break;
            }
            obj = listIterator.previous();
            C0983m c0983m = (C0983m) obj;
            if (!Intrinsics.areEqual(c0983m, popUpTo) && ((List) j0Var2.getValue()).lastIndexOf(c0983m) < ((List) j0Var2.getValue()).lastIndexOf(popUpTo)) {
                break;
            }
        }
        C0983m c0983m2 = (C0983m) obj;
        if (c0983m2 != null) {
            l0Var.j(null, kotlin.collections.G.r((Set) l0Var.getValue(), c0983m2));
        }
        c(popUpTo, z5);
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    public final void f(C0983m backStackEntry) {
        Intrinsics.d(backStackEntry, "backStackEntry");
        AbstractC0990u abstractC0990u = this.f16689h;
        Y b7 = abstractC0990u.f16730v.b(backStackEntry.f16670b.f16574a);
        if (!Intrinsics.areEqual(b7, this.f16688g)) {
            Object obj = abstractC0990u.f16731w.get(b7);
            if (obj == null) {
                throw new IllegalStateException(A.B.q(new StringBuilder("NavigatorBackStack for "), backStackEntry.f16670b.f16574a, " should already be created").toString());
            }
            ((C0985o) obj).f(backStackEntry);
            return;
        }
        ?? r02 = abstractC0990u.f16732x;
        if (r02 == 0) {
            Objects.toString(backStackEntry.f16670b);
        } else {
            r02.invoke(backStackEntry);
            a(backStackEntry);
        }
    }
}
