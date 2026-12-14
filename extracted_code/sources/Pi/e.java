package Pi;

import Kj.n;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class e {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f12467a;

    /* renamed from: b, reason: collision with root package name */
    public int f12468b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f12469c;

    /* renamed from: d, reason: collision with root package name */
    public D2.a f12470d;
    private volatile /* synthetic */ Object interceptors$delegate;

    public e(D2.a... aVarArr) {
        new Mi.f();
        this.f12467a = CollectionsKt.f0(Arrays.copyOf(aVarArr, aVarArr.length));
        this.interceptors$delegate = null;
    }

    public final Object a(Object context, Object subject, Cj.c cVar) {
        int O6;
        Aj.k coroutineContext = cVar.getContext();
        if (((List) this.interceptors$delegate) == null) {
            int i10 = this.f12468b;
            if (i10 == 0) {
                this.interceptors$delegate = CollectionsKt.emptyList();
                this.f12469c = false;
                this.f12470d = null;
                CollectionsKt.emptyList();
            } else {
                ArrayList arrayList = this.f12467a;
                if (i10 == 1 && (O6 = CollectionsKt.O(arrayList)) >= 0) {
                    int i11 = 0;
                    while (true) {
                        Object obj = arrayList.get(i11);
                        d dVar = obj instanceof d ? (d) obj : null;
                        if (dVar != null && !dVar.f12465c.isEmpty()) {
                            List list = dVar.f12465c;
                            dVar.f12466d = true;
                            this.interceptors$delegate = list;
                            this.f12469c = false;
                            this.f12470d = dVar.f12463a;
                            break;
                        }
                        if (i11 == O6) {
                            break;
                        }
                        i11++;
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                int O10 = CollectionsKt.O(arrayList);
                if (O10 >= 0) {
                    int i12 = 0;
                    while (true) {
                        Object obj2 = arrayList.get(i12);
                        d dVar2 = obj2 instanceof d ? (d) obj2 : null;
                        if (dVar2 != null) {
                            List list2 = dVar2.f12465c;
                            arrayList2.ensureCapacity(list2.size() + arrayList2.size());
                            int size = list2.size();
                            for (int i13 = 0; i13 < size; i13++) {
                                arrayList2.add(list2.get(i13));
                            }
                        }
                        if (i12 == O10) {
                            break;
                        }
                        i12++;
                    }
                }
                this.interceptors$delegate = arrayList2;
                this.f12469c = false;
                this.f12470d = null;
            }
        }
        this.f12469c = true;
        List interceptors = (List) this.interceptors$delegate;
        Intrinsics.checkNotNull(interceptors);
        boolean d7 = d();
        Intrinsics.d(context, "context");
        Intrinsics.d(interceptors, "interceptors");
        Intrinsics.d(subject, "subject");
        Intrinsics.d(coroutineContext, "coroutineContext");
        return ((g.f12472a || d7) ? new b(context, interceptors, subject, coroutineContext) : new m(subject, context, interceptors)).a(subject, cVar);
    }

    public final d b(D2.a aVar) {
        ArrayList arrayList = this.f12467a;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            Object obj = arrayList.get(i10);
            if (obj == aVar) {
                d dVar = new d(aVar, j.f12474h);
                arrayList.set(i10, dVar);
                return dVar;
            }
            if (obj instanceof d) {
                d dVar2 = (d) obj;
                if (dVar2.f12463a == aVar) {
                    return dVar2;
                }
            }
        }
        return null;
    }

    public final int c(D2.a aVar) {
        ArrayList arrayList = this.f12467a;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            Object obj = arrayList.get(i10);
            if (obj == aVar || ((obj instanceof d) && ((d) obj).f12463a == aVar)) {
                return i10;
            }
        }
        return -1;
    }

    public abstract boolean d();

    public final boolean e(D2.a aVar) {
        ArrayList arrayList = this.f12467a;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            Object obj = arrayList.get(i10);
            if (obj == aVar) {
                return true;
            }
            if ((obj instanceof d) && ((d) obj).f12463a == aVar) {
                return true;
            }
        }
        return false;
    }

    public final void f(D2.a reference, D2.a aVar) {
        im.c cVar;
        D2.a aVar2;
        Intrinsics.d(reference, "reference");
        if (e(aVar)) {
            return;
        }
        int c2 = c(reference);
        if (c2 == -1) {
            throw new c("Phase " + reference + " was not registered for this pipeline");
        }
        int i10 = c2 + 1;
        ArrayList arrayList = this.f12467a;
        int O6 = CollectionsKt.O(arrayList);
        if (i10 <= O6) {
            while (true) {
                Object obj = arrayList.get(i10);
                d dVar = obj instanceof d ? (d) obj : null;
                if (dVar != null && (cVar = dVar.f12464b) != null) {
                    h hVar = cVar instanceof h ? (h) cVar : null;
                    if (hVar != null && (aVar2 = hVar.f12473h) != null && Intrinsics.areEqual(aVar2, reference)) {
                        c2 = i10;
                    }
                    if (i10 == O6) {
                        break;
                    } else {
                        i10++;
                    }
                } else {
                    break;
                }
            }
        }
        arrayList.add(c2 + 1, new d(aVar, new h(reference)));
    }

    public final void g(D2.a phase, n nVar) {
        Intrinsics.d(phase, "phase");
        d b7 = b(phase);
        if (b7 == null) {
            throw new c("Phase " + phase + " was not registered for this pipeline");
        }
        List list = (List) this.interceptors$delegate;
        if (!this.f12467a.isEmpty() && list != null && !this.f12469c && (list instanceof List) && (!(list instanceof Lj.a) || (list instanceof Lj.c))) {
            if (Intrinsics.areEqual(this.f12470d, phase)) {
                list.add(nVar);
            } else if (Intrinsics.areEqual(phase, CollectionsKt.V(this.f12467a)) || c(phase) == CollectionsKt.O(this.f12467a)) {
                d b8 = b(phase);
                Intrinsics.checkNotNull(b8);
                if (b8.f12466d) {
                    b8.f12465c = CollectionsKt.I0(b8.f12465c);
                    b8.f12466d = false;
                }
                b8.f12465c.add(nVar);
                list.add(nVar);
            }
            this.f12468b++;
            return;
        }
        if (b7.f12466d) {
            b7.f12465c = CollectionsKt.I0(b7.f12465c);
            b7.f12466d = false;
        }
        b7.f12465c.add(nVar);
        this.f12468b++;
        this.interceptors$delegate = null;
        this.f12469c = false;
        this.f12470d = null;
    }
}
