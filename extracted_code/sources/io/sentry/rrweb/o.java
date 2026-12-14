package io.sentry.rrweb;

import io.sentry.E;
import io.sentry.ILogger;
import io.sentry.ObjectReader;
import io.sentry.rrweb.RRWebEvent;
import io.sentry.rrweb.RRWebOptionsEvent;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public final class o implements E {
    public static p a(ObjectReader objectReader, ILogger iLogger) {
        String l02;
        objectReader.D();
        p pVar = new p();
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
                                case "duration":
                                    pVar.f49508d = objectReader.nextLong();
                                    break;
                                case "segmentId":
                                    pVar.f49506b = objectReader.nextInt();
                                    break;
                                case "height":
                                    Integer c12 = objectReader.c1();
                                    pVar.f49511g = c12 != null ? c12.intValue() : 0;
                                    break;
                                case "container":
                                    String q12 = objectReader.q1();
                                    if (q12 == null) {
                                        q12 = "";
                                    }
                                    pVar.f49510f = q12;
                                    break;
                                case "frameCount":
                                    Integer c13 = objectReader.c1();
                                    pVar.f49513i = c13 != null ? c13.intValue() : 0;
                                    break;
                                case "top":
                                    Integer c14 = objectReader.c1();
                                    pVar.m = c14 != null ? c14.intValue() : 0;
                                    break;
                                case "left":
                                    Integer c15 = objectReader.c1();
                                    pVar.f49516l = c15 != null ? c15.intValue() : 0;
                                    break;
                                case "size":
                                    Long i12 = objectReader.i1();
                                    pVar.f49507c = i12 == null ? 0L : i12.longValue();
                                    break;
                                case "width":
                                    Integer c16 = objectReader.c1();
                                    pVar.f49512h = c16 != null ? c16.intValue() : 0;
                                    break;
                                case "frameRate":
                                    Integer c17 = objectReader.c1();
                                    pVar.f49515k = c17 != null ? c17.intValue() : 0;
                                    break;
                                case "encoding":
                                    String q13 = objectReader.q1();
                                    if (q13 == null) {
                                        q13 = "";
                                    }
                                    pVar.f49509e = q13;
                                    break;
                                case "frameRateType":
                                    String q14 = objectReader.q1();
                                    if (q14 == null) {
                                        q14 = "";
                                    }
                                    pVar.f49514j = q14;
                                    break;
                                default:
                                    if (concurrentHashMap2 == null) {
                                        concurrentHashMap2 = new ConcurrentHashMap();
                                    }
                                    objectReader.P(iLogger, concurrentHashMap2, l02);
                                    break;
                            }
                        }
                        pVar.f49517o = concurrentHashMap2;
                        objectReader.F();
                    } else if (l04.equals("tag")) {
                        String q15 = objectReader.q1();
                        pVar.f49505a = q15 != null ? q15 : "";
                    } else {
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        objectReader.P(iLogger, concurrentHashMap, l04);
                    }
                }
                pVar.f49518p = concurrentHashMap;
                objectReader.F();
            } else if (!deserializer.deserializeValue(pVar, l03, objectReader, iLogger)) {
                if (hashMap == null) {
                    hashMap = new HashMap();
                }
                objectReader.P(iLogger, hashMap, l03);
            }
        }
        pVar.n = hashMap;
        objectReader.F();
        return pVar;
    }

    @Override // io.sentry.E
    public final /* bridge */ /* synthetic */ Object deserialize(ObjectReader objectReader, ILogger iLogger) {
        return a(objectReader, iLogger);
    }
}
