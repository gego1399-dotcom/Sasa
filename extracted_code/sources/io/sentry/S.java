package io.sentry;

import io.sentry.protocol.DebugMeta;
import io.sentry.protocol.SdkVersion;
import io.sentry.protocol.SentryException;
import io.sentry.protocol.SentryTransaction;
import io.sentry.protocol.User;
import java.io.Closeable;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class S implements EventProcessor, Closeable {

    /* renamed from: a, reason: collision with root package name */
    public final SentryOptions f47924a;

    /* renamed from: b, reason: collision with root package name */
    public final X0 f47925b;

    /* renamed from: c, reason: collision with root package name */
    public final X0 f47926c;

    /* renamed from: d, reason: collision with root package name */
    public volatile C3895y f47927d = null;

    public S(SentryOptions sentryOptions) {
        this.f47924a = sentryOptions;
        Zg.a aVar = new Zg.a(20, sentryOptions);
        this.f47926c = new X0(aVar);
        this.f47925b = new X0(aVar);
    }

    @Override // io.sentry.EventProcessor
    public final SentryReplayEvent a(SentryReplayEvent sentryReplayEvent, Hint hint) {
        if (sentryReplayEvent.getPlatform() == null) {
            sentryReplayEvent.setPlatform(SentryBaseEvent.DEFAULT_PLATFORM);
        }
        if (e(sentryReplayEvent, hint)) {
            d(sentryReplayEvent);
            SdkVersion sdkVersion = this.f47924a.getSessionReplay().getSdkVersion();
            if (sdkVersion != null) {
                sentryReplayEvent.setSdk(sdkVersion);
            }
        }
        return sentryReplayEvent;
    }

    @Override // io.sentry.EventProcessor
    public final SentryEvent b(SentryEvent sentryEvent, Hint hint) {
        ArrayList arrayList;
        if (sentryEvent.getPlatform() == null) {
            sentryEvent.setPlatform(SentryBaseEvent.DEFAULT_PLATFORM);
        }
        Throwable throwableMechanism = sentryEvent.getThrowableMechanism();
        if (throwableMechanism != null) {
            AtomicInteger atomicInteger = new AtomicInteger(-1);
            HashSet hashSet = new HashSet();
            ArrayDeque arrayDeque = new ArrayDeque();
            this.f47926c.a(throwableMechanism, atomicInteger, hashSet, arrayDeque, null);
            sentryEvent.setExceptions(new ArrayList(arrayDeque));
        }
        DebugMeta debugMeta = sentryEvent.getDebugMeta();
        SentryOptions sentryOptions = this.f47924a;
        DebugMeta a2 = DebugMeta.a(debugMeta, sentryOptions);
        if (a2 != null) {
            sentryEvent.setDebugMeta(a2);
        }
        Map a10 = sentryOptions.getModulesLoader().a();
        if (a10 != null) {
            Map<String, String> modules = sentryEvent.getModules();
            if (modules == null) {
                sentryEvent.setModules(a10);
            } else {
                modules.putAll(a10);
            }
        }
        if (e(sentryEvent, hint)) {
            d(sentryEvent);
            if (sentryEvent.getThreads() == null) {
                List<SentryException> exceptions = sentryEvent.getExceptions();
                if (exceptions == null || exceptions.isEmpty()) {
                    arrayList = null;
                } else {
                    arrayList = null;
                    for (SentryException sentryException : exceptions) {
                        if (sentryException.f49276f != null && sentryException.f49274d != null) {
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                            arrayList.add(sentryException.f49274d);
                        }
                    }
                }
                boolean isAttachThreads = sentryOptions.isAttachThreads();
                boolean z5 = false;
                X0 x02 = this.f47925b;
                if (isAttachThreads || io.sentry.hints.a.class.isInstance(hint.get("sentry:typeCheckHint"))) {
                    Object obj = hint.get("sentry:typeCheckHint");
                    boolean isAttachStacktrace = sentryOptions.isAttachStacktrace();
                    if (obj instanceof io.sentry.hints.a) {
                        z5 = ((io.sentry.hints.a) obj).b();
                        isAttachStacktrace = true;
                    }
                    sentryEvent.setThreads(x02.b(Thread.getAllStackTraces(), arrayList, z5, isAttachStacktrace));
                } else if (sentryOptions.isAttachStacktrace() && ((exceptions == null || exceptions.isEmpty()) && !io.sentry.hints.d.class.isInstance(hint.get("sentry:typeCheckHint")))) {
                    boolean isAttachStacktrace2 = sentryOptions.isAttachStacktrace();
                    HashMap hashMap = new HashMap();
                    Thread currentThread = Thread.currentThread();
                    hashMap.put(currentThread, currentThread.getStackTrace());
                    sentryEvent.setThreads(x02.b(hashMap, null, false, isAttachStacktrace2));
                    return sentryEvent;
                }
            }
        }
        return sentryEvent;
    }

    @Override // io.sentry.EventProcessor
    public final SentryTransaction c(SentryTransaction sentryTransaction, Hint hint) {
        if (sentryTransaction.getPlatform() == null) {
            sentryTransaction.setPlatform(SentryBaseEvent.DEFAULT_PLATFORM);
        }
        DebugMeta a2 = DebugMeta.a(sentryTransaction.getDebugMeta(), this.f47924a);
        if (a2 != null) {
            sentryTransaction.setDebugMeta(a2);
        }
        if (e(sentryTransaction, hint)) {
            d(sentryTransaction);
        }
        return sentryTransaction;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f47927d != null) {
            this.f47927d.a();
        }
    }

    public final void d(SentryBaseEvent sentryBaseEvent) {
        if (sentryBaseEvent.getRelease() == null) {
            sentryBaseEvent.setRelease(this.f47924a.getRelease());
        }
        if (sentryBaseEvent.getEnvironment() == null) {
            sentryBaseEvent.setEnvironment(this.f47924a.getEnvironment());
        }
        if (sentryBaseEvent.getServerName() == null) {
            sentryBaseEvent.setServerName(this.f47924a.getServerName());
        }
        if (this.f47924a.isAttachServerName() && sentryBaseEvent.getServerName() == null) {
            if (this.f47927d == null) {
                this.f47927d = C3895y.c();
            }
            if (this.f47927d != null) {
                sentryBaseEvent.setServerName(this.f47927d.b());
            }
        }
        if (sentryBaseEvent.getDist() == null) {
            sentryBaseEvent.setDist(this.f47924a.getDist());
        }
        if (sentryBaseEvent.getSdk() == null) {
            sentryBaseEvent.setSdk(this.f47924a.getSdkVersion());
        }
        SentryOptions sentryOptions = this.f47924a;
        if (sentryBaseEvent.getTags() == null) {
            sentryBaseEvent.setTags(sentryOptions.getTags());
        } else {
            for (Map.Entry<String, String> entry : sentryOptions.getTags().entrySet()) {
                if (!sentryBaseEvent.getTags().containsKey(entry.getKey())) {
                    sentryBaseEvent.setTag(entry.getKey(), entry.getValue());
                }
            }
        }
        User user = sentryBaseEvent.getUser();
        if (user == null) {
            user = new User();
            sentryBaseEvent.setUser(user);
        }
        if (user.getIpAddress() == null && this.f47924a.isSendDefaultPii()) {
            user.setIpAddress("{{auto}}");
        }
    }

    public final boolean e(SentryBaseEvent sentryBaseEvent, Hint hint) {
        if (io.sentry.util.a.q(hint)) {
            return true;
        }
        this.f47924a.getLogger().n(SentryLevel.DEBUG, "Event was cached so not applying data relevant to the current app execution/version: %s", sentryBaseEvent.getEventId());
        return false;
    }

    @Override // io.sentry.EventProcessor
    public final Long getOrder() {
        return 0L;
    }
}
