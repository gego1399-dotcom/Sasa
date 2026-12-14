package com.oppwa.mobile.connect.payment.ratepay;

import android.os.Parcel;
import android.os.Parcelable;
import com.oppwa.mobile.connect.checkout.dialog.CheckoutConstants;
import com.oppwa.mobile.connect.exception.PaymentException;
import com.oppwa.mobile.connect.payment.PaymentParams;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes4.dex */
public class RatePayPaymentParams extends PaymentParams {
    public static final Parcelable.Creator<RatePayPaymentParams> CREATOR = new a();

    /* renamed from: g, reason: collision with root package name */
    private final Date f39793g;

    public class a implements Parcelable.Creator<RatePayPaymentParams> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public RatePayPaymentParams createFromParcel(Parcel parcel) {
            return new RatePayPaymentParams(parcel, (a) null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public RatePayPaymentParams[] newArray(int i10) {
            return new RatePayPaymentParams[i10];
        }
    }

    public /* synthetic */ RatePayPaymentParams(Parcel parcel, a aVar) {
        this(parcel);
    }

    @Override // com.oppwa.mobile.connect.payment.PaymentParams, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.oppwa.mobile.connect.payment.PaymentParams
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass() && super.equals(obj)) {
            return Objects.equals(this.f39793g, ((RatePayPaymentParams) obj).f39793g);
        }
        return false;
    }

    public String getDateOfBirth() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.US);
        simpleDateFormat.setLenient(false);
        Date date = this.f39793g;
        if (date != null) {
            return simpleDateFormat.format(date);
        }
        return null;
    }

    @Override // com.oppwa.mobile.connect.payment.PaymentParams
    public Map<String, String> getParamsForRequest() {
        Map<String, String> paramsForRequest = super.getParamsForRequest();
        String dateOfBirth = getDateOfBirth();
        if (dateOfBirth != null) {
            paramsForRequest.put("customer.birthDate", dateOfBirth);
        }
        return paramsForRequest;
    }

    @Override // com.oppwa.mobile.connect.payment.PaymentParams
    public int hashCode() {
        return Objects.hash(Integer.valueOf(super.hashCode()), this.f39793g);
    }

    @Override // com.oppwa.mobile.connect.payment.PaymentParams, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        super.writeToParcel(parcel, i10);
        parcel.writeLong(this.f39793g.getTime());
    }

    public RatePayPaymentParams(String str, Date date) throws PaymentException {
        super(str, CheckoutConstants.PaymentBrands.RATEPAY_INVOICE);
        this.f39793g = date;
    }

    private RatePayPaymentParams(Parcel parcel) {
        super(parcel);
        this.f39793g = new Date(parcel.readLong());
    }
}
