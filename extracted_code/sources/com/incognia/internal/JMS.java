package com.incognia.internal;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class JMS {

    /* renamed from: W, reason: collision with root package name */
    public final Long f35734W;

    /* renamed from: b, reason: collision with root package name */
    public final JSONObject f35735b;

    /* renamed from: f9, reason: collision with root package name */
    public final Long f35736f9;

    public JMS(JSONObject jSONObject, Long l10, Long l11) {
        this.f35735b = jSONObject;
        this.f35734W = l10;
        this.f35736f9 = l11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JMS)) {
            return false;
        }
        JMS jms = (JMS) obj;
        return Intrinsics.areEqual(this.f35735b, jms.f35735b) && Intrinsics.areEqual(this.f35734W, jms.f35734W) && Intrinsics.areEqual(this.f35736f9, jms.f35736f9);
    }

    public final int hashCode() {
        JSONObject jSONObject = this.f35735b;
        int hashCode = (jSONObject == null ? 0 : jSONObject.hashCode()) * 31;
        Long l10 = this.f35734W;
        int hashCode2 = (hashCode + (l10 == null ? 0 : l10.hashCode())) * 31;
        Long l11 = this.f35736f9;
        return hashCode2 + (l11 != null ? l11.hashCode() : 0);
    }
}
