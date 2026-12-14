package c3;

import F2.InterfaceC0374g;
import a4.C1123a;
import android.content.Context;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
import z2.C5387m;
import z2.C5390p;
import z2.C5392s;
import z2.C5393t;
import z2.C5394u;
import z2.C5395v;
import z2.C5397x;
import z2.C5398y;

/* renamed from: c3.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1572p implements InterfaceC1549B {

    /* renamed from: a, reason: collision with root package name */
    public final Ih.d f23496a;

    /* renamed from: b, reason: collision with root package name */
    public InterfaceC0374g f23497b;

    /* renamed from: c, reason: collision with root package name */
    public io.sentry.util.g f23498c;

    /* renamed from: d, reason: collision with root package name */
    public final long f23499d;

    /* renamed from: e, reason: collision with root package name */
    public final long f23500e;

    /* renamed from: f, reason: collision with root package name */
    public final long f23501f;

    /* renamed from: g, reason: collision with root package name */
    public final float f23502g;

    /* renamed from: h, reason: collision with root package name */
    public final float f23503h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f23504i;

    public C1572p(Context context) {
        this(new F2.m(context));
    }

    public static InterfaceC1549B f(Class cls, InterfaceC0374g interfaceC0374g) {
        try {
            return (InterfaceC1549B) cls.getConstructor(InterfaceC0374g.class).newInstance(interfaceC0374g);
        } catch (Exception e10) {
            throw new IllegalStateException(e10);
        }
    }

    @Override // c3.InterfaceC1549B
    public final void a(io.sentry.util.g gVar) {
        this.f23498c = gVar;
        Ih.d dVar = this.f23496a;
        dVar.f8113f = gVar;
        ((k3.q) dVar.f8111d).a(gVar);
        Iterator it = ((HashMap) dVar.f8110c).values().iterator();
        while (it.hasNext()) {
            ((InterfaceC1549B) it.next()).a(gVar);
        }
    }

    @Override // c3.InterfaceC1549B
    public final void b() {
        Ih.d dVar = this.f23496a;
        dVar.getClass();
        ((k3.q) dVar.f8111d).b();
    }

    @Override // c3.InterfaceC1549B
    public final AbstractC1557a c(C5398y c5398y) {
        c5398y.f58972b.getClass();
        String scheme = c5398y.f58972b.f58964a.getScheme();
        if (scheme != null && scheme.equals("ssai")) {
            throw null;
        }
        if (Objects.equals(c5398y.f58972b.f58965b, "application/x-image-uri")) {
            long j10 = c5398y.f58972b.f58969f;
            String str = C2.P.f2293a;
            throw null;
        }
        C5395v c5395v = c5398y.f58972b;
        int J10 = C2.P.J(c5395v.f58964a, c5395v.f58965b);
        if (c5398y.f58972b.f58969f != -9223372036854775807L) {
            k3.q qVar = (k3.q) this.f23496a.f8111d;
            if (qVar instanceof k3.l) {
                k3.l lVar = (k3.l) qVar;
                synchronized (lVar) {
                    lVar.f50482e = 1;
                }
            }
            k3.q qVar2 = (k3.q) this.f23496a.f8111d;
            if (qVar2 instanceof k3.l) {
                k3.l lVar2 = (k3.l) qVar2;
                synchronized (lVar2) {
                    lVar2.f50483f = 1;
                }
            }
        }
        try {
            InterfaceC1549B f6 = this.f23496a.f(J10);
            C5393t a2 = c5398y.f58973c.a();
            C5394u c5394u = c5398y.f58973c;
            if (c5394u.f58959a == -9223372036854775807L) {
                a2.f58954a = this.f23499d;
            }
            if (c5394u.f58962d == -3.4028235E38f) {
                a2.f58957d = this.f23502g;
            }
            if (c5394u.f58963e == -3.4028235E38f) {
                a2.f58958e = this.f23503h;
            }
            if (c5394u.f58960b == -9223372036854775807L) {
                a2.f58955b = this.f23500e;
            }
            if (c5394u.f58961c == -9223372036854775807L) {
                a2.f58956c = this.f23501f;
            }
            C5394u c5394u2 = new C5394u(a2);
            if (!c5394u2.equals(c5398y.f58973c)) {
                C5390p a10 = c5398y.a();
                a10.f58950k = c5394u2.a();
                c5398y = a10.a();
            }
            AbstractC1557a c2 = f6.c(c5398y);
            hd.J j11 = c5398y.f58972b.f58968e;
            if (!j11.isEmpty()) {
                AbstractC1557a[] abstractC1557aArr = new AbstractC1557a[j11.size() + 1];
                abstractC1557aArr[0] = c2;
                if (j11.size() > 0) {
                    if (!this.f23504i) {
                        new C1123a(this.f23497b).e((C5397x) j11.get(0));
                        throw null;
                    }
                    C5387m c5387m = new C5387m();
                    ((C5397x) j11.get(0)).getClass();
                    ArrayList arrayList = z2.E.f58762a;
                    c5387m.m = null;
                    ((C5397x) j11.get(0)).getClass();
                    c5387m.f58918d = null;
                    ((C5397x) j11.get(0)).getClass();
                    c5387m.f58919e = 0;
                    ((C5397x) j11.get(0)).getClass();
                    c5387m.f58920f = 0;
                    ((C5397x) j11.get(0)).getClass();
                    c5387m.f58916b = null;
                    ((C5397x) j11.get(0)).getClass();
                    c5387m.f58915a = null;
                    androidx.media3.common.b bVar = new androidx.media3.common.b(c5387m);
                    if (this.f23498c.j(bVar)) {
                        C5387m a11 = bVar.a();
                        a11.m = z2.E.p("application/x-media3-cues");
                        a11.f58924j = bVar.n;
                        a11.f58911K = this.f23498c.e(bVar);
                        new androidx.media3.common.b(a11);
                    }
                    ((C5397x) j11.get(0)).getClass();
                    throw null;
                }
                c2 = new N(abstractC1557aArr);
            }
            C5392s c5392s = c5398y.f58975e;
            if (c5392s.f58953a != Long.MIN_VALUE) {
                C1561e c1561e = new C1561e(c2);
                c1561e.g();
                c1561e.e(c5392s.f58953a);
                c1561e.d(true);
                c1561e.b();
                c1561e.f();
                c1561e.c();
                c2 = c1561e.a();
            }
            c5398y.f58972b.getClass();
            c5398y.f58972b.getClass();
            return c2;
        } catch (ClassNotFoundException e10) {
            throw new IllegalStateException(e10);
        }
    }

    @Override // c3.InterfaceC1549B
    public final void d(boolean z5) {
        this.f23504i = z5;
        Ih.d dVar = this.f23496a;
        dVar.f8108a = z5;
        ((k3.q) dVar.f8111d).c(z5);
        Iterator it = ((HashMap) dVar.f8110c).values().iterator();
        while (it.hasNext()) {
            ((InterfaceC1549B) it.next()).d(z5);
        }
    }

    @Override // c3.InterfaceC1549B
    public final InterfaceC1549B e(Je.c cVar) {
        P4.y.s(cVar, "MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior.");
        Ih.d dVar = this.f23496a;
        dVar.f8114g = cVar;
        Iterator it = ((HashMap) dVar.f8110c).values().iterator();
        while (it.hasNext()) {
            ((InterfaceC1549B) it.next()).e(cVar);
        }
        return this;
    }

    public C1572p(InterfaceC0374g interfaceC0374g) {
        this(interfaceC0374g, new k3.l());
    }

    public C1572p(InterfaceC0374g interfaceC0374g, k3.q qVar) {
        this.f23497b = interfaceC0374g;
        io.sentry.util.g gVar = new io.sentry.util.g(2);
        this.f23498c = gVar;
        Ih.d dVar = new Ih.d(qVar, gVar);
        this.f23496a = dVar;
        if (interfaceC0374g != ((InterfaceC0374g) dVar.f8112e)) {
            dVar.f8112e = interfaceC0374g;
            ((HashMap) dVar.f8109b).clear();
            ((HashMap) dVar.f8110c).clear();
        }
        this.f23499d = -9223372036854775807L;
        this.f23500e = -9223372036854775807L;
        this.f23501f = -9223372036854775807L;
        this.f23502g = -3.4028235E38f;
        this.f23503h = -3.4028235E38f;
        this.f23504i = true;
    }
}
