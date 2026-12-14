package androidx.fragment.app;

import android.view.View;

/* renamed from: androidx.fragment.app.u, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1321u extends Q {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Q f21616a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DialogInterfaceOnCancelListenerC1322v f21617b;

    public C1321u(DialogInterfaceOnCancelListenerC1322v dialogInterfaceOnCancelListenerC1322v, Q q5) {
        this.f21617b = dialogInterfaceOnCancelListenerC1322v;
        this.f21616a = q5;
    }

    @Override // androidx.fragment.app.Q
    public final View b(int i10) {
        Q q5 = this.f21616a;
        return q5.c() ? q5.b(i10) : this.f21617b.onFindViewById(i10);
    }

    @Override // androidx.fragment.app.Q
    public final boolean c() {
        return this.f21616a.c() || this.f21617b.onHasView();
    }
}
