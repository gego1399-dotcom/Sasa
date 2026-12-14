package com.oppwa.mobile.connect.utils.googlepay;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class TransactionInfoJsonBuilder {

    /* renamed from: a, reason: collision with root package name */
    private String f40003a;

    /* renamed from: b, reason: collision with root package name */
    private String f40004b;

    /* renamed from: c, reason: collision with root package name */
    private String f40005c;

    /* renamed from: d, reason: collision with root package name */
    private String f40006d;

    /* renamed from: e, reason: collision with root package name */
    private String f40007e;

    /* renamed from: f, reason: collision with root package name */
    private String f40008f;

    /* renamed from: g, reason: collision with root package name */
    private String f40009g;

    public TransactionInfoJsonBuilder setCheckoutOption(String str) {
        this.f40009g = str;
        return this;
    }

    public TransactionInfoJsonBuilder setCountryCode(String str) {
        this.f40004b = str;
        return this;
    }

    public TransactionInfoJsonBuilder setCurrencyCode(String str) {
        this.f40003a = str;
        return this;
    }

    public TransactionInfoJsonBuilder setTotalPrice(String str) {
        this.f40007e = str;
        return this;
    }

    public TransactionInfoJsonBuilder setTotalPriceLabel(String str) {
        this.f40008f = str;
        return this;
    }

    public TransactionInfoJsonBuilder setTotalPriceStatus(String str) {
        this.f40006d = str;
        return this;
    }

    public TransactionInfoJsonBuilder setTransactionId(String str) {
        this.f40005c = str;
        return this;
    }

    public JSONObject toJson() throws JSONException {
        return new JSONObject().putOpt("currencyCode", this.f40003a).putOpt("countryCode", this.f40004b).putOpt("transactionId", this.f40005c).putOpt("totalPriceStatus", this.f40006d).putOpt("totalPrice", this.f40007e).putOpt("totalPriceLabel", this.f40008f).putOpt("checkoutOption", this.f40009g);
    }
}
