package io.sentry.cache;

import B5.K;
import com.adjust.sdk.Constants;
import io.sentry.Breadcrumb;
import io.sentry.C0;
import io.sentry.PropagationContext;
import io.sentry.Scope;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.protocol.Contexts;
import io.sentry.protocol.Request;
import io.sentry.protocol.SentryId;
import io.sentry.protocol.User;
import io.sentry.util.LazyEvaluator;
import io.sentry.z1;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final class PersistingScopeObserver extends C0 {

    /* renamed from: f, reason: collision with root package name */
    public static final Charset f49007f = Charset.forName(Constants.ENCODING);

    /* renamed from: g, reason: collision with root package name */
    public static final Object f49008g = new Object();

    /* renamed from: h, reason: collision with root package name */
    public static final Object f49009h = new Object();

    /* renamed from: a, reason: collision with root package name */
    public final SentryAndroidOptions f49010a;

    /* renamed from: b, reason: collision with root package name */
    public final LazyEvaluator f49011b = new LazyEvaluator(new K(24, this));

    /* renamed from: c, reason: collision with root package name */
    public final ConcurrentHashMap f49012c = new ConcurrentHashMap();

    /* renamed from: d, reason: collision with root package name */
    public final ConcurrentLinkedQueue f49013d = new ConcurrentLinkedQueue();

    /* renamed from: e, reason: collision with root package name */
    public final AtomicBoolean f49014e = new AtomicBoolean(false);

    public PersistingScopeObserver(SentryAndroidOptions sentryAndroidOptions) {
        this.f49010a = sentryAndroidOptions;
    }

    @Override // io.sentry.C0, io.sentry.IScopeObserver
    public final void a(Map map) {
        j(map, "tags.json");
    }

    @Override // io.sentry.IScopeObserver
    public final void addBreadcrumb(Breadcrumb breadcrumb) {
        if (this.f49010a.isEnableScopePersistence()) {
            this.f49013d.offer(breadcrumb);
            l();
        }
    }

    @Override // io.sentry.C0, io.sentry.IScopeObserver
    public final void b(Collection collection) {
        if (collection.isEmpty() && this.f49010a.isEnableScopePersistence()) {
            this.f49013d.offer(f49009h);
            l();
        }
    }

    @Override // io.sentry.IScopeObserver
    public final void c(z1 z1Var, Scope scope) {
        if (z1Var == null) {
            PropagationContext propagationContext = scope.getPropagationContext();
            z1 z1Var2 = new z1(propagationContext.f47909a, propagationContext.f47910b, "default", null);
            z1Var2.f49712i = "auto";
            z1Var = z1Var2;
        }
        j(z1Var, "trace.json");
    }

    @Override // io.sentry.C0, io.sentry.IScopeObserver
    public final void d(Contexts contexts) {
        j(contexts, "contexts.json");
    }

    @Override // io.sentry.C0, io.sentry.IScopeObserver
    public final void e(Request request) {
        j(request, "request.json");
    }

    @Override // io.sentry.C0, io.sentry.IScopeObserver
    public final void g(Map map) {
        j(map, "extras.json");
    }

    public final void i(String str) {
        b.a(this.f49010a, ".scope-cache", str);
    }

    public final void j(Object obj, String str) {
        if (this.f49010a.isEnableScopePersistence()) {
            if (obj == null) {
                obj = f49008g;
            }
            this.f49012c.put(str, obj);
            l();
        }
    }

    public final Object k(SentryOptions sentryOptions, String str, Class cls) {
        if (!str.equals("breadcrumbs.json")) {
            return b.c(sentryOptions, ".scope-cache", str, cls);
        }
        try {
            return cls.cast(((io.sentry.cache.tape.e) this.f49011b.a()).R());
        } catch (IOException unused) {
            sentryOptions.getLogger().n(SentryLevel.ERROR, "Unable to read serialized breadcrumbs from QueueFile", new Object[0]);
            return null;
        }
    }

    public final void l() {
        SentryAndroidOptions sentryAndroidOptions = this.f49010a;
        AtomicBoolean atomicBoolean = this.f49014e;
        if (atomicBoolean.compareAndSet(false, true)) {
            try {
                if (sentryAndroidOptions.getExecutorService().submit(new e(this, 0)).isCancelled()) {
                    atomicBoolean.set(false);
                }
            } catch (Throwable th2) {
                atomicBoolean.set(false);
                sentryAndroidOptions.getLogger().j(SentryLevel.ERROR, "Scope persistence flush could not be submitted", th2);
            }
        }
    }

    @Override // io.sentry.C0, io.sentry.IScopeObserver
    public final void setFingerprint(List list) {
        j(list, "fingerprint.json");
    }

    @Override // io.sentry.C0, io.sentry.IScopeObserver
    public final void setLevel(SentryLevel sentryLevel) {
        j(sentryLevel, "level.json");
    }

    @Override // io.sentry.C0, io.sentry.IScopeObserver
    public final void setReplayId(SentryId sentryId) {
        j(sentryId, "replay.json");
    }

    @Override // io.sentry.C0, io.sentry.IScopeObserver
    public final void setTransaction(String str) {
        j(str, "transaction.json");
    }

    @Override // io.sentry.IScopeObserver
    public final void setUser(User user) {
        j(user, "user.json");
    }
}
