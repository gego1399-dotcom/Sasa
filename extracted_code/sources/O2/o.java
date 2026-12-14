package o2;

import S0.C0;
import android.os.Build;
import android.util.Log;
import io.sentry.android.core.D0;
import java.util.HashMap;
import java.util.HashSet;
import nc.J0;
import nf.C4430a;

/* loaded from: classes3.dex */
public final class o implements AutoCloseable {

    /* renamed from: a, reason: collision with root package name */
    public final Object f53371a;

    /* renamed from: b, reason: collision with root package name */
    public final J0 f53372b;

    /* renamed from: c, reason: collision with root package name */
    public final r f53373c;

    /* renamed from: d, reason: collision with root package name */
    public InterfaceC4482g f53374d;

    public o(r rVar) {
        J0 j02;
        Object obj = new Object();
        this.f53371a = obj;
        if (Build.VERSION.SDK_INT >= 30) {
            j02 = new J0(3, new C4476a());
        } else {
            int i10 = 3;
            j02 = new J0(i10, new C4430a(i10));
        }
        this.f53372b = j02;
        new HashSet();
        this.f53373c = rVar;
        synchronized (obj) {
            this.f53374d = new D2.a("isolate not initialized", 13, false);
        }
    }

    public static o a(r rVar, C4430a c4430a) {
        o oVar = new o(rVar);
        synchronized (oVar.f53371a) {
            try {
                r rVar2 = oVar.f53373c;
                rVar2.getClass();
                Xl.d b7 = oVar.f53373c.b(c4430a, rVar2.f53389i.contains("JS_FEATURE_ISOLATE_CLIENT") ? new n(oVar) : null);
                C0 c0 = new C0();
                c0.f14638c = new Object();
                c0.f14640e = new HashSet();
                c0.f14641f = new HashMap();
                c0.f14637b = oVar;
                c0.f14639d = b7;
                c0.f14636a = 20971520;
                oVar.f53374d = c0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        ((InterfaceC4477b) oVar.f53372b.f52359b).a();
        return oVar;
    }

    public static o b(r rVar, String str) {
        o oVar = new o(rVar);
        v vVar = new v(2, str);
        synchronized (oVar.f53371a) {
            oVar.f53374d = new C4479d(0, vVar);
        }
        ((InterfaceC4477b) oVar.f53372b.f52359b).a();
        return oVar;
    }

    public final boolean c(v vVar) {
        synchronized (this.f53371a) {
            try {
                if (vVar.f53390a == 3) {
                    Log.e("JavaScriptIsolate", "isolate exceeded its heap memory limit - killing sandbox");
                    r rVar = this.f53373c;
                    Mg.p pVar = rVar.f53385e;
                    q qVar = (q) rVar.f53384d.getAndSet(null);
                    if (qVar != null) {
                        pVar.unbindService(qVar);
                    }
                    F1.b.f(pVar).execute(new D0(10, rVar));
                }
                InterfaceC4482g interfaceC4482g = this.f53374d;
                if (!interfaceC4482g.a()) {
                    return false;
                }
                this.f53374d = new C4479d(0, vVar);
                interfaceC4482g.k(vVar);
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        synchronized (this.f53371a) {
            this.f53374d.close();
            this.f53374d = new D2.a("isolate closed", 13, false);
        }
        r rVar = this.f53373c;
        synchronized (rVar.f53381a) {
            rVar.f53386f.remove(this);
        }
        ((InterfaceC4477b) this.f53372b.f52359b).close();
    }

    public final v d() {
        synchronized (this.f53371a) {
            try {
                v vVar = new v(2, "sandbox dead");
                if (c(vVar)) {
                    return vVar;
                }
                return null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void finalize() {
        try {
            ((InterfaceC4477b) this.f53372b.f52359b).b();
            close();
        } finally {
            super.finalize();
        }
    }
}
