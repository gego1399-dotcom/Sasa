package E4;

import F4.c;
import F4.d;
import Rj.InterfaceC0848d;
import android.app.Activity;
import java.lang.reflect.Proxy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final ClassLoader f3955a;

    public /* synthetic */ b(ClassLoader classLoader) {
        this.f3955a = classLoader;
    }

    public d a(Object obj, InterfaceC0848d clazz, Activity activity, K4.b bVar) {
        Intrinsics.d(clazz, "clazz");
        c cVar = new c(clazz, bVar);
        Object newProxyInstance = Proxy.newProxyInstance(this.f3955a, new Class[]{b()}, cVar);
        Intrinsics.c(newProxyInstance, "newProxyInstance(loader,…onsumerClass()), handler)");
        obj.getClass().getMethod("addWindowLayoutInfoListener", Activity.class, b()).invoke(obj, activity, newProxyInstance);
        return new d(obj.getClass().getMethod("removeWindowLayoutInfoListener", b()), obj, newProxyInstance);
    }

    public Class b() {
        Class<?> loadClass = this.f3955a.loadClass("java.util.function.Consumer");
        Intrinsics.c(loadClass, "loader.loadClass(\"java.util.function.Consumer\")");
        return loadClass;
    }
}
