package io.sentry.util;

import com.adjust.sdk.Constants;
import com.google.firebase.messaging.ServiceStarter;
import java.util.Arrays;

/* loaded from: classes4.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public static final Hi.g f49593a;

    /* renamed from: b, reason: collision with root package name */
    public static final Hi.g f49594b;

    static {
        Arrays.asList("X-FORWARDED-FOR", "AUTHORIZATION", "COOKIE", "SET-COOKIE", "X-API-KEY", "X-REAL-IP", "REMOTE-ADDR", "FORWARDED", "PROXY-AUTHORIZATION", "X-CSRF-TOKEN", "X-CSRFTOKEN", "X-XSRF-TOKEN");
        Arrays.asList("JSESSIONID", "JSESSIONIDSSO", "JSSOSESSIONID", "SESSIONID", "SID", "CSRFTOKEN", "XSRF-TOKEN");
        f49593a = new Hi.g(Constants.MINIMAL_ERROR_STATUS_CODE, 499, 6);
        f49594b = new Hi.g(ServiceStarter.ERROR_UNKNOWN, 599, 6);
    }

    public static boolean a(int i10) {
        Hi.g gVar = f49593a;
        return i10 >= gVar.f6663b && i10 <= gVar.f6664c;
    }

    public static boolean b(int i10) {
        Hi.g gVar = f49594b;
        return i10 >= gVar.f6663b && i10 <= gVar.f6664c;
    }
}
