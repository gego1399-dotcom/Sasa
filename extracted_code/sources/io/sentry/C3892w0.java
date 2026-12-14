package io.sentry;

import com.checkout.components.wallet.BuildConfig;
import io.sentry.protocol.DebugMeta;
import io.sentry.protocol.SdkVersion;
import io.sentry.protocol.SentryId;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: io.sentry.w0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3892w0 implements E {
    @Override // io.sentry.E
    public final Object deserialize(ObjectReader objectReader, ILogger iLogger) {
        String l02;
        objectReader.D();
        SentryId sentryId = SentryId.EMPTY_ID;
        ProfileChunk profileChunk = new ProfileChunk(sentryId, sentryId, null, new HashMap(), Double.valueOf(0.0d), BuildConfig.PLATFORM_TYPE, SentryOptions.empty());
        ConcurrentHashMap concurrentHashMap = null;
        while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
            l02 = objectReader.l0();
            l02.getClass();
            switch (l02) {
                case "debug_meta":
                    DebugMeta debugMeta = (DebugMeta) objectReader.C0(iLogger, new io.sentry.clientreport.a(7));
                    if (debugMeta == null) {
                        break;
                    } else {
                        profileChunk.f47870a = debugMeta;
                        break;
                    }
                case "measurements":
                    HashMap t12 = objectReader.t1(iLogger, new io.sentry.clientreport.a(1));
                    if (t12 == null) {
                        break;
                    } else {
                        profileChunk.f47874e.putAll(t12);
                        break;
                    }
                case "profile":
                    io.sentry.protocol.profiling.a aVar = (io.sentry.protocol.profiling.a) objectReader.C0(iLogger, new io.sentry.clientreport.e(2));
                    if (aVar == null) {
                        break;
                    } else {
                        profileChunk.n = aVar;
                        break;
                    }
                case "environment":
                    String q12 = objectReader.q1();
                    if (q12 == null) {
                        break;
                    } else {
                        profileChunk.f47877h = q12;
                        break;
                    }
                case "timestamp":
                    Double k02 = objectReader.k0();
                    if (k02 == null) {
                        break;
                    } else {
                        profileChunk.f47879j = k02.doubleValue();
                        break;
                    }
                case "profiler_id":
                    SentryId sentryId2 = (SentryId) objectReader.C0(iLogger, new SentryId.Deserializer());
                    if (sentryId2 == null) {
                        break;
                    } else {
                        profileChunk.f47871b = sentryId2;
                        break;
                    }
                case "version":
                    String q13 = objectReader.q1();
                    if (q13 == null) {
                        break;
                    } else {
                        profileChunk.f47878i = q13;
                        break;
                    }
                case "content_type":
                    String q14 = objectReader.q1();
                    if (q14 == null) {
                        break;
                    } else {
                        profileChunk.f47880k = q14;
                        break;
                    }
                case "release":
                    String q15 = objectReader.q1();
                    if (q15 == null) {
                        break;
                    } else {
                        profileChunk.f47876g = q15;
                        break;
                    }
                case "client_sdk":
                    SdkVersion sdkVersion = (SdkVersion) objectReader.C0(iLogger, new SdkVersion.Deserializer());
                    if (sdkVersion == null) {
                        break;
                    } else {
                        profileChunk.f47873d = sdkVersion;
                        break;
                    }
                case "platform":
                    String q16 = objectReader.q1();
                    if (q16 == null) {
                        break;
                    } else {
                        profileChunk.f47875f = q16;
                        break;
                    }
                case "sampled_profile":
                    String q17 = objectReader.q1();
                    if (q17 == null) {
                        break;
                    } else {
                        profileChunk.m = q17;
                        break;
                    }
                case "chunk_id":
                    SentryId sentryId3 = (SentryId) objectReader.C0(iLogger, new SentryId.Deserializer());
                    if (sentryId3 == null) {
                        break;
                    } else {
                        profileChunk.f47872c = sentryId3;
                        break;
                    }
                default:
                    if (concurrentHashMap == null) {
                        concurrentHashMap = new ConcurrentHashMap();
                    }
                    objectReader.P(iLogger, concurrentHashMap, l02);
                    break;
            }
        }
        profileChunk.f47882o = concurrentHashMap;
        objectReader.F();
        return profileChunk;
    }
}
