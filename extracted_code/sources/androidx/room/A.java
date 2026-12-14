package androidx.room;

import O4.C0640g;
import Rj.InterfaceC0848d;
import android.app.ActivityManager;
import android.content.Context;
import j4.AbstractC3920a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;
import nc.C4415t;
import r.C4674a;
import r4.InterfaceC4696b;

/* loaded from: classes.dex */
public final class A {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC0848d f22349a;

    /* renamed from: b, reason: collision with root package name */
    public final Context f22350b;

    /* renamed from: c, reason: collision with root package name */
    public final String f22351c;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f22352d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f22353e;

    /* renamed from: f, reason: collision with root package name */
    public Executor f22354f;

    /* renamed from: g, reason: collision with root package name */
    public Executor f22355g;

    /* renamed from: h, reason: collision with root package name */
    public P4.q f22356h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f22357i;

    /* renamed from: j, reason: collision with root package name */
    public final D f22358j;

    /* renamed from: k, reason: collision with root package name */
    public final long f22359k;

    /* renamed from: l, reason: collision with root package name */
    public final C0640g f22360l;
    public final LinkedHashSet m;
    public final LinkedHashSet n;

    /* renamed from: o, reason: collision with root package name */
    public final ArrayList f22361o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f22362p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f22363q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f22364r;

    /* renamed from: s, reason: collision with root package name */
    public final boolean f22365s;

    public A(Context context, String str, Class cls) {
        Intrinsics.d(context, "context");
        this.f22352d = new ArrayList();
        this.f22353e = new ArrayList();
        this.f22358j = D.f22366a;
        this.f22359k = -1L;
        this.f22360l = new C0640g(2);
        this.m = new LinkedHashSet();
        this.n = new LinkedHashSet();
        this.f22361o = new ArrayList();
        this.f22362p = true;
        this.f22365s = true;
        this.f22349a = A2.k.D(cls);
        this.f22350b = context;
        this.f22351c = str;
    }

    public final void a(AbstractC3920a... abstractC3920aArr) {
        for (AbstractC3920a abstractC3920a : abstractC3920aArr) {
            Integer valueOf = Integer.valueOf(abstractC3920a.startVersion);
            LinkedHashSet linkedHashSet = this.n;
            linkedHashSet.add(valueOf);
            linkedHashSet.add(Integer.valueOf(abstractC3920a.endVersion));
        }
        AbstractC3920a[] migrations = (AbstractC3920a[]) Arrays.copyOf(abstractC3920aArr, abstractC3920aArr.length);
        C0640g c0640g = this.f22360l;
        c0640g.getClass();
        Intrinsics.d(migrations, "migrations");
        for (AbstractC3920a abstractC3920a2 : migrations) {
            c0640g.b(abstractC3920a2);
        }
    }

    public final H b() {
        String str;
        String str2;
        Executor executor = this.f22354f;
        if (executor == null && this.f22355g == null) {
            V2.w wVar = C4674a.f54418d;
            this.f22355g = wVar;
            this.f22354f = wVar;
        } else if (executor != null && this.f22355g == null) {
            this.f22355g = executor;
        } else if (executor == null) {
            this.f22354f = this.f22355g;
        }
        LinkedHashSet migrationStartAndEndVersions = this.n;
        Intrinsics.d(migrationStartAndEndVersions, "migrationStartAndEndVersions");
        LinkedHashSet migrationsNotRequiredFrom = this.m;
        Intrinsics.d(migrationsNotRequiredFrom, "migrationsNotRequiredFrom");
        if (!migrationStartAndEndVersions.isEmpty()) {
            Iterator it = migrationStartAndEndVersions.iterator();
            while (it.hasNext()) {
                int intValue = ((Number) it.next()).intValue();
                if (migrationsNotRequiredFrom.contains(Integer.valueOf(intValue))) {
                    throw new IllegalArgumentException(j0.f.f(intValue, "Inconsistency detected. A Migration was supplied to addMigration() that has a start or end version equal to a start version supplied to fallbackToDestructiveMigrationFrom(). Start version is: ").toString());
                }
            }
        }
        InterfaceC4696b interfaceC4696b = this.f22356h;
        if (interfaceC4696b == null) {
            interfaceC4696b = new C4415t(9);
        }
        InterfaceC4696b interfaceC4696b2 = interfaceC4696b;
        if (this.f22359k > 0) {
            if (this.f22351c != null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            throw new IllegalArgumentException("Cannot create auto-closing database for an in-memory database.");
        }
        boolean z5 = this.f22357i;
        D d7 = this.f22358j;
        d7.getClass();
        Context context = this.f22350b;
        Intrinsics.d(context, "context");
        if (d7 == D.f22366a) {
            Object systemService = context.getSystemService("activity");
            ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
            d7 = (activityManager == null || activityManager.isLowRamDevice()) ? D.f22367b : D.f22368c;
        }
        D d8 = d7;
        Executor executor2 = this.f22354f;
        if (executor2 == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        Executor executor3 = this.f22355g;
        if (executor3 == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        C1396a c1396a = new C1396a(context, this.f22351c, interfaceC4696b2, this.f22360l, this.f22352d, z5, d8, executor2, executor3, null, this.f22362p, this.f22363q, migrationsNotRequiredFrom, null, null, null, this.f22353e, this.f22361o, this.f22364r, null, null);
        c1396a.f22435v = this.f22365s;
        Class A9 = A2.k.A(this.f22349a);
        Package r42 = A9.getPackage();
        if (r42 == null || (str = r42.getName()) == null) {
            str = "";
        }
        String canonicalName = A9.getCanonicalName();
        Intrinsics.checkNotNull(canonicalName);
        if (str.length() != 0) {
            canonicalName = canonicalName.substring(str.length() + 1);
            Intrinsics.c(canonicalName, "substring(...)");
        }
        String concat = kotlin.text.p.j1(canonicalName, '.', '_').concat("_Impl");
        try {
            if (str.length() == 0) {
                str2 = concat;
            } else {
                str2 = str + '.' + concat;
            }
            Class<?> cls = Class.forName(str2, true, A9.getClassLoader());
            Intrinsics.b(cls, "null cannot be cast to non-null type java.lang.Class<T of androidx.room.util.KClassUtil.findAndInstantiateDatabaseImpl>");
            H h6 = (H) cls.getDeclaredConstructor(null).newInstance(null);
            h6.init(c1396a);
            return h6;
        } catch (ClassNotFoundException e10) {
            throw new RuntimeException("Cannot find implementation for " + A9.getCanonicalName() + ". " + concat + " does not exist. Is Room annotation processor correctly configured?", e10);
        } catch (IllegalAccessException e11) {
            throw new RuntimeException("Cannot access the constructor " + A9.getCanonicalName(), e11);
        } catch (InstantiationException e12) {
            throw new RuntimeException("Failed to create an instance of " + A9.getCanonicalName(), e12);
        }
    }
}
