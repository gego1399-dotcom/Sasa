package V3;

import T0.b1;
import Uj.o0;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.lifecycle.EnumC1343q;
import androidx.lifecycle.InterfaceC1349x;
import androidx.lifecycle.m0;
import androidx.navigation.NavBackStackEntryState;
import fl.EnumC3320a;
import gl.C3434V;
import gl.C3438Z;
import gl.l0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* renamed from: V3.u, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC0990u {

    /* renamed from: A, reason: collision with root package name */
    public int f16708A;

    /* renamed from: B, reason: collision with root package name */
    public final ArrayList f16709B;

    /* renamed from: C, reason: collision with root package name */
    public final Lazy f16710C;

    /* renamed from: D, reason: collision with root package name */
    public final C3438Z f16711D;

    /* renamed from: a, reason: collision with root package name */
    public final Context f16712a;

    /* renamed from: b, reason: collision with root package name */
    public final Activity f16713b;

    /* renamed from: c, reason: collision with root package name */
    public H f16714c;

    /* renamed from: d, reason: collision with root package name */
    public Bundle f16715d;

    /* renamed from: e, reason: collision with root package name */
    public Parcelable[] f16716e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f16717f;

    /* renamed from: g, reason: collision with root package name */
    public final kotlin.collections.m f16718g;

    /* renamed from: h, reason: collision with root package name */
    public final l0 f16719h;

    /* renamed from: i, reason: collision with root package name */
    public final l0 f16720i;

    /* renamed from: j, reason: collision with root package name */
    public final C3434V f16721j;

    /* renamed from: k, reason: collision with root package name */
    public final LinkedHashMap f16722k;

    /* renamed from: l, reason: collision with root package name */
    public final LinkedHashMap f16723l;
    public final LinkedHashMap m;
    public final LinkedHashMap n;

    /* renamed from: o, reason: collision with root package name */
    public InterfaceC1349x f16724o;

    /* renamed from: p, reason: collision with root package name */
    public C0992w f16725p;

    /* renamed from: q, reason: collision with root package name */
    public final CopyOnWriteArrayList f16726q;

    /* renamed from: r, reason: collision with root package name */
    public EnumC1343q f16727r;

    /* renamed from: s, reason: collision with root package name */
    public final b1 f16728s;

    /* renamed from: t, reason: collision with root package name */
    public final C0988s f16729t;
    public final boolean u;

    /* renamed from: v, reason: collision with root package name */
    public final Z f16730v;

    /* renamed from: w, reason: collision with root package name */
    public final LinkedHashMap f16731w;

    /* renamed from: x, reason: collision with root package name */
    public Lambda f16732x;

    /* renamed from: y, reason: collision with root package name */
    public C0986p f16733y;

    /* renamed from: z, reason: collision with root package name */
    public final LinkedHashMap f16734z;

    public AbstractC0990u(Context context) {
        Object obj;
        Intrinsics.d(context, "context");
        this.f16712a = context;
        Iterator it = al.m.k2(C0972b.f16645e, context).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            } else {
                obj = it.next();
                if (((Context) obj) instanceof Activity) {
                    break;
                }
            }
        }
        this.f16713b = (Activity) obj;
        this.f16718g = new kotlin.collections.m();
        this.f16719h = gl.a0.c(CollectionsKt.emptyList());
        l0 c2 = gl.a0.c(CollectionsKt.emptyList());
        this.f16720i = c2;
        this.f16721j = new C3434V(c2);
        this.f16722k = new LinkedHashMap();
        this.f16723l = new LinkedHashMap();
        this.m = new LinkedHashMap();
        this.n = new LinkedHashMap();
        this.f16726q = new CopyOnWriteArrayList();
        this.f16727r = EnumC1343q.f21741b;
        this.f16728s = new b1(1, this);
        this.f16729t = new C0988s(0, this);
        this.u = true;
        Z z5 = new Z();
        this.f16730v = z5;
        this.f16731w = new LinkedHashMap();
        this.f16734z = new LinkedHashMap();
        z5.a(new K(z5));
        z5.a(new C0973c(this.f16712a));
        this.f16709B = new ArrayList();
        this.f16710C = LazyKt.lazy(new o0(1, this));
        this.f16711D = gl.a0.b(1, 0, EnumC3320a.f44790b, 2);
    }

    public static E d(E e10, int i10, boolean z5, E e11) {
        H h6;
        Intrinsics.d(e10, "<this>");
        if (e10.f16579f == i10 && (e11 == null || (Intrinsics.areEqual(e10, e11) && Intrinsics.areEqual(e10.f16575b, e11.f16575b)))) {
            return e10;
        }
        if (e10 instanceof H) {
            h6 = (H) e10;
        } else {
            h6 = e10.f16575b;
            Intrinsics.checkNotNull(h6);
        }
        return h6.t(i10, h6, z5, e11);
    }

    public static void k(AbstractC0990u abstractC0990u, Object route, O o3, int i10) {
        if ((i10 & 2) != 0) {
            o3 = null;
        }
        abstractC0990u.getClass();
        Intrinsics.d(route, "route");
        abstractC0990u.getClass();
        Class<?> cls = route.getClass();
        kotlin.jvm.internal.x xVar = kotlin.jvm.internal.w.f50902a;
        E d7 = d(abstractC0990u.f(), X3.d.c(r0.m.i(xVar.b(cls))), true, null);
        if (d7 == null) {
            throw new IllegalArgumentException(("Destination with route " + xVar.b(route.getClass()).v() + " cannot be found in navigation graph " + abstractC0990u.f16714c).toString());
        }
        Map y6 = kotlin.collections.y.y(d7.f16578e);
        LinkedHashMap linkedHashMap = new LinkedHashMap(kotlin.collections.z.l(y6.size()));
        for (Map.Entry entry : y6.entrySet()) {
            linkedHashMap.put(entry.getKey(), ((C0978h) entry.getValue()).f16659a);
        }
        String route2 = X3.d.d(route, linkedHashMap);
        Intrinsics.d(route2, "route");
        if (abstractC0990u.f16714c == null) {
            throw new IllegalArgumentException(("Cannot navigate to " + route2 + ". Navigation graph has not been set for NavController " + abstractC0990u + '.').toString());
        }
        H h6 = abstractC0990u.h(abstractC0990u.f16718g);
        C x10 = h6.x(route2, true, h6);
        if (x10 == null) {
            StringBuilder v10 = Rh.C.v("Navigation destination that matches route ", route2, " cannot be found in the navigation graph ");
            v10.append(abstractC0990u.f16714c);
            throw new IllegalArgumentException(v10.toString());
        }
        E e10 = x10.f16566a;
        Bundle f6 = e10.f(x10.f16567b);
        if (f6 == null) {
            f6 = new Bundle();
        }
        Intent intent = new Intent();
        int i11 = E.f16573i;
        String str = e10.f16580g;
        Uri parse = Uri.parse(str != null ? "android-app://androidx.navigation/".concat(str) : "");
        Intrinsics.a(parse, "Uri.parse(this)");
        intent.setDataAndType(parse, null);
        intent.setAction(null);
        f6.putParcelable("android-support-nav:controller:deepLinkIntent", intent);
        abstractC0990u.j(e10, f6, o3);
    }

    public static /* synthetic */ void o(AbstractC0990u abstractC0990u, C0983m c0983m) {
        abstractC0990u.n(c0983m, false, new kotlin.collections.m());
    }

    public final void a(E e10, Bundle bundle, C0983m c0983m, List list) {
        Object obj;
        Object obj2;
        E e11 = c0983m.f16670b;
        boolean z5 = e11 instanceof InterfaceC0976f;
        kotlin.collections.m mVar = this.f16718g;
        if (!z5) {
            while (!mVar.isEmpty() && (((C0983m) mVar.last()).f16670b instanceof InterfaceC0976f) && m(((C0983m) mVar.last()).f16670b.f16579f, true, false)) {
            }
        }
        kotlin.collections.m mVar2 = new kotlin.collections.m();
        boolean z6 = e10 instanceof H;
        Context context = this.f16712a;
        Object obj3 = null;
        if (z6) {
            E e12 = e11;
            do {
                Intrinsics.checkNotNull(e12);
                e12 = e12.f16575b;
                if (e12 != null) {
                    ListIterator listIterator = list.listIterator(list.size());
                    while (true) {
                        if (listIterator.hasPrevious()) {
                            obj2 = listIterator.previous();
                            if (Intrinsics.areEqual(((C0983m) obj2).f16670b, e12)) {
                                break;
                            }
                        } else {
                            obj2 = null;
                            break;
                        }
                    }
                    C0983m c0983m2 = (C0983m) obj2;
                    if (c0983m2 == null) {
                        c0983m2 = V2.f.j(context, e12, bundle, g(), this.f16725p);
                    }
                    mVar2.addFirst(c0983m2);
                    if (!mVar.isEmpty() && ((C0983m) mVar.last()).f16670b == e12) {
                        o(this, (C0983m) mVar.last());
                    }
                }
                if (e12 == null) {
                    break;
                }
            } while (e12 != e10);
        }
        E e13 = mVar2.isEmpty() ? e11 : ((C0983m) mVar2.first()).f16670b;
        while (e13 != null && c(e13.f16579f, e13) != e13) {
            e13 = e13.f16575b;
            if (e13 != null) {
                Bundle bundle2 = (bundle == null || !bundle.isEmpty()) ? bundle : null;
                ListIterator listIterator2 = list.listIterator(list.size());
                while (true) {
                    if (listIterator2.hasPrevious()) {
                        obj = listIterator2.previous();
                        if (Intrinsics.areEqual(((C0983m) obj).f16670b, e13)) {
                            break;
                        }
                    } else {
                        obj = null;
                        break;
                    }
                }
                C0983m c0983m3 = (C0983m) obj;
                if (c0983m3 == null) {
                    c0983m3 = V2.f.j(context, e13, e13.f(bundle2), g(), this.f16725p);
                }
                mVar2.addFirst(c0983m3);
            }
        }
        if (!mVar2.isEmpty()) {
            e11 = ((C0983m) mVar2.first()).f16670b;
        }
        while (!mVar.isEmpty() && (((C0983m) mVar.last()).f16670b instanceof H)) {
            E e14 = ((C0983m) mVar.last()).f16670b;
            Intrinsics.b(e14, "null cannot be cast to non-null type androidx.navigation.NavGraph");
            if (((H) e14).f16591j.c(e11.f16579f) != null) {
                break;
            } else {
                o(this, (C0983m) mVar.last());
            }
        }
        C0983m c0983m4 = (C0983m) mVar.t();
        if (c0983m4 == null) {
            c0983m4 = (C0983m) mVar2.t();
        }
        if (!Intrinsics.areEqual(c0983m4 != null ? c0983m4.f16670b : null, this.f16714c)) {
            ListIterator listIterator3 = list.listIterator(list.size());
            while (true) {
                if (!listIterator3.hasPrevious()) {
                    break;
                }
                Object previous = listIterator3.previous();
                E e15 = ((C0983m) previous).f16670b;
                H h6 = this.f16714c;
                Intrinsics.checkNotNull(h6);
                if (Intrinsics.areEqual(e15, h6)) {
                    obj3 = previous;
                    break;
                }
            }
            C0983m c0983m5 = (C0983m) obj3;
            if (c0983m5 == null) {
                H h10 = this.f16714c;
                Intrinsics.checkNotNull(h10);
                H h11 = this.f16714c;
                Intrinsics.checkNotNull(h11);
                c0983m5 = V2.f.j(context, h10, h11.f(bundle), g(), this.f16725p);
            }
            mVar2.addFirst(c0983m5);
        }
        Iterator it = mVar2.iterator();
        while (it.hasNext()) {
            C0983m c0983m6 = (C0983m) it.next();
            Object obj4 = this.f16731w.get(this.f16730v.b(c0983m6.f16670b.f16574a));
            if (obj4 == null) {
                throw new IllegalStateException(A.B.q(new StringBuilder("NavigatorBackStack for "), e10.f16574a, " should already be created").toString());
            }
            ((C0985o) obj4).a(c0983m6);
        }
        mVar.addAll(mVar2);
        mVar.addLast(c0983m);
        for (C0983m c0983m7 : CollectionsKt.plus(mVar2, c0983m)) {
            H h12 = c0983m7.f16670b.f16575b;
            if (h12 != null) {
                i(c0983m7, e(h12.f16579f));
            }
        }
    }

    public final boolean b() {
        kotlin.collections.m mVar;
        while (true) {
            mVar = this.f16718g;
            if (mVar.isEmpty() || !(((C0983m) mVar.last()).f16670b instanceof H)) {
                break;
            }
            o(this, (C0983m) mVar.last());
        }
        C0983m c0983m = (C0983m) mVar.x();
        ArrayList arrayList = this.f16709B;
        if (c0983m != null) {
            arrayList.add(c0983m);
        }
        this.f16708A++;
        s();
        int i10 = this.f16708A - 1;
        this.f16708A = i10;
        if (i10 == 0) {
            ArrayList I02 = CollectionsKt.I0(arrayList);
            arrayList.clear();
            Iterator it = I02.iterator();
            while (it.hasNext()) {
                C0983m c0983m2 = (C0983m) it.next();
                Iterator it2 = this.f16726q.iterator();
                if (it2.hasNext()) {
                    if (it2.next() != null) {
                        throw new ClassCastException();
                    }
                    E e10 = c0983m2.f16670b;
                    c0983m2.a();
                    throw null;
                }
                this.f16711D.b(c0983m2);
            }
            ArrayList I03 = CollectionsKt.I0(mVar);
            l0 l0Var = this.f16719h;
            l0Var.getClass();
            l0Var.j(null, I03);
            ArrayList p10 = p();
            l0 l0Var2 = this.f16720i;
            l0Var2.getClass();
            l0Var2.j(null, p10);
        }
        return c0983m != null;
    }

    public final E c(int i10, E e10) {
        E e11;
        H h6 = this.f16714c;
        if (h6 == null) {
            return null;
        }
        Intrinsics.checkNotNull(h6);
        if (h6.f16579f == i10) {
            if (e10 == null) {
                return this.f16714c;
            }
            if (Intrinsics.areEqual(this.f16714c, e10) && e10.f16575b == null) {
                return this.f16714c;
            }
        }
        C0983m c0983m = (C0983m) this.f16718g.x();
        if (c0983m == null || (e11 = c0983m.f16670b) == null) {
            e11 = this.f16714c;
            Intrinsics.checkNotNull(e11);
        }
        return d(e11, i10, false, e10);
    }

    public final C0983m e(int i10) {
        Object obj;
        kotlin.collections.m mVar = this.f16718g;
        ListIterator listIterator = mVar.listIterator(mVar.f());
        while (true) {
            if (!listIterator.hasPrevious()) {
                obj = null;
                break;
            }
            obj = listIterator.previous();
            if (((C0983m) obj).f16670b.f16579f == i10) {
                break;
            }
        }
        C0983m c0983m = (C0983m) obj;
        if (c0983m != null) {
            return c0983m;
        }
        StringBuilder l10 = j0.f.l(i10, "No destination with ID ", " is on the NavController's back stack. The current destination is ");
        C0983m c0983m2 = (C0983m) mVar.x();
        l10.append(c0983m2 != null ? c0983m2.f16670b : null);
        throw new IllegalArgumentException(l10.toString().toString());
    }

    public final H f() {
        H h6 = this.f16714c;
        if (h6 == null) {
            throw new IllegalStateException("You must call setGraph() before calling getGraph()");
        }
        Intrinsics.b(h6, "null cannot be cast to non-null type androidx.navigation.NavGraph");
        return h6;
    }

    public final EnumC1343q g() {
        return this.f16724o == null ? EnumC1343q.f21742c : this.f16727r;
    }

    public final H h(kotlin.collections.m mVar) {
        E e10;
        C0983m c0983m = (C0983m) mVar.x();
        if (c0983m == null || (e10 = c0983m.f16670b) == null) {
            e10 = this.f16714c;
            Intrinsics.checkNotNull(e10);
        }
        if (e10 instanceof H) {
            return (H) e10;
        }
        H h6 = e10.f16575b;
        Intrinsics.checkNotNull(h6);
        return h6;
    }

    public final void i(C0983m c0983m, C0983m c0983m2) {
        this.f16722k.put(c0983m, c0983m2);
        LinkedHashMap linkedHashMap = this.f16723l;
        if (linkedHashMap.get(c0983m2) == null) {
            linkedHashMap.put(c0983m2, new AtomicInteger(0));
        }
        Object obj = linkedHashMap.get(c0983m2);
        Intrinsics.checkNotNull(obj);
        ((AtomicInteger) obj).incrementAndGet();
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x01e1, code lost:
    
        r16 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x00f2, code lost:
    
        if (r27.f16579f == r0.f16579f) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00e4, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r15, r13) == false) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00f4, code lost:
    
        r0 = new kotlin.collections.m();
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00fd, code lost:
    
        if (kotlin.collections.CollectionsKt.O(r12) < r14) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00ff, code lost:
    
        r4 = (V3.C0983m) kotlin.collections.CollectionsKt.m0(r12);
        r(r4);
        r17 = new V3.C0983m(r4.f16669a, r4.f16670b, r4.f16670b.f(r28), r4.f16672d, r4.f16673e, r4.f16674f, r4.f16675g);
        r17.f16672d = r4.f16672d;
        r17.b(r4.m);
        r0.addFirst(r17);
        r1 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0140, code lost:
    
        r25 = r1;
        r1 = r0.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x014a, code lost:
    
        if (r1.hasNext() == false) goto L110;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x014c, code lost:
    
        r4 = (V3.C0983m) r1.next();
        r8 = r4.f16670b.f16575b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0156, code lost:
    
        if (r8 == null) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0158, code lost:
    
        i(r4, e(r8.f16579f));
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0161, code lost:
    
        r12.addLast(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0165, code lost:
    
        r0 = r0.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x016d, code lost:
    
        if (r0.hasNext() == false) goto L114;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x016f, code lost:
    
        r1 = (V3.C0983m) r0.next();
        r4 = r11.b(r1.f16670b.f16574a);
        r8 = r1.f16670b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x017f, code lost:
    
        if (r8 == null) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0182, code lost:
    
        r8 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0183, code lost:
    
        if (r8 != null) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0186, code lost:
    
        com.bumptech.glide.c.H(V3.C0972b.n);
        r4.c(r8);
        r4 = r4.b();
        r8 = r4.f16682a;
        r8.lock();
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0197, code lost:
    
        r10 = kotlin.collections.CollectionsKt.I0((java.util.Collection) r4.f16686e.f45566a.getValue());
        r12 = r10.listIterator(r10.size());
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x01b1, code lost:
    
        if (r12.hasPrevious() == false) goto L119;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01c1, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(((V3.C0983m) r12.previous()).f16674f, r1.f16674f) == false) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x01c3, code lost:
    
        r12 = r12.nextIndex();
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x01cb, code lost:
    
        r10.set(r12, r1);
        r1 = r4.f16683b;
        r1.getClass();
        r1.j(null, r10);
        r1 = kotlin.Unit.INSTANCE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x01d9, code lost:
    
        r8.unlock();
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x01ca, code lost:
    
        r12 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x01c8, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01dd, code lost:
    
        r8.unlock();
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x01e0, code lost:
    
        throw r0;
     */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x008a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0227 A[LOOP:1: B:19:0x0221->B:21:0x0227, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x008f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void j(V3.E r27, android.os.Bundle r28, V3.O r29) {
        /*
            Method dump skipped, instructions count: 578
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: V3.AbstractC0990u.j(V3.E, android.os.Bundle, V3.O):void");
    }

    public final void l() {
        kotlin.collections.m mVar = this.f16718g;
        if (mVar.isEmpty()) {
            return;
        }
        C0983m c0983m = (C0983m) mVar.x();
        E e10 = c0983m != null ? c0983m.f16670b : null;
        Intrinsics.checkNotNull(e10);
        if (m(e10.f16579f, true, false)) {
            b();
        }
    }

    public final boolean m(int i10, boolean z5, boolean z6) {
        E e10;
        AbstractC0990u abstractC0990u;
        boolean z10;
        kotlin.collections.m mVar = this.f16718g;
        if (mVar.isEmpty()) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = CollectionsKt.p0(mVar).iterator();
        while (true) {
            if (!it.hasNext()) {
                e10 = null;
                break;
            }
            e10 = ((C0983m) it.next()).f16670b;
            Y b7 = this.f16730v.b(e10.f16574a);
            if (z5 || e10.f16579f != i10) {
                arrayList.add(b7);
            }
            if (e10.f16579f == i10) {
                break;
            }
        }
        if (e10 == null) {
            int i11 = E.f16573i;
            B.a(this.f16712a, i10);
            return false;
        }
        kotlin.jvm.internal.s sVar = new kotlin.jvm.internal.s();
        kotlin.collections.m mVar2 = new kotlin.collections.m();
        Iterator it2 = arrayList.iterator();
        while (true) {
            if (!it2.hasNext()) {
                abstractC0990u = this;
                z10 = z6;
                break;
            }
            Y y6 = (Y) it2.next();
            kotlin.jvm.internal.s sVar2 = new kotlin.jvm.internal.s();
            C0983m c0983m = (C0983m) mVar.last();
            abstractC0990u = this;
            z10 = z6;
            abstractC0990u.f16733y = new C0986p(sVar2, sVar, abstractC0990u, z10, mVar2);
            y6.e(c0983m, z10);
            abstractC0990u.f16733y = null;
            if (!sVar2.f50898a) {
                break;
            }
            z6 = z10;
        }
        if (z10) {
            LinkedHashMap linkedHashMap = abstractC0990u.m;
            if (!z5) {
                al.g gVar = new al.g(new al.v(al.m.k2(C0972b.f16647g, e10), new C0987q(this, 0)));
                while (gVar.hasNext()) {
                    Integer valueOf = Integer.valueOf(((E) gVar.next()).f16579f);
                    NavBackStackEntryState navBackStackEntryState = (NavBackStackEntryState) mVar2.t();
                    linkedHashMap.put(valueOf, navBackStackEntryState != null ? navBackStackEntryState.f21895a : null);
                }
            }
            if (!mVar2.isEmpty()) {
                NavBackStackEntryState navBackStackEntryState2 = (NavBackStackEntryState) mVar2.first();
                int i12 = navBackStackEntryState2.f21896b;
                String str = navBackStackEntryState2.f21895a;
                al.g gVar2 = new al.g(new al.v(al.m.k2(C0972b.f16648h, c(i12, null)), new C0987q(this, 1)));
                while (gVar2.hasNext()) {
                    linkedHashMap.put(Integer.valueOf(((E) gVar2.next()).f16579f), str);
                }
                if (linkedHashMap.values().contains(str)) {
                    abstractC0990u.n.put(str, mVar2);
                }
            }
        }
        t();
        return sVar.f50898a;
    }

    public final void n(C0983m c0983m, boolean z5, kotlin.collections.m mVar) {
        C0992w c0992w;
        C3434V c3434v;
        Set set;
        kotlin.collections.m mVar2 = this.f16718g;
        C0983m c0983m2 = (C0983m) mVar2.last();
        if (!Intrinsics.areEqual(c0983m2, c0983m)) {
            throw new IllegalStateException(("Attempted to pop " + c0983m.f16670b + ", which is not the top of the back stack (" + c0983m2.f16670b + ')').toString());
        }
        CollectionsKt.m0(mVar2);
        C0985o c0985o = (C0985o) this.f16731w.get(this.f16730v.b(c0983m2.f16670b.f16574a));
        boolean z6 = true;
        if ((c0985o == null || (c3434v = c0985o.f16687f) == null || (set = (Set) c3434v.f45566a.getValue()) == null || !set.contains(c0983m2)) && !this.f16723l.containsKey(c0983m2)) {
            z6 = false;
        }
        EnumC1343q enumC1343q = c0983m2.f16676h.f21754d;
        EnumC1343q enumC1343q2 = EnumC1343q.f21742c;
        if (enumC1343q.compareTo(enumC1343q2) >= 0) {
            if (z5) {
                c0983m2.b(enumC1343q2);
                mVar.addFirst(new NavBackStackEntryState(c0983m2));
            }
            if (z6) {
                c0983m2.b(enumC1343q2);
            } else {
                c0983m2.b(EnumC1343q.f21740a);
                r(c0983m2);
            }
        }
        if (z5 || z6 || (c0992w = this.f16725p) == null) {
            return;
        }
        String backStackEntryId = c0983m2.f16674f;
        Intrinsics.d(backStackEntryId, "backStackEntryId");
        m0 m0Var = (m0) c0992w.f16737y.remove(backStackEntryId);
        if (m0Var != null) {
            m0Var.a();
        }
    }

    public final ArrayList p() {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f16731w.values().iterator();
        while (it.hasNext()) {
            Iterable iterable = (Iterable) ((C0985o) it.next()).f16687f.f45566a.getValue();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : iterable) {
                C0983m c0983m = (C0983m) obj;
                if (!arrayList.contains(c0983m) && c0983m.m.compareTo(EnumC1343q.f21743d) < 0) {
                    arrayList2.add(obj);
                }
            }
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, arrayList2);
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = this.f16718g.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            C0983m c0983m2 = (C0983m) next;
            if (!arrayList.contains(c0983m2) && c0983m2.m.compareTo(EnumC1343q.f21743d) >= 0) {
                arrayList3.add(next);
            }
        }
        CollectionsKt__MutableCollectionsKt.addAll(arrayList, arrayList3);
        ArrayList arrayList4 = new ArrayList();
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            Object next2 = it3.next();
            if (!(((C0983m) next2).f16670b instanceof H)) {
                arrayList4.add(next2);
            }
        }
        return arrayList4;
    }

    public final boolean q(int i10, Bundle bundle, O o3) {
        E f6;
        C0983m c0983m;
        E e10;
        Integer valueOf = Integer.valueOf(i10);
        LinkedHashMap linkedHashMap = this.m;
        int i11 = 0;
        if (!linkedHashMap.containsKey(valueOf)) {
            return false;
        }
        String str = (String) linkedHashMap.get(Integer.valueOf(i10));
        CollectionsKt.j0(linkedHashMap.values(), new C0989t(str, i11));
        kotlin.collections.m mVar = (kotlin.collections.m) kotlin.jvm.internal.A.c(this.n).remove(str);
        ArrayList arrayList = new ArrayList();
        C0983m c0983m2 = (C0983m) this.f16718g.x();
        if (c0983m2 == null || (f6 = c0983m2.f16670b) == null) {
            f6 = f();
        }
        if (mVar != null) {
            Iterator it = mVar.iterator();
            while (it.hasNext()) {
                NavBackStackEntryState navBackStackEntryState = (NavBackStackEntryState) it.next();
                E d7 = d(f6, navBackStackEntryState.f21896b, true, null);
                Context context = this.f16712a;
                if (d7 == null) {
                    int i12 = E.f16573i;
                    throw new IllegalStateException(("Restore State failed: destination " + B.a(context, navBackStackEntryState.f21896b) + " cannot be found from the current destination " + f6).toString());
                }
                arrayList.add(navBackStackEntryState.a(context, d7, g(), this.f16725p));
                f6 = d7;
            }
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            if (!(((C0983m) next).f16670b instanceof H)) {
                arrayList3.add(next);
            }
        }
        Iterator it3 = arrayList3.iterator();
        while (it3.hasNext()) {
            C0983m c0983m3 = (C0983m) it3.next();
            List list = (List) CollectionsKt.W(arrayList2);
            if (Intrinsics.areEqual((list == null || (c0983m = (C0983m) CollectionsKt.V(list)) == null || (e10 = c0983m.f16670b) == null) ? null : e10.f16574a, c0983m3.f16670b.f16574a)) {
                list.add(c0983m3);
            } else {
                arrayList2.add(CollectionsKt.f0(c0983m3));
            }
        }
        kotlin.jvm.internal.s sVar = new kotlin.jvm.internal.s();
        Iterator it4 = arrayList2.iterator();
        while (it4.hasNext()) {
            List list2 = (List) it4.next();
            Y b7 = this.f16730v.b(((C0983m) CollectionsKt.J(list2)).f16670b.f16574a);
            this.f16732x = new r(sVar, arrayList, new kotlin.jvm.internal.u(), this, bundle, 0);
            b7.d(list2, o3);
            this.f16732x = null;
        }
        return sVar.f50898a;
    }

    public final void r(C0983m child) {
        Intrinsics.d(child, "child");
        C0983m c0983m = (C0983m) this.f16722k.remove(child);
        if (c0983m == null) {
            return;
        }
        LinkedHashMap linkedHashMap = this.f16723l;
        AtomicInteger atomicInteger = (AtomicInteger) linkedHashMap.get(c0983m);
        Integer valueOf = atomicInteger != null ? Integer.valueOf(atomicInteger.decrementAndGet()) : null;
        if (valueOf != null && valueOf.intValue() == 0) {
            C0985o c0985o = (C0985o) this.f16731w.get(this.f16730v.b(c0983m.f16670b.f16574a));
            if (c0985o != null) {
                c0985o.b(c0983m);
            }
            linkedHashMap.remove(c0983m);
        }
    }

    public final void s() {
        AtomicInteger atomicInteger;
        C3434V c3434v;
        Set set;
        ArrayList I02 = CollectionsKt.I0(this.f16718g);
        if (I02.isEmpty()) {
            return;
        }
        E e10 = ((C0983m) CollectionsKt.V(I02)).f16670b;
        ArrayList arrayList = new ArrayList();
        if (e10 instanceof InterfaceC0976f) {
            Iterator it = CollectionsKt.p0(I02).iterator();
            while (it.hasNext()) {
                E e11 = ((C0983m) it.next()).f16670b;
                arrayList.add(e11);
                if (!(e11 instanceof InterfaceC0976f) && !(e11 instanceof H)) {
                    break;
                }
            }
        }
        HashMap hashMap = new HashMap();
        for (C0983m c0983m : CollectionsKt.p0(I02)) {
            EnumC1343q enumC1343q = c0983m.m;
            E e12 = c0983m.f16670b;
            if (e10 != null && e12.f16579f == e10.f16579f) {
                EnumC1343q enumC1343q2 = EnumC1343q.f21744e;
                if (enumC1343q != enumC1343q2) {
                    C0985o c0985o = (C0985o) this.f16731w.get(this.f16730v.b(e12.f16574a));
                    if (Intrinsics.areEqual((c0985o == null || (c3434v = c0985o.f16687f) == null || (set = (Set) c3434v.f45566a.getValue()) == null) ? null : Boolean.valueOf(set.contains(c0983m)), Boolean.TRUE) || ((atomicInteger = (AtomicInteger) this.f16723l.get(c0983m)) != null && atomicInteger.get() == 0)) {
                        hashMap.put(c0983m, EnumC1343q.f21743d);
                    } else {
                        hashMap.put(c0983m, enumC1343q2);
                    }
                }
                E e13 = (E) CollectionsKt.L(arrayList);
                if (e13 != null && e13.f16579f == e12.f16579f) {
                    if (arrayList.isEmpty()) {
                        throw new NoSuchElementException("List is empty.");
                    }
                    arrayList.remove(0);
                }
                e10 = e10.f16575b;
            } else if (arrayList.isEmpty() || e12.f16579f != ((E) CollectionsKt.J(arrayList)).f16579f) {
                c0983m.b(EnumC1343q.f21742c);
            } else {
                if (arrayList.isEmpty()) {
                    throw new NoSuchElementException("List is empty.");
                }
                E e14 = (E) arrayList.remove(0);
                if (enumC1343q == EnumC1343q.f21744e) {
                    c0983m.b(EnumC1343q.f21743d);
                } else {
                    EnumC1343q enumC1343q3 = EnumC1343q.f21743d;
                    if (enumC1343q != enumC1343q3) {
                        hashMap.put(c0983m, enumC1343q3);
                    }
                }
                H h6 = e14.f16575b;
                if (h6 != null && !arrayList.contains(h6)) {
                    arrayList.add(h6);
                }
            }
        }
        Iterator it2 = I02.iterator();
        while (it2.hasNext()) {
            C0983m c0983m2 = (C0983m) it2.next();
            EnumC1343q enumC1343q4 = (EnumC1343q) hashMap.get(c0983m2);
            if (enumC1343q4 != null) {
                c0983m2.b(enumC1343q4);
            } else {
                c0983m2.c();
            }
        }
    }

    public final void t() {
        int i10;
        boolean z5 = false;
        if (this.u) {
            kotlin.collections.m mVar = this.f16718g;
            if (mVar == null || !mVar.isEmpty()) {
                Iterator it = mVar.iterator();
                i10 = 0;
                while (it.hasNext()) {
                    if (!(((C0983m) it.next()).f16670b instanceof H) && (i10 = i10 + 1) < 0) {
                        CollectionsKt.B0();
                        throw null;
                    }
                }
            } else {
                i10 = 0;
            }
            if (i10 > 1) {
                z5 = true;
            }
        }
        this.f16729t.setEnabled(z5);
    }
}
