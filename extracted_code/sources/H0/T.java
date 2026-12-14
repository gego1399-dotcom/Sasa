package h0;

import dl.C3027D;
import dl.InterfaceC3028E;
import j6.C3927b;
import kotlin.jvm.functions.Function2;
import s0.AbstractC4760c;
import s0.C4761d;

/* loaded from: classes3.dex */
public final class T implements s0, InterfaceC3028E {

    /* renamed from: a, reason: collision with root package name */
    public final Aj.k f45767a;

    /* renamed from: b, reason: collision with root package name */
    public final Function2 f45768b;

    /* renamed from: c, reason: collision with root package name */
    public final il.d f45769c;

    /* renamed from: d, reason: collision with root package name */
    public dl.E0 f45770d;

    public T(Aj.k kVar, Function2 function2) {
        this.f45767a = kVar;
        this.f45768b = function2;
        this.f45769c = dl.J.b(kVar.plus(kVar.get(C4761d.f54718b) != null ? this : Aj.l.f841a));
    }

    @Override // h0.s0
    public final void a() {
        dl.E0 e02 = this.f45770d;
        if (e02 != null) {
            e02.b(kotlin.jvm.internal.k.a("Old job was still running!", null));
        }
        this.f45770d = dl.J.x(this.f45769c, null, null, this.f45768b, 3);
    }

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
        return C3027D.f42929a;
    }

    @Override // dl.InterfaceC3028E
    public final void handleException(Aj.k kVar, Throwable th2) {
        C4761d c4761d = (C4761d) kVar.get(C4761d.f54718b);
        if (c4761d != null) {
            AbstractC4760c.a(th2, new C3927b(10, c4761d, this));
        }
        InterfaceC3028E interfaceC3028E = (InterfaceC3028E) this.f45767a.get(C3027D.f42929a);
        if (interfaceC3028E == null) {
            throw th2;
        }
        interfaceC3028E.handleException(kVar, th2);
    }

    @Override // h0.s0
    public final void j() {
        dl.E0 e02 = this.f45770d;
        if (e02 != null) {
            e02.C(new V());
        }
        this.f45770d = null;
    }

    @Override // Aj.k
    public final Aj.k minusKey(Aj.j jVar) {
        return Rd.A0.G(this, jVar);
    }

    @Override // h0.s0
    public final void n() {
        dl.E0 e02 = this.f45770d;
        if (e02 != null) {
            e02.C(new V());
        }
        this.f45770d = null;
    }

    @Override // Aj.k
    public final Aj.k plus(Aj.k kVar) {
        return Rd.A0.L(this, kVar);
    }
}
