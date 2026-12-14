package io.sentry.android.core;

import android.content.Context;
import android.content.pm.PackageInfo;
import androidx.appcompat.widget.C1243n0;
import io.sentry.EventProcessor;
import io.sentry.Hint;
import io.sentry.ILogger;
import io.sentry.SentryBaseEvent;
import io.sentry.SentryLevel;
import io.sentry.SentryReplayEvent;
import io.sentry.android.core.performance.TimeSpan;
import io.sentry.protocol.C3879a;
import io.sentry.protocol.SentryTransaction;
import io.sentry.protocol.User;
import io.sentry.util.LazyEvaluator;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;

/* loaded from: classes.dex */
public final class P implements EventProcessor {

    /* renamed from: a, reason: collision with root package name */
    public final Context f48199a;

    /* renamed from: b, reason: collision with root package name */
    public final N f48200b;

    /* renamed from: c, reason: collision with root package name */
    public final SentryAndroidOptions f48201c;

    /* renamed from: d, reason: collision with root package name */
    public final Future f48202d;

    public P(Context context, N n, SentryAndroidOptions sentryAndroidOptions) {
        Future future;
        new LazyEvaluator(new C1243n0(26));
        Context applicationContext = context.getApplicationContext();
        this.f48199a = applicationContext != null ? applicationContext : context;
        this.f48200b = n;
        this.f48201c = sentryAndroidOptions;
        ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new O());
        try {
            future = newSingleThreadExecutor.submit(new Na.C(4, this, sentryAndroidOptions));
        } catch (RejectedExecutionException e10) {
            sentryAndroidOptions.getLogger().j(SentryLevel.WARNING, "Device info caching task rejected.", e10);
            future = null;
        }
        this.f48202d = future;
        newSingleThreadExecutor.shutdown();
    }

    @Override // io.sentry.EventProcessor
    public final SentryReplayEvent a(SentryReplayEvent sentryReplayEvent, Hint hint) {
        boolean f6 = f(sentryReplayEvent, hint);
        if (f6) {
            d(sentryReplayEvent, hint);
        }
        e(sentryReplayEvent, false, f6);
        return sentryReplayEvent;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004c  */
    @Override // io.sentry.EventProcessor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final io.sentry.SentryEvent b(io.sentry.SentryEvent r9, io.sentry.Hint r10) {
        /*
            r8 = this;
            boolean r0 = r8.f(r9, r10)
            r1 = 1
            if (r0 == 0) goto L5f
            r8.d(r9, r10)
            java.util.List r2 = r9.getThreads()
            if (r2 == 0) goto L5f
            boolean r10 = io.sentry.util.a.k(r10)
            java.util.List r2 = r9.getThreads()
            java.util.Iterator r2 = r2.iterator()
        L1c:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L5f
            java.lang.Object r3 = r2.next()
            io.sentry.protocol.u r3 = (io.sentry.protocol.u) r3
            io.sentry.android.core.internal.util.f r4 = io.sentry.android.core.internal.util.f.f48521a
            r4.getClass()
            java.lang.Long r4 = r3.f49442a
            if (r4 == 0) goto L47
            long r4 = r4.longValue()
            android.os.Looper r6 = android.os.Looper.getMainLooper()
            java.lang.Thread r6 = r6.getThread()
            long r6 = io.sentry.android.core.internal.util.f.d(r6)
            int r4 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r4 != 0) goto L47
            r4 = r1
            goto L48
        L47:
            r4 = 0
        L48:
            java.lang.Boolean r5 = r3.f49447f
            if (r5 != 0) goto L52
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r4)
            r3.f49447f = r5
        L52:
            if (r10 != 0) goto L1c
            java.lang.Boolean r5 = r3.f49449h
            if (r5 != 0) goto L1c
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            r3.f49449h = r4
            goto L1c
        L5f:
            r8.e(r9, r1, r0)
            java.util.List r10 = r9.getExceptions()
            if (r10 == 0) goto La8
            int r0 = r10.size()
            if (r0 <= r1) goto La8
            int r0 = r10.size()
            int r0 = r0 - r1
            java.lang.Object r0 = r10.get(r0)
            io.sentry.protocol.SentryException r0 = (io.sentry.protocol.SentryException) r0
            java.lang.String r1 = "java.lang"
            java.lang.String r2 = r0.f49273c
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto La8
            io.sentry.protocol.t r0 = r0.f49275e
            if (r0 == 0) goto La8
            java.util.List r0 = r0.f49437a
            if (r0 == 0) goto La8
            java.util.Iterator r0 = r0.iterator()
        L8f:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto La8
            java.lang.Object r1 = r0.next()
            io.sentry.protocol.r r1 = (io.sentry.protocol.r) r1
            java.lang.String r2 = "com.android.internal.os.RuntimeInit$MethodAndArgsCaller"
            java.lang.String r1 = r1.f49423f
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L8f
            java.util.Collections.reverse(r10)
        La8:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.android.core.P.b(io.sentry.SentryEvent, io.sentry.Hint):io.sentry.SentryEvent");
    }

    @Override // io.sentry.EventProcessor
    public final SentryTransaction c(SentryTransaction sentryTransaction, Hint hint) {
        boolean f6 = f(sentryTransaction, hint);
        if (f6) {
            d(sentryTransaction, hint);
        }
        e(sentryTransaction, false, f6);
        return sentryTransaction;
    }

    public final void d(SentryBaseEvent sentryBaseEvent, Hint hint) {
        Boolean bool;
        C3879a e10 = sentryBaseEvent.getContexts().e();
        if (e10 == null) {
            e10 = new C3879a();
        }
        e10.f49290e = (String) M.f48188c.a(this.f48199a);
        TimeSpan b7 = io.sentry.android.core.performance.h.c().b(this.f48201c);
        S s6 = null;
        if (b7.e()) {
            e10.f49287b = b7.c() == null ? null : new Date((long) (r1.d() / 1000000.0d));
        }
        if (!io.sentry.util.a.k(hint) && e10.f49296k == null && (bool = G.f48163e.f48167d) != null) {
            e10.f49296k = Boolean.valueOf(!bool.booleanValue());
        }
        Context context = this.f48199a;
        SentryAndroidOptions sentryAndroidOptions = this.f48201c;
        ILogger logger = sentryAndroidOptions.getLogger();
        N n = this.f48200b;
        PackageInfo e11 = M.e(context, logger, n);
        if (e11 != null) {
            String g8 = M.g(e11, n);
            if (sentryBaseEvent.getDist() == null) {
                sentryBaseEvent.setDist(g8);
            }
            Future future = this.f48202d;
            if (future != null) {
                try {
                    s6 = (S) future.get();
                } catch (Throwable th2) {
                    sentryAndroidOptions.getLogger().j(SentryLevel.ERROR, "Failed to retrieve device info", th2);
                }
            } else {
                sentryAndroidOptions.getLogger().n(SentryLevel.ERROR, "Failed to retrieve device info", new Object[0]);
            }
            M.i(e11, n, s6, e10);
        }
        sentryBaseEvent.getContexts().o(e10);
    }

    public final void e(SentryBaseEvent sentryBaseEvent, boolean z5, boolean z6) {
        User user = sentryBaseEvent.getUser();
        if (user == null) {
            user = new User();
            sentryBaseEvent.setUser(user);
        }
        if (user.getId() == null) {
            user.setId(X.a(this.f48199a));
        }
        String ipAddress = user.getIpAddress();
        SentryAndroidOptions sentryAndroidOptions = this.f48201c;
        if (ipAddress == null && sentryAndroidOptions.isSendDefaultPii()) {
            user.setIpAddress("{{auto}}");
        }
        io.sentry.protocol.f f6 = sentryBaseEvent.getContexts().f();
        Future future = this.f48202d;
        if (f6 == null) {
            if (future != null) {
                try {
                    sentryBaseEvent.getContexts().q(((S) future.get()).a(z5, z6));
                } catch (Throwable th2) {
                    sentryAndroidOptions.getLogger().j(SentryLevel.ERROR, "Failed to retrieve device info", th2);
                }
            } else {
                sentryAndroidOptions.getLogger().n(SentryLevel.ERROR, "Failed to retrieve device info", new Object[0]);
            }
            io.sentry.protocol.l h6 = sentryBaseEvent.getContexts().h();
            if (future != null) {
                try {
                    sentryBaseEvent.getContexts().t(((S) future.get()).f48212g);
                } catch (Throwable th3) {
                    sentryAndroidOptions.getLogger().j(SentryLevel.ERROR, "Failed to retrieve os system", th3);
                }
            } else {
                sentryAndroidOptions.getLogger().n(SentryLevel.ERROR, "Failed to retrieve device info", new Object[0]);
            }
            if (h6 != null) {
                String str = h6.f49372a;
                sentryBaseEvent.getContexts().l(h6, (str == null || str.isEmpty()) ? "os_1" : "os_" + str.trim().toLowerCase(Locale.ROOT));
            }
        }
        if (future == null) {
            sentryAndroidOptions.getLogger().n(SentryLevel.ERROR, "Failed to retrieve device info", new Object[0]);
            return;
        }
        try {
            Ha.l lVar = ((S) future.get()).f48210e;
            if (lVar != null) {
                HashMap hashMap = new HashMap();
                hashMap.put("isSideLoaded", String.valueOf(lVar.f6317b));
                String str2 = lVar.f6318c;
                if (str2 != null) {
                    hashMap.put("installerStore", str2);
                }
                for (Map.Entry entry : hashMap.entrySet()) {
                    sentryBaseEvent.setTag((String) entry.getKey(), (String) entry.getValue());
                }
            }
        } catch (Throwable th4) {
            sentryAndroidOptions.getLogger().j(SentryLevel.ERROR, "Error getting side loaded info.", th4);
        }
    }

    public final boolean f(SentryBaseEvent sentryBaseEvent, Hint hint) {
        if (io.sentry.util.a.q(hint)) {
            return true;
        }
        this.f48201c.getLogger().n(SentryLevel.DEBUG, "Event was cached so not applying data relevant to the current app execution/version: %s", sentryBaseEvent.getEventId());
        return false;
    }

    @Override // io.sentry.EventProcessor
    public final Long getOrder() {
        return 8000L;
    }
}
