package com.oppwa.mobile.connect.payment.mbway;

import android.os.Parcel;
import android.os.Parcelable;
import com.oppwa.mobile.connect.checkout.dialog.CheckoutConstants;
import com.oppwa.mobile.connect.exception.PaymentException;
import com.oppwa.mobile.connect.payment.PaymentParams;
import com.oppwa.mobile.connect.utils.Utils;
import java.util.Arrays;
import java.util.Map;
import mi.AbstractC4307q;

/* loaded from: classes4.dex */
public class MBWayPaymentParams extends PaymentParams {
    public static final Parcelable.Creator<MBWayPaymentParams> CREATOR = new a();

    /* renamed from: g, reason: collision with root package name */
    private final byte[] f39736g;

    /* renamed from: h, reason: collision with root package name */
    private final byte[] f39737h;

    public class a implements Parcelable.Creator<MBWayPaymentParams> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MBWayPaymentParams createFromParcel(Parcel parcel) {
            return new MBWayPaymentParams(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MBWayPaymentParams[] newArray(int i10) {
            return new MBWayPaymentParams[i10];
        }
    }

    public /* synthetic */ MBWayPaymentParams(Parcel parcel, a aVar) {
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
        if (obj == null || getClass() != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        MBWayPaymentParams mBWayPaymentParams = (MBWayPaymentParams) obj;
        return Arrays.equals(this.f39736g, mBWayPaymentParams.f39736g) && Arrays.equals(this.f39737h, mBWayPaymentParams.f39737h);
    }

    public String getCountryCode() {
        return Utils.stringFromBytes(this.f39736g);
    }

    public String getMobilePhone() {
        return Utils.stringFromBytes(this.f39737h);
    }

    @Override // com.oppwa.mobile.connect.payment.PaymentParams
    public Map<String, String> getParamsForRequest() {
        Map<String, String> paramsForRequest = super.getParamsForRequest();
        paramsForRequest.put("virtualAccount.accountId", getMobilePhone());
        paramsForRequest.put("virtualAccount.holder", getCountryCode());
        return paramsForRequest;
    }

    @Override // com.oppwa.mobile.connect.payment.PaymentParams
    public int hashCode() {
        return Arrays.hashCode(this.f39737h) + AbstractC4307q.d(super.hashCode() * 31, 31, this.f39736g);
    }

    @Override // com.oppwa.mobile.connect.payment.PaymentParams, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        super.writeToParcel(parcel, i10);
        Utils.writeByteArray(parcel, this.f39736g);
        Utils.writeByteArray(parcel, this.f39737h);
    }

    public MBWayPaymentParams(String str, String str2, String str3) throws PaymentException {
        super(str, CheckoutConstants.PaymentBrands.MBWAY);
        this.f39736g = Utils.bytesFromString(str2);
        this.f39737h = Utils.bytesFromString(str3);
    }

    private MBWayPaymentParams(Parcel parcel) {
        super(parcel);
        this.f39736g = Utils.readByteArray(parcel);
        this.f39737h = Utils.readByteArray(parcel);
    }
}
