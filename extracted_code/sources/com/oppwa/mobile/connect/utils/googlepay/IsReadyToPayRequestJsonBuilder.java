package com.oppwa.mobile.connect.utils.googlepay;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class IsReadyToPayRequestJsonBuilder {

    /* renamed from: a, reason: collision with root package name */
    private JSONArray f39994a;

    /* renamed from: b, reason: collision with root package name */
    private Boolean f39995b;

    public IsReadyToPayRequestJsonBuilder setAllowedPaymentMethods(JSONArray jSONArray) {
        this.f39994a = jSONArray;
        return this;
    }

    public IsReadyToPayRequestJsonBuilder setExistingPaymentMethodRequired(boolean z5) {
        this.f39995b = Boolean.valueOf(z5);
        return this;
    }

    public JSONObject toJson() throws JSONException {
        return new JSONObject().put("apiVersion", 2).put("apiVersionMinor", 0).putOpt("allowedPaymentMethods", this.f39994a).putOpt("existingPaymentMethodRequired", this.f39995b);
    }
}
