package androidx.fragment.app;

import R1.InterfaceC0769m;
import android.view.View;
import android.view.Window;
import e.C3077C;
import e.InterfaceC3078D;
import i.AbstractC3621h;
import i.InterfaceC3622i;

/* loaded from: classes.dex */
public final class M extends T implements F1.f, F1.g, E1.Y, E1.Z, androidx.lifecycle.n0, InterfaceC3078D, InterfaceC3622i, m4.f, o0, InterfaceC0769m {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ N f21453e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M(N n) {
        super(n);
        this.f21453e = n;
    }

    @Override // androidx.fragment.app.o0
    public final void a(I i10) {
        this.f21453e.onAttachFragment(i10);
    }

    @Override // R1.InterfaceC0769m
    public final void addMenuProvider(R1.r rVar) {
        this.f21453e.addMenuProvider(rVar);
    }

    @Override // F1.f
    public final void addOnConfigurationChangedListener(Q1.a aVar) {
        this.f21453e.addOnConfigurationChangedListener(aVar);
    }

    @Override // E1.Y
    public final void addOnMultiWindowModeChangedListener(Q1.a aVar) {
        this.f21453e.addOnMultiWindowModeChangedListener(aVar);
    }

    @Override // E1.Z
    public final void addOnPictureInPictureModeChangedListener(Q1.a aVar) {
        this.f21453e.addOnPictureInPictureModeChangedListener(aVar);
    }

    @Override // F1.g
    public final void addOnTrimMemoryListener(Q1.a aVar) {
        this.f21453e.addOnTrimMemoryListener(aVar);
    }

    @Override // androidx.fragment.app.Q
    public final View b(int i10) {
        return this.f21453e.findViewById(i10);
    }

    @Override // androidx.fragment.app.Q
    public final boolean c() {
        Window window = this.f21453e.getWindow();
        return (window == null || window.peekDecorView() == null) ? false : true;
    }

    @Override // i.InterfaceC3622i
    public final AbstractC3621h getActivityResultRegistry() {
        return this.f21453e.getActivityResultRegistry();
    }

    @Override // androidx.lifecycle.InterfaceC1349x
    public final androidx.lifecycle.r getLifecycle() {
        return this.f21453e.mFragmentLifecycleRegistry;
    }

    @Override // e.InterfaceC3078D
    public final C3077C getOnBackPressedDispatcher() {
        return this.f21453e.getOnBackPressedDispatcher();
    }

    @Override // m4.f
    public final m4.d getSavedStateRegistry() {
        return this.f21453e.getSavedStateRegistry();
    }

    @Override // androidx.lifecycle.n0
    public final androidx.lifecycle.m0 getViewModelStore() {
        return this.f21453e.getViewModelStore();
    }

    @Override // R1.InterfaceC0769m
    public final void removeMenuProvider(R1.r rVar) {
        this.f21453e.removeMenuProvider(rVar);
    }

    @Override // F1.f
    public final void removeOnConfigurationChangedListener(Q1.a aVar) {
        this.f21453e.removeOnConfigurationChangedListener(aVar);
    }

    @Override // E1.Y
    public final void removeOnMultiWindowModeChangedListener(Q1.a aVar) {
        this.f21453e.removeOnMultiWindowModeChangedListener(aVar);
    }

    @Override // E1.Z
    public final void removeOnPictureInPictureModeChangedListener(Q1.a aVar) {
        this.f21453e.removeOnPictureInPictureModeChangedListener(aVar);
    }

    @Override // F1.g
    public final void removeOnTrimMemoryListener(Q1.a aVar) {
        this.f21453e.removeOnTrimMemoryListener(aVar);
    }
}
