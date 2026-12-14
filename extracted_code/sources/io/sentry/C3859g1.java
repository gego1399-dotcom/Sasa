package io.sentry;

import io.sentry.protocol.SentryId;
import java.util.HashMap;

/* renamed from: io.sentry.g1, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3859g1 implements E {
    @Override // io.sentry.E
    public final Object deserialize(ObjectReader objectReader, ILogger iLogger) {
        String l02;
        objectReader.D();
        SentryId sentryId = null;
        Double d7 = null;
        String str = null;
        HashMap hashMap = null;
        k1 k1Var = null;
        HashMap hashMap2 = null;
        Integer num = null;
        SpanId spanId = null;
        while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
            l02 = objectReader.l0();
            l02.getClass();
            switch (l02) {
                case "span_id":
                    spanId = (SpanId) objectReader.C0(iLogger, new C3898z0(8));
                    break;
                case "severity_number":
                    num = objectReader.c1();
                    break;
                case "body":
                    str = objectReader.q1();
                    break;
                case "timestamp":
                    d7 = objectReader.k0();
                    break;
                case "level":
                    k1Var = (k1) objectReader.C0(iLogger, new C3862h1(1));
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
            IllegalStateException illegalStateException3 = new IllegalStateException("Missing required field \"body\"");
            iLogger.j(SentryLevel.ERROR, "Missing required field \"body\"", illegalStateException3);
            throw illegalStateException3;
        }
        if (k1Var == null) {
            IllegalStateException illegalStateException4 = new IllegalStateException("Missing required field \"level\"");
            iLogger.j(SentryLevel.ERROR, "Missing required field \"level\"", illegalStateException4);
            throw illegalStateException4;
        }
        SentryLogEvent sentryLogEvent = new SentryLogEvent();
        sentryLogEvent.f47961a = sentryId;
        sentryLogEvent.f47963c = d7;
        sentryLogEvent.f47964d = str;
        sentryLogEvent.f47965e = k1Var;
        sentryLogEvent.f47967g = hashMap2;
        sentryLogEvent.f47966f = num;
        sentryLogEvent.f47962b = spanId;
        sentryLogEvent.f47968h = hashMap;
        return sentryLogEvent;
    }
}
