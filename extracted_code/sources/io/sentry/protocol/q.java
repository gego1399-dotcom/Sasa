package io.sentry.protocol;

import Rh.C;
import io.sentry.B1;
import io.sentry.ILogger;
import io.sentry.ObjectWriter;
import io.sentry.P;
import io.sentry.SentryBaseEvent;
import io.sentry.SpanId;
import io.sentry.x1;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public final class q implements P {

    /* renamed from: a, reason: collision with root package name */
    public final Double f49406a;

    /* renamed from: b, reason: collision with root package name */
    public final Double f49407b;

    /* renamed from: c, reason: collision with root package name */
    public final SentryId f49408c;

    /* renamed from: d, reason: collision with root package name */
    public final SpanId f49409d;

    /* renamed from: e, reason: collision with root package name */
    public final SpanId f49410e;

    /* renamed from: f, reason: collision with root package name */
    public final String f49411f;

    /* renamed from: g, reason: collision with root package name */
    public final String f49412g;

    /* renamed from: h, reason: collision with root package name */
    public final B1 f49413h;

    /* renamed from: i, reason: collision with root package name */
    public final String f49414i;

    /* renamed from: j, reason: collision with root package name */
    public final Map f49415j;

    /* renamed from: k, reason: collision with root package name */
    public Map f49416k;

    /* renamed from: l, reason: collision with root package name */
    public final Map f49417l;
    public ConcurrentHashMap m;

    public q(x1 x1Var) {
        Map v10 = x1Var.v();
        this.f49412g = x1Var.getDescription();
        this.f49411f = x1Var.x();
        this.f49409d = x1Var.z();
        this.f49410e = x1Var.y();
        this.f49408c = x1Var.B();
        this.f49413h = x1Var.getStatus();
        this.f49414i = x1Var.r().f49712i;
        ConcurrentHashMap m = io.sentry.util.a.m(x1Var.A());
        this.f49415j = m == null ? new ConcurrentHashMap() : m;
        ConcurrentHashMap m6 = io.sentry.util.a.m(x1Var.w());
        this.f49417l = m6 == null ? new ConcurrentHashMap() : m6;
        this.f49407b = x1Var.s() == null ? null : Double.valueOf(x1Var.u().c(x1Var.s()) / 1.0E9d);
        this.f49406a = Double.valueOf(x1Var.u().d() / 1.0E9d);
        this.f49416k = v10;
        FeatureFlags featureFlags = x1Var.r().n.getFeatureFlags();
        if (featureFlags != null) {
            if (this.f49416k == null) {
                this.f49416k = new HashMap();
            }
            for (g gVar : featureFlags.a()) {
                this.f49416k.put("flag.evaluation." + gVar.a(), gVar.b());
            }
        }
    }

    @Override // io.sentry.P
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.D();
        objectWriter.q("start_timestamp").I(iLogger, Vb.c.s(this.f49406a.doubleValue()));
        Double d7 = this.f49407b;
        if (d7 != null) {
            objectWriter.q("timestamp").I(iLogger, Vb.c.s(d7.doubleValue()));
        }
        objectWriter.q("trace_id").I(iLogger, this.f49408c);
        objectWriter.q("span_id").I(iLogger, this.f49409d);
        SpanId spanId = this.f49410e;
        if (spanId != null) {
            objectWriter.q("parent_span_id").I(iLogger, spanId);
        }
        objectWriter.q("op").u(this.f49411f);
        String str = this.f49412g;
        if (str != null) {
            objectWriter.q("description").u(str);
        }
        B1 b12 = this.f49413h;
        if (b12 != null) {
            objectWriter.q("status").I(iLogger, b12);
        }
        String str2 = this.f49414i;
        if (str2 != null) {
            objectWriter.q("origin").I(iLogger, str2);
        }
        Map map = this.f49415j;
        if (!map.isEmpty()) {
            objectWriter.q(SentryBaseEvent.JsonKeys.TAGS).I(iLogger, map);
        }
        if (this.f49416k != null) {
            objectWriter.q("data").I(iLogger, this.f49416k);
        }
        Map map2 = this.f49417l;
        if (!map2.isEmpty()) {
            objectWriter.q("measurements").I(iLogger, map2);
        }
        ConcurrentHashMap concurrentHashMap = this.m;
        if (concurrentHashMap != null) {
            for (String str3 : concurrentHashMap.keySet()) {
                C.z(this.m, str3, objectWriter, str3, iLogger);
            }
        }
        objectWriter.F();
    }

    public q(Double d7, Double d8, SentryId sentryId, SpanId spanId, SpanId spanId2, String str, String str2, B1 b12, String str3, Map map, Map map2, Map map3) {
        this.f49406a = d7;
        this.f49407b = d8;
        this.f49408c = sentryId;
        this.f49409d = spanId;
        this.f49410e = spanId2;
        this.f49411f = str;
        this.f49412g = str2;
        this.f49413h = b12;
        this.f49414i = str3;
        this.f49415j = map;
        this.f49417l = map2;
        this.f49416k = map3;
    }
}
