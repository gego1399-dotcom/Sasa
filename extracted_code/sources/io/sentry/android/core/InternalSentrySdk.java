package io.sentry.android.core;

import android.content.Context;
import android.content.pm.PackageInfo;
import io.sentry.ILogger;
import io.sentry.IScope;
import io.sentry.IScopes;
import io.sentry.ISerializer;
import io.sentry.PropagationContext;
import io.sentry.ScopeType;
import io.sentry.ScopesAdapter;
import io.sentry.Sentry;
import io.sentry.SentryBaseEvent;
import io.sentry.SentryEnvelope;
import io.sentry.SentryEvent;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.Session;
import io.sentry.SpanId;
import io.sentry.V0;
import io.sentry.android.core.performance.TimeSpan;
import io.sentry.protocol.C3879a;
import io.sentry.protocol.SentryId;
import io.sentry.protocol.User;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class InternalSentrySdk {
    private static void addTimeSpanToSerializedSpans(TimeSpan timeSpan, List<Map<String, Object>> list) {
        if (timeSpan.f48586c == 0) {
            ScopesAdapter.getInstance().getOptions().getLogger().n(SentryLevel.WARNING, "Can not convert not-started TimeSpan to Map for Hybrid SDKs.", new Object[0]);
            return;
        }
        if (timeSpan.d()) {
            ScopesAdapter.getInstance().getOptions().getLogger().n(SentryLevel.WARNING, "Can not convert not-stopped TimeSpan to Map for Hybrid SDKs.", new Object[0]);
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("description", timeSpan.f48584a);
        hashMap.put("start_timestamp_ms", Long.valueOf(timeSpan.f48585b));
        hashMap.put("end_timestamp_ms", Long.valueOf(timeSpan.b()));
        list.add(hashMap);
    }

    public static SentryId captureEnvelope(byte[] bArr, boolean z5) {
        ScopesAdapter scopesAdapter = ScopesAdapter.getInstance();
        SentryOptions options = scopesAdapter.getOptions();
        try {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
            try {
                ISerializer serializer = options.getSerializer();
                SentryEnvelope a2 = options.getEnvelopeReader().a(byteArrayInputStream);
                if (a2 == null) {
                    byteArrayInputStream.close();
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                Session.State state = null;
                boolean z6 = false;
                for (V0 v02 : a2.f47938b) {
                    arrayList.add(v02);
                    SentryEvent h6 = v02.h(serializer);
                    if (h6 != null) {
                        if (h6.isCrashed()) {
                            state = Session.State.Crashed;
                        }
                        if (h6.isCrashed() || h6.isErrored()) {
                            z6 = true;
                        }
                    }
                }
                Session updateSession = updateSession(scopesAdapter, options, state, z6);
                if (updateSession != null) {
                    arrayList.add(V0.e(serializer, updateSession));
                    deleteCurrentSessionFile(options, (z5 && scopesAdapter.getOptions().getThreadChecker().a()) ? false : true);
                    if (z5) {
                        scopesAdapter.startSession();
                    }
                }
                SentryId captureEnvelope = scopesAdapter.captureEnvelope(new SentryEnvelope(a2.f47937a, arrayList));
                byteArrayInputStream.close();
                return captureEnvelope;
            } finally {
            }
        } catch (Throwable th2) {
            options.getLogger().j(SentryLevel.ERROR, "Failed to capture envelope", th2);
            return null;
        }
    }

    private static void deleteCurrentSessionFile(SentryOptions sentryOptions, boolean z5) {
        if (z5) {
            deleteCurrentSessionFile(sentryOptions);
            return;
        }
        try {
            sentryOptions.getExecutorService().submit(new Ye.p(25, sentryOptions));
        } catch (Throwable th2) {
            sentryOptions.getLogger().j(SentryLevel.WARNING, "Submission of deletion of the current session file rejected.", th2);
        }
    }

    public static Map<String, Object> getAppStartMeasurement() {
        io.sentry.android.core.performance.h c2 = io.sentry.android.core.performance.h.c();
        ArrayList arrayList = new ArrayList();
        TimeSpan timeSpan = new TimeSpan();
        TimeSpan timeSpan2 = c2.f48605d;
        long j10 = timeSpan2.f48585b;
        long j11 = timeSpan2.f48586c;
        long j12 = io.sentry.android.core.performance.h.f48600y;
        timeSpan.f48584a = "Process Initialization";
        timeSpan.f48585b = j10;
        timeSpan.f48586c = j11;
        timeSpan.f48587d = j12;
        addTimeSpanToSerializedSpans(timeSpan, arrayList);
        addTimeSpanToSerializedSpans(c2.f48607f, arrayList);
        ArrayList arrayList2 = new ArrayList(c2.f48608g.values());
        Collections.sort(arrayList2);
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            addTimeSpanToSerializedSpans((TimeSpan) it.next(), arrayList);
        }
        ArrayList arrayList3 = new ArrayList(c2.f48609h);
        Collections.sort(arrayList3);
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            io.sentry.android.core.performance.c cVar = (io.sentry.android.core.performance.c) it2.next();
            addTimeSpanToSerializedSpans(cVar.a(), arrayList);
            addTimeSpanToSerializedSpans(cVar.b(), arrayList);
        }
        HashMap hashMap = new HashMap();
        hashMap.put("spans", arrayList);
        hashMap.put("type", c2.f48602a.toString().toLowerCase(Locale.ROOT));
        if (timeSpan2.e()) {
            hashMap.put("app_start_timestamp_ms", Long.valueOf(timeSpan2.f48585b));
        }
        return hashMap;
    }

    public static IScope getCurrentScope() {
        AtomicReference atomicReference = new AtomicReference();
        ScopesAdapter.getInstance().configureScope(ScopeType.COMBINED, new Va.j(26, atomicReference));
        return (IScope) atomicReference.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getCurrentScope$0(AtomicReference atomicReference, IScope iScope) {
        atomicReference.set(iScope.m55clone());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$updateSession$2(Session.State state, boolean z5, AtomicReference atomicReference, SentryOptions sentryOptions, IScope iScope) {
        Session session = iScope.getSession();
        if (session == null) {
            sentryOptions.getLogger().n(SentryLevel.INFO, "Session is null on updateSession", new Object[0]);
        } else if (session.c(state, null, z5, null)) {
            if (session.f47985g == Session.State.Crashed) {
                session.b(new Date());
                iScope.clearSession();
            }
            atomicReference.set(session);
        }
    }

    public static Map<String, Object> serializeScope(Context context, SentryAndroidOptions sentryAndroidOptions, IScope iScope) {
        HashMap hashMap = new HashMap();
        if (iScope != null) {
            try {
                ILogger logger = sentryAndroidOptions.getLogger();
                G6.c cVar = new G6.c(hashMap);
                S c2 = S.c(context, sentryAndroidOptions);
                iScope.getContexts().q(c2.a(true, true));
                iScope.getContexts().t(c2.f48212g);
                User user = iScope.getUser();
                if (user == null) {
                    user = new User();
                    iScope.setUser(user);
                }
                if (user.getId() == null) {
                    try {
                        user.setId(X.a(context));
                    } catch (RuntimeException e10) {
                        logger.j(SentryLevel.ERROR, "Could not retrieve installation ID", e10);
                    }
                }
                C3879a e11 = iScope.getContexts().e();
                if (e11 == null) {
                    e11 = new C3879a();
                }
                e11.f49290e = (String) M.f48188c.a(context);
                TimeSpan b7 = io.sentry.android.core.performance.h.c().b(sentryAndroidOptions);
                if (b7.e()) {
                    e11.f49287b = b7.c() == null ? null : new Date((long) (r5.d() / 1000000.0d));
                }
                N n = new N(sentryAndroidOptions.getLogger());
                PackageInfo e12 = M.e(context, sentryAndroidOptions.getLogger(), n);
                if (e12 != null) {
                    M.i(e12, n, c2, e11);
                }
                iScope.getContexts().o(e11);
                cVar.q(SentryBaseEvent.JsonKeys.USER);
                cVar.I(logger, iScope.getUser());
                cVar.q(SentryBaseEvent.JsonKeys.CONTEXTS);
                cVar.I(logger, iScope.getContexts());
                cVar.q(SentryBaseEvent.JsonKeys.TAGS);
                cVar.I(logger, iScope.getTags());
                cVar.q("extras");
                cVar.I(logger, iScope.getExtras());
                cVar.q("fingerprint");
                cVar.I(logger, iScope.getFingerprint());
                cVar.q("level");
                cVar.I(logger, iScope.getLevel());
                cVar.q(SentryBaseEvent.JsonKeys.BREADCRUMBS);
                cVar.I(logger, iScope.getBreadcrumbs());
            } catch (Throwable th2) {
                sentryAndroidOptions.getLogger().j(SentryLevel.ERROR, "Could not serialize scope.", th2);
                return new HashMap();
            }
        }
        return hashMap;
    }

    public static void setTrace(String str, String str2, Double d7, Double d8) {
        Sentry.getCurrentScopes().configureScope(new B5.K(26, new PropagationContext(new SentryId(str), new SpanId(), new SpanId(str2), io.sentry.util.q.a(null, null, d7, d8), null)));
    }

    private static Session updateSession(IScopes iScopes, SentryOptions sentryOptions, Session.State state, boolean z5) {
        AtomicReference atomicReference = new AtomicReference();
        iScopes.configureScope(new Vd.b(state, z5, atomicReference, sentryOptions));
        return (Session) atomicReference.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void deleteCurrentSessionFile(SentryOptions sentryOptions) {
        String cacheDirPath = sentryOptions.getCacheDirPath();
        if (cacheDirPath == null) {
            sentryOptions.getLogger().n(SentryLevel.INFO, "Cache dir is not set, not deleting the current session.", new Object[0]);
            return;
        }
        int i10 = io.sentry.cache.c.f49021j;
        if (new File(cacheDirPath, "session.json").delete()) {
            return;
        }
        sentryOptions.getLogger().n(SentryLevel.WARNING, "Failed to delete the current session file.", new Object[0]);
    }
}
