package com.oppwa.mobile.connect.payment.googlepay;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.oppwa.mobile.connect.checkout.dialog.CheckoutConstants;
import com.oppwa.mobile.connect.exception.ErrorCode;
import com.oppwa.mobile.connect.exception.PaymentError;
import com.oppwa.mobile.connect.exception.PaymentException;
import com.oppwa.mobile.connect.payment.BillingAddress;
import com.oppwa.mobile.connect.payment.Customer;
import com.oppwa.mobile.connect.payment.VirtualAccountPaymentParams;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes4.dex */
public class GooglePayPaymentParams extends VirtualAccountPaymentParams {
    public static final Parcelable.Creator<GooglePayPaymentParams> CREATOR = new a();

    /* renamed from: h, reason: collision with root package name */
    private final String f39728h;

    /* renamed from: i, reason: collision with root package name */
    private final BillingAddress f39729i;

    /* renamed from: j, reason: collision with root package name */
    private final Customer f39730j;

    public class a implements Parcelable.Creator<GooglePayPaymentParams> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public GooglePayPaymentParams createFromParcel(Parcel parcel) {
            return new GooglePayPaymentParams(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public GooglePayPaymentParams[] newArray(int i10) {
            return new GooglePayPaymentParams[i10];
        }
    }

    public /* synthetic */ GooglePayPaymentParams(Parcel parcel, a aVar) {
        this(parcel);
    }

    @Override // com.oppwa.mobile.connect.payment.VirtualAccountPaymentParams, com.oppwa.mobile.connect.payment.PaymentParams
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        GooglePayPaymentParams googlePayPaymentParams = (GooglePayPaymentParams) obj;
        return Objects.equals(this.f39728h, googlePayPaymentParams.f39728h) && Objects.equals(this.f39729i, googlePayPaymentParams.f39729i) && Objects.equals(this.f39730j, googlePayPaymentParams.f39730j);
    }

    public BillingAddress getBillingAddress() {
        return this.f39729i;
    }

    public String getCardBrand() {
        return this.f39728h;
    }

    public Customer getCustomer() {
        return this.f39730j;
    }

    @Override // com.oppwa.mobile.connect.payment.VirtualAccountPaymentParams, com.oppwa.mobile.connect.payment.PaymentParams
    public Map<String, String> getParamsForRequest() {
        Map<String, String> paramsForRequest = super.getParamsForRequest();
        paramsForRequest.put("customParameters[tokenSource]", CheckoutConstants.PaymentBrands.GOOGLEPAY);
        paramsForRequest.put("threeDSecure.mobileFlow", "auto");
        BillingAddress billingAddress = this.f39729i;
        if (billingAddress != null) {
            a("billing.street1", billingAddress.getStreet1(), paramsForRequest);
            a("billing.street2", this.f39729i.getStreet2(), paramsForRequest);
            a("billing.city", this.f39729i.getCity(), paramsForRequest);
            a("billing.state", this.f39729i.getState(), paramsForRequest);
            a("billing.postcode", this.f39729i.getPostCode(), paramsForRequest);
            a("billing.country", this.f39729i.getCountry(), paramsForRequest);
        }
        Customer customer = this.f39730j;
        if (customer != null) {
            a("customer.givenName", customer.getGivenName(), paramsForRequest);
            a("customer.surname", this.f39730j.getSurname(), paramsForRequest);
            a("customer.phone", this.f39730j.getPhone(), paramsForRequest);
            a("customer.email", this.f39730j.getEmail(), paramsForRequest);
        }
        return paramsForRequest;
    }

    @Override // com.oppwa.mobile.connect.payment.VirtualAccountPaymentParams, com.oppwa.mobile.connect.payment.PaymentParams
    public int hashCode() {
        return Objects.hash(Integer.valueOf(super.hashCode()), this.f39728h, this.f39729i, this.f39730j);
    }

    @Override // com.oppwa.mobile.connect.payment.VirtualAccountPaymentParams, com.oppwa.mobile.connect.payment.PaymentParams, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        super.writeToParcel(parcel, i10);
        parcel.writeString(this.f39728h);
        parcel.writeParcelable(this.f39729i, 0);
        parcel.writeParcelable(this.f39730j, 0);
    }

    public GooglePayPaymentParams(String str, String str2, String str3) throws PaymentException {
        this(str, str2, str3, null, null);
    }

    public GooglePayPaymentParams(String str, String str2, String str3, BillingAddress billingAddress, Customer customer) throws PaymentException {
        super(str, CheckoutConstants.PaymentBrands.GOOGLEPAY, str2);
        if (!TextUtils.isEmpty(str3)) {
            this.f39728h = str3;
            this.f39729i = billingAddress;
            this.f39730j = customer;
            return;
        }
        throw new PaymentException(new PaymentError(ErrorCode.ERROR_CODE_PAYMENT_PARAMS_INVALID, "Google Pay card brand is missing."));
    }

    private GooglePayPaymentParams(Parcel parcel) {
        super(parcel);
        this.f39728h = parcel.readString();
        this.f39729i = (BillingAddress) parcel.readParcelable(BillingAddress.class.getClassLoader());
        this.f39730j = (Customer) parcel.readParcelable(Customer.class.getClassLoader());
    }
}
