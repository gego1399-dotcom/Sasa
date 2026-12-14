package S0;

import Q0.C0709o;
import android.content.Context;
import android.os.DeadObjectException;
import android.os.RemoteException;
import android.util.Log;
import androidx.media3.exoplayer.scheduler.Requirements;
import androidx.recyclerview.widget.C1352a;
import androidx.recyclerview.widget.C1357c0;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.internal.auth.AbstractC2083t;
import com.google.common.util.concurrent.ListenableFuture;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executor;
import o2.BinderC4487l;
import o2.C4478c;
import o2.C4480e;
import o2.C4483h;
import o2.InterfaceC4482g;
import y.C5253K;

/* loaded from: classes3.dex */
public final class C0 implements InterfaceC4482g {

    /* renamed from: a, reason: collision with root package name */
    public int f14636a;

    /* renamed from: b, reason: collision with root package name */
    public Object f14637b = new C0709o[32];

    /* renamed from: c, reason: collision with root package name */
    public Object f14638c = new float[32];

    /* renamed from: d, reason: collision with root package name */
    public Object f14639d = new byte[32];

    /* renamed from: e, reason: collision with root package name */
    public Object f14640e;

    /* renamed from: f, reason: collision with root package name */
    public Object f14641f;

    public C0() {
        C5253K c5253k = y.T.f57899a;
        this.f14640e = new C5253K();
        this.f14641f = new C5253K();
    }

    @Override // o2.InterfaceC4482g
    public boolean a() {
        return true;
    }

    public boolean b(int i10) {
        ArrayList arrayList = (ArrayList) this.f14639d;
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            C1352a c1352a = (C1352a) arrayList.get(i11);
            int i12 = c1352a.f22206a;
            if (i12 != 8) {
                if (i12 == 1) {
                    int i13 = c1352a.f22207b;
                    int i14 = c1352a.f22209d + i13;
                    while (i13 < i14) {
                        if (o(i13, i11 + 1) == i10) {
                            return true;
                        }
                        i13++;
                    }
                } else {
                    continue;
                }
            } else {
                if (o(c1352a.f22209d, i11 + 1) == i10) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // o2.InterfaceC4482g
    public void c(Executor executor, Qf.g gVar) {
        if (((HashMap) this.f14641f).putIfAbsent(gVar, executor) != null) {
            throw new IllegalStateException("Termination callback already registered");
        }
    }

    @Override // o2.InterfaceC4482g
    public void close() {
        try {
            ((Xl.b) ((Xl.d) this.f14639d)).E0();
        } catch (DeadObjectException e10) {
            r(e10);
        } catch (RemoteException e11) {
            e = e11;
            Log.e("IsolateUsableState", "Exception was thrown during close()", e);
            r(e);
        } catch (RuntimeException e12) {
            e = e12;
            Log.e("IsolateUsableState", "Exception was thrown during close()", e);
            r(e);
        }
        f(new C4483h("isolate closed"));
    }

    @Override // o2.InterfaceC4482g
    public void d(Qf.g gVar) {
        synchronized (this.f14638c) {
            ((HashMap) this.f14641f).remove(gVar);
        }
    }

    @Override // o2.InterfaceC4482g
    public void e() {
        try {
            ((Xl.b) ((Xl.d) this.f14639d)).H0(null);
        } catch (DeadObjectException e10) {
            r(e10);
        } catch (RemoteException e11) {
            e = e11;
            r(e);
            throw AbstractC2083t.r(e);
        } catch (RuntimeException e12) {
            e = e12;
            r(e);
            throw AbstractC2083t.r(e);
        }
    }

    public void f(C4483h c4483h) {
        Set set;
        synchronized (this.f14638c) {
            set = (Set) this.f14640e;
            this.f14640e = Collections.EMPTY_SET;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((v1.i) it.next()).b(c4483h);
        }
    }

    public void g() {
        int a2 = ((Requirements) this.f14639d).a((Context) this.f14637b);
        if (this.f14636a != a2) {
            this.f14636a = a2;
            V2.n nVar = (V2.n) ((Ch.d) this.f14638c).f2728b;
            if (nVar.f16514h != a2) {
                nVar.f16514h = a2;
                nVar.f16510d++;
                nVar.f16508b.obtainMessage(3, a2, 0).sendToTarget();
            }
            boolean d7 = nVar.d();
            Iterator it = nVar.f16509c.iterator();
            if (it.hasNext()) {
                throw Rh.C.h(it);
            }
            if (d7) {
                nVar.a();
            }
        }
    }

    public void h() {
        ArrayList arrayList = (ArrayList) this.f14639d;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((C1357c0) this.f14640e).a((C1352a) arrayList.get(i10));
        }
        v(arrayList);
        this.f14636a = 0;
    }

    public void i() {
        C1357c0 c1357c0 = (C1357c0) this.f14640e;
        h();
        ArrayList arrayList = (ArrayList) this.f14638c;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            C1352a c1352a = (C1352a) arrayList.get(i10);
            int i11 = c1352a.f22206a;
            if (i11 == 1) {
                c1357c0.a(c1352a);
                c1357c0.d(c1352a.f22207b, c1352a.f22209d);
            } else if (i11 == 2) {
                c1357c0.a(c1352a);
                int i12 = c1352a.f22207b;
                int i13 = c1352a.f22209d;
                RecyclerView recyclerView = c1357c0.f22220a;
                recyclerView.Q(i12, i13, true);
                recyclerView.f22123Z0 = true;
                recyclerView.f22120W0.f21948c += i13;
            } else if (i11 == 4) {
                c1357c0.a(c1352a);
                c1357c0.c(c1352a.f22207b, c1352a.f22209d, c1352a.f22208c);
            } else if (i11 == 8) {
                c1357c0.a(c1352a);
                c1357c0.e(c1352a.f22207b, c1352a.f22209d);
            }
        }
        v(arrayList);
        this.f14636a = 0;
    }

    @Override // o2.InterfaceC4482g
    public void j(Executor executor, Ch.d dVar) {
        try {
            ((Xl.b) ((Xl.d) this.f14639d)).H0(new BinderC4487l(executor, dVar));
        } catch (DeadObjectException e10) {
            r(e10);
        } catch (RemoteException e11) {
            e = e11;
            r(e);
            throw AbstractC2083t.r(e);
        } catch (RuntimeException e12) {
            e = e12;
            r(e);
            throw AbstractC2083t.r(e);
        }
    }

    @Override // o2.InterfaceC4482g
    public void k(o2.v vVar) {
        f(vVar.a());
        ((HashMap) this.f14641f).forEach(new com.oppwa.mobile.connect.utils.g(3, vVar));
    }

    public void l(C1352a c1352a) {
        int i10;
        Q1.e eVar = (Q1.e) this.f14637b;
        int i11 = c1352a.f22206a;
        if (i11 == 1 || i11 == 8) {
            throw new IllegalArgumentException("should not dispatch add or move for pre layout");
        }
        int x10 = x(c1352a.f22207b, i11);
        int i12 = c1352a.f22207b;
        int i13 = c1352a.f22206a;
        if (i13 == 2) {
            i10 = 0;
        } else {
            if (i13 != 4) {
                throw new IllegalArgumentException("op should be remove or update." + c1352a);
            }
            i10 = 1;
        }
        int i14 = 1;
        for (int i15 = 1; i15 < c1352a.f22209d; i15++) {
            int x11 = x((i10 * i15) + c1352a.f22207b, c1352a.f22206a);
            int i16 = c1352a.f22206a;
            if (i16 == 2 ? x11 != x10 : !(i16 == 4 && x11 == x10 + 1)) {
                C1352a s6 = s(c1352a.f22208c, i16, x10, i14);
                m(s6, i12);
                s6.f22208c = null;
                eVar.a(s6);
                if (c1352a.f22206a == 4) {
                    i12 += i14;
                }
                i14 = 1;
                x10 = x11;
            } else {
                i14++;
            }
        }
        Object obj = c1352a.f22208c;
        c1352a.f22208c = null;
        eVar.a(c1352a);
        if (i14 > 0) {
            C1352a s10 = s(obj, c1352a.f22206a, x10, i14);
            m(s10, i12);
            s10.f22208c = null;
            eVar.a(s10);
        }
    }

    public void m(C1352a c1352a, int i10) {
        C1357c0 c1357c0 = (C1357c0) this.f14640e;
        c1357c0.a(c1352a);
        int i11 = c1352a.f22206a;
        if (i11 != 2) {
            if (i11 != 4) {
                throw new IllegalArgumentException("only remove and update ops can be dispatched in first pass");
            }
            c1357c0.c(i10, c1352a.f22209d, c1352a.f22208c);
        } else {
            int i12 = c1352a.f22209d;
            RecyclerView recyclerView = c1357c0.f22220a;
            recyclerView.Q(i10, i12, true);
            recyclerView.f22123Z0 = true;
            recyclerView.f22120W0.f21948c += i12;
        }
    }

    @Override // o2.InterfaceC4482g
    public ListenableFuture n(String str) {
        o2.r rVar = ((o2.o) this.f14637b).f53373c;
        rVar.getClass();
        if (!rVar.f53389i.contains("JS_FEATURE_EVALUATE_WITHOUT_TRANSACTION_LIMIT")) {
            return Vb.c.B(new io.sentry.android.core.w0(5, this, str));
        }
        return Vb.c.B(new io.sentry.android.core.w0(6, this, str.getBytes(StandardCharsets.UTF_8)));
    }

    public int o(int i10, int i11) {
        ArrayList arrayList = (ArrayList) this.f14639d;
        int size = arrayList.size();
        while (i11 < size) {
            C1352a c1352a = (C1352a) arrayList.get(i11);
            int i12 = c1352a.f22206a;
            if (i12 == 8) {
                int i13 = c1352a.f22207b;
                if (i13 == i10) {
                    i10 = c1352a.f22209d;
                } else {
                    if (i13 < i10) {
                        i10--;
                    }
                    if (c1352a.f22209d <= i10) {
                        i10++;
                    }
                }
            } else {
                int i14 = c1352a.f22207b;
                if (i14 > i10) {
                    continue;
                } else if (i12 == 2) {
                    int i15 = c1352a.f22209d;
                    if (i10 < i14 + i15) {
                        return -1;
                    }
                    i10 -= i15;
                } else if (i12 == 1) {
                    i10 += c1352a.f22209d;
                }
            }
            i11++;
        }
        return i10;
    }

    public void p(v1.i iVar, int i10, String str) {
        if (i10 == 0) {
            iVar.b(new C4480e(str));
            return;
        }
        if (i10 == 1) {
            o2.v vVar = new o2.v(3, str);
            ((o2.o) this.f14637b).c(vVar);
            iVar.b(vVar.a());
        } else {
            if (i10 == 2) {
                iVar.b(new C4478c(str));
                return;
            }
            iVar.b(new o2.m("Unknown error: code " + i10 + ": " + str));
        }
    }

    public boolean q() {
        return ((ArrayList) this.f14638c).size() > 0;
    }

    public o2.v r(Exception exc) {
        o2.o oVar = (o2.o) this.f14637b;
        oVar.f53373c.d(exc);
        o2.v d7 = oVar.d();
        Objects.requireNonNull(d7);
        return d7;
    }

    public C1352a s(Object obj, int i10, int i11, int i12) {
        C1352a c1352a = (C1352a) ((Q1.e) this.f14637b).b();
        if (c1352a != null) {
            c1352a.f22206a = i10;
            c1352a.f22207b = i11;
            c1352a.f22209d = i12;
            c1352a.f22208c = obj;
            return c1352a;
        }
        C1352a c1352a2 = new C1352a();
        c1352a2.f22206a = i10;
        c1352a2.f22207b = i11;
        c1352a2.f22209d = i12;
        c1352a2.f22208c = obj;
        return c1352a2;
    }

    public void t(C1352a c1352a) {
        C1357c0 c1357c0 = (C1357c0) this.f14640e;
        ((ArrayList) this.f14639d).add(c1352a);
        int i10 = c1352a.f22206a;
        if (i10 == 1) {
            c1357c0.d(c1352a.f22207b, c1352a.f22209d);
            return;
        }
        if (i10 == 2) {
            int i11 = c1352a.f22207b;
            int i12 = c1352a.f22209d;
            RecyclerView recyclerView = c1357c0.f22220a;
            recyclerView.Q(i11, i12, false);
            recyclerView.f22123Z0 = true;
            return;
        }
        if (i10 == 4) {
            c1357c0.c(c1352a.f22207b, c1352a.f22209d, c1352a.f22208c);
        } else if (i10 == 8) {
            c1357c0.e(c1352a.f22207b, c1352a.f22209d);
        } else {
            throw new IllegalArgumentException("Unknown update op type for " + c1352a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x00e3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x00b1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0015 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0138 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x012b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0111  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void u() {
        /*
            Method dump skipped, instructions count: 704
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: S0.C0.u():void");
    }

    public void v(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            C1352a c1352a = (C1352a) arrayList.get(i10);
            c1352a.f22208c = null;
            ((Q1.e) this.f14637b).a(c1352a);
        }
        arrayList.clear();
    }

    public void w(v1.i iVar) {
        synchronized (this.f14638c) {
            ((Set) this.f14640e).remove(iVar);
        }
    }

    public int x(int i10, int i11) {
        int i12;
        int i13;
        Q1.e eVar = (Q1.e) this.f14637b;
        ArrayList arrayList = (ArrayList) this.f14639d;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            C1352a c1352a = (C1352a) arrayList.get(size);
            int i14 = c1352a.f22206a;
            if (i14 == 8) {
                int i15 = c1352a.f22207b;
                int i16 = c1352a.f22209d;
                if (i15 < i16) {
                    i13 = i15;
                    i12 = i16;
                } else {
                    i12 = i15;
                    i13 = i16;
                }
                if (i10 < i13 || i10 > i12) {
                    if (i10 < i15) {
                        if (i11 == 1) {
                            c1352a.f22207b = i15 + 1;
                            c1352a.f22209d = i16 + 1;
                        } else if (i11 == 2) {
                            c1352a.f22207b = i15 - 1;
                            c1352a.f22209d = i16 - 1;
                        }
                    }
                } else if (i13 == i15) {
                    if (i11 == 1) {
                        c1352a.f22209d = i16 + 1;
                    } else if (i11 == 2) {
                        c1352a.f22209d = i16 - 1;
                    }
                    i10++;
                } else {
                    if (i11 == 1) {
                        c1352a.f22207b = i15 + 1;
                    } else if (i11 == 2) {
                        c1352a.f22207b = i15 - 1;
                    }
                    i10--;
                }
            } else {
                int i17 = c1352a.f22207b;
                if (i17 <= i10) {
                    if (i14 == 1) {
                        i10 -= c1352a.f22209d;
                    } else if (i14 == 2) {
                        i10 += c1352a.f22209d;
                    }
                } else if (i11 == 1) {
                    c1352a.f22207b = i17 + 1;
                } else if (i11 == 2) {
                    c1352a.f22207b = i17 - 1;
                }
            }
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            C1352a c1352a2 = (C1352a) arrayList.get(size2);
            if (c1352a2.f22206a == 8) {
                int i18 = c1352a2.f22209d;
                if (i18 == c1352a2.f22207b || i18 < 0) {
                    arrayList.remove(size2);
                    c1352a2.f22208c = null;
                    eVar.a(c1352a2);
                }
            } else if (c1352a2.f22209d <= 0) {
                arrayList.remove(size2);
                c1352a2.f22208c = null;
                eVar.a(c1352a2);
            }
        }
        return i10;
    }
}
