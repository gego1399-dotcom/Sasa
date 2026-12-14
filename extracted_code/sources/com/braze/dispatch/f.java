package com.braze.dispatch;

import A.B;
import B.I;
import B5.C0192s;
import C5.o;
import Rh.C;
import android.content.Context;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.os.Build;
import com.braze.Braze;
import com.braze.coroutine.BrazeCoroutineScope;
import com.braze.events.IEventSubscriber;
import com.braze.events.internal.a0;
import com.braze.events.internal.b0;
import com.braze.support.BrazeLogger;
import dl.InterfaceC3061p0;
import dl.J;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class f {
    public static final String m = BrazeLogger.getBrazeLogTag((Class<?>) f.class);

    /* renamed from: a, reason: collision with root package name */
    public final Context f24395a;

    /* renamed from: b, reason: collision with root package name */
    public final com.braze.events.d f24396b;

    /* renamed from: c, reason: collision with root package name */
    public final a f24397c;

    /* renamed from: d, reason: collision with root package name */
    public final d f24398d;

    /* renamed from: e, reason: collision with root package name */
    public final b f24399e;

    /* renamed from: f, reason: collision with root package name */
    public com.braze.enums.f f24400f;

    /* renamed from: g, reason: collision with root package name */
    public long f24401g;

    /* renamed from: h, reason: collision with root package name */
    public volatile boolean f24402h;

    /* renamed from: i, reason: collision with root package name */
    public final ConnectivityManager f24403i;

    /* renamed from: j, reason: collision with root package name */
    public com.braze.enums.e f24404j;

    /* renamed from: k, reason: collision with root package name */
    public InterfaceC3061p0 f24405k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f24406l;

    public f(Context context, com.braze.events.d internalEventPublisher, a dataSyncConfigurationProvider) {
        Intrinsics.d(context, "context");
        Intrinsics.d(internalEventPublisher, "internalEventPublisher");
        Intrinsics.d(dataSyncConfigurationProvider, "dataSyncConfigurationProvider");
        this.f24395a = context;
        this.f24396b = internalEventPublisher;
        this.f24397c = dataSyncConfigurationProvider;
        this.f24400f = com.braze.enums.f.f24454b;
        this.f24401g = -1L;
        Object systemService = context.getSystemService("connectivity");
        Intrinsics.b(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        this.f24403i = (ConnectivityManager) systemService;
        this.f24404j = com.braze.enums.e.f24450c;
        if (Build.VERSION.SDK_INT >= 30) {
            this.f24399e = new b(this);
        } else {
            this.f24398d = new d(this);
        }
        a(internalEventPublisher);
    }

    public static final String d() {
        return "The data sync policy is already running. Ignoring request.";
    }

    public static final String e() {
        return "Data sync started";
    }

    public static final String g() {
        return "The data sync policy is not running. Ignoring request.";
    }

    public static final String h() {
        return "Data sync stopped";
    }

    public static final String j() {
        return "Failed to unregister Connectivity callback";
    }

    public final InterfaceC3061p0 a(long j10) {
        if (this.f24401g >= 1000) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25328V, (Throwable) null, false, (Function0) new C0192s(j10, this), 6, (Object) null);
            return J.x(BrazeCoroutineScope.INSTANCE, null, null, new e(this, j10, null), 3);
        }
        Braze.INSTANCE.getInstance(this.f24395a).requestImmediateDataFlush();
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new I(8, this), 7, (Object) null);
        return null;
    }

    public final void b(final long j10) {
        InterfaceC3061p0 interfaceC3061p0 = this.f24405k;
        if (interfaceC3061p0 != null) {
            interfaceC3061p0.b(null);
        }
        this.f24405k = null;
        if (this.f24401g >= 1000) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: H5.c
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return com.braze.dispatch.f.c(j10);
                }
            }, 7, (Object) null);
            this.f24405k = a(j10);
        }
    }

    public final synchronized void c() {
        if (this.f24402h) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new o(26), 7, (Object) null);
            return;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new o(27), 7, (Object) null);
        if (Build.VERSION.SDK_INT >= 30) {
            ConnectivityManager connectivityManager = this.f24403i;
            b bVar = this.f24399e;
            if (bVar == null) {
                Intrinsics.k("connectivityNetworkCallback");
                throw null;
            }
            connectivityManager.registerDefaultNetworkCallback(bVar);
            a(this.f24403i.getNetworkCapabilities(this.f24403i.getActiveNetwork()));
        } else {
            this.f24395a.registerReceiver(this.f24398d, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        }
        b(this.f24401g);
        this.f24402h = true;
    }

    public final synchronized void f() {
        if (!this.f24402h) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new H5.b(1), 7, (Object) null);
            return;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new H5.b(2), 7, (Object) null);
        InterfaceC3061p0 interfaceC3061p0 = this.f24405k;
        if (interfaceC3061p0 != null) {
            interfaceC3061p0.b(null);
        }
        this.f24405k = null;
        i();
        this.f24402h = false;
    }

    public final void i() {
        try {
            if (Build.VERSION.SDK_INT < 30) {
                this.f24395a.unregisterReceiver(this.f24398d);
                return;
            }
            ConnectivityManager connectivityManager = this.f24403i;
            b bVar = this.f24399e;
            if (bVar != null) {
                connectivityManager.unregisterNetworkCallback(bVar);
            } else {
                Intrinsics.k("connectivityNetworkCallback");
                throw null;
            }
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new H5.b(0), 4, (Object) null);
        }
    }

    public static final String d(f fVar) {
        return B.l("Flush interval was too low (", fVar.f24401g, "), moving to minimum of 1000 ms");
    }

    public static final String a(long j10, f fVar) {
        return C.l(fVar.f24401g, " ms", j0.f.n("Kicking off the Sync Job. initialDelaysMs: ", j10, ": currentIntervalMs "));
    }

    public final void b() {
        long j10;
        int intValue;
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.Priority priority = BrazeLogger.Priority.f25328V;
        final int i10 = 0;
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, priority, (Throwable) null, false, new Function0(this) { // from class: H5.a

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ com.braze.dispatch.f f6166b;

            {
                this.f6166b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i10) {
                    case 0:
                        return com.braze.dispatch.f.c(this.f6166b);
                    case 1:
                        return com.braze.dispatch.f.d(this.f6166b);
                    default:
                        return com.braze.dispatch.f.b(this.f6166b);
                }
            }
        }, 6, (Object) null);
        long j11 = this.f24401g;
        final int i11 = 2;
        if (this.f24400f != com.braze.enums.f.f24454b && !this.f24406l) {
            int ordinal = this.f24404j.ordinal();
            final int i12 = 1;
            if (ordinal != 0) {
                if (ordinal == 1) {
                    a aVar = this.f24397c;
                    aVar.getClass();
                    com.braze.configuration.b bVar = com.braze.configuration.b.f24357b;
                    intValue = aVar.getIntValue("com_braze_data_flush_interval_bad_network", 60);
                } else if (ordinal == 2) {
                    a aVar2 = this.f24397c;
                    aVar2.getClass();
                    com.braze.configuration.b bVar2 = com.braze.configuration.b.f24357b;
                    intValue = aVar2.getIntValue("com_braze_data_flush_interval_good_network", 30);
                } else if (ordinal == 3) {
                    a aVar3 = this.f24397c;
                    aVar3.getClass();
                    com.braze.configuration.b bVar3 = com.braze.configuration.b.f24357b;
                    intValue = aVar3.getIntValue("com_braze_data_flush_interval_great_network", 10);
                } else {
                    throw new NoWhenBranchMatchedException();
                }
                j10 = intValue * 1000;
            } else {
                j10 = -1;
            }
            this.f24401g = j10;
            if (j10 != -1 && j10 < 1000) {
                BrazeLogger.brazelog$default(brazeLogger, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) null, false, new Function0(this) { // from class: H5.a

                    /* renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ com.braze.dispatch.f f6166b;

                    {
                        this.f6166b = this;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        switch (i12) {
                            case 0:
                                return com.braze.dispatch.f.c(this.f6166b);
                            case 1:
                                return com.braze.dispatch.f.d(this.f6166b);
                            default:
                                return com.braze.dispatch.f.b(this.f6166b);
                        }
                    }
                }, 6, (Object) null);
                this.f24401g = 1000L;
            }
        } else {
            this.f24401g = -1L;
        }
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, priority, (Throwable) null, false, new Function0(this) { // from class: H5.a

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ com.braze.dispatch.f f6166b;

            {
                this.f6166b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i11) {
                    case 0:
                        return com.braze.dispatch.f.c(this.f6166b);
                    case 1:
                        return com.braze.dispatch.f.d(this.f6166b);
                    default:
                        return com.braze.dispatch.f.b(this.f6166b);
                }
            }
        }, 6, (Object) null);
        if (j11 != this.f24401g) {
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new H5.d(j11, this), 7, (Object) null);
            b(this.f24401g);
        }
    }

    public static final String c(long j10) {
        return B.l("Posting new sync runnable with delay ", j10, " ms");
    }

    public static final String a(f fVar) {
        return B.l("Data flush interval is ", fVar.f24401g, " ms. Not scheduling a proceeding data flush.");
    }

    public static final String c(f fVar) {
        return "recalculateDispatchState called with session state: " + fVar.f24400f + " lastNetworkLevel: " + fVar.f24404j;
    }

    public final void a(com.braze.events.d dVar, Exception exc) {
        try {
            dVar.b(exc, Throwable.class);
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new E5.c(29), 4, (Object) null);
        }
    }

    public static final String a() {
        return "Failed to log throwable.";
    }

    public final void a(NetworkCapabilities networkCapabilities) {
        com.braze.enums.e eVar = this.f24404j;
        com.braze.enums.e a2 = com.braze.support.c.a(networkCapabilities);
        this.f24404j = a2;
        if (eVar != a2) {
            this.f24396b.b(new com.braze.events.internal.o(eVar, a2), com.braze.events.internal.o.class);
        }
        b();
    }

    public final void a(com.braze.events.d eventManager) {
        Intrinsics.d(eventManager, "eventManager");
        final int i10 = 0;
        eventManager.c(a0.class, new IEventSubscriber(this) { // from class: H5.e

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ com.braze.dispatch.f f6173b;

            {
                this.f6173b = this;
            }

            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) {
                switch (i10) {
                    case 0:
                        com.braze.dispatch.f.a(this.f6173b, (a0) obj);
                        break;
                    default:
                        com.braze.dispatch.f.a(this.f6173b, (b0) obj);
                        break;
                }
            }
        });
        final int i11 = 1;
        eventManager.c(b0.class, new IEventSubscriber(this) { // from class: H5.e

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ com.braze.dispatch.f f6173b;

            {
                this.f6173b = this;
            }

            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) {
                switch (i11) {
                    case 0:
                        com.braze.dispatch.f.a(this.f6173b, (a0) obj);
                        break;
                    default:
                        com.braze.dispatch.f.a(this.f6173b, (b0) obj);
                        break;
                }
            }
        });
    }

    public static final String b(f fVar) {
        return B.k(fVar.f24401g, "currentIntervalMs: ");
    }

    public static final void a(f fVar, a0 it) {
        Intrinsics.d(it, "it");
        fVar.f24400f = com.braze.enums.f.f24453a;
        fVar.b();
    }

    public static final void a(f fVar, b0 it) {
        Intrinsics.d(it, "it");
        fVar.f24400f = com.braze.enums.f.f24454b;
        fVar.b();
    }

    public static final String b(long j10, f fVar) {
        long j11 = fVar.f24401g;
        com.braze.enums.e eVar = fVar.f24404j;
        com.braze.enums.f fVar2 = fVar.f24400f;
        StringBuilder n = j0.f.n("Data flush interval has changed from ", j10, " ms to ");
        n.append(j11);
        n.append(" ms after connectivity state change to: ");
        n.append(eVar);
        n.append(" and session state: ");
        n.append(fVar2);
        return n.toString();
    }
}
