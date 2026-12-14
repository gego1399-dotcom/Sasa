package androidx.fragment.app;

import android.os.Bundle;
import java.util.ArrayList;

/* loaded from: classes.dex */
public abstract class u0 {

    /* renamed from: a, reason: collision with root package name */
    public final C1295b0 f21618a;

    /* renamed from: b, reason: collision with root package name */
    public final ClassLoader f21619b;

    /* renamed from: d, reason: collision with root package name */
    public int f21621d;

    /* renamed from: e, reason: collision with root package name */
    public int f21622e;

    /* renamed from: f, reason: collision with root package name */
    public int f21623f;

    /* renamed from: g, reason: collision with root package name */
    public int f21624g;

    /* renamed from: h, reason: collision with root package name */
    public int f21625h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f21626i;

    /* renamed from: k, reason: collision with root package name */
    public String f21628k;

    /* renamed from: l, reason: collision with root package name */
    public int f21629l;
    public CharSequence m;
    public int n;

    /* renamed from: o, reason: collision with root package name */
    public CharSequence f21630o;

    /* renamed from: p, reason: collision with root package name */
    public ArrayList f21631p;

    /* renamed from: q, reason: collision with root package name */
    public ArrayList f21632q;

    /* renamed from: s, reason: collision with root package name */
    public ArrayList f21634s;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f21620c = new ArrayList();

    /* renamed from: j, reason: collision with root package name */
    public boolean f21627j = true;

    /* renamed from: r, reason: collision with root package name */
    public boolean f21633r = false;

    public u0(C1295b0 c1295b0, ClassLoader classLoader) {
        this.f21618a = c1295b0;
        this.f21619b = classLoader;
    }

    public final void b(t0 t0Var) {
        this.f21620c.add(t0Var);
        t0Var.f21610d = this.f21621d;
        t0Var.f21611e = this.f21622e;
        t0Var.f21612f = this.f21623f;
        t0Var.f21613g = this.f21624g;
    }

    public final void c(String str) {
        if (!this.f21627j) {
            throw new IllegalStateException("This FragmentTransaction is not allowed to be added to the back stack.");
        }
        this.f21626i = true;
        this.f21628k = str;
    }

    public final I d(Class cls, Bundle bundle) {
        C1295b0 c1295b0 = this.f21618a;
        if (c1295b0 == null) {
            throw new IllegalStateException("Creating a Fragment requires that this FragmentTransaction was built with FragmentManager.beginTransaction()");
        }
        if (this.f21619b == null) {
            throw new IllegalStateException("The FragmentManager must be attached to itshost to create a Fragment");
        }
        I a2 = c1295b0.a(cls.getName());
        if (bundle != null) {
            a2.setArguments(bundle);
        }
        return a2;
    }

    public abstract void e(int i10, I i11, String str, int i12);
}
