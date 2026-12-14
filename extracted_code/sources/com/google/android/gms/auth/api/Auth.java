package com.google.android.gms.auth.api;

import com.google.android.gms.auth.api.proxy.ProxyApi;
import com.google.android.gms.common.api.Api;
import zb.C5411a;
import zb.C5412b;

/* loaded from: classes3.dex */
public final class Auth {

    @Deprecated
    public static final Api<AuthProxyOptions> PROXY_API;

    @Deprecated
    public static final ProxyApi ProxyApi;

    /* renamed from: a, reason: collision with root package name */
    public static final Api f28585a;

    static {
        Api.ClientKey clientKey = new Api.ClientKey();
        Api.ClientKey clientKey2 = new Api.ClientKey();
        C5411a c5411a = new C5411a();
        C5412b c5412b = new C5412b();
        PROXY_API = AuthProxy.API;
        new Api("Auth.CREDENTIALS_API", c5411a, clientKey);
        f28585a = new Api("Auth.GOOGLE_SIGN_IN_API", c5412b, clientKey2);
        ProxyApi = AuthProxy.ProxyApi;
    }
}
