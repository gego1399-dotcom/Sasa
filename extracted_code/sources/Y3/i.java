package Y3;

import gl.C3434V;
import gl.a0;
import gl.l0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import xj.C5218b;

/* loaded from: classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final l0 f18612a = a0.c(j.f18624k);

    /* renamed from: b, reason: collision with root package name */
    public final l0 f18613b;

    /* renamed from: c, reason: collision with root package name */
    public final C3434V f18614c;

    /* renamed from: d, reason: collision with root package name */
    public final kotlin.collections.m f18615d;

    /* renamed from: e, reason: collision with root package name */
    public final kotlin.collections.m f18616e;

    /* renamed from: f, reason: collision with root package name */
    public e f18617f;

    /* renamed from: g, reason: collision with root package name */
    public int f18618g;

    /* renamed from: h, reason: collision with root package name */
    public h f18619h;

    /* renamed from: i, reason: collision with root package name */
    public final LinkedHashSet f18620i;

    /* renamed from: j, reason: collision with root package name */
    public final LinkedHashSet f18621j;

    /* renamed from: k, reason: collision with root package name */
    public final LinkedHashSet f18622k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f18623l;
    public boolean m;
    public boolean n;

    public i() {
        l0 c2 = a0.c(new f());
        this.f18613b = c2;
        this.f18614c = new C3434V(c2);
        this.f18615d = new kotlin.collections.m();
        this.f18616e = new kotlin.collections.m();
        this.f18620i = new LinkedHashSet();
        this.f18621j = new LinkedHashSet();
        this.f18622k = new LinkedHashSet();
    }

    public final void a(c dispatcher, h hVar, int i10) {
        Intrinsics.d(dispatcher, "dispatcher");
        if (hVar.f18610a == null) {
            (i10 != 0 ? i10 != 1 ? this.f18620i : this.f18621j : this.f18622k).add(hVar);
            hVar.f18610a = dispatcher;
            f history = (f) this.f18614c.f45566a.getValue();
            Intrinsics.d(history, "history");
            hVar.b(i10 != 0 ? i10 != 1 ? this.n : this.f18623l : this.m);
            return;
        }
        throw new IllegalArgumentException(("Input '" + hVar + "' is already added to dispatcher " + hVar.f18610a + '.').toString());
    }

    public final void b() {
        boolean z5;
        boolean z6;
        f fVar;
        kotlin.collections.m mVar = this.f18615d;
        if (mVar == null || !mVar.isEmpty()) {
            Iterator it = mVar.iterator();
            while (it.hasNext()) {
                if (((e) it.next()).f18606d) {
                    z5 = true;
                    break;
                }
            }
        }
        z5 = false;
        kotlin.collections.m mVar2 = this.f18616e;
        if (mVar2 == null || !mVar2.isEmpty()) {
            Iterator it2 = mVar2.iterator();
            while (it2.hasNext()) {
                if (((e) it2.next()).f18606d) {
                    z6 = true;
                    break;
                }
            }
        }
        z6 = false;
        boolean z10 = z5 || z6;
        boolean z11 = this.m != z5;
        boolean z12 = this.f18623l != z6;
        boolean z13 = this.n != z10;
        LinkedHashSet linkedHashSet = this.f18622k;
        if (z11) {
            Iterator it3 = linkedHashSet.iterator();
            while (it3.hasNext()) {
                ((h) it3.next()).b(z5);
            }
        }
        LinkedHashSet linkedHashSet2 = this.f18621j;
        if (z12) {
            Iterator it4 = linkedHashSet2.iterator();
            while (it4.hasNext()) {
                ((h) it4.next()).b(z6);
            }
        }
        LinkedHashSet linkedHashSet3 = this.f18620i;
        if (z13) {
            Iterator it5 = linkedHashSet3.iterator();
            while (it5.hasNext()) {
                ((h) it5.next()).b(z10);
            }
        }
        this.m = z5;
        this.f18623l = z6;
        this.n = z10;
        e eVar = this.f18617f;
        if (eVar == null) {
            eVar = c(0);
        }
        e eVar2 = this.f18617f;
        if (eVar2 == null) {
            eVar2 = c(0);
        }
        if (Intrinsics.areEqual(eVar2, eVar)) {
            if (eVar2 == null) {
                fVar = new f();
            } else {
                ArrayList arrayList = new ArrayList();
                Iterator<E> it6 = mVar.iterator();
                while (it6.hasNext()) {
                    e eVar3 = (e) it6.next();
                    boolean z14 = eVar3.f18606d;
                    List list = eVar3.f18604b;
                    if (z14) {
                        List list2 = list;
                        if (!list2.isEmpty()) {
                            arrayList.addAll(list2);
                        }
                    }
                }
                Iterator<E> it7 = mVar2.iterator();
                while (it7.hasNext()) {
                    e eVar4 = (e) it7.next();
                    boolean z15 = eVar4.f18606d;
                    List list3 = eVar4.f18604b;
                    if (z15) {
                        List list4 = list3;
                        if (!list4.isEmpty()) {
                            arrayList.addAll(list4);
                        }
                    }
                }
                g gVar = eVar2.f18603a;
                List forwardInfo = eVar2.f18605c;
                Intrinsics.d(forwardInfo, "forwardInfo");
                C5218b g8 = kotlin.collections.o.g();
                CollectionsKt__MutableCollectionsKt.addAll(g8, arrayList);
                g8.add(gVar);
                CollectionsKt__MutableCollectionsKt.addAll(g8, forwardInfo);
                fVar = new f(arrayList.size(), kotlin.collections.o.a(g8));
            }
            l0 l0Var = this.f18613b;
            if (Intrinsics.areEqual((f) l0Var.getValue(), fVar)) {
                return;
            }
            l0Var.j(null, fVar);
            Iterator it8 = linkedHashSet.iterator();
            while (it8.hasNext()) {
                ((h) it8.next()).getClass();
            }
            Iterator it9 = linkedHashSet2.iterator();
            while (it9.hasNext()) {
                ((h) it9.next()).getClass();
            }
            Iterator it10 = linkedHashSet3.iterator();
            while (it10.hasNext()) {
                ((h) it10.next()).getClass();
            }
        }
    }

    public final e c(int i10) {
        Object obj;
        Object obj2;
        kotlin.collections.m mVar = this.f18616e;
        kotlin.collections.m mVar2 = this.f18615d;
        Object obj3 = null;
        if (i10 == -1) {
            Iterator it = mVar2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (((e) obj).f18606d) {
                    break;
                }
            }
            e eVar = (e) obj;
            if (eVar != null) {
                return eVar;
            }
            Iterator it2 = mVar.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next = it2.next();
                if (((e) next).f18606d) {
                    obj3 = next;
                    break;
                }
            }
            return (e) obj3;
        }
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException(("Unsupported direction: '" + i10 + "'.").toString());
            }
            Iterator it3 = mVar2.iterator();
            while (it3.hasNext()) {
                ((e) it3.next()).getClass();
            }
            Iterator it4 = mVar.iterator();
            while (it4.hasNext()) {
                ((e) it4.next()).getClass();
            }
            return null;
        }
        Iterator it5 = mVar2.iterator();
        while (true) {
            if (!it5.hasNext()) {
                obj2 = null;
                break;
            }
            obj2 = it5.next();
            if (((e) obj2).f18606d) {
                break;
            }
        }
        e eVar2 = (e) obj2;
        if (eVar2 != null) {
            return eVar2;
        }
        Iterator it6 = mVar.iterator();
        while (true) {
            if (!it6.hasNext()) {
                break;
            }
            Object next2 = it6.next();
            if (((e) next2).f18606d) {
                obj3 = next2;
                break;
            }
        }
        return (e) obj3;
    }
}
