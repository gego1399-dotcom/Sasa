package com.google.android.gms.internal.auth;

import android.util.Base64;

/* loaded from: classes3.dex */
public final class S0 implements R0 {

    /* renamed from: a, reason: collision with root package name */
    public static final B f29383a;

    /* renamed from: b, reason: collision with root package name */
    public static final B f29384b;

    static {
        Dc.c cVar = new Dc.c(A.a(), true, true);
        Double valueOf = Double.valueOf(0.0d);
        new B(cVar, "getTokenRefactor__account_data_service_sample_percentage", valueOf, 2);
        cVar.n("getTokenRefactor__account_data_service_tokenAPI_usable", true);
        cVar.m(20L, "getTokenRefactor__account_manager_timeout_seconds");
        cVar.m(0L, "getTokenRefactor__android_id_shift");
        try {
            f29383a = new B(cVar, "getTokenRefactor__blocked_packages", M0.j(Base64.decode("ChNjb20uYW5kcm9pZC52ZW5kaW5nCiBjb20uZ29vZ2xlLmFuZHJvaWQuYXBwcy5tZWV0aW5ncwohY29tLmdvb2dsZS5hbmRyb2lkLmFwcHMubWVzc2FnaW5n", 3)), 3);
            cVar.n("getTokenRefactor__chimera_get_token_evolved", true);
            cVar.m(20L, "getTokenRefactor__clear_token_timeout_seconds");
            cVar.m(20L, "getTokenRefactor__default_task_timeout_seconds");
            cVar.n("getTokenRefactor__gaul_accounts_api_evolved", false);
            f29384b = cVar.n("getTokenRefactor__gaul_token_api_evolved", false);
            cVar.m(120L, "getTokenRefactor__get_token_timeout_seconds");
            cVar.n("getTokenRefactor__gms_account_authenticator_evolved", true);
            new B(cVar, "getTokenRefactor__gms_account_authenticator_sample_percentage", valueOf, 2);
        } catch (Exception e10) {
            throw new AssertionError(e10);
        }
    }
}
