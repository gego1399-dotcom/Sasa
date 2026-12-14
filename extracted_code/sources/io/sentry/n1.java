package io.sentry;

import io.sentry.protocol.SentryId;
import java.util.HashMap;

/* loaded from: classes4.dex */
public final class n1 implements E {
    @Override // io.sentry.E
    public final Object deserialize(ObjectReader objectReader, ILogger iLogger) {
        String l02;
        objectReader.D();
        SentryId sentryId = null;
        Double d7 = null;
        String str = null;
        HashMap hashMap = null;
        String str2 = null;
        Double d8 = null;
        HashMap hashMap2 = null;
        SpanId spanId = null;
        String str3 = null;
        while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
            l02 = objectReader.l0();
            l02.getClass();
            switch (l02) {
                case "span_id":
                    spanId = (SpanId) objectReader.C0(iLogger, new C3898z0(8));
                    break;
                case "name":
                    str2 = objectReader.q1();
                    break;
                case "type":
                    str = objectReader.q1();
                    break;
                case "unit":
                    str3 = objectReader.q1();
                    break;
                case "timestamp":
                    d7 = objectReader.k0();
                    break;
                case "value":
                    d8 = objectReader.k0();
                    break;
                case "attributes":
                    hashMap2 = objectReader.t1(iLogger, new C3862h1(0));
                    break;
                case "trace_id":
                    sentryId = (SentryId) objectReader.C0(iLogger, new SentryId.Deserializer());
                    break;
                default:
                    if (hashMap == null) {
                        hashMap = new HashMap();
                    }
                    objectReader.P(iLogger, hashMap, l02);
                    break;
            }
        }
        objectReader.F();
        if (sentryId == null) {
            IllegalStateException illegalStateException = new IllegalStateException("Missing required field \"trace_id\"");
            iLogger.j(SentryLevel.ERROR, "Missing required field \"trace_id\"", illegalStateException);
            throw illegalStateException;
        }
        if (d7 == null) {
            IllegalStateException illegalStateException2 = new IllegalStateException("Missing required field \"timestamp\"");
            iLogger.j(SentryLevel.ERROR, "Missing required field \"timestamp\"", illegalStateException2);
            throw illegalStateException2;
        }
        if (str == null) {
            IllegalStateException illegalStateException3 = new IllegalStateException("Missing required field \"type\"");
            iLogger.j(SentryLevel.ERROR, "Missing required field \"type\"", illegalStateException3);
            throw illegalStateException3;
        }
        if (str2 == null) {
            IllegalStateException illegalStateException4 = new IllegalStateException("Missing required field \"name\"");
            iLogger.j(SentryLevel.ERROR, "Missing required field \"name\"", illegalStateException4);
            throw illegalStateException4;
        }
        if (d8 == null) {
            IllegalStateException illegalStateException5 = new IllegalStateException("Missing required field \"value\"");
            iLogger.j(SentryLevel.ERROR, "Missing required field \"value\"", illegalStateException5);
            throw illegalStateException5;
        }
        SentryMetricsEvent sentryMetricsEvent = new SentryMetricsEvent();
        sentryMetricsEvent.f47969a = sentryId;
        sentryMetricsEvent.f47971c = d7;
        sentryMetricsEvent.f47972d = str2;
        sentryMetricsEvent.f47974f = str;
        sentryMetricsEvent.f47975g = d8;
        sentryMetricsEvent.f47976h = hashMap2;
        sentryMetricsEvent.f47970b = spanId;
        sentryMetricsEvent.f47973e = str3;
        sentryMetricsEvent.f47977i = hashMap;
        return sentryMetricsEvent;
    }
}
