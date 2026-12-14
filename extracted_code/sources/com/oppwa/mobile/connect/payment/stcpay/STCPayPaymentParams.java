package com.oppwa.mobile.connect.payment.stcpay;

import android.os.Parcel;
import android.os.Parcelable;
import com.oppwa.mobile.connect.checkout.dialog.CheckoutConstants;
import com.oppwa.mobile.connect.exception.PaymentException;
import com.oppwa.mobile.connect.payment.PaymentParams;
import com.oppwa.mobile.connect.utils.Utils;
import java.lang.ref.SoftReference;
import java.util.Arrays;
import java.util.Map;
import java.util.regex.Pattern;

/* loaded from: classes4.dex */
public class STCPayPaymentParams extends PaymentParams {
    public static final Parcelable.Creator<STCPayPaymentParams> CREATOR = new a();

    /* renamed from: i, reason: collision with root package name */
    private static SoftReference<Pattern> f39794i;

    /* renamed from: g, reason: collision with root package name */
    private STCPayVerificationOption f39795g;

    /* renamed from: h, reason: collision with root package name */
    private byte[] f39796h;

    public class a implements Parcelable.Creator<STCPayPaymentParams> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public STCPayPaymentParams createFromParcel(Parcel parcel) {
            return new STCPayPaymentParams(parcel, (a) null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public STCPayPaymentParams[] newArray(int i10) {
            return new STCPayPaymentParams[i10];
        }
    }

    public static /* synthetic */ class b {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f39797a;

        static {
            int[] iArr = new int[STCPayVerificationOption.values().length];
            f39797a = iArr;
            try {
                iArr[STCPayVerificationOption.MOBILE_PHONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f39797a[STCPayVerificationOption.QR_CODE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public /* synthetic */ STCPayPaymentParams(Parcel parcel, a aVar) {
        this(parcel);
    }

    private static Pattern e() {
        if (f39794i == null) {
            f39794i = new SoftReference<>(Pattern.compile("^[0-9].*"));
        }
        return f39794i.get();
    }

    public static boolean isMobilePhoneNumberValid(String str) {
        return str != null && e().matcher(str).matches();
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
        STCPayPaymentParams sTCPayPaymentParams = (STCPayPaymentParams) obj;
        return Utils.compare(this.f39795g, sTCPayPaymentParams.f39795g) && Arrays.equals(this.f39796h, sTCPayPaymentParams.f39796h);
    }

    public String getMobilePhoneNumber() {
        return Utils.stringFromBytes(this.f39796h);
    }

    @Override // com.oppwa.mobile.connect.payment.PaymentParams
    public Map<String, String> getParamsForRequest() {
        Map<String, String> paramsForRequest = super.getParamsForRequest();
        int i10 = b.f39797a[this.f39795g.ordinal()];
        if (i10 == 1) {
            paramsForRequest.put("customParameters[SHOPPER_payment_mode]", "mobile");
            if (this.f39796h != null) {
                paramsForRequest.put("customer.mobile", getMobilePhoneNumber());
            }
        } else if (i10 == 2) {
            paramsForRequest.put("customParameters[SHOPPER_payment_mode]", "qr_code");
            return paramsForRequest;
        }
        return paramsForRequest;
    }

    public STCPayVerificationOption getVerificationOption() {
        return this.f39795g;
    }

    @Override // com.oppwa.mobile.connect.payment.PaymentParams
    public int hashCode() {
        int hashCode = super.hashCode() * 31;
        STCPayVerificationOption sTCPayVerificationOption = this.f39795g;
        return Arrays.hashCode(this.f39796h) + ((hashCode + (sTCPayVerificationOption != null ? sTCPayVerificationOption.hashCode() : 0)) * 31);
    }

    public void setMobilePhoneNumber(String str) {
        this.f39796h = Utils.bytesFromString(str);
    }

    @Override // com.oppwa.mobile.connect.payment.PaymentParams, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        super.writeToParcel(parcel, i10);
        parcel.writeParcelable(this.f39795g, 0);
        Utils.writeByteArray(parcel, this.f39796h);
    }

    public STCPayPaymentParams(String str, STCPayVerificationOption sTCPayVerificationOption) throws PaymentException {
        super(str, CheckoutConstants.PaymentBrands.STC_PAY);
        int i10 = b.f39797a[sTCPayVerificationOption.ordinal()];
        if (i10 == 1) {
            this.f39795g = STCPayVerificationOption.MOBILE_PHONE;
        } else {
            if (i10 != 2) {
                return;
            }
            this.f39795g = STCPayVerificationOption.QR_CODE;
        }
    }

    private STCPayPaymentParams(Parcel parcel) {
        super(parcel);
        this.f39795g = (STCPayVerificationOption) parcel.readParcelable(STCPayVerificationOption.class.getClassLoader());
        this.f39796h = Utils.readByteArray(parcel);
    }
}
