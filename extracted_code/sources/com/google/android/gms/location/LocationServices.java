package com.google.android.gms.location;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.internal.identity.C2100f;
import com.google.android.gms.internal.identity.C2104j;
import com.google.android.gms.internal.identity.C2106l;
import com.google.android.gms.internal.identity.C2107m;
import com.google.android.gms.internal.identity.C2108n;
import com.google.android.gms.internal.identity.C2109o;
import com.google.android.gms.internal.identity.C2110p;

/* loaded from: classes.dex */
public class LocationServices {

    @Deprecated
    public static final Api<Fb.a> API = C2104j.m;

    @Deprecated
    public static final c FusedLocationApi = new C2100f();

    @Deprecated
    public static final e GeofencingApi = new C2107m();

    @Deprecated
    public static final i SettingsApi = new C2109o();

    private LocationServices() {
    }

    public static FusedLocationProviderClient getFusedLocationProviderClient(Activity activity) {
        return new C2104j(activity, C2104j.m, Fb.b.f5103U, GoogleApi.Settings.DEFAULT_SETTINGS);
    }

    public static d getFusedOrientationProviderClient(Activity activity) {
        return new C2106l(activity);
    }

    public static GeofencingClient getGeofencingClient(Activity activity) {
        return new C2108n(activity, C2104j.m, Fb.b.f5103U, GoogleApi.Settings.DEFAULT_SETTINGS);
    }

    public static j getSettingsClient(Activity activity) {
        return new C2110p(activity);
    }

    public static d getFusedOrientationProviderClient(Context context) {
        return new C2106l(context);
    }

    public static j getSettingsClient(Context context) {
        return new C2110p(context);
    }

    public static FusedLocationProviderClient getFusedLocationProviderClient(Context context) {
        return new C2104j(context, C2104j.m, Fb.b.f5103U, GoogleApi.Settings.DEFAULT_SETTINGS);
    }

    public static GeofencingClient getGeofencingClient(Context context) {
        return new C2108n(context, C2104j.m, Fb.b.f5103U, GoogleApi.Settings.DEFAULT_SETTINGS);
    }
}
