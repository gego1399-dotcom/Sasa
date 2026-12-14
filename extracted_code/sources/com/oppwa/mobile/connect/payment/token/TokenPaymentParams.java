package com.oppwa.mobile.connect.payment.token;

import android.os.Parcel;
import android.os.Parcelable;
import com.oppwa.mobile.connect.exception.PaymentError;
import com.oppwa.mobile.connect.exception.PaymentException;
import com.oppwa.mobile.connect.payment.card.BaseCardPaymentParams;
import com.oppwa.mobile.connect.utils.Utils;
import java.lang.ref.SoftReference;
import java.util.Map;
import java.util.regex.Pattern;

/* loaded from: classes4.dex */
public class TokenPaymentParams extends BaseCardPaymentParams {
    public static final Parcelable.Creator<TokenPaymentParams> CREATOR = new a();

    /* renamed from: k, reason: collision with root package name */
    private static SoftReference<Pattern> f39810k;

    /* renamed from: j, reason: collision with root package name */
    private final String f39811j;

    public class a implements Parcelable.Creator<TokenPaymentParams> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TokenPaymentParams createFromParcel(Parcel parcel) {
            return new TokenPaymentParams(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TokenPaymentParams[] newArray(int i10) {
            return new TokenPaymentParams[i10];
        }
    }

    public /* synthetic */ TokenPaymentParams(Parcel parcel, a aVar) {
        this(parcel);
    }

    private static Pattern e() {
        SoftReference<Pattern> softReference = f39810k;
        if (softReference == null || softReference.get() == null) {
            f39810k = new SoftReference<>(Pattern.compile("[a-zA-Z0-9]{32}"));
        }
        return f39810k.get();
    }

    public static boolean isTokenIdValid(String str) {
        return str != null && e().matcher(str).matches();
    }

    @Override // com.oppwa.mobile.connect.payment.card.BaseCardPaymentParams, com.oppwa.mobile.connect.payment.PaymentParams, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.oppwa.mobile.connect.payment.card.BaseCardPaymentParams, com.oppwa.mobile.connect.payment.PaymentParams
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass() && super.equals(obj)) {
            return Utils.compare(this.f39811j, ((TokenPaymentParams) obj).f39811j);
        }
        return false;
    }

    @Override // com.oppwa.mobile.connect.payment.card.BaseCardPaymentParams, com.oppwa.mobile.connect.payment.PaymentParams
    public Map<String, String> getParamsForRequest() {
        Map<String, String> paramsForRequest = super.getParamsForRequest();
        paramsForRequest.put("registrationId", this.f39811j);
        return paramsForRequest;
    }

    public String getTokenId() {
        return this.f39811j;
    }

    @Override // com.oppwa.mobile.connect.payment.card.BaseCardPaymentParams, com.oppwa.mobile.connect.payment.PaymentParams
    public int hashCode() {
        return this.f39811j.hashCode() + (super.hashCode() * 31);
    }

    @Override // com.oppwa.mobile.connect.payment.card.BaseCardPaymentParams, com.oppwa.mobile.connect.payment.PaymentParams, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        super.writeToParcel(parcel, i10);
        parcel.writeString(this.f39811j);
    }

    public TokenPaymentParams(String str, String str2, String str3) throws PaymentException {
        super(str, str3);
        if (!isTokenIdValid(str2)) {
            throw new PaymentException(PaymentError.getPaymentParamsTokenInvalidError());
        }
        this.f39811j = str2;
    }

    public TokenPaymentParams(String str, String str2, String str3, String str4) throws PaymentException {
        this(str, str2, str3);
        if (str4 != null && !BaseCardPaymentParams.isCvvValid(str4)) {
            throw new PaymentException(PaymentError.getPaymentParamsCardCvvInvalidError());
        }
        a(str4);
    }

    private TokenPaymentParams(Parcel parcel) {
        super(parcel);
        this.f39811j = parcel.readString();
    }
}
