package Pk;

import Zk.p;
import Zk.q;
import kotlin.jvm.functions.Function0;

/* loaded from: classes4.dex */
public class h implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final l f12493a;

    /* renamed from: b, reason: collision with root package name */
    public final Function0 f12494b;

    /* renamed from: c, reason: collision with root package name */
    public volatile Object f12495c;

    public h(l lVar, Function0 function0) {
        if (lVar == null) {
            a(0);
            throw null;
        }
        if (function0 == null) {
            a(1);
            throw null;
        }
        this.f12495c = k.f12499a;
        this.f12493a = lVar;
        this.f12494b = function0;
    }

    public static /* synthetic */ void a(int i10) {
        String str = (i10 == 2 || i10 == 3) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 2 || i10 == 3) ? 2 : 3];
        if (i10 == 1) {
            objArr[0] = "computable";
        } else if (i10 == 2 || i10 == 3) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedLazyValue";
        } else {
            objArr[0] = "storageManager";
        }
        if (i10 == 2) {
            objArr[1] = "recursionDetected";
        } else if (i10 != 3) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedLazyValue";
        } else {
            objArr[1] = "renderDebugInformation";
        }
        if (i10 != 2 && i10 != 3) {
            objArr[2] = "<init>";
        }
        String format = String.format(str, objArr);
        if (i10 != 2 && i10 != 3) {
            throw new IllegalArgumentException(format);
        }
        throw new IllegalStateException(format);
    }

    public void b(Object obj) {
    }

    public Dc.c d(boolean z5) {
        Dc.c e10 = this.f12493a.e(null, "in a lazy value");
        if (e10 != null) {
            return e10;
        }
        a(2);
        throw null;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        Object invoke;
        k kVar = k.f12501c;
        k kVar2 = k.f12500b;
        Object obj = this.f12495c;
        if (!(obj instanceof k)) {
            q.h(obj);
            return obj;
        }
        this.f12493a.f12505a.lock();
        try {
            Object obj2 = this.f12495c;
            if (!(obj2 instanceof k)) {
                q.h(obj2);
                return obj2;
            }
            try {
                if (obj2 == kVar2) {
                    this.f12495c = kVar;
                    Dc.c d7 = d(true);
                    if (!d7.f3497b) {
                        invoke = d7.f3498c;
                        return invoke;
                    }
                }
                if (obj2 == kVar) {
                    Dc.c d8 = d(false);
                    if (!d8.f3497b) {
                        invoke = d8.f3498c;
                        return invoke;
                    }
                }
                invoke = this.f12494b.invoke();
                b(invoke);
                this.f12495c = invoke;
                return invoke;
            } catch (Throwable th2) {
                if (q.f(th2)) {
                    this.f12495c = k.f12499a;
                    throw th2;
                }
                if (this.f12495c == kVar2) {
                    this.f12495c = new p(th2);
                }
                this.f12493a.f12506b.getClass();
                throw th2;
            }
            this.f12495c = kVar2;
        } finally {
            this.f12493a.f12505a.unlock();
        }
    }
}
