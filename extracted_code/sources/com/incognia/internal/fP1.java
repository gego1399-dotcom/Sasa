package com.incognia.internal;

import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class fP1 implements sX {

    /* renamed from: f9, reason: collision with root package name */
    public static final String f37205f9 = (String) wGk.ZOi.getValue();

    /* renamed from: W, reason: collision with root package name */
    public final AtomicBoolean f37206W = new AtomicBoolean(false);

    /* renamed from: b, reason: collision with root package name */
    public final lhI f37207b;

    public fP1(lhI lhi) {
        this.f37207b = lhi;
    }

    @Override // com.incognia.internal.sX
    public final void b(S0A s0a) {
        this.f37206W.set(((JSONObject) s0a.f36368b.get()).optBoolean(f37205f9, false));
    }
}
