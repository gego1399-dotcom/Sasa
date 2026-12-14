package Mi;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f10330a = new ConcurrentHashMap();

    public final Object a(a key, Function0 function0) {
        Intrinsics.d(key, "key");
        ConcurrentHashMap concurrentHashMap = this.f10330a;
        Object obj = concurrentHashMap.get(key);
        if (obj != null) {
            return obj;
        }
        Object invoke = function0.invoke();
        Object putIfAbsent = concurrentHashMap.putIfAbsent(key, invoke);
        if (putIfAbsent != null) {
            invoke = putIfAbsent;
        }
        Intrinsics.b(invoke, "null cannot be cast to non-null type T of io.ktor.util.ConcurrentSafeAttributes.computeIfAbsent");
        return invoke;
    }

    public final boolean b(a key) {
        Intrinsics.d(key, "key");
        return d().containsKey(key);
    }

    public final Object c(a key) {
        Intrinsics.d(key, "key");
        Object e10 = e(key);
        if (e10 != null) {
            return e10;
        }
        throw new IllegalStateException("No instance for key " + key);
    }

    public final Map d() {
        return this.f10330a;
    }

    public final Object e(a key) {
        Intrinsics.d(key, "key");
        return d().get(key);
    }

    public final void f(a key, Object value) {
        Intrinsics.d(key, "key");
        Intrinsics.d(value, "value");
        d().put(key, value);
    }
}
