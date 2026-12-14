package androidx.fragment.app;

import android.view.View;
import androidx.lifecycle.EnumC1342p;
import androidx.lifecycle.InterfaceC1347v;
import androidx.lifecycle.InterfaceC1349x;

/* loaded from: classes.dex */
public final class B implements InterfaceC1347v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ I f21350a;

    public B(I i10) {
        this.f21350a = i10;
    }

    @Override // androidx.lifecycle.InterfaceC1347v
    public final void a(InterfaceC1349x interfaceC1349x, EnumC1342p enumC1342p) {
        View view;
        if (enumC1342p != EnumC1342p.ON_STOP || (view = this.f21350a.mView) == null) {
            return;
        }
        view.cancelPendingInputEvents();
    }
}
