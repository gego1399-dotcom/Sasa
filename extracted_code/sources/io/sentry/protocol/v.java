package io.sentry.protocol;

import io.sentry.E;
import io.sentry.ILogger;
import io.sentry.ObjectReader;
import io.sentry.SentryBaseEvent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public final class v implements E {
    @Override // io.sentry.E
    public final Object deserialize(ObjectReader objectReader, ILogger iLogger) {
        String l02;
        objectReader.D();
        SentryTransaction sentryTransaction = new SentryTransaction(new ArrayList(), new HashMap(), new x(y.CUSTOM.apiName()));
        SentryBaseEvent.Deserializer deserializer = new SentryBaseEvent.Deserializer();
        ConcurrentHashMap concurrentHashMap = null;
        while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
            l02 = objectReader.l0();
            l02.getClass();
            switch (l02) {
                case "start_timestamp":
                    try {
                        Double k02 = objectReader.k0();
                        if (k02 == null) {
                            break;
                        } else {
                            sentryTransaction.f49279b = k02;
                            break;
                        }
                    } catch (NumberFormatException unused) {
                        if (objectReader.q0(iLogger) == null) {
                            break;
                        } else {
                            sentryTransaction.f49279b = Double.valueOf(r3.getTime() / 1000.0d);
                            break;
                        }
                    }
                case "measurements":
                    HashMap t12 = objectReader.t1(iLogger, new io.sentry.clientreport.a(12));
                    if (t12 == null) {
                        break;
                    } else {
                        sentryTransaction.f49282e.putAll(t12);
                        break;
                    }
                case "type":
                    objectReader.W0();
                    break;
                case "timestamp":
                    try {
                        Double k03 = objectReader.k0();
                        if (k03 == null) {
                            break;
                        } else {
                            sentryTransaction.f49280c = k03;
                            break;
                        }
                    } catch (NumberFormatException unused2) {
                        if (objectReader.q0(iLogger) == null) {
                            break;
                        } else {
                            sentryTransaction.f49280c = Double.valueOf(r3.getTime() / 1000.0d);
                            break;
                        }
                    }
                case "spans":
                    ArrayList f22 = objectReader.f2(iLogger, new p());
                    if (f22 == null) {
                        break;
                    } else {
                        sentryTransaction.f49281d.addAll(f22);
                        break;
                    }
                case "transaction_info":
                    sentryTransaction.f49283f = b.e(objectReader, iLogger);
                    break;
                case "transaction":
                    sentryTransaction.f49278a = objectReader.q1();
                    break;
                default:
                    if (!deserializer.deserializeValue(sentryTransaction, l02, objectReader, iLogger)) {
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        objectReader.P(iLogger, concurrentHashMap, l02);
                        break;
                    } else {
                        break;
                    }
            }
        }
        sentryTransaction.f49284g = concurrentHashMap;
        objectReader.F();
        return sentryTransaction;
    }
}
