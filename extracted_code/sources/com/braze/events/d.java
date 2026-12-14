package com.braze.events;

import B5.C0194u;
import H5.f;
import Rh.C;
import com.braze.coroutine.BrazeCoroutineScope;
import com.braze.events.internal.g;
import com.braze.events.internal.q;
import com.braze.events.internal.r;
import com.braze.events.internal.u;
import com.braze.events.internal.v;
import com.braze.requests.n;
import com.braze.storage.e2;
import com.braze.storage.u0;
import com.braze.support.BrazeLogger;
import dl.J;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class d implements e {

    /* renamed from: j, reason: collision with root package name */
    public static final b f24486j = new b();

    /* renamed from: a, reason: collision with root package name */
    public final e2 f24487a;

    /* renamed from: b, reason: collision with root package name */
    public final u0 f24488b;

    /* renamed from: c, reason: collision with root package name */
    public final ConcurrentHashMap f24489c;

    /* renamed from: d, reason: collision with root package name */
    public final ConcurrentHashMap f24490d;

    /* renamed from: e, reason: collision with root package name */
    public final ConcurrentHashMap f24491e;

    /* renamed from: f, reason: collision with root package name */
    public final ReentrantLock f24492f;

    /* renamed from: g, reason: collision with root package name */
    public final ReentrantLock f24493g;

    /* renamed from: h, reason: collision with root package name */
    public final ReentrantLock f24494h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f24495i;

    public d(e2 sdkEnablementProvider, u0 delayedInitializationProvider, boolean z5) {
        Intrinsics.d(sdkEnablementProvider, "sdkEnablementProvider");
        Intrinsics.d(delayedInitializationProvider, "delayedInitializationProvider");
        this.f24487a = sdkEnablementProvider;
        this.f24488b = delayedInitializationProvider;
        this.f24489c = new ConcurrentHashMap();
        this.f24490d = new ConcurrentHashMap();
        this.f24491e = new ConcurrentHashMap();
        this.f24492f = new ReentrantLock();
        this.f24493g = new ReentrantLock();
        this.f24494h = new ReentrantLock();
        this.f24495i = !z5;
    }

    public static final String b() {
        return "Now allowing events to send";
    }

    public final void a() {
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new f(3), 7, (Object) null);
        this.f24495i = true;
        ReentrantLock reentrantLock = this.f24494h;
        reentrantLock.lock();
        try {
            for (Class cls : this.f24491e.keySet()) {
                Intrinsics.checkNotNull(cls);
                a(cls);
            }
            Unit unit = Unit.INSTANCE;
            reentrantLock.unlock();
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public final boolean c(Class eventClass, IEventSubscriber subscriber) {
        Intrinsics.d(eventClass, "eventClass");
        Intrinsics.d(subscriber, "subscriber");
        ReentrantLock reentrantLock = this.f24493g;
        reentrantLock.lock();
        try {
            ConcurrentHashMap concurrentHashMap = this.f24490d;
            CopyOnWriteArraySet copyOnWriteArraySet = (CopyOnWriteArraySet) concurrentHashMap.get(eventClass);
            if (copyOnWriteArraySet == null) {
                copyOnWriteArraySet = new CopyOnWriteArraySet();
                CopyOnWriteArraySet copyOnWriteArraySet2 = (CopyOnWriteArraySet) concurrentHashMap.putIfAbsent(eventClass, copyOnWriteArraySet);
                if (copyOnWriteArraySet2 != null) {
                    copyOnWriteArraySet = copyOnWriteArraySet2;
                }
            }
            boolean add = copyOnWriteArraySet.add(subscriber);
            a(eventClass);
            reentrantLock.unlock();
            return add;
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public final void d(Class eventClass, IEventSubscriber subscriber) {
        Intrinsics.d(eventClass, "eventClass");
        Intrinsics.d(subscriber, "subscriber");
        ReentrantLock reentrantLock = this.f24492f;
        reentrantLock.lock();
        try {
            ConcurrentHashMap concurrentHashMap = this.f24489c;
            CopyOnWriteArraySet copyOnWriteArraySet = (CopyOnWriteArraySet) concurrentHashMap.get(eventClass);
            if (copyOnWriteArraySet == null) {
                copyOnWriteArraySet = new CopyOnWriteArraySet();
                CopyOnWriteArraySet copyOnWriteArraySet2 = (CopyOnWriteArraySet) concurrentHashMap.putIfAbsent(eventClass, copyOnWriteArraySet);
                if (copyOnWriteArraySet2 != null) {
                    copyOnWriteArraySet = copyOnWriteArraySet2;
                }
            }
            copyOnWriteArraySet.add(subscriber);
            a(eventClass);
            reentrantLock.unlock();
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public final boolean b(Class eventClass, IEventSubscriber subscriber) {
        Intrinsics.d(eventClass, "eventClass");
        Intrinsics.d(subscriber, "subscriber");
        ReentrantLock reentrantLock = this.f24493g;
        reentrantLock.lock();
        try {
            CopyOnWriteArraySet copyOnWriteArraySet = (CopyOnWriteArraySet) this.f24490d.get(eventClass);
            if (copyOnWriteArraySet != null) {
                return copyOnWriteArraySet.remove(subscriber);
            }
            reentrantLock.unlock();
            return false;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void b(final Object obj, final Class eventClass) {
        n nVar;
        Intrinsics.d(eventClass, "eventClass");
        boolean z5 = true;
        if (!(obj instanceof u) && !(obj instanceof v) && ((!(obj instanceof com.braze.events.internal.dispatchmanager.c) || (nVar = ((com.braze.events.internal.dispatchmanager.c) obj).f24513d) == null || !((com.braze.requests.b) nVar).e().f25107d) && ((!(obj instanceof r) || !((r) obj).f24537a.e().f25107d) && ((!(obj instanceof q) || !((q) obj).f24536a.e().f25107d) && (!(obj instanceof g) || !((com.braze.requests.b) ((g) obj).f24518a).e().f25107d))))) {
            z5 = false;
        }
        boolean z6 = z5;
        if (this.f24487a.a() || this.f24488b.c()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, (BrazeLogger.Priority) null, (Throwable) null, z6, new D5.b(this, eventClass, obj, 2), 3, (Object) null);
            return;
        }
        if (obj == null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, (BrazeLogger.Priority) null, (Throwable) null, z6, new C0194u(2, eventClass), 3, (Object) null);
            return;
        }
        if (!this.f24495i) {
            final int i10 = 0;
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, (BrazeLogger.Priority) null, (Throwable) null, z6, new Function0() { // from class: J5.d
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    switch (i10) {
                        case 0:
                            return com.braze.events.d.a(eventClass, obj);
                        default:
                            return com.braze.events.d.b(eventClass, obj);
                    }
                }
            }, 3, (Object) null);
            a(obj, eventClass);
            return;
        }
        final int i11 = 1;
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, (BrazeLogger.Priority) null, (Throwable) null, z6, new Function0() { // from class: J5.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i11) {
                    case 0:
                        return com.braze.events.d.a(eventClass, obj);
                    default:
                        return com.braze.events.d.b(eventClass, obj);
                }
            }
        }, 3, (Object) null);
        b bVar = f24486j;
        HashSet a2 = b.a(this.f24489c, eventClass, this.f24492f);
        Iterator it = bVar.a(eventClass, a2).iterator();
        while (it.hasNext()) {
            J.x(BrazeCoroutineScope.INSTANCE, null, null, new c((IEventSubscriber) it.next(), obj, null), 3);
        }
        b bVar2 = f24486j;
        HashSet a10 = b.a(this.f24490d, eventClass, this.f24493g);
        Iterator it2 = bVar2.a(eventClass, a10).iterator();
        while (it2.hasNext()) {
            ((IEventSubscriber) it2.next()).trigger(obj);
        }
        if (a10.isEmpty() && a2.isEmpty()) {
            if (Intrinsics.areEqual(eventClass, NoMatchingTriggerEvent.class)) {
                final int i12 = 0;
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, BrazeLogger.Priority.f25327I, (Throwable) null, z6, new Function0() { // from class: J5.e
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        switch (i12) {
                            case 0:
                                return com.braze.events.d.a(eventClass, this);
                            default:
                                return com.braze.events.d.b(eventClass, this);
                        }
                    }
                }, 2, (Object) null);
            } else {
                final int i13 = 1;
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, BrazeLogger.Priority.f25327I, (Throwable) null, z6, new Function0() { // from class: J5.e
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        switch (i13) {
                            case 0:
                                return com.braze.events.d.a(eventClass, this);
                            default:
                                return com.braze.events.d.b(eventClass, this);
                        }
                    }
                }, 2, (Object) null);
                a(obj, eventClass);
            }
        }
    }

    public final void c() {
        ReentrantLock reentrantLock = this.f24492f;
        reentrantLock.lock();
        try {
            this.f24489c.clear();
            Unit unit = Unit.INSTANCE;
            reentrantLock.unlock();
            ReentrantLock reentrantLock2 = this.f24493g;
            reentrantLock2.lock();
            try {
                this.f24490d.clear();
            } finally {
                reentrantLock2.unlock();
            }
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public static final String d(Class cls) {
        return "Not publishing null message to event class ".concat(cls.getName());
    }

    public final boolean a(Class eventClass, IEventSubscriber subscriber) {
        Intrinsics.d(eventClass, "eventClass");
        Intrinsics.d(subscriber, "subscriber");
        ReentrantLock reentrantLock = this.f24492f;
        reentrantLock.lock();
        try {
            CopyOnWriteArraySet copyOnWriteArraySet = (CopyOnWriteArraySet) this.f24489c.get(eventClass);
            if (copyOnWriteArraySet != null) {
                return copyOnWriteArraySet.remove(subscriber);
            }
            reentrantLock.unlock();
            return false;
        } finally {
            reentrantLock.unlock();
        }
    }

    public static final String c(Class cls) {
        return C.o("Publishing cached event for class: ", cls);
    }

    public static final String a(d dVar, Class cls, Object obj) {
        return "SDK delayed initialization mode: " + dVar.f24488b.c() + " and GDPR disabled mode: " + dVar.f24487a.a() + ". Not publishing event class: " + cls.getName() + " and message: " + obj;
    }

    public static final String a(Class cls, Object obj) {
        return "Not publishing event class: " + cls.getName() + " and message: " + obj + " because events are not allowed to send yet. Adding to replay cache.";
    }

    public static final String a(Class cls, d dVar) {
        return "Event was published, but no subscribers were found. But not saving event for publishing later. Event class: " + cls + " " + dVar;
    }

    public final void a(Object obj, Class cls) {
        ReentrantLock reentrantLock = this.f24494h;
        reentrantLock.lock();
        if (obj == null) {
            reentrantLock.unlock();
            return;
        }
        try {
            if (this.f24491e.containsKey(cls)) {
                List list = (List) this.f24491e.get(cls);
                if (list != null) {
                    list.add(obj);
                } else {
                    this.f24491e.put(cls, CollectionsKt.f0(obj));
                }
            } else {
                this.f24491e.put(cls, CollectionsKt.f0(obj));
            }
            reentrantLock.unlock();
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public final void a(Class cls) {
        if (!this.f24495i) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new C0194u(3, cls), 7, (Object) null);
            return;
        }
        ReentrantLock reentrantLock = this.f24494h;
        reentrantLock.lock();
        try {
            if (this.f24491e.containsKey(cls)) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25328V, (Throwable) null, false, (Function0) new C0194u(4, cls), 6, (Object) null);
                Object remove = this.f24491e.remove(cls);
                Intrinsics.b(remove, "null cannot be cast to non-null type kotlin.collections.List<T of com.braze.events.EventMessenger.attemptPublishFromCache>");
                Iterator it = ((List) remove).iterator();
                while (it.hasNext()) {
                    b(it.next(), cls);
                }
            }
            Unit unit = Unit.INSTANCE;
            reentrantLock.unlock();
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public static final String b(Class cls, Object obj) {
        return cls.getName() + " fired:\n" + obj;
    }

    public static final String b(Class cls, d dVar) {
        return "Event was published, but no subscribers were found. Saving event for later publishing to a matching subscriber. Event class: " + cls + " this " + dVar;
    }

    public static final String b(Class cls) {
        return "Not publishing cached event for class: " + cls + " because events are not allowed to send yet.";
    }
}
