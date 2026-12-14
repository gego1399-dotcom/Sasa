package com.oppwa.mobile.connect.checkout.meta;

import com.google.android.gms.wallet.PaymentData;
import com.nsoftware.ipworks3ds.sdk.Warning;
import com.oppwa.mobile.connect.checkout.dialog.OrderSummary;
import com.samsung.android.sdk.samsungpay.v2.payment.CustomSheetPaymentInfo;
import java.util.List;
import java.util.Objects;

/* loaded from: classes4.dex */
public class PaymentDetails {

    /* renamed from: a, reason: collision with root package name */
    private String f39341a;

    /* renamed from: b, reason: collision with root package name */
    private final String f39342b;

    /* renamed from: c, reason: collision with root package name */
    private PaymentData f39343c;

    /* renamed from: d, reason: collision with root package name */
    private a f39344d;

    /* renamed from: e, reason: collision with root package name */
    private List<Warning> f39345e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f39346f = false;

    /* renamed from: g, reason: collision with root package name */
    private OrderSummary f39347g;

    public PaymentDetails(String str, String str2) {
        this.f39341a = str;
        this.f39342b = str2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            PaymentDetails paymentDetails = (PaymentDetails) obj;
            if (this.f39346f == paymentDetails.f39346f && this.f39341a.equals(paymentDetails.f39341a) && Objects.equals(this.f39342b, paymentDetails.f39342b) && Objects.equals(this.f39343c, paymentDetails.f39343c) && Objects.equals(this.f39344d, paymentDetails.f39344d) && Objects.equals(this.f39345e, paymentDetails.f39345e) && Objects.equals(this.f39347g, paymentDetails.f39347g)) {
                return true;
            }
        }
        return false;
    }

    public String getCheckoutId() {
        return this.f39341a;
    }

    public PaymentData getGooglePayData() {
        return this.f39343c;
    }

    public OrderSummary getOrderSummary() {
        return this.f39347g;
    }

    public String getPaymentBrand() {
        return this.f39342b;
    }

    public CustomSheetPaymentInfo getSamsungPayData() {
        a aVar = this.f39344d;
        if (aVar != null) {
            return aVar.f();
        }
        return null;
    }

    public List<Warning> getThreeDS2Warnings() {
        return this.f39345e;
    }

    public int hashCode() {
        return Objects.hash(this.f39341a, this.f39342b, this.f39343c, this.f39344d, this.f39345e, Boolean.valueOf(this.f39346f), this.f39347g);
    }

    public boolean isCanceled() {
        return this.f39346f;
    }

    public void setCanceled(boolean z5) {
        this.f39346f = z5;
    }

    public void setCheckoutId(String str) {
        this.f39341a = str;
    }

    public void setGooglePayData(PaymentData paymentData) {
        this.f39343c = paymentData;
    }

    public void setOrderSummary(OrderSummary orderSummary) {
        this.f39347g = orderSummary;
    }

    public void setSamsungPayData(CustomSheetPaymentInfo customSheetPaymentInfo) {
        if (customSheetPaymentInfo != null) {
            this.f39344d = new a(customSheetPaymentInfo);
        }
    }

    public void setThreeDS2Warnings(List<Warning> list) {
        this.f39345e = list;
    }

    public String toString() {
        return "PaymentDetails{checkoutId=" + this.f39341a + ", paymentBrand=" + this.f39342b + ", googlePayData=" + this.f39343c + ", samsungPayData=" + this.f39344d + ", threeDS2Warnings=" + this.f39345e + ", abortCheckout=" + this.f39346f + ", orderSummary=" + this.f39347g + '}';
    }
}
