package com.oppwa.mobile.connect.payment.card;

import android.os.Parcel;
import com.oppwa.mobile.connect.exception.PaymentException;
import com.oppwa.mobile.connect.payment.PaymentParams;
import com.oppwa.mobile.connect.utils.Utils;
import java.util.Arrays;
import java.util.Map;
import mi.AbstractC4307q;

/* loaded from: classes4.dex */
public abstract class BaseCardPaymentParams extends PaymentParams {

    /* renamed from: g, reason: collision with root package name */
    private byte[] f39705g;

    /* renamed from: h, reason: collision with root package name */
    private Integer f39706h;

    /* renamed from: i, reason: collision with root package name */
    private String f39707i;

    public BaseCardPaymentParams(String str, String str2) throws PaymentException {
        super(str, str2);
    }

    public static boolean isCvvValid(String str) {
        return a.a().matcher(str).matches();
    }

    public void a(String str) {
        this.f39705g = Utils.bytesFromString(str);
    }

    @Override // com.oppwa.mobile.connect.payment.PaymentParams, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.oppwa.mobile.connect.payment.PaymentParams
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        BaseCardPaymentParams baseCardPaymentParams = (BaseCardPaymentParams) obj;
        return Arrays.equals(this.f39705g, baseCardPaymentParams.f39705g) && Utils.compare(this.f39706h, baseCardPaymentParams.f39706h) && Utils.compare(this.f39707i, baseCardPaymentParams.f39707i);
    }

    public String getCvv() {
        return Utils.stringFromBytes(this.f39705g);
    }

    public Integer getNumberOfInstallments() {
        return this.f39706h;
    }

    @Override // com.oppwa.mobile.connect.payment.PaymentParams
    public Map<String, String> getParamsForRequest() {
        Map<String, String> paramsForRequest = super.getParamsForRequest();
        if (this.f39705g != null) {
            paramsForRequest.put("card.cvv", getCvv());
        }
        Integer num = this.f39706h;
        if (num != null) {
            paramsForRequest.put("recurring.numberOfInstallments", num.toString());
        }
        String str = this.f39707i;
        if (str != null) {
            paramsForRequest.put("threeDSecure.deviceInfo", str);
        }
        paramsForRequest.put("threeDSecure.mobileFlow", "auto");
        return paramsForRequest;
    }

    public String getThreeDS2AuthParams() {
        return this.f39707i;
    }

    @Override // com.oppwa.mobile.connect.payment.PaymentParams
    public int hashCode() {
        int d7 = AbstractC4307q.d(super.hashCode() * 31, 31, this.f39705g);
        Integer num = this.f39706h;
        int hashCode = (d7 + (num != null ? num.hashCode() : 0)) * 31;
        String str = this.f39707i;
        return hashCode + (str != null ? str.hashCode() : 0);
    }

    @Override // com.oppwa.mobile.connect.payment.PaymentParams
    public void mask() {
        super.mask();
        if (this.f39705g != null) {
            this.f39705g = Utils.bytesFromString(new String(new char[getCvv().length()]).replace((char) 0, '*'));
        }
    }

    public BaseCardPaymentParams setNumberOfInstallments(Integer num) {
        this.f39706h = num;
        return this;
    }

    public BaseCardPaymentParams setThreeDS2AuthParams(String str) {
        this.f39707i = str;
        return this;
    }

    @Override // com.oppwa.mobile.connect.payment.PaymentParams, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        super.writeToParcel(parcel, i10);
        Utils.writeByteArray(parcel, this.f39705g);
        parcel.writeValue(this.f39706h);
        parcel.writeString(this.f39707i);
    }

    public BaseCardPaymentParams(Parcel parcel) {
        super(parcel);
        this.f39705g = Utils.readByteArray(parcel);
        this.f39706h = (Integer) parcel.readValue(Integer.class.getClassLoader());
        this.f39707i = parcel.readString();
    }
}
