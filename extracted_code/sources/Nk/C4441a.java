package nk;

import gk.C3401A;
import gk.C3404D;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import zk.C5435f;

/* renamed from: nk.a, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4441a implements InterfaceC4443c {

    /* renamed from: a, reason: collision with root package name */
    public final gk.r f53213a;

    /* renamed from: b, reason: collision with root package name */
    public final Function1 f53214b;

    /* renamed from: c, reason: collision with root package name */
    public final com.shakebugs.shake.internal.D f53215c;

    /* renamed from: d, reason: collision with root package name */
    public final LinkedHashMap f53216d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedHashMap f53217e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedHashMap f53218f;

    public C4441a(gk.r jClass, Function1 memberFilter) {
        int collectionSizeOrDefault;
        Intrinsics.d(jClass, "jClass");
        Intrinsics.d(memberFilter, "memberFilter");
        this.f53213a = jClass;
        this.f53214b = memberFilter;
        com.shakebugs.shake.internal.D d7 = new com.shakebugs.shake.internal.D(29, this);
        this.f53215c = d7;
        al.f e22 = al.m.e2(CollectionsKt.A(jClass.e()), d7);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        al.e eVar = new al.e(e22);
        while (eVar.hasNext()) {
            Object next = eVar.next();
            C5435f c2 = ((C3401A) next).c();
            Object obj = linkedHashMap.get(c2);
            if (obj == null) {
                obj = new ArrayList();
                linkedHashMap.put(c2, obj);
            }
            ((List) obj).add(next);
        }
        this.f53216d = linkedHashMap;
        al.f e23 = al.m.e2(CollectionsKt.A(this.f53213a.c()), this.f53214b);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        al.e eVar2 = new al.e(e23);
        while (eVar2.hasNext()) {
            Object next2 = eVar2.next();
            linkedHashMap2.put(((gk.x) next2).c(), next2);
        }
        this.f53217e = linkedHashMap2;
        ArrayList f6 = this.f53213a.f();
        Function1 function1 = this.f53214b;
        ArrayList arrayList = new ArrayList();
        Iterator it = f6.iterator();
        while (it.hasNext()) {
            Object next3 = it.next();
            if (((Boolean) function1.invoke(next3)).booleanValue()) {
                arrayList.add(next3);
            }
        }
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10);
        int l10 = kotlin.collections.z.l(collectionSizeOrDefault);
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(l10 < 16 ? 16 : l10);
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object next4 = it2.next();
            linkedHashMap3.put(((C3404D) next4).c(), next4);
        }
        this.f53218f = linkedHashMap3;
    }

    @Override // nk.InterfaceC4443c
    public final Set a() {
        al.f e22 = al.m.e2(CollectionsKt.A(this.f53213a.e()), this.f53215c);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        al.e eVar = new al.e(e22);
        while (eVar.hasNext()) {
            linkedHashSet.add(((C3401A) eVar.next()).c());
        }
        return linkedHashSet;
    }

    @Override // nk.InterfaceC4443c
    public final Collection b(C5435f name) {
        Intrinsics.d(name, "name");
        List list = (List) this.f53216d.get(name);
        return list != null ? list : CollectionsKt.emptyList();
    }

    @Override // nk.InterfaceC4443c
    public final gk.x c(C5435f name) {
        Intrinsics.d(name, "name");
        return (gk.x) this.f53217e.get(name);
    }

    @Override // nk.InterfaceC4443c
    public final Set d() {
        return this.f53218f.keySet();
    }

    @Override // nk.InterfaceC4443c
    public final Set e() {
        al.f e22 = al.m.e2(CollectionsKt.A(this.f53213a.c()), this.f53214b);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        al.e eVar = new al.e(e22);
        while (eVar.hasNext()) {
            linkedHashSet.add(((gk.x) eVar.next()).c());
        }
        return linkedHashSet;
    }

    @Override // nk.InterfaceC4443c
    public final C3404D f(C5435f name) {
        Intrinsics.d(name, "name");
        return (C3404D) this.f53218f.get(name);
    }
}
