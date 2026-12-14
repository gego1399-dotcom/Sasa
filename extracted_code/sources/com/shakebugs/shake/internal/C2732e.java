package com.shakebugs.shake.internal;

import com.shakebugs.shake.internal.domain.models.ActivityEvent;
import com.shakebugs.shake.internal.domain.models.ActivityHistory;
import com.shakebugs.shake.internal.domain.models.ActivityHistoryEvent;
import com.shakebugs.shake.internal.domain.models.ConsoleLogEvent;
import com.shakebugs.shake.internal.domain.models.LogEvent;
import com.shakebugs.shake.internal.domain.models.NetworkRequest;
import com.shakebugs.shake.internal.domain.models.NotificationEventResource;
import com.shakebugs.shake.internal.domain.models.SystemEvent;
import com.shakebugs.shake.internal.domain.models.TouchEvent;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.shakebugs.shake.internal.e, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C2732e {

    /* renamed from: a, reason: collision with root package name */
    private final b9 f40437a;

    /* renamed from: b, reason: collision with root package name */
    private final ba f40438b;

    /* renamed from: c, reason: collision with root package name */
    private final o4 f40439c;

    /* renamed from: d, reason: collision with root package name */
    private final C2720b f40440d;

    /* renamed from: e, reason: collision with root package name */
    private final c4 f40441e;

    /* renamed from: f, reason: collision with root package name */
    private final C2808y0 f40442f;

    /* renamed from: g, reason: collision with root package name */
    private final c5 f40443g;

    /* renamed from: h, reason: collision with root package name */
    private final InterfaceC2803w1 f40444h;

    /* renamed from: com.shakebugs.shake.internal.e$a */
    public /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f40445a;

        static {
            int[] iArr = new int[ActivityHistoryEvent.EventType.values().length];
            try {
                iArr[ActivityHistoryEvent.EventType.LOG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ActivityHistoryEvent.EventType.CONSOLE_LOG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ActivityHistoryEvent.EventType.NOTIFICATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ActivityHistoryEvent.EventType.NETWORK_REQUEST.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ActivityHistoryEvent.EventType.SYSTEM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ActivityHistoryEvent.EventType.TOUCH.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[ActivityHistoryEvent.EventType.VIEW_CONTROLLER_HISTORY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f40445a = iArr;
        }
    }

    public C2732e(b9 systemEventsManager, ba touchTracker, o4 networkTracker, C2720b activityEventsManager, c4 logTracker, C2808y0 consoleLogsManager, c5 notificationTracker, InterfaceC2803w1 featureFlagProvider) {
        Intrinsics.d(systemEventsManager, "systemEventsManager");
        Intrinsics.d(touchTracker, "touchTracker");
        Intrinsics.d(networkTracker, "networkTracker");
        Intrinsics.d(activityEventsManager, "activityEventsManager");
        Intrinsics.d(logTracker, "logTracker");
        Intrinsics.d(consoleLogsManager, "consoleLogsManager");
        Intrinsics.d(notificationTracker, "notificationTracker");
        Intrinsics.d(featureFlagProvider, "featureFlagProvider");
        this.f40437a = systemEventsManager;
        this.f40438b = touchTracker;
        this.f40439c = networkTracker;
        this.f40440d = activityEventsManager;
        this.f40441e = logTracker;
        this.f40442f = consoleLogsManager;
        this.f40443g = notificationTracker;
        this.f40444h = featureFlagProvider;
    }

    private final List b() {
        ArrayList arrayList = new ArrayList();
        try {
            List a2 = this.f40439c.a();
            Intrinsics.c(a2, "networkTracker.networkRequests");
            arrayList.addAll(a2);
            List d7 = this.f40437a.d();
            Intrinsics.c(d7, "systemEventsManager.systemEvents");
            arrayList.addAll(d7);
            List a10 = this.f40440d.a();
            Intrinsics.c(a10, "activityEventsManager.activityEvents");
            arrayList.addAll(a10);
            List b7 = this.f40441e.b();
            Intrinsics.c(b7, "logTracker.logEvents");
            arrayList.addAll(b7);
            List a11 = this.f40443g.a();
            Intrinsics.c(a11, "notificationTracker.notificationEvents");
            arrayList.addAll(a11);
            List e10 = this.f40438b.e();
            Intrinsics.c(e10, "touchTracker.touchEvents");
            arrayList.addAll(e10);
            if (this.f40444h.c()) {
                this.f40442f.a();
                List b8 = this.f40442f.b();
                Intrinsics.c(b8, "consoleLogsManager.consoleLogs");
                arrayList.addAll(b8);
            }
            kotlin.collections.p.m(arrayList);
            if (arrayList.size() > 999) {
                return arrayList.subList(arrayList.size() - androidx.room.H.MAX_BIND_PARAMETER_CNT, arrayList.size());
            }
        } catch (Exception e11) {
            d4.a("Failed to create activity history list.", e11);
        }
        return arrayList;
    }

    public final ActivityHistory a() {
        ActivityHistory activityHistory = new ActivityHistory();
        int i10 = 0;
        for (ActivityHistoryEvent activityHistoryEvent : CollectionsKt.p0(b())) {
            int a2 = i4.a(activityHistoryEvent);
            if (a2 != 0) {
                i10 += a2;
                if (i10 >= 5242880) {
                    return activityHistory;
                }
                ActivityHistoryEvent.EventType activityHistoryEventType = activityHistoryEvent.getActivityHistoryEventType();
                switch (activityHistoryEventType == null ? -1 : a.f40445a[activityHistoryEventType.ordinal()]) {
                    case 1:
                        activityHistory.getLogEvents().add((LogEvent) activityHistoryEvent);
                        break;
                    case 2:
                        activityHistory.getConsoleLogEvents().add((ConsoleLogEvent) activityHistoryEvent);
                        break;
                    case 3:
                        activityHistory.getNotificationEvents().add((NotificationEventResource) activityHistoryEvent);
                        break;
                    case 4:
                        activityHistory.getNetworkRequests().add((NetworkRequest) activityHistoryEvent);
                        break;
                    case 5:
                        activityHistory.getSystemEvents().add((SystemEvent) activityHistoryEvent);
                        break;
                    case 6:
                        activityHistory.getTouchEvents().add((TouchEvent) activityHistoryEvent);
                        break;
                    case 7:
                        activityHistory.getActivityEvents().add((ActivityEvent) activityHistoryEvent);
                        break;
                }
            }
        }
        return activityHistory;
    }
}
