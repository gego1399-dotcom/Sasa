package io.sentry;

import com.huawei.hms.flutter.map.constants.Param;
import io.sentry.SentryBaseEvent;
import io.sentry.Session;
import io.sentry.protocol.User;
import java.util.Date;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public final class w1 implements E {
    public static IllegalStateException a(String str, ILogger iLogger) {
        String m = A.B.m("Missing required field \"", str, "\"");
        IllegalStateException illegalStateException = new IllegalStateException(m);
        iLogger.j(SentryLevel.ERROR, m, illegalStateException);
        return illegalStateException;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // io.sentry.E
    public final Object deserialize(ObjectReader objectReader, ILogger iLogger) {
        char c2;
        boolean z5;
        objectReader.D();
        Integer num = null;
        ConcurrentHashMap concurrentHashMap = null;
        Session.State state = null;
        Date date = null;
        Date date2 = null;
        String str = null;
        String str2 = null;
        Boolean bool = null;
        Long l10 = null;
        Double d7 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        while (true) {
            Integer num2 = num;
            ConcurrentHashMap concurrentHashMap2 = concurrentHashMap;
            Session.State state2 = state;
            Date date3 = date;
            Date date4 = date2;
            if (objectReader.peek() != io.sentry.vendor.gson.stream.b.NAME) {
                if (state2 == null) {
                    throw a("status", iLogger);
                }
                if (date3 == null) {
                    throw a("started", iLogger);
                }
                if (num2 == null) {
                    throw a("errors", iLogger);
                }
                if (str6 == null) {
                    throw a("release", iLogger);
                }
                Session session = new Session(state2, date3, date4, num2.intValue(), str, str2, bool, l10, d7, str3, str4, str5, str6, str7);
                session.f47992p = concurrentHashMap2;
                objectReader.F();
                return session;
            }
            String l02 = objectReader.l0();
            l02.getClass();
            switch (l02.hashCode()) {
                case -1992012396:
                    if (l02.equals(Param.DURATION)) {
                        c2 = 0;
                        break;
                    }
                    c2 = 65535;
                    break;
                case -1897185151:
                    if (l02.equals("started")) {
                        c2 = 1;
                        break;
                    }
                    c2 = 65535;
                    break;
                case -1294635157:
                    if (l02.equals("errors")) {
                        c2 = 2;
                        break;
                    }
                    c2 = 65535;
                    break;
                case -892481550:
                    if (l02.equals("status")) {
                        c2 = 3;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 99455:
                    if (l02.equals("did")) {
                        c2 = 4;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 113759:
                    if (l02.equals("seq")) {
                        c2 = 5;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 113870:
                    if (l02.equals("sid")) {
                        c2 = 6;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 3237136:
                    if (l02.equals("init")) {
                        c2 = 7;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 55126294:
                    if (l02.equals("timestamp")) {
                        c2 = '\b';
                        break;
                    }
                    c2 = 65535;
                    break;
                case 93152418:
                    if (l02.equals("attrs")) {
                        c2 = '\t';
                        break;
                    }
                    c2 = 65535;
                    break;
                case 213717026:
                    if (l02.equals("abnormal_mechanism")) {
                        c2 = '\n';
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
                    d7 = objectReader.k0();
                    num = num2;
                    concurrentHashMap = concurrentHashMap2;
                    state = state2;
                    date = date3;
                    date2 = date4;
                    break;
                case 1:
                    date = objectReader.q0(iLogger);
                    num = num2;
                    concurrentHashMap = concurrentHashMap2;
                    state = state2;
                    date2 = date4;
                    break;
                case 2:
                    num = objectReader.c1();
                    concurrentHashMap = concurrentHashMap2;
                    state = state2;
                    date = date3;
                    date2 = date4;
                    break;
                case 3:
                    String a2 = io.sentry.util.p.a(objectReader.q1());
                    if (a2 != null) {
                        state = Session.State.valueOf(a2);
                        num = num2;
                        concurrentHashMap = concurrentHashMap2;
                        date = date3;
                        date2 = date4;
                        break;
                    }
                    num = num2;
                    concurrentHashMap = concurrentHashMap2;
                    state = state2;
                    date = date3;
                    date2 = date4;
                case 4:
                    str = objectReader.q1();
                    num = num2;
                    concurrentHashMap = concurrentHashMap2;
                    state = state2;
                    date = date3;
                    date2 = date4;
                    break;
                case 5:
                    l10 = objectReader.i1();
                    num = num2;
                    concurrentHashMap = concurrentHashMap2;
                    state = state2;
                    date = date3;
                    date2 = date4;
                    break;
                case 6:
                    String q12 = objectReader.q1();
                    if (q12 == null || !(q12.length() == 36 || q12.length() == 32)) {
                        iLogger.n(SentryLevel.ERROR, "%s sid is not valid.", q12);
                    } else {
                        str2 = q12;
                    }
                    num = num2;
                    concurrentHashMap = concurrentHashMap2;
                    state = state2;
                    date = date3;
                    date2 = date4;
                    break;
                case 7:
                    bool = objectReader.u0();
                    num = num2;
                    concurrentHashMap = concurrentHashMap2;
                    state = state2;
                    date = date3;
                    date2 = date4;
                    break;
                case '\b':
                    date2 = objectReader.q0(iLogger);
                    num = num2;
                    concurrentHashMap = concurrentHashMap2;
                    state = state2;
                    date = date3;
                    break;
                case '\t':
                    objectReader.D();
                    while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                        String l03 = objectReader.l0();
                        l03.getClass();
                        switch (l03.hashCode()) {
                            case -85904877:
                                if (l03.equals(SentryBaseEvent.JsonKeys.ENVIRONMENT)) {
                                    z5 = false;
                                    break;
                                }
                                z5 = -1;
                                break;
                            case 1090594823:
                                if (l03.equals("release")) {
                                    z5 = true;
                                    break;
                                }
                                z5 = -1;
                                break;
                            case 1480014044:
                                if (l03.equals(User.JsonKeys.IP_ADDRESS)) {
                                    z5 = 2;
                                    break;
                                }
                                z5 = -1;
                                break;
                            case 1917799825:
                                if (l03.equals("user_agent")) {
                                    z5 = 3;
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
                                str5 = objectReader.q1();
                                break;
                            case true:
                                str6 = objectReader.q1();
                                break;
                            case true:
                                str3 = objectReader.q1();
                                break;
                            case true:
                                str4 = objectReader.q1();
                                break;
                            default:
                                objectReader.N();
                                break;
                        }
                    }
                    objectReader.F();
                    num = num2;
                    concurrentHashMap = concurrentHashMap2;
                    state = state2;
                    date = date3;
                    date2 = date4;
                    break;
                case '\n':
                    str7 = objectReader.q1();
                    num = num2;
                    concurrentHashMap = concurrentHashMap2;
                    state = state2;
                    date = date3;
                    date2 = date4;
                    break;
                default:
                    concurrentHashMap = concurrentHashMap2 == null ? new ConcurrentHashMap() : concurrentHashMap2;
                    objectReader.P(iLogger, concurrentHashMap, l02);
                    num = num2;
                    state = state2;
                    date = date3;
                    date2 = date4;
                    break;
            }
        }
    }
}
