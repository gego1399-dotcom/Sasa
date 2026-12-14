package io.sentry;

/* loaded from: classes4.dex */
public final class D implements C {

    /* renamed from: a, reason: collision with root package name */
    public final Runtime f47755a = Runtime.getRuntime();

    @Override // io.sentry.C
    public final void a() {
    }

    @Override // io.sentry.C
    public final void b(C3886t0 c3886t0) {
        Runtime runtime = this.f47755a;
        c3886t0.i(runtime.totalMemory() - runtime.freeMemory());
    }
}
