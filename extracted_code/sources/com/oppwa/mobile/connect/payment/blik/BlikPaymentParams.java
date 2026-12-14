package com.oppwa.mobile.connect.payment.blik;

import Cg.j;
import android.os.Parcel;
import android.os.Parcelable;
import com.oppwa.mobile.connect.checkout.dialog.CheckoutConstants;
import com.oppwa.mobile.connect.exception.PaymentError;
import com.oppwa.mobile.connect.exception.PaymentException;
import com.oppwa.mobile.connect.payment.PaymentParams;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.regex.Pattern;

/* loaded from: classes4.dex */
public class BlikPaymentParams extends PaymentParams {

    /* renamed from: g, reason: collision with root package name */
    private final String f39702g;

    /* renamed from: h, reason: collision with root package name */
    private static final Pattern f39701h = Pattern.compile("[0-9]{6}");
    public static final Parcelable.Creator<BlikPaymentParams> CREATOR = new a();

    public class a implements Parcelable.Creator<BlikPaymentParams> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public BlikPaymentParams createFromParcel(Parcel parcel) {
            return new BlikPaymentParams(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public BlikPaymentParams[] newArray(int i10) {
            return new BlikPaymentParams[i10];
        }
    }

    public BlikPaymentParams(String str, String str2) throws PaymentException {
        super(str, CheckoutConstants.PaymentBrands.BLIK);
        if (str2 != null && !f39701h.matcher(str2).matches()) {
            throw new PaymentException(PaymentError.getBlikError("Blik code is not valid."));
        }
        this.f39702g = str2;
    }

    @Override // com.oppwa.mobile.connect.payment.PaymentParams
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass() && super.equals(obj)) {
            return Objects.equals(this.f39702g, ((BlikPaymentParams) obj).f39702g);
        }
        return false;
    }

    public String getBlikCode() {
        return this.f39702g;
    }

    @Override // com.oppwa.mobile.connect.payment.PaymentParams
    public Map<String, String> getParamsForRequest() {
        Map<String, String> paramsForRequest = super.getParamsForRequest();
        Optional.ofNullable(getBlikCode()).ifPresent(new j(6, paramsForRequest));
        return paramsForRequest;
    }

    @Override // com.oppwa.mobile.connect.payment.PaymentParams
    public int hashCode() {
        int hashCode = super.hashCode() * 31;
        String str = this.f39702g;
        return hashCode + (str != null ? str.hashCode() : 0);
    }

    @Override // com.oppwa.mobile.connect.payment.PaymentParams, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        super.writeToParcel(parcel, i10);
        parcel.writeString(this.f39702g);
    }

    public BlikPaymentParams(Parcel parcel) {
        super(parcel);
        this.f39702g = parcel.readString();
    }
}
