package androidx.fragment.app;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import androidx.lifecycle.C1351z;
import androidx.lifecycle.EnumC1342p;
import androidx.lifecycle.InterfaceC1337k;
import java.util.LinkedHashMap;
import o4.C4488a;
import t2.AbstractC4845c;
import t2.C4847e;

/* loaded from: classes.dex */
public final class D0 implements InterfaceC1337k, m4.f, androidx.lifecycle.n0 {

    /* renamed from: a, reason: collision with root package name */
    public final I f21378a;

    /* renamed from: b, reason: collision with root package name */
    public final androidx.lifecycle.m0 f21379b;

    /* renamed from: c, reason: collision with root package name */
    public final RunnableC1323w f21380c;

    /* renamed from: d, reason: collision with root package name */
    public androidx.lifecycle.i0 f21381d;

    /* renamed from: e, reason: collision with root package name */
    public C1351z f21382e = null;

    /* renamed from: f, reason: collision with root package name */
    public m4.e f21383f = null;

    public D0(I i10, androidx.lifecycle.m0 m0Var, RunnableC1323w runnableC1323w) {
        this.f21378a = i10;
        this.f21379b = m0Var;
        this.f21380c = runnableC1323w;
    }

    public final void a(EnumC1342p enumC1342p) {
        this.f21382e.f(enumC1342p);
    }

    public final void b() {
        if (this.f21382e == null) {
            this.f21382e = new C1351z(this, true);
            m4.e eVar = new m4.e(new C4488a(this, new i4.q(2, this)));
            this.f21383f = eVar;
            eVar.a();
            this.f21380c.run();
        }
    }

    @Override // androidx.lifecycle.InterfaceC1337k
    public final AbstractC4845c getDefaultViewModelCreationExtras() {
        Application application;
        I i10 = this.f21378a;
        Context applicationContext = i10.requireContext().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        C4847e c4847e = new C4847e(0);
        LinkedHashMap linkedHashMap = c4847e.f55089a;
        if (application != null) {
            linkedHashMap.put(androidx.lifecycle.h0.f21730d, application);
        }
        linkedHashMap.put(androidx.lifecycle.Z.f21697a, i10);
        linkedHashMap.put(androidx.lifecycle.Z.f21698b, this);
        if (i10.getArguments() != null) {
            linkedHashMap.put(androidx.lifecycle.Z.f21699c, i10.getArguments());
        }
        return c4847e;
    }

    @Override // androidx.lifecycle.InterfaceC1337k
    public final androidx.lifecycle.i0 getDefaultViewModelProviderFactory() {
        Application application;
        I i10 = this.f21378a;
        androidx.lifecycle.i0 defaultViewModelProviderFactory = i10.getDefaultViewModelProviderFactory();
        if (!defaultViewModelProviderFactory.equals(i10.mDefaultFactory)) {
            this.f21381d = defaultViewModelProviderFactory;
            return defaultViewModelProviderFactory;
        }
        if (this.f21381d == null) {
            Context applicationContext = i10.requireContext().getApplicationContext();
            while (true) {
                if (!(applicationContext instanceof ContextWrapper)) {
                    application = null;
                    break;
                }
                if (applicationContext instanceof Application) {
                    application = (Application) applicationContext;
                    break;
                }
                applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
            }
            this.f21381d = new androidx.lifecycle.c0(application, i10, i10.getArguments());
        }
        return this.f21381d;
    }

    @Override // androidx.lifecycle.InterfaceC1349x
    public final androidx.lifecycle.r getLifecycle() {
        b();
        return this.f21382e;
    }

    @Override // m4.f
    public final m4.d getSavedStateRegistry() {
        b();
        return this.f21383f.f51642b;
    }

    @Override // androidx.lifecycle.n0
    public final androidx.lifecycle.m0 getViewModelStore() {
        b();
        return this.f21379b;
    }
}
