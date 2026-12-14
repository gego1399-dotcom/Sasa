package io.sentry.android.core;

import android.app.Activity;
import io.sentry.SentryFeedbackOptions;
import io.sentry.protocol.SentryId;

/* loaded from: classes4.dex */
public final class z0 {

    /* renamed from: a, reason: collision with root package name */
    public SentryFeedbackOptions.OptionsConfigurator f48702a;

    /* renamed from: b, reason: collision with root package name */
    public SentryId f48703b;

    /* renamed from: c, reason: collision with root package name */
    public final Activity f48704c;

    public z0(Activity activity) {
        this.f48704c = activity;
    }

    public final void a(SentryId sentryId) {
        this.f48703b = sentryId;
    }

    public final void b(SentryFeedbackOptions.OptionsConfigurator optionsConfigurator) {
        this.f48702a = optionsConfigurator;
    }

    public final A0 c() {
        return new A0(this.f48704c, this.f48703b, this.f48702a);
    }
}
