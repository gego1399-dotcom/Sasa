package com.google.android.gms.common.api.internal;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.StringResourceValueReader;
import com.talabat.R;

@Deprecated
/* loaded from: classes3.dex */
public final class GoogleServices {

    /* renamed from: e, reason: collision with root package name */
    public static final Object f28809e = new Object();

    /* renamed from: f, reason: collision with root package name */
    public static GoogleServices f28810f;

    /* renamed from: a, reason: collision with root package name */
    public final String f28811a;

    /* renamed from: b, reason: collision with root package name */
    public final Status f28812b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f28813c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f28814d;

    public GoogleServices(String str, boolean z5) {
        this.f28811a = str;
        this.f28812b = Status.RESULT_SUCCESS;
        this.f28813c = z5;
        this.f28814d = !z5;
    }

    private static GoogleServices checkInitialized(String str) {
        GoogleServices googleServices;
        synchronized (f28809e) {
            try {
                googleServices = f28810f;
                if (googleServices == null) {
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 34);
                    sb2.append("Initialize must be called before ");
                    sb2.append(str);
                    sb2.append(".");
                    throw new IllegalStateException(sb2.toString());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return googleServices;
    }

    public static void clearInstanceForTest() {
        synchronized (f28809e) {
            f28810f = null;
        }
    }

    public static String getGoogleAppId() {
        return checkInitialized("getGoogleAppId").f28811a;
    }

    public static Status initialize(Context context) {
        Status status;
        Preconditions.checkNotNull(context, "Context must not be null.");
        synchronized (f28809e) {
            try {
                if (f28810f == null) {
                    f28810f = new GoogleServices(context);
                }
                status = f28810f.f28812b;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return status;
    }

    public static boolean isMeasurementEnabled() {
        GoogleServices checkInitialized = checkInitialized("isMeasurementEnabled");
        return checkInitialized.f28812b.f() && checkInitialized.f28813c;
    }

    public static boolean isMeasurementExplicitlyDisabled() {
        return checkInitialized("isMeasurementExplicitlyDisabled").f28814d;
    }

    public Status checkGoogleAppId(String str) {
        String str2 = this.f28811a;
        return (str2 == null || str2.equals(str)) ? Status.RESULT_SUCCESS : new Status(10, Rh.C.u(new StringBuilder(str2.length() + 97), "Initialize was called with two different Google App IDs.  Only the first app ID will be used: '", str2, "'."), null, null);
    }

    public GoogleServices(Context context) {
        Resources resources = context.getResources();
        int identifier = resources.getIdentifier("google_app_measurement_enable", "integer", resources.getResourcePackageName(R.string.common_google_play_services_unknown_issue));
        if (identifier != 0) {
            int integer = resources.getInteger(identifier);
            boolean z5 = integer == 0;
            r2 = integer != 0;
            this.f28814d = z5;
        } else {
            this.f28814d = false;
        }
        this.f28813c = r2;
        Ib.q.a(context);
        String str = Ib.q.f7778c;
        str = str == null ? new StringResourceValueReader(context).getString("google_app_id") : str;
        if (TextUtils.isEmpty(str)) {
            this.f28812b = new Status(10, "Missing google app id value from from string resources with name google_app_id.", null, null);
            this.f28811a = null;
        } else {
            this.f28811a = str;
            this.f28812b = Status.RESULT_SUCCESS;
        }
    }

    public static Status initialize(Context context, String str, boolean z5) {
        Preconditions.checkNotNull(context, "Context must not be null.");
        Preconditions.checkNotEmpty(str, "App ID must be nonempty.");
        synchronized (f28809e) {
            try {
                GoogleServices googleServices = f28810f;
                if (googleServices != null) {
                    return googleServices.checkGoogleAppId(str);
                }
                GoogleServices googleServices2 = new GoogleServices(str, z5);
                f28810f = googleServices2;
                return googleServices2.f28812b;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
