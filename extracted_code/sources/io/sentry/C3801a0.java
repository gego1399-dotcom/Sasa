package io.sentry;

import io.sentry.SentryFeedbackOptions;
import io.sentry.protocol.Feedback;
import io.sentry.protocol.SentryId;

/* renamed from: io.sentry.a0, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3801a0 implements IFeedbackApi {

    /* renamed from: a, reason: collision with root package name */
    public static final C3801a0 f48068a = new C3801a0();

    @Override // io.sentry.IFeedbackApi
    public final void b() {
    }

    @Override // io.sentry.IFeedbackApi
    public final void c(SentryId sentryId, SentryFeedbackOptions.OptionsConfigurator optionsConfigurator) {
    }

    @Override // io.sentry.IFeedbackApi
    public final SentryId d(Feedback feedback, Hint hint, ScopeCallback scopeCallback) {
        return SentryId.EMPTY_ID;
    }

    @Override // io.sentry.IFeedbackApi
    public final SentryId e(Feedback feedback) {
        return SentryId.EMPTY_ID;
    }

    @Override // io.sentry.IFeedbackApi
    public final void f(SentryFeedbackOptions.OptionsConfigurator optionsConfigurator) {
    }

    @Override // io.sentry.IFeedbackApi
    public final SentryId g(Feedback feedback, Hint hint) {
        return SentryId.EMPTY_ID;
    }
}
