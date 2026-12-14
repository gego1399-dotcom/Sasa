package V3;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.C1351z;
import androidx.lifecycle.EnumC1343q;
import androidx.lifecycle.InterfaceC1337k;
import androidx.lifecycle.InterfaceC1349x;
import androidx.lifecycle.c0;
import androidx.lifecycle.h0;
import androidx.lifecycle.i0;
import androidx.lifecycle.m0;
import androidx.lifecycle.n0;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import o4.C4488a;
import t2.AbstractC4845c;
import t2.C4847e;

/* renamed from: V3.m, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0983m implements InterfaceC1349x, n0, InterfaceC1337k, m4.f {

    /* renamed from: a, reason: collision with root package name */
    public final Context f16669a;

    /* renamed from: b, reason: collision with root package name */
    public E f16670b;

    /* renamed from: c, reason: collision with root package name */
    public final Bundle f16671c;

    /* renamed from: d, reason: collision with root package name */
    public EnumC1343q f16672d;

    /* renamed from: e, reason: collision with root package name */
    public final C0992w f16673e;

    /* renamed from: f, reason: collision with root package name */
    public final String f16674f;

    /* renamed from: g, reason: collision with root package name */
    public final Bundle f16675g;

    /* renamed from: h, reason: collision with root package name */
    public final C1351z f16676h = new C1351z(this, true);

    /* renamed from: i, reason: collision with root package name */
    public final m4.e f16677i = new m4.e(new C4488a(this, new i4.q(2, this)));

    /* renamed from: j, reason: collision with root package name */
    public boolean f16678j;

    /* renamed from: k, reason: collision with root package name */
    public final Lazy f16679k;

    /* renamed from: l, reason: collision with root package name */
    public final Lazy f16680l;
    public EnumC1343q m;
    public final c0 n;

    public C0983m(Context context, E e10, Bundle bundle, EnumC1343q enumC1343q, C0992w c0992w, String str, Bundle bundle2) {
        this.f16669a = context;
        this.f16670b = e10;
        this.f16671c = bundle;
        this.f16672d = enumC1343q;
        this.f16673e = c0992w;
        this.f16674f = str;
        this.f16675g = bundle2;
        Lazy lazy = LazyKt.lazy(new C0982l(this, 0));
        this.f16679k = lazy;
        this.f16680l = LazyKt.lazy(new C0982l(this, 1));
        this.m = EnumC1343q.f21741b;
        this.n = (c0) lazy.getValue();
    }

    public final Bundle a() {
        Bundle bundle = this.f16671c;
        if (bundle == null) {
            return null;
        }
        return new Bundle(bundle);
    }

    public final void b(EnumC1343q maxState) {
        Intrinsics.d(maxState, "maxState");
        this.m = maxState;
        c();
    }

    public final void c() {
        if (!this.f16678j) {
            m4.e eVar = this.f16677i;
            eVar.a();
            this.f16678j = true;
            if (this.f16673e != null) {
                androidx.lifecycle.Z.b(this);
            }
            eVar.b(this.f16675g);
        }
        int ordinal = this.f16672d.ordinal();
        int ordinal2 = this.m.ordinal();
        C1351z c1351z = this.f16676h;
        if (ordinal < ordinal2) {
            c1351z.h(this.f16672d);
        } else {
            c1351z.h(this.m);
        }
    }

    public final boolean equals(Object obj) {
        Set<String> keySet;
        if (obj != null && (obj instanceof C0983m)) {
            C0983m c0983m = (C0983m) obj;
            Bundle bundle = c0983m.f16671c;
            if (Intrinsics.areEqual(this.f16674f, c0983m.f16674f) && Intrinsics.areEqual(this.f16670b, c0983m.f16670b) && Intrinsics.areEqual(this.f16676h, c0983m.f16676h) && Intrinsics.areEqual(this.f16677i.f51642b, c0983m.f16677i.f51642b)) {
                Bundle bundle2 = this.f16671c;
                if (Intrinsics.areEqual(bundle2, bundle)) {
                    return true;
                }
                if (bundle2 != null && (keySet = bundle2.keySet()) != null) {
                    Set<String> set = keySet;
                    if ((set instanceof Collection) && set.isEmpty()) {
                        return true;
                    }
                    for (String str : set) {
                        if (!Intrinsics.areEqual(bundle2.get(str), bundle != null ? bundle.get(str) : null)) {
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // androidx.lifecycle.InterfaceC1337k
    public final AbstractC4845c getDefaultViewModelCreationExtras() {
        C4847e c4847e = new C4847e(0);
        Context context = this.f16669a;
        Object applicationContext = context != null ? context.getApplicationContext() : null;
        Application application = applicationContext instanceof Application ? (Application) applicationContext : null;
        LinkedHashMap linkedHashMap = c4847e.f55089a;
        if (application != null) {
            linkedHashMap.put(h0.f21730d, application);
        }
        linkedHashMap.put(androidx.lifecycle.Z.f21697a, this);
        linkedHashMap.put(androidx.lifecycle.Z.f21698b, this);
        Bundle a2 = a();
        if (a2 != null) {
            linkedHashMap.put(androidx.lifecycle.Z.f21699c, a2);
        }
        return c4847e;
    }

    @Override // androidx.lifecycle.InterfaceC1337k
    public final i0 getDefaultViewModelProviderFactory() {
        return this.n;
    }

    @Override // androidx.lifecycle.InterfaceC1349x
    public final androidx.lifecycle.r getLifecycle() {
        return this.f16676h;
    }

    @Override // m4.f
    public final m4.d getSavedStateRegistry() {
        return this.f16677i.f51642b;
    }

    @Override // androidx.lifecycle.n0
    public final m0 getViewModelStore() {
        if (!this.f16678j) {
            throw new IllegalStateException("You cannot access the NavBackStackEntry's ViewModels until it is added to the NavController's back stack (i.e., the Lifecycle of the NavBackStackEntry reaches the CREATED state).");
        }
        if (this.f16676h.f21754d == EnumC1343q.f21740a) {
            throw new IllegalStateException("You cannot access the NavBackStackEntry's ViewModels after the NavBackStackEntry is destroyed.");
        }
        C0992w c0992w = this.f16673e;
        if (c0992w == null) {
            throw new IllegalStateException("You must call setViewModelStore() on your NavHostController before accessing the ViewModelStore of a navigation graph.");
        }
        String backStackEntryId = this.f16674f;
        Intrinsics.d(backStackEntryId, "backStackEntryId");
        LinkedHashMap linkedHashMap = c0992w.f16737y;
        m0 m0Var = (m0) linkedHashMap.get(backStackEntryId);
        if (m0Var != null) {
            return m0Var;
        }
        m0 m0Var2 = new m0();
        linkedHashMap.put(backStackEntryId, m0Var2);
        return m0Var2;
    }

    public final int hashCode() {
        Set<String> keySet;
        int hashCode = this.f16670b.hashCode() + (this.f16674f.hashCode() * 31);
        Bundle bundle = this.f16671c;
        if (bundle != null && (keySet = bundle.keySet()) != null) {
            Iterator<T> it = keySet.iterator();
            while (it.hasNext()) {
                int i10 = hashCode * 31;
                Object obj = bundle.get((String) it.next());
                hashCode = i10 + (obj != null ? obj.hashCode() : 0);
            }
        }
        return this.f16677i.f51642b.hashCode() + ((this.f16676h.hashCode() + (hashCode * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(C0983m.class.getSimpleName());
        sb2.append("(" + this.f16674f + ')');
        sb2.append(" destination=");
        sb2.append(this.f16670b);
        String sb3 = sb2.toString();
        Intrinsics.c(sb3, "sb.toString()");
        return sb3;
    }
}
