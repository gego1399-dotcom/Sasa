package io.sentry.android.core;

import android.content.Context;
import io.sentry.EventProcessor;
import io.sentry.Hint;
import io.sentry.SentryEvent;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.X0;
import io.sentry.cache.PersistingScopeObserver;
import io.sentry.protocol.C3879a;
import io.sentry.protocol.SentryTransaction;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class J implements EventProcessor {

    /* renamed from: a, reason: collision with root package name */
    public final Context f48174a;

    /* renamed from: b, reason: collision with root package name */
    public final SentryAndroidOptions f48175b;

    /* renamed from: c, reason: collision with root package name */
    public final N f48176c;

    /* renamed from: d, reason: collision with root package name */
    public final X0 f48177d;

    /* renamed from: e, reason: collision with root package name */
    public final PersistingScopeObserver f48178e;

    /* renamed from: f, reason: collision with root package name */
    public final List f48179f = Collections.singletonList(new H(this));

    public J(Context context, N n, SentryAndroidOptions sentryAndroidOptions) {
        Context applicationContext = context.getApplicationContext();
        this.f48174a = applicationContext != null ? applicationContext : context;
        this.f48175b = sentryAndroidOptions;
        this.f48176c = n;
        this.f48178e = sentryAndroidOptions.findPersistingScopeObserver();
        this.f48177d = new X0(new Zg.a(20, sentryAndroidOptions));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0802  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0934  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x09bc  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x09cc  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x07f4  */
    /* JADX WARN: Removed duplicated region for block: B:458:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:459:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:466:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:467:0x022a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x025c  */
    /* JADX WARN: Type inference failed for: r0v102, types: [boolean] */
    /* JADX WARN: Type inference failed for: r18v21 */
    /* JADX WARN: Type inference failed for: r18v22 */
    /* JADX WARN: Type inference failed for: r18v3 */
    /* JADX WARN: Type inference failed for: r18v4 */
    /* JADX WARN: Type inference failed for: r18v8 */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r19v12 */
    /* JADX WARN: Type inference failed for: r19v2 */
    /* JADX WARN: Type inference failed for: r19v3 */
    /* JADX WARN: Type inference failed for: r19v4 */
    /* JADX WARN: Type inference failed for: r19v5, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r19v6 */
    /* JADX WARN: Type inference failed for: r19v9 */
    /* JADX WARN: Type inference failed for: r33v0, types: [io.sentry.android.core.J] */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v39 */
    @Override // io.sentry.EventProcessor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final io.sentry.SentryEvent b(io.sentry.SentryEvent r34, io.sentry.Hint r35) {
        /*
            Method dump skipped, instructions count: 2515
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.android.core.J.b(io.sentry.SentryEvent, io.sentry.Hint):io.sentry.SentryEvent");
    }

    @Override // io.sentry.EventProcessor
    public final SentryTransaction c(SentryTransaction sentryTransaction, Hint hint) {
        return sentryTransaction;
    }

    public final Object d(String str, Class cls, Object obj, I i10) {
        if (i10 == I.CURRENT || i10 == I.PERSISTED_WITH_CURRENT_FALLBACK) {
            return obj;
        }
        if (i10 == I.NONE) {
            return null;
        }
        return io.sentry.cache.b.c(this.f48175b, ".options-cache", str, cls);
    }

    public final Object e(String str, Class cls, Object obj, I i10) {
        if (i10 != I.CURRENT) {
            if (i10 == I.NONE) {
                return null;
            }
            Object c2 = io.sentry.cache.b.c(this.f48175b, ".options-cache", str, cls);
            if (c2 != null || i10 == I.PERSISTED) {
                return c2;
            }
        }
        return obj;
    }

    public final Object f(SentryOptions sentryOptions, String str, Class cls) {
        PersistingScopeObserver persistingScopeObserver = this.f48178e;
        if (persistingScopeObserver == null) {
            return null;
        }
        return persistingScopeObserver.k(sentryOptions, str, cls);
    }

    public final void g(SentryEvent sentryEvent) {
        String release = sentryEvent.getRelease();
        if (release != null) {
            try {
                C3879a e10 = sentryEvent.getContexts().e();
                if (e10 == null) {
                    e10 = new C3879a();
                }
                String substring = release.substring(release.indexOf(64) + 1, release.indexOf(43));
                String substring2 = release.substring(release.indexOf(43) + 1);
                e10.f49291f = substring;
                e10.f49292g = substring2;
                sentryEvent.getContexts().o(e10);
            } catch (Throwable unused) {
                this.f48175b.getLogger().n(SentryLevel.WARNING, "Failed to parse release from scope cache: %s", release);
            }
        }
    }

    @Override // io.sentry.EventProcessor
    public final Long getOrder() {
        return 12000L;
    }

    public final void h(SentryEvent sentryEvent, I i10) {
        String release;
        String dist = sentryEvent.getDist();
        SentryAndroidOptions sentryAndroidOptions = this.f48175b;
        if (dist == null) {
            sentryEvent.setDist((String) e("dist.json", String.class, sentryAndroidOptions.getDist(), i10));
        }
        if (sentryEvent.getDist() != null || (release = sentryEvent.getRelease()) == null) {
            return;
        }
        try {
            sentryEvent.setDist(release.substring(release.indexOf(43) + 1));
        } catch (Throwable unused) {
            sentryAndroidOptions.getLogger().n(SentryLevel.WARNING, "Failed to parse release from scope cache: %s", release);
        }
    }
}
