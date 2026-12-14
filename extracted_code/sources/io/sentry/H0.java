package io.sentry;

/* loaded from: classes4.dex */
public final class H0 implements SentryDateProvider {

    /* renamed from: a, reason: collision with root package name */
    public final SentryDateProvider f47839a;

    public H0() {
        if (io.sentry.util.j.f49614a || !io.sentry.util.j.f49615b) {
            this.f47839a = new q1();
        } else {
            this.f47839a = new C3847c1();
        }
    }

    @Override // io.sentry.SentryDateProvider
    public final N0 a() {
        return this.f47839a.a();
    }
}
