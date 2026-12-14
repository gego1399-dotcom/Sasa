package Pk;

import Zk.p;
import Zk.q;
import com.huawei.hms.flutter.map.constants.Param;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function1;

/* loaded from: classes4.dex */
public class j implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final l f12496a;

    /* renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f12497b;

    /* renamed from: c, reason: collision with root package name */
    public final Function1 f12498c;

    public j(l lVar, ConcurrentHashMap concurrentHashMap, Function1 function1) {
        this.f12496a = lVar;
        this.f12497b = concurrentHashMap;
        this.f12498c = function1;
    }

    public static /* synthetic */ void a(int i10) {
        String str = (i10 == 3 || i10 == 4) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 3 || i10 == 4) ? 2 : 3];
        if (i10 == 1) {
            objArr[0] = Param.MAP;
        } else if (i10 == 2) {
            objArr[0] = "compute";
        } else if (i10 == 3 || i10 == 4) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunction";
        } else {
            objArr[0] = "storageManager";
        }
        if (i10 == 3) {
            objArr[1] = "recursionDetected";
        } else if (i10 != 4) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunction";
        } else {
            objArr[1] = "raceCondition";
        }
        if (i10 != 3 && i10 != 4) {
            objArr[2] = "<init>";
        }
        String format = String.format(str, objArr);
        if (i10 != 3 && i10 != 4) {
            throw new IllegalArgumentException(format);
        }
        throw new IllegalStateException(format);
    }

    public final AssertionError b(Object obj, Object obj2) {
        AssertionError assertionError = new AssertionError("Race condition detected on input " + obj + ". Old value is " + obj2 + " under " + this.f12496a);
        l.f(assertionError);
        return assertionError;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        l lVar = this.f12496a;
        a aVar = lVar.f12506b;
        n nVar = lVar.f12505a;
        ConcurrentHashMap concurrentHashMap = this.f12497b;
        Object obj2 = concurrentHashMap.get(obj);
        Object obj3 = q.f19415a;
        k kVar = k.f12500b;
        if (obj2 != null && obj2 != kVar) {
            q.h(obj2);
            if (obj2 == obj3) {
                return null;
            }
            return obj2;
        }
        nVar.lock();
        try {
            Object obj4 = concurrentHashMap.get(obj);
            k kVar2 = k.f12501c;
            if (obj4 == kVar) {
                Dc.c e10 = lVar.e(obj, "");
                if (e10 == null) {
                    a(3);
                    throw null;
                }
                if (!e10.f3497b) {
                    return e10.f3498c;
                }
                obj4 = kVar2;
            }
            if (obj4 == kVar2) {
                Dc.c e11 = lVar.e(obj, "");
                if (e11 == null) {
                    a(3);
                    throw null;
                }
                if (!e11.f3497b) {
                    return e11.f3498c;
                }
            }
            if (obj4 != null) {
                q.h(obj4);
                return obj4 != obj3 ? obj4 : null;
            }
            try {
                concurrentHashMap.put(obj, kVar);
                Object invoke = this.f12498c.invoke(obj);
                if (invoke != null) {
                    obj3 = invoke;
                }
                Object put = concurrentHashMap.put(obj, obj3);
                if (put == kVar) {
                    return invoke;
                }
                r6 = b(obj, put);
                throw r6;
            } catch (Throwable th2) {
                if (q.f(th2)) {
                    concurrentHashMap.remove(obj);
                    throw th2;
                }
                if (th2 == r6) {
                    aVar.getClass();
                    throw th2;
                }
                Object put2 = concurrentHashMap.put(obj, new p(th2));
                if (put2 != kVar) {
                    throw b(obj, put2);
                }
                aVar.getClass();
                throw th2;
            }
        } finally {
            nVar.unlock();
        }
    }
}
