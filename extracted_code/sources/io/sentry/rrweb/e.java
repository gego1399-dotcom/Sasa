package io.sentry.rrweb;

import io.sentry.E;
import io.sentry.ILogger;
import io.sentry.ObjectReader;
import io.sentry.rrweb.RRWebEvent;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class e implements E {
    public static g a(ObjectReader objectReader, ILogger iLogger) {
        String l02;
        objectReader.D();
        g gVar = new g();
        RRWebEvent.Deserializer deserializer = new RRWebEvent.Deserializer();
        HashMap hashMap = null;
        while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
            String l03 = objectReader.l0();
            l03.getClass();
            if (l03.equals("data")) {
                objectReader.D();
                HashMap hashMap2 = null;
                while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                    l02 = objectReader.l0();
                    l02.getClass();
                    switch (l02) {
                        case "x":
                            gVar.f49477d = objectReader.nextFloat();
                            break;
                        case "y":
                            gVar.f49478e = objectReader.nextFloat();
                            break;
                        case "id":
                            gVar.f49476c = objectReader.nextInt();
                            break;
                        case "type":
                            gVar.f49475b = (f) objectReader.C0(iLogger, new io.sentry.clientreport.e(7));
                            break;
                        case "pointerType":
                            gVar.f49479f = objectReader.nextInt();
                            break;
                        case "pointerId":
                            gVar.f49480g = objectReader.nextInt();
                            break;
                        default:
                            if (!kotlin.jvm.internal.j.x(gVar, l02, objectReader, iLogger)) {
                                if (hashMap2 == null) {
                                    hashMap2 = new HashMap();
                                }
                                objectReader.P(iLogger, hashMap2, l02);
                                break;
                            } else {
                                break;
                            }
                    }
                }
                gVar.f49482i = hashMap2;
                objectReader.F();
            } else if (!deserializer.deserializeValue(gVar, l03, objectReader, iLogger)) {
                if (hashMap == null) {
                    hashMap = new HashMap();
                }
                objectReader.P(iLogger, hashMap, l03);
            }
        }
        gVar.f49481h = hashMap;
        objectReader.F();
        return gVar;
    }

    @Override // io.sentry.E
    public final /* bridge */ /* synthetic */ Object deserialize(ObjectReader objectReader, ILogger iLogger) {
        return a(objectReader, iLogger);
    }
}
