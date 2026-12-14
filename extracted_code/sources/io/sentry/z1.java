package io.sentry;

import io.sentry.SentryBaseEvent;
import io.sentry.protocol.SentryId;
import io.sentry.util.thread.IThreadChecker;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public class z1 implements P {

    /* renamed from: a, reason: collision with root package name */
    public final SentryId f49704a;

    /* renamed from: b, reason: collision with root package name */
    public final SpanId f49705b;

    /* renamed from: c, reason: collision with root package name */
    public final SpanId f49706c;

    /* renamed from: d, reason: collision with root package name */
    public transient TracesSamplingDecision f49707d;

    /* renamed from: e, reason: collision with root package name */
    public String f49708e;

    /* renamed from: f, reason: collision with root package name */
    public String f49709f;

    /* renamed from: g, reason: collision with root package name */
    public B1 f49710g;

    /* renamed from: h, reason: collision with root package name */
    public ConcurrentHashMap f49711h;

    /* renamed from: i, reason: collision with root package name */
    public String f49712i;

    /* renamed from: j, reason: collision with root package name */
    public Map f49713j;

    /* renamed from: k, reason: collision with root package name */
    public ConcurrentHashMap f49714k;

    /* renamed from: l, reason: collision with root package name */
    public Instrumenter f49715l;
    public C3842b m;
    public final Rh.J n;

    /* renamed from: o, reason: collision with root package name */
    public final SentryId f49716o;

    public z1(SentryId sentryId, SpanId spanId, String str, SpanId spanId2) {
        this(sentryId, spanId, spanId2, str, null, null, null, "manual");
    }

    public final void a(TracesSamplingDecision tracesSamplingDecision) {
        this.f49707d = tracesSamplingDecision;
        C3842b c3842b = this.m;
        if (c3842b == null || tracesSamplingDecision == null) {
            return;
        }
        Boolean bool = tracesSamplingDecision.f48012a;
        Charset charset = io.sentry.util.p.f49623a;
        c3842b.d("sentry-sampled", bool == null ? null : bool.toString());
        Double d7 = tracesSamplingDecision.f48014c;
        if (d7 != null && c3842b.f48994f) {
            c3842b.f48992d = d7;
        }
        Double d8 = tracesSamplingDecision.f48013b;
        if (d8 != null) {
            c3842b.f48991c = d8;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z1)) {
            return false;
        }
        z1 z1Var = (z1) obj;
        return this.f49704a.equals(z1Var.f49704a) && this.f49705b.equals(z1Var.f49705b) && io.sentry.util.a.g(this.f49706c, z1Var.f49706c) && this.f49708e.equals(z1Var.f49708e) && io.sentry.util.a.g(this.f49709f, z1Var.f49709f) && this.f49710g == z1Var.f49710g;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f49704a, this.f49705b, this.f49706c, this.f49708e, this.f49709f, this.f49710g});
    }

    @Override // io.sentry.P
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.D();
        objectWriter.q("trace_id");
        this.f49704a.serialize(objectWriter, iLogger);
        objectWriter.q("span_id");
        this.f49705b.serialize(objectWriter, iLogger);
        SpanId spanId = this.f49706c;
        if (spanId != null) {
            objectWriter.q("parent_span_id");
            spanId.serialize(objectWriter, iLogger);
        }
        objectWriter.q("op").u(this.f49708e);
        if (this.f49709f != null) {
            objectWriter.q("description").u(this.f49709f);
        }
        if (this.f49710g != null) {
            objectWriter.q("status").I(iLogger, this.f49710g);
        }
        if (this.f49712i != null) {
            objectWriter.q("origin").I(iLogger, this.f49712i);
        }
        if (!this.f49711h.isEmpty()) {
            objectWriter.q(SentryBaseEvent.JsonKeys.TAGS).I(iLogger, this.f49711h);
        }
        if (!this.f49713j.isEmpty()) {
            objectWriter.q("data").I(iLogger, this.f49713j);
        }
        ConcurrentHashMap concurrentHashMap = this.f49714k;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                objectWriter.q(str).I(iLogger, this.f49714k.get(str));
            }
        }
        objectWriter.F();
    }

    public z1(SentryId sentryId, SpanId spanId, SpanId spanId2, String str, String str2, TracesSamplingDecision tracesSamplingDecision, B1 b12, String str3) {
        this.f49711h = new ConcurrentHashMap();
        this.f49712i = "manual";
        this.f49713j = new ConcurrentHashMap();
        this.f49715l = Instrumenter.SENTRY;
        this.n = new Rh.J(20);
        this.f49716o = SentryId.EMPTY_ID;
        io.sentry.util.a.p(sentryId, "traceId is required");
        this.f49704a = sentryId;
        io.sentry.util.a.p(spanId, "spanId is required");
        this.f49705b = spanId;
        io.sentry.util.a.p(str, "operation is required");
        this.f49708e = str;
        this.f49706c = spanId2;
        this.f49709f = str2;
        this.f49710g = b12;
        this.f49712i = str3;
        a(tracesSamplingDecision);
        IThreadChecker threadChecker = ScopesAdapter.getInstance().getOptions().getThreadChecker();
        this.f49713j.put("thread.id", String.valueOf(threadChecker.c()));
        this.f49713j.put("thread.name", threadChecker.b());
    }

    public z1(z1 z1Var) {
        this.f49711h = new ConcurrentHashMap();
        this.f49712i = "manual";
        this.f49713j = new ConcurrentHashMap();
        this.f49715l = Instrumenter.SENTRY;
        this.n = new Rh.J(20);
        this.f49716o = SentryId.EMPTY_ID;
        this.f49704a = z1Var.f49704a;
        this.f49705b = z1Var.f49705b;
        this.f49706c = z1Var.f49706c;
        a(z1Var.f49707d);
        this.f49708e = z1Var.f49708e;
        this.f49709f = z1Var.f49709f;
        this.f49710g = z1Var.f49710g;
        ConcurrentHashMap m = io.sentry.util.a.m(z1Var.f49711h);
        if (m != null) {
            this.f49711h = m;
        }
        ConcurrentHashMap m6 = io.sentry.util.a.m(z1Var.f49714k);
        if (m6 != null) {
            this.f49714k = m6;
        }
        this.m = z1Var.m;
        ConcurrentHashMap m8 = io.sentry.util.a.m(z1Var.f49713j);
        if (m8 != null) {
            this.f49713j = m8;
        }
    }
}
