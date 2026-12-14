package io.sentry;

import io.sentry.protocol.SentryId;

/* loaded from: classes4.dex */
public final class TransactionContext extends z1 {

    /* renamed from: s, reason: collision with root package name */
    public static final io.sentry.protocol.y f48017s = io.sentry.protocol.y.CUSTOM;

    /* renamed from: p, reason: collision with root package name */
    public String f48018p;

    /* renamed from: q, reason: collision with root package name */
    public io.sentry.protocol.y f48019q;

    /* renamed from: r, reason: collision with root package name */
    public final TracesSamplingDecision f48020r;

    public TransactionContext(String str, io.sentry.protocol.y yVar, String str2) {
        this(str, yVar, str2, null);
    }

    public static TransactionContext b(PropagationContext propagationContext) {
        TracesSamplingDecision tracesSamplingDecision;
        Boolean bool = propagationContext.f47912d;
        C3842b c3842b = propagationContext.f47913e;
        Double d7 = c3842b.f48991c;
        if (bool == null) {
            tracesSamplingDecision = null;
        } else {
            Double d8 = c3842b.f48992d;
            tracesSamplingDecision = new TracesSamplingDecision(bool, d7, Double.valueOf(d8 == null ? 0.0d : d8.doubleValue()));
        }
        return new TransactionContext(propagationContext.f47909a, propagationContext.f47910b, propagationContext.f47911c, tracesSamplingDecision, c3842b);
    }

    public final void c(String str) {
        this.f48018p = str;
    }

    public final void d(io.sentry.protocol.y yVar) {
        this.f48019q = yVar;
    }

    public TransactionContext(String str, String str2) {
        this(str, io.sentry.protocol.y.CUSTOM, str2, null);
    }

    public TransactionContext(String str, io.sentry.protocol.y yVar, String str2, TracesSamplingDecision tracesSamplingDecision) {
        super(new SentryId(), new SpanId(), str2, null);
        io.sentry.util.a.p(str, "name is required");
        this.f48018p = str;
        this.f48019q = yVar;
        a(tracesSamplingDecision);
        this.m = io.sentry.util.q.a(null, tracesSamplingDecision == null ? null : tracesSamplingDecision.f48012a, tracesSamplingDecision == null ? null : tracesSamplingDecision.f48013b, tracesSamplingDecision == null ? null : tracesSamplingDecision.f48014c);
    }

    public TransactionContext(SentryId sentryId, SpanId spanId, SpanId spanId2, TracesSamplingDecision tracesSamplingDecision, C3842b c3842b) {
        super(sentryId, spanId, "default", spanId2);
        this.f48018p = "<unlabeled transaction>";
        this.f48020r = tracesSamplingDecision;
        this.f48019q = f48017s;
        this.m = io.sentry.util.q.a(c3842b, tracesSamplingDecision == null ? null : tracesSamplingDecision.f48012a, tracesSamplingDecision == null ? null : tracesSamplingDecision.f48013b, tracesSamplingDecision != null ? tracesSamplingDecision.f48014c : null);
    }
}
