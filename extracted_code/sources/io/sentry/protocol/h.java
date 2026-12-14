package io.sentry.protocol;

import io.sentry.E;
import io.sentry.ILogger;
import io.sentry.ObjectReader;
import io.sentry.SentryLevel;
import io.sentry.protocol.SentryId;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class h implements E {
    public static Feedback a(ObjectReader objectReader, ILogger iLogger) {
        String l02;
        objectReader.D();
        String str = null;
        String str2 = null;
        String str3 = null;
        SentryId sentryId = null;
        SentryId sentryId2 = null;
        String str4 = null;
        HashMap hashMap = null;
        while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
            l02 = objectReader.l0();
            l02.getClass();
            switch (l02) {
                case "associated_event_id":
                    sentryId = new SentryId.Deserializer().deserialize(objectReader, iLogger);
                    break;
                case "replay_id":
                    sentryId2 = new SentryId.Deserializer().deserialize(objectReader, iLogger);
                    break;
                case "url":
                    str4 = objectReader.q1();
                    break;
                case "name":
                    str3 = objectReader.q1();
                    break;
                case "contact_email":
                    str2 = objectReader.q1();
                    break;
                case "message":
                    str = objectReader.q1();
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
        if (str == null) {
            IllegalStateException illegalStateException = new IllegalStateException("Missing required field \"message\"");
            iLogger.j(SentryLevel.ERROR, "Missing required field \"message\"", illegalStateException);
            throw illegalStateException;
        }
        Feedback feedback = new Feedback(str);
        feedback.f49245b = str2;
        feedback.f49246c = str3;
        feedback.f49247d = sentryId;
        feedback.f49248e = sentryId2;
        feedback.f49249f = str4;
        feedback.f49250g = hashMap;
        return feedback;
    }

    @Override // io.sentry.E
    public final /* bridge */ /* synthetic */ Object deserialize(ObjectReader objectReader, ILogger iLogger) {
        return a(objectReader, iLogger);
    }
}
