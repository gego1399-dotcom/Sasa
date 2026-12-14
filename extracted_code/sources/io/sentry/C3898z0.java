package io.sentry;

import com.adjust.sdk.Constants;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.huawei.hms.adapter.internal.CommonCode;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.oppwa.mobile.connect.BuildConfig;
import io.sentry.SentryBaseEvent;
import io.sentry.protocol.User;
import java.io.File;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: io.sentry.z0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3898z0 implements E {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49703a;

    public /* synthetic */ C3898z0(int i10) {
        this.f49703a = i10;
    }

    public static G0 a(ObjectReader objectReader, ILogger iLogger) {
        String l02;
        objectReader.D();
        G0 g02 = new G0();
        g02.f47828c = false;
        ConcurrentHashMap concurrentHashMap = null;
        g02.f47829d = null;
        g02.f47826a = false;
        g02.f47827b = null;
        g02.f47834i = false;
        g02.f47830e = null;
        g02.f47831f = false;
        g02.f47832g = false;
        g02.m = ProfileLifecycle.MANUAL;
        g02.f47833h = 0;
        g02.f47835j = true;
        g02.f47836k = false;
        g02.f47837l = true;
        while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
            l02 = objectReader.l0();
            l02.getClass();
            switch (l02) {
                case "is_enable_app_start_profiling":
                    Boolean u02 = objectReader.u0();
                    if (u02 == null) {
                        break;
                    } else {
                        g02.f47835j = u02.booleanValue();
                        break;
                    }
                case "trace_sampled":
                    Boolean u03 = objectReader.u0();
                    if (u03 == null) {
                        break;
                    } else {
                        g02.f47828c = u03.booleanValue();
                        break;
                    }
                case "profiling_traces_dir_path":
                    String q12 = objectReader.q1();
                    if (q12 == null) {
                        break;
                    } else {
                        g02.f47830e = q12;
                        break;
                    }
                case "is_continuous_profiling_enabled":
                    Boolean u04 = objectReader.u0();
                    if (u04 == null) {
                        break;
                    } else {
                        g02.f47832g = u04.booleanValue();
                        break;
                    }
                case "is_profiling_enabled":
                    Boolean u05 = objectReader.u0();
                    if (u05 == null) {
                        break;
                    } else {
                        g02.f47831f = u05.booleanValue();
                        break;
                    }
                case "is_start_profiler_on_app_start":
                    Boolean u06 = objectReader.u0();
                    if (u06 == null) {
                        break;
                    } else {
                        g02.f47836k = u06.booleanValue();
                        break;
                    }
                case "profile_sampled":
                    Boolean u07 = objectReader.u0();
                    if (u07 == null) {
                        break;
                    } else {
                        g02.f47826a = u07.booleanValue();
                        break;
                    }
                case "profile_lifecycle":
                    String q13 = objectReader.q1();
                    if (q13 == null) {
                        break;
                    } else {
                        try {
                            g02.m = ProfileLifecycle.valueOf(q13);
                            break;
                        } catch (IllegalArgumentException unused) {
                            iLogger.n(SentryLevel.ERROR, "Error when deserializing ProfileLifecycle: ".concat(q13), new Object[0]);
                            break;
                        }
                    }
                case "continuous_profile_sampled":
                    Boolean u08 = objectReader.u0();
                    if (u08 == null) {
                        break;
                    } else {
                        g02.f47834i = u08.booleanValue();
                        break;
                    }
                case "profiling_traces_hz":
                    Integer c12 = objectReader.c1();
                    if (c12 == null) {
                        break;
                    } else {
                        g02.f47833h = c12.intValue();
                        break;
                    }
                case "trace_sample_rate":
                    Double k02 = objectReader.k0();
                    if (k02 == null) {
                        break;
                    } else {
                        g02.f47829d = k02;
                        break;
                    }
                case "enable_legacy_profiling":
                    Boolean u09 = objectReader.u0();
                    if (u09 == null) {
                        break;
                    } else {
                        g02.f47837l = u09.booleanValue();
                        break;
                    }
                case "profile_sample_rate":
                    Double k03 = objectReader.k0();
                    if (k03 == null) {
                        break;
                    } else {
                        g02.f47827b = k03;
                        break;
                    }
                default:
                    if (concurrentHashMap == null) {
                        concurrentHashMap = new ConcurrentHashMap();
                    }
                    objectReader.P(iLogger, concurrentHashMap, l02);
                    break;
            }
        }
        g02.n = concurrentHashMap;
        objectReader.F();
        return g02;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // io.sentry.E
    public final Object deserialize(ObjectReader objectReader, ILogger iLogger) {
        char c2;
        char c4;
        char c10;
        char c11;
        int i10 = this.f49703a;
        C3878p0 c3878p0 = C3878p0.f49215a;
        int i11 = 4;
        int i12 = 2;
        switch (i10) {
            case 0:
                objectReader.D();
                ProfilingTraceData profilingTraceData = new ProfilingTraceData(new File("dummy"), new Date(), new ArrayList(), "", c3878p0.g().toString(), c3878p0.r().f49704a.toString(), "0", 0, "", new CallableC3891w(1), null, null, null, null, null, null, null, null, Constants.NORMAL, new HashMap());
                ConcurrentHashMap concurrentHashMap = null;
                while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                    String l02 = objectReader.l0();
                    l02.getClass();
                    switch (l02.hashCode()) {
                        case -2133529830:
                            if (l02.equals("device_manufacturer")) {
                                c2 = 0;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case -1981468849:
                            if (l02.equals("android_api_level")) {
                                c2 = 1;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case -1430655860:
                            if (l02.equals("build_id")) {
                                c2 = 2;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case -1172160413:
                            if (l02.equals("device_locale")) {
                                c2 = 3;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case -1102636175:
                            if (l02.equals("profile_id")) {
                                c2 = 4;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case -716656436:
                            if (l02.equals("device_os_build_number")) {
                                c2 = 5;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case -591076352:
                            if (l02.equals("device_model")) {
                                c2 = 6;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case -512511455:
                            if (l02.equals("device_is_emulator")) {
                                c2 = 7;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case -478065584:
                            if (l02.equals("duration_ns")) {
                                c2 = '\b';
                                break;
                            }
                            c2 = 65535;
                            break;
                        case -362243017:
                            if (l02.equals("measurements")) {
                                c2 = '\t';
                                break;
                            }
                            c2 = 65535;
                            break;
                        case -332426004:
                            if (l02.equals("device_physical_memory_bytes")) {
                                c2 = '\n';
                                break;
                            }
                            c2 = 65535;
                            break;
                        case -212264198:
                            if (l02.equals("device_cpu_frequencies")) {
                                c2 = 11;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case -102985484:
                            if (l02.equals("version_code")) {
                                c2 = '\f';
                                break;
                            }
                            c2 = 65535;
                            break;
                        case -102670958:
                            if (l02.equals("version_name")) {
                                c2 = '\r';
                                break;
                            }
                            c2 = 65535;
                            break;
                        case -85904877:
                            if (l02.equals(SentryBaseEvent.JsonKeys.ENVIRONMENT)) {
                                c2 = 14;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 55126294:
                            if (l02.equals("timestamp")) {
                                c2 = 15;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 508853068:
                            if (l02.equals("transaction_name")) {
                                c2 = 16;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 796476189:
                            if (l02.equals("device_os_name")) {
                                c2 = 17;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 839674195:
                            if (l02.equals("architecture")) {
                                c2 = 18;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 1010584092:
                            if (l02.equals(CommonCode.MapKey.TRANSACTION_ID)) {
                                c2 = 19;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 1052553990:
                            if (l02.equals("device_os_version")) {
                                c2 = 20;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 1163928186:
                            if (l02.equals("truncation_reason")) {
                                c2 = 21;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 1270300245:
                            if (l02.equals("trace_id")) {
                                c2 = 22;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 1874684019:
                            if (l02.equals(SentryBaseEvent.JsonKeys.PLATFORM)) {
                                c2 = 23;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 1953158756:
                            if (l02.equals("sampled_profile")) {
                                c2 = 24;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 1954122069:
                            if (l02.equals("transactions")) {
                                c2 = 25;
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
                            String q12 = objectReader.q1();
                            if (q12 != null) {
                                profilingTraceData.f47890e = q12;
                                break;
                            } else {
                                continue;
                            }
                        case 1:
                            Integer c12 = objectReader.c1();
                            if (c12 != null) {
                                profilingTraceData.f47888c = c12.intValue();
                                break;
                            } else {
                                continue;
                            }
                        case 2:
                            String q13 = objectReader.q1();
                            if (q13 != null) {
                                profilingTraceData.f47898o = q13;
                                break;
                            } else {
                                continue;
                            }
                        case 3:
                            String q14 = objectReader.q1();
                            if (q14 != null) {
                                profilingTraceData.f47889d = q14;
                                break;
                            } else {
                                continue;
                            }
                        case 4:
                            String q15 = objectReader.q1();
                            if (q15 != null) {
                                profilingTraceData.f47905w = q15;
                                break;
                            } else {
                                continue;
                            }
                        case 5:
                            String q16 = objectReader.q1();
                            if (q16 != null) {
                                profilingTraceData.f47892g = q16;
                                break;
                            } else {
                                continue;
                            }
                        case 6:
                            String q17 = objectReader.q1();
                            if (q17 != null) {
                                profilingTraceData.f47891f = q17;
                                break;
                            } else {
                                continue;
                            }
                        case 7:
                            Boolean u02 = objectReader.u0();
                            if (u02 != null) {
                                profilingTraceData.f47895j = u02.booleanValue();
                                break;
                            } else {
                                continue;
                            }
                        case '\b':
                            String q18 = objectReader.q1();
                            if (q18 != null) {
                                profilingTraceData.f47901r = q18;
                                break;
                            } else {
                                continue;
                            }
                        case '\t':
                            HashMap t12 = objectReader.t1(iLogger, new io.sentry.clientreport.a(1));
                            if (t12 != null) {
                                profilingTraceData.f47883A.putAll(t12);
                                break;
                            } else {
                                continue;
                            }
                        case '\n':
                            String q19 = objectReader.q1();
                            if (q19 != null) {
                                profilingTraceData.m = q19;
                                break;
                            }
                            break;
                        case 11:
                            List list = (List) objectReader.W1();
                            if (list != null) {
                                profilingTraceData.f47897l = list;
                                break;
                            }
                            break;
                        case '\f':
                            String q110 = objectReader.q1();
                            if (q110 != null) {
                                profilingTraceData.f47902s = q110;
                                break;
                            }
                            break;
                        case '\r':
                            String q111 = objectReader.q1();
                            if (q111 != null) {
                                profilingTraceData.f47903t = q111;
                                break;
                            }
                            break;
                        case 14:
                            String q112 = objectReader.q1();
                            if (q112 != null) {
                                profilingTraceData.f47906x = q112;
                                break;
                            }
                            break;
                        case 15:
                            Date q02 = objectReader.q0(iLogger);
                            if (q02 != null) {
                                profilingTraceData.f47908z = q02;
                                break;
                            }
                            break;
                        case 16:
                            String q113 = objectReader.q1();
                            if (q113 != null) {
                                profilingTraceData.f47900q = q113;
                                break;
                            }
                            break;
                        case 17:
                            String q114 = objectReader.q1();
                            if (q114 != null) {
                                profilingTraceData.f47893h = q114;
                                break;
                            }
                            break;
                        case 18:
                            String q115 = objectReader.q1();
                            if (q115 != null) {
                                profilingTraceData.f47896k = q115;
                                break;
                            }
                            break;
                        case 19:
                            String q116 = objectReader.q1();
                            if (q116 != null) {
                                profilingTraceData.u = q116;
                                break;
                            }
                            break;
                        case 20:
                            String q117 = objectReader.q1();
                            if (q117 != null) {
                                profilingTraceData.f47894i = q117;
                                break;
                            }
                            break;
                        case 21:
                            String q118 = objectReader.q1();
                            if (q118 != null) {
                                profilingTraceData.f47907y = q118;
                                break;
                            }
                            break;
                        case 22:
                            String q119 = objectReader.q1();
                            if (q119 != null) {
                                profilingTraceData.f47904v = q119;
                                break;
                            }
                            break;
                        case 23:
                            String q120 = objectReader.q1();
                            if (q120 != null) {
                                profilingTraceData.n = q120;
                                break;
                            }
                            break;
                        case BuildConfig.MIN_SDK_VERSION /* 24 */:
                            String q121 = objectReader.q1();
                            if (q121 != null) {
                                profilingTraceData.f47884B = q121;
                                break;
                            }
                            break;
                        case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                            ArrayList f22 = objectReader.f2(iLogger, new C3898z0(1));
                            if (f22 != null) {
                                profilingTraceData.f47899p.addAll(f22);
                                break;
                            }
                            break;
                        default:
                            if (concurrentHashMap == null) {
                                concurrentHashMap = new ConcurrentHashMap();
                            }
                            objectReader.P(iLogger, concurrentHashMap, l02);
                            break;
                    }
                }
                profilingTraceData.f47885C = concurrentHashMap;
                objectReader.F();
                return profilingTraceData;
            case 1:
                objectReader.D();
                A0 a02 = new A0(c3878p0, 0L, 0L);
                ConcurrentHashMap concurrentHashMap2 = null;
                while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                    String l03 = objectReader.l0();
                    l03.getClass();
                    switch (l03.hashCode()) {
                        case -112372011:
                            if (l03.equals("relative_start_ns")) {
                                c4 = 0;
                                break;
                            }
                            c4 = 65535;
                            break;
                        case -84607876:
                            if (l03.equals("relative_end_ns")) {
                                c4 = 1;
                                break;
                            }
                            c4 = 65535;
                            break;
                        case 3355:
                            if (l03.equals(User.JsonKeys.ID)) {
                                c4 = 2;
                                break;
                            }
                            c4 = 65535;
                            break;
                        case 3373707:
                            if (l03.equals("name")) {
                                c4 = 3;
                                break;
                            }
                            c4 = 65535;
                            break;
                        case 1270300245:
                            if (l03.equals("trace_id")) {
                                c4 = 4;
                                break;
                            }
                            c4 = 65535;
                            break;
                        case 1566648660:
                            if (l03.equals("relative_cpu_end_ms")) {
                                c4 = 5;
                                break;
                            }
                            c4 = 65535;
                            break;
                        case 1902256621:
                            if (l03.equals("relative_cpu_start_ms")) {
                                c4 = 6;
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
                            Long i13 = objectReader.i1();
                            if (i13 == null) {
                                break;
                            } else {
                                a02.f47739d = i13;
                                break;
                            }
                        case 1:
                            Long i14 = objectReader.i1();
                            if (i14 == null) {
                                break;
                            } else {
                                a02.f47740e = i14;
                                break;
                            }
                        case 2:
                            String q122 = objectReader.q1();
                            if (q122 == null) {
                                break;
                            } else {
                                a02.f47736a = q122;
                                break;
                            }
                        case 3:
                            String q123 = objectReader.q1();
                            if (q123 == null) {
                                break;
                            } else {
                                a02.f47738c = q123;
                                break;
                            }
                        case 4:
                            String q124 = objectReader.q1();
                            if (q124 == null) {
                                break;
                            } else {
                                a02.f47737b = q124;
                                break;
                            }
                        case 5:
                            Long i15 = objectReader.i1();
                            if (i15 == null) {
                                break;
                            } else {
                                a02.f47742g = i15;
                                break;
                            }
                        case 6:
                            Long i16 = objectReader.i1();
                            if (i16 == null) {
                                break;
                            } else {
                                a02.f47741f = i16;
                                break;
                            }
                        default:
                            if (concurrentHashMap2 == null) {
                                concurrentHashMap2 = new ConcurrentHashMap();
                            }
                            objectReader.P(iLogger, concurrentHashMap2, l03);
                            break;
                    }
                }
                a02.f47743h = concurrentHashMap2;
                objectReader.F();
                return a02;
            case 2:
                return a(objectReader, iLogger);
            case 3:
                objectReader.D();
                int i17 = 0;
                EnumC3853e1 enumC3853e1 = null;
                String str = null;
                String str2 = null;
                String str3 = null;
                Integer num = null;
                HashMap hashMap = null;
                String str4 = null;
                Integer num2 = null;
                while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                    String l04 = objectReader.l0();
                    l04.getClass();
                    switch (l04.hashCode()) {
                        case -1966910237:
                            if (l04.equals("item_count")) {
                                c10 = 0;
                                break;
                            }
                            c10 = 65535;
                            break;
                        case -1322499488:
                            if (l04.equals("meta_length")) {
                                c10 = 1;
                                break;
                            }
                            c10 = 65535;
                            break;
                        case -1106363674:
                            if (l04.equals("length")) {
                                c10 = 2;
                                break;
                            }
                            c10 = 65535;
                            break;
                        case -734768633:
                            if (l04.equals("filename")) {
                                c10 = 3;
                                break;
                            }
                            c10 = 65535;
                            break;
                        case -672977706:
                            if (l04.equals("attachment_type")) {
                                c10 = 4;
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 3575610:
                            if (l04.equals("type")) {
                                c10 = 5;
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 831846208:
                            if (l04.equals("content_type")) {
                                c10 = 6;
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 1874684019:
                            if (l04.equals(SentryBaseEvent.JsonKeys.PLATFORM)) {
                                c10 = 7;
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
                            num2 = objectReader.c1();
                            break;
                        case 1:
                            num = objectReader.c1();
                            break;
                        case 2:
                            i17 = objectReader.nextInt();
                            break;
                        case 3:
                            str2 = objectReader.q1();
                            break;
                        case 4:
                            str3 = objectReader.q1();
                            break;
                        case 5:
                            enumC3853e1 = (EnumC3853e1) objectReader.C0(iLogger, new C3898z0(i11));
                            break;
                        case 6:
                            str = objectReader.q1();
                            break;
                        case 7:
                            str4 = objectReader.q1();
                            break;
                        default:
                            if (hashMap == null) {
                                hashMap = new HashMap();
                            }
                            objectReader.P(iLogger, hashMap, l04);
                            break;
                    }
                }
                if (enumC3853e1 == null) {
                    IllegalStateException illegalStateException = new IllegalStateException("Missing required field \"type\"");
                    iLogger.j(SentryLevel.ERROR, "Missing required field \"type\"", illegalStateException);
                    throw illegalStateException;
                }
                W0 w02 = new W0(enumC3853e1, i17, null, str, str2, str3, str4, num2, num != null ? new Od.n(i12, num) : null);
                w02.f48060j = hashMap;
                objectReader.F();
                return w02;
            case 4:
                return EnumC3853e1.valueOfLabel(objectReader.W0().toLowerCase(Locale.ROOT));
            case 5:
                C3856f1 c3856f1 = new C3856f1();
                objectReader.D();
                ConcurrentHashMap concurrentHashMap3 = null;
                while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                    String l05 = objectReader.l0();
                    l05.getClass();
                    switch (l05.hashCode()) {
                        case -1877165340:
                            if (l05.equals("package_name")) {
                                c11 = 0;
                                break;
                            }
                            c11 = 65535;
                            break;
                        case -1562235024:
                            if (l05.equals(CrashHianalyticsData.THREAD_ID)) {
                                c11 = 1;
                                break;
                            }
                            c11 = 65535;
                            break;
                        case -1147692044:
                            if (l05.equals("address")) {
                                c11 = 2;
                                break;
                            }
                            c11 = 65535;
                            break;
                        case -290474766:
                            if (l05.equals("class_name")) {
                                c11 = 3;
                                break;
                            }
                            c11 = 65535;
                            break;
                        case 3575610:
                            if (l05.equals("type")) {
                                c11 = 4;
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
                            c3856f1.f49093c = objectReader.q1();
                            break;
                        case 1:
                            c3856f1.f49095e = objectReader.i1();
                            break;
                        case 2:
                            c3856f1.f49092b = objectReader.q1();
                            break;
                        case 3:
                            c3856f1.f49094d = objectReader.q1();
                            break;
                        case 4:
                            c3856f1.f49091a = objectReader.nextInt();
                            break;
                        default:
                            if (concurrentHashMap3 == null) {
                                concurrentHashMap3 = new ConcurrentHashMap();
                            }
                            objectReader.P(iLogger, concurrentHashMap3, l05);
                            break;
                    }
                }
                c3856f1.f49096f = concurrentHashMap3;
                objectReader.F();
                return c3856f1;
            case 6:
                objectReader.D();
                ArrayList arrayList = null;
                HashMap hashMap2 = null;
                while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                    String l06 = objectReader.l0();
                    l06.getClass();
                    if (l06.equals("items")) {
                        arrayList = objectReader.f2(iLogger, new C3859g1());
                    } else {
                        if (hashMap2 == null) {
                            hashMap2 = new HashMap();
                        }
                        objectReader.P(iLogger, hashMap2, l06);
                    }
                }
                objectReader.F();
                if (arrayList != null) {
                    j1 j1Var = new j1(arrayList);
                    j1Var.f49177b = hashMap2;
                    return j1Var;
                }
                IllegalStateException illegalStateException2 = new IllegalStateException("Missing required field \"items\"");
                iLogger.j(SentryLevel.ERROR, "Missing required field \"items\"", illegalStateException2);
                throw illegalStateException2;
            case 7:
                objectReader.D();
                ArrayList arrayList2 = null;
                HashMap hashMap3 = null;
                while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                    String l07 = objectReader.l0();
                    l07.getClass();
                    if (l07.equals("items")) {
                        arrayList2 = objectReader.f2(iLogger, new n1());
                    } else {
                        if (hashMap3 == null) {
                            hashMap3 = new HashMap();
                        }
                        objectReader.P(iLogger, hashMap3, l07);
                    }
                }
                objectReader.F();
                if (arrayList2 != null) {
                    o1 o1Var = new o1(arrayList2);
                    o1Var.f49210b = hashMap3;
                    return o1Var;
                }
                IllegalStateException illegalStateException3 = new IllegalStateException("Missing required field \"items\"");
                iLogger.j(SentryLevel.ERROR, "Missing required field \"items\"", illegalStateException3);
                throw illegalStateException3;
            case 8:
                return new SpanId(objectReader.W0());
            default:
                return B1.valueOf(objectReader.W0().toUpperCase(Locale.ROOT));
        }
    }
}
