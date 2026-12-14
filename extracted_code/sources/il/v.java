package il;

import Rd.A0;
import dl.H0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class v implements H0 {

    /* renamed from: a, reason: collision with root package name */
    public final Object f47256a;

    /* renamed from: b, reason: collision with root package name */
    public final ThreadLocal f47257b;

    /* renamed from: c, reason: collision with root package name */
    public final w f47258c;

    public v(Object obj, ThreadLocal threadLocal) {
        this.f47256a = obj;
        this.f47257b = threadLocal;
        this.f47258c = new w(threadLocal);
    }

    @Override // Aj.k
    public final Object fold(Object obj, Function2 function2) {
        return function2.invoke(obj, this);
    }

    @Override // Aj.k
    public final Aj.i get(Aj.j jVar) {
        if (Intrinsics.areEqual(this.f47258c, jVar)) {
            return this;
        }
        return null;
    }

    @Override // Aj.i
    public final Aj.j getKey() {
        return this.f47258c;
    }

    @Override // dl.H0
    public final void m(Object obj) {
        this.f47257b.set(obj);
    }

    @Override // Aj.k
    public final Aj.k minusKey(Aj.j jVar) {
        return Intrinsics.areEqual(this.f47258c, jVar) ? Aj.l.f841a : this;
    }

    @Override // Aj.k
    public final Aj.k plus(Aj.k kVar) {
        return A0.L(this, kVar);
    }

    public final String toString() {
        return "ThreadLocal(value=" + this.f47256a + ", threadLocal = " + this.f47257b + ')';
    }

    @Override // dl.H0
    public final Object v(Aj.k kVar) {
        ThreadLocal threadLocal = this.f47257b;
        Object obj = threadLocal.get();
        threadLocal.set(this.f47256a);
        return obj;
    }
}
