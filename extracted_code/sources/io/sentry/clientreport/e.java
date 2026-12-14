package io.sentry.clientreport;

import A.B;
import com.huawei.hms.flutter.map.constants.Param;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import io.sentry.Breadcrumb;
import io.sentry.E;
import io.sentry.ILogger;
import io.sentry.ObjectReader;
import io.sentry.SentryLevel;
import io.sentry.protocol.User;
import io.sentry.protocol.g;
import io.sentry.rrweb.i;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes4.dex */
public final class e implements E {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49059a;

    public /* synthetic */ e(int i10) {
        this.f49059a = i10;
    }

    public static IllegalStateException a(String str, ILogger iLogger) {
        String m = B.m("Missing required field \"", str, "\"");
        IllegalStateException illegalStateException = new IllegalStateException(m);
        iLogger.j(SentryLevel.ERROR, m, illegalStateException);
        return illegalStateException;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0, types: [io.sentry.ObjectReader] */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v26 */
    /* JADX WARN: Type inference failed for: r7v27 */
    /* JADX WARN: Type inference failed for: r7v29 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v25 */
    /* JADX WARN: Type inference failed for: r8v28 */
    /* JADX WARN: Type inference failed for: r8v31 */
    /* JADX WARN: Type inference failed for: r8v34 */
    /* JADX WARN: Type inference failed for: r8v35 */
    /* JADX WARN: Type inference failed for: r8v36 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    @Override // io.sentry.E
    public final Object deserialize(ObjectReader objectReader, ILogger iLogger) {
        ?? r92;
        ?? r82;
        ?? r7;
        ?? r83;
        int i10 = 3;
        String str = null;
        HashMap hashMap = null;
        HashMap hashMap2 = null;
        HashMap hashMap3 = null;
        ConcurrentHashMap concurrentHashMap = null;
        String str2 = null;
        switch (this.f49059a) {
            case 0:
                objectReader.D();
                String str3 = null;
                Long l10 = null;
                HashMap hashMap4 = null;
                while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                    String l02 = objectReader.l0();
                    l02.getClass();
                    switch (l02.hashCode()) {
                        case -1285004149:
                            if (l02.equals("quantity")) {
                                r92 = false;
                                break;
                            }
                            r92 = -1;
                            break;
                        case -934964668:
                            if (l02.equals(Param.REASON)) {
                                r92 = true;
                                break;
                            }
                            r92 = -1;
                            break;
                        case 50511102:
                            if (l02.equals(Breadcrumb.JsonKeys.CATEGORY)) {
                                r92 = 2;
                                break;
                            }
                            r92 = -1;
                            break;
                        default:
                            r92 = -1;
                            break;
                    }
                    switch (r92) {
                        case 0:
                            l10 = objectReader.i1();
                            break;
                        case 1:
                            str = objectReader.q1();
                            break;
                        case 2:
                            str3 = objectReader.q1();
                            break;
                        default:
                            if (hashMap4 == null) {
                                hashMap4 = new HashMap();
                            }
                            objectReader.P(iLogger, hashMap4, l02);
                            break;
                    }
                }
                objectReader.F();
                if (str == null) {
                    throw a(Param.REASON, iLogger);
                }
                if (str3 == null) {
                    throw a(Breadcrumb.JsonKeys.CATEGORY, iLogger);
                }
                if (l10 == null) {
                    throw a("quantity", iLogger);
                }
                f fVar = new f(str, str3, l10);
                fVar.f49063d = hashMap4;
                return fVar;
            case 1:
                objectReader.D();
                Boolean bool = null;
                ConcurrentHashMap concurrentHashMap2 = null;
                while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                    String l03 = objectReader.l0();
                    l03.getClass();
                    if (l03.equals("result")) {
                        bool = objectReader.u0();
                    } else if (l03.equals("flag")) {
                        str2 = objectReader.q1();
                    } else {
                        if (concurrentHashMap2 == null) {
                            concurrentHashMap2 = new ConcurrentHashMap();
                        }
                        objectReader.P(iLogger, concurrentHashMap2, l03);
                    }
                }
                if (str2 == null) {
                    IllegalStateException illegalStateException = new IllegalStateException("Missing required field \"flag\"");
                    iLogger.j(SentryLevel.ERROR, "Missing required field \"flag\"", illegalStateException);
                    throw illegalStateException;
                }
                if (bool == null) {
                    IllegalStateException illegalStateException2 = new IllegalStateException("Missing required field \"result\"");
                    iLogger.j(SentryLevel.ERROR, "Missing required field \"result\"", illegalStateException2);
                    throw illegalStateException2;
                }
                g gVar = new g(str2, bool.booleanValue());
                gVar.f49347c = concurrentHashMap2;
                objectReader.F();
                return gVar;
            case 2:
                objectReader.D();
                io.sentry.protocol.profiling.a aVar = new io.sentry.protocol.profiling.a();
                while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                    String l04 = objectReader.l0();
                    l04.getClass();
                    switch (l04.hashCode()) {
                        case -1266514778:
                            if (l04.equals("frames")) {
                                r82 = false;
                                break;
                            }
                            r82 = -1;
                            break;
                        case -892498197:
                            if (l04.equals("stacks")) {
                                r82 = true;
                                break;
                            }
                            r82 = -1;
                            break;
                        case 1864843273:
                            if (l04.equals("samples")) {
                                r82 = 2;
                                break;
                            }
                            r82 = -1;
                            break;
                        case 2061486532:
                            if (l04.equals("thread_metadata")) {
                                r82 = 3;
                                break;
                            }
                            r82 = -1;
                            break;
                        default:
                            r82 = -1;
                            break;
                    }
                    switch (r82) {
                        case 0:
                            ArrayList f22 = objectReader.f2(iLogger, new a(20));
                            if (f22 == null) {
                                break;
                            } else {
                                aVar.f49396c = f22;
                                break;
                            }
                        case 1:
                            List list = (List) objectReader.C0(iLogger, new e(i10));
                            if (list == null) {
                                break;
                            } else {
                                aVar.f49395b = list;
                                break;
                            }
                        case 2:
                            ArrayList f23 = objectReader.f2(iLogger, new e(4));
                            if (f23 == null) {
                                break;
                            } else {
                                aVar.f49394a = f23;
                                break;
                            }
                        case 3:
                            HashMap t12 = objectReader.t1(iLogger, new e(5));
                            if (t12 == null) {
                                break;
                            } else {
                                aVar.f49397d = t12;
                                break;
                            }
                        default:
                            if (concurrentHashMap == null) {
                                concurrentHashMap = new ConcurrentHashMap();
                            }
                            objectReader.P(iLogger, concurrentHashMap, l04);
                            break;
                    }
                }
                aVar.f49398e = concurrentHashMap;
                objectReader.F();
                return aVar;
            case 3:
                ArrayList arrayList = new ArrayList();
                objectReader.N0();
                while (objectReader.hasNext()) {
                    ArrayList arrayList2 = new ArrayList();
                    objectReader.N0();
                    while (objectReader.hasNext()) {
                        arrayList2.add(Integer.valueOf(objectReader.nextInt()));
                    }
                    objectReader.I0();
                    arrayList.add(arrayList2);
                }
                objectReader.I0();
                return arrayList;
            case 4:
                objectReader.D();
                io.sentry.protocol.profiling.b bVar = new io.sentry.protocol.profiling.b();
                while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                    String l05 = objectReader.l0();
                    l05.getClass();
                    switch (l05.hashCode()) {
                        case -1562235024:
                            if (l05.equals(CrashHianalyticsData.THREAD_ID)) {
                                r7 = false;
                                break;
                            }
                            r7 = -1;
                            break;
                        case 55126294:
                            if (l05.equals("timestamp")) {
                                r7 = true;
                                break;
                            }
                            r7 = -1;
                            break;
                        case 1302676018:
                            if (l05.equals("stack_id")) {
                                r7 = 2;
                                break;
                            }
                            r7 = -1;
                            break;
                        default:
                            r7 = -1;
                            break;
                    }
                    switch (r7) {
                        case 0:
                            bVar.f49401c = objectReader.q1();
                            break;
                        case 1:
                            bVar.f49399a = objectReader.nextDouble();
                            break;
                        case 2:
                            bVar.f49400b = objectReader.nextInt();
                            break;
                        default:
                            if (hashMap3 == null) {
                                hashMap3 = new HashMap();
                            }
                            objectReader.P(iLogger, hashMap3, l05);
                            break;
                    }
                }
                bVar.f49402d = hashMap3;
                objectReader.F();
                return bVar;
            case 5:
                objectReader.D();
                io.sentry.protocol.profiling.c cVar = new io.sentry.protocol.profiling.c();
                while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                    String l06 = objectReader.l0();
                    l06.getClass();
                    if (l06.equals(RemoteMessageConst.Notification.PRIORITY)) {
                        cVar.f49404b = objectReader.nextInt();
                    } else if (l06.equals("name")) {
                        cVar.f49403a = objectReader.q1();
                    } else {
                        if (hashMap2 == null) {
                            hashMap2 = new HashMap();
                        }
                        objectReader.P(iLogger, hashMap2, l06);
                    }
                }
                cVar.f49405c = hashMap2;
                objectReader.F();
                return cVar;
            case 6:
                return io.sentry.rrweb.c.values()[objectReader.nextInt()];
            case 7:
                return io.sentry.rrweb.f.values()[objectReader.nextInt()];
            default:
                objectReader.D();
                i iVar = new i();
                while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                    String l07 = objectReader.l0();
                    l07.getClass();
                    switch (l07.hashCode()) {
                        case 120:
                            if (l07.equals(Param.f34045X)) {
                                r83 = false;
                                break;
                            }
                            r83 = -1;
                            break;
                        case 121:
                            if (l07.equals(Param.f34046Y)) {
                                r83 = true;
                                break;
                            }
                            r83 = -1;
                            break;
                        case 3355:
                            if (l07.equals(User.JsonKeys.ID)) {
                                r83 = 2;
                                break;
                            }
                            r83 = -1;
                            break;
                        case 665490880:
                            if (l07.equals("timeOffset")) {
                                r83 = 3;
                                break;
                            }
                            r83 = -1;
                            break;
                        default:
                            r83 = -1;
                            break;
                    }
                    switch (r83) {
                        case 0:
                            iVar.f49484b = objectReader.nextFloat();
                            break;
                        case 1:
                            iVar.f49485c = objectReader.nextFloat();
                            break;
                        case 2:
                            iVar.f49483a = objectReader.nextInt();
                            break;
                        case 3:
                            iVar.f49486d = objectReader.nextLong();
                            break;
                        default:
                            if (hashMap == null) {
                                hashMap = new HashMap();
                            }
                            objectReader.P(iLogger, hashMap, l07);
                            break;
                    }
                }
                iVar.f49487e = hashMap;
                objectReader.F();
                return iVar;
        }
    }
}
