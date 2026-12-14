package androidx.lifecycle;

import Rj.InterfaceC0848d;
import android.app.Application;
import android.os.Bundle;
import java.lang.reflect.Constructor;
import kotlin.jvm.internal.Intrinsics;
import t2.AbstractC4845c;

/* loaded from: classes3.dex */
public final class c0 extends k0 implements i0 {

    /* renamed from: a, reason: collision with root package name */
    public final Application f21708a;

    /* renamed from: b, reason: collision with root package name */
    public final h0 f21709b;

    /* renamed from: c, reason: collision with root package name */
    public final Bundle f21710c;

    /* renamed from: d, reason: collision with root package name */
    public final r f21711d;

    /* renamed from: e, reason: collision with root package name */
    public final m4.d f21712e;

    public c0(Application application, m4.f fVar, Bundle bundle) {
        h0 h0Var;
        this.f21712e = fVar.getSavedStateRegistry();
        this.f21711d = fVar.getLifecycle();
        this.f21710c = bundle;
        this.f21708a = application;
        if (application != null) {
            if (h0.f21729c == null) {
                h0.f21729c = new h0(application);
            }
            h0Var = h0.f21729c;
            Intrinsics.checkNotNull(h0Var);
        } else {
            h0Var = new h0(null);
        }
        this.f21709b = h0Var;
    }

    @Override // androidx.lifecycle.k0
    public final void a(f0 viewModel) {
        Intrinsics.d(viewModel, "viewModel");
        r rVar = this.f21711d;
        if (rVar != null) {
            m4.d dVar = this.f21712e;
            Intrinsics.checkNotNull(dVar);
            Intrinsics.checkNotNull(rVar);
            g0.a(viewModel, dVar, rVar);
        }
    }

    public final f0 b(String str, Class modelClass) {
        f0 b7;
        Intrinsics.d(modelClass, "modelClass");
        r rVar = this.f21711d;
        if (rVar == null) {
            throw new UnsupportedOperationException("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
        }
        boolean isAssignableFrom = AbstractC1327a.class.isAssignableFrom(modelClass);
        Application application = this.f21708a;
        Constructor a2 = (!isAssignableFrom || application == null) ? d0.a(modelClass, d0.f21716b) : d0.a(modelClass, d0.f21715a);
        if (a2 == null) {
            if (application != null) {
                return this.f21709b.create(modelClass);
            }
            if (j0.f21732a == null) {
                j0.f21732a = new j0();
            }
            j0 j0Var = j0.f21732a;
            Intrinsics.checkNotNull(j0Var);
            j0Var.getClass();
            return q1.j.e(modelClass);
        }
        m4.d dVar = this.f21712e;
        Intrinsics.checkNotNull(dVar);
        X b8 = g0.b(dVar, rVar, str, this.f21710c);
        V v10 = b8.f21695b;
        if (!isAssignableFrom || application == null) {
            b7 = d0.b(modelClass, a2, v10);
        } else {
            Intrinsics.checkNotNull(application);
            b7 = d0.b(modelClass, a2, application, v10);
        }
        b7.addCloseable("androidx.lifecycle.savedstate.vm.tag", b8);
        return b7;
    }

    @Override // androidx.lifecycle.i0
    public final f0 create(InterfaceC0848d modelClass, AbstractC4845c abstractC4845c) {
        Intrinsics.d(modelClass, "modelClass");
        return create(A2.k.A(modelClass), abstractC4845c);
    }

    @Override // androidx.lifecycle.i0
    public final f0 create(Class cls, AbstractC4845c extras) {
        Intrinsics.d(extras, "extras");
        String str = (String) extras.a(l0.f21733b);
        if (str == null) {
            throw new IllegalStateException("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
        }
        if (extras.a(Z.f21697a) == null || extras.a(Z.f21698b) == null) {
            if (this.f21711d != null) {
                return b(str, cls);
            }
            throw new IllegalStateException("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
        }
        Application application = (Application) extras.a(h0.f21730d);
        boolean isAssignableFrom = AbstractC1327a.class.isAssignableFrom(cls);
        Constructor a2 = (!isAssignableFrom || application == null) ? d0.a(cls, d0.f21716b) : d0.a(cls, d0.f21715a);
        return a2 == null ? this.f21709b.create(cls, extras) : (!isAssignableFrom || application == null) ? d0.b(cls, a2, Z.a(extras)) : d0.b(cls, a2, application, Z.a(extras));
    }

    @Override // androidx.lifecycle.i0
    public final f0 create(Class modelClass) {
        Intrinsics.d(modelClass, "modelClass");
        String canonicalName = modelClass.getCanonicalName();
        if (canonicalName != null) {
            return b(canonicalName, modelClass);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }
}
