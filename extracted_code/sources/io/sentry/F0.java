package io.sentry;

/* loaded from: classes.dex */
public final /* synthetic */ class F0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f47821a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SentryOptions f47822b;

    public /* synthetic */ F0(SentryOptions sentryOptions, int i10) {
        this.f47821a = i10;
        this.f47822b = sentryOptions;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f47821a) {
            case 0:
                Sentry.lambda$handleAppStartProfilingConfig$3(this.f47822b);
                break;
            case 1:
                Sentry.lambda$notifyOptionsObservers$4(this.f47822b);
                break;
            default:
                this.f47822b.loadLazyFields();
                break;
        }
    }
}
