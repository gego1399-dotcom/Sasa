package com.braze.managers;

import A.B;
import B.C0132e;
import B.I;
import B.L;
import B5.C0199z;
import B5.Z;
import M5.C0599c;
import Rh.C;
import android.content.Context;
import com.braze.coroutine.BrazeCoroutineScope;
import com.braze.enums.DataStoreKey;
import com.braze.events.IEventSubscriber;
import com.braze.events.internal.a0;
import com.braze.events.internal.b0;
import com.braze.managers.g0;
import com.braze.storage.k2;
import com.braze.support.BrazeLogger;
import dl.InterfaceC3061p0;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class g0 {

    /* renamed from: i, reason: collision with root package name */
    public static final long f24648i = TimeUnit.SECONDS.toMillis(3);

    /* renamed from: a, reason: collision with root package name */
    public final k2 f24649a;

    /* renamed from: b, reason: collision with root package name */
    public final com.braze.events.d f24650b;

    /* renamed from: c, reason: collision with root package name */
    public final com.braze.communication.dust.j f24651c;

    /* renamed from: d, reason: collision with root package name */
    public final com.braze.requests.util.c f24652d;

    /* renamed from: e, reason: collision with root package name */
    public final com.braze.storage.x0 f24653e;

    /* renamed from: f, reason: collision with root package name */
    public InterfaceC3061p0 f24654f;

    /* renamed from: g, reason: collision with root package name */
    public InterfaceC3061p0 f24655g;

    /* renamed from: h, reason: collision with root package name */
    public int f24656h;

    public g0(Context context, String str, String apiKey, k2 serverConfigStorageProvider, com.braze.events.d internalPublisher, com.braze.communication.dust.j connector, com.braze.requests.util.c backoffStateProvider) {
        Intrinsics.d(context, "context");
        Intrinsics.d(apiKey, "apiKey");
        Intrinsics.d(serverConfigStorageProvider, "serverConfigStorageProvider");
        Intrinsics.d(internalPublisher, "internalPublisher");
        Intrinsics.d(connector, "connector");
        Intrinsics.d(backoffStateProvider, "backoffStateProvider");
        this.f24649a = serverConfigStorageProvider;
        this.f24650b = internalPublisher;
        this.f24651c = connector;
        this.f24652d = backoffStateProvider;
        this.f24653e = new com.braze.storage.x0(context, str, apiKey);
        final int i10 = 0;
        internalPublisher.c(com.braze.events.internal.a0.class, new IEventSubscriber(this) { // from class: M5.f

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ g0 f10166b;

            {
                this.f10166b = this;
            }

            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) {
                switch (i10) {
                    case 0:
                        g0.a(this.f10166b, (a0) obj);
                        break;
                    case 1:
                        g0.a(this.f10166b, (b0) obj);
                        break;
                    case 2:
                        g0.a(this.f10166b, (com.braze.events.internal.o) obj);
                        break;
                    default:
                        g0.a(this.f10166b, (com.braze.events.internal.h) obj);
                        break;
                }
            }
        });
        final int i11 = 1;
        internalPublisher.c(com.braze.events.internal.b0.class, new IEventSubscriber(this) { // from class: M5.f

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ g0 f10166b;

            {
                this.f10166b = this;
            }

            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) {
                switch (i11) {
                    case 0:
                        g0.a(this.f10166b, (a0) obj);
                        break;
                    case 1:
                        g0.a(this.f10166b, (b0) obj);
                        break;
                    case 2:
                        g0.a(this.f10166b, (com.braze.events.internal.o) obj);
                        break;
                    default:
                        g0.a(this.f10166b, (com.braze.events.internal.h) obj);
                        break;
                }
            }
        });
        final int i12 = 2;
        internalPublisher.c(com.braze.events.internal.o.class, new IEventSubscriber(this) { // from class: M5.f

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ g0 f10166b;

            {
                this.f10166b = this;
            }

            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) {
                switch (i12) {
                    case 0:
                        g0.a(this.f10166b, (a0) obj);
                        break;
                    case 1:
                        g0.a(this.f10166b, (b0) obj);
                        break;
                    case 2:
                        g0.a(this.f10166b, (com.braze.events.internal.o) obj);
                        break;
                    default:
                        g0.a(this.f10166b, (com.braze.events.internal.h) obj);
                        break;
                }
            }
        });
        final int i13 = 3;
        internalPublisher.c(com.braze.events.internal.h.class, new IEventSubscriber(this) { // from class: M5.f

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ g0 f10166b;

            {
                this.f10166b = this;
            }

            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) {
                switch (i13) {
                    case 0:
                        g0.a(this.f10166b, (a0) obj);
                        break;
                    case 1:
                        g0.a(this.f10166b, (b0) obj);
                        break;
                    case 2:
                        g0.a(this.f10166b, (com.braze.events.internal.o) obj);
                        break;
                    default:
                        g0.a(this.f10166b, (com.braze.events.internal.h) obj);
                        break;
                }
            }
        });
    }

    public static final String b() {
        return "Ending DUST subscription";
    }

    public static final String c() {
        return "Saving rcs value from TTL message";
    }

    public static final String d() {
        return "Cancelling ending of DUST subscription on delay and resuming stream";
    }

    public static final String e() {
        return "Ending DUST subscription on a delay";
    }

    public static final String f() {
        return "Received dust config. Starting/resuming a new subscription";
    }

    public static final String h() {
        return "Connection attempt succeeded. Resetting attempts to 0";
    }

    public static final String i() {
        return "Max reconnect attempts reached. Not starting DUST subscription.";
    }

    public final void a(com.braze.models.dust.b bVar) {
        g0 g0Var;
        if (bVar == null) {
            return;
        }
        String str = bVar.f24818b;
        if (str != null) {
            g0Var = this;
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) g0Var, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new Z(str, 27), 6, (Object) null);
        } else {
            g0Var = this;
        }
        ((com.braze.communication.dust.i) g0Var.f24651c).b();
        InterfaceC3061p0 interfaceC3061p0 = g0Var.f24655g;
        if (interfaceC3061p0 != null) {
            interfaceC3061p0.b(null);
        }
        BrazeCoroutineScope brazeCoroutineScope = BrazeCoroutineScope.INSTANCE;
        long j10 = bVar.f24817a;
        com.braze.requests.util.b bVar2 = (com.braze.requests.util.b) g0Var.f24652d;
        g0Var.f24655g = BrazeCoroutineScope.launchDelayed$default(brazeCoroutineScope, Long.valueOf(j10 + bVar2.a(bVar2.f25099b)), null, new b0(this, null), 2, null);
    }

    public final void g() {
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new J5.c(26), 7, (Object) null);
        this.f24656h = 0;
        ((com.braze.requests.util.b) this.f24652d).f25103f = 0;
    }

    public static final String b(com.braze.models.dust.g gVar) {
        return "Ingesting DUST message of type " + gVar.a() + "\n" + gVar;
    }

    public static final String c(long j10) {
        return B.l("Scheduling stream reconnection in ", j10, " ms");
    }

    public final void b(long j10) {
        InterfaceC3061p0 interfaceC3061p0 = this.f24655g;
        if (interfaceC3061p0 != null) {
            interfaceC3061p0.b(null);
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25328V, (Throwable) null, false, (Function0) new C0599c(j10, 2), 6, (Object) null);
        this.f24655g = BrazeCoroutineScope.launchDelayed$default(BrazeCoroutineScope.INSTANCE, Long.valueOf(j10), null, new c0(this, j10, null), 2, null);
    }

    public static final String b(Integer num) {
        return "Not scheduling dust reconnect for non-retriable response code: " + num;
    }

    public final void a(com.braze.models.dust.c cVar) {
        if (cVar == null) {
            return;
        }
        String str = cVar.f24821b;
        if (str != null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new J5.c(27), 7, (Object) null);
            this.f24653e.writeData(DataStoreKey.DUST_RCS, str);
        }
        Long l10 = cVar.f24820a;
        if (l10 != null) {
            long longValue = l10.longValue();
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new C0599c(longValue, 1), 7, (Object) null);
            b(longValue);
        }
    }

    public static final void a(g0 g0Var, com.braze.events.internal.a0 it) {
        Intrinsics.d(it, "it");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) g0Var, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new M5.h(0), 7, (Object) null);
        InterfaceC3061p0 interfaceC3061p0 = g0Var.f24654f;
        if (interfaceC3061p0 != null) {
            interfaceC3061p0.b(null);
        }
        g0Var.a(true);
    }

    public static final void a(g0 g0Var, com.braze.events.internal.b0 it) {
        Intrinsics.d(it, "it");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) g0Var, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new M5.h(1), 7, (Object) null);
        g0Var.f24654f = BrazeCoroutineScope.launchDelayed$default(BrazeCoroutineScope.INSTANCE, Long.valueOf(f24648i), null, new z(g0Var, null), 2, null);
    }

    public static final void a(g0 g0Var, com.braze.events.internal.o it) {
        Intrinsics.d(it, "it");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) g0Var, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new M5.i(it, 0), 7, (Object) null);
        com.braze.enums.e eVar = it.f24534b;
        com.braze.enums.e eVar2 = com.braze.enums.e.f24448a;
        if (eVar == eVar2) {
            g0Var.a();
        } else if (it.f24533a == eVar2) {
            g0Var.a(true);
        }
    }

    public static final String a(com.braze.events.internal.o oVar) {
        return "Got network change event: " + oVar;
    }

    public static final void a(g0 g0Var, com.braze.events.internal.h it) {
        Intrinsics.d(it, "it");
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, (Object) g0Var, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new J5.c(29), 7, (Object) null);
        com.braze.storage.x0 x0Var = g0Var.f24653e;
        DataStoreKey dataStoreKey = DataStoreKey.MITE_KEY;
        String readString = x0Var.readString(dataStoreKey, "");
        if (readString == null || readString.length() == 0) {
            readString = null;
        }
        BrazeLogger.brazelog$default(brazeLogger, (Object) g0Var, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new I(16, it), 7, (Object) null);
        String str = it.f24521a;
        if (str != null) {
            g0Var.f24653e.writeData(dataStoreKey, str);
        }
        String str2 = it.f24522b;
        if (str2 != null) {
            g0Var.f24653e.writeData(DataStoreKey.DUST_HOST, str2);
        }
        String str3 = it.f24523c;
        if (str3 != null) {
            g0Var.f24653e.writeData(DataStoreKey.DUST_AUTH, str3);
        }
        g0Var.a(Intrinsics.areEqual(readString, it.f24521a));
    }

    public static final String a(com.braze.events.internal.h hVar) {
        return B.B("Setting dust config: mite=", hVar.b(), ", host=", hVar.a());
    }

    public final void a(boolean z5) {
        InterfaceC3061p0 interfaceC3061p0 = this.f24655g;
        String str = null;
        if (interfaceC3061p0 != null) {
            interfaceC3061p0.b(null);
        }
        if (this.f24656h > 10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new J5.c(25), 7, (Object) null);
            return;
        }
        String readString = this.f24653e.readString(DataStoreKey.MITE_KEY, "");
        if (readString == null || readString.length() == 0) {
            readString = null;
        }
        String readString2 = this.f24653e.readString(DataStoreKey.DUST_HOST, "");
        if (readString2 == null || readString2.length() == 0) {
            readString2 = null;
        }
        String readString3 = this.f24653e.readString(DataStoreKey.DUST_AUTH, "");
        if (readString3 == null || readString3.length() == 0) {
            readString3 = null;
        }
        String readString4 = this.f24653e.readString(DataStoreKey.DUST_RCS, "");
        if (readString4 != null && readString4.length() != 0) {
            str = readString4;
        }
        if (readString != null && readString2 != null && readString3 != null && this.f24649a.E()) {
            String a2 = a0.a(readString2, readString, readString3, str, this.f24656h);
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new C0199z(readString, a2, z5), 7, (Object) null);
            ((com.braze.communication.dust.i) this.f24651c).a(a2, new d0(this), new e0(this), new f0(this), z5);
            return;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new L(readString, readString2, readString3, this, 2), 7, (Object) null);
    }

    public static final String a(String str, String str2, String str3, g0 g0Var) {
        boolean z5 = str3 != null;
        boolean E10 = g0Var.f24649a.E();
        StringBuilder p10 = j0.f.p("Cannot start dust subscription: mite=", str, ", host=", str2, ", auth=");
        p10.append(z5);
        p10.append(", enabled=");
        p10.append(E10);
        return p10.toString();
    }

    public static final String a(boolean z5, String str, String str2) {
        return "Starting (resume = " + z5 + ") DUST subscription for mite: " + str + " to url: " + str2;
    }

    public final void a() {
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new J5.c(28), 7, (Object) null);
        InterfaceC3061p0 interfaceC3061p0 = this.f24655g;
        if (interfaceC3061p0 != null) {
            interfaceC3061p0.b(null);
        }
        this.f24655g = null;
        ((com.braze.communication.dust.i) this.f24651c).b();
    }

    public final void a(com.braze.models.dust.g dm2) {
        Intrinsics.d(dm2, "dm");
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new I(14, dm2), 7, (Object) null);
        com.braze.models.dust.f a2 = dm2.a();
        int ordinal = a2.ordinal();
        if (ordinal == 1) {
            this.f24650b.b(new com.braze.events.internal.e(), com.braze.events.internal.e.class);
            return;
        }
        if (ordinal == 2) {
            a(dm2 instanceof com.braze.models.dust.c ? (com.braze.models.dust.c) dm2 : null);
        } else if (ordinal != 3) {
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new I(15, a2), 6, (Object) null);
        } else {
            a(dm2 instanceof com.braze.models.dust.b ? (com.braze.models.dust.b) dm2 : null);
        }
    }

    public static final String a(com.braze.models.dust.f fVar) {
        return "Lacked logic to ingest message! Type: " + fVar;
    }

    public static final String a(long j10) {
        return B.l("Scheduling reconnection in ", j10, "ms");
    }

    public static final String a(String str) {
        return C.p("Received disconnect and retry request. Reason: ", str);
    }

    public final void a(Integer num) {
        this.f24656h++;
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new C0132e(14, this, num), 7, (Object) null);
        InterfaceC3061p0 interfaceC3061p0 = this.f24655g;
        if (interfaceC3061p0 != null) {
            interfaceC3061p0.b(null);
        }
        Qj.g gVar = com.braze.communication.dust.i.f24351e;
        if (num != null && gVar.f(num.intValue())) {
            com.braze.requests.util.b bVar = (com.braze.requests.util.b) this.f24652d;
            b(bVar.a(bVar.f25099b));
        } else {
            Qj.g gVar2 = com.braze.communication.dust.i.f24350d;
            if (num != null) {
                gVar2.getClass();
            }
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new M5.g(0, num), 7, (Object) null);
        }
    }

    public static final String a(g0 g0Var, Integer num) {
        return "Connection attempt failed. Attempts now at: " + g0Var.f24656h + ". Response code: " + num;
    }
}
