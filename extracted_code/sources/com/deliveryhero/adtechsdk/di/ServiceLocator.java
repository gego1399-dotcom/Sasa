package com.deliveryhero.adtechsdk.di;

import C5.i;
import Rh.C;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Metadata;
import kotlin.collections.o;
import kotlin.collections.y;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J:\u0010\f\u001a\u00020\r\"\n\b\u0000\u0010\u000e\u0018\u0001*\u00020\u00012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\b2\u0014\b\b\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u0002H\u000e0\tH\u0086\bø\u0001\u0000J.\u0010\u0011\u001a\u00020\r\"\n\b\u0000\u0010\u000e\u0018\u0001*\u00020\u00012\u0006\u0010\u0012\u001a\u0002H\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\bH\u0086\b¢\u0006\u0002\u0010\u0013J:\u0010\u0014\u001a\u00020\r\"\n\b\u0000\u0010\u000e\u0018\u0001*\u00020\u00012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\b2\u0014\b\b\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u0002H\u000e0\tH\u0086\bø\u0001\u0000J&\u0010\u0015\u001a\u0002H\u000e\"\n\b\u0000\u0010\u000e\u0018\u0001*\u00020\u00012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\bH\u0086\b¢\u0006\u0002\u0010\u0016J!\u0010\u0017\u001a\u00020\u0018\"\n\b\u0000\u0010\u000e\u0018\u0001*\u00020\u00012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\bH\u0086\bJ(\u0010\u0019\u001a\u0004\u0018\u0001H\u000e\"\n\b\u0000\u0010\u000e\u0018\u0001*\u00020\u00012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\bH\u0086\b¢\u0006\u0002\u0010\u0016J\u0010\u0010\u001a\u001a\u00020\u00012\u0006\u0010\u001b\u001a\u00020\bH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\u0006\u001a\u001a\u0012\u0004\u0012\u00020\b\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00010\t0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\n\u001a\u001a\u0012\u0004\u0012\u00020\b\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00010\t0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u001c"}, d2 = {"Lcom/deliveryhero/adtechsdk/di/ServiceLocator;", "", "<init>", "()V", "lock", "Ljava/util/concurrent/locks/ReentrantReadWriteLock;", "transientFactories", "", "", "Lkotlin/Function1;", "singletonFactories", "singletonInstances", "register", "", "T", "name", "factory", "registerSingleton", "service", "(Ljava/lang/Object;Ljava/lang/String;)V", "registerLazySingleton", "resolve", "(Ljava/lang/String;)Ljava/lang/Object;", "isRegistered", "", "resolveOrNull", "resolveLazySingleton", "key", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes.dex */
public final class ServiceLocator {
    private final ReentrantReadWriteLock lock = new ReentrantReadWriteLock();
    private final Map<String, Function1<ServiceLocator, Object>> transientFactories = new LinkedHashMap();
    private final Map<String, Function1<ServiceLocator, Object>> singletonFactories = new LinkedHashMap();
    private final Map<String, Object> singletonInstances = o.k(new LinkedHashMap(), new i(6, this));

    public static /* synthetic */ boolean isRegistered$default(ServiceLocator serviceLocator, String str, int i10, Object obj) {
        boolean z5 = true;
        if ((i10 & 1) != 0) {
            str = null;
        }
        if (str == null) {
            Intrinsics.h();
            throw null;
        }
        ReentrantReadWriteLock.ReadLock w6 = C.w(serviceLocator);
        try {
            if (!serviceLocator.transientFactories.containsKey(str) && !serviceLocator.singletonFactories.containsKey(str)) {
                if (!serviceLocator.singletonInstances.containsKey(str)) {
                    z5 = false;
                }
            }
            return z5;
        } finally {
            w6.unlock();
        }
    }

    public static /* synthetic */ void register$default(ServiceLocator serviceLocator, String str, Function1 factory, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        Intrinsics.d(factory, "factory");
        if (str != null) {
            serviceLocator.transientFactories.put(str, factory);
        } else {
            Intrinsics.h();
            throw null;
        }
    }

    public static /* synthetic */ void registerLazySingleton$default(ServiceLocator serviceLocator, String str, Function1 factory, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        Intrinsics.d(factory, "factory");
        if (str != null) {
            serviceLocator.singletonFactories.put(str, factory);
        } else {
            Intrinsics.h();
            throw null;
        }
    }

    public static /* synthetic */ void registerSingleton$default(ServiceLocator serviceLocator, Object service, String str, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        Intrinsics.d(service, "service");
        if (str != null) {
            serviceLocator.singletonInstances.put(str, service);
        } else {
            Intrinsics.h();
            throw null;
        }
    }

    public static /* synthetic */ Object resolve$default(ServiceLocator serviceLocator, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        if (str == null) {
            Intrinsics.h();
            throw null;
        }
        Function1 function1 = (Function1) serviceLocator.transientFactories.get(str);
        if (function1 != null) {
            function1.invoke(serviceLocator);
            Intrinsics.h();
            throw null;
        }
        ReentrantReadWriteLock.ReadLock w6 = C.w(serviceLocator);
        try {
            y.o(str, serviceLocator.singletonInstances);
            Intrinsics.h();
            throw null;
        } catch (Throwable th2) {
            w6.unlock();
            throw th2;
        }
    }

    private final Object resolveLazySingleton(String key) {
        ReentrantReadWriteLock reentrantReadWriteLock = this.lock;
        ReentrantReadWriteLock.ReadLock readLock = reentrantReadWriteLock.readLock();
        int i10 = 0;
        int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
        for (int i11 = 0; i11 < readHoldCount; i11++) {
            readLock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            Object obj = this.singletonInstances.get(key);
            if (obj != null) {
                return obj;
            }
            Function1<ServiceLocator, Object> function1 = this.singletonFactories.get(key);
            if (function1 == null) {
                throw new IllegalStateException("Service " + key + " not registered!");
            }
            Object invoke = function1.invoke(this);
            this.singletonInstances.put(key, invoke);
            this.singletonFactories.remove(key);
            while (i10 < readHoldCount) {
                readLock.lock();
                i10++;
            }
            writeLock.unlock();
            return invoke;
        } finally {
            while (i10 < readHoldCount) {
                readLock.lock();
                i10++;
            }
            writeLock.unlock();
        }
    }

    public static /* synthetic */ Object resolveOrNull$default(ServiceLocator serviceLocator, String str, int i10, Object obj) {
        boolean z5 = true;
        if ((i10 & 1) != 0) {
            str = null;
        }
        if (str == null) {
            Intrinsics.h();
            throw null;
        }
        ReentrantReadWriteLock.ReadLock w6 = C.w(serviceLocator);
        try {
            if (!serviceLocator.transientFactories.containsKey(str) && !serviceLocator.singletonFactories.containsKey(str)) {
                if (!serviceLocator.singletonInstances.containsKey(str)) {
                    z5 = false;
                }
            }
            if (!z5) {
                return null;
            }
            Function1 function1 = (Function1) serviceLocator.transientFactories.get(str);
            if (function1 != null) {
                function1.invoke(serviceLocator);
                Intrinsics.h();
                throw null;
            }
            w6 = C.w(serviceLocator);
            try {
                y.o(str, serviceLocator.singletonInstances);
                Intrinsics.h();
                throw null;
            } finally {
            }
        } finally {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object singletonInstances$lambda$0(ServiceLocator serviceLocator, String key) {
        Intrinsics.d(key, "key");
        return serviceLocator.resolveLazySingleton(key);
    }

    public final /* synthetic */ <T> boolean isRegistered(String name) {
        boolean z5;
        if (name == null) {
            Intrinsics.h();
            throw null;
        }
        ReentrantReadWriteLock.ReadLock w6 = C.w(this);
        try {
            if (!this.transientFactories.containsKey(name) && !this.singletonFactories.containsKey(name)) {
                if (!this.singletonInstances.containsKey(name)) {
                    z5 = false;
                    return z5;
                }
            }
            z5 = true;
            return z5;
        } finally {
            w6.unlock();
        }
    }

    public final /* synthetic */ <T> void register(String name, Function1<? super ServiceLocator, ? extends T> factory) {
        Intrinsics.d(factory, "factory");
        if (name != null) {
            this.transientFactories.put(name, factory);
        } else {
            Intrinsics.h();
            throw null;
        }
    }

    public final /* synthetic */ <T> void registerLazySingleton(String name, Function1<? super ServiceLocator, ? extends T> factory) {
        Intrinsics.d(factory, "factory");
        if (name != null) {
            this.singletonFactories.put(name, factory);
        } else {
            Intrinsics.h();
            throw null;
        }
    }

    public final /* synthetic */ <T> void registerSingleton(T service, String name) {
        Intrinsics.d(service, "service");
        if (name != null) {
            this.singletonInstances.put(name, service);
        } else {
            Intrinsics.h();
            throw null;
        }
    }

    public final /* synthetic */ <T> T resolve(String name) {
        if (name == null) {
            Intrinsics.h();
            throw null;
        }
        Function1 function1 = (Function1) this.transientFactories.get(name);
        if (function1 != null) {
            function1.invoke(this);
            Intrinsics.h();
            throw null;
        }
        ReentrantReadWriteLock.ReadLock w6 = C.w(this);
        try {
            y.o(name, this.singletonInstances);
            Intrinsics.h();
            throw null;
        } catch (Throwable th2) {
            w6.unlock();
            throw th2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0059 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final /* synthetic */ <T> T resolveOrNull(java.lang.String r4) {
        /*
            r3 = this;
            r0 = 0
            if (r4 == 0) goto L5e
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r1 = Rh.C.w(r3)
            java.util.Map r2 = access$getTransientFactories$p(r3)     // Catch: java.lang.Throwable -> L28
            boolean r2 = r2.containsKey(r4)     // Catch: java.lang.Throwable -> L28
            if (r2 != 0) goto L2a
            java.util.Map r2 = access$getSingletonFactories$p(r3)     // Catch: java.lang.Throwable -> L28
            boolean r2 = r2.containsKey(r4)     // Catch: java.lang.Throwable -> L28
            if (r2 != 0) goto L2a
            java.util.Map r2 = access$getSingletonInstances$p(r3)     // Catch: java.lang.Throwable -> L28
            boolean r2 = r2.containsKey(r4)     // Catch: java.lang.Throwable -> L28
            if (r2 == 0) goto L26
            goto L2a
        L26:
            r2 = 0
            goto L2b
        L28:
            r4 = move-exception
            goto L5a
        L2a:
            r2 = 1
        L2b:
            r1.unlock()
            if (r2 == 0) goto L59
            java.util.Map r1 = access$getTransientFactories$p(r3)
            java.lang.Object r1 = r1.get(r4)
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            if (r1 == 0) goto L45
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            r1.invoke(r3)
            kotlin.jvm.internal.Intrinsics.h()
            throw r0
        L45:
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r1 = Rh.C.w(r3)
            java.util.Map r2 = access$getSingletonInstances$p(r3)     // Catch: java.lang.Throwable -> L54
            kotlin.collections.y.o(r4, r2)     // Catch: java.lang.Throwable -> L54
            kotlin.jvm.internal.Intrinsics.h()     // Catch: java.lang.Throwable -> L54
            throw r0     // Catch: java.lang.Throwable -> L54
        L54:
            r4 = move-exception
            r1.unlock()
            throw r4
        L59:
            return r0
        L5a:
            r1.unlock()
            throw r4
        L5e:
            kotlin.jvm.internal.Intrinsics.h()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.adtechsdk.di.ServiceLocator.resolveOrNull(java.lang.String):java.lang.Object");
    }
}
