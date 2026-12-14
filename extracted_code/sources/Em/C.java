package Em;

import Gl.C0417n;
import Gl.InterfaceC0407d;
import Vl.C1019j;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import vi.C5066c;

/* loaded from: classes.dex */
public final class C implements InterfaceC0301f {

    /* renamed from: a, reason: collision with root package name */
    public final U f4320a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f4321b;

    /* renamed from: c, reason: collision with root package name */
    public final Object[] f4322c;

    /* renamed from: d, reason: collision with root package name */
    public final InterfaceC0407d f4323d;

    /* renamed from: e, reason: collision with root package name */
    public final InterfaceC0310o f4324e;

    /* renamed from: f, reason: collision with root package name */
    public volatile boolean f4325f;

    /* renamed from: g, reason: collision with root package name */
    public Kl.j f4326g;

    /* renamed from: h, reason: collision with root package name */
    public Throwable f4327h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f4328i;

    public C(U u, Object obj, Object[] objArr, InterfaceC0407d interfaceC0407d, InterfaceC0310o interfaceC0310o) {
        this.f4320a = u;
        this.f4321b = obj;
        this.f4322c = objArr;
        this.f4323d = interfaceC0407d;
        this.f4324e = interfaceC0310o;
    }

    @Override // Em.InterfaceC0301f
    public final V A() {
        Kl.j b7;
        synchronized (this) {
            if (this.f4328i) {
                throw new IllegalStateException("Already executed.");
            }
            this.f4328i = true;
            b7 = b();
        }
        if (this.f4325f) {
            b7.cancel();
        }
        return c(b7.e());
    }

    @Override // Em.InterfaceC0301f
    public final void R(InterfaceC0304i interfaceC0304i) {
        Kl.j jVar;
        Throwable th2;
        synchronized (this) {
            try {
                if (this.f4328i) {
                    throw new IllegalStateException("Already executed.");
                }
                this.f4328i = true;
                jVar = this.f4326g;
                th2 = this.f4327h;
                if (jVar == null && th2 == null) {
                    try {
                        Kl.j a2 = a();
                        this.f4326g = a2;
                        jVar = a2;
                    } catch (Throwable th3) {
                        th2 = th3;
                        e0.q(th2);
                        this.f4327h = th2;
                    }
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        if (th2 != null) {
            interfaceC0304i.T(this, th2);
            return;
        }
        if (this.f4325f) {
            jVar.cancel();
        }
        Ae.d dVar = new Ae.d();
        dVar.f804b = this;
        dVar.f803a = interfaceC0304i;
        jVar.d(dVar);
    }

    public final Kl.j a() {
        Gl.t a2;
        U u = this.f4320a;
        e0[] e0VarArr = (e0[]) u.f4410l;
        Object[] objArr = this.f4322c;
        int length = objArr.length;
        if (length != e0VarArr.length) {
            throw new IllegalArgumentException(Rh.C.k(e0VarArr.length, ")", j0.f.l(length, "Argument count (", ") doesn't match expected count (")));
        }
        S s6 = new S((String) u.f4406h, (Gl.t) u.f4405g, (String) u.f4407i, (Gl.r) u.f4408j, (Gl.w) u.f4409k, u.f4399a, u.f4400b, u.f4401c);
        if (u.f4402d) {
            length--;
        }
        ArrayList arrayList = new ArrayList(length);
        for (int i10 = 0; i10 < length; i10++) {
            arrayList.add(objArr[i10]);
            e0VarArr[i10].a(s6, objArr[i10]);
        }
        Gl.s sVar = s6.f4368d;
        if (sVar != null) {
            a2 = sVar.a();
        } else {
            String link = s6.f4367c;
            Gl.t tVar = s6.f4366b;
            tVar.getClass();
            Intrinsics.d(link, "link");
            Gl.s g8 = tVar.g(link);
            a2 = g8 != null ? g8.a() : null;
            if (a2 == null) {
                throw new IllegalArgumentException("Malformed URL. Base: " + tVar + ", Relative: " + s6.f4367c);
            }
        }
        Gl.G g9 = s6.f4375k;
        if (g9 == null) {
            io.sentry.internal.debugmeta.b bVar = s6.f4374j;
            if (bVar != null) {
                bVar.getClass();
                g9 = new C0417n((ArrayList) bVar.f49152b, (ArrayList) bVar.f49153c);
            } else {
                C5066c c5066c = s6.f4373i;
                if (c5066c != null) {
                    g9 = c5066c.v();
                } else if (s6.f4372h) {
                    long j10 = 0;
                    Hl.b.c(j10, j10, j10);
                    g9 = new Gl.F(null, 0, new byte[0]);
                }
            }
        }
        Gl.w wVar = s6.f4371g;
        Gl.q qVar = s6.f4370f;
        if (wVar != null) {
            if (g9 != null) {
                g9 = new Q(g9, wVar);
            } else {
                qVar.a("Content-Type", wVar.f5993a);
            }
        }
        Gl.C c2 = s6.f4369e;
        c2.getClass();
        c2.f5824b = a2;
        c2.f5826d = qVar.d().r();
        c2.j(s6.f4365a, g9);
        c2.n(C0316v.class, new C0316v((Class) u.f4403e, this.f4321b, (Method) u.f4404f, arrayList));
        return ((Gl.A) this.f4323d).b(c2.b());
    }

    public final Kl.j b() {
        Kl.j jVar = this.f4326g;
        if (jVar != null) {
            return jVar;
        }
        Throwable th2 = this.f4327h;
        if (th2 != null) {
            if (th2 instanceof IOException) {
                throw ((IOException) th2);
            }
            if (th2 instanceof RuntimeException) {
                throw ((RuntimeException) th2);
            }
            throw ((Error) th2);
        }
        try {
            Kl.j a2 = a();
            this.f4326g = a2;
            return a2;
        } catch (IOException | Error | RuntimeException e10) {
            e0.q(e10);
            this.f4327h = e10;
            throw e10;
        }
    }

    public final V c(Gl.I i10) {
        Gl.L l10 = i10.f5858g;
        Gl.H c2 = i10.c();
        c2.f5846g = new B(l10.b(), l10.a());
        Gl.I a2 = c2.a();
        int i11 = a2.f5855d;
        if (i11 < 200 || i11 >= 300) {
            try {
                C1019j c1019j = new C1019j();
                l10.c().y1(c1019j);
                Gl.K k10 = new Gl.K(l10.b(), l10.a(), c1019j, 0);
                if (a2.b()) {
                    throw new IllegalArgumentException("rawResponse should not be successful response");
                }
                return new V(a2, null, k10);
            } finally {
                l10.close();
            }
        }
        if (i11 == 204 || i11 == 205) {
            l10.close();
            if (a2.b()) {
                return new V(a2, null, null);
            }
            throw new IllegalArgumentException("rawResponse must be successful response");
        }
        A a10 = new A(l10);
        try {
            Object h6 = this.f4324e.h(a10);
            if (a2.b()) {
                return new V(a2, h6, null);
            }
            throw new IllegalArgumentException("rawResponse must be successful response");
        } catch (RuntimeException e10) {
            IOException iOException = a10.f4317d;
            if (iOException == null) {
                throw e10;
            }
            throw iOException;
        }
    }

    @Override // Em.InterfaceC0301f
    public final synchronized Gl.D c0() {
        try {
        } catch (IOException e10) {
            throw new RuntimeException("Unable to create request.", e10);
        }
        return b().f9310b;
    }

    @Override // Em.InterfaceC0301f
    public final void cancel() {
        Kl.j jVar;
        this.f4325f = true;
        synchronized (this) {
            jVar = this.f4326g;
        }
        if (jVar != null) {
            jVar.cancel();
        }
    }

    @Override // Em.InterfaceC0301f
    /* renamed from: clone */
    public final InterfaceC0301f m1clone() {
        return new C(this.f4320a, this.f4321b, this.f4322c, this.f4323d, this.f4324e);
    }

    @Override // Em.InterfaceC0301f
    public final boolean x0() {
        boolean z5 = true;
        if (this.f4325f) {
            return true;
        }
        synchronized (this) {
            try {
                Kl.j jVar = this.f4326g;
                if (jVar == null || !jVar.f9321o) {
                    z5 = false;
                }
            } finally {
            }
        }
        return z5;
    }

    /* renamed from: clone, reason: collision with other method in class */
    public final Object m0clone() {
        return new C(this.f4320a, this.f4321b, this.f4322c, this.f4323d, this.f4324e);
    }
}
