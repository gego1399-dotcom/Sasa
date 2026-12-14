package io.sentry;

import io.sentry.protocol.SentryId;

/* renamed from: io.sentry.n0, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3874n0 implements ISpan {

    /* renamed from: a, reason: collision with root package name */
    public static final C3874n0 f49199a = new C3874n0();

    @Override // io.sentry.ISpan
    public final SentryTraceHeader a() {
        return new SentryTraceHeader(SentryId.EMPTY_ID, SpanId.f47996b, Boolean.FALSE);
    }

    @Override // io.sentry.ISpan
    public final void addFeatureFlag(String str, Boolean bool) {
    }

    @Override // io.sentry.ISpan
    public final ISpan b(String str, N0 n02, Instrumenter instrumenter) {
        return f49199a;
    }

    @Override // io.sentry.ISpan
    public final boolean c() {
        return false;
    }

    @Override // io.sentry.ISpan
    public final void f(String str) {
    }

    @Override // io.sentry.ISpan
    public final void finish() {
    }

    @Override // io.sentry.ISpan
    public final String getDescription() {
        return null;
    }

    @Override // io.sentry.ISpan
    public final B1 getStatus() {
        return null;
    }

    @Override // io.sentry.ISpan
    public final void i(String str, Number number) {
    }

    @Override // io.sentry.ISpan
    public final boolean isNoOp() {
        return true;
    }

    @Override // io.sentry.ISpan
    public final void k(String str, Object obj) {
    }

    @Override // io.sentry.ISpan
    public final void l(B1 b12) {
    }

    @Override // io.sentry.ISpan
    public final BaggageHeader m() {
        return null;
    }

    @Override // io.sentry.ISpan
    public final void q(String str, Long l10, U u) {
    }

    @Override // io.sentry.ISpan
    public final z1 r() {
        return new z1(SentryId.EMPTY_ID, SpanId.f47996b, "op", null);
    }

    @Override // io.sentry.ISpan
    public final N0 s() {
        return new p1();
    }

    @Override // io.sentry.ISpan
    public final void t(B1 b12, N0 n02) {
    }

    @Override // io.sentry.ISpan
    public final N0 u() {
        return new p1();
    }
}
