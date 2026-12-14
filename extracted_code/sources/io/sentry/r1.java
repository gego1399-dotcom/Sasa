package io.sentry;

import io.sentry.SentryFeedbackOptions;
import io.sentry.protocol.SentryId;

/* loaded from: classes.dex */
public final /* synthetic */ class r1 implements io.sentry.util.f, Z0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49462a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SentryOptions f49463b;

    public /* synthetic */ r1(SentryOptions sentryOptions, int i10) {
        this.f49462a = i10;
        this.f49463b = sentryOptions;
    }

    @Override // io.sentry.util.f
    public Object h() {
        Dsn lambda$new$0;
        ISerializer lambda$new$1;
        IEnvelopeReader lambda$new$2;
        switch (this.f49462a) {
            case 0:
                lambda$new$0 = this.f49463b.lambda$new$0();
                return lambda$new$0;
            case 1:
                lambda$new$1 = this.f49463b.lambda$new$1();
                return lambda$new$1;
            default:
                lambda$new$2 = this.f49463b.lambda$new$2();
                return lambda$new$2;
        }
    }

    @Override // io.sentry.Z0
    public void showForm(SentryId sentryId, SentryFeedbackOptions.OptionsConfigurator optionsConfigurator) {
        this.f49463b.lambda$new$4(sentryId, optionsConfigurator);
    }
}
