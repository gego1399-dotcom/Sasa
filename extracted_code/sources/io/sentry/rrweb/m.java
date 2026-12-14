package io.sentry.rrweb;

import io.sentry.E;
import io.sentry.ILogger;
import io.sentry.ObjectReader;
import io.sentry.rrweb.RRWebEvent;
import io.sentry.rrweb.RRWebOptionsEvent;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public final class m implements E {
    public static n a(ObjectReader objectReader, ILogger iLogger) {
        String l02;
        objectReader.D();
        n nVar = new n();
        RRWebEvent.Deserializer deserializer = new RRWebEvent.Deserializer();
        HashMap hashMap = null;
        while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
            String l03 = objectReader.l0();
            l03.getClass();
            if (l03.equals("data")) {
                objectReader.D();
                ConcurrentHashMap concurrentHashMap = null;
                while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                    String l04 = objectReader.l0();
                    l04.getClass();
                    if (l04.equals(RRWebOptionsEvent.JsonKeys.PAYLOAD)) {
                        objectReader.D();
                        ConcurrentHashMap concurrentHashMap2 = null;
                        while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                            l02 = objectReader.l0();
                            l02.getClass();
                            switch (l02) {
                                case "description":
                                    nVar.f49498c = objectReader.q1();
                                    break;
                                case "endTimestamp":
                                    nVar.f49500e = objectReader.nextDouble();
                                    break;
                                case "startTimestamp":
                                    nVar.f49499d = objectReader.nextDouble();
                                    break;
                                case "op":
                                    nVar.f49497b = objectReader.q1();
                                    break;
                                case "data":
                                    ConcurrentHashMap m = io.sentry.util.a.m((Map) objectReader.W1());
                                    if (m == null) {
                                        break;
                                    } else {
                                        nVar.f49501f = m;
                                        break;
                                    }
                                default:
                                    if (concurrentHashMap2 == null) {
                                        concurrentHashMap2 = new ConcurrentHashMap();
                                    }
                                    objectReader.P(iLogger, concurrentHashMap2, l02);
                                    break;
                            }
                        }
                        nVar.f49503h = concurrentHashMap2;
                        objectReader.F();
                    } else if (l04.equals("tag")) {
                        String q12 = objectReader.q1();
                        if (q12 == null) {
                            q12 = "";
                        }
                        nVar.f49496a = q12;
                    } else {
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        objectReader.P(iLogger, concurrentHashMap, l04);
                    }
                }
                nVar.f49504i = concurrentHashMap;
                objectReader.F();
            } else if (!deserializer.deserializeValue(nVar, l03, objectReader, iLogger)) {
                if (hashMap == null) {
                    hashMap = new HashMap();
                }
                objectReader.P(iLogger, hashMap, l03);
            }
        }
        nVar.f49502g = hashMap;
        objectReader.F();
        return nVar;
    }

    @Override // io.sentry.E
    public final /* bridge */ /* synthetic */ Object deserialize(ObjectReader objectReader, ILogger iLogger) {
        return a(objectReader, iLogger);
    }
}
