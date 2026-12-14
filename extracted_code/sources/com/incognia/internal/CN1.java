package com.incognia.internal;

import org.json.JSONObject;

/* loaded from: classes.dex */
public final class CN1 {

    /* renamed from: W, reason: collision with root package name */
    public static final String f35234W = (String) wGk.f38410D.getValue();

    /* renamed from: b, reason: collision with root package name */
    public final S0A f35235b;

    public CN1(S0A s0a) {
        this.f35235b = s0a;
    }

    public final boolean b() {
        S0A s0a = this.f35235b;
        return ((JSONObject) s0a.f36368b.get()).optBoolean(f35234W, true);
    }
}
