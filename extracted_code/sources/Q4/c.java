package Q4;

import Eb.h;
import Gl.q;
import I2.a0;
import O4.C0635b;
import O4.C0638e;
import O4.C0640g;
import O4.J;
import O4.y;
import P4.C0686e;
import P4.C0692k;
import P4.InterfaceC0683b;
import P4.InterfaceC0688g;
import S4.f;
import S4.l;
import U4.j;
import W4.i;
import W4.o;
import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import dl.InterfaceC3061p0;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class c implements InterfaceC0688g, f, InterfaceC0683b {

    /* renamed from: a, reason: collision with root package name */
    public final Context f12769a;

    /* renamed from: c, reason: collision with root package name */
    public final a f12771c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f12772d;

    /* renamed from: f, reason: collision with root package name */
    public final Ae.d f12774f;

    /* renamed from: g, reason: collision with root package name */
    public final C0686e f12775g;

    /* renamed from: h, reason: collision with root package name */
    public final Ae.d f12776h;

    /* renamed from: i, reason: collision with root package name */
    public final C0635b f12777i;

    /* renamed from: j, reason: collision with root package name */
    public final HashMap f12778j;

    /* renamed from: k, reason: collision with root package name */
    public Boolean f12779k;

    /* renamed from: l, reason: collision with root package name */
    public final q f12780l;
    public final Y4.a m;
    public final d n;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f12770b = new HashMap();

    /* renamed from: e, reason: collision with root package name */
    public final Object f12773e = new Object();

    static {
        y.d("GreedyScheduler");
    }

    public c(Context context, C0635b c0635b, j jVar, C0686e c0686e, Ae.d dVar, Y4.a aVar) {
        C0640g c0640g = new C0640g(1);
        Ae.d dVar2 = new Ae.d();
        dVar2.f803a = c0640g;
        dVar2.f804b = new Object();
        this.f12774f = dVar2;
        this.f12778j = new HashMap();
        this.f12769a = context;
        C3.c cVar = c0635b.f11105g;
        this.f12771c = new a(this, cVar, c0635b.f11102d);
        this.n = new d(cVar, dVar);
        this.m = aVar;
        this.f12780l = new q(jVar);
        this.f12777i = c0635b;
        this.f12775g = c0686e;
        this.f12776h = dVar;
    }

    @Override // S4.f
    public final void a(o oVar, S4.c cVar) {
        i v10 = Vb.c.v(oVar);
        boolean z5 = cVar instanceof S4.a;
        Ae.d dVar = this.f12776h;
        d dVar2 = this.n;
        Ae.d dVar3 = this.f12774f;
        if (!z5) {
            y c2 = y.c();
            v10.toString();
            c2.getClass();
            C0692k y6 = dVar3.y(v10);
            if (y6 != null) {
                dVar2.a(y6);
                int a2 = ((S4.b) cVar).a();
                dVar.getClass();
                dVar.z(y6, a2);
                return;
            }
            return;
        }
        if (dVar3.n(v10)) {
            return;
        }
        y c4 = y.c();
        v10.toString();
        c4.getClass();
        C0692k A9 = dVar3.A(v10);
        dVar2.b(A9);
        Y4.a aVar = (Y4.a) dVar.f804b;
        a0 a0Var = new a0(dVar, A9, null, 3);
        aVar.getClass();
        ((Y4.b) aVar).f18632a.execute(a0Var);
    }

    @Override // P4.InterfaceC0688g
    public final void b(String workSpecId) {
        List<C0692k> e10;
        Runnable runnable;
        if (this.f12779k == null) {
            this.f12779k = Boolean.valueOf(X4.j.a(this.f12769a, this.f12777i));
        }
        if (!this.f12779k.booleanValue()) {
            y.c().getClass();
            return;
        }
        if (!this.f12772d) {
            this.f12775g.a(this);
            this.f12772d = true;
        }
        y.c().getClass();
        a aVar = this.f12771c;
        if (aVar != null && (runnable = (Runnable) aVar.f12766d.remove(workSpecId)) != null) {
            ((Handler) aVar.f12764b.f2418a).removeCallbacks(runnable);
        }
        Ae.d dVar = this.f12774f;
        dVar.getClass();
        Intrinsics.d(workSpecId, "workSpecId");
        synchronized (dVar.f804b) {
            e10 = ((C0640g) dVar.f803a).e(workSpecId);
        }
        for (C0692k c0692k : e10) {
            this.n.a(c0692k);
            Ae.d dVar2 = this.f12776h;
            dVar2.getClass();
            dVar2.z(c0692k, -512);
        }
    }

    @Override // P4.InterfaceC0688g
    public final void c(o... oVarArr) {
        long max;
        if (this.f12779k == null) {
            this.f12779k = Boolean.valueOf(X4.j.a(this.f12769a, this.f12777i));
        }
        if (!this.f12779k.booleanValue()) {
            y.c().getClass();
            return;
        }
        if (!this.f12772d) {
            this.f12775g.a(this);
            this.f12772d = true;
        }
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        for (o oVar : oVarArr) {
            if (!this.f12774f.n(Vb.c.v(oVar))) {
                synchronized (this.f12773e) {
                    try {
                        i v10 = Vb.c.v(oVar);
                        b bVar = (b) this.f12778j.get(v10);
                        if (bVar == null) {
                            int i10 = oVar.f17593k;
                            this.f12777i.f11102d.getClass();
                            bVar = new b(i10, System.currentTimeMillis());
                            this.f12778j.put(v10, bVar);
                        }
                        max = (Math.max((oVar.f17593k - bVar.f12767a) - 5, 0) * 30000) + bVar.f12768b;
                    } finally {
                    }
                }
                long max2 = Math.max(oVar.a(), max);
                this.f12777i.f11102d.getClass();
                long currentTimeMillis = System.currentTimeMillis();
                if (oVar.f17584b == J.f11079a) {
                    if (currentTimeMillis < max2) {
                        a aVar = this.f12771c;
                        if (aVar != null) {
                            C3.c cVar = aVar.f12764b;
                            HashMap hashMap = aVar.f12766d;
                            Runnable runnable = (Runnable) hashMap.remove(oVar.f17583a);
                            if (runnable != null) {
                                ((Handler) cVar.f2418a).removeCallbacks(runnable);
                            }
                            h hVar = new h(4, aVar, oVar, false);
                            hashMap.put(oVar.f17583a, hVar);
                            aVar.f12765c.getClass();
                            ((Handler) cVar.f2418a).postDelayed(hVar, max2 - System.currentTimeMillis());
                        }
                    } else if (!Intrinsics.areEqual(C0638e.f11115j, oVar.f17592j)) {
                        C0638e c0638e = oVar.f17592j;
                        if (c0638e.f11119d) {
                            y c2 = y.c();
                            oVar.toString();
                            c2.getClass();
                        } else if (c0638e.b()) {
                            y c4 = y.c();
                            oVar.toString();
                            c4.getClass();
                        } else {
                            hashSet.add(oVar);
                            hashSet2.add(oVar.f17583a);
                        }
                    } else if (!this.f12774f.n(Vb.c.v(oVar))) {
                        y.c().getClass();
                        Ae.d dVar = this.f12774f;
                        dVar.getClass();
                        C0692k A9 = dVar.A(Vb.c.v(oVar));
                        this.n.b(A9);
                        Ae.d dVar2 = this.f12776h;
                        Y4.a aVar2 = (Y4.a) dVar2.f804b;
                        a0 a0Var = new a0(dVar2, A9, null, 3);
                        aVar2.getClass();
                        ((Y4.b) aVar2).f18632a.execute(a0Var);
                    }
                }
            }
        }
        synchronized (this.f12773e) {
            try {
                if (!hashSet.isEmpty()) {
                    TextUtils.join(",", hashSet2);
                    y.c().getClass();
                    Iterator it = hashSet.iterator();
                    while (it.hasNext()) {
                        o oVar2 = (o) it.next();
                        i v11 = Vb.c.v(oVar2);
                        if (!this.f12770b.containsKey(v11)) {
                            this.f12770b.put(v11, l.a(this.f12780l, oVar2, ((Y4.b) this.m).f18633b, this));
                        }
                    }
                }
            } finally {
            }
        }
    }

    @Override // P4.InterfaceC0688g
    public final boolean d() {
        return false;
    }

    @Override // P4.InterfaceC0683b
    public final void e(i iVar, boolean z5) {
        InterfaceC3061p0 interfaceC3061p0;
        C0692k y6 = this.f12774f.y(iVar);
        if (y6 != null) {
            this.n.a(y6);
        }
        synchronized (this.f12773e) {
            interfaceC3061p0 = (InterfaceC3061p0) this.f12770b.remove(iVar);
        }
        if (interfaceC3061p0 != null) {
            y c2 = y.c();
            Objects.toString(iVar);
            c2.getClass();
            interfaceC3061p0.b(null);
        }
        if (z5) {
            return;
        }
        synchronized (this.f12773e) {
            this.f12778j.remove(iVar);
        }
    }
}
