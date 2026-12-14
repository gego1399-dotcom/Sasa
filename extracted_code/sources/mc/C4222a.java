package mc;

import R1.RunnableC0756f0;
import W4.f;
import android.os.Bundle;
import androidx.lifecycle.e0;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.measurement.internal.zzpl;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import nc.C0;
import nc.C4384g0;
import nc.C4390i0;
import nc.InterfaceC4422w0;
import nc.InterfaceC4424x0;
import nc.K1;
import nc.O0;
import nc.S;
import nc.V0;
import nc.Y0;
import nc.r;
import y.C5263f;

/* renamed from: mc.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4222a extends c {

    /* renamed from: a, reason: collision with root package name */
    public final C4390i0 f51774a;

    /* renamed from: b, reason: collision with root package name */
    public final O0 f51775b;

    public C4222a(C4390i0 c4390i0) {
        Preconditions.checkNotNull(c4390i0);
        this.f51774a = c4390i0;
        O0 o02 = c4390i0.n;
        C4390i0.l(o02);
        this.f51775b = o02;
    }

    @Override // nc.P0
    public final String A() {
        Y0 y02 = ((C4390i0) this.f51775b.f50144b).m;
        C4390i0.l(y02);
        V0 v02 = y02.f52526d;
        if (v02 != null) {
            return v02.f52463b;
        }
        return null;
    }

    @Override // nc.P0
    public final String D() {
        return (String) this.f51775b.f52404h.get();
    }

    @Override // nc.P0
    public final String E() {
        return this.f51775b.T();
    }

    @Override // nc.P0
    public final void a(String str, String str2, Bundle bundle) {
        this.f51775b.F(str, str2, bundle);
    }

    @Override // nc.P0
    public final void b(Bundle bundle) {
        O0 o02 = this.f51775b;
        o02.R(bundle, ((C4390i0) o02.f50144b).f52678l.currentTimeMillis());
    }

    @Override // nc.P0
    public final void c(String str) {
        C4390i0 c4390i0 = this.f51774a;
        r rVar = c4390i0.f52679o;
        C4390i0.j(rVar);
        rVar.D(c4390i0.f52678l.elapsedRealtime(), str);
    }

    @Override // nc.P0
    public final void d(String str, String str2, Bundle bundle, long j10) {
        this.f51775b.G(str, str2, bundle, true, false, j10, 0L);
    }

    @Override // nc.P0
    public final void e(String str) {
        C4390i0 c4390i0 = this.f51774a;
        r rVar = c4390i0.f52679o;
        C4390i0.j(rVar);
        rVar.C(c4390i0.f52678l.elapsedRealtime(), str);
    }

    @Override // nc.P0
    public final void f(InterfaceC4424x0 interfaceC4424x0) {
        this.f51775b.P(interfaceC4424x0);
    }

    @Override // nc.P0
    public final void g(InterfaceC4424x0 interfaceC4424x0) {
        this.f51775b.Q(interfaceC4424x0);
    }

    @Override // nc.P0
    public final int h(String str) {
        O0 o02 = this.f51775b;
        o02.getClass();
        Preconditions.checkNotEmpty(str);
        ((C4390i0) o02.f50144b).getClass();
        return 25;
    }

    @Override // nc.P0
    public final Object i(int i10) {
        O0 o02 = this.f51775b;
        return i10 != 0 ? i10 != 1 ? i10 != 2 ? i10 != 3 ? o02.Y() : o02.b0() : o02.c0() : o02.a0() : o02.Z();
    }

    @Override // nc.P0
    public final Map j(String str, String str2, boolean z5) {
        O0 o02 = this.f51775b;
        C4390i0 c4390i0 = (C4390i0) o02.f50144b;
        C4384g0 c4384g0 = c4390i0.f52674h;
        S s6 = c4390i0.f52673g;
        C4390i0.m(c4384g0);
        if (c4384g0.H()) {
            C4390i0.m(s6);
            s6.f52428g.b("Cannot get user properties from analytics worker thread");
            return Collections.EMPTY_MAP;
        }
        if (f.k()) {
            C4390i0.m(s6);
            s6.f52428g.b("Cannot get user properties from main thread");
            return Collections.EMPTY_MAP;
        }
        AtomicReference atomicReference = new AtomicReference();
        C4384g0 c4384g02 = c4390i0.f52674h;
        C4390i0.m(c4384g02);
        c4384g02.L(atomicReference, 5000L, "get user properties", new C0(o02, atomicReference, str, str2, z5));
        List<zzpl> list = (List) atomicReference.get();
        if (list == null) {
            C4390i0.m(s6);
            s6.f52428g.c(Boolean.valueOf(z5), "Timed out waiting for handle get user properties, includeInternal");
            return Collections.EMPTY_MAP;
        }
        C5263f c5263f = new C5263f(list.size());
        for (zzpl zzplVar : list) {
            Object f6 = zzplVar.f();
            if (f6 != null) {
                c5263f.put(zzplVar.f30839b, f6);
            }
        }
        return c5263f;
    }

    @Override // nc.P0
    public final void k(InterfaceC4422w0 interfaceC4422w0) {
        this.f51775b.O(interfaceC4422w0);
    }

    @Override // nc.P0
    public final void l(String str, String str2, Bundle bundle) {
        O0 o02 = this.f51774a.n;
        C4390i0.l(o02);
        o02.S(str, str2, bundle);
    }

    @Override // nc.P0
    public final List m(String str, String str2) {
        O0 o02 = this.f51775b;
        C4390i0 c4390i0 = (C4390i0) o02.f50144b;
        C4384g0 c4384g0 = c4390i0.f52674h;
        S s6 = c4390i0.f52673g;
        C4390i0.m(c4384g0);
        if (c4384g0.H()) {
            C4390i0.m(s6);
            s6.f52428g.b("Cannot get conditional user properties from analytics worker thread");
            return new ArrayList(0);
        }
        if (f.k()) {
            C4390i0.m(s6);
            s6.f52428g.b("Cannot get conditional user properties from main thread");
            return new ArrayList(0);
        }
        AtomicReference atomicReference = new AtomicReference();
        C4384g0 c4384g02 = c4390i0.f52674h;
        C4390i0.m(c4384g02);
        c4384g02.L(atomicReference, 5000L, "get conditional user properties", new RunnableC0756f0(o02, atomicReference, str, str2));
        List list = (List) atomicReference.get();
        if (list != null) {
            return K1.u0(list);
        }
        C4390i0.m(s6);
        s6.f52428g.c(null, "Timed out waiting for get conditional user properties");
        return new ArrayList();
    }

    @Override // mc.c
    public final Map n(boolean z5) {
        List<zzpl> list;
        O0 o02 = this.f51775b;
        o02.C();
        C4390i0 c4390i0 = (C4390i0) o02.f50144b;
        S s6 = c4390i0.f52673g;
        C4390i0.m(s6);
        Kl.b bVar = s6.f52428g;
        s6.f52434o.b("Getting user properties (FE)");
        C4384g0 c4384g0 = c4390i0.f52674h;
        C4390i0.m(c4384g0);
        if (c4384g0.H()) {
            C4390i0.m(s6);
            bVar.b("Cannot get all user properties from analytics worker thread");
            list = Collections.EMPTY_LIST;
        } else if (f.k()) {
            C4390i0.m(s6);
            bVar.b("Cannot get all user properties from main thread");
            list = Collections.EMPTY_LIST;
        } else {
            AtomicReference atomicReference = new AtomicReference();
            C4390i0.m(c4384g0);
            c4384g0.L(atomicReference, 5000L, "get user properties", new e0(o02, atomicReference, z5));
            List list2 = (List) atomicReference.get();
            if (list2 == null) {
                C4390i0.m(s6);
                bVar.c(Boolean.valueOf(z5), "Timed out waiting for get user properties, includeInternal");
                list = Collections.EMPTY_LIST;
            } else {
                list = list2;
            }
        }
        C5263f c5263f = new C5263f(list.size());
        for (zzpl zzplVar : list) {
            Object f6 = zzplVar.f();
            if (f6 != null) {
                c5263f.put(zzplVar.f30839b, f6);
            }
        }
        return c5263f;
    }

    @Override // mc.c
    public final Boolean o() {
        return this.f51775b.Y();
    }

    @Override // mc.c
    public final Integer p() {
        return this.f51775b.b0();
    }

    @Override // mc.c
    public final String q() {
        return this.f51775b.Z();
    }

    @Override // mc.c
    public final Long r() {
        return this.f51775b.a0();
    }

    @Override // mc.c
    public final Double s() {
        return this.f51775b.c0();
    }

    @Override // nc.P0
    public final String x() {
        Y0 y02 = ((C4390i0) this.f51775b.f50144b).m;
        C4390i0.l(y02);
        V0 v02 = y02.f52526d;
        if (v02 != null) {
            return v02.f52462a;
        }
        return null;
    }

    @Override // nc.P0
    public final long z() {
        K1 k12 = this.f51774a.f52676j;
        C4390i0.k(k12);
        return k12.y0();
    }
}
