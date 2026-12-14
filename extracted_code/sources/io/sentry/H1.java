package io.sentry;

import io.sentry.protocol.SentryId;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class H1 implements E {
    @Override // io.sentry.E
    public final Object deserialize(ObjectReader objectReader, ILogger iLogger) {
        String l02;
        objectReader.D();
        SentryId sentryId = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        HashMap hashMap = null;
        while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
            l02 = objectReader.l0();
            l02.getClass();
            switch (l02) {
                case "comments":
                    str3 = objectReader.q1();
                    break;
                case "name":
                    str = objectReader.q1();
                    break;
                case "email":
                    str2 = objectReader.q1();
                    break;
                case "event_id":
                    sentryId = new SentryId.Deserializer().deserialize(objectReader, iLogger);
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
        if (sentryId != null) {
            UserFeedback userFeedback = new UserFeedback(sentryId, str, str2, str3);
            userFeedback.f48041e = hashMap;
            return userFeedback;
        }
        IllegalStateException illegalStateException = new IllegalStateException("Missing required field \"event_id\"");
        iLogger.j(SentryLevel.ERROR, "Missing required field \"event_id\"", illegalStateException);
        throw illegalStateException;
    }
}
