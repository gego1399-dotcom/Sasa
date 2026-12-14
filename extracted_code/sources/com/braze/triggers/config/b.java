package com.braze.triggers.config;

import c6.C1595h;
import com.braze.support.BrazeLogger;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class b implements a {

    /* renamed from: a, reason: collision with root package name */
    public final int f25393a;

    public b(JSONObject json) {
        Intrinsics.d(json, "json");
        this.f25393a = json.optInt("re_eligibility", -1);
    }

    public static final String c() {
        return "Could not convert ReEligibilityConfig to JSON";
    }

    public final Integer d() {
        int i10 = this.f25393a;
        if (i10 > 0) {
            return Integer.valueOf(i10);
        }
        return null;
    }

    public final boolean e() {
        return this.f25393a == -1;
    }

    @Override // com.braze.models.IPutIntoJson
    /* renamed from: forJsonPut */
    public final JSONObject getKey() {
        try {
            return new JSONObject().put("re_eligibility", this.f25393a);
        } catch (JSONException e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new C1595h(14), 4, (Object) null);
            return null;
        }
    }
}
