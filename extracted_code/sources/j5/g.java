package j5;

import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.EnumC1343q;
import androidx.lifecycle.InterfaceC1348w;

/* loaded from: classes3.dex */
public final class g extends androidx.lifecycle.r {

    /* renamed from: b, reason: collision with root package name */
    public static final g f49850b = new g();

    /* renamed from: c, reason: collision with root package name */
    public static final f f49851c = new f();

    @Override // androidx.lifecycle.r
    public final void a(InterfaceC1348w interfaceC1348w) {
        if (!(interfaceC1348w instanceof DefaultLifecycleObserver)) {
            throw new IllegalArgumentException((interfaceC1348w + " must implement androidx.lifecycle.DefaultLifecycleObserver.").toString());
        }
        DefaultLifecycleObserver defaultLifecycleObserver = (DefaultLifecycleObserver) interfaceC1348w;
        f fVar = f49851c;
        defaultLifecycleObserver.onCreate(fVar);
        defaultLifecycleObserver.onStart(fVar);
        defaultLifecycleObserver.onResume(fVar);
    }

    @Override // androidx.lifecycle.r
    public final EnumC1343q b() {
        return EnumC1343q.f21744e;
    }

    @Override // androidx.lifecycle.r
    public final void c(InterfaceC1348w interfaceC1348w) {
    }

    public final String toString() {
        return "coil.request.GlobalLifecycle";
    }
}
