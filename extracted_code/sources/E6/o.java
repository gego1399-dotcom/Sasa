package E6;

import A.s0;
import B.V0;
import Fi.N;
import android.os.SystemClock;
import android.util.Log;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import vi.C5066c;

/* loaded from: classes3.dex */
public final class o implements t, w {

    /* renamed from: h, reason: collision with root package name */
    public static final boolean f4075h = Log.isLoggable("Engine", 2);

    /* renamed from: a, reason: collision with root package name */
    public final B f4076a;

    /* renamed from: b, reason: collision with root package name */
    public final v f4077b;

    /* renamed from: c, reason: collision with root package name */
    public final G6.f f4078c;

    /* renamed from: d, reason: collision with root package name */
    public final B9.q f4079d;

    /* renamed from: e, reason: collision with root package name */
    public final Dc.c f4080e;

    /* renamed from: f, reason: collision with root package name */
    public final m f4081f;

    /* renamed from: g, reason: collision with root package name */
    public final V0 f4082g;

    public o(G6.f fVar, N n, H6.e eVar, H6.e eVar2, H6.e eVar3, H6.e eVar4) {
        this.f4078c = fVar;
        n nVar = new n(n);
        V0 v02 = new V0(7);
        this.f4082g = v02;
        synchronized (this) {
            synchronized (v02) {
                v02.f1079d = this;
            }
        }
        this.f4077b = new v(0);
        this.f4076a = new B();
        B9.q qVar = new B9.q();
        qVar.f1758g = Z6.c.a(150, new s0(24, qVar));
        qVar.f1752a = eVar;
        qVar.f1753b = eVar2;
        qVar.f1754c = eVar3;
        qVar.f1755d = eVar4;
        qVar.f1756e = this;
        qVar.f1757f = this;
        this.f4079d = qVar;
        m mVar = new m();
        mVar.f4072c = Z6.c.a(150, new s0(23, mVar));
        mVar.f4071b = nVar;
        this.f4081f = mVar;
        this.f4080e = new Dc.c(1);
        fVar.f5567d = this;
    }

    public static void e(E e10) {
        if (!(e10 instanceof x)) {
            throw new IllegalArgumentException("Cannot release anything but an EngineResource");
        }
        ((x) e10).d();
    }

    public final C5066c a(com.bumptech.glide.e eVar, Object obj, C6.f fVar, int i10, int i11, Class cls, Class cls2, com.bumptech.glide.f fVar2, l lVar, Y6.d dVar, boolean z5, boolean z6, C6.i iVar, boolean z10, boolean z11, boolean z12, U6.g gVar, Executor executor) {
        long j10;
        if (f4075h) {
            int i12 = Y6.i.f18676a;
            j10 = SystemClock.elapsedRealtimeNanos();
        } else {
            j10 = 0;
        }
        this.f4077b.getClass();
        u uVar = new u(obj, fVar, i10, i11, dVar, cls, cls2, iVar);
        synchronized (this) {
            try {
                x b7 = b(uVar, z10, j10);
                if (b7 == null) {
                    return f(eVar, obj, fVar, i10, i11, cls, cls2, fVar2, lVar, dVar, z5, z6, iVar, z10, z11, z12, gVar, executor, uVar, j10);
                }
                gVar.h(b7, 5, false);
                return null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    public final x b(u uVar, boolean z5, long j10) {
        Throwable th2;
        x xVar;
        Object obj;
        o oVar;
        u uVar2;
        x xVar2;
        if (z5) {
            V0 v02 = this.f4082g;
            synchronized (v02) {
                try {
                    C0289c c0289c = (C0289c) ((HashMap) v02.f1077b).get(uVar);
                    if (c0289c == null) {
                        xVar = null;
                    } else {
                        xVar = (x) c0289c.get();
                        if (xVar == null) {
                            try {
                                v02.o(c0289c);
                            } catch (Throwable th3) {
                                th2 = th3;
                                while (true) {
                                    try {
                                        throw th2;
                                    } catch (Throwable th4) {
                                        th2 = th4;
                                    }
                                    th2 = th4;
                                }
                            }
                        }
                    }
                    if (xVar != null) {
                        xVar.a();
                    }
                    if (xVar != null) {
                        if (f4075h) {
                            int i10 = Y6.i.f18676a;
                            SystemClock.elapsedRealtimeNanos();
                            Objects.toString(uVar);
                        }
                        return xVar;
                    }
                    G6.f fVar = this.f4078c;
                    synchronized (fVar) {
                        try {
                            Y6.j jVar = (Y6.j) ((LinkedHashMap) fVar.f1085c).remove(uVar);
                            if (jVar == null) {
                                obj = null;
                            } else {
                                fVar.f1084b -= jVar.f18678b;
                                obj = jVar.f18677a;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            while (true) {
                                try {
                                    throw th;
                                } catch (Throwable th6) {
                                    th = th6;
                                }
                            }
                        }
                    }
                    E e10 = (E) obj;
                    if (e10 == null) {
                        oVar = this;
                        uVar2 = uVar;
                        xVar2 = null;
                    } else if (e10 instanceof x) {
                        xVar2 = (x) e10;
                        oVar = this;
                        uVar2 = uVar;
                    } else {
                        oVar = this;
                        uVar2 = uVar;
                        xVar2 = new x(e10, true, true, uVar2, oVar);
                    }
                    if (xVar2 != null) {
                        xVar2.a();
                        oVar.f4082g.c(uVar2, xVar2);
                    }
                    if (xVar2 != null) {
                        if (f4075h) {
                            int i11 = Y6.i.f18676a;
                            SystemClock.elapsedRealtimeNanos();
                            Objects.toString(uVar2);
                        }
                        return xVar2;
                    }
                } catch (Throwable th7) {
                    th2 = th7;
                }
            }
        }
        return null;
    }

    public final synchronized void c(s sVar, C6.f fVar, x xVar) {
        if (xVar != null) {
            try {
                if (xVar.f4120a) {
                    this.f4082g.c(fVar, xVar);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        B b7 = this.f4076a;
        b7.getClass();
        HashMap hashMap = (HashMap) (sVar.n ? b7.f3964b : b7.f3963a);
        if (sVar.equals(hashMap.get(fVar))) {
            hashMap.remove(fVar);
        }
    }

    public final void d(C6.f fVar, x xVar) {
        V0 v02 = this.f4082g;
        synchronized (v02) {
            C0289c c0289c = (C0289c) ((HashMap) v02.f1077b).remove(fVar);
            if (c0289c != null) {
                c0289c.f4005c = null;
                c0289c.clear();
            }
        }
        if (xVar.f4120a) {
        } else {
            this.f4080e.i(xVar, false);
        }
    }

    public final C5066c f(com.bumptech.glide.e eVar, Object obj, C6.f fVar, int i10, int i11, Class cls, Class cls2, com.bumptech.glide.f fVar2, l lVar, Map map, boolean z5, boolean z6, C6.i iVar, boolean z10, boolean z11, boolean z12, U6.g gVar, Executor executor, u uVar, long j10) {
        H6.e eVar2;
        B b7 = this.f4076a;
        s sVar = (s) ((HashMap) (z12 ? b7.f3964b : b7.f3963a)).get(uVar);
        if (sVar != null) {
            sVar.b(gVar, executor);
            if (f4075h) {
                int i12 = Y6.i.f18676a;
                SystemClock.elapsedRealtimeNanos();
                Objects.toString(uVar);
            }
            return new C5066c(this, gVar, sVar);
        }
        s sVar2 = (s) ((com.google.android.gms.auth.api.signin.internal.i) this.f4079d.f1758g).b();
        synchronized (sVar2) {
            sVar2.f4100k = uVar;
            sVar2.f4101l = z10;
            sVar2.m = z11;
            sVar2.n = z12;
        }
        m mVar = this.f4081f;
        j jVar = (j) ((com.google.android.gms.auth.api.signin.internal.i) mVar.f4072c).b();
        int i13 = mVar.f4070a;
        mVar.f4070a = i13 + 1;
        C0295i c0295i = jVar.f4038a;
        n nVar = jVar.f4041d;
        c0295i.f4019c = eVar;
        c0295i.f4020d = obj;
        c0295i.n = fVar;
        c0295i.f4021e = i10;
        c0295i.f4022f = i11;
        c0295i.f4030p = lVar;
        c0295i.f4023g = cls;
        c0295i.f4024h = nVar;
        c0295i.f4027k = cls2;
        c0295i.f4029o = fVar2;
        c0295i.f4025i = iVar;
        c0295i.f4026j = map;
        c0295i.f4031q = z5;
        c0295i.f4032r = z6;
        jVar.f4045h = eVar;
        jVar.f4046i = fVar;
        jVar.f4047j = fVar2;
        jVar.f4048k = uVar;
        jVar.f4049l = i10;
        jVar.m = i11;
        jVar.n = lVar;
        jVar.f4053r = z12;
        jVar.f4050o = iVar;
        jVar.f4051p = sVar2;
        jVar.f4052q = i13;
        jVar.f4036D = 1;
        jVar.f4054s = obj;
        B b8 = this.f4076a;
        b8.getClass();
        ((HashMap) (sVar2.n ? b8.f3964b : b8.f3963a)).put(uVar, sVar2);
        sVar2.b(gVar, executor);
        synchronized (sVar2) {
            sVar2.u = jVar;
            int h6 = jVar.h(1);
            if (h6 != 2 && h6 != 3) {
                eVar2 = sVar2.m ? sVar2.f4098i : sVar2.f4097h;
                eVar2.execute(jVar);
            }
            eVar2 = sVar2.f4096g;
            eVar2.execute(jVar);
        }
        if (f4075h) {
            int i14 = Y6.i.f18676a;
            SystemClock.elapsedRealtimeNanos();
            Objects.toString(uVar);
        }
        return new C5066c(this, gVar, sVar2);
    }
}
