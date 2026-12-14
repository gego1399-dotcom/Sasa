package com.oppwa.mobile.connect.utils.googlepay;

import com.oppwa.mobile.connect.checkout.dialog.GooglePayHelper;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class CardPaymentMethodJsonBuilder {

    /* renamed from: a, reason: collision with root package name */
    private JSONArray f39985a;

    /* renamed from: b, reason: collision with root package name */
    private JSONArray f39986b;

    /* renamed from: c, reason: collision with root package name */
    private Boolean f39987c;

    /* renamed from: d, reason: collision with root package name */
    private Boolean f39988d;

    /* renamed from: e, reason: collision with root package name */
    private Boolean f39989e;

    /* renamed from: f, reason: collision with root package name */
    private Boolean f39990f;

    /* renamed from: g, reason: collision with root package name */
    private String f39991g;

    /* renamed from: h, reason: collision with root package name */
    private Boolean f39992h;

    /* renamed from: i, reason: collision with root package name */
    private String f39993i;

    private JSONObject a() throws JSONException {
        if (this.f39991g == null && this.f39992h == null) {
            return null;
        }
        return new JSONObject().putOpt("format", this.f39991g).putOpt("phoneNumberRequired", this.f39992h);
    }

    private JSONObject b() throws JSONException {
        return new JSONObject().putOpt("allowedAuthMethods", this.f39985a).putOpt("allowedCardNetworks", this.f39986b).putOpt("allowPrepaidCards", this.f39987c).putOpt("allowCreditCards", this.f39988d).putOpt("assuranceDetailsRequired", this.f39989e).putOpt("billingAddressRequired", this.f39990f).putOpt("billingAddressParameters", a());
    }

    private JSONObject c() throws JSONException {
        return new JSONObject().put("type", "PAYMENT_GATEWAY").put("parameters", new JSONObject().put("gateway", GooglePayHelper.GATEWAY).putOpt("gatewayMerchantId", this.f39993i));
    }

    public CardPaymentMethodJsonBuilder setAllowCreditCards(boolean z5) {
        this.f39988d = Boolean.valueOf(z5);
        return this;
    }

    public CardPaymentMethodJsonBuilder setAllowPrepaidCards(boolean z5) {
        this.f39987c = Boolean.valueOf(z5);
        return this;
    }

    public CardPaymentMethodJsonBuilder setAllowedAuthMethods(JSONArray jSONArray) {
        this.f39985a = jSONArray;
        return this;
    }

    public CardPaymentMethodJsonBuilder setAllowedCardNetworks(JSONArray jSONArray) {
        this.f39986b = jSONArray;
        return this;
    }

    public CardPaymentMethodJsonBuilder setAssuranceDetailsRequired(boolean z5) {
        this.f39989e = Boolean.valueOf(z5);
        return this;
    }

    public CardPaymentMethodJsonBuilder setBillingAddressParameters(String str, boolean z5) {
        this.f39991g = str;
        this.f39992h = Boolean.valueOf(z5);
        return this;
    }

    public CardPaymentMethodJsonBuilder setBillingAddressRequired(boolean z5) {
        this.f39990f = Boolean.valueOf(z5);
        return this;
    }

    public CardPaymentMethodJsonBuilder setGatewayMerchantId(String str) {
        this.f39993i = str;
        return this;
    }

    public JSONObject toJson() throws JSONException {
        return new JSONObject().put("type", "CARD").put("parameters", b()).put("tokenizationSpecification", c());
    }
}
