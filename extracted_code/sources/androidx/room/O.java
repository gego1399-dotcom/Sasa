package androidx.room;

import Rd.A0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class O implements Aj.i {

    /* renamed from: b, reason: collision with root package name */
    public static final N f22386b = new N();

    /* renamed from: a, reason: collision with root package name */
    public final Aj.g f22387a;

    public O(Aj.g transactionDispatcher) {
        Intrinsics.d(transactionDispatcher, "transactionDispatcher");
        this.f22387a = transactionDispatcher;
    }

    @Override // Aj.k
    public final Object fold(Object obj, Function2 function2) {
        return function2.invoke(obj, this);
    }

    @Override // Aj.k
    public final Aj.i get(Aj.j jVar) {
        return A0.u(this, jVar);
    }

    @Override // Aj.i
    public final Aj.j getKey() {
        return f22386b;
    }

    @Override // Aj.k
    public final Aj.k minusKey(Aj.j jVar) {
        return A0.G(this, jVar);
    }

    @Override // Aj.k
    public final Aj.k plus(Aj.k kVar) {
        return A0.L(this, kVar);
    }
}
