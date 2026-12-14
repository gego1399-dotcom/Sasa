package e;

import B5.Y;
import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.EnumC1343q;
import androidx.lifecycle.InterfaceC1349x;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: e.C, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3077C {

    /* renamed from: a, reason: collision with root package name */
    public final Runnable f43054a;

    /* renamed from: b, reason: collision with root package name */
    public final Lazy f43055b = LazyKt.lazy(new Y(23, this));

    public C3077C(Runnable runnable) {
        this.f43054a = runnable;
    }

    public final void a(InterfaceC1349x owner, y onBackPressedCallback) {
        Intrinsics.d(owner, "owner");
        Intrinsics.d(onBackPressedCallback, "onBackPressedCallback");
        androidx.lifecycle.r lifecycle = owner.getLifecycle();
        if (lifecycle.b() == EnumC1343q.f21740a) {
            return;
        }
        x createNavigationEventHandler$activity = onBackPressedCallback.createNavigationEventHandler$activity(new z(owner, onBackPressedCallback));
        createNavigationEventHandler$activity.g(false);
        Y3.c.a(b().f43051c, createNavigationEventHandler$activity);
        C3076B c3076b = new C3076B(createNavigationEventHandler$activity, this, lifecycle);
        lifecycle.a(c3076b);
        onBackPressedCallback.addCloseable$activity(c3076b);
    }

    public final C3075A b() {
        return (C3075A) this.f43055b.getValue();
    }

    public final void c(OnBackInvokedDispatcher onBackInvokedDispatcher) {
        b().f43051c.c(new Y3.l(onBackInvokedDispatcher, 0), 1);
        b().f43051c.c(new Y3.l(onBackInvokedDispatcher, 1000000), 0);
    }
}
