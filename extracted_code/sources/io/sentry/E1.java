package io.sentry;

import io.sentry.protocol.SentryId;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes4.dex */
public final class E1 implements E {
    public static IllegalStateException a(String str, ILogger iLogger) {
        String m = A.B.m("Missing required field \"", str, "\"");
        IllegalStateException illegalStateException = new IllegalStateException(m);
        iLogger.j(SentryLevel.ERROR, m, illegalStateException);
        return illegalStateException;
    }

    @Override // io.sentry.E
    public final Object deserialize(ObjectReader objectReader, ILogger iLogger) {
        String l02;
        objectReader.D();
        ConcurrentHashMap concurrentHashMap = null;
        SentryId sentryId = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        SentryId sentryId2 = null;
        String str8 = null;
        while (true) {
            SentryId sentryId3 = sentryId;
            if (objectReader.peek() != io.sentry.vendor.gson.stream.b.NAME) {
                if (sentryId3 == null) {
                    throw a("trace_id", iLogger);
                }
                if (str == null) {
                    throw a("public_key", iLogger);
                }
                TraceContext traceContext = new TraceContext(sentryId3, str, str2, str3, str4, str5, str6, str7, sentryId2, str8);
                traceContext.f48010k = concurrentHashMap;
                objectReader.F();
                return traceContext;
            }
            l02 = objectReader.l0();
            l02.getClass();
            switch (l02) {
                case "replay_id":
                    sentryId2 = new SentryId.Deserializer().deserialize(objectReader, iLogger);
                    break;
                case "user_id":
                    str4 = objectReader.q1();
                    break;
                case "environment":
                    str3 = objectReader.q1();
                    break;
                case "sample_rand":
                    str8 = objectReader.q1();
                    break;
                case "sample_rate":
                    str6 = objectReader.q1();
                    break;
                case "release":
                    str2 = objectReader.q1();
                    break;
                case "trace_id":
                    sentryId = new SentryId.Deserializer().deserialize(objectReader, iLogger);
                    continue;
                case "sampled":
                    str7 = objectReader.q1();
                    break;
                case "public_key":
                    str = objectReader.W0();
                    break;
                case "transaction":
                    str5 = objectReader.q1();
                    break;
                default:
                    if (concurrentHashMap == null) {
                        concurrentHashMap = new ConcurrentHashMap();
                    }
                    objectReader.P(iLogger, concurrentHashMap, l02);
                    break;
            }
            sentryId = sentryId3;
        }
    }
}
