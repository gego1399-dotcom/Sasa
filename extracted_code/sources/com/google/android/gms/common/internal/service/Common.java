package com.google.android.gms.common.internal.service;

import Fb.a;
import Kb.b;
import Kb.c;
import com.google.android.gms.common.api.Api;

/* loaded from: classes3.dex */
public final class Common {
    public static final Api<a> API;
    public static final Api.ClientKey<c> CLIENT_KEY;

    static {
        Api.ClientKey<c> clientKey = new Api.ClientKey<>();
        CLIENT_KEY = clientKey;
        API = new Api<>("Common.API", new b(), clientKey);
    }
}
