package Id;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import we.InterfaceC5108c;
import ye.InterfaceC5344b;

/* loaded from: classes.dex */
public final class v implements c {

    /* renamed from: a, reason: collision with root package name */
    public final Set f7918a;

    /* renamed from: b, reason: collision with root package name */
    public final Set f7919b;

    /* renamed from: c, reason: collision with root package name */
    public final Set f7920c;

    /* renamed from: d, reason: collision with root package name */
    public final Set f7921d;

    /* renamed from: e, reason: collision with root package name */
    public final Set f7922e;

    /* renamed from: f, reason: collision with root package name */
    public final Set f7923f;

    /* renamed from: g, reason: collision with root package name */
    public final c f7924g;

    public v(b bVar, c cVar) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        Set<j> set = bVar.f7878c;
        Set set2 = bVar.f7882g;
        for (j jVar : set) {
            int i10 = jVar.f7901c;
            int i11 = jVar.f7900b;
            boolean z5 = i10 == 0;
            t tVar = jVar.f7899a;
            if (z5) {
                if (i11 == 2) {
                    hashSet4.add(tVar);
                } else {
                    hashSet.add(tVar);
                }
            } else if (i10 == 2) {
                hashSet3.add(tVar);
            } else if (i11 == 2) {
                hashSet5.add(tVar);
            } else {
                hashSet2.add(tVar);
            }
        }
        if (!set2.isEmpty()) {
            hashSet.add(t.a(InterfaceC5108c.class));
        }
        this.f7918a = Collections.unmodifiableSet(hashSet);
        this.f7919b = Collections.unmodifiableSet(hashSet2);
        this.f7920c = Collections.unmodifiableSet(hashSet3);
        this.f7921d = Collections.unmodifiableSet(hashSet4);
        this.f7922e = Collections.unmodifiableSet(hashSet5);
        this.f7923f = set2;
        this.f7924g = cVar;
    }

    @Override // Id.c
    public final Object a(Class cls) {
        if (this.f7918a.contains(t.a(cls))) {
            Object a2 = this.f7924g.a(cls);
            return !cls.equals(InterfaceC5108c.class) ? a2 : new u(this.f7923f, (InterfaceC5108c) a2);
        }
        throw new l("Attempting to request an undeclared dependency " + cls + ".");
    }

    @Override // Id.c
    public final InterfaceC5344b b(t tVar) {
        if (this.f7919b.contains(tVar)) {
            return this.f7924g.b(tVar);
        }
        throw new l("Attempting to request an undeclared dependency Provider<" + tVar + ">.");
    }

    @Override // Id.c
    public final Object c(t tVar) {
        if (this.f7918a.contains(tVar)) {
            return this.f7924g.c(tVar);
        }
        throw new l("Attempting to request an undeclared dependency " + tVar + ".");
    }

    @Override // Id.c
    public final InterfaceC5344b d(t tVar) {
        if (this.f7922e.contains(tVar)) {
            return this.f7924g.d(tVar);
        }
        throw new l("Attempting to request an undeclared dependency Provider<Set<" + tVar + ">>.");
    }

    @Override // Id.c
    public final Set e(t tVar) {
        if (this.f7921d.contains(tVar)) {
            return this.f7924g.e(tVar);
        }
        throw new l("Attempting to request an undeclared dependency Set<" + tVar + ">.");
    }

    @Override // Id.c
    public final InterfaceC5344b f(Class cls) {
        return b(t.a(cls));
    }

    @Override // Id.c
    public final r g(t tVar) {
        if (this.f7920c.contains(tVar)) {
            return this.f7924g.g(tVar);
        }
        throw new l("Attempting to request an undeclared dependency Deferred<" + tVar + ">.");
    }

    @Override // Id.c
    public final r h(Class cls) {
        return g(t.a(cls));
    }
}
