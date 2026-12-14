package androidx.lifecycle;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.lifecycle.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1334h implements InterfaceC1347v {

    /* renamed from: a, reason: collision with root package name */
    public final DefaultLifecycleObserver f21727a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC1347v f21728b;

    public C1334h(DefaultLifecycleObserver defaultLifecycleObserver, InterfaceC1347v interfaceC1347v) {
        Intrinsics.d(defaultLifecycleObserver, "defaultLifecycleObserver");
        this.f21727a = defaultLifecycleObserver;
        this.f21728b = interfaceC1347v;
    }

    @Override // androidx.lifecycle.InterfaceC1347v
    public final void a(InterfaceC1349x interfaceC1349x, EnumC1342p enumC1342p) {
        int i10 = AbstractC1333g.f21725a[enumC1342p.ordinal()];
        DefaultLifecycleObserver defaultLifecycleObserver = this.f21727a;
        switch (i10) {
            case 1:
                defaultLifecycleObserver.onCreate(interfaceC1349x);
                break;
            case 2:
                defaultLifecycleObserver.onStart(interfaceC1349x);
                break;
            case 3:
                defaultLifecycleObserver.onResume(interfaceC1349x);
                break;
            case 4:
                defaultLifecycleObserver.onPause(interfaceC1349x);
                break;
            case 5:
                defaultLifecycleObserver.onStop(interfaceC1349x);
                break;
            case 6:
                defaultLifecycleObserver.onDestroy(interfaceC1349x);
                break;
            case 7:
                throw new IllegalArgumentException("ON_ANY must not been send by anybody");
            default:
                throw new NoWhenBranchMatchedException();
        }
        InterfaceC1347v interfaceC1347v = this.f21728b;
        if (interfaceC1347v != null) {
            interfaceC1347v.a(interfaceC1349x, enumC1342p);
        }
    }
}
