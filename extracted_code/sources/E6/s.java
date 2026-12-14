package E6;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes3.dex */
public final class s implements Z6.b {

    /* renamed from: x, reason: collision with root package name */
    public static final Tc.e f4089x = new Tc.e(29);

    /* renamed from: c, reason: collision with root package name */
    public final w f4092c;

    /* renamed from: d, reason: collision with root package name */
    public final Q1.d f4093d;

    /* renamed from: f, reason: collision with root package name */
    public final t f4095f;

    /* renamed from: g, reason: collision with root package name */
    public final H6.e f4096g;

    /* renamed from: h, reason: collision with root package name */
    public final H6.e f4097h;

    /* renamed from: i, reason: collision with root package name */
    public final H6.e f4098i;

    /* renamed from: k, reason: collision with root package name */
    public u f4100k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f4101l;
    public boolean m;
    public boolean n;

    /* renamed from: o, reason: collision with root package name */
    public E f4102o;

    /* renamed from: p, reason: collision with root package name */
    public int f4103p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f4104q;

    /* renamed from: r, reason: collision with root package name */
    public z f4105r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f4106s;

    /* renamed from: t, reason: collision with root package name */
    public x f4107t;
    public j u;

    /* renamed from: v, reason: collision with root package name */
    public volatile boolean f4108v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f4109w;

    /* renamed from: a, reason: collision with root package name */
    public final r f4090a = new r(new ArrayList(2));

    /* renamed from: b, reason: collision with root package name */
    public final Z6.d f4091b = new Z6.d();

    /* renamed from: j, reason: collision with root package name */
    public final AtomicInteger f4099j = new AtomicInteger();

    /* renamed from: e, reason: collision with root package name */
    public final Tc.e f4094e = f4089x;

    public s(H6.e eVar, H6.e eVar2, H6.e eVar3, H6.e eVar4, o oVar, o oVar2, com.google.android.gms.auth.api.signin.internal.i iVar) {
        this.f4096g = eVar;
        this.f4097h = eVar2;
        this.f4098i = eVar4;
        this.f4095f = oVar;
        this.f4092c = oVar2;
        this.f4093d = iVar;
    }

    @Override // Z6.b
    public final Z6.d a() {
        return this.f4091b;
    }

    public final synchronized void b(U6.g gVar, Executor executor) {
        try {
            this.f4091b.a();
            this.f4090a.f4088a.add(new q(gVar, executor));
            if (this.f4104q) {
                e(1);
                executor.execute(new p(this, gVar, 1));
            } else if (this.f4106s) {
                e(1);
                executor.execute(new p(this, gVar, 0));
            } else {
                Y6.g.a("Cannot add callbacks to a cancelled EngineJob", !this.f4108v);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final void c() {
        if (f()) {
            return;
        }
        this.f4108v = true;
        j jVar = this.u;
        jVar.f4033A = true;
        InterfaceC0294h interfaceC0294h = jVar.f4059y;
        if (interfaceC0294h != null) {
            interfaceC0294h.cancel();
        }
        t tVar = this.f4095f;
        u uVar = this.f4100k;
        o oVar = (o) tVar;
        synchronized (oVar) {
            B b7 = oVar.f4076a;
            b7.getClass();
            HashMap hashMap = (HashMap) (this.n ? b7.f3964b : b7.f3963a);
            if (equals(hashMap.get(uVar))) {
                hashMap.remove(uVar);
            }
        }
    }

    public final void d() {
        x xVar;
        synchronized (this) {
            try {
                this.f4091b.a();
                Y6.g.a("Not yet complete!", f());
                int decrementAndGet = this.f4099j.decrementAndGet();
                Y6.g.a("Can't decrement below 0", decrementAndGet >= 0);
                if (decrementAndGet == 0) {
                    xVar = this.f4107t;
                    g();
                } else {
                    xVar = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (xVar != null) {
            xVar.d();
        }
    }

    public final synchronized void e(int i10) {
        x xVar;
        Y6.g.a("Not yet complete!", f());
        if (this.f4099j.getAndAdd(i10) == 0 && (xVar = this.f4107t) != null) {
            xVar.a();
        }
    }

    public final boolean f() {
        return this.f4106s || this.f4104q || this.f4108v;
    }

    public final synchronized void g() {
        boolean c2;
        if (this.f4100k == null) {
            throw new IllegalArgumentException();
        }
        this.f4090a.f4088a.clear();
        this.f4100k = null;
        this.f4107t = null;
        this.f4102o = null;
        this.f4106s = false;
        this.f4108v = false;
        this.f4104q = false;
        this.f4109w = false;
        j jVar = this.u;
        E3.f fVar = jVar.f4044g;
        synchronized (fVar) {
            fVar.f3796a = true;
            c2 = fVar.c();
        }
        if (c2) {
            jVar.j();
        }
        this.u = null;
        this.f4105r = null;
        this.f4103p = 0;
        this.f4093d.a(this);
    }

    public final synchronized void h(U6.g gVar) {
        try {
            this.f4091b.a();
            this.f4090a.f4088a.remove(new q(gVar, Y6.g.f18675b));
            if (this.f4090a.f4088a.isEmpty()) {
                c();
                if (!this.f4104q) {
                    if (this.f4106s) {
                    }
                }
                if (this.f4099j.get() == 0) {
                    g();
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
