package ej;

import Rh.C;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* loaded from: classes4.dex */
public final class m extends AtomicReferenceArray implements Runnable, Callable, Xi.b {

    /* renamed from: b, reason: collision with root package name */
    public static final Object f44226b = new Object();

    /* renamed from: c, reason: collision with root package name */
    public static final Object f44227c = new Object();

    /* renamed from: d, reason: collision with root package name */
    public static final Object f44228d = new Object();

    /* renamed from: e, reason: collision with root package name */
    public static final Object f44229e = new Object();

    /* renamed from: a, reason: collision with root package name */
    public final Object f44230a;

    public m(Runnable runnable, Xi.a aVar) {
        super(3);
        this.f44230a = runnable;
        lazySet(0, aVar);
    }

    @Override // Xi.b
    public final boolean a() {
        Object obj = get(0);
        return obj == f44226b || obj == f44229e;
    }

    public final void c(Future future) {
        Object obj;
        do {
            obj = get(1);
            if (obj == f44229e) {
                return;
            }
            if (obj == f44227c) {
                future.cancel(false);
                return;
            } else if (obj == f44228d) {
                future.cancel(true);
                return;
            }
        } while (!compareAndSet(1, obj, future));
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        run();
        return null;
    }

    @Override // Xi.b
    public final void dispose() {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        while (true) {
            Object obj6 = get(1);
            obj = f44229e;
            if (obj6 == obj || obj6 == (obj4 = f44227c) || obj6 == (obj5 = f44228d)) {
                break;
            }
            boolean z5 = get(2) != Thread.currentThread();
            if (z5) {
                obj4 = obj5;
            }
            if (compareAndSet(1, obj6, obj4)) {
                if (obj6 != null) {
                    ((Future) obj6).cancel(z5);
                }
            }
        }
        do {
            obj2 = get(0);
            if (obj2 == obj || obj2 == (obj3 = f44226b) || obj2 == null) {
                return;
            }
        } while (!compareAndSet(0, obj2, obj3));
        ((Xi.a) obj2).d(this);
    }

    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.Object, java.lang.Runnable] */
    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        Object obj2;
        Object obj3 = f44228d;
        Object obj4 = f44227c;
        Object obj5 = f44226b;
        Object obj6 = f44229e;
        lazySet(2, Thread.currentThread());
        try {
            this.f44230a.run();
            Object obj7 = get(0);
            if (obj7 != obj5 && compareAndSet(0, obj7, obj6) && obj7 != null) {
                ((Xi.a) obj7).d(this);
            }
            do {
                obj2 = get(1);
                if (obj2 == obj4 || obj2 == obj3) {
                    break;
                }
            } while (!compareAndSet(1, obj2, obj6));
            lazySet(2, null);
        } catch (Throwable th2) {
            try {
                K0.c.J(th2);
                throw th2;
            } catch (Throwable th3) {
                Object obj8 = get(0);
                if (obj8 != obj5 && compareAndSet(0, obj8, obj6) && obj8 != null) {
                    ((Xi.a) obj8).d(this);
                }
                do {
                    obj = get(1);
                    if (obj == obj4 || obj == obj3) {
                        break;
                    }
                } while (!compareAndSet(1, obj, obj6));
                lazySet(2, null);
                throw th3;
            }
        }
    }

    @Override // java.util.concurrent.atomic.AtomicReferenceArray
    public final String toString() {
        String m;
        Object obj = get(1);
        if (obj == f44229e) {
            m = "Finished";
        } else if (obj == f44227c) {
            m = "Disposed(Sync)";
        } else if (obj == f44228d) {
            m = "Disposed(Async)";
        } else {
            Object obj2 = get(2);
            m = obj2 == null ? "Waiting" : C.m(obj2, "Running on ");
        }
        return m.class.getSimpleName() + "[" + m + "]";
    }
}
