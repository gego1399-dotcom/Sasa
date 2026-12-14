package E6;

import A.AbstractC0032a;
import android.os.SystemClock;
import android.util.Log;
import g0.AbstractC3328c;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Objects;
import vi.C5066c;

/* loaded from: classes3.dex */
public final class j implements InterfaceC0293g, Runnable, Comparable, Z6.b {

    /* renamed from: A, reason: collision with root package name */
    public volatile boolean f4033A;

    /* renamed from: B, reason: collision with root package name */
    public boolean f4034B;

    /* renamed from: C, reason: collision with root package name */
    public int f4035C;

    /* renamed from: D, reason: collision with root package name */
    public int f4036D;

    /* renamed from: E, reason: collision with root package name */
    public int f4037E;

    /* renamed from: d, reason: collision with root package name */
    public final n f4041d;

    /* renamed from: e, reason: collision with root package name */
    public final Q1.d f4042e;

    /* renamed from: h, reason: collision with root package name */
    public com.bumptech.glide.e f4045h;

    /* renamed from: i, reason: collision with root package name */
    public C6.f f4046i;

    /* renamed from: j, reason: collision with root package name */
    public com.bumptech.glide.f f4047j;

    /* renamed from: k, reason: collision with root package name */
    public u f4048k;

    /* renamed from: l, reason: collision with root package name */
    public int f4049l;
    public int m;
    public l n;

    /* renamed from: o, reason: collision with root package name */
    public C6.i f4050o;

    /* renamed from: p, reason: collision with root package name */
    public s f4051p;

    /* renamed from: q, reason: collision with root package name */
    public int f4052q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f4053r;

    /* renamed from: s, reason: collision with root package name */
    public Object f4054s;

    /* renamed from: t, reason: collision with root package name */
    public Thread f4055t;
    public C6.f u;

    /* renamed from: v, reason: collision with root package name */
    public C6.f f4056v;

    /* renamed from: w, reason: collision with root package name */
    public Object f4057w;

    /* renamed from: x, reason: collision with root package name */
    public com.bumptech.glide.load.data.e f4058x;

    /* renamed from: y, reason: collision with root package name */
    public volatile InterfaceC0294h f4059y;

    /* renamed from: z, reason: collision with root package name */
    public volatile boolean f4060z;

    /* renamed from: a, reason: collision with root package name */
    public final C0295i f4038a = new C0295i();

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f4039b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    public final Z6.d f4040c = new Z6.d();

    /* renamed from: f, reason: collision with root package name */
    public final com.google.android.gms.auth.api.signin.internal.i f4043f = new com.google.android.gms.auth.api.signin.internal.i(4);

    /* renamed from: g, reason: collision with root package name */
    public final E3.f f4044g = new E3.f();

    public j(n nVar, com.google.android.gms.auth.api.signin.internal.i iVar) {
        this.f4041d = nVar;
        this.f4042e = iVar;
    }

    @Override // Z6.b
    public final Z6.d a() {
        return this.f4040c;
    }

    @Override // E6.InterfaceC0293g
    public final void b(C6.f fVar, Object obj, com.bumptech.glide.load.data.e eVar, int i10, C6.f fVar2) {
        this.u = fVar;
        this.f4057w = obj;
        this.f4058x = eVar;
        this.f4037E = i10;
        this.f4056v = fVar2;
        this.f4034B = fVar != this.f4038a.a().get(0);
        if (Thread.currentThread() != this.f4055t) {
            k(3);
        } else {
            f();
        }
    }

    @Override // E6.InterfaceC0293g
    public final void c(C6.f fVar, Exception exc, com.bumptech.glide.load.data.e eVar, int i10) {
        eVar.a();
        z zVar = new z("Fetching data failed", Collections.singletonList(exc));
        Class b7 = eVar.b();
        zVar.f4131b = fVar;
        zVar.f4132c = i10;
        zVar.f4133d = b7;
        this.f4039b.add(zVar);
        if (Thread.currentThread() != this.f4055t) {
            k(2);
        } else {
            l();
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        j jVar = (j) obj;
        int ordinal = this.f4047j.ordinal() - jVar.f4047j.ordinal();
        return ordinal == 0 ? this.f4052q - jVar.f4052q : ordinal;
    }

    public final E d(com.bumptech.glide.load.data.e eVar, Object obj, int i10) {
        if (obj == null) {
            eVar.a();
            return null;
        }
        try {
            int i11 = Y6.i.f18676a;
            SystemClock.elapsedRealtimeNanos();
            E e10 = e(i10, obj);
            if (Log.isLoggable("DecodeJob", 2)) {
                e10.toString();
                SystemClock.elapsedRealtimeNanos();
                Objects.toString(this.f4048k);
                Thread.currentThread().getName();
            }
            return e10;
        } finally {
            eVar.a();
        }
    }

    public final E e(int i10, Object obj) {
        Class<?> cls = obj.getClass();
        C0295i c0295i = this.f4038a;
        C c2 = c0295i.c(cls);
        C6.i iVar = this.f4050o;
        boolean z5 = i10 == 4 || c0295i.f4032r;
        C6.h hVar = L6.o.f9767i;
        Boolean bool = (Boolean) iVar.c(hVar);
        if (bool == null || (bool.booleanValue() && !z5)) {
            iVar = new C6.i();
            Y6.d dVar = this.f4050o.f2631b;
            Y6.d dVar2 = iVar.f2631b;
            dVar2.g(dVar);
            dVar2.put(hVar, Boolean.valueOf(z5));
        }
        C6.i iVar2 = iVar;
        com.bumptech.glide.load.data.g g8 = this.f4045h.a().g(obj);
        try {
            return c2.a(this.f4049l, this.m, new C3.h(i10, 3, this), iVar2, g8);
        } finally {
            g8.a();
        }
    }

    public final void f() {
        E e10;
        boolean c2;
        if (Log.isLoggable("DecodeJob", 2)) {
            String str = "data: " + this.f4057w + ", cache key: " + this.u + ", fetcher: " + this.f4058x;
            int i10 = Y6.i.f18676a;
            SystemClock.elapsedRealtimeNanos();
            Objects.toString(this.f4048k);
            if (str != null) {
                ", ".concat(str);
            }
            Thread.currentThread().getName();
        }
        D d7 = null;
        try {
            e10 = d(this.f4058x, this.f4057w, this.f4037E);
        } catch (z e11) {
            C6.f fVar = this.f4056v;
            int i11 = this.f4037E;
            e11.f4131b = fVar;
            e11.f4132c = i11;
            e11.f4133d = null;
            this.f4039b.add(e11);
            e10 = null;
        }
        if (e10 == null) {
            l();
            return;
        }
        int i12 = this.f4037E;
        boolean z5 = this.f4034B;
        if (e10 instanceof A) {
            ((A) e10).a();
        }
        if (((D) this.f4043f.f28679d) != null) {
            d7 = (D) D.f3968e.b();
            d7.f3972d = false;
            d7.f3971c = true;
            d7.f3970b = e10;
            e10 = d7;
        }
        n();
        s sVar = this.f4051p;
        synchronized (sVar) {
            sVar.f4102o = e10;
            sVar.f4103p = i12;
            sVar.f4109w = z5;
        }
        synchronized (sVar) {
            try {
                sVar.f4091b.a();
                if (sVar.f4108v) {
                    sVar.f4102o.b();
                    sVar.g();
                } else {
                    if (sVar.f4090a.f4088a.isEmpty()) {
                        throw new IllegalStateException("Received a resource without any callbacks to notify");
                    }
                    if (sVar.f4104q) {
                        throw new IllegalStateException("Already have resource");
                    }
                    Tc.e eVar = sVar.f4094e;
                    E e12 = sVar.f4102o;
                    boolean z6 = sVar.f4101l;
                    u uVar = sVar.f4100k;
                    w wVar = sVar.f4092c;
                    eVar.getClass();
                    sVar.f4107t = new x(e12, z6, true, uVar, wVar);
                    sVar.f4104q = true;
                    r rVar = sVar.f4090a;
                    rVar.getClass();
                    ArrayList arrayList = new ArrayList(rVar.f4088a);
                    sVar.e(arrayList.size() + 1);
                    ((o) sVar.f4095f).c(sVar, sVar.f4100k, sVar.f4107t);
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        q qVar = (q) it.next();
                        qVar.f4087b.execute(new p(sVar, qVar.f4086a, 1));
                    }
                    sVar.d();
                }
            } finally {
            }
        }
        this.f4035C = 5;
        try {
            com.google.android.gms.auth.api.signin.internal.i iVar = this.f4043f;
            if (((D) iVar.f28679d) != null) {
                n nVar = this.f4041d;
                C6.i iVar2 = this.f4050o;
                iVar.getClass();
                try {
                    nVar.a().g((C6.f) iVar.f28677b, new C5066c((C6.l) iVar.f28678c, (D) iVar.f28679d, iVar2, 3));
                    ((D) iVar.f28679d).d();
                } catch (Throwable th2) {
                    ((D) iVar.f28679d).d();
                    throw th2;
                }
            }
            E3.f fVar2 = this.f4044g;
            synchronized (fVar2) {
                fVar2.f3797b = true;
                c2 = fVar2.c();
            }
            if (c2) {
                j();
            }
        } finally {
            if (d7 != null) {
                d7.d();
            }
        }
    }

    public final InterfaceC0294h g() {
        int d7 = AbstractC3328c.d(this.f4035C);
        C0295i c0295i = this.f4038a;
        if (d7 == 1) {
            return new F(c0295i, this);
        }
        if (d7 == 2) {
            return new C0291e(c0295i.a(), c0295i, this);
        }
        if (d7 == 3) {
            return new I(c0295i, this);
        }
        if (d7 == 5) {
            return null;
        }
        throw new IllegalStateException("Unrecognized stage: ".concat(AbstractC0032a.s(this.f4035C)));
    }

    public final int h(int i10) {
        boolean z5;
        boolean z6;
        int d7 = AbstractC3328c.d(i10);
        if (d7 == 0) {
            switch (this.n.f4069a) {
                case 0:
                case 1:
                    z5 = false;
                    break;
                default:
                    z5 = true;
                    break;
            }
            if (z5) {
                return 2;
            }
            return h(2);
        }
        if (d7 != 1) {
            if (d7 == 2) {
                return this.f4053r ? 6 : 4;
            }
            if (d7 == 3 || d7 == 5) {
                return 6;
            }
            throw new IllegalArgumentException("Unrecognized stage: ".concat(AbstractC0032a.s(i10)));
        }
        switch (this.n.f4069a) {
            case 0:
                z6 = false;
                break;
            case 1:
            default:
                z6 = true;
                break;
        }
        if (z6) {
            return 3;
        }
        return h(3);
    }

    public final void i() {
        boolean c2;
        n();
        z zVar = new z("Failed to load resource", new ArrayList(this.f4039b));
        s sVar = this.f4051p;
        synchronized (sVar) {
            sVar.f4105r = zVar;
        }
        synchronized (sVar) {
            try {
                sVar.f4091b.a();
                if (sVar.f4108v) {
                    sVar.g();
                } else {
                    if (sVar.f4090a.f4088a.isEmpty()) {
                        throw new IllegalStateException("Received an exception without any callbacks to notify");
                    }
                    if (sVar.f4106s) {
                        throw new IllegalStateException("Already failed once");
                    }
                    sVar.f4106s = true;
                    u uVar = sVar.f4100k;
                    r rVar = sVar.f4090a;
                    rVar.getClass();
                    ArrayList arrayList = new ArrayList(rVar.f4088a);
                    sVar.e(arrayList.size() + 1);
                    ((o) sVar.f4095f).c(sVar, uVar, null);
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        q qVar = (q) it.next();
                        qVar.f4087b.execute(new p(sVar, qVar.f4086a, 0));
                    }
                    sVar.d();
                }
            } finally {
            }
        }
        E3.f fVar = this.f4044g;
        synchronized (fVar) {
            fVar.f3798c = true;
            c2 = fVar.c();
        }
        if (c2) {
            j();
        }
    }

    public final void j() {
        E3.f fVar = this.f4044g;
        synchronized (fVar) {
            fVar.f3797b = false;
            fVar.f3796a = false;
            fVar.f3798c = false;
        }
        com.google.android.gms.auth.api.signin.internal.i iVar = this.f4043f;
        iVar.f28677b = null;
        iVar.f28678c = null;
        iVar.f28679d = null;
        C0295i c0295i = this.f4038a;
        c0295i.f4019c = null;
        c0295i.f4020d = null;
        c0295i.n = null;
        c0295i.f4023g = null;
        c0295i.f4027k = null;
        c0295i.f4025i = null;
        c0295i.f4029o = null;
        c0295i.f4026j = null;
        c0295i.f4030p = null;
        c0295i.f4017a.clear();
        c0295i.f4028l = false;
        c0295i.f4018b.clear();
        c0295i.m = false;
        this.f4060z = false;
        this.f4045h = null;
        this.f4046i = null;
        this.f4050o = null;
        this.f4047j = null;
        this.f4048k = null;
        this.f4051p = null;
        this.f4035C = 0;
        this.f4059y = null;
        this.f4055t = null;
        this.u = null;
        this.f4057w = null;
        this.f4037E = 0;
        this.f4058x = null;
        this.f4033A = false;
        this.f4054s = null;
        this.f4039b.clear();
        this.f4042e.a(this);
    }

    public final void k(int i10) {
        this.f4036D = i10;
        s sVar = this.f4051p;
        (sVar.m ? sVar.f4098i : sVar.f4097h).execute(this);
    }

    public final void l() {
        this.f4055t = Thread.currentThread();
        int i10 = Y6.i.f18676a;
        SystemClock.elapsedRealtimeNanos();
        boolean z5 = false;
        while (!this.f4033A && this.f4059y != null && !(z5 = this.f4059y.a())) {
            this.f4035C = h(this.f4035C);
            this.f4059y = g();
            if (this.f4035C == 4) {
                k(2);
                return;
            }
        }
        if ((this.f4035C == 6 || this.f4033A) && !z5) {
            i();
        }
    }

    public final void m() {
        int d7 = AbstractC3328c.d(this.f4036D);
        if (d7 == 0) {
            this.f4035C = h(1);
            this.f4059y = g();
            l();
        } else if (d7 == 1) {
            l();
        } else if (d7 == 2) {
            f();
        } else {
            int i10 = this.f4036D;
            throw new IllegalStateException("Unrecognized run reason: ".concat(i10 != 1 ? i10 != 2 ? i10 != 3 ? "null" : "DECODE_DATA" : "SWITCH_TO_SOURCE_SERVICE" : "INITIALIZE"));
        }
    }

    public final void n() {
        this.f4040c.a();
        if (this.f4060z) {
            throw new IllegalStateException("Already notified", this.f4039b.isEmpty() ? null : (Throwable) j0.f.d(1, this.f4039b));
        }
        this.f4060z = true;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.bumptech.glide.load.data.e eVar = this.f4058x;
        try {
            try {
                try {
                    if (this.f4033A) {
                        i();
                        if (eVar != null) {
                            eVar.a();
                            return;
                        }
                        return;
                    }
                    m();
                    if (eVar != null) {
                        eVar.a();
                    }
                } catch (C0290d e10) {
                    throw e10;
                }
            } catch (Throwable th2) {
                Log.isLoggable("DecodeJob", 3);
                if (this.f4035C != 5) {
                    this.f4039b.add(th2);
                    i();
                }
                if (!this.f4033A) {
                    throw th2;
                }
                throw th2;
            }
        } catch (Throwable th3) {
            if (eVar != null) {
                eVar.a();
            }
            throw th3;
        }
    }
}
