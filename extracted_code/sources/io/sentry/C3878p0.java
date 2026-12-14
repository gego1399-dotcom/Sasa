package io.sentry;

import io.sentry.protocol.SentryId;

/* renamed from: io.sentry.p0, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3878p0 implements ITransaction {

    /* renamed from: a, reason: collision with root package name */
    public static final C3878p0 f49215a = new C3878p0();

    @Override // io.sentry.ISpan
    public final SentryTraceHeader a() {
        return new SentryTraceHeader(SentryId.EMPTY_ID, SpanId.f47996b, Boolean.FALSE);
    }

    @Override // io.sentry.ISpan
    public final void addFeatureFlag(String str, Boolean bool) {
    }

    @Override // io.sentry.ISpan
    public final ISpan b(String str, N0 n02, Instrumenter instrumenter) {
        return C3874n0.f49199a;
    }

    @Override // io.sentry.ISpan
    public final boolean c() {
        return true;
    }

    @Override // io.sentry.ITransaction
    public final void d(B1 b12, boolean z5, Hint hint) {
    }

    @Override // io.sentry.ITransaction
    public final void e(String str, io.sentry.protocol.y yVar) {
    }

    @Override // io.sentry.ISpan
    public final void f(String str) {
    }

    @Override // io.sentry.ISpan
    public final void finish() {
    }

    @Override // io.sentry.ITransaction
    public final SentryId g() {
        return SentryId.EMPTY_ID;
    }

    @Override // io.sentry.ISpan
    public final String getDescription() {
        return null;
    }

    @Override // io.sentry.ITransaction
    public final String getName() {
        return "";
    }

    @Override // io.sentry.ISpan
    public final B1 getStatus() {
        return null;
    }

    @Override // io.sentry.ISpan
    public final ISpan h(String str, String str2, N0 n02, Instrumenter instrumenter, A6.c cVar) {
        return C3874n0.f49199a;
    }

    @Override // io.sentry.ISpan
    public final void i(String str, Number number) {
    }

    @Override // io.sentry.ISpan
    public final boolean isNoOp() {
        return true;
    }

    @Override // io.sentry.ISpan
    public final TraceContext j() {
        return new TraceContext(SentryId.EMPTY_ID, "", null, null, null, null, null, null, null, null);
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
    public final void n() {
    }

    @Override // io.sentry.ITransaction
    public final ISpan o() {
        return null;
    }

    @Override // io.sentry.ITransaction
    public final void p() {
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
