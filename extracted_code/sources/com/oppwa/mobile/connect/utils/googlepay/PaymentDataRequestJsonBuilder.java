package com.oppwa.mobile.connect.utils.googlepay;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class PaymentDataRequestJsonBuilder {

    /* renamed from: a, reason: collision with root package name */
    private String f39996a;

    /* renamed from: b, reason: collision with root package name */
    private JSONArray f39997b;

    /* renamed from: c, reason: collision with root package name */
    private JSONObject f39998c;

    /* renamed from: d, reason: collision with root package name */
    private Boolean f39999d;

    /* renamed from: e, reason: collision with root package name */
    private Boolean f40000e;

    /* renamed from: f, reason: collision with root package name */
    private JSONArray f40001f;

    /* renamed from: g, reason: collision with root package name */
    private Boolean f40002g;

    private JSONObject a() throws JSONException {
        if (this.f39996a != null) {
            return new JSONObject().put("merchantName", this.f39996a);
        }
        return null;
    }

    private JSONObject b() throws JSONException {
        if (this.f40001f == null && this.f40002g == null) {
            return null;
        }
        return new JSONObject().putOpt("allowedCountryCodes", this.f40001f).putOpt("phoneNumberRequired", this.f40002g);
    }

    public PaymentDataRequestJsonBuilder setAllowedPaymentMethods(JSONArray jSONArray) {
        this.f39997b = jSONArray;
        return this;
    }

    public PaymentDataRequestJsonBuilder setEmailRequired(boolean z5) {
        this.f39999d = Boolean.valueOf(z5);
        return this;
    }

    public PaymentDataRequestJsonBuilder setMerchantInfo(String str) {
        this.f39996a = str;
        return this;
    }

    public PaymentDataRequestJsonBuilder setShippingAddressParameters(JSONArray jSONArray, Boolean bool) {
        this.f40001f = jSONArray;
        this.f40002g = bool;
        return this;
    }

    public PaymentDataRequestJsonBuilder setShippingAddressRequired(boolean z5) {
        this.f40000e = Boolean.valueOf(z5);
        return this;
    }

    public PaymentDataRequestJsonBuilder setTransactionInfo(JSONObject jSONObject) {
        this.f39998c = jSONObject;
        return this;
    }

    public JSONObject toJson() throws JSONException {
        return new JSONObject().put("apiVersion", 2).put("apiVersionMinor", 0).putOpt("merchantInfo", a()).putOpt("allowedPaymentMethods", this.f39997b).putOpt("transactionInfo", this.f39998c).putOpt("emailRequired", this.f39999d).putOpt("shippingAddressRequired", this.f40000e).putOpt("shippingAddressParameters", b());
    }
}
