package io.sentry;

/* loaded from: classes4.dex */
public final class TracesSampler {

    /* renamed from: a, reason: collision with root package name */
    public final SentryOptions f48011a;

    public TracesSampler(SentryOptions sentryOptions) {
        this.f48011a = sentryOptions;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0050 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final io.sentry.TracesSamplingDecision a(io.sentry.SamplingContext r13) {
        /*
            r12 = this;
            java.lang.Double r3 = r13.f47934b
            io.sentry.TransactionContext r1 = r13.f47933a
            io.sentry.TracesSamplingDecision r0 = r1.f49707d
            if (r0 == 0) goto Ld
            io.sentry.TracesSamplingDecision r13 = io.sentry.util.a.b(r0)
            return r13
        Ld:
            io.sentry.SentryOptions r2 = r12.f48011a
            io.sentry.SentryOptions$ProfilesSamplerCallback r0 = r2.getProfilesSampler()
            r4 = 0
            if (r0 == 0) goto L2b
            io.sentry.SentryOptions$ProfilesSamplerCallback r0 = r2.getProfilesSampler()     // Catch: java.lang.Throwable -> L1f
            java.lang.Double r0 = r0.sample(r13)     // Catch: java.lang.Throwable -> L1f
            goto L2c
        L1f:
            r0 = move-exception
            io.sentry.ILogger r5 = r2.getLogger()
            io.sentry.SentryLevel r6 = io.sentry.SentryLevel.ERROR
            java.lang.String r7 = "Error in the 'ProfilesSamplerCallback' callback."
            r5.j(r6, r7, r0)
        L2b:
            r0 = r4
        L2c:
            if (r0 != 0) goto L32
            java.lang.Double r0 = r2.getProfilesSampleRate()
        L32:
            r5 = r0
            r6 = 0
            r7 = 1
            if (r5 == 0) goto L45
            double r8 = r5.doubleValue()
            double r10 = r3.doubleValue()
            int r0 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r0 < 0) goto L45
            r0 = r7
            goto L46
        L45:
            r0 = r6
        L46:
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r0)
            io.sentry.SentryOptions$TracesSamplerCallback r0 = r2.getTracesSampler()
            if (r0 == 0) goto L82
            io.sentry.SentryOptions$TracesSamplerCallback r0 = r2.getTracesSampler()     // Catch: java.lang.Throwable -> L59
            java.lang.Double r13 = r0.sample(r13)     // Catch: java.lang.Throwable -> L59
            goto L67
        L59:
            r0 = move-exception
            r13 = r0
            io.sentry.ILogger r0 = r2.getLogger()
            io.sentry.SentryLevel r9 = io.sentry.SentryLevel.ERROR
            java.lang.String r10 = "Error in the 'TracesSamplerCallback' callback."
            r0.j(r9, r10, r13)
            r13 = r4
        L67:
            if (r13 == 0) goto L82
            io.sentry.TracesSamplingDecision r0 = new io.sentry.TracesSamplingDecision
            double r1 = r13.doubleValue()
            double r9 = r3.doubleValue()
            int r1 = (r1 > r9 ? 1 : (r1 == r9 ? 0 : -1))
            if (r1 < 0) goto L78
            r6 = r7
        L78:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r6)
            r2 = r13
            r4 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
        L82:
            r13 = r4
            r4 = r8
            io.sentry.TracesSamplingDecision r0 = r1.f48020r
            if (r0 == 0) goto L8d
            io.sentry.TracesSamplingDecision r13 = io.sentry.util.a.b(r0)
            return r13
        L8d:
            java.lang.Double r0 = r2.getTracesSampleRate()
            io.sentry.backpressure.IBackpressureMonitor r1 = r2.getBackpressureMonitor()
            int r1 = r1.a()
            double r1 = (double) r1
            r8 = 4611686018427387904(0x4000000000000000, double:2.0)
            double r1 = java.lang.Math.pow(r8, r1)
            if (r0 != 0) goto La4
        La2:
            r2 = r13
            goto Lae
        La4:
            double r8 = r0.doubleValue()
            double r8 = r8 / r1
            java.lang.Double r13 = java.lang.Double.valueOf(r8)
            goto La2
        Lae:
            if (r2 == 0) goto Lc7
            io.sentry.TracesSamplingDecision r0 = new io.sentry.TracesSamplingDecision
            double r8 = r2.doubleValue()
            double r10 = r3.doubleValue()
            int r13 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r13 < 0) goto Lbf
            r6 = r7
        Lbf:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r6)
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
        Lc7:
            io.sentry.TracesSamplingDecision r0 = new io.sentry.TracesSamplingDecision
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r2 = 0
            r5 = 0
            r4 = r1
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.TracesSampler.a(io.sentry.SamplingContext):io.sentry.TracesSamplingDecision");
    }

    public final boolean b(double d7) {
        Double profileSessionSampleRate = this.f48011a.getProfileSessionSampleRate();
        return profileSessionSampleRate != null && profileSessionSampleRate.doubleValue() >= d7;
    }
}
