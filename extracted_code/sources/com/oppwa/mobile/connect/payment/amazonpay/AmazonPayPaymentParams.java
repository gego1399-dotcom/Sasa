package com.oppwa.mobile.connect.payment.amazonpay;

import android.os.Parcel;
import android.os.Parcelable;
import com.oppwa.mobile.connect.checkout.dialog.CheckoutConstants;
import com.oppwa.mobile.connect.exception.PaymentException;
import com.oppwa.mobile.connect.payment.PaymentParams;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes4.dex */
public class AmazonPayPaymentParams extends PaymentParams {
    public static final Parcelable.Creator<AmazonPayPaymentParams> CREATOR = new a();

    /* renamed from: g, reason: collision with root package name */
    private final AmazonPayConfig f39683g;

    public class a implements Parcelable.Creator<AmazonPayPaymentParams> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AmazonPayPaymentParams createFromParcel(Parcel parcel) {
            return new AmazonPayPaymentParams(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AmazonPayPaymentParams[] newArray(int i10) {
            return new AmazonPayPaymentParams[i10];
        }
    }

    public AmazonPayPaymentParams(String str, AmazonPayConfig amazonPayConfig) throws PaymentException {
        super(str, CheckoutConstants.PaymentBrands.AMAZONPAY);
        this.f39683g = amazonPayConfig;
    }

    @Override // com.oppwa.mobile.connect.payment.PaymentParams
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof AmazonPayPaymentParams) && super.equals(obj)) {
            return Objects.equals(this.f39683g, ((AmazonPayPaymentParams) obj).f39683g);
        }
        return false;
    }

    public AmazonPayConfig getAmazonPayConfig() {
        return this.f39683g;
    }

    @Override // com.oppwa.mobile.connect.payment.PaymentParams
    public Map<String, String> getParamsForRequest() {
        Map<String, String> paramsForRequest = super.getParamsForRequest();
        paramsForRequest.put("customParameters[inlineFlow]", "true");
        paramsForRequest.put("customParameters[SHOPPER_Flow]", "MSDK");
        return paramsForRequest;
    }

    @Override // com.oppwa.mobile.connect.payment.PaymentParams
    public int hashCode() {
        return Objects.hash(Integer.valueOf(super.hashCode()), this.f39683g);
    }

    @Override // com.oppwa.mobile.connect.payment.PaymentParams, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        super.writeToParcel(parcel, i10);
        parcel.writeParcelable(this.f39683g, i10);
    }

    public AmazonPayPaymentParams(Parcel parcel) {
        super(parcel);
        this.f39683g = (AmazonPayConfig) parcel.readParcelable(AmazonPayConfig.class.getClassLoader());
    }
}
