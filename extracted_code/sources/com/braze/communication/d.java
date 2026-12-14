package com.braze.communication;

import h1.AbstractC3533l;
import java.util.Map;
import kotlin.collections.t;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final int f24313a;

    /* renamed from: b, reason: collision with root package name */
    public final Map f24314b;

    /* renamed from: c, reason: collision with root package name */
    public final JSONObject f24315c;

    public d(int i10, Map responseHeaders, JSONObject jSONObject) {
        Intrinsics.d(responseHeaders, "responseHeaders");
        this.f24313a = i10;
        this.f24314b = responseHeaders;
        this.f24315c = jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f24313a == dVar.f24313a && Intrinsics.areEqual(this.f24314b, dVar.f24314b) && Intrinsics.areEqual(this.f24315c, dVar.f24315c);
    }

    public final int hashCode() {
        int j10 = AbstractC3533l.j(Integer.hashCode(this.f24313a) * 31, 31, this.f24314b);
        JSONObject jSONObject = this.f24315c;
        return j10 + (jSONObject == null ? 0 : jSONObject.hashCode());
    }

    public final String toString() {
        return "HttpConnectorResult(responseCode=" + this.f24313a + ", responseHeaders=" + this.f24314b + ", jsonResponse=" + this.f24315c + ")";
    }

    public /* synthetic */ d(int i10, Map map, int i11) {
        this(i10, (i11 & 2) != 0 ? t.f50853a : map, (JSONObject) null);
    }
}
