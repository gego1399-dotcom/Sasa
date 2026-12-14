package io.sentry.protocol;

import A.B;
import io.sentry.B1;
import io.sentry.C3898z0;
import io.sentry.E;
import io.sentry.ILogger;
import io.sentry.ObjectReader;
import io.sentry.SentryLevel;
import io.sentry.SpanId;
import io.sentry.protocol.SentryId;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public final class p implements E {
    public static IllegalStateException a(String str, ILogger iLogger) {
        String m = B.m("Missing required field \"", str, "\"");
        IllegalStateException illegalStateException = new IllegalStateException(m);
        iLogger.j(SentryLevel.ERROR, m, illegalStateException);
        return illegalStateException;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v8, types: [java.util.Map] */
    @Override // io.sentry.E
    public final Object deserialize(ObjectReader objectReader, ILogger iLogger) {
        String l02;
        HashMap hashMap;
        objectReader.D();
        ConcurrentHashMap concurrentHashMap = null;
        Double d7 = null;
        HashMap hashMap2 = null;
        SentryId sentryId = null;
        SpanId spanId = null;
        HashMap hashMap3 = null;
        String str = null;
        Double d8 = null;
        SpanId spanId2 = null;
        String str2 = null;
        B1 b12 = null;
        String str3 = null;
        Map map = null;
        while (true) {
            ConcurrentHashMap concurrentHashMap2 = concurrentHashMap;
            Double d10 = d7;
            HashMap hashMap4 = hashMap2;
            SentryId sentryId2 = sentryId;
            SpanId spanId3 = spanId;
            if (objectReader.peek() != io.sentry.vendor.gson.stream.b.NAME) {
                if (d10 == null) {
                    throw a("start_timestamp", iLogger);
                }
                if (sentryId2 == null) {
                    throw a("trace_id", iLogger);
                }
                if (spanId3 == null) {
                    throw a("span_id", iLogger);
                }
                if (str == null) {
                    throw a("op", iLogger);
                }
                HashMap hashMap5 = hashMap4 == null ? new HashMap() : hashMap4;
                if (hashMap3 == null) {
                    hashMap3 = new HashMap();
                }
                q qVar = new q(d10, d8, sentryId2, spanId3, spanId2, str, str2, b12, str3, hashMap5, hashMap3, map);
                qVar.m = concurrentHashMap2;
                objectReader.F();
                return qVar;
            }
            l02 = objectReader.l0();
            l02.getClass();
            switch (l02) {
                case "span_id":
                    spanId = new SpanId(objectReader.W0());
                    concurrentHashMap = concurrentHashMap2;
                    d7 = d10;
                    hashMap2 = hashMap4;
                    sentryId = sentryId2;
                    break;
                case "parent_span_id":
                    spanId2 = (SpanId) objectReader.C0(iLogger, new C3898z0(8));
                    concurrentHashMap = concurrentHashMap2;
                    d7 = d10;
                    hashMap = hashMap4;
                    sentryId = sentryId2;
                    hashMap2 = hashMap;
                    spanId = spanId3;
                    break;
                case "description":
                    str2 = objectReader.q1();
                    concurrentHashMap = concurrentHashMap2;
                    d7 = d10;
                    hashMap = hashMap4;
                    sentryId = sentryId2;
                    hashMap2 = hashMap;
                    spanId = spanId3;
                    break;
                case "start_timestamp":
                    try {
                        d7 = objectReader.k0();
                    } catch (NumberFormatException unused) {
                        d7 = objectReader.q0(iLogger) != null ? Double.valueOf(r2.getTime() / 1000.0d) : null;
                    }
                    concurrentHashMap = concurrentHashMap2;
                    hashMap = hashMap4;
                    sentryId = sentryId2;
                    hashMap2 = hashMap;
                    spanId = spanId3;
                    break;
                case "origin":
                    str3 = objectReader.q1();
                    concurrentHashMap = concurrentHashMap2;
                    d7 = d10;
                    hashMap = hashMap4;
                    sentryId = sentryId2;
                    hashMap2 = hashMap;
                    spanId = spanId3;
                    break;
                case "status":
                    b12 = (B1) objectReader.C0(iLogger, new C3898z0(9));
                    concurrentHashMap = concurrentHashMap2;
                    d7 = d10;
                    hashMap = hashMap4;
                    sentryId = sentryId2;
                    hashMap2 = hashMap;
                    spanId = spanId3;
                    break;
                case "measurements":
                    hashMap3 = objectReader.t1(iLogger, new io.sentry.clientreport.a(12));
                    concurrentHashMap = concurrentHashMap2;
                    d7 = d10;
                    hashMap = hashMap4;
                    sentryId = sentryId2;
                    hashMap2 = hashMap;
                    spanId = spanId3;
                    break;
                case "op":
                    str = objectReader.q1();
                    concurrentHashMap = concurrentHashMap2;
                    d7 = d10;
                    hashMap = hashMap4;
                    sentryId = sentryId2;
                    hashMap2 = hashMap;
                    spanId = spanId3;
                    break;
                case "data":
                    map = (Map) objectReader.W1();
                    concurrentHashMap = concurrentHashMap2;
                    d7 = d10;
                    hashMap = hashMap4;
                    sentryId = sentryId2;
                    hashMap2 = hashMap;
                    spanId = spanId3;
                    break;
                case "tags":
                    concurrentHashMap = concurrentHashMap2;
                    d7 = d10;
                    hashMap = (Map) objectReader.W1();
                    sentryId = sentryId2;
                    hashMap2 = hashMap;
                    spanId = spanId3;
                    break;
                case "timestamp":
                    try {
                        d8 = objectReader.k0();
                    } catch (NumberFormatException unused2) {
                        d8 = objectReader.q0(iLogger) != null ? Double.valueOf(r2.getTime() / 1000.0d) : null;
                    }
                    concurrentHashMap = concurrentHashMap2;
                    d7 = d10;
                    hashMap = hashMap4;
                    sentryId = sentryId2;
                    hashMap2 = hashMap;
                    spanId = spanId3;
                    break;
                case "trace_id":
                    sentryId = new SentryId.Deserializer().deserialize(objectReader, iLogger);
                    concurrentHashMap = concurrentHashMap2;
                    d7 = d10;
                    hashMap2 = hashMap4;
                    spanId = spanId3;
                    break;
                default:
                    concurrentHashMap = concurrentHashMap2 == null ? new ConcurrentHashMap() : concurrentHashMap2;
                    objectReader.P(iLogger, concurrentHashMap, l02);
                    d7 = d10;
                    hashMap = hashMap4;
                    sentryId = sentryId2;
                    hashMap2 = hashMap;
                    spanId = spanId3;
                    break;
            }
        }
    }
}
