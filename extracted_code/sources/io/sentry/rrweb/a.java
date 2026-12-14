package io.sentry.rrweb;

import io.sentry.E;
import io.sentry.ILogger;
import io.sentry.ObjectReader;
import io.sentry.SentryLevel;
import io.sentry.rrweb.RRWebEvent;
import io.sentry.rrweb.RRWebOptionsEvent;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public final class a implements E {
    public static b a(ObjectReader objectReader, ILogger iLogger) {
        String l02;
        objectReader.D();
        b bVar = new b();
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
                                case "data":
                                    ConcurrentHashMap m = io.sentry.util.a.m((Map) objectReader.W1());
                                    if (m == null) {
                                        break;
                                    } else {
                                        bVar.f49470g = m;
                                        break;
                                    }
                                case "type":
                                    bVar.f49466c = objectReader.q1();
                                    break;
                                case "category":
                                    bVar.f49467d = objectReader.q1();
                                    break;
                                case "timestamp":
                                    bVar.f49465b = objectReader.nextDouble();
                                    break;
                                case "level":
                                    try {
                                        bVar.f49469f = new SentryLevel.Deserializer().deserialize(objectReader, iLogger);
                                        break;
                                    } catch (Exception e10) {
                                        iLogger.h(SentryLevel.DEBUG, e10, "Error when deserializing SentryLevel", new Object[0]);
                                        break;
                                    }
                                case "message":
                                    bVar.f49468e = objectReader.q1();
                                    break;
                                default:
                                    if (concurrentHashMap2 == null) {
                                        concurrentHashMap2 = new ConcurrentHashMap();
                                    }
                                    objectReader.P(iLogger, concurrentHashMap2, l02);
                                    break;
                            }
                        }
                        bVar.f49472i = concurrentHashMap2;
                        objectReader.F();
                    } else if (l04.equals("tag")) {
                        String q12 = objectReader.q1();
                        if (q12 == null) {
                            q12 = "";
                        }
                        bVar.f49464a = q12;
                    } else {
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        objectReader.P(iLogger, concurrentHashMap, l04);
                    }
                }
                bVar.f49473j = concurrentHashMap;
                objectReader.F();
            } else if (!deserializer.deserializeValue(bVar, l03, objectReader, iLogger)) {
                if (hashMap == null) {
                    hashMap = new HashMap();
                }
                objectReader.P(iLogger, hashMap, l03);
            }
        }
        bVar.f49471h = hashMap;
        objectReader.F();
        return bVar;
    }

    @Override // io.sentry.E
    public final /* bridge */ /* synthetic */ Object deserialize(ObjectReader objectReader, ILogger iLogger) {
        return a(objectReader, iLogger);
    }
}
