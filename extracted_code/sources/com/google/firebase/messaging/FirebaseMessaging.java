package com.google.firebase.messaging;

import O4.C0650q;
import Rd.A0;
import android.app.Application;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import ch.C1604a;
import com.google.android.gms.cloudmessaging.CloudMessage;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.common.util.concurrent.NamedThreadFactory;
import com.google.android.gms.tasks.Task;
import com.google.firebase.FirebaseApp;
import com.google.firebase.analytics.connector.AnalyticsConnector;
import com.google.firebase.iid.internal.FirebaseInstanceIdInternal;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import tc.C4874j;
import tc.C4881q;
import ye.InterfaceC5344b;

/* loaded from: classes.dex */
public class FirebaseMessaging {
    private static final String EXTRA_DUMMY_P_INTENT = "app";
    static final String GMS_PACKAGE = "com.google.android.gms";

    @Deprecated
    public static final String INSTANCE_ID_SCOPE = "FCM";
    private static final long MIN_DELAY_SEC = 30;
    private static final String SEND_INTENT_ACTION = "com.google.android.gcm.intent.SEND";
    private static final String SUBTYPE_DEFAULT = "";
    static final String TAG = "FirebaseMessaging";
    private static y store;
    static ScheduledExecutorService syncExecutor;
    private final o autoInit;
    private final Context context;
    private final Executor fileExecutor;
    private final FirebaseApp firebaseApp;
    private final q gmsRpc;
    private final FirebaseInstanceIdInternal iid;
    private final Executor initExecutor;
    private final Application.ActivityLifecycleCallbacks lifecycleCallbacks;
    private final s metadata;
    private final v requestDeduplicator;
    private boolean syncScheduledOrRunning;
    private final Task topicsSubscriberTask;
    private static final long MAX_DELAY_SEC = TimeUnit.HOURS.toSeconds(8);
    static InterfaceC5344b transportFactory = new Id.f(6);

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FirebaseMessaging(FirebaseApp firebaseApp, FirebaseInstanceIdInternal firebaseInstanceIdInternal, InterfaceC5344b interfaceC5344b, InterfaceC5344b interfaceC5344b2, ze.d dVar, InterfaceC5344b interfaceC5344b3, we.d dVar2) {
        this(firebaseApp, firebaseInstanceIdInternal, interfaceC5344b, interfaceC5344b2, dVar, interfaceC5344b3, dVar2, new s(firebaseApp.f32990a));
        firebaseApp.a();
    }

    public static synchronized void clearStoreForTest() {
        synchronized (FirebaseMessaging.class) {
            store = null;
        }
    }

    public static void clearTransportFactoryForTest() {
        transportFactory = new InterfaceC5344b() { // from class: com.google.firebase.messaging.l
            @Override // ye.InterfaceC5344b
            public final Object get() {
                gb.g lambda$clearTransportFactoryForTest$12;
                lambda$clearTransportFactoryForTest$12 = FirebaseMessaging.lambda$clearTransportFactoryForTest$12();
                return lambda$clearTransportFactoryForTest$12;
            }
        };
    }

    public static synchronized FirebaseMessaging getInstance() {
        FirebaseMessaging firebaseMessaging;
        synchronized (FirebaseMessaging.class) {
            firebaseMessaging = getInstance(FirebaseApp.d());
        }
        return firebaseMessaging;
    }

    private static synchronized y getStore(Context context) {
        y yVar;
        synchronized (FirebaseMessaging.class) {
            try {
                if (store == null) {
                    store = new y(context);
                }
                yVar = store;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return yVar;
    }

    private String getSubtype() {
        FirebaseApp firebaseApp = this.firebaseApp;
        firebaseApp.a();
        return "[DEFAULT]".equals(firebaseApp.f32991b) ? "" : this.firebaseApp.getPersistenceKey();
    }

    public static gb.g getTransportFactory() {
        return (gb.g) transportFactory.get();
    }

    private void handleProxiedNotificationData() {
        C4881q X02;
        int i10;
        Eb.a aVar = this.gmsRpc.f33142c;
        if (aVar.f4164c.d() >= 241100000) {
            Eb.n b7 = Eb.n.b(aVar.f4163b);
            Bundle bundle = Bundle.EMPTY;
            synchronized (b7) {
                i10 = b7.f4199a;
                b7.f4199a = i10 + 1;
            }
            X02 = b7.c(new Eb.l(i10, 5, bundle, 1)).g(Eb.p.f4204a, Eb.c.f4171c);
        } else {
            X02 = androidx.room.I.X0(new IOException("SERVICE_NOT_AVAILABLE"));
        }
        X02.f(this.initExecutor, new C2640j(this, 2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: initializeProxyNotifications, reason: merged with bridge method [inline-methods] */
    public void lambda$new$4() {
        F1.b.g(this.context);
        Vb.c.R(this.context, this.gmsRpc, shouldRetainProxyNotifications());
        if (shouldRetainProxyNotifications()) {
            handleProxiedNotificationData();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: invokeOnTokenRefresh, reason: merged with bridge method [inline-methods] */
    public void lambda$new$1(String str) {
        FirebaseApp firebaseApp = this.firebaseApp;
        firebaseApp.a();
        if ("[DEFAULT]".equals(firebaseApp.f32991b)) {
            if (Log.isLoggable(TAG, 3)) {
                this.firebaseApp.a();
            }
            Intent intent = new Intent("com.google.firebase.messaging.NEW_TOKEN");
            intent.putExtra("token", str);
            new FcmBroadcastProcessor(this.context).process(intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Task lambda$blockingGetToken$13(String str, x xVar, String str2) throws Exception {
        y store2 = getStore(this.context);
        String subtype = getSubtype();
        String a2 = this.metadata.a();
        synchronized (store2) {
            String a10 = x.a(str2, System.currentTimeMillis(), a2);
            if (a10 != null) {
                SharedPreferences.Editor edit = store2.f33163a.edit();
                edit.putString(y.a(subtype, str), a10);
                edit.commit();
            }
        }
        if (xVar == null || !str2.equals(xVar.f33160a)) {
            lambda$new$1(str2);
        }
        return androidx.room.I.Y0(str2);
    }

    private Task lambda$blockingGetToken$14(String str, x xVar) {
        q qVar = this.gmsRpc;
        return qVar.a(qVar.c(s.b(qVar.f33140a), "*", new Bundle())).n(this.fileExecutor, new C0650q(this, str, xVar, 2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ gb.g lambda$clearTransportFactoryForTest$12() {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$deleteToken$8(C4874j c4874j) {
        try {
            this.iid.deleteToken(s.b(this.firebaseApp), INSTANCE_ID_SCOPE);
            c4874j.b(null);
        } catch (Exception e10) {
            c4874j.a(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$deleteToken$9(C4874j c4874j) {
        try {
            q qVar = this.gmsRpc;
            qVar.getClass();
            Bundle bundle = new Bundle();
            bundle.putString("delete", "1");
            androidx.room.I.J(qVar.a(qVar.c(s.b(qVar.f33140a), "*", bundle)));
            y store2 = getStore(this.context);
            String subtype = getSubtype();
            String b7 = s.b(this.firebaseApp);
            synchronized (store2) {
                String a2 = y.a(subtype, b7);
                SharedPreferences.Editor edit = store2.f33163a.edit();
                edit.remove(a2);
                edit.commit();
            }
            c4874j.b(null);
        } catch (Exception e10) {
            c4874j.a(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getToken$7(C4874j c4874j) {
        try {
            c4874j.b(blockingGetToken());
        } catch (Exception e10) {
            c4874j.a(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$handleProxiedNotificationData$5(CloudMessage cloudMessage) {
        if (cloudMessage != null) {
            A0.D(cloudMessage.f());
            handleProxiedNotificationData();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$2() {
        if (isAutoInitEnabled()) {
            startSyncIfNecessary();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$3(E e10) {
        if (isAutoInitEnabled()) {
            e10.f();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setNotificationDelegationEnabled$6(Void r32) {
        Vb.c.R(this.context, this.gmsRpc, shouldRetainProxyNotifications());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ gb.g lambda$static$0() {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Task lambda$subscribeToTopic$10(String str, E e10) throws Exception {
        e10.getClass();
        C4881q d7 = e10.d(new B("S", str));
        e10.f();
        return d7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Task lambda$unsubscribeFromTopic$11(String str, E e10) throws Exception {
        e10.getClass();
        C4881q d7 = e10.d(new B("U", str));
        e10.f();
        return d7;
    }

    private boolean shouldRetainProxyNotifications() {
        F1.b.g(this.context);
        if (!F1.b.h(this.context)) {
            return false;
        }
        if (this.firebaseApp.get(AnalyticsConnector.class) != null) {
            return true;
        }
        return A0.r() && transportFactory != null;
    }

    private synchronized void startSync() {
        if (!this.syncScheduledOrRunning) {
            syncWithDelaySecondsInternal(0L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startSyncIfNecessary() {
        FirebaseInstanceIdInternal firebaseInstanceIdInternal = this.iid;
        if (firebaseInstanceIdInternal != null) {
            firebaseInstanceIdInternal.getToken();
        } else if (tokenNeedsRefresh(getTokenWithoutTriggeringSync())) {
            startSync();
        }
    }

    public String blockingGetToken() throws IOException {
        Task task;
        FirebaseInstanceIdInternal firebaseInstanceIdInternal = this.iid;
        if (firebaseInstanceIdInternal != null) {
            try {
                return (String) androidx.room.I.J(firebaseInstanceIdInternal.getTokenTask());
            } catch (InterruptedException | ExecutionException e10) {
                throw new IOException(e10);
            }
        }
        x tokenWithoutTriggeringSync = getTokenWithoutTriggeringSync();
        if (!tokenNeedsRefresh(tokenWithoutTriggeringSync)) {
            return tokenWithoutTriggeringSync.f33160a;
        }
        String b7 = s.b(this.firebaseApp);
        v vVar = this.requestDeduplicator;
        synchronized (vVar) {
            task = (Task) vVar.f33158b.get(b7);
            if (task != null) {
                Log.isLoggable(TAG, 3);
            } else {
                Log.isLoggable(TAG, 3);
                task = lambda$blockingGetToken$14(b7, tokenWithoutTriggeringSync).h(vVar.f33157a, new Ca.c(7, vVar, b7));
                vVar.f33158b.put(b7, task);
            }
        }
        try {
            return (String) androidx.room.I.J(task);
        } catch (InterruptedException | ExecutionException e11) {
            throw new IOException(e11);
        }
    }

    public Task deleteToken() {
        if (this.iid != null) {
            final C4874j c4874j = new C4874j();
            final int i10 = 0;
            this.initExecutor.execute(new Runnable(this) { // from class: com.google.firebase.messaging.m

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ FirebaseMessaging f33130b;

                {
                    this.f33130b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (i10) {
                        case 0:
                            this.f33130b.lambda$deleteToken$8(c4874j);
                            break;
                        default:
                            this.f33130b.lambda$deleteToken$9(c4874j);
                            break;
                    }
                }
            });
            return c4874j.f55147a;
        }
        if (getTokenWithoutTriggeringSync() == null) {
            return androidx.room.I.Y0(null);
        }
        final C4874j c4874j2 = new C4874j();
        final int i11 = 1;
        Executors.newSingleThreadExecutor(new NamedThreadFactory("Firebase-Messaging-Network-Io")).execute(new Runnable(this) { // from class: com.google.firebase.messaging.m

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ FirebaseMessaging f33130b;

            {
                this.f33130b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (i11) {
                    case 0:
                        this.f33130b.lambda$deleteToken$8(c4874j2);
                        break;
                    default:
                        this.f33130b.lambda$deleteToken$9(c4874j2);
                        break;
                }
            }
        });
        return c4874j2.f55147a;
    }

    public boolean deliveryMetricsExportToBigQueryEnabled() {
        return A0.r();
    }

    public void enqueueTaskWithDelaySeconds(Runnable runnable, long j10) {
        synchronized (FirebaseMessaging.class) {
            try {
                if (syncExecutor == null) {
                    syncExecutor = new ScheduledThreadPoolExecutor(1, new NamedThreadFactory("TAG"));
                }
                syncExecutor.schedule(runnable, j10, TimeUnit.SECONDS);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public Context getApplicationContext() {
        return this.context;
    }

    public Task getToken() {
        FirebaseInstanceIdInternal firebaseInstanceIdInternal = this.iid;
        if (firebaseInstanceIdInternal != null) {
            return firebaseInstanceIdInternal.getTokenTask();
        }
        C4874j c4874j = new C4874j();
        this.initExecutor.execute(new A2.j(23, this, c4874j));
        return c4874j.f55147a;
    }

    public x getTokenWithoutTriggeringSync() {
        x b7;
        y store2 = getStore(this.context);
        String subtype = getSubtype();
        String b8 = s.b(this.firebaseApp);
        synchronized (store2) {
            b7 = x.b(store2.f33163a.getString(y.a(subtype, b8), null));
        }
        return b7;
    }

    public Task getTopicsSubscriberTask() {
        return this.topicsSubscriberTask;
    }

    public boolean isAutoInitEnabled() {
        return this.autoInit.b();
    }

    public boolean isGmsCorePresent() {
        return this.metadata.d();
    }

    public boolean isNotificationDelegationEnabled() {
        return F1.b.h(this.context);
    }

    @Deprecated
    public void send(RemoteMessage remoteMessage) {
        if (TextUtils.isEmpty(remoteMessage.R())) {
            throw new IllegalArgumentException("Missing 'to'");
        }
        Intent intent = new Intent(SEND_INTENT_ACTION);
        Intent intent2 = new Intent();
        intent2.setPackage("com.google.example.invalidpackage");
        intent.putExtra(EXTRA_DUMMY_P_INTENT, PendingIntent.getBroadcast(this.context, 0, intent2, 67108864));
        intent.setPackage("com.google.android.gms");
        remoteMessage.c0(intent);
        this.context.sendOrderedBroadcast(intent, "com.google.android.gtalkservice.permission.GTALK_SERVICE");
    }

    public void setAutoInitEnabled(boolean z5) {
        o oVar = this.autoInit;
        synchronized (oVar) {
            try {
                oVar.a();
                n nVar = oVar.f33135c;
                if (nVar != null) {
                    ((Id.m) oVar.f33133a).c(nVar);
                    oVar.f33135c = null;
                }
                FirebaseApp firebaseApp = oVar.f33137e.firebaseApp;
                firebaseApp.a();
                SharedPreferences.Editor edit = firebaseApp.f32990a.getSharedPreferences("com.google.firebase.messaging", 0).edit();
                edit.putBoolean("auto_init", z5);
                edit.apply();
                if (z5) {
                    oVar.f33137e.startSyncIfNecessary();
                }
                oVar.f33136d = Boolean.valueOf(z5);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void setDeliveryMetricsExportToBigQuery(boolean z5) {
        FirebaseApp d7 = FirebaseApp.d();
        d7.a();
        d7.f32990a.getSharedPreferences("com.google.firebase.messaging", 0).edit().putBoolean("export_to_big_query", z5).apply();
        Vb.c.R(this.context, this.gmsRpc, shouldRetainProxyNotifications());
    }

    public Task setNotificationDelegationEnabled(boolean z5) {
        C4881q c4881q;
        Executor executor = this.initExecutor;
        Context context = this.context;
        if (PlatformVersion.isAtLeastQ()) {
            C4874j c4874j = new C4874j();
            executor.execute(new Fh.a(context, z5, c4874j, 2));
            c4881q = c4874j.f55147a;
        } else {
            c4881q = androidx.room.I.Y0(null);
        }
        c4881q.f(new ExecutorC2638h(0), new Va.j(13, this));
        return c4881q;
    }

    public synchronized void setSyncScheduledOrRunning(boolean z5) {
        this.syncScheduledOrRunning = z5;
    }

    public Task subscribeToTopic(String str) {
        return this.topicsSubscriberTask.o(new bh.l(str, 15));
    }

    public synchronized void syncWithDelaySecondsInternal(long j10) {
        enqueueTaskWithDelaySeconds(new A(this, Math.min(Math.max(MIN_DELAY_SEC, 2 * j10), MAX_DELAY_SEC)), j10);
        this.syncScheduledOrRunning = true;
    }

    public boolean tokenNeedsRefresh(x xVar) {
        if (xVar != null) {
            return System.currentTimeMillis() > xVar.f33162c + x.f33159d || !this.metadata.a().equals(xVar.f33161b);
        }
        return true;
    }

    public Task unsubscribeFromTopic(String str) {
        return this.topicsSubscriberTask.o(new bh.l(str, 16));
    }

    public static synchronized FirebaseMessaging getInstance(FirebaseApp firebaseApp) {
        FirebaseMessaging firebaseMessaging;
        synchronized (FirebaseMessaging.class) {
            firebaseMessaging = (FirebaseMessaging) firebaseApp.get(FirebaseMessaging.class);
            Preconditions.checkNotNull(firebaseMessaging, "Firebase Messaging component is not present");
        }
        return firebaseMessaging;
    }

    public FirebaseMessaging(FirebaseApp firebaseApp, FirebaseInstanceIdInternal firebaseInstanceIdInternal, InterfaceC5344b interfaceC5344b, InterfaceC5344b interfaceC5344b2, ze.d dVar, InterfaceC5344b interfaceC5344b3, we.d dVar2, s sVar) {
        this(firebaseApp, firebaseInstanceIdInternal, interfaceC5344b3, dVar2, sVar, new q(firebaseApp, sVar, interfaceC5344b, interfaceC5344b2, dVar), Executors.newSingleThreadExecutor(new NamedThreadFactory("Firebase-Messaging-Task")), new ScheduledThreadPoolExecutor(1, new NamedThreadFactory("Firebase-Messaging-Init")), new ThreadPoolExecutor(0, 1, MIN_DELAY_SEC, TimeUnit.SECONDS, new LinkedBlockingQueue(), new NamedThreadFactory("Firebase-Messaging-File-Io")));
    }

    public FirebaseMessaging(FirebaseApp firebaseApp, FirebaseInstanceIdInternal firebaseInstanceIdInternal, InterfaceC5344b interfaceC5344b, we.d dVar, final s sVar, final q qVar, Executor executor, Executor executor2, Executor executor3) {
        final int i10 = 0;
        this.syncScheduledOrRunning = false;
        transportFactory = interfaceC5344b;
        this.firebaseApp = firebaseApp;
        this.iid = firebaseInstanceIdInternal;
        this.autoInit = new o(this, dVar);
        firebaseApp.a();
        final Context context = firebaseApp.f32990a;
        this.context = context;
        C1604a c1604a = new C1604a();
        this.lifecycleCallbacks = c1604a;
        this.metadata = sVar;
        this.gmsRpc = qVar;
        this.requestDeduplicator = new v(executor);
        this.initExecutor = executor2;
        this.fileExecutor = executor3;
        firebaseApp.a();
        Context context2 = firebaseApp.f32990a;
        if (context2 instanceof Application) {
            ((Application) context2).registerActivityLifecycleCallbacks(c1604a);
        } else {
            Log.w(TAG, "Context " + context2 + " was not an application, can't register for lifecycle callbacks. Some notification events may be dropped as a result.");
        }
        if (firebaseInstanceIdInternal != null) {
            firebaseInstanceIdInternal.addNewTokenListener(new C2640j(this, i10));
        }
        executor2.execute(new Runnable(this) { // from class: com.google.firebase.messaging.k

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ FirebaseMessaging f33128b;

            {
                this.f33128b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (i10) {
                    case 0:
                        this.f33128b.lambda$new$2();
                        break;
                    default:
                        this.f33128b.lambda$new$4();
                        break;
                }
            }
        });
        final int i11 = 1;
        final ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new NamedThreadFactory("Firebase-Messaging-Topics-Io"));
        int i12 = E.f33053j;
        C4881q O6 = androidx.room.I.O(scheduledThreadPoolExecutor, new Callable() { // from class: com.google.firebase.messaging.D
            @Override // java.util.concurrent.Callable
            public final Object call() {
                C c2;
                Context context3 = context;
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutor2 = scheduledThreadPoolExecutor;
                FirebaseMessaging firebaseMessaging = this;
                s sVar2 = sVar;
                q qVar2 = qVar;
                synchronized (C.class) {
                    try {
                        WeakReference weakReference = C.f33044c;
                        c2 = weakReference != null ? (C) weakReference.get() : null;
                        if (c2 == null) {
                            SharedPreferences sharedPreferences = context3.getSharedPreferences("com.google.android.gms.appid", 0);
                            C c4 = new C(sharedPreferences, scheduledThreadPoolExecutor2);
                            synchronized (c4) {
                                c4.f33045a = Gl.C.d(sharedPreferences, scheduledThreadPoolExecutor2);
                            }
                            C.f33044c = new WeakReference(c4);
                            c2 = c4;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return new E(firebaseMessaging, sVar2, c2, qVar2, context3, scheduledThreadPoolExecutor2);
            }
        });
        this.topicsSubscriberTask = O6;
        O6.f(executor2, new C2640j(this, i11));
        executor2.execute(new Runnable(this) { // from class: com.google.firebase.messaging.k

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ FirebaseMessaging f33128b;

            {
                this.f33128b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (i11) {
                    case 0:
                        this.f33128b.lambda$new$2();
                        break;
                    default:
                        this.f33128b.lambda$new$4();
                        break;
                }
            }
        });
    }
}
