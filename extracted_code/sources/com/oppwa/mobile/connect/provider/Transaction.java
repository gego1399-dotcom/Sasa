package com.oppwa.mobile.connect.provider;

import android.os.Parcel;
import android.os.Parcelable;
import com.oppwa.mobile.connect.exception.PaymentError;
import com.oppwa.mobile.connect.exception.PaymentException;
import com.oppwa.mobile.connect.payment.PaymentParams;
import com.oppwa.mobile.connect.provider.model.yookassa.YooKassaInfo;
import com.oppwa.mobile.connect.utils.ParcelUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/* loaded from: classes4.dex */
public class Transaction implements Parcelable {
    public static final String AFTERPAY_PACIFIC_CALLBACK_URL_KEY = "callbackUrl";
    public static final String AFTERPAY_PACIFIC_FAILURE_CALLBACK_URL_KEY = "failureCallbackUrl";
    public static final String AFTERPAY_PACIFIC_REDIRECT_URL = "redirectCheckoutUrl";
    public static final String BANCONTACT_LINK_APP_SCHEME_URL_KEY = "secureTransactionId";
    public static final String CASH_APP_PAY_CALLBACK_URL_KEY = "callbackUrl";
    public static final String CASH_APP_PAY_FAILURE_CALLBACK_URL_KEY = "failureCallbackUrl";
    public static final String CASH_APP_PAY_TOKEN_KEY = "clientToken";
    public static final Parcelable.Creator<Transaction> CREATOR = new a();
    public static final String KLARNA_INLINE_CALLBACK_URL_KEY = "callbackUrl";
    public static final String KLARNA_INLINE_CLIENT_TOKEN_KEY = "clientToken";
    public static final String KLARNA_INLINE_FAILURE_CALLBACK_URL_KEY = "failureCallbackUrl";
    public static final String KLARNA_INLINE_INITIAL_TRANSACTION_ID = "connectorId";

    /* renamed from: a, reason: collision with root package name */
    private final PaymentParams f39843a;

    /* renamed from: b, reason: collision with root package name */
    private TransactionType f39844b;

    /* renamed from: c, reason: collision with root package name */
    private String f39845c;

    /* renamed from: d, reason: collision with root package name */
    private String f39846d;

    /* renamed from: e, reason: collision with root package name */
    private ThreeDS2Info f39847e;

    /* renamed from: f, reason: collision with root package name */
    private YooKassaInfo f39848f;

    /* renamed from: g, reason: collision with root package name */
    private Map<String, String> f39849g;

    public class a implements Parcelable.Creator<Transaction> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Transaction createFromParcel(Parcel parcel) {
            return new Transaction(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Transaction[] newArray(int i10) {
            return new Transaction[i10];
        }
    }

    public /* synthetic */ Transaction(Parcel parcel, a aVar) {
        this(parcel);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ IllegalStateException a() {
        return new IllegalStateException("TransactionType can't be null");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ IllegalStateException b() {
        return new IllegalStateException("PaymentParams can't be null");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ IllegalStateException c() {
        return new IllegalStateException("BrandSpecificInfo can't be null");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ PaymentException d() {
        return new PaymentException(PaymentError.getThreeDS2Error("ThreeDS2Info can't be null"));
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            Transaction transaction = (Transaction) obj;
            if (Objects.equals(this.f39843a, transaction.f39843a) && this.f39844b == transaction.f39844b && Objects.equals(this.f39845c, transaction.f39845c) && Objects.equals(this.f39846d, transaction.f39846d) && Objects.equals(this.f39847e, transaction.f39847e) && Objects.equals(this.f39848f, transaction.f39848f) && Objects.equals(this.f39849g, transaction.f39849g)) {
                return true;
            }
        }
        return false;
    }

    public Map<String, String> getBrandSpecificInfo() {
        return this.f39849g;
    }

    public PaymentParams getPaymentParams() {
        return this.f39843a;
    }

    public String getRedirectUrl() {
        return this.f39845c;
    }

    public ThreeDS2Info getThreeDS2Info() {
        return this.f39847e;
    }

    public String getThreeDS2MethodRedirectUrl() {
        return this.f39846d;
    }

    public TransactionType getTransactionType() {
        return this.f39844b;
    }

    public YooKassaInfo getYooKassaInfo() {
        return this.f39848f;
    }

    public int hashCode() {
        return Objects.hash(this.f39843a, this.f39844b, this.f39845c, this.f39846d, this.f39847e, this.f39848f, this.f39849g);
    }

    public ThreeDS2Info requireThreeDS2Info() throws PaymentException {
        return (ThreeDS2Info) Optional.ofNullable(this.f39847e).orElseThrow(new com.oppwa.mobile.connect.payment.token.a(23));
    }

    public void setRedirectUrl(String str) {
        this.f39845c = str;
    }

    public void setThreeDS2Info(ThreeDS2Info threeDS2Info) {
        this.f39847e = threeDS2Info;
    }

    public void setTransactionType(TransactionType transactionType) {
        this.f39844b = transactionType;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeParcelable(this.f39844b, 0);
        parcel.writeParcelable(this.f39843a, 0);
        parcel.writeString(this.f39845c);
        parcel.writeString(this.f39846d);
        parcel.writeParcelable(this.f39847e, 0);
        parcel.writeParcelable(this.f39848f, 0);
        ParcelUtils.writeStringMap(parcel, this.f39849g);
    }

    public Transaction(PaymentParams paymentParams) throws PaymentException {
        this.f39844b = TransactionType.SYNC;
        this.f39849g = new HashMap();
        if (paymentParams == null) {
            throw new PaymentException(PaymentError.getPaymentParamsInvalidError());
        }
        this.f39843a = paymentParams;
    }

    private Transaction(Parcel parcel) {
        this.f39844b = TransactionType.SYNC;
        this.f39849g = new HashMap();
        this.f39844b = (TransactionType) Optional.ofNullable((TransactionType) parcel.readParcelable(TransactionType.class.getClassLoader())).orElseThrow(new com.oppwa.mobile.connect.payment.token.a(24));
        this.f39843a = (PaymentParams) Optional.ofNullable((PaymentParams) parcel.readParcelable(PaymentParams.class.getClassLoader())).orElseThrow(new com.oppwa.mobile.connect.payment.token.a(25));
        this.f39845c = parcel.readString();
        this.f39846d = parcel.readString();
        this.f39847e = (ThreeDS2Info) parcel.readParcelable(ThreeDS2Info.class.getClassLoader());
        this.f39848f = (YooKassaInfo) parcel.readParcelable(YooKassaInfo.class.getClassLoader());
        this.f39849g = (Map) Optional.ofNullable(ParcelUtils.readStringMap(parcel)).orElseThrow(new com.oppwa.mobile.connect.payment.token.a(26));
    }
}
