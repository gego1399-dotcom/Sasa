package androidx.fragment.app;

import android.os.Bundle;

/* renamed from: androidx.fragment.app.z, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1326z extends G {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ I f21650a;

    public C1326z(I i10) {
        this.f21650a = i10;
    }

    @Override // androidx.fragment.app.G
    public final void a() {
        I i10 = this.f21650a;
        i10.mSavedStateRegistryController.a();
        androidx.lifecycle.Z.b(i10);
        Bundle bundle = i10.mSavedFragmentState;
        i10.mSavedStateRegistryController.b(bundle != null ? bundle.getBundle("registryState") : null);
    }
}
