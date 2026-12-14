package io.sentry;

import io.sentry.protocol.Contexts;
import io.sentry.protocol.SentryId;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes4.dex */
public final class x1 implements ISpan {

    /* renamed from: a, reason: collision with root package name */
    public final N0 f49679a;

    /* renamed from: b, reason: collision with root package name */
    public N0 f49680b;

    /* renamed from: c, reason: collision with root package name */
    public final z1 f49681c;

    /* renamed from: d, reason: collision with root package name */
    public final v1 f49682d;

    /* renamed from: e, reason: collision with root package name */
    public final IScopes f49683e;

    /* renamed from: h, reason: collision with root package name */
    public final A6.c f49686h;

    /* renamed from: i, reason: collision with root package name */
    public A1 f49687i;

    /* renamed from: f, reason: collision with root package name */
    public boolean f49684f = false;

    /* renamed from: g, reason: collision with root package name */
    public final AtomicBoolean f49685g = new AtomicBoolean(false);

    /* renamed from: j, reason: collision with root package name */
    public final ConcurrentHashMap f49688j = new ConcurrentHashMap();

    /* renamed from: k, reason: collision with root package name */
    public final ConcurrentHashMap f49689k = new ConcurrentHashMap();

    public x1(v1 v1Var, D0 d02, z1 z1Var, A6.c cVar, Va.j jVar) {
        new Contexts();
        this.f49681c = z1Var;
        z1Var.f49712i = (String) cVar.f657d;
        io.sentry.util.a.p(v1Var, "transaction is required");
        this.f49682d = v1Var;
        io.sentry.util.a.p(d02, "Scopes are required");
        this.f49683e = d02;
        this.f49686h = cVar;
        this.f49687i = jVar;
        N0 n02 = (N0) cVar.f655b;
        if (n02 != null) {
            this.f49679a = n02;
        } else {
            this.f49679a = d02.getOptions().getDateProvider().a();
        }
    }

    public final Map A() {
        return this.f49681c.f49711h;
    }

    public final SentryId B() {
        return this.f49681c.f49704a;
    }

    public final Boolean C() {
        TracesSamplingDecision tracesSamplingDecision = this.f49681c.f49707d;
        if (tracesSamplingDecision == null) {
            return null;
        }
        return tracesSamplingDecision.f48012a;
    }

    @Override // io.sentry.ISpan
    public final SentryTraceHeader a() {
        z1 z1Var = this.f49681c;
        SentryId sentryId = z1Var.f49704a;
        SpanId spanId = z1Var.f49705b;
        TracesSamplingDecision tracesSamplingDecision = z1Var.f49707d;
        return new SentryTraceHeader(sentryId, spanId, tracesSamplingDecision == null ? null : tracesSamplingDecision.f48012a);
    }

    @Override // io.sentry.ISpan
    public final void addFeatureFlag(String str, Boolean bool) {
        this.f49681c.n.y(str, bool);
    }

    @Override // io.sentry.ISpan
    public final ISpan b(String str, N0 n02, Instrumenter instrumenter) {
        return h("activity.load", str, n02, instrumenter, new A6.c(6));
    }

    @Override // io.sentry.ISpan
    public final boolean c() {
        return this.f49684f;
    }

    @Override // io.sentry.ISpan
    public final void f(String str) {
        this.f49681c.f49709f = str;
    }

    @Override // io.sentry.ISpan
    public final void finish() {
        l(this.f49681c.f49710g);
    }

    @Override // io.sentry.ISpan
    public final String getDescription() {
        return this.f49681c.f49709f;
    }

    @Override // io.sentry.ISpan
    public final B1 getStatus() {
        return this.f49681c.f49710g;
    }

    @Override // io.sentry.ISpan
    public final ISpan h(String str, String str2, N0 n02, Instrumenter instrumenter, A6.c cVar) {
        boolean z5 = this.f49684f;
        C3874n0 c3874n0 = C3874n0.f49199a;
        if (!z5) {
            SpanId spanId = this.f49681c.f49705b;
            v1 v1Var = this.f49682d;
            x1 x1Var = v1Var.f49639b;
            z1 z1Var = x1Var.f49681c;
            z1 z1Var2 = new z1(z1Var.f49704a, new SpanId(), spanId, str, null, z1Var.f49707d, null, "manual");
            z1Var2.f49709f = str2;
            z1Var2.f49715l = instrumenter;
            cVar.f655b = n02;
            CopyOnWriteArrayList copyOnWriteArrayList = v1Var.f49640c;
            D0 d02 = v1Var.f49641d;
            if (!x1Var.f49684f && v1Var.f49650o.equals(instrumenter)) {
                if (!io.sentry.util.o.b((String) cVar.f657d, d02.getOptions().getIgnoredSpanOrigins())) {
                    String str3 = z1Var2.f49708e;
                    String str4 = z1Var2.f49709f;
                    if (copyOnWriteArrayList.size() >= d02.getOptions().getMaxSpans()) {
                        d02.getOptions().getLogger().n(SentryLevel.WARNING, "Span operation: %s, description: %s dropped due to limit reached. Returning NoOpSpan.", str3, str4);
                        return c3874n0;
                    }
                    io.sentry.util.a.p(z1Var2.f49706c, "parentSpanId is required");
                    io.sentry.util.a.p(str3, "operation is required");
                    v1Var.w();
                    x1 x1Var2 = new x1(v1Var, v1Var.f49641d, z1Var2, cVar, new Va.j(22, v1Var));
                    v1Var.E(x1Var2);
                    copyOnWriteArrayList.add(x1Var2);
                    CompositePerformanceCollector compositePerformanceCollector = v1Var.f49652q;
                    if (compositePerformanceCollector != null) {
                        compositePerformanceCollector.c(x1Var2);
                    }
                    return x1Var2;
                }
            }
        }
        return c3874n0;
    }

    @Override // io.sentry.ISpan
    public final void i(String str, Number number) {
        if (this.f49684f) {
            this.f49683e.getOptions().getLogger().n(SentryLevel.DEBUG, "The span is already finished. Measurement %s cannot be set", str);
            return;
        }
        this.f49689k.put(str, new io.sentry.protocol.j(null, number));
        v1 v1Var = this.f49682d;
        x1 x1Var = v1Var.f49639b;
        if (x1Var == this || x1Var.f49689k.containsKey(str)) {
            return;
        }
        v1Var.i(str, number);
    }

    @Override // io.sentry.ISpan
    public final boolean isNoOp() {
        return false;
    }

    @Override // io.sentry.ISpan
    public final void k(String str, Object obj) {
        ConcurrentHashMap concurrentHashMap = this.f49688j;
        if (obj == null) {
            concurrentHashMap.remove(str);
        } else {
            concurrentHashMap.put(str, obj);
        }
    }

    @Override // io.sentry.ISpan
    public final void l(B1 b12) {
        t(b12, this.f49683e.getOptions().getDateProvider().a());
    }

    @Override // io.sentry.ISpan
    public final BaggageHeader m() {
        return this.f49682d.m();
    }

    @Override // io.sentry.ISpan
    public final void q(String str, Long l10, U u) {
        if (this.f49684f) {
            this.f49683e.getOptions().getLogger().n(SentryLevel.DEBUG, "The span is already finished. Measurement %s cannot be set", str);
            return;
        }
        this.f49689k.put(str, new io.sentry.protocol.j(u.apiName(), l10));
        v1 v1Var = this.f49682d;
        x1 x1Var = v1Var.f49639b;
        if (x1Var == this || x1Var.f49689k.containsKey(str)) {
            return;
        }
        v1Var.q(str, l10, u);
    }

    @Override // io.sentry.ISpan
    public final z1 r() {
        return this.f49681c;
    }

    @Override // io.sentry.ISpan
    public final N0 s() {
        return this.f49680b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.sentry.ISpan
    public final void t(B1 b12, N0 n02) {
        N0 n03;
        N0 n04;
        if (this.f49684f || !this.f49685g.compareAndSet(false, true)) {
            return;
        }
        z1 z1Var = this.f49681c;
        z1Var.f49710g = b12;
        SpanId spanId = z1Var.f49705b;
        if (n02 == null) {
            n02 = this.f49683e.getOptions().getDateProvider().a();
        }
        this.f49680b = n02;
        A6.c cVar = this.f49686h;
        cVar.getClass();
        if (cVar.f654a) {
            v1 v1Var = this.f49682d;
            x1 x1Var = v1Var.f49639b;
            CopyOnWriteArrayList<x1> copyOnWriteArrayList = v1Var.f49640c;
            if (!x1Var.f49681c.f49705b.equals(spanId)) {
                ArrayList arrayList = new ArrayList();
                Iterator it = copyOnWriteArrayList.iterator();
                while (it.hasNext()) {
                    x1 x1Var2 = (x1) it.next();
                    SpanId spanId2 = x1Var2.f49681c.f49706c;
                    if (spanId2 != null && spanId2.equals(spanId)) {
                        arrayList.add(x1Var2);
                    }
                }
                copyOnWriteArrayList = arrayList;
            }
            N0 n05 = null;
            N0 n06 = null;
            for (x1 x1Var3 : copyOnWriteArrayList) {
                if (n05 == null || x1Var3.f49679a.b(n05) < 0) {
                    n05 = x1Var3.f49679a;
                }
                if (n06 == null || ((n04 = x1Var3.f49680b) != null && n04.b(n06) > 0)) {
                    n06 = x1Var3.f49680b;
                }
            }
            if (cVar.f654a && n06 != null && (((n03 = this.f49680b) == null || n03.b(n06) > 0) && this.f49680b != null)) {
                this.f49680b = n06;
            }
        }
        A1 a12 = this.f49687i;
        if (a12 != null) {
            a12.e(this);
        }
        this.f49684f = true;
    }

    @Override // io.sentry.ISpan
    public final N0 u() {
        return this.f49679a;
    }

    public final Map v() {
        return this.f49688j;
    }

    public final Map w() {
        return this.f49689k;
    }

    public final String x() {
        return this.f49681c.f49708e;
    }

    public final SpanId y() {
        return this.f49681c.f49706c;
    }

    public final SpanId z() {
        return this.f49681c.f49705b;
    }

    public x1(TransactionContext transactionContext, v1 v1Var, D0 d02, TransactionOptions transactionOptions) {
        new Contexts();
        io.sentry.util.a.p(transactionContext, "context is required");
        this.f49681c = transactionContext;
        transactionContext.f49712i = (String) transactionOptions.f657d;
        this.f49682d = v1Var;
        this.f49683e = d02;
        this.f49687i = null;
        N0 n02 = (N0) transactionOptions.f655b;
        if (n02 != null) {
            this.f49679a = n02;
        } else {
            this.f49679a = d02.getOptions().getDateProvider().a();
        }
        this.f49686h = transactionOptions;
    }
}
