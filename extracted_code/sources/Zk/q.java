package Zk;

import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class q {

    /* renamed from: a, reason: collision with root package name */
    public static final o f19415a = new o();

    public static Object c(Collection collection, b bVar, q qVar) {
        W2.o oVar = new W2.o(9);
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            d(it.next(), bVar, oVar, qVar);
        }
        return qVar.g();
    }

    public static void d(Object obj, b bVar, W2.o oVar, q qVar) {
        if (obj != null) {
            if (((HashSet) oVar.f17407b).add(obj) && qVar.b(obj)) {
                Iterator it = bVar.d(obj).iterator();
                while (it.hasNext()) {
                    d(it.next(), bVar, oVar, qVar);
                }
                qVar.a(obj);
                return;
            }
            return;
        }
        Object[] objArr = new Object[3];
        switch (22) {
            case 1:
            case 5:
            case 8:
            case 11:
            case 15:
            case 18:
            case 21:
            case 23:
                objArr[0] = "neighbors";
                break;
            case 2:
            case 12:
            case 16:
            case 19:
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                objArr[0] = "visited";
                break;
            case 3:
            case 6:
            case 13:
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                objArr[0] = "handler";
                break;
            case 4:
            case 7:
            case 17:
            case 20:
            default:
                objArr[0] = "nodes";
                break;
            case 9:
                objArr[0] = "predicate";
                break;
            case 10:
            case 14:
                objArr[0] = "node";
                break;
            case 22:
                objArr[0] = "current";
                break;
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/utils/DFS";
        switch (22) {
            case 7:
            case 8:
            case 9:
                objArr[2] = "ifAny";
                break;
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
                objArr[2] = "dfsFromNode";
                break;
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
                objArr[2] = "topologicalOrder";
                break;
            case 22:
            case 23:
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                objArr[2] = "doDfs";
                break;
            default:
                objArr[2] = "dfs";
                break;
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    public static Boolean e(Collection collection, b bVar, Function1 function1) {
        return (Boolean) c(collection, bVar, new a(function1, new boolean[1]));
    }

    public static final boolean f(Throwable th2) {
        Class<?> cls = th2.getClass();
        while (!Intrinsics.areEqual(cls.getCanonicalName(), "com.intellij.openapi.progress.ProcessCanceledException")) {
            cls = cls.getSuperclass();
            if (cls == null) {
                return false;
            }
        }
        return true;
    }

    public static void h(Object obj) {
        if (obj instanceof p) {
            throw ((p) obj).f19414a;
        }
    }

    public void a(Object obj) {
    }

    public abstract boolean b(Object obj);

    public abstract Object g();
}
