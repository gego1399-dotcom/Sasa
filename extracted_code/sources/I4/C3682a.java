package i4;

import Rd.A0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: i4.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3682a implements Aj.i {

    /* renamed from: a, reason: collision with root package name */
    public final Aj.j f46859a;

    /* renamed from: b, reason: collision with root package name */
    public final C3680E f46860b;

    public C3682a(Aj.j jVar, C3680E connectionWrapper) {
        Intrinsics.d(connectionWrapper, "connectionWrapper");
        this.f46859a = jVar;
        this.f46860b = connectionWrapper;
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
        return this.f46859a;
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
