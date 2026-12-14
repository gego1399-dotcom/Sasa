package ll;

import Aj.k;
import Kj.n;
import Od.w;
import Rh.C;
import dl.InterfaceC3052l;
import dl.InterfaceC3054m;
import dl.R0;
import h1.AbstractC3533l;
import il.s;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.o;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: ll.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4176e implements InterfaceC3052l, InterfaceC4177f, R0 {

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f51548f = AtomicReferenceFieldUpdater.newUpdater(C4176e.class, Object.class, "state$volatile");

    /* renamed from: a, reason: collision with root package name */
    public final k f51549a;

    /* renamed from: c, reason: collision with root package name */
    public Object f51551c;
    private volatile /* synthetic */ Object state$volatile = h.f51555a;

    /* renamed from: b, reason: collision with root package name */
    public ArrayList f51550b = new ArrayList(2);

    /* renamed from: d, reason: collision with root package name */
    public int f51552d = -1;

    /* renamed from: e, reason: collision with root package name */
    public Object f51553e = h.f51558d;

    public C4176e(k kVar) {
        this.f51549a = kVar;
    }

    @Override // dl.InterfaceC3052l
    public final void a(Throwable th2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Object obj;
        do {
            atomicReferenceFieldUpdater = f51548f;
            obj = atomicReferenceFieldUpdater.get(this);
            if (obj == h.f51556b) {
                return;
            }
        } while (!AbstractC3533l.v(atomicReferenceFieldUpdater, this, obj));
        ArrayList arrayList = this.f51550b;
        if (arrayList == null) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((C4174c) it.next()).a();
        }
        this.f51553e = h.f51558d;
        this.f51550b = null;
    }

    @Override // dl.R0
    public final void b(s sVar, int i10) {
        this.f51551c = sVar;
        this.f51552d = i10;
    }

    public final Object c(Cj.c cVar) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f51548f;
        Object obj = atomicReferenceFieldUpdater.get(this);
        Intrinsics.b(obj, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectImplementation.ClauseData<R of kotlinx.coroutines.selects.SelectImplementation>");
        C4174c c4174c = (C4174c) obj;
        Object obj2 = this.f51553e;
        ArrayList arrayList = this.f51550b;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                C4174c c4174c2 = (C4174c) it.next();
                if (c4174c2 != c4174c) {
                    c4174c2.a();
                }
            }
            atomicReferenceFieldUpdater.set(this, h.f51556b);
            this.f51553e = h.f51558d;
            this.f51550b = null;
        }
        Object invoke = c4174c.f51538c.invoke(c4174c.f51536a, c4174c.f51539d, obj2);
        Continuation continuation = c4174c.f51540e;
        return c4174c.f51539d == h.f51559e ? ((Function1) continuation).invoke(cVar) : ((Function2) continuation).invoke(invoke, cVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00d4 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00d5 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(Cj.c r10) {
        /*
            Method dump skipped, instructions count: 238
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ll.C4176e.d(Cj.c):java.lang.Object");
    }

    public final C4174c e(Object obj) {
        ArrayList arrayList = this.f51550b;
        Object obj2 = null;
        if (arrayList == null) {
            return null;
        }
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((C4174c) next).f51536a == obj) {
                obj2 = next;
                break;
            }
        }
        C4174c c4174c = (C4174c) obj2;
        if (c4174c != null) {
            return c4174c;
        }
        throw new IllegalStateException(("Clause with object " + obj + " is not found").toString());
    }

    public final void f(C4174c c4174c, boolean z5) {
        Object obj = c4174c.f51536a;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f51548f;
        if (atomicReferenceFieldUpdater.get(this) instanceof C4174c) {
            return;
        }
        if (!z5) {
            ArrayList arrayList = this.f51550b;
            Intrinsics.checkNotNull(arrayList);
            if (arrayList == null || !arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    if (((C4174c) it.next()).f51536a == obj) {
                        throw new IllegalStateException(C.m(obj, "Cannot use select clauses on the same object: ").toString());
                    }
                }
            }
        }
        c4174c.f51537b.invoke(obj, this, c4174c.f51539d);
        if (this.f51553e != h.f51558d) {
            atomicReferenceFieldUpdater.set(this, c4174c);
            return;
        }
        if (!z5) {
            ArrayList arrayList2 = this.f51550b;
            Intrinsics.checkNotNull(arrayList2);
            arrayList2.add(c4174c);
        }
        c4174c.f51542g = this.f51551c;
        c4174c.f51543h = this.f51552d;
        this.f51551c = null;
        this.f51552d = -1;
    }

    public final int g(Object obj, Object obj2) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f51548f;
            Object obj3 = atomicReferenceFieldUpdater.get(this);
            if (obj3 instanceof InterfaceC3054m) {
                C4174c e10 = e(obj);
                if (e10 != null) {
                    n nVar = e10.f51541f;
                    n nVar2 = nVar != null ? (n) nVar.invoke(this, e10.f51539d, obj2) : null;
                    InterfaceC3054m interfaceC3054m = (InterfaceC3054m) obj3;
                    if (AbstractC3533l.u(atomicReferenceFieldUpdater, this, interfaceC3054m, e10)) {
                        this.f51553e = obj2;
                        w o3 = interfaceC3054m.o(Unit.INSTANCE, nVar2);
                        if (o3 == null) {
                            this.f51553e = h.f51558d;
                            return 2;
                        }
                        interfaceC3054m.x(o3);
                        return 0;
                    }
                } else {
                    continue;
                }
            } else {
                if (Intrinsics.areEqual(obj3, h.f51556b) || (obj3 instanceof C4174c)) {
                    return 3;
                }
                if (Intrinsics.areEqual(obj3, h.f51557c)) {
                    return 2;
                }
                if (Intrinsics.areEqual(obj3, h.f51555a)) {
                    if (AbstractC3533l.w(atomicReferenceFieldUpdater, this, obj3, o.h(obj))) {
                        return 1;
                    }
                } else {
                    if (!(obj3 instanceof List)) {
                        throw new IllegalStateException(("Unexpected state: " + obj3).toString());
                    }
                    if (AbstractC3533l.x(atomicReferenceFieldUpdater, this, (List) obj3, CollectionsKt.plus((Collection) obj3, obj))) {
                        return 1;
                    }
                }
            }
        }
    }
}
