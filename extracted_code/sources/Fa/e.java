package Fa;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.p;

/* loaded from: classes3.dex */
public final class e implements InvocationHandler {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5064a;

    public /* synthetic */ e(int i10) {
        this.f5064a = i10;
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object proxy, Method m, Object[] objArr) {
        switch (this.f5064a) {
            case 0:
                Intrinsics.d(proxy, "proxy");
                Intrinsics.d(m, "m");
                if (!Intrinsics.areEqual(m.getName(), "onBillingSetupFinished")) {
                    String name = m.getName();
                    Intrinsics.c(name, "m.name");
                    if (p.d1(name, "onBillingServiceDisconnected", false)) {
                        f.f5067v.set(false);
                        break;
                    }
                } else {
                    f.f5067v.set(true);
                    break;
                }
                break;
            default:
                Intrinsics.d(proxy, "proxy");
                Intrinsics.d(m, "m");
                break;
        }
        return null;
    }
}
