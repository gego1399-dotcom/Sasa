package com.braze.managers;

import B.C0132e;
import B.I;
import android.content.Context;
import com.braze.coroutine.BrazeCoroutineScope;
import com.braze.events.IEventSubscriber;
import com.braze.managers.h1;
import com.braze.storage.k2;
import com.braze.support.BrazeLogger;
import com.braze.support.DateTimeUtils;
import dl.InterfaceC3061p0;
import dl.J;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes.dex */
public final class h1 {

    /* renamed from: k, reason: collision with root package name */
    public static final c1 f24662k = new c1();

    /* renamed from: a, reason: collision with root package name */
    public final k2 f24663a;

    /* renamed from: b, reason: collision with root package name */
    public final com.braze.events.d f24664b;

    /* renamed from: c, reason: collision with root package name */
    public d1 f24665c;

    /* renamed from: d, reason: collision with root package name */
    public long f24666d;

    /* renamed from: e, reason: collision with root package name */
    public int f24667e;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f24668f;

    /* renamed from: g, reason: collision with root package name */
    public int f24669g;

    /* renamed from: h, reason: collision with root package name */
    public final ReentrantLock f24670h;

    /* renamed from: i, reason: collision with root package name */
    public InterfaceC3061p0 f24671i;

    /* renamed from: j, reason: collision with root package name */
    public final AtomicInteger f24672j;

    public h1(k2 serverConfigStorageProvider, com.braze.events.d internalPublisher, Context context) {
        Intrinsics.d(serverConfigStorageProvider, "serverConfigStorageProvider");
        Intrinsics.d(internalPublisher, "internalPublisher");
        Intrinsics.d(context, "context");
        this.f24663a = serverConfigStorageProvider;
        this.f24664b = internalPublisher;
        this.f24665c = new d1();
        this.f24666d = DateTimeUtils.nowInSeconds();
        this.f24668f = new ArrayList();
        this.f24670h = new ReentrantLock();
        this.f24672j = new AtomicInteger(0);
        if (g()) {
            c();
        }
        final int i10 = 0;
        internalPublisher.c(com.braze.events.internal.q.class, new IEventSubscriber(this) { // from class: M5.j

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ h1 f10173b;

            {
                this.f10173b = this;
            }

            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) {
                switch (i10) {
                    case 0:
                        h1.a(this.f10173b, (com.braze.events.internal.q) obj);
                        break;
                    default:
                        h1.a(this.f10173b, (com.braze.events.internal.t) obj);
                        break;
                }
            }
        });
        final int i11 = 1;
        internalPublisher.c(com.braze.events.internal.t.class, new IEventSubscriber(this) { // from class: M5.j

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ h1 f10173b;

            {
                this.f10173b = this;
            }

            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) {
                switch (i11) {
                    case 0:
                        h1.a(this.f10173b, (com.braze.events.internal.q) obj);
                        break;
                    default:
                        h1.a(this.f10173b, (com.braze.events.internal.t) obj);
                        break;
                }
            }
        });
    }

    public static final void a(h1 h1Var, com.braze.events.internal.q it) {
        Intrinsics.d(it, "it");
        if (it.f24536a instanceof com.braze.requests.w) {
            h1Var.f24672j.decrementAndGet();
            J.x(BrazeCoroutineScope.INSTANCE, null, null, new b1(h1Var, null), 3);
        }
    }

    public static final String b() {
        return "Shutting down SDK Debugger due to being past expiration time";
    }

    public static final String d() {
        return "Initializing SDK Debugger";
    }

    public static final String e() {
        return "SDK Debugger transitioned from disabled to enabled. Initializing SDK Debugger.";
    }

    public static final String f() {
        return "SDK Debugger transitioned from enabled to disabled. Shutting down SDK Debugger.";
    }

    public static final String h() {
        return "Debugging session has expired. Disabling SDK Debugger.";
    }

    public static final String j() {
        return "Shutting down SDK Debugger";
    }

    public final void c() {
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new M5.h(5), 7, (Object) null);
        brazeLogger.setSdkDebuggerCallback$android_sdk_base_release(new f1(this));
        this.f24664b.b(new com.braze.events.internal.u(), com.braze.events.internal.u.class);
    }

    public final boolean g() {
        h1 h1Var;
        this.f24665c.f24637a = this.f24663a.L();
        d1 d1Var = this.f24665c;
        if (d1Var.f24637a) {
            d1Var.f24639c = this.f24663a.y();
            this.f24665c.f24640d = this.f24663a.A();
            this.f24665c.f24641e = this.f24663a.B();
            this.f24665c.f24642f = this.f24663a.C();
            this.f24665c.f24638b = Long.valueOf(this.f24663a.z());
        }
        Long l10 = this.f24665c.f24638b;
        if (l10 != null) {
            if (DateTimeUtils.nowInSeconds() > l10.longValue()) {
                h1Var = this;
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) h1Var, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new H5.f(24), 7, (Object) null);
                h1Var.f24665c = new d1();
                return h1Var.f24665c.f24637a;
            }
        }
        h1Var = this;
        return h1Var.f24665c.f24637a;
    }

    public final void i() {
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new M5.h(2), 7, (Object) null);
        brazeLogger.setSdkDebuggerCallback$android_sdk_base_release(null);
        this.f24665c = new d1();
        ReentrantLock reentrantLock = this.f24670h;
        reentrantLock.lock();
        try {
            this.f24668f.clear();
            this.f24669g = 0;
            Unit unit = Unit.INSTANCE;
        } finally {
            reentrantLock.unlock();
        }
    }

    public static final void a(h1 h1Var, com.braze.events.internal.t newConfig) {
        Intrinsics.d(newConfig, "newConfig");
        d1 d1Var = h1Var.f24665c;
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, (Object) h1Var, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new C0132e(15, newConfig, d1Var), 7, (Object) null);
        if (newConfig.f24538a.f24638b == null) {
            BrazeLogger.brazelog$default(brazeLogger, (Object) h1Var, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new I(17, d1Var), 7, (Object) null);
            newConfig.f24538a.f24638b = d1Var.f24638b;
        }
        d1 d1Var2 = newConfig.f24538a;
        if (d1Var2.f24639c == null) {
            d1Var2.f24639c = d1Var.f24639c;
        }
        h1Var.f24665c = d1Var2;
        BrazeLogger.Priority priority = BrazeLogger.Priority.f25328V;
        BrazeLogger.brazelog$default(brazeLogger, (Object) h1Var, priority, (Throwable) null, false, (Function0) new I(18, newConfig), 6, (Object) null);
        h1Var.f24663a.a(newConfig.f24538a);
        boolean z5 = d1Var.f24637a;
        if (!z5 && h1Var.f24665c.f24637a) {
            BrazeLogger.brazelog$default(brazeLogger, (Object) h1Var, priority, (Throwable) null, false, (Function0) new M5.h(3), 6, (Object) null);
            h1Var.c();
        } else {
            if (!z5 || h1Var.f24665c.f24637a) {
                return;
            }
            BrazeLogger.brazelog$default(brazeLogger, (Object) h1Var, priority, (Throwable) null, false, (Function0) new M5.h(4), 6, (Object) null);
            h1Var.i();
        }
    }

    public static final String a(com.braze.events.internal.t tVar, d1 d1Var) {
        return "Received SdkDebuggerConfigUpdateEvent. Updating SDK Debugger config with " + tVar.a() + ".\nOld config " + d1Var;
    }

    public static final String a(d1 d1Var) {
        return "updating expiration time to " + d1Var.b();
    }

    public static final String a(com.braze.events.internal.t tVar) {
        return "Updating SDK Debugger config with " + tVar.a();
    }

    public final void a(String tag, BrazeLogger.Priority priority, String message, Throwable th2) {
        Intrinsics.d(tag, "tag");
        Intrinsics.d(priority, "priority");
        Intrinsics.d(message, "message");
        if (!this.f24665c.f() || StringsKt.w1(message, "Braze v40.1.1 .", false)) {
            return;
        }
        String str = "";
        Object obj = th2;
        if (th2 == null) {
            obj = "";
        }
        for (String str2 : StringsKt.Q1(priority + " " + tag + ": " + message + " " + obj, new String[]{"\n"}, 0, 6)) {
            if (str2.length() + str.length() > this.f24665c.e()) {
                a(priority + ": " + ((Object) str));
                str = str2;
            } else {
                str = ((Object) str) + "\n" + str2;
            }
        }
        if (str.length() > 0) {
            a(str);
        }
        J.x(BrazeCoroutineScope.INSTANCE, null, null, new g1(this, null), 3);
    }

    public final void a(String str) {
        com.braze.models.o oVar = new com.braze.models.o(str);
        ReentrantLock reentrantLock = this.f24670h;
        reentrantLock.lock();
        try {
            this.f24668f.add(oVar);
            int length = this.f24669g + oVar.f24846a.length();
            this.f24669g = length;
            if (length > 1048576) {
                while (this.f24669g > 838860) {
                    this.f24669g -= ((com.braze.models.o) this.f24668f.remove(0)).f24846a.length();
                    this.f24667e++;
                }
            }
            Unit unit = Unit.INSTANCE;
            reentrantLock.unlock();
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public final Unit a() {
        Long b7;
        if (this.f24665c.f() && this.f24665c.a() != null && this.f24665c.b() != null && (((b7 = this.f24665c.b()) == null || b7.longValue() != 0) && this.f24672j.get() <= 0)) {
            Long b8 = this.f24665c.b();
            if (b8 != null) {
                if (DateTimeUtils.nowInSeconds() > b8.longValue()) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new M5.h(6), 7, (Object) null);
                    i();
                    return Unit.INSTANCE;
                }
            }
            if (DateTimeUtils.nowInSeconds() <= this.f24665c.d() + this.f24666d && this.f24669g <= this.f24665c.c()) {
                if (this.f24671i == null) {
                    this.f24671i = BrazeCoroutineScope.launchDelayed$default(BrazeCoroutineScope.INSTANCE, new Long(TimeUnit.SECONDS.toMillis((this.f24665c.d() + this.f24666d) - DateTimeUtils.nowInSeconds())), null, new e1(this, null), 2, null);
                }
            } else {
                ArrayList arrayList = new ArrayList();
                ReentrantLock reentrantLock = this.f24670h;
                reentrantLock.lock();
                try {
                    Iterator it = this.f24668f.iterator();
                    int i10 = 0;
                    int i11 = 0;
                    while (it.hasNext()) {
                        com.braze.models.o oVar = (com.braze.models.o) it.next();
                        int i12 = this.f24667e;
                        if (i12 != 0) {
                            String str = "Removed " + i12 + " logs due to buffer overflow";
                            arrayList.add(new com.braze.models.o(str));
                            this.f24667e = 0;
                            i11 += str.length();
                        }
                        int length = oVar.c().length() + i11;
                        if (length <= this.f24665c.e()) {
                            arrayList.add(oVar);
                            i11 = length;
                        }
                    }
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        this.f24668f.remove((com.braze.models.o) it2.next());
                    }
                    Iterator it3 = this.f24668f.iterator();
                    while (it3.hasNext()) {
                        i10 += ((com.braze.models.o) it3.next()).c().length();
                    }
                    this.f24669g = i10;
                    this.f24666d = DateTimeUtils.nowInSeconds();
                    Unit unit = Unit.INSTANCE;
                    reentrantLock.unlock();
                    InterfaceC3061p0 interfaceC3061p0 = this.f24671i;
                    if (interfaceC3061p0 != null) {
                        interfaceC3061p0.b(null);
                    }
                    this.f24671i = null;
                    if (!arrayList.isEmpty()) {
                        this.f24672j.incrementAndGet();
                        this.f24664b.b(new com.braze.events.internal.v(arrayList), com.braze.events.internal.v.class);
                    }
                } catch (Throwable th2) {
                    reentrantLock.unlock();
                    throw th2;
                }
            }
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }
}
