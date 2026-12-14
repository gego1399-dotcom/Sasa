package io.sentry;

import io.sentry.Scope;
import io.sentry.Sentry;

/* loaded from: classes4.dex */
public final /* synthetic */ class I0 implements Scope.IWithSession, io.sentry.util.f, Sentry.OptionsConfiguration {
    @Override // io.sentry.Scope.IWithSession
    public void accept(Session session) {
    }

    @Override // io.sentry.Sentry.OptionsConfiguration
    public void configure(SentryOptions sentryOptions) {
        sentryOptions.setEnableExternalConfiguration(true);
    }

    @Override // io.sentry.util.f
    public Object h() {
        return SentryOptions.empty();
    }
}
