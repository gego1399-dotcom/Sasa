package com.incognia.internal;

import org.json.JSONObject;

/* loaded from: classes.dex */
public final class XMI {

    /* renamed from: b, reason: collision with root package name */
    public final W f36709b;

    public XMI(W w6) {
        this.f36709b = w6;
    }

    public final boolean b(Ox ox) {
        if (ox.W()) {
            S0A s0a = this.f36709b.f36610b;
            String str = W.f36608W;
            String str2 = CnH.DOu;
            if (((JSONObject) s0a.f36368b.get()).optBoolean(str, str2 == null || !W.f36609f9.contains(str2))) {
                return true;
            }
        }
        return false;
    }
}
