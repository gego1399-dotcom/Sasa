package V3;

import androidx.lifecycle.f0;
import androidx.lifecycle.g0;
import androidx.lifecycle.i0;
import androidx.lifecycle.k0;
import androidx.lifecycle.l0;
import kotlin.jvm.internal.Intrinsics;
import t2.AbstractC4845c;

/* renamed from: V3.j, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0980j extends k0 implements i0 {

    /* renamed from: a, reason: collision with root package name */
    public m4.d f16664a;

    /* renamed from: b, reason: collision with root package name */
    public androidx.lifecycle.r f16665b;

    @Override // androidx.lifecycle.k0
    public final void a(f0 viewModel) {
        Intrinsics.d(viewModel, "viewModel");
        m4.d dVar = this.f16664a;
        if (dVar != null) {
            Intrinsics.checkNotNull(dVar);
            androidx.lifecycle.r rVar = this.f16665b;
            Intrinsics.checkNotNull(rVar);
            g0.a(viewModel, dVar, rVar);
        }
    }

    @Override // androidx.lifecycle.i0
    public final f0 create(Class cls, AbstractC4845c extras) {
        Intrinsics.d(extras, "extras");
        String str = (String) extras.a(l0.f21733b);
        if (str == null) {
            throw new IllegalStateException("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
        }
        m4.d dVar = this.f16664a;
        if (dVar == null) {
            return new C0981k(androidx.lifecycle.Z.a(extras));
        }
        Intrinsics.checkNotNull(dVar);
        androidx.lifecycle.r rVar = this.f16665b;
        Intrinsics.checkNotNull(rVar);
        androidx.lifecycle.X b7 = g0.b(dVar, rVar, str, null);
        C0981k c0981k = new C0981k(b7.f21695b);
        c0981k.addCloseable("androidx.lifecycle.savedstate.vm.tag", b7);
        return c0981k;
    }

    @Override // androidx.lifecycle.i0
    public final f0 create(Class modelClass) {
        androidx.lifecycle.r rVar = this.f16665b;
        Intrinsics.d(modelClass, "modelClass");
        String canonicalName = modelClass.getCanonicalName();
        if (canonicalName == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        if (rVar != null) {
            m4.d dVar = this.f16664a;
            Intrinsics.checkNotNull(dVar);
            Intrinsics.checkNotNull(rVar);
            androidx.lifecycle.X b7 = g0.b(dVar, rVar, canonicalName, null);
            C0981k c0981k = new C0981k(b7.f21695b);
            c0981k.addCloseable("androidx.lifecycle.savedstate.vm.tag", b7);
            return c0981k;
        }
        throw new UnsupportedOperationException("AbstractSavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
    }
}
