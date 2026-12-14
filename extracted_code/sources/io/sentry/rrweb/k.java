package io.sentry.rrweb;

import io.sentry.E;
import io.sentry.ILogger;
import io.sentry.ObjectReader;
import io.sentry.rrweb.RRWebEvent;
import java.util.AbstractMap;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public final class k implements E {
    public static l a(ObjectReader objectReader, ILogger iLogger) {
        String l02;
        objectReader.D();
        l lVar = new l();
        RRWebEvent.Deserializer deserializer = new RRWebEvent.Deserializer();
        HashMap hashMap = null;
        while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
            String l03 = objectReader.l0();
            l03.getClass();
            if (l03.equals("data")) {
                objectReader.D();
                AbstractMap abstractMap = null;
                while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                    l02 = objectReader.l0();
                    l02.getClass();
                    switch (l02) {
                        case "height":
                            Integer c12 = objectReader.c1();
                            lVar.f49493b = c12 != null ? c12.intValue() : 0;
                            break;
                        case "href":
                            String q12 = objectReader.q1();
                            if (q12 == null) {
                                q12 = "";
                            }
                            lVar.f49492a = q12;
                            break;
                        case "width":
                            Integer c13 = objectReader.c1();
                            lVar.f49494c = c13 != null ? c13.intValue() : 0;
                            break;
                        default:
                            if (abstractMap == null) {
                                abstractMap = new ConcurrentHashMap();
                            }
                            objectReader.P(iLogger, abstractMap, l02);
                            break;
                    }
                }
                objectReader.F();
            } else if (!deserializer.deserializeValue(lVar, l03, objectReader, iLogger)) {
                if (hashMap == null) {
                    hashMap = new HashMap();
                }
                objectReader.P(iLogger, hashMap, l03);
            }
        }
        lVar.f49495d = hashMap;
        objectReader.F();
        return lVar;
    }

    @Override // io.sentry.E
    public final /* bridge */ /* synthetic */ Object deserialize(ObjectReader objectReader, ILogger iLogger) {
        return a(objectReader, iLogger);
    }
}
