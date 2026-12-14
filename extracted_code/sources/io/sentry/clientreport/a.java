package io.sentry.clientreport;

import A.B;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.huawei.hms.android.SystemUtils;
import com.huawei.hms.flutter.map.constants.Param;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.framework.common.hianalytics.HianalyticsBaseData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.oppwa.mobile.connect.BuildConfig;
import io.sentry.C3856f1;
import io.sentry.C3896y0;
import io.sentry.C3898z0;
import io.sentry.E;
import io.sentry.ILogger;
import io.sentry.ObjectReader;
import io.sentry.SentryBaseEvent;
import io.sentry.SentryLevel;
import io.sentry.protocol.A;
import io.sentry.protocol.C3879a;
import io.sentry.protocol.Contexts;
import io.sentry.protocol.DebugImage;
import io.sentry.protocol.DebugMeta;
import io.sentry.protocol.Geo;
import io.sentry.protocol.Message;
import io.sentry.protocol.Request;
import io.sentry.protocol.SentryException;
import io.sentry.protocol.SentryId;
import io.sentry.protocol.User;
import io.sentry.protocol.h;
import io.sentry.protocol.i;
import io.sentry.protocol.j;
import io.sentry.protocol.k;
import io.sentry.protocol.l;
import io.sentry.protocol.n;
import io.sentry.protocol.o;
import io.sentry.protocol.r;
import io.sentry.protocol.s;
import io.sentry.protocol.t;
import io.sentry.protocol.u;
import io.sentry.protocol.z;
import io.sentry.rrweb.RRWebEventType;
import io.sentry.y1;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.mp4parser.boxes.UserBox;

/* loaded from: classes.dex */
public final class a implements E {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49051a;

    public /* synthetic */ a(int i10) {
        this.f49051a = i10;
    }

    public static C3879a a(ObjectReader objectReader, ILogger iLogger) {
        String l02;
        objectReader.D();
        C3879a c3879a = new C3879a();
        ConcurrentHashMap concurrentHashMap = null;
        while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
            l02 = objectReader.l0();
            l02.getClass();
            switch (l02) {
                case "split_names":
                    List list = (List) objectReader.W1();
                    if (list == null) {
                        break;
                    } else {
                        c3879a.m = list;
                        break;
                    }
                case "device_app_hash":
                    c3879a.f49288c = objectReader.q1();
                    break;
                case "start_type":
                    c3879a.f49295j = objectReader.q1();
                    break;
                case "view_names":
                    List list2 = (List) objectReader.W1();
                    if (list2 == null) {
                        break;
                    } else {
                        c3879a.f49294i = list2;
                        break;
                    }
                case "app_version":
                    c3879a.f49291f = objectReader.q1();
                    break;
                case "in_foreground":
                    c3879a.f49296k = objectReader.u0();
                    break;
                case "build_type":
                    c3879a.f49289d = objectReader.q1();
                    break;
                case "app_identifier":
                    c3879a.f49286a = objectReader.q1();
                    break;
                case "app_start_time":
                    c3879a.f49287b = objectReader.q0(iLogger);
                    break;
                case "permissions":
                    c3879a.f49293h = io.sentry.util.a.m((Map) objectReader.W1());
                    break;
                case "app_name":
                    c3879a.f49290e = objectReader.q1();
                    break;
                case "app_build":
                    c3879a.f49292g = objectReader.q1();
                    break;
                case "is_split_apks":
                    c3879a.f49297l = objectReader.u0();
                    break;
                default:
                    if (concurrentHashMap == null) {
                        concurrentHashMap = new ConcurrentHashMap();
                    }
                    objectReader.P(iLogger, concurrentHashMap, l02);
                    break;
            }
        }
        c3879a.n = concurrentHashMap;
        objectReader.F();
        return c3879a;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static Contexts b(ObjectReader objectReader, ILogger iLogger) {
        char c2;
        boolean z5;
        Contexts contexts = new Contexts();
        objectReader.D();
        while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
            String l02 = objectReader.l0();
            l02.getClass();
            switch (l02.hashCode()) {
                case -1335157162:
                    if (l02.equals("device")) {
                        c2 = 0;
                        break;
                    }
                    c2 = 65535;
                    break;
                case -895679987:
                    if (l02.equals("spring")) {
                        c2 = 1;
                        break;
                    }
                    c2 = 65535;
                    break;
                case -340323263:
                    if (l02.equals("response")) {
                        c2 = 2;
                        break;
                    }
                    c2 = 65535;
                    break;
                case -309425751:
                    if (l02.equals("profile")) {
                        c2 = 3;
                        break;
                    }
                    c2 = 65535;
                    break;
                case -191501435:
                    if (l02.equals("feedback")) {
                        c2 = 4;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 3556:
                    if (l02.equals("os")) {
                        c2 = 5;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 96801:
                    if (l02.equals("app")) {
                        c2 = 6;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 96867:
                    if (l02.equals("art")) {
                        c2 = 7;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 102572:
                    if (l02.equals("gpu")) {
                        c2 = '\b';
                        break;
                    }
                    c2 = 65535;
                    break;
                case 97513095:
                    if (l02.equals("flags")) {
                        c2 = '\t';
                        break;
                    }
                    c2 = 65535;
                    break;
                case 110620997:
                    if (l02.equals("trace")) {
                        c2 = '\n';
                        break;
                    }
                    c2 = 65535;
                    break;
                case 150940456:
                    if (l02.equals("browser")) {
                        c2 = 11;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 1550962648:
                    if (l02.equals("runtime")) {
                        c2 = '\f';
                        break;
                    }
                    c2 = 65535;
                    break;
                default:
                    c2 = 65535;
                    break;
            }
            ConcurrentHashMap concurrentHashMap = null;
            switch (c2) {
                case 0:
                    contexts.q(c(objectReader, iLogger));
                    break;
                case 1:
                    contexts.w(io.sentry.protocol.b.d(objectReader, iLogger));
                    break;
                case 2:
                    contexts.u(io.sentry.protocol.b.c(objectReader, iLogger));
                    break;
                case 3:
                    objectReader.D();
                    C3896y0 c3896y0 = new C3896y0(SentryId.EMPTY_ID);
                    while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                        String l03 = objectReader.l0();
                        l03.getClass();
                        if (l03.equals("profiler_id")) {
                            SentryId sentryId = (SentryId) objectReader.C0(iLogger, new SentryId.Deserializer());
                            if (sentryId != null) {
                                c3896y0.f49700a = sentryId;
                            }
                        } else {
                            if (concurrentHashMap == null) {
                                concurrentHashMap = new ConcurrentHashMap();
                            }
                            objectReader.P(iLogger, concurrentHashMap, l03);
                        }
                    }
                    c3896y0.f49701b = concurrentHashMap;
                    objectReader.F();
                    contexts.l(c3896y0, "profile");
                    break;
                case 4:
                    contexts.l(h.a(objectReader, iLogger), "feedback");
                    break;
                case 5:
                    contexts.t(e(objectReader, iLogger));
                    break;
                case 6:
                    contexts.o(a(objectReader, iLogger));
                    break;
                case 7:
                    contexts.l(io.sentry.protocol.b.a(objectReader, iLogger), "art");
                    break;
                case '\b':
                    contexts.s(d(objectReader, iLogger));
                    break;
                case '\t':
                    contexts.r(io.sentry.protocol.b.b(objectReader, iLogger));
                    break;
                case '\n':
                    contexts.x(y1.a(objectReader, iLogger));
                    break;
                case 11:
                    objectReader.D();
                    io.sentry.protocol.d dVar = new io.sentry.protocol.d();
                    while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                        String l04 = objectReader.l0();
                        l04.getClass();
                        if (l04.equals("name")) {
                            dVar.f49310a = objectReader.q1();
                        } else if (l04.equals("version")) {
                            dVar.f49311b = objectReader.q1();
                        } else {
                            if (concurrentHashMap == null) {
                                concurrentHashMap = new ConcurrentHashMap();
                            }
                            objectReader.P(iLogger, concurrentHashMap, l04);
                        }
                    }
                    dVar.f49312c = concurrentHashMap;
                    objectReader.F();
                    contexts.p(dVar);
                    break;
                case '\f':
                    objectReader.D();
                    o oVar = new o();
                    while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                        String l05 = objectReader.l0();
                        l05.getClass();
                        switch (l05.hashCode()) {
                            case -339173787:
                                if (l05.equals("raw_description")) {
                                    z5 = false;
                                    break;
                                }
                                z5 = -1;
                                break;
                            case 3373707:
                                if (l05.equals("name")) {
                                    z5 = true;
                                    break;
                                }
                                z5 = -1;
                                break;
                            case 351608024:
                                if (l05.equals("version")) {
                                    z5 = 2;
                                    break;
                                }
                                z5 = -1;
                                break;
                            default:
                                z5 = -1;
                                break;
                        }
                        switch (z5) {
                            case false:
                                oVar.f49392c = objectReader.q1();
                                break;
                            case true:
                                oVar.f49390a = objectReader.q1();
                                break;
                            case true:
                                oVar.f49391b = objectReader.q1();
                                break;
                            default:
                                if (concurrentHashMap == null) {
                                    concurrentHashMap = new ConcurrentHashMap();
                                }
                                objectReader.P(iLogger, concurrentHashMap, l05);
                                break;
                        }
                    }
                    oVar.f49393d = concurrentHashMap;
                    objectReader.F();
                    contexts.v(oVar);
                    break;
                default:
                    Object W12 = objectReader.W1();
                    if (W12 == null) {
                        break;
                    } else {
                        contexts.l(W12, l02);
                        break;
                    }
            }
        }
        objectReader.F();
        return contexts;
    }

    public static io.sentry.protocol.f c(ObjectReader objectReader, ILogger iLogger) {
        String l02;
        int i10;
        objectReader.D();
        io.sentry.protocol.f fVar = new io.sentry.protocol.f();
        ConcurrentHashMap concurrentHashMap = null;
        while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
            l02 = objectReader.l0();
            l02.getClass();
            i10 = 9;
            switch (l02) {
                case "timezone":
                    fVar.f49344z = objectReader.U(iLogger);
                    break;
                case "boot_time":
                    if (objectReader.peek() != io.sentry.vendor.gson.stream.b.STRING) {
                        break;
                    } else {
                        fVar.f49343y = objectReader.q0(iLogger);
                        break;
                    }
                case "simulator":
                    fVar.f49333l = objectReader.u0();
                    break;
                case "manufacturer":
                    fVar.f49323b = objectReader.q1();
                    break;
                case "processor_count":
                    fVar.f49317E = objectReader.c1();
                    break;
                case "orientation":
                    fVar.f49332k = (io.sentry.protocol.e) objectReader.C0(iLogger, new a(i10));
                    break;
                case "battery_temperature":
                    fVar.f49316D = objectReader.S1();
                    break;
                case "family":
                    fVar.f49325d = objectReader.q1();
                    break;
                case "locale":
                    fVar.f49314B = objectReader.q1();
                    break;
                case "online":
                    fVar.f49331j = objectReader.u0();
                    break;
                case "battery_level":
                    fVar.f49329h = objectReader.S1();
                    break;
                case "model_id":
                    fVar.f49327f = objectReader.q1();
                    break;
                case "screen_density":
                    fVar.f49341w = objectReader.S1();
                    break;
                case "screen_dpi":
                    fVar.f49342x = objectReader.c1();
                    break;
                case "free_memory":
                    fVar.n = objectReader.i1();
                    break;
                case "id":
                    fVar.f49313A = objectReader.q1();
                    break;
                case "name":
                    fVar.f49322a = objectReader.q1();
                    break;
                case "low_memory":
                    fVar.f49335p = objectReader.u0();
                    break;
                case "archs":
                    List list = (List) objectReader.W1();
                    if (list == null) {
                        break;
                    } else {
                        String[] strArr = new String[list.size()];
                        list.toArray(strArr);
                        fVar.f49328g = strArr;
                        break;
                    }
                case "brand":
                    fVar.f49324c = objectReader.q1();
                    break;
                case "model":
                    fVar.f49326e = objectReader.q1();
                    break;
                case "cpu_description":
                    fVar.f49319G = objectReader.q1();
                    break;
                case "processor_frequency":
                    fVar.f49318F = objectReader.k0();
                    break;
                case "connection_type":
                    fVar.f49315C = objectReader.q1();
                    break;
                case "chipset":
                    fVar.f49320H = objectReader.q1();
                    break;
                case "screen_width_pixels":
                    fVar.u = objectReader.c1();
                    break;
                case "external_storage_size":
                    fVar.f49338s = objectReader.i1();
                    break;
                case "storage_size":
                    fVar.f49336q = objectReader.i1();
                    break;
                case "usable_memory":
                    fVar.f49334o = objectReader.i1();
                    break;
                case "memory_size":
                    fVar.m = objectReader.i1();
                    break;
                case "charging":
                    fVar.f49330i = objectReader.u0();
                    break;
                case "external_free_storage":
                    fVar.f49339t = objectReader.i1();
                    break;
                case "free_storage":
                    fVar.f49337r = objectReader.i1();
                    break;
                case "screen_height_pixels":
                    fVar.f49340v = objectReader.c1();
                    break;
                default:
                    if (concurrentHashMap == null) {
                        concurrentHashMap = new ConcurrentHashMap();
                    }
                    objectReader.P(iLogger, concurrentHashMap, l02);
                    break;
            }
        }
        fVar.f49321I = concurrentHashMap;
        objectReader.F();
        return fVar;
    }

    public static i d(ObjectReader objectReader, ILogger iLogger) {
        String l02;
        objectReader.D();
        i iVar = new i();
        ConcurrentHashMap concurrentHashMap = null;
        while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
            l02 = objectReader.l0();
            l02.getClass();
            switch (l02) {
                case "npot_support":
                    iVar.f49356i = objectReader.q1();
                    break;
                case "vendor_id":
                    iVar.f49350c = objectReader.q1();
                    break;
                case "multi_threaded_rendering":
                    iVar.f49354g = objectReader.u0();
                    break;
                case "id":
                    iVar.f49349b = objectReader.c1();
                    break;
                case "name":
                    iVar.f49348a = objectReader.q1();
                    break;
                case "vendor_name":
                    iVar.f49351d = objectReader.q1();
                    break;
                case "version":
                    iVar.f49355h = objectReader.q1();
                    break;
                case "api_type":
                    iVar.f49353f = objectReader.q1();
                    break;
                case "memory_size":
                    iVar.f49352e = objectReader.c1();
                    break;
                default:
                    if (concurrentHashMap == null) {
                        concurrentHashMap = new ConcurrentHashMap();
                    }
                    objectReader.P(iLogger, concurrentHashMap, l02);
                    break;
            }
        }
        iVar.f49357j = concurrentHashMap;
        objectReader.F();
        return iVar;
    }

    public static l e(ObjectReader objectReader, ILogger iLogger) {
        String l02;
        objectReader.D();
        l lVar = new l();
        ConcurrentHashMap concurrentHashMap = null;
        while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
            l02 = objectReader.l0();
            l02.getClass();
            switch (l02) {
                case "rooted":
                    lVar.f49377f = objectReader.u0();
                    break;
                case "raw_description":
                    lVar.f49374c = objectReader.q1();
                    break;
                case "name":
                    lVar.f49372a = objectReader.q1();
                    break;
                case "build":
                    lVar.f49375d = objectReader.q1();
                    break;
                case "version":
                    lVar.f49373b = objectReader.q1();
                    break;
                case "kernel_version":
                    lVar.f49376e = objectReader.q1();
                    break;
                default:
                    if (concurrentHashMap == null) {
                        concurrentHashMap = new ConcurrentHashMap();
                    }
                    objectReader.P(iLogger, concurrentHashMap, l02);
                    break;
            }
        }
        lVar.f49378g = concurrentHashMap;
        objectReader.F();
        return lVar;
    }

    public static IllegalStateException f(String str, ILogger iLogger) {
        String m = B.m("Missing required field \"", str, "\"");
        IllegalStateException illegalStateException = new IllegalStateException(m);
        iLogger.j(SentryLevel.ERROR, m, illegalStateException);
        return illegalStateException;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // io.sentry.E
    public final Object deserialize(ObjectReader objectReader, ILogger iLogger) {
        char c2;
        Double valueOf;
        char c4;
        char c10;
        char c11;
        char c12;
        char c13;
        char c14;
        char c15;
        char c16;
        char c17;
        char c18;
        char c19;
        char c20;
        int i10 = 20;
        int i11 = 21;
        int i12 = 6;
        int i13 = 5;
        int i14 = 0;
        switch (this.f49051a) {
            case 0:
                ArrayList arrayList = new ArrayList();
                objectReader.D();
                Date date = null;
                HashMap hashMap = null;
                while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                    String l02 = objectReader.l0();
                    l02.getClass();
                    if (l02.equals("discarded_events")) {
                        arrayList.addAll(objectReader.f2(iLogger, new e(i14)));
                    } else if (l02.equals("timestamp")) {
                        date = objectReader.q0(iLogger);
                    } else {
                        if (hashMap == null) {
                            hashMap = new HashMap();
                        }
                        objectReader.P(iLogger, hashMap, l02);
                    }
                }
                objectReader.F();
                if (date == null) {
                    throw f("timestamp", iLogger);
                }
                if (arrayList.isEmpty()) {
                    throw f("discarded_events", iLogger);
                }
                b bVar = new b(date, arrayList);
                bVar.f49054c = hashMap;
                return bVar;
            case 1:
                objectReader.D();
                io.sentry.profilemeasurements.a aVar = new io.sentry.profilemeasurements.a(SystemUtils.UNKNOWN, new ArrayList());
                ConcurrentHashMap concurrentHashMap = null;
                while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                    String l03 = objectReader.l0();
                    l03.getClass();
                    if (l03.equals("values")) {
                        ArrayList f22 = objectReader.f2(iLogger, new a(2));
                        if (f22 != null) {
                            aVar.f49220c = f22;
                        }
                    } else if (l03.equals("unit")) {
                        String q12 = objectReader.q1();
                        if (q12 != null) {
                            aVar.f49219b = q12;
                        }
                    } else {
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        objectReader.P(iLogger, concurrentHashMap, l03);
                    }
                }
                aVar.f49218a = concurrentHashMap;
                objectReader.F();
                return aVar;
            case 2:
                objectReader.D();
                io.sentry.profilemeasurements.b bVar2 = new io.sentry.profilemeasurements.b(0L, 0, 0L);
                ConcurrentHashMap concurrentHashMap2 = null;
                while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                    String l04 = objectReader.l0();
                    l04.getClass();
                    switch (l04.hashCode()) {
                        case -1709412534:
                            if (l04.equals("elapsed_since_start_ns")) {
                                c2 = 0;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 55126294:
                            if (l04.equals("timestamp")) {
                                c2 = 1;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 111972721:
                            if (l04.equals(AppMeasurementSdk.ConditionalUserProperty.VALUE)) {
                                c2 = 2;
                                break;
                            }
                            c2 = 65535;
                            break;
                        default:
                            c2 = 65535;
                            break;
                    }
                    switch (c2) {
                        case 0:
                            String q13 = objectReader.q1();
                            if (q13 == null) {
                                break;
                            } else {
                                bVar2.f49223c = q13;
                                break;
                            }
                        case 1:
                            try {
                                valueOf = objectReader.k0();
                            } catch (NumberFormatException unused) {
                                valueOf = objectReader.q0(iLogger) != null ? Double.valueOf(r5.getTime() / 1000.0d) : null;
                            }
                            if (valueOf == null) {
                                break;
                            } else {
                                bVar2.f49222b = valueOf.doubleValue();
                                break;
                            }
                        case 2:
                            Double k02 = objectReader.k0();
                            if (k02 == null) {
                                break;
                            } else {
                                bVar2.f49224d = k02.doubleValue();
                                break;
                            }
                        default:
                            if (concurrentHashMap2 == null) {
                                concurrentHashMap2 = new ConcurrentHashMap();
                            }
                            objectReader.P(iLogger, concurrentHashMap2, l04);
                            break;
                    }
                }
                bVar2.f49221a = concurrentHashMap2;
                objectReader.F();
                return bVar2;
            case 3:
                return a(objectReader, iLogger);
            case 4:
                objectReader.D();
                io.sentry.protocol.d dVar = new io.sentry.protocol.d();
                ConcurrentHashMap concurrentHashMap3 = null;
                while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                    String l05 = objectReader.l0();
                    l05.getClass();
                    if (l05.equals("name")) {
                        dVar.f49310a = objectReader.q1();
                    } else if (l05.equals("version")) {
                        dVar.f49311b = objectReader.q1();
                    } else {
                        if (concurrentHashMap3 == null) {
                            concurrentHashMap3 = new ConcurrentHashMap();
                        }
                        objectReader.P(iLogger, concurrentHashMap3, l05);
                    }
                }
                dVar.f49312c = concurrentHashMap3;
                objectReader.F();
                return dVar;
            case 5:
                return b(objectReader, iLogger);
            case 6:
                DebugImage debugImage = new DebugImage();
                objectReader.D();
                AbstractMap abstractMap = null;
                while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                    String l06 = objectReader.l0();
                    l06.getClass();
                    switch (l06.hashCode()) {
                        case -1840639000:
                            if (l06.equals("debug_file")) {
                                c4 = 0;
                                break;
                            }
                            c4 = 65535;
                            break;
                        case -1443345323:
                            if (l06.equals("image_addr")) {
                                c4 = 1;
                                break;
                            }
                            c4 = 65535;
                            break;
                        case -1442803611:
                            if (l06.equals("image_size")) {
                                c4 = 2;
                                break;
                            }
                            c4 = 65535;
                            break;
                        case -1127437170:
                            if (l06.equals("code_file")) {
                                c4 = 3;
                                break;
                            }
                            c4 = 65535;
                            break;
                        case 3002454:
                            if (l06.equals("arch")) {
                                c4 = 4;
                                break;
                            }
                            c4 = 65535;
                            break;
                        case 3575610:
                            if (l06.equals("type")) {
                                c4 = 5;
                                break;
                            }
                            c4 = 65535;
                            break;
                        case 3601339:
                            if (l06.equals(UserBox.TYPE)) {
                                c4 = 6;
                                break;
                            }
                            c4 = 65535;
                            break;
                        case 547804807:
                            if (l06.equals("debug_id")) {
                                c4 = 7;
                                break;
                            }
                            c4 = 65535;
                            break;
                        case 941842605:
                            if (l06.equals("code_id")) {
                                c4 = '\b';
                                break;
                            }
                            c4 = 65535;
                            break;
                        default:
                            c4 = 65535;
                            break;
                    }
                    switch (c4) {
                        case 0:
                            debugImage.debugFile = objectReader.q1();
                            break;
                        case 1:
                            debugImage.imageAddr = objectReader.q1();
                            break;
                        case 2:
                            debugImage.imageSize = objectReader.i1();
                            break;
                        case 3:
                            debugImage.codeFile = objectReader.q1();
                            break;
                        case 4:
                            debugImage.arch = objectReader.q1();
                            break;
                        case 5:
                            debugImage.type = objectReader.q1();
                            break;
                        case 6:
                            debugImage.uuid = objectReader.q1();
                            break;
                        case 7:
                            debugImage.debugId = objectReader.q1();
                            break;
                        case '\b':
                            debugImage.codeId = objectReader.q1();
                            break;
                        default:
                            if (abstractMap == null) {
                                abstractMap = new HashMap();
                            }
                            objectReader.P(iLogger, abstractMap, l06);
                            break;
                    }
                }
                objectReader.F();
                debugImage.setUnknown(abstractMap);
                return debugImage;
            case 7:
                DebugMeta debugMeta = new DebugMeta();
                objectReader.D();
                HashMap hashMap2 = null;
                while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                    String l07 = objectReader.l0();
                    l07.getClass();
                    if (l07.equals("images")) {
                        debugMeta.f49240b = objectReader.f2(iLogger, new a(i12));
                    } else if (l07.equals("sdk_info")) {
                        debugMeta.f49239a = (n) objectReader.C0(iLogger, new a(17));
                    } else {
                        if (hashMap2 == null) {
                            hashMap2 = new HashMap();
                        }
                        objectReader.P(iLogger, hashMap2, l07);
                    }
                }
                objectReader.F();
                debugMeta.f49241c = hashMap2;
                return debugMeta;
            case 8:
                return c(objectReader, iLogger);
            case 9:
                return io.sentry.protocol.e.valueOf(objectReader.W0().toUpperCase(Locale.ROOT));
            case 10:
                objectReader.D();
                Geo geo = new Geo();
                ConcurrentHashMap concurrentHashMap4 = null;
                while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                    String l08 = objectReader.l0();
                    l08.getClass();
                    switch (l08.hashCode()) {
                        case -934795532:
                            if (l08.equals("region")) {
                                c10 = 0;
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 3053931:
                            if (l08.equals("city")) {
                                c10 = 1;
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 1481071862:
                            if (l08.equals("country_code")) {
                                c10 = 2;
                                break;
                            }
                            c10 = 65535;
                            break;
                        default:
                            c10 = 65535;
                            break;
                    }
                    switch (c10) {
                        case 0:
                            geo.f49253c = objectReader.q1();
                            break;
                        case 1:
                            geo.f49251a = objectReader.q1();
                            break;
                        case 2:
                            geo.f49252b = objectReader.q1();
                            break;
                        default:
                            if (concurrentHashMap4 == null) {
                                concurrentHashMap4 = new ConcurrentHashMap();
                            }
                            objectReader.P(iLogger, concurrentHashMap4, l08);
                            break;
                    }
                }
                geo.f49254d = concurrentHashMap4;
                objectReader.F();
                return geo;
            case 11:
                return d(objectReader, iLogger);
            case 12:
                objectReader.D();
                Number number = null;
                String str = null;
                ConcurrentHashMap concurrentHashMap5 = null;
                while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                    String l09 = objectReader.l0();
                    l09.getClass();
                    if (l09.equals("unit")) {
                        str = objectReader.q1();
                    } else if (l09.equals(AppMeasurementSdk.ConditionalUserProperty.VALUE)) {
                        number = (Number) objectReader.W1();
                    } else {
                        if (concurrentHashMap5 == null) {
                            concurrentHashMap5 = new ConcurrentHashMap();
                        }
                        objectReader.P(iLogger, concurrentHashMap5, l09);
                    }
                }
                objectReader.F();
                if (number != null) {
                    j jVar = new j(str, number);
                    jVar.f49360c = concurrentHashMap5;
                    return jVar;
                }
                IllegalStateException illegalStateException = new IllegalStateException("Missing required field \"value\"");
                iLogger.j(SentryLevel.ERROR, "Missing required field \"value\"", illegalStateException);
                throw illegalStateException;
            case 13:
                k kVar = new k();
                objectReader.D();
                HashMap hashMap3 = null;
                while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                    String l010 = objectReader.l0();
                    l010.getClass();
                    switch (l010.hashCode()) {
                        case -1724546052:
                            if (l010.equals("description")) {
                                c11 = 0;
                                break;
                            }
                            c11 = 65535;
                            break;
                        case -268203253:
                            if (l010.equals("exception_id")) {
                                c11 = 1;
                                break;
                            }
                            c11 = 65535;
                            break;
                        case 3076010:
                            if (l010.equals("data")) {
                                c11 = 2;
                                break;
                            }
                            c11 = 65535;
                            break;
                        case 3347973:
                            if (l010.equals("meta")) {
                                c11 = 3;
                                break;
                            }
                            c11 = 65535;
                            break;
                        case 3575610:
                            if (l010.equals("type")) {
                                c11 = 4;
                                break;
                            }
                            c11 = 65535;
                            break;
                        case 692803388:
                            if (l010.equals("handled")) {
                                c11 = 5;
                                break;
                            }
                            c11 = 65535;
                            break;
                        case 989128517:
                            if (l010.equals("synthetic")) {
                                c11 = 6;
                                break;
                            }
                            c11 = 65535;
                            break;
                        case 1032012154:
                            if (l010.equals("is_exception_group")) {
                                c11 = 7;
                                break;
                            }
                            c11 = 65535;
                            break;
                        case 1297152568:
                            if (l010.equals("help_link")) {
                                c11 = '\b';
                                break;
                            }
                            c11 = 65535;
                            break;
                        case 2070327504:
                            if (l010.equals("parent_id")) {
                                c11 = '\t';
                                break;
                            }
                            c11 = 65535;
                            break;
                        default:
                            c11 = 65535;
                            break;
                    }
                    switch (c11) {
                        case 0:
                            kVar.f49362b = objectReader.q1();
                            break;
                        case 1:
                            kVar.f49368h = objectReader.c1();
                            break;
                        case 2:
                            kVar.f49366f = io.sentry.util.a.m((Map) objectReader.W1());
                            break;
                        case 3:
                            kVar.f49365e = io.sentry.util.a.m((Map) objectReader.W1());
                            break;
                        case 4:
                            kVar.f49361a = objectReader.q1();
                            break;
                        case 5:
                            kVar.f49364d = objectReader.u0();
                            break;
                        case 6:
                            kVar.f49367g = objectReader.u0();
                            break;
                        case 7:
                            kVar.f49370j = objectReader.u0();
                            break;
                        case '\b':
                            kVar.f49363c = objectReader.q1();
                            break;
                        case '\t':
                            kVar.f49369i = objectReader.c1();
                            break;
                        default:
                            if (hashMap3 == null) {
                                hashMap3 = new HashMap();
                            }
                            objectReader.P(iLogger, hashMap3, l010);
                            break;
                    }
                }
                objectReader.F();
                kVar.f49371k = hashMap3;
                return kVar;
            case 14:
                objectReader.D();
                Message message = new Message();
                ConcurrentHashMap concurrentHashMap6 = null;
                while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                    String l011 = objectReader.l0();
                    l011.getClass();
                    switch (l011.hashCode()) {
                        case -995427962:
                            if (l011.equals("params")) {
                                c12 = 0;
                                break;
                            }
                            c12 = 65535;
                            break;
                        case 954925063:
                            if (l011.equals("message")) {
                                c12 = 1;
                                break;
                            }
                            c12 = 65535;
                            break;
                        case 1811591356:
                            if (l011.equals("formatted")) {
                                c12 = 2;
                                break;
                            }
                            c12 = 65535;
                            break;
                        default:
                            c12 = 65535;
                            break;
                    }
                    switch (c12) {
                        case 0:
                            List list = (List) objectReader.W1();
                            if (list == null) {
                                break;
                            } else {
                                message.f49257c = list;
                                break;
                            }
                        case 1:
                            message.f49256b = objectReader.q1();
                            break;
                        case 2:
                            message.f49255a = objectReader.q1();
                            break;
                        default:
                            if (concurrentHashMap6 == null) {
                                concurrentHashMap6 = new ConcurrentHashMap();
                            }
                            objectReader.P(iLogger, concurrentHashMap6, l011);
                            break;
                    }
                }
                message.f49258d = concurrentHashMap6;
                objectReader.F();
                return message;
            case 15:
                return e(objectReader, iLogger);
            case 16:
                objectReader.D();
                Request request = new Request();
                ConcurrentHashMap concurrentHashMap7 = null;
                while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                    String l012 = objectReader.l0();
                    l012.getClass();
                    switch (l012.hashCode()) {
                        case -1650269616:
                            if (l012.equals("fragment")) {
                                c13 = 0;
                                break;
                            }
                            c13 = 65535;
                            break;
                        case -1077554975:
                            if (l012.equals("method")) {
                                c13 = 1;
                                break;
                            }
                            c13 = 65535;
                            break;
                        case 100589:
                            if (l012.equals("env")) {
                                c13 = 2;
                                break;
                            }
                            c13 = 65535;
                            break;
                        case 116079:
                            if (l012.equals("url")) {
                                c13 = 3;
                                break;
                            }
                            c13 = 65535;
                            break;
                        case 3076010:
                            if (l012.equals("data")) {
                                c13 = 4;
                                break;
                            }
                            c13 = 65535;
                            break;
                        case 106069776:
                            if (l012.equals("other")) {
                                c13 = 5;
                                break;
                            }
                            c13 = 65535;
                            break;
                        case 795307910:
                            if (l012.equals("headers")) {
                                c13 = 6;
                                break;
                            }
                            c13 = 65535;
                            break;
                        case 952189583:
                            if (l012.equals("cookies")) {
                                c13 = 7;
                                break;
                            }
                            c13 = 65535;
                            break;
                        case 1252988030:
                            if (l012.equals("body_size")) {
                                c13 = '\b';
                                break;
                            }
                            c13 = 65535;
                            break;
                        case 1595298664:
                            if (l012.equals("query_string")) {
                                c13 = '\t';
                                break;
                            }
                            c13 = 65535;
                            break;
                        case 1980646230:
                            if (l012.equals("api_target")) {
                                c13 = '\n';
                                break;
                            }
                            c13 = 65535;
                            break;
                        default:
                            c13 = 65535;
                            break;
                    }
                    switch (c13) {
                        case 0:
                            request.f49268j = objectReader.q1();
                            break;
                        case 1:
                            request.f49260b = objectReader.q1();
                            break;
                        case 2:
                            Map map = (Map) objectReader.W1();
                            if (map == null) {
                                break;
                            } else {
                                request.f49265g = io.sentry.util.a.m(map);
                                break;
                            }
                        case 3:
                            request.f49259a = objectReader.q1();
                            break;
                        case 4:
                            request.f49262d = objectReader.W1();
                            break;
                        case 5:
                            Map map2 = (Map) objectReader.W1();
                            if (map2 == null) {
                                break;
                            } else {
                                request.f49267i = io.sentry.util.a.m(map2);
                                break;
                            }
                        case 6:
                            Map map3 = (Map) objectReader.W1();
                            if (map3 == null) {
                                break;
                            } else {
                                request.f49264f = io.sentry.util.a.m(map3);
                                break;
                            }
                        case 7:
                            request.f49263e = objectReader.q1();
                            break;
                        case '\b':
                            request.f49266h = objectReader.i1();
                            break;
                        case '\t':
                            request.f49261c = objectReader.q1();
                            break;
                        case '\n':
                            request.f49269k = objectReader.q1();
                            break;
                        default:
                            if (concurrentHashMap7 == null) {
                                concurrentHashMap7 = new ConcurrentHashMap();
                            }
                            objectReader.P(iLogger, concurrentHashMap7, l012);
                            break;
                    }
                }
                request.f49270l = concurrentHashMap7;
                objectReader.F();
                return request;
            case 17:
                n nVar = new n();
                objectReader.D();
                HashMap hashMap4 = null;
                while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                    String l013 = objectReader.l0();
                    l013.getClass();
                    switch (l013.hashCode()) {
                        case 270207856:
                            if (l013.equals(HianalyticsBaseData.SDK_NAME)) {
                                c14 = 0;
                                break;
                            }
                            c14 = 65535;
                            break;
                        case 696101379:
                            if (l013.equals("version_patchlevel")) {
                                c14 = 1;
                                break;
                            }
                            c14 = 65535;
                            break;
                        case 1111241618:
                            if (l013.equals("version_major")) {
                                c14 = 2;
                                break;
                            }
                            c14 = 65535;
                            break;
                        case 1111483790:
                            if (l013.equals("version_minor")) {
                                c14 = 3;
                                break;
                            }
                            c14 = 65535;
                            break;
                        default:
                            c14 = 65535;
                            break;
                    }
                    switch (c14) {
                        case 0:
                            nVar.f49385a = objectReader.q1();
                            break;
                        case 1:
                            nVar.f49388d = objectReader.c1();
                            break;
                        case 2:
                            nVar.f49386b = objectReader.c1();
                            break;
                        case 3:
                            nVar.f49387c = objectReader.c1();
                            break;
                        default:
                            if (hashMap4 == null) {
                                hashMap4 = new HashMap();
                            }
                            objectReader.P(iLogger, hashMap4, l013);
                            break;
                    }
                }
                objectReader.F();
                nVar.f49389e = hashMap4;
                return nVar;
            case 18:
                SentryException sentryException = new SentryException();
                objectReader.D();
                HashMap hashMap5 = null;
                while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                    String l014 = objectReader.l0();
                    l014.getClass();
                    switch (l014.hashCode()) {
                        case -1562235024:
                            if (l014.equals(CrashHianalyticsData.THREAD_ID)) {
                                c15 = 0;
                                break;
                            }
                            c15 = 65535;
                            break;
                        case -1068784020:
                            if (l014.equals("module")) {
                                c15 = 1;
                                break;
                            }
                            c15 = 65535;
                            break;
                        case 3575610:
                            if (l014.equals("type")) {
                                c15 = 2;
                                break;
                            }
                            c15 = 65535;
                            break;
                        case 111972721:
                            if (l014.equals(AppMeasurementSdk.ConditionalUserProperty.VALUE)) {
                                c15 = 3;
                                break;
                            }
                            c15 = 65535;
                            break;
                        case 1225089881:
                            if (l014.equals("mechanism")) {
                                c15 = 4;
                                break;
                            }
                            c15 = 65535;
                            break;
                        case 2055832509:
                            if (l014.equals("stacktrace")) {
                                c15 = 5;
                                break;
                            }
                            c15 = 65535;
                            break;
                        default:
                            c15 = 65535;
                            break;
                    }
                    switch (c15) {
                        case 0:
                            sentryException.f49274d = objectReader.i1();
                            break;
                        case 1:
                            sentryException.f49273c = objectReader.q1();
                            break;
                        case 2:
                            sentryException.f49271a = objectReader.q1();
                            break;
                        case 3:
                            sentryException.f49272b = objectReader.q1();
                            break;
                        case 4:
                            sentryException.f49276f = (k) objectReader.C0(iLogger, new a(13));
                            break;
                        case 5:
                            sentryException.f49275e = (t) objectReader.C0(iLogger, new a(i11));
                            break;
                        default:
                            if (hashMap5 == null) {
                                hashMap5 = new HashMap();
                            }
                            objectReader.P(iLogger, hashMap5, l014);
                            break;
                    }
                }
                objectReader.F();
                sentryException.f49277g = hashMap5;
                return sentryException;
            case 19:
                objectReader.D();
                o oVar = new o();
                ConcurrentHashMap concurrentHashMap8 = null;
                while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                    String l015 = objectReader.l0();
                    l015.getClass();
                    switch (l015.hashCode()) {
                        case -339173787:
                            if (l015.equals("raw_description")) {
                                c16 = 0;
                                break;
                            }
                            c16 = 65535;
                            break;
                        case 3373707:
                            if (l015.equals("name")) {
                                c16 = 1;
                                break;
                            }
                            c16 = 65535;
                            break;
                        case 351608024:
                            if (l015.equals("version")) {
                                c16 = 2;
                                break;
                            }
                            c16 = 65535;
                            break;
                        default:
                            c16 = 65535;
                            break;
                    }
                    switch (c16) {
                        case 0:
                            oVar.f49392c = objectReader.q1();
                            break;
                        case 1:
                            oVar.f49390a = objectReader.q1();
                            break;
                        case 2:
                            oVar.f49391b = objectReader.q1();
                            break;
                        default:
                            if (concurrentHashMap8 == null) {
                                concurrentHashMap8 = new ConcurrentHashMap();
                            }
                            objectReader.P(iLogger, concurrentHashMap8, l015);
                            break;
                    }
                }
                oVar.f49393d = concurrentHashMap8;
                objectReader.F();
                return oVar;
            case 20:
                r rVar = new r();
                objectReader.D();
                ConcurrentHashMap concurrentHashMap9 = null;
                while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                    String l016 = objectReader.l0();
                    l016.getClass();
                    switch (l016.hashCode()) {
                        case -1641491184:
                            if (l016.equals("post_context")) {
                                c17 = 0;
                                break;
                            }
                            c17 = 65535;
                            break;
                        case -1443345323:
                            if (l016.equals("image_addr")) {
                                c17 = 1;
                                break;
                            }
                            c17 = 65535;
                            break;
                        case -1184392185:
                            if (l016.equals("in_app")) {
                                c17 = 2;
                                break;
                            }
                            c17 = 65535;
                            break;
                        case -1113875953:
                            if (l016.equals("raw_function")) {
                                c17 = 3;
                                break;
                            }
                            c17 = 65535;
                            break;
                        case -1102671691:
                            if (l016.equals("lineno")) {
                                c17 = 4;
                                break;
                            }
                            c17 = 65535;
                            break;
                        case -1068784020:
                            if (l016.equals("module")) {
                                c17 = 5;
                                break;
                            }
                            c17 = 65535;
                            break;
                        case -1052618729:
                            if (l016.equals("native")) {
                                c17 = 6;
                                break;
                            }
                            c17 = 65535;
                            break;
                        case -887523944:
                            if (l016.equals("symbol")) {
                                c17 = 7;
                                break;
                            }
                            c17 = 65535;
                            break;
                        case -807062458:
                            if (l016.equals("package")) {
                                c17 = '\b';
                                break;
                            }
                            c17 = 65535;
                            break;
                        case -734768633:
                            if (l016.equals("filename")) {
                                c17 = '\t';
                                break;
                            }
                            c17 = 65535;
                            break;
                        case -330260936:
                            if (l016.equals("symbol_addr")) {
                                c17 = '\n';
                                break;
                            }
                            c17 = 65535;
                            break;
                        case 3327275:
                            if (l016.equals("lock")) {
                                c17 = 11;
                                break;
                            }
                            c17 = 65535;
                            break;
                        case 3612204:
                            if (l016.equals("vars")) {
                                c17 = '\f';
                                break;
                            }
                            c17 = 65535;
                            break;
                        case 94842689:
                            if (l016.equals("colno")) {
                                c17 = '\r';
                                break;
                            }
                            c17 = 65535;
                            break;
                        case 410194178:
                            if (l016.equals("instruction_addr")) {
                                c17 = 14;
                                break;
                            }
                            c17 = 65535;
                            break;
                        case 822688787:
                            if (l016.equals("pre_context")) {
                                c17 = 15;
                                break;
                            }
                            c17 = 65535;
                            break;
                        case 868820273:
                            if (l016.equals("addr_mode")) {
                                c17 = 16;
                                break;
                            }
                            c17 = 65535;
                            break;
                        case 1116694660:
                            if (l016.equals("context_line")) {
                                c17 = 17;
                                break;
                            }
                            c17 = 65535;
                            break;
                        case 1380938712:
                            if (l016.equals("function")) {
                                c17 = 18;
                                break;
                            }
                            c17 = 65535;
                            break;
                        case 1713445842:
                            if (l016.equals("abs_path")) {
                                c17 = 19;
                                break;
                            }
                            c17 = 65535;
                            break;
                        case 1874684019:
                            if (l016.equals(SentryBaseEvent.JsonKeys.PLATFORM)) {
                                c17 = 20;
                                break;
                            }
                            c17 = 65535;
                            break;
                        default:
                            c17 = 65535;
                            break;
                    }
                    switch (c17) {
                        case 0:
                            rVar.f49419b = (List) objectReader.W1();
                            break;
                        case 1:
                            rVar.f49430o = objectReader.q1();
                            break;
                        case 2:
                            rVar.f49428k = objectReader.u0();
                            break;
                        case 3:
                            rVar.u = objectReader.q1();
                            break;
                        case 4:
                            rVar.f49424g = objectReader.c1();
                            break;
                        case 5:
                            rVar.f49423f = objectReader.q1();
                            break;
                        case 6:
                            rVar.m = objectReader.u0();
                            break;
                        case 7:
                            rVar.f49434s = objectReader.q1();
                            break;
                        case '\b':
                            rVar.f49429l = objectReader.q1();
                            break;
                        case '\t':
                            rVar.f49421d = objectReader.q1();
                            break;
                        case '\n':
                            rVar.f49431p = objectReader.q1();
                            break;
                        case 11:
                            rVar.f49436v = (C3856f1) objectReader.C0(iLogger, new C3898z0(i13));
                            break;
                        case '\f':
                            rVar.f49420c = (Map) objectReader.W1();
                            break;
                        case '\r':
                            rVar.f49425h = objectReader.c1();
                            break;
                        case 14:
                            rVar.f49432q = objectReader.q1();
                            break;
                        case 15:
                            rVar.f49418a = (List) objectReader.W1();
                            break;
                        case 16:
                            rVar.f49433r = objectReader.q1();
                            break;
                        case 17:
                            rVar.f49427j = objectReader.q1();
                            break;
                        case 18:
                            rVar.f49422e = objectReader.q1();
                            break;
                        case 19:
                            rVar.f49426i = objectReader.q1();
                            break;
                        case 20:
                            rVar.n = objectReader.q1();
                            break;
                        default:
                            if (concurrentHashMap9 == null) {
                                concurrentHashMap9 = new ConcurrentHashMap();
                            }
                            objectReader.P(iLogger, concurrentHashMap9, l016);
                            break;
                    }
                }
                rVar.f49435t = concurrentHashMap9;
                objectReader.F();
                return rVar;
            case 21:
                t tVar = new t();
                objectReader.D();
                ConcurrentHashMap concurrentHashMap10 = null;
                while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                    String l017 = objectReader.l0();
                    l017.getClass();
                    switch (l017.hashCode()) {
                        case -1266514778:
                            if (l017.equals("frames")) {
                                c18 = 0;
                                break;
                            }
                            c18 = 65535;
                            break;
                        case -1010705206:
                            if (l017.equals("instruction_addr_adjustment")) {
                                c18 = 1;
                                break;
                            }
                            c18 = 65535;
                            break;
                        case 78226992:
                            if (l017.equals("registers")) {
                                c18 = 2;
                                break;
                            }
                            c18 = 65535;
                            break;
                        case 284874180:
                            if (l017.equals("snapshot")) {
                                c18 = 3;
                                break;
                            }
                            c18 = 65535;
                            break;
                        default:
                            c18 = 65535;
                            break;
                    }
                    switch (c18) {
                        case 0:
                            tVar.f49437a = objectReader.f2(iLogger, new a(i10));
                            break;
                        case 1:
                            tVar.f49440d = (s) objectReader.C0(iLogger, new a(22));
                            break;
                        case 2:
                            tVar.f49438b = io.sentry.util.a.m((Map) objectReader.W1());
                            break;
                        case 3:
                            tVar.f49439c = objectReader.u0();
                            break;
                        default:
                            if (concurrentHashMap10 == null) {
                                concurrentHashMap10 = new ConcurrentHashMap();
                            }
                            objectReader.P(iLogger, concurrentHashMap10, l017);
                            break;
                    }
                }
                tVar.f49441e = concurrentHashMap10;
                objectReader.F();
                return tVar;
            case 22:
                return s.valueOf(objectReader.W0().toUpperCase(Locale.ROOT));
            case 23:
                u uVar = new u();
                objectReader.D();
                ConcurrentHashMap concurrentHashMap11 = null;
                while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                    String l018 = objectReader.l0();
                    l018.getClass();
                    switch (l018.hashCode()) {
                        case -1339353468:
                            if (l018.equals("daemon")) {
                                c19 = 0;
                                break;
                            }
                            c19 = 65535;
                            break;
                        case -1165461084:
                            if (l018.equals(RemoteMessageConst.Notification.PRIORITY)) {
                                c19 = 1;
                                break;
                            }
                            c19 = 65535;
                            break;
                        case -502917346:
                            if (l018.equals("held_locks")) {
                                c19 = 2;
                                break;
                            }
                            c19 = 65535;
                            break;
                        case 3355:
                            if (l018.equals(User.JsonKeys.ID)) {
                                c19 = 3;
                                break;
                            }
                            c19 = 65535;
                            break;
                        case 3343801:
                            if (l018.equals("main")) {
                                c19 = 4;
                                break;
                            }
                            c19 = 65535;
                            break;
                        case 3373707:
                            if (l018.equals("name")) {
                                c19 = 5;
                                break;
                            }
                            c19 = 65535;
                            break;
                        case 109757585:
                            if (l018.equals("state")) {
                                c19 = 6;
                                break;
                            }
                            c19 = 65535;
                            break;
                        case 1025385094:
                            if (l018.equals("crashed")) {
                                c19 = 7;
                                break;
                            }
                            c19 = 65535;
                            break;
                        case 1126940025:
                            if (l018.equals("current")) {
                                c19 = '\b';
                                break;
                            }
                            c19 = 65535;
                            break;
                        case 2055832509:
                            if (l018.equals("stacktrace")) {
                                c19 = '\t';
                                break;
                            }
                            c19 = 65535;
                            break;
                        default:
                            c19 = 65535;
                            break;
                    }
                    switch (c19) {
                        case 0:
                            uVar.f49448g = objectReader.u0();
                            break;
                        case 1:
                            uVar.f49443b = objectReader.c1();
                            break;
                        case 2:
                            HashMap t12 = objectReader.t1(iLogger, new C3898z0(i13));
                            if (t12 == null) {
                                break;
                            } else {
                                uVar.f49451j = new HashMap(t12);
                                break;
                            }
                        case 3:
                            uVar.f49442a = objectReader.i1();
                            break;
                        case 4:
                            uVar.f49449h = objectReader.u0();
                            break;
                        case 5:
                            uVar.f49444c = objectReader.q1();
                            break;
                        case 6:
                            uVar.f49445d = objectReader.q1();
                            break;
                        case 7:
                            uVar.f49446e = objectReader.u0();
                            break;
                        case '\b':
                            uVar.f49447f = objectReader.u0();
                            break;
                        case '\t':
                            uVar.f49450i = (t) objectReader.C0(iLogger, new a(i11));
                            break;
                        default:
                            if (concurrentHashMap11 == null) {
                                concurrentHashMap11 = new ConcurrentHashMap();
                            }
                            objectReader.P(iLogger, concurrentHashMap11, l018);
                            break;
                    }
                }
                uVar.f49452k = concurrentHashMap11;
                objectReader.F();
                return uVar;
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                objectReader.D();
                String str2 = null;
                ArrayList arrayList2 = null;
                HashMap hashMap6 = null;
                while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                    String l019 = objectReader.l0();
                    l019.getClass();
                    if (l019.equals("rendering_system")) {
                        str2 = objectReader.q1();
                    } else if (l019.equals("windows")) {
                        arrayList2 = objectReader.f2(iLogger, new a(25));
                    } else {
                        if (hashMap6 == null) {
                            hashMap6 = new HashMap();
                        }
                        objectReader.P(iLogger, hashMap6, l019);
                    }
                }
                objectReader.F();
                z zVar = new z(str2, arrayList2);
                zVar.f49459c = hashMap6;
                return zVar;
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                A a2 = new A();
                objectReader.D();
                HashMap hashMap7 = null;
                while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                    String l020 = objectReader.l0();
                    l020.getClass();
                    switch (l020.hashCode()) {
                        case -1784982718:
                            if (l020.equals("rendering_system")) {
                                c20 = 0;
                                break;
                            }
                            c20 = 65535;
                            break;
                        case -1618432855:
                            if (l020.equals("identifier")) {
                                c20 = 1;
                                break;
                            }
                            c20 = 65535;
                            break;
                        case -1221029593:
                            if (l020.equals(Param.HEIGHT)) {
                                c20 = 2;
                                break;
                            }
                            c20 = 65535;
                            break;
                        case 120:
                            if (l020.equals(Param.f34045X)) {
                                c20 = 3;
                                break;
                            }
                            c20 = 65535;
                            break;
                        case 121:
                            if (l020.equals(Param.f34046Y)) {
                                c20 = 4;
                                break;
                            }
                            c20 = 65535;
                            break;
                        case 114586:
                            if (l020.equals("tag")) {
                                c20 = 5;
                                break;
                            }
                            c20 = 65535;
                            break;
                        case 3575610:
                            if (l020.equals("type")) {
                                c20 = 6;
                                break;
                            }
                            c20 = 65535;
                            break;
                        case 92909918:
                            if (l020.equals(Param.ALPHA)) {
                                c20 = 7;
                                break;
                            }
                            c20 = 65535;
                            break;
                        case 113126854:
                            if (l020.equals(Param.WIDTH)) {
                                c20 = '\b';
                                break;
                            }
                            c20 = 65535;
                            break;
                        case 1659526655:
                            if (l020.equals("children")) {
                                c20 = '\t';
                                break;
                            }
                            c20 = 65535;
                            break;
                        case 1941332754:
                            if (l020.equals(RemoteMessageConst.Notification.VISIBILITY)) {
                                c20 = '\n';
                                break;
                            }
                            c20 = 65535;
                            break;
                        default:
                            c20 = 65535;
                            break;
                    }
                    switch (c20) {
                        case 0:
                            a2.f49225a = objectReader.q1();
                            break;
                        case 1:
                            a2.f49227c = objectReader.q1();
                            break;
                        case 2:
                            a2.f49230f = objectReader.k0();
                            break;
                        case 3:
                            a2.f49231g = objectReader.k0();
                            break;
                        case 4:
                            a2.f49232h = objectReader.k0();
                            break;
                        case 5:
                            a2.f49228d = objectReader.q1();
                            break;
                        case 6:
                            a2.f49226b = objectReader.q1();
                            break;
                        case 7:
                            a2.f49234j = objectReader.k0();
                            break;
                        case '\b':
                            a2.f49229e = objectReader.k0();
                            break;
                        case '\t':
                            a2.f49235k = objectReader.f2(iLogger, this);
                            break;
                        case '\n':
                            a2.f49233i = objectReader.q1();
                            break;
                        default:
                            if (hashMap7 == null) {
                                hashMap7 = new HashMap();
                            }
                            objectReader.P(iLogger, hashMap7, l020);
                            break;
                    }
                }
                objectReader.F();
                a2.f49236l = hashMap7;
                return a2;
            default:
                return RRWebEventType.values()[objectReader.nextInt()];
        }
    }
}
