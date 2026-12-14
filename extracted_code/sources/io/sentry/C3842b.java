package io.sentry;

import io.sentry.protocol.SentryId;
import io.sentry.util.AutoClosableReentrantLock;
import java.nio.charset.Charset;
import java.text.DecimalFormat;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: io.sentry.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3842b {

    /* renamed from: i, reason: collision with root package name */
    public static final Bd.r f48988i = new Bd.r(4);

    /* renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f48989a;

    /* renamed from: b, reason: collision with root package name */
    public final AutoClosableReentrantLock f48990b;

    /* renamed from: c, reason: collision with root package name */
    public Double f48991c;

    /* renamed from: d, reason: collision with root package name */
    public Double f48992d;

    /* renamed from: e, reason: collision with root package name */
    public final String f48993e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f48994f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f48995g;

    /* renamed from: h, reason: collision with root package name */
    public final ILogger f48996h;

    public C3842b(ILogger iLogger) {
        this(new ConcurrentHashMap(), null, null, null, false, iLogger);
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00df  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static io.sentry.C3842b a(io.sentry.ILogger r18, java.lang.String r19, boolean r20) {
        /*
            Method dump skipped, instructions count: 236
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.C3842b.a(io.sentry.ILogger, java.lang.String, boolean):io.sentry.b");
    }

    public static String c(Double d7) {
        if (io.sentry.util.a.l(d7, false)) {
            return ((DecimalFormat) f48988i.get()).format(d7);
        }
        return null;
    }

    public final String b(String str) {
        return (String) this.f48989a.get(str);
    }

    public final void d(String str, String str2) {
        if (this.f48994f) {
            ConcurrentHashMap concurrentHashMap = this.f48989a;
            if (str2 == null) {
                concurrentHashMap.remove(str);
            } else {
                concurrentHashMap.put(str, str2);
            }
        }
    }

    public final void e(SentryId sentryId, SentryId sentryId2, SentryOptions sentryOptions, TracesSamplingDecision tracesSamplingDecision, String str, io.sentry.protocol.y yVar) {
        d("sentry-trace_id", sentryId.toString());
        d("sentry-public_key", sentryOptions.retrieveParsedDsn().f47767b);
        d("sentry-release", sentryOptions.getRelease());
        d("sentry-environment", sentryOptions.getEnvironment());
        if (yVar == null || io.sentry.protocol.y.URL.equals(yVar)) {
            str = null;
        }
        d("sentry-transaction", str);
        if (sentryId2 != null && !SentryId.EMPTY_ID.equals(sentryId2)) {
            d("sentry-replay_id", sentryId2.toString());
        }
        d("sentry-org_id", sentryOptions.getEffectiveOrgId());
        Double d7 = tracesSamplingDecision == null ? null : tracesSamplingDecision.f48013b;
        if (this.f48994f) {
            this.f48991c = d7;
        }
        Boolean bool = tracesSamplingDecision == null ? null : tracesSamplingDecision.f48012a;
        Charset charset = io.sentry.util.p.f49623a;
        d("sentry-sampled", bool == null ? null : bool.toString());
        Double d8 = tracesSamplingDecision != null ? tracesSamplingDecision.f48014c : null;
        if (this.f48994f) {
            this.f48992d = d8;
        }
    }

    public final TraceContext f() {
        String b7 = b("sentry-trace_id");
        String b8 = b("sentry-replay_id");
        String b10 = b("sentry-public_key");
        if (b7 == null || b10 == null) {
            return null;
        }
        TraceContext traceContext = new TraceContext(new SentryId(b7), b10, b("sentry-release"), b("sentry-environment"), b("sentry-user_id"), b("sentry-transaction"), c(this.f48991c), b("sentry-sampled"), b8 != null ? new SentryId(b8) : null, c(this.f48992d));
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        AutoClosableReentrantLock autoClosableReentrantLock = this.f48990b;
        autoClosableReentrantLock.a();
        try {
            for (Map.Entry entry : this.f48989a.entrySet()) {
                String str = (String) entry.getKey();
                String str2 = (String) entry.getValue();
                if (!AbstractC3800a.f48067a.contains(str) && str2 != null) {
                    concurrentHashMap.put(str.replaceFirst("sentry-", ""), str2);
                }
            }
            autoClosableReentrantLock.close();
            traceContext.f48010k = concurrentHashMap;
            return traceContext;
        } finally {
        }
    }

    public C3842b(ConcurrentHashMap concurrentHashMap, Double d7, Double d8, String str, boolean z5, ILogger iLogger) {
        this.f48990b = new AutoClosableReentrantLock();
        this.f48989a = concurrentHashMap;
        this.f48991c = d7;
        this.f48992d = d8;
        this.f48996h = iLogger;
        this.f48993e = str;
        this.f48994f = true;
        this.f48995g = z5;
    }
}
