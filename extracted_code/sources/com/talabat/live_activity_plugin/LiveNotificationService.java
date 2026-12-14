package com.talabat.live_activity_plugin;

import Yg.d;
import Yg.g;
import Yg.i;
import Yg.m;
import android.app.Notification;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import android.util.Log;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/talabat/live_activity_plugin/LiveNotificationService;", "Landroid/app/Service;", "<init>", "()V", "android/support/v4/media/session/a", "live_activity_plugin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class LiveNotificationService extends Service {

    /* renamed from: c, reason: collision with root package name */
    public static final ConcurrentLinkedQueue f41525c = new ConcurrentLinkedQueue();

    /* renamed from: d, reason: collision with root package name */
    public static volatile LiveNotificationService f41526d;

    /* renamed from: a, reason: collision with root package name */
    public i f41527a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f41528b;

    public final void a(d dVar) {
        i iVar = this.f41527a;
        if (iVar == null) {
            return;
        }
        try {
            d d7 = iVar.d(dVar);
            iVar.f(d7);
            m mVar = (m) ((ConcurrentHashMap) iVar.f18874d.f16520b).get(d7.f18851a);
            Long valueOf = mVar != null ? Long.valueOf(mVar.f18888c) : null;
            long longValue = valueOf != null ? valueOf.longValue() : System.currentTimeMillis();
            g gVar = g.f18862a;
            Context applicationContext = getApplicationContext();
            Intrinsics.c(applicationContext, "getApplicationContext(...)");
            gVar.f(applicationContext, d7, longValue);
        } catch (Exception e10) {
            Log.e("LiveNotifService", "handleShow failed for orderId=".concat(dVar.f18851a), e10);
        }
    }

    public final int b(int i10, Intent intent) {
        List emptyList;
        if (!this.f41528b) {
            i iVar = this.f41527a;
            if (iVar == null) {
                Log.e("LiveNotifService", "notificationManager is null — cannot promote to foreground");
            } else {
                try {
                    Notification a2 = iVar.a();
                    if (Build.VERSION.SDK_INT >= 34) {
                        try {
                            startForeground(-2147483641, a2, 1073741824);
                        } catch (Exception e10) {
                            Log.e("LiveNotifService", "Typed startForeground failed, falling back without type", e10);
                            startForeground(-2147483641, a2);
                        }
                    } else {
                        startForeground(-2147483641, a2);
                    }
                    this.f41528b = true;
                } catch (Exception e11) {
                    Log.e("LiveNotifService", "Failed to promote service to foreground", e11);
                }
            }
            c(i10);
            return 2;
        }
        if (intent == null) {
            try {
                g gVar = g.f18862a;
                Context applicationContext = getApplicationContext();
                Intrinsics.c(applicationContext, "getApplicationContext(...)");
                emptyList = gVar.c(applicationContext);
            } catch (Exception e12) {
                Log.e("LiveNotifService", "Failed to load persisted orders", e12);
                emptyList = CollectionsKt.emptyList();
            }
            if (emptyList.isEmpty()) {
                c(i10);
            } else {
                emptyList.size();
                Iterator it = emptyList.iterator();
                while (it.hasNext()) {
                    a((d) it.next());
                }
                i iVar2 = this.f41527a;
                if ((iVar2 != null ? iVar2.f18874d.h().size() : 0) == 0) {
                    Log.w("LiveNotifService", "No orders materialized after restore — stopping cleanly");
                    c(i10);
                }
            }
        } else {
            ConcurrentLinkedQueue concurrentLinkedQueue = f41525c;
            for (d dVar = (d) concurrentLinkedQueue.poll(); dVar != null; dVar = (d) concurrentLinkedQueue.poll()) {
                a(dVar);
            }
            i iVar3 = this.f41527a;
            if ((iVar3 != null ? iVar3.f18874d.h().size() : 0) == 0) {
                Log.w("LiveNotifService", "No active orders after processing; stopping cleanly");
                c(i10);
            }
        }
        return 1;
    }

    public final void c(int i10) {
        try {
            stopForeground(1);
        } catch (Exception e10) {
            Log.w("LiveNotifService", "stopForeground failed", e10);
        }
        this.f41528b = false;
        stopSelf(i10);
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        f41526d = this;
        try {
            Context applicationContext = getApplicationContext();
            Intrinsics.c(applicationContext, "getApplicationContext(...)");
            this.f41527a = new i(applicationContext);
        } catch (Exception e10) {
            Log.e("LiveNotifService", "Failed to create OngoingNotificationManager", e10);
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        try {
            i iVar = this.f41527a;
            if (iVar != null) {
                iVar.g();
            }
        } catch (Exception e10) {
            Log.e("LiveNotifService", "stopTimer failed in onDestroy", e10);
        }
        f41526d = null;
        this.f41528b = false;
        super.onDestroy();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i10, int i11) {
        try {
            return b(i11, intent);
        } catch (Exception e10) {
            Log.e("LiveNotifService", "Uncaught exception in onStartCommand", e10);
            c(i11);
            return 2;
        }
    }
}
