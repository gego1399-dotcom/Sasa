package Ha;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.math.BigInteger;
import java.util.List;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes.dex */
public final class j implements InvocationHandler {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f6310a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f6311b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ReentrantLock f6312c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Condition f6313d;

    public j(Object obj, Ref.ObjectRef objectRef, ReentrantLock reentrantLock, Condition condition) {
        this.f6310a = obj;
        this.f6311b = objectRef;
        this.f6312c = reentrantLock;
        this.f6313d = condition;
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objects) {
        ReentrantLock reentrantLock = this.f6312c;
        Intrinsics.d(method, "method");
        Intrinsics.d(objects, "objects");
        try {
            if (Intrinsics.areEqual(method.getName(), "onChecksumsReady") && objects.length == 1) {
                Object obj2 = objects[0];
                if (obj2 instanceof List) {
                    for (Object obj3 : (List) obj2) {
                        if (obj3 != null) {
                            Method method2 = obj3.getClass().getMethod("getSplitName", null);
                            Intrinsics.c(method2, "c.javaClass.getMethod(\"getSplitName\")");
                            Method method3 = obj3.getClass().getMethod("getType", null);
                            Intrinsics.c(method3, "c.javaClass.getMethod(\"getType\")");
                            if (method2.invoke(obj3, null) == null && Intrinsics.areEqual(method3.invoke(obj3, null), this.f6310a)) {
                                Method method4 = obj3.getClass().getMethod("getValue", null);
                                Intrinsics.c(method4, "c.javaClass.getMethod(\"getValue\")");
                                Object invoke = method4.invoke(obj3, null);
                                if (invoke == null) {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.ByteArray");
                                }
                                this.f6311b.f50892a = new BigInteger(1, (byte[]) invoke).toString(16);
                                reentrantLock.lock();
                                try {
                                    this.f6313d.signalAll();
                                    return null;
                                } finally {
                                    reentrantLock.unlock();
                                }
                            }
                        }
                    }
                }
            }
        } catch (Throwable unused) {
            String[] strArr = k.f6314a;
        }
        return null;
    }
}
