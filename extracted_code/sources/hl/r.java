package hl;

import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public final class r implements Aj.k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Aj.k f46476a;

    /* renamed from: b, reason: collision with root package name */
    public final Throwable f46477b;

    public r(Aj.k kVar, Throwable th2) {
        this.f46476a = kVar;
        this.f46477b = th2;
    }

    @Override // Aj.k
    public final Object fold(Object obj, Function2 function2) {
        return this.f46476a.fold(obj, function2);
    }

    @Override // Aj.k
    public final Aj.i get(Aj.j jVar) {
        return this.f46476a.get(jVar);
    }

    @Override // Aj.k
    public final Aj.k minusKey(Aj.j jVar) {
        return this.f46476a.minusKey(jVar);
    }

    @Override // Aj.k
    public final Aj.k plus(Aj.k kVar) {
        return this.f46476a.plus(kVar);
    }
}
