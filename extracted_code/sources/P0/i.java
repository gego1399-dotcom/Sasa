package p0;

import android.os.Trace;
import h0.InterfaceC3490j;
import h0.s0;
import h0.t0;
import j6.C3927b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import s0.AbstractC4760c;
import s0.C4761d;
import y.C5252J;
import y.C5253K;
import y.T;

/* loaded from: classes3.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public Set f53794a;

    /* renamed from: b, reason: collision with root package name */
    public C4761d f53795b;

    /* renamed from: c, reason: collision with root package name */
    public final j0.e f53796c;

    /* renamed from: d, reason: collision with root package name */
    public C5253K f53797d;

    /* renamed from: e, reason: collision with root package name */
    public j0.e f53798e;

    /* renamed from: f, reason: collision with root package name */
    public final j0.e f53799f;

    /* renamed from: g, reason: collision with root package name */
    public final j0.e f53800g;

    /* renamed from: h, reason: collision with root package name */
    public C5253K f53801h;

    /* renamed from: i, reason: collision with root package name */
    public C5252J f53802i;

    /* renamed from: j, reason: collision with root package name */
    public ArrayList f53803j;

    /* renamed from: k, reason: collision with root package name */
    public C5253K f53804k;

    public i() {
        j0.e eVar = new j0.e(new t0[16]);
        this.f53796c = eVar;
        C5253K c5253k = T.f57899a;
        this.f53797d = new C5253K();
        this.f53798e = eVar;
        this.f53799f = new j0.e(new Object[16]);
        this.f53800g = new j0.e(new Function0[16]);
    }

    public static final boolean f(t0 t0Var, j0.e eVar) {
        Object[] objArr = eVar.f49735a;
        int i10 = eVar.f49737c;
        for (int i11 = 0; i11 < i10; i11++) {
            s0 s0Var = ((t0) objArr[i11]).f45957a;
            if (s0Var instanceof d) {
                j0.e eVar2 = ((d) s0Var).f53784b;
                if (eVar2.m(t0Var) || f(t0Var, eVar2)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void a() {
        this.f53794a = null;
        this.f53795b = null;
        j0.e eVar = this.f53796c;
        eVar.g();
        this.f53797d.b();
        this.f53798e = eVar;
        this.f53799f.g();
        this.f53800g.g();
        this.f53801h = null;
        this.f53802i = null;
        this.f53803j = null;
    }

    public final void b() {
        Set set = this.f53794a;
        if (set == null || set.isEmpty()) {
            return;
        }
        Trace.beginSection("Compose:abandons");
        try {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                s0 s0Var = (s0) it.next();
                it.remove();
                s0Var.j();
            }
            Unit unit = Unit.INSTANCE;
            Trace.endSection();
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    public final void c() {
        Set set = this.f53794a;
        if (set == null) {
            return;
        }
        this.f53804k = null;
        j0.e eVar = this.f53799f;
        int i10 = 10;
        if (eVar.f49737c != 0) {
            Trace.beginSection("Compose:onForgotten");
            try {
                C5253K c5253k = this.f53801h;
                int i11 = eVar.f49737c;
                while (true) {
                    i11--;
                    if (-1 >= i11) {
                        break;
                    }
                    Object obj = eVar.f49735a[i11];
                    try {
                        if (obj instanceof t0) {
                            s0 s0Var = ((t0) obj).f45957a;
                            set.remove(s0Var);
                            s0Var.n();
                        }
                        if (obj instanceof InterfaceC3490j) {
                            if (c5253k == null || !c5253k.c(obj)) {
                                ((InterfaceC3490j) obj).a();
                            } else {
                                ((InterfaceC3490j) obj).b();
                            }
                        }
                        Unit unit = Unit.INSTANCE;
                    } catch (Throwable th2) {
                        C4761d c4761d = this.f53795b;
                        if (c4761d != null) {
                            AbstractC4760c.a(th2, new C3927b(i10, c4761d, obj));
                        }
                        throw th2;
                    }
                }
                Unit unit2 = Unit.INSTANCE;
            } catch (Throwable th3) {
                throw th3;
            }
        }
        j0.e eVar2 = this.f53796c;
        if (eVar2.f49737c != 0) {
            Trace.beginSection("Compose:onRemembered");
            try {
                Set set2 = this.f53794a;
                if (set2 != null) {
                    Object[] objArr = eVar2.f49735a;
                    int i12 = eVar2.f49737c;
                    for (int i13 = 0; i13 < i12; i13++) {
                        t0 t0Var = (t0) objArr[i13];
                        s0 s0Var2 = t0Var.f45957a;
                        set2.remove(s0Var2);
                        try {
                            s0Var2.a();
                            Unit unit3 = Unit.INSTANCE;
                        } catch (Throwable th4) {
                            C4761d c4761d2 = this.f53795b;
                            if (c4761d2 != null) {
                                AbstractC4760c.a(th4, new C3927b(i10, c4761d2, t0Var));
                            }
                            throw th4;
                        }
                    }
                }
                Unit unit4 = Unit.INSTANCE;
            } finally {
                Trace.endSection();
            }
        }
    }

    public final void d() {
        j0.e eVar = this.f53800g;
        if (eVar.f49737c != 0) {
            Trace.beginSection("Compose:sideeffects");
            try {
                Object[] objArr = eVar.f49735a;
                int i10 = eVar.f49737c;
                for (int i11 = 0; i11 < i10; i11++) {
                    ((Function0) objArr[i11]).invoke();
                }
                eVar.g();
                Unit unit = Unit.INSTANCE;
                Trace.endSection();
            } catch (Throwable th2) {
                Trace.endSection();
                throw th2;
            }
        }
    }

    public final void e(t0 t0Var) {
        if (this.f53797d.c(t0Var)) {
            this.f53797d.l(t0Var);
            if (!this.f53798e.m(t0Var)) {
                j0.e eVar = this.f53796c;
                if (!eVar.m(t0Var)) {
                    f(t0Var, eVar);
                }
            }
            Set set = this.f53794a;
            if (set == null) {
                return;
            } else {
                set.add(t0Var.f45957a);
            }
        }
        C5253K c5253k = this.f53804k;
        if (c5253k == null || !c5253k.c(t0Var)) {
            this.f53799f.b(t0Var);
        }
    }

    public final void g(Set set, C4761d c4761d) {
        a();
        this.f53794a = set;
        this.f53795b = c4761d;
    }
}
