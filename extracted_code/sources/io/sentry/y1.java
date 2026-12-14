package io.sentry;

import io.sentry.protocol.SentryId;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public final class y1 implements E {
    public static z1 a(ObjectReader objectReader, ILogger iLogger) {
        String l02;
        objectReader.D();
        SentryId sentryId = null;
        SpanId spanId = null;
        String str = null;
        ConcurrentHashMap concurrentHashMap = null;
        SpanId spanId2 = null;
        String str2 = null;
        B1 b12 = null;
        String str3 = null;
        ConcurrentHashMap concurrentHashMap2 = null;
        Map map = null;
        while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
            l02 = objectReader.l0();
            l02.getClass();
            switch (l02) {
                case "span_id":
                    spanId = new SpanId(objectReader.W0());
                    break;
                case "parent_span_id":
                    spanId2 = (SpanId) objectReader.C0(iLogger, new C3898z0(8));
                    break;
                case "description":
                    str2 = objectReader.W0();
                    break;
                case "origin":
                    str3 = objectReader.W0();
                    break;
                case "status":
                    b12 = (B1) objectReader.C0(iLogger, new C3898z0(9));
                    break;
                case "op":
                    str = objectReader.W0();
                    break;
                case "data":
                    map = (Map) objectReader.W1();
                    break;
                case "tags":
                    concurrentHashMap2 = io.sentry.util.a.m((Map) objectReader.W1());
                    break;
                case "trace_id":
                    sentryId = new SentryId.Deserializer().deserialize(objectReader, iLogger);
                    break;
                default:
                    if (concurrentHashMap == null) {
                        concurrentHashMap = new ConcurrentHashMap();
                    }
                    objectReader.P(iLogger, concurrentHashMap, l02);
                    break;
            }
        }
        if (sentryId == null) {
            IllegalStateException illegalStateException = new IllegalStateException("Missing required field \"trace_id\"");
            iLogger.j(SentryLevel.ERROR, "Missing required field \"trace_id\"", illegalStateException);
            throw illegalStateException;
        }
        if (spanId == null) {
            IllegalStateException illegalStateException2 = new IllegalStateException("Missing required field \"span_id\"");
            iLogger.j(SentryLevel.ERROR, "Missing required field \"span_id\"", illegalStateException2);
            throw illegalStateException2;
        }
        if (str == null) {
            str = "";
        }
        z1 z1Var = new z1(sentryId, spanId, str, spanId2);
        z1Var.f49709f = str2;
        z1Var.f49710g = b12;
        z1Var.f49712i = str3;
        if (concurrentHashMap2 != null) {
            z1Var.f49711h = concurrentHashMap2;
        }
        if (map != null) {
            z1Var.f49713j = map;
        }
        z1Var.f49714k = concurrentHashMap;
        objectReader.F();
        return z1Var;
    }

    @Override // io.sentry.E
    public final /* bridge */ /* synthetic */ Object deserialize(ObjectReader objectReader, ILogger iLogger) {
        return a(objectReader, iLogger);
    }
}
