package h0;

import kotlin.jvm.functions.Function2;

/* renamed from: h0.g, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3484g implements Aj.i {

    /* renamed from: a, reason: collision with root package name */
    public static final W f45809a = new W(5);

    @Override // Aj.k
    public final Object fold(Object obj, Function2 function2) {
        return function2.invoke(obj, this);
    }

    @Override // Aj.k
    public final Aj.i get(Aj.j jVar) {
        return Rd.A0.u(this, jVar);
    }

    @Override // Aj.i
    public final Aj.j getKey() {
        return f45809a;
    }

    @Override // Aj.k
    public final Aj.k minusKey(Aj.j jVar) {
        return Rd.A0.G(this, jVar);
    }

    @Override // Aj.k
    public final Aj.k plus(Aj.k kVar) {
        return Rd.A0.L(this, kVar);
    }
}
