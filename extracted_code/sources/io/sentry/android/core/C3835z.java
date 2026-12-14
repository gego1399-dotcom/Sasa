package io.sentry.android.core;

/* renamed from: io.sentry.android.core.z, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3835z implements io.sentry.hints.a, io.sentry.hints.l {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f48701a;

    public C3835z(boolean z5) {
        this.f48701a = z5;
    }

    @Override // io.sentry.hints.a
    public final Long a() {
        return null;
    }

    @Override // io.sentry.hints.a
    public final boolean b() {
        return true;
    }

    @Override // io.sentry.hints.a
    public final String c() {
        return this.f48701a ? "anr_background" : "anr_foreground";
    }
}
