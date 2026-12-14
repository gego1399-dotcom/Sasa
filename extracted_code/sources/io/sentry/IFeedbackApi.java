package io.sentry;

import io.sentry.SentryFeedbackOptions;
import io.sentry.protocol.Feedback;
import io.sentry.protocol.SentryId;

/* loaded from: classes.dex */
public interface IFeedbackApi {
    void b();

    void c(SentryId sentryId, SentryFeedbackOptions.OptionsConfigurator optionsConfigurator);

    SentryId d(Feedback feedback, Hint hint, ScopeCallback scopeCallback);

    SentryId e(Feedback feedback);

    void f(SentryFeedbackOptions.OptionsConfigurator optionsConfigurator);

    SentryId g(Feedback feedback, Hint hint);
}
