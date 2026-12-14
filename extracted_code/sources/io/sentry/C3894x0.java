package io.sentry;

import io.sentry.protocol.SentryId;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: io.sentry.x0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3894x0 implements E {
    @Override // io.sentry.E
    public final Object deserialize(ObjectReader objectReader, ILogger iLogger) {
        objectReader.D();
        C3896y0 c3896y0 = new C3896y0(SentryId.EMPTY_ID);
        ConcurrentHashMap concurrentHashMap = null;
        while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
            String l02 = objectReader.l0();
            l02.getClass();
            if (l02.equals("profiler_id")) {
                SentryId sentryId = (SentryId) objectReader.C0(iLogger, new SentryId.Deserializer());
                if (sentryId != null) {
                    c3896y0.f49700a = sentryId;
                }
            } else {
                if (concurrentHashMap == null) {
                    concurrentHashMap = new ConcurrentHashMap();
                }
                objectReader.P(iLogger, concurrentHashMap, l02);
            }
        }
        c3896y0.f49701b = concurrentHashMap;
        objectReader.F();
        return c3896y0;
    }
}
