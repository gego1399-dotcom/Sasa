package io.sentry.rrweb;

import io.sentry.E;
import io.sentry.ILogger;
import io.sentry.ObjectReader;
import io.sentry.rrweb.RRWebEvent;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class h implements E {
    public static j a(ObjectReader objectReader, ILogger iLogger) {
        objectReader.D();
        j jVar = new j();
        RRWebEvent.Deserializer deserializer = new RRWebEvent.Deserializer();
        HashMap hashMap = null;
        while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
            String l02 = objectReader.l0();
            l02.getClass();
            if (l02.equals("data")) {
                objectReader.D();
                HashMap hashMap2 = null;
                while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                    String l03 = objectReader.l0();
                    l03.getClass();
                    if (l03.equals("pointerId")) {
                        jVar.f49488b = objectReader.nextInt();
                    } else if (l03.equals("positions")) {
                        jVar.f49489c = objectReader.f2(iLogger, new io.sentry.clientreport.e(8));
                    } else if (!kotlin.jvm.internal.j.x(jVar, l03, objectReader, iLogger)) {
                        if (hashMap2 == null) {
                            hashMap2 = new HashMap();
                        }
                        objectReader.P(iLogger, hashMap2, l03);
                    }
                }
                jVar.f49491e = hashMap2;
                objectReader.F();
            } else if (!deserializer.deserializeValue(jVar, l02, objectReader, iLogger)) {
                if (hashMap == null) {
                    hashMap = new HashMap();
                }
                objectReader.P(iLogger, hashMap, l02);
            }
        }
        jVar.f49490d = hashMap;
        objectReader.F();
        return jVar;
    }

    @Override // io.sentry.E
    public final /* bridge */ /* synthetic */ Object deserialize(ObjectReader objectReader, ILogger iLogger) {
        return a(objectReader, iLogger);
    }
}
