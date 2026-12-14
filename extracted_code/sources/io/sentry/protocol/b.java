package io.sentry.protocol;

import io.sentry.E;
import io.sentry.ILogger;
import io.sentry.ObjectReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes4.dex */
public abstract class b implements E {
    public static c a(ObjectReader objectReader, ILogger iLogger) {
        String l02;
        objectReader.D();
        c cVar = new c();
        ConcurrentHashMap concurrentHashMap = null;
        while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
            l02 = objectReader.l0();
            l02.getClass();
            switch (l02) {
                case "gc.total_time":
                    cVar.f49299b = objectReader.k0();
                    break;
                case "memory.free_until_gc":
                    cVar.f49305h = objectReader.i1();
                    break;
                case "gc.blocking_time":
                    cVar.f49301d = objectReader.k0();
                    break;
                case "gc.waiting_time":
                    cVar.f49303f = objectReader.k0();
                    break;
                case "memory.free_until_oome":
                    cVar.f49306i = objectReader.i1();
                    break;
                case "memory.total":
                    cVar.f49307j = objectReader.i1();
                    break;
                case "gc.pre_oome_count":
                    cVar.f49302e = objectReader.i1();
                    break;
                case "memory.free":
                    cVar.f49304g = objectReader.i1();
                    break;
                case "gc.blocking_count":
                    cVar.f49300c = objectReader.i1();
                    break;
                case "gc.total_count":
                    cVar.f49298a = objectReader.i1();
                    break;
                case "memory.max":
                    cVar.f49308k = objectReader.i1();
                    break;
                default:
                    if (concurrentHashMap == null) {
                        concurrentHashMap = new ConcurrentHashMap();
                    }
                    objectReader.P(iLogger, concurrentHashMap, l02);
                    break;
            }
        }
        cVar.f49309l = concurrentHashMap;
        objectReader.F();
        return cVar;
    }

    public static FeatureFlags b(ObjectReader objectReader, ILogger iLogger) {
        objectReader.D();
        ArrayList arrayList = null;
        ConcurrentHashMap concurrentHashMap = null;
        while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
            String l02 = objectReader.l0();
            l02.getClass();
            if (l02.equals("values")) {
                arrayList = objectReader.f2(iLogger, new io.sentry.clientreport.e(1));
            } else {
                if (concurrentHashMap == null) {
                    concurrentHashMap = new ConcurrentHashMap();
                }
                objectReader.P(iLogger, concurrentHashMap, l02);
            }
        }
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        FeatureFlags featureFlags = new FeatureFlags(arrayList);
        featureFlags.f49243b = concurrentHashMap;
        objectReader.F();
        return featureFlags;
    }

    public static m c(ObjectReader objectReader, ILogger iLogger) {
        String l02;
        objectReader.D();
        m mVar = new m();
        ConcurrentHashMap concurrentHashMap = null;
        while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
            l02 = objectReader.l0();
            l02.getClass();
            switch (l02) {
                case "status_code":
                    mVar.f49381c = objectReader.c1();
                    break;
                case "data":
                    mVar.f49383e = objectReader.W1();
                    break;
                case "headers":
                    Map map = (Map) objectReader.W1();
                    if (map == null) {
                        break;
                    } else {
                        mVar.f49380b = io.sentry.util.a.m(map);
                        break;
                    }
                case "cookies":
                    mVar.f49379a = objectReader.q1();
                    break;
                case "body_size":
                    mVar.f49382d = objectReader.i1();
                    break;
                default:
                    if (concurrentHashMap == null) {
                        concurrentHashMap = new ConcurrentHashMap();
                    }
                    objectReader.P(iLogger, concurrentHashMap, l02);
                    break;
            }
        }
        mVar.f49384f = concurrentHashMap;
        objectReader.F();
        return mVar;
    }

    public static w d(ObjectReader objectReader, ILogger iLogger) {
        objectReader.D();
        w wVar = new w();
        ConcurrentHashMap concurrentHashMap = null;
        while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
            String l02 = objectReader.l0();
            l02.getClass();
            if (l02.equals("active_profiles")) {
                List list = (List) objectReader.W1();
                if (list != null) {
                    String[] strArr = new String[list.size()];
                    list.toArray(strArr);
                    wVar.f49453a = strArr;
                }
            } else {
                if (concurrentHashMap == null) {
                    concurrentHashMap = new ConcurrentHashMap();
                }
                objectReader.P(iLogger, concurrentHashMap, l02);
            }
        }
        wVar.f49454b = concurrentHashMap;
        objectReader.F();
        return wVar;
    }

    public static x e(ObjectReader objectReader, ILogger iLogger) {
        objectReader.D();
        String str = null;
        ConcurrentHashMap concurrentHashMap = null;
        while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
            String l02 = objectReader.l0();
            l02.getClass();
            if (l02.equals("source")) {
                str = objectReader.q1();
            } else {
                if (concurrentHashMap == null) {
                    concurrentHashMap = new ConcurrentHashMap();
                }
                objectReader.P(iLogger, concurrentHashMap, l02);
            }
        }
        x xVar = new x(str);
        xVar.f49456b = concurrentHashMap;
        objectReader.F();
        return xVar;
    }
}
