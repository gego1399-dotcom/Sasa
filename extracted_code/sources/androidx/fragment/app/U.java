package androidx.fragment.app;

import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes3.dex */
public final class U implements View.OnAttachStateChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r0 f21466a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ V f21467b;

    public U(V v10, r0 r0Var) {
        this.f21467b = v10;
        this.f21466a = r0Var;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        r0 r0Var = this.f21466a;
        I i10 = r0Var.f21598c;
        r0Var.i();
        C1317p.j((ViewGroup) i10.mView.getParent(), this.f21467b.f21468a).i();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }
}
