package androidx.lifecycle;

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import r.C4674a;
import s.C4750a;
import s.C4753d;

/* renamed from: androidx.lifecycle.z, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1351z extends r {

    /* renamed from: b, reason: collision with root package name */
    public final boolean f21752b;

    /* renamed from: c, reason: collision with root package name */
    public C4750a f21753c = new C4750a();

    /* renamed from: d, reason: collision with root package name */
    public EnumC1343q f21754d;

    /* renamed from: e, reason: collision with root package name */
    public final WeakReference f21755e;

    /* renamed from: f, reason: collision with root package name */
    public int f21756f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f21757g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f21758h;

    /* renamed from: i, reason: collision with root package name */
    public final ArrayList f21759i;

    /* renamed from: j, reason: collision with root package name */
    public final gl.l0 f21760j;

    public C1351z(InterfaceC1349x interfaceC1349x, boolean z5) {
        this.f21752b = z5;
        EnumC1343q enumC1343q = EnumC1343q.f21741b;
        this.f21754d = enumC1343q;
        this.f21759i = new ArrayList();
        this.f21755e = new WeakReference(interfaceC1349x);
        this.f21760j = gl.a0.c(enumC1343q);
    }

    @Override // androidx.lifecycle.r
    public final void a(InterfaceC1348w observer) {
        InterfaceC1347v c1339m;
        InterfaceC1349x interfaceC1349x;
        Intrinsics.d(observer, "observer");
        e("addObserver");
        EnumC1343q enumC1343q = this.f21754d;
        EnumC1343q enumC1343q2 = EnumC1343q.f21740a;
        if (enumC1343q != enumC1343q2) {
            enumC1343q2 = EnumC1343q.f21741b;
        }
        C1350y c1350y = new C1350y();
        Intrinsics.checkNotNull(observer);
        HashMap hashMap = B.f21653a;
        boolean z5 = observer instanceof InterfaceC1347v;
        boolean z6 = observer instanceof DefaultLifecycleObserver;
        if (z5 && z6) {
            c1339m = new C1334h((DefaultLifecycleObserver) observer, (InterfaceC1347v) observer);
        } else if (z6) {
            c1339m = new C1334h((DefaultLifecycleObserver) observer, null);
        } else if (z5) {
            c1339m = (InterfaceC1347v) observer;
        } else {
            Class<?> cls = observer.getClass();
            if (B.b(cls) == 2) {
                Object obj = B.f21654b.get(cls);
                Intrinsics.checkNotNull(obj);
                List list = (List) obj;
                if (list.size() == 1) {
                    B.a((Constructor) list.get(0), observer);
                    Intrinsics.d(null, "generatedAdapter");
                    throw null;
                }
                int size = list.size();
                InterfaceC1336j[] interfaceC1336jArr = new InterfaceC1336j[size];
                for (int i10 = 0; i10 < size; i10++) {
                    B.a((Constructor) list.get(i10), observer);
                    interfaceC1336jArr[i10] = null;
                }
                c1339m = new C1332f(interfaceC1336jArr);
            } else {
                c1339m = new C1339m(observer);
            }
        }
        c1350y.f21751b = c1339m;
        c1350y.f21750a = enumC1343q2;
        if (((C1350y) this.f21753c.n(observer, c1350y)) == null && (interfaceC1349x = (InterfaceC1349x) this.f21755e.get()) != null) {
            boolean z10 = this.f21756f != 0 || this.f21757g;
            EnumC1343q d7 = d(observer);
            this.f21756f++;
            while (c1350y.f21750a.compareTo(d7) < 0 && this.f21753c.f54702e.containsKey(observer)) {
                EnumC1343q enumC1343q3 = c1350y.f21750a;
                ArrayList arrayList = this.f21759i;
                arrayList.add(enumC1343q3);
                C1340n c1340n = EnumC1342p.Companion;
                EnumC1343q state = c1350y.f21750a;
                c1340n.getClass();
                Intrinsics.d(state, "state");
                int ordinal = state.ordinal();
                EnumC1342p enumC1342p = ordinal != 1 ? ordinal != 2 ? ordinal != 3 ? null : EnumC1342p.ON_RESUME : EnumC1342p.ON_START : EnumC1342p.ON_CREATE;
                if (enumC1342p == null) {
                    throw new IllegalStateException("no event up from " + c1350y.f21750a);
                }
                c1350y.a(interfaceC1349x, enumC1342p);
                arrayList.remove(arrayList.size() - 1);
                d7 = d(observer);
            }
            if (!z10) {
                i();
            }
            this.f21756f--;
        }
    }

    @Override // androidx.lifecycle.r
    public final EnumC1343q b() {
        return this.f21754d;
    }

    @Override // androidx.lifecycle.r
    public final void c(InterfaceC1348w observer) {
        Intrinsics.d(observer, "observer");
        e("removeObserver");
        this.f21753c.r(observer);
    }

    public final EnumC1343q d(InterfaceC1348w interfaceC1348w) {
        HashMap hashMap = this.f21753c.f54702e;
        C4753d c4753d = hashMap.containsKey(interfaceC1348w) ? ((C4753d) hashMap.get(interfaceC1348w)).f54706d : null;
        EnumC1343q enumC1343q = c4753d != null ? ((C1350y) c4753d.f54704b).f21750a : null;
        ArrayList arrayList = this.f21759i;
        EnumC1343q enumC1343q2 = arrayList.isEmpty() ? null : (EnumC1343q) j0.f.d(1, arrayList);
        EnumC1343q state1 = this.f21754d;
        Intrinsics.d(state1, "state1");
        if (enumC1343q == null || enumC1343q.compareTo(state1) >= 0) {
            enumC1343q = state1;
        }
        return (enumC1343q2 == null || enumC1343q2.compareTo(enumC1343q) >= 0) ? enumC1343q : enumC1343q2;
    }

    public final void e(String str) {
        if (this.f21752b) {
            C4674a.Z().f54419b.getClass();
            if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
                throw new IllegalStateException(A.B.m("Method ", str, " must be called on the main thread").toString());
            }
        }
    }

    public final void f(EnumC1342p event) {
        Intrinsics.d(event, "event");
        e("handleLifecycleEvent");
        g(event.a());
    }

    public final void g(EnumC1343q next) {
        if (this.f21754d == next) {
            return;
        }
        InterfaceC1349x interfaceC1349x = (InterfaceC1349x) this.f21755e.get();
        EnumC1343q current = this.f21754d;
        Intrinsics.d(current, "current");
        Intrinsics.d(next, "next");
        if (current == EnumC1343q.f21741b && next == EnumC1343q.f21740a) {
            throw new IllegalStateException(("State must be at least '" + EnumC1343q.f21742c + "' to be moved to '" + next + "' in component " + interfaceC1349x).toString());
        }
        EnumC1343q enumC1343q = EnumC1343q.f21740a;
        if (current == enumC1343q && current != next) {
            throw new IllegalStateException(("State is '" + enumC1343q + "' and cannot be moved to `" + next + "` in component " + interfaceC1349x).toString());
        }
        this.f21754d = next;
        if (this.f21757g || this.f21756f != 0) {
            this.f21758h = true;
            return;
        }
        this.f21757g = true;
        i();
        this.f21757g = false;
        if (this.f21754d == enumC1343q) {
            this.f21753c = new C4750a();
        }
    }

    public final void h(EnumC1343q state) {
        Intrinsics.d(state, "state");
        e("setCurrentState");
        g(state);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0030, code lost:
    
        r8.f21758h = false;
        r8.f21760j.i(r8.f21754d);
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0039, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void i() {
        /*
            Method dump skipped, instructions count: 387
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.lifecycle.C1351z.i():void");
    }
}
