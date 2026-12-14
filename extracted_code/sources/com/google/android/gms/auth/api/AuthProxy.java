package com.google.android.gms.auth.api;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.auth.api.proxy.ProxyApi;
import com.google.android.gms.auth.api.proxy.ProxyClient;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.internal.auth.C2062i;
import com.google.android.gms.internal.auth.C2070m;
import zb.C5414d;

/* loaded from: classes3.dex */
public final class AuthProxy {
    public static final Api<AuthProxyOptions> API = new Api<>("Auth.PROXY_API", new C5414d(), new Api.ClientKey());
    public static final ProxyApi ProxyApi = new C2070m();

    public static ProxyClient getClient(Activity activity, AuthProxyOptions authProxyOptions) {
        Api<AuthProxyOptions> api = API;
        if (authProxyOptions == null) {
            authProxyOptions = AuthProxyOptions.f28586b;
        }
        return new C2062i(activity, api, authProxyOptions, GoogleApi.Settings.DEFAULT_SETTINGS);
    }

    public static ProxyClient getClient(Context context, AuthProxyOptions authProxyOptions) {
        Api<AuthProxyOptions> api = API;
        if (authProxyOptions == null) {
            authProxyOptions = AuthProxyOptions.f28586b;
        }
        return new C2062i(context, api, authProxyOptions, GoogleApi.Settings.DEFAULT_SETTINGS);
    }
}
