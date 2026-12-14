package io.sentry;

import io.sentry.SentryFeedbackOptions;
import io.sentry.protocol.Feedback;
import io.sentry.protocol.SentryId;

/* renamed from: io.sentry.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3887u implements IFeedbackApi {

    /* renamed from: a, reason: collision with root package name */
    public final D0 f49580a;

    public C3887u(D0 d02) {
        this.f49580a = d02;
    }

    @Override // io.sentry.IFeedbackApi
    public final void b() {
        c(null, null);
    }

    @Override // io.sentry.IFeedbackApi
    public final void c(SentryId sentryId, SentryFeedbackOptions.OptionsConfigurator optionsConfigurator) {
        this.f49580a.getOptions().getFeedbackOptions().f47958w.showForm(sentryId, optionsConfigurator);
    }

    @Override // io.sentry.IFeedbackApi
    public final SentryId d(Feedback feedback, Hint hint, ScopeCallback scopeCallback) {
        return this.f49580a.captureFeedback(feedback, hint, scopeCallback);
    }

    @Override // io.sentry.IFeedbackApi
    public final SentryId e(Feedback feedback) {
        return this.f49580a.captureFeedback(feedback, null);
    }

    @Override // io.sentry.IFeedbackApi
    public final void f(SentryFeedbackOptions.OptionsConfigurator optionsConfigurator) {
        c(null, optionsConfigurator);
    }

    @Override // io.sentry.IFeedbackApi
    public final SentryId g(Feedback feedback, Hint hint) {
        return this.f49580a.captureFeedback(feedback, hint, null);
    }
}
