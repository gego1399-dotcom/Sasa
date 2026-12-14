package com.braze.requests.framework;

import A.B;
import P.C0655c;
import com.braze.coroutine.BrazeCoroutineScope;
import com.braze.events.IEventSubscriber;
import com.braze.events.internal.o;
import com.braze.managers.j1;
import com.braze.models.outgoing.k;
import com.braze.requests.m;
import com.braze.requests.n;
import com.braze.requests.p;
import com.braze.requests.u;
import com.braze.support.BrazeLogger;
import com.braze.support.DateTimeUtils;
import dl.H;
import dl.InterfaceC3061p0;
import dl.J;
import dl.M;
import dl.N;
import dl.w0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.l;

/* loaded from: classes.dex */
public final class g {
    public static final String n = BrazeLogger.getBrazeLogTag((Class<?>) g.class);

    /* renamed from: o, reason: collision with root package name */
    public static final long f25029o = TimeUnit.HOURS.toMillis(1);

    /* renamed from: p, reason: collision with root package name */
    public static final long f25030p = TimeUnit.MINUTES.toMillis(1);

    /* renamed from: a, reason: collision with root package name */
    public final com.braze.dispatch.h f25031a;

    /* renamed from: b, reason: collision with root package name */
    public final u f25032b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f25033c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f25034d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedHashMap f25035e;

    /* renamed from: f, reason: collision with root package name */
    public M f25036f;

    /* renamed from: g, reason: collision with root package name */
    public final ReentrantLock f25037g;

    /* renamed from: h, reason: collision with root package name */
    public String f25038h;

    /* renamed from: i, reason: collision with root package name */
    public long f25039i;

    /* renamed from: j, reason: collision with root package name */
    public long f25040j;

    /* renamed from: k, reason: collision with root package name */
    public final AtomicInteger f25041k;

    /* renamed from: l, reason: collision with root package name */
    public final com.braze.requests.util.f f25042l;
    public com.braze.enums.e m;

    public g(com.braze.dispatch.h dispatchDataProvider, u requestExecutor, boolean z5, boolean z6) {
        Intrinsics.d(dispatchDataProvider, "dispatchDataProvider");
        Intrinsics.d(requestExecutor, "requestExecutor");
        this.f25031a = dispatchDataProvider;
        this.f25032b = requestExecutor;
        this.f25033c = z5;
        this.f25034d = z6;
        this.f25035e = new LinkedHashMap();
        this.f25037g = new ReentrantLock();
        this.f25039i = -1L;
        this.f25040j = -1L;
        this.f25041k = new AtomicInteger(0);
        this.f25042l = new com.braze.requests.util.f(dispatchDataProvider.f24408a.f24709o.n(), dispatchDataProvider.f24408a.f24709o.o(), com.braze.requests.util.e.a(dispatchDataProvider, "com.braze.requestframework.tokenbucket", ""));
        this.m = com.braze.enums.e.f24450c;
        final int i10 = 0;
        dispatchDataProvider.f24408a.n.c(com.braze.events.internal.dispatchmanager.c.class, new IEventSubscriber(this) { // from class: Y5.f

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ com.braze.requests.framework.g f18654b;

            {
                this.f18654b = this;
            }

            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) {
                switch (i10) {
                    case 0:
                        com.braze.requests.framework.g.a(this.f18654b, (com.braze.events.internal.dispatchmanager.c) obj);
                        break;
                    default:
                        com.braze.requests.framework.g.a(this.f18654b, (o) obj);
                        break;
                }
            }
        });
        final int i11 = 1;
        dispatchDataProvider.f24408a.n.c(o.class, new IEventSubscriber(this) { // from class: Y5.f

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ com.braze.requests.framework.g f18654b;

            {
                this.f18654b = this;
            }

            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) {
                switch (i11) {
                    case 0:
                        com.braze.requests.framework.g.a(this.f18654b, (com.braze.events.internal.dispatchmanager.c) obj);
                        break;
                    default:
                        com.braze.requests.framework.g.a(this.f18654b, (o) obj);
                        break;
                }
            }
        });
    }

    public static final void a(g gVar, com.braze.events.internal.dispatchmanager.c cVar) {
        Intrinsics.d(cVar, "<destruct>");
        com.braze.events.internal.dispatchmanager.b bVar = cVar.f24510a;
        n nVar = cVar.f24513d;
        ReentrantLock reentrantLock = gVar.f25037g;
        reentrantLock.lock();
        try {
            if (bVar == com.braze.events.internal.dispatchmanager.b.f24507d && nVar != null) {
                gVar.a(nVar);
            }
            Unit unit = Unit.INSTANCE;
            reentrantLock.unlock();
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public static final String b() {
        return "Starting request sweeper job.";
    }

    public static final String e() {
        return "Skipping request sending due to lacking a global request rate limiting token.";
    }

    public static final String f() {
        return "Skipping request sending due to lacking an endpoint request rate limiting token.";
    }

    public static final String h() {
        return "Got call to shutdown request framework";
    }

    public static final String j() {
        return "Kicking off request framework.";
    }

    public final AtomicInteger c() {
        return this.f25041k;
    }

    public final String d() {
        return this.f25038h;
    }

    public final void g() {
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, n, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new W8.c(25), 14, (Object) null);
        InterfaceC3061p0 interfaceC3061p0 = this.f25036f;
        if (interfaceC3061p0 != null) {
            ((w0) interfaceC3061p0).b(null);
        }
        j1 j1Var = this.f25031a.f24408a;
        com.braze.requests.f fVar = new com.braze.requests.f(j1Var.f24709o, j1Var.f24698b.getBaseUrlForRequests(), new k(null, null, null));
        this.f25031a.a((n) fVar);
        long nowInMillisecondsSystemClock = DateTimeUtils.nowInMillisecondsSystemClock();
        a(nowInMillisecondsSystemClock, fVar, new h(fVar, nowInMillisecondsSystemClock, nowInMillisecondsSystemClock), new f(), false);
    }

    public final void i() {
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new defpackage.c(11), 7, (Object) null);
        a();
    }

    public static final String b(long j10, h hVar) {
        return "Running at " + j10 + " for request " + hVar.a(j10);
    }

    public static final String b(g gVar, long j10) {
        return gVar.b(j10);
    }

    public final String b(long j10) {
        LinkedHashMap linkedHashMap = this.f25035e;
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add((b) ((Map.Entry) it.next()).getValue());
        }
        String T7 = CollectionsKt.T(arrayList, "\n\n", null, null, new C0655c(j10, 4), 30);
        boolean z5 = this.f25033c;
        String str = this.f25038h;
        long j11 = this.f25039i - j10;
        long j12 = this.f25040j - j10;
        int i10 = this.f25041k.get();
        com.braze.requests.util.f fVar = this.f25042l;
        com.braze.enums.e eVar = this.m;
        String a2 = this.f25031a.f24408a.f24715v.a();
        StringBuilder sb2 = new StringBuilder("RequestFramework->\n            |mockAllNetworkRequests=");
        sb2.append(z5);
        sb2.append("\n            |lastSdkAuthFailedToken=");
        sb2.append(str);
        sb2.append("\n            |lastSdkAuthFailureAt=");
        sb2.append(j11);
        B.y(sb2, "\n            |sdkAuthFailureBackoffUntil=", j12, "\n            |invalidApiKeyErrorCounter=");
        sb2.append(i10);
        sb2.append("\n            |globalRequestRateLimiter=");
        sb2.append(fVar);
        sb2.append("\n            |lastNetworkLevel=");
        sb2.append(eVar);
        sb2.append("\n            |currentSdkAuthToken=");
        sb2.append(a2);
        sb2.append("\n            |endpointQueues=\n            | \n            |");
        sb2.append(T7);
        sb2.append("\n            |  \n            |\n        ");
        return l.Z0(sb2.toString());
    }

    public final void a(long j10, b queue) {
        Intrinsics.d(queue, "queue");
        if (j10 <= queue.f25019f) {
            return;
        }
        queue.b(j10);
        ArrayList arrayList = queue.f25018e;
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            h hVar = (h) next;
            if (hVar.f25046d.a() && j10 >= hVar.f25044b) {
                arrayList2.add(next);
            }
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            a(j10, queue, (h) it2.next());
        }
    }

    public static final void a(g gVar, o it) {
        Intrinsics.d(it, "it");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, n, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new M5.i(it, 1), 14, (Object) null);
        gVar.m = it.f24534b;
    }

    public static final String a(o oVar) {
        return "Got network change event: " + oVar;
    }

    public static void a(g gVar) {
        long nowInMillisecondsSystemClock = DateTimeUtils.nowInMillisecondsSystemClock();
        ReentrantLock reentrantLock = gVar.f25037g;
        reentrantLock.lock();
        try {
            if ((!gVar.f25034d || gVar.m != com.braze.enums.e.f24448a) && ((gVar.f25038h == null || nowInMillisecondsSystemClock >= gVar.f25040j || !Intrinsics.areEqual(gVar.f25031a.f24408a.f24715v.a(), gVar.f25038h)) && gVar.a(nowInMillisecondsSystemClock))) {
                Iterator it = gVar.f25035e.entrySet().iterator();
                while (it.hasNext()) {
                    gVar.a(nowInMillisecondsSystemClock, (b) ((Map.Entry) it.next()).getValue());
                }
            }
            Unit unit = Unit.INSTANCE;
            reentrantLock.unlock();
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public static final CharSequence b(long j10, b it) {
        Intrinsics.d(it, "it");
        return it.d(j10);
    }

    public final void a() {
        M m = this.f25036f;
        if (m == null || !m.i()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25328V, (Throwable) null, false, (Function0) new defpackage.c(14), 6, (Object) null);
            BrazeCoroutineScope brazeCoroutineScope = BrazeCoroutineScope.INSTANCE;
            H h6 = H.f42932a;
            N e10 = J.e(brazeCoroutineScope, null, new d(this, null), 1);
            this.f25036f = e10;
            e10.start();
        }
    }

    public final void a(long j10, b bVar, h hVar) {
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, this, (BrazeLogger.Priority) null, (Throwable) null, bVar.c(), new Y5.c(j10, hVar), 3, (Object) null);
        if (!a(j10)) {
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new defpackage.c(12), 7, (Object) null);
            return;
        }
        com.braze.requests.util.f b7 = bVar.b();
        if (b7 == null || b7.a(j10) >= 1.0d) {
            n a2 = this.f25031a.a(hVar.f25043a);
            e eVar = new e(this, hVar, bVar);
            hVar.a(j10, i.f25053c);
            com.braze.requests.util.f b8 = bVar.b();
            Integer num = null;
            Integer valueOf = b8 == null ? null : Integer.valueOf((int) b8.a(j10));
            if (valueOf != null) {
                int intValue = valueOf.intValue() - 1;
                if (intValue < 0) {
                    intValue = 0;
                }
                num = Integer.valueOf(intValue);
            }
            hVar.f25048f = num;
            int a10 = ((int) this.f25042l.a(j10)) - 1;
            hVar.f25047e = a10 >= 0 ? a10 : 0;
            if (a(j10, a2, hVar, eVar, false)) {
                return;
            }
            a(j10, hVar);
            bVar.a(j10, hVar);
            return;
        }
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new defpackage.c(13), 7, (Object) null);
        com.braze.requests.util.f b10 = bVar.b();
        hVar.f25044b = (b10 != null ? b10.b() : 0L) + j10;
    }

    public final boolean a(final long j10, n nVar, final h hVar, c cVar, boolean z5) {
        p pVar;
        final boolean z6 = nVar.a() || this.f25033c;
        if (z6) {
            pVar = this.f25031a.f24408a.f24694E;
        } else {
            pVar = this.f25032b;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, true, new Function0() { // from class: Y5.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return com.braze.requests.framework.g.a(z6, hVar, j10);
            }
        }, 3, (Object) null);
        pVar.a(hVar, cVar, z5);
        return z6;
    }

    public static final String a(boolean z5, h hVar, long j10) {
        return B.B("Running on ", z5 ? "no-op" : "network", " executor for ", hVar.a(j10));
    }

    public final void a(n request) {
        b bVar;
        Intrinsics.d(request, "request");
        m c2 = request.c();
        if (!this.f25035e.containsKey(c2)) {
            int ordinal = c2.ordinal();
            if (ordinal == 0) {
                bVar = new com.braze.requests.framework.queue.a(this.f25031a);
            } else if (ordinal == 1) {
                bVar = new com.braze.requests.framework.queue.f(this.f25031a);
            } else if (ordinal == 2) {
                bVar = new com.braze.requests.framework.queue.c(this.f25031a);
            } else if (ordinal != 3) {
                switch (ordinal) {
                    case 9:
                        bVar = new com.braze.requests.framework.queue.g(this.f25031a);
                        break;
                    case 10:
                        bVar = new com.braze.requests.framework.queue.h(this.f25031a);
                        break;
                    case 11:
                        bVar = new com.braze.requests.framework.queue.e(this.f25031a);
                        break;
                    default:
                        bVar = new com.braze.requests.framework.queue.d(c2, this.f25031a);
                        break;
                }
            } else {
                bVar = new com.braze.requests.framework.queue.i(this.f25031a);
            }
            this.f25035e.put(c2, bVar);
        } else {
            bVar = (b) this.f25035e.get(c2);
        }
        if (bVar == null) {
            return;
        }
        long nowInMillisecondsSystemClock = DateTimeUtils.nowInMillisecondsSystemClock();
        bVar.a(nowInMillisecondsSystemClock, request);
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, true, (Function0) new Y5.e(this, nowInMillisecondsSystemClock, 1), 3, (Object) null);
        a();
    }

    public static final String a(g gVar, long j10) {
        return gVar.b(j10);
    }

    public final void a(long j10, h requestInfo) {
        Intrinsics.d(requestInfo, "requestInfo");
        this.f25042l.a();
        if (!a(j10)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new Y5.d(requestInfo, j10, this.f25042l.b(), this, 1), 7, (Object) null);
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, true, (Function0) new Y5.e(this, j10, 0), 3, (Object) null);
    }

    public static final String a(h hVar, long j10, long j11, g gVar) {
        return "Delaying next request after " + hVar.a(j10) + " until next token is available in " + j11 + "ms - '" + DateTimeUtils.formatDateFromMillis$default(j10 + j11, null, null, 3, null) + "'\n" + gVar.f25042l;
    }

    public final boolean a(long j10) {
        return !this.f25031a.f24408a.f24709o.J() || this.f25042l.a(j10) >= 1.0d;
    }
}
