package io.sentry;

import io.sentry.protocol.SentryTransaction;

/* loaded from: classes4.dex */
public final class s1 implements EventProcessor {

    /* renamed from: a, reason: collision with root package name */
    public final String f49526a;

    /* renamed from: b, reason: collision with root package name */
    public final String f49527b;

    public s1() {
        String property = System.getProperty("java.version");
        String property2 = System.getProperty("java.vendor");
        this.f49526a = property;
        this.f49527b = property2;
    }

    @Override // io.sentry.EventProcessor
    public final SentryEvent b(SentryEvent sentryEvent, Hint hint) {
        d(sentryEvent);
        return sentryEvent;
    }

    @Override // io.sentry.EventProcessor
    public final SentryTransaction c(SentryTransaction sentryTransaction, Hint hint) {
        d(sentryTransaction);
        return sentryTransaction;
    }

    public final void d(SentryBaseEvent sentryBaseEvent) {
        if (sentryBaseEvent.getContexts().i() == null) {
            sentryBaseEvent.getContexts().v(new io.sentry.protocol.o());
        }
        io.sentry.protocol.o i10 = sentryBaseEvent.getContexts().i();
        if (i10 != null && i10.f49390a == null && i10.f49391b == null) {
            i10.f49390a = this.f49527b;
            i10.f49391b = this.f49526a;
        }
    }

    @Override // io.sentry.EventProcessor
    public final Long getOrder() {
        return 2000L;
    }
}
