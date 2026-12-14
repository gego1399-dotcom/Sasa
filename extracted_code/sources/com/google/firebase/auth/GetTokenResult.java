package com.google.firebase.auth;

import java.util.Map;

/* loaded from: classes3.dex */
public class GetTokenResult {

    /* renamed from: a, reason: collision with root package name */
    public final String f33023a;

    /* renamed from: b, reason: collision with root package name */
    public final Map f33024b;

    public GetTokenResult(String str, Map<String, Object> map) {
        this.f33023a = str;
        this.f33024b = map;
    }

    public String getSignInSecondFactor() {
        Map map = (Map) this.f33024b.get("firebase");
        if (map != null) {
            return (String) map.get("sign_in_second_factor");
        }
        return null;
    }
}
