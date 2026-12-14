package io.sentry.android.core;

import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.content.Context;
import com.google.firebase.messaging.C2637g;
import io.sentry.Hint;
import io.sentry.IScopes;
import io.sentry.SentryEvent;
import io.sentry.SentryLevel;
import io.sentry.cache.IEnvelopeCache;
import io.sentry.protocol.SentryId;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* loaded from: classes4.dex */
public final class L implements Runnable {

    /* renamed from: f, reason: collision with root package name */
    public static final long f48180f = TimeUnit.DAYS.toMillis(91);

    /* renamed from: a, reason: collision with root package name */
    public final Context f48181a;

    /* renamed from: b, reason: collision with root package name */
    public final IScopes f48182b;

    /* renamed from: c, reason: collision with root package name */
    public final SentryAndroidOptions f48183c;

    /* renamed from: d, reason: collision with root package name */
    public final K f48184d;

    /* renamed from: e, reason: collision with root package name */
    public final long f48185e;

    public L(Context context, IScopes iScopes, SentryAndroidOptions sentryAndroidOptions, io.sentry.transport.d dVar, K k10) {
        Context applicationContext = context.getApplicationContext();
        this.f48181a = applicationContext != null ? applicationContext : context;
        this.f48182b = iScopes;
        this.f48183c = sentryAndroidOptions;
        this.f48184d = k10;
        dVar.getClass();
        this.f48185e = System.currentTimeMillis() - f48180f;
    }

    public final void a(ApplicationExitInfo applicationExitInfo, boolean z5) {
        K k10 = this.f48184d;
        C2637g d7 = k10.d(applicationExitInfo, z5);
        if (d7 == null) {
            return;
        }
        SentryEvent sentryEvent = (SentryEvent) d7.f33118b;
        if (this.f48182b.captureEvent(sentryEvent, (Hint) d7.f33119c).equals(SentryId.EMPTY_ID) || ((io.sentry.hints.c) d7.f33120d).d()) {
            return;
        }
        this.f48183c.getLogger().n(SentryLevel.WARNING, "Timed out waiting to flush %s event to disk. Event: %s", k10.b(), sentryEvent.getEventId());
    }

    @Override // java.lang.Runnable
    public final void run() {
        ActivityManager activityManager = (ActivityManager) this.f48181a.getSystemService("activity");
        SentryAndroidOptions sentryAndroidOptions = this.f48183c;
        if (activityManager == null) {
            sentryAndroidOptions.getLogger().n(SentryLevel.ERROR, "Failed to retrieve ActivityManager.", new Object[0]);
            return;
        }
        ApplicationExitInfo applicationExitInfo = null;
        List<ApplicationExitInfo> historicalProcessExitReasons = activityManager.getHistoricalProcessExitReasons(null, 0, 0);
        if (historicalProcessExitReasons.isEmpty()) {
            sentryAndroidOptions.getLogger().n(SentryLevel.DEBUG, "No records in historical exit reasons.", new Object[0]);
            return;
        }
        IEnvelopeCache envelopeDiskCache = sentryAndroidOptions.getEnvelopeDiskCache();
        if ((envelopeDiskCache instanceof io.sentry.cache.c) && sentryAndroidOptions.isEnableAutoSessionTracking()) {
            io.sentry.cache.c cVar = (io.sentry.cache.c) envelopeDiskCache;
            if (!cVar.x()) {
                sentryAndroidOptions.getLogger().n(SentryLevel.WARNING, "Timed out waiting to flush previous session to its own file.", new Object[0]);
                cVar.f49022f.countDown();
            }
        }
        ArrayList arrayList = new ArrayList(historicalProcessExitReasons);
        K k10 = this.f48184d;
        Long a2 = k10.a();
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            ApplicationExitInfo c2 = Pa.d.c(it.next());
            if (c2.getReason() == k10.e()) {
                it.remove();
                applicationExitInfo = c2;
                break;
            }
        }
        if (applicationExitInfo == null) {
            sentryAndroidOptions.getLogger().n(SentryLevel.DEBUG, "No %ss have been found in the historical exit reasons list.", k10.b());
            return;
        }
        long timestamp = applicationExitInfo.getTimestamp();
        long j10 = this.f48185e;
        if (timestamp < j10) {
            sentryAndroidOptions.getLogger().n(SentryLevel.DEBUG, "Latest %s happened too long ago, returning early.", k10.b());
            return;
        }
        if (a2 != null && applicationExitInfo.getTimestamp() <= a2.longValue()) {
            sentryAndroidOptions.getLogger().n(SentryLevel.DEBUG, "Latest %s has already been reported, returning early.", k10.b());
            return;
        }
        if (k10.c()) {
            Collections.reverse(arrayList);
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ApplicationExitInfo c4 = Pa.d.c(it2.next());
                if (c4.getReason() == k10.e()) {
                    if (c4.getTimestamp() < j10) {
                        sentryAndroidOptions.getLogger().n(SentryLevel.DEBUG, "%s happened too long ago %s.", k10.b(), c4);
                    } else if (a2 == null || c4.getTimestamp() > a2.longValue()) {
                        a(c4, false);
                    } else {
                        sentryAndroidOptions.getLogger().n(SentryLevel.DEBUG, "%s has already been reported %s.", k10.b(), c4);
                    }
                }
            }
        }
        a(applicationExitInfo, true);
    }
}
