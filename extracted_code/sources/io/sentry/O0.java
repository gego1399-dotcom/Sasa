package io.sentry;

import io.sentry.protocol.SdkVersion;
import io.sentry.protocol.SentryId;
import java.util.Date;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class O0 implements E {
    @Override // io.sentry.E
    public final Object deserialize(ObjectReader objectReader, ILogger iLogger) {
        String l02;
        objectReader.D();
        SentryId sentryId = null;
        SdkVersion sdkVersion = null;
        TraceContext traceContext = null;
        Date date = null;
        HashMap hashMap = null;
        while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
            l02 = objectReader.l0();
            l02.getClass();
            switch (l02) {
                case "sdk":
                    sdkVersion = (SdkVersion) objectReader.C0(iLogger, new SdkVersion.Deserializer());
                    break;
                case "trace":
                    traceContext = (TraceContext) objectReader.C0(iLogger, new E1());
                    break;
                case "event_id":
                    sentryId = (SentryId) objectReader.C0(iLogger, new SentryId.Deserializer());
                    break;
                case "sent_at":
                    date = objectReader.q0(iLogger);
                    break;
                default:
                    if (hashMap == null) {
                        hashMap = new HashMap();
                    }
                    objectReader.P(iLogger, hashMap, l02);
                    break;
            }
        }
        P0 p02 = new P0(sentryId, sdkVersion, traceContext);
        p02.f47868d = date;
        p02.f47869e = hashMap;
        objectReader.F();
        return p02;
    }
}
