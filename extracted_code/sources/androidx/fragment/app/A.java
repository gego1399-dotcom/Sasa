package androidx.fragment.app;

import android.view.View;

/* loaded from: classes.dex */
public final class A extends Q {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ I f21349a;

    public A(I i10) {
        this.f21349a = i10;
    }

    @Override // androidx.fragment.app.Q
    public final View b(int i10) {
        I i11 = this.f21349a;
        View view = i11.mView;
        if (view != null) {
            return view.findViewById(i10);
        }
        throw new IllegalStateException("Fragment " + i11 + " does not have a view");
    }

    @Override // androidx.fragment.app.Q
    public final boolean c() {
        return this.f21349a.mView != null;
    }
}
