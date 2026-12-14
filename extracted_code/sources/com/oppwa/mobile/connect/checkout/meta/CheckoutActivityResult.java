package com.oppwa.mobile.connect.checkout.meta;

import android.os.Parcel;
import android.os.Parcelable;
import com.oppwa.mobile.connect.exception.PaymentError;
import com.oppwa.mobile.connect.provider.Transaction;
import java.util.Objects;

/* loaded from: classes4.dex */
public class CheckoutActivityResult implements Parcelable {
    public static final Parcelable.Creator<CheckoutActivityResult> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    private final Transaction f39276a;

    /* renamed from: b, reason: collision with root package name */
    private final PaymentError f39277b;

    /* renamed from: c, reason: collision with root package name */
    private final String f39278c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f39279d;

    public static class Builder {

        /* renamed from: a, reason: collision with root package name */
        private Transaction f39280a;

        /* renamed from: b, reason: collision with root package name */
        private PaymentError f39281b;

        /* renamed from: c, reason: collision with root package name */
        private String f39282c;

        /* renamed from: d, reason: collision with root package name */
        private boolean f39283d;

        public CheckoutActivityResult build() {
            return new CheckoutActivityResult(this, (a) null);
        }

        public Builder setCanceled(boolean z5) {
            this.f39283d = z5;
            return this;
        }

        public Builder setPaymentError(PaymentError paymentError) {
            this.f39281b = paymentError;
            return this;
        }

        public Builder setResourcePath(String str) {
            this.f39282c = str;
            return this;
        }

        public Builder setTransaction(Transaction transaction) {
            this.f39280a = transaction;
            return this;
        }
    }

    public class a implements Parcelable.Creator<CheckoutActivityResult> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CheckoutActivityResult createFromParcel(Parcel parcel) {
            return new CheckoutActivityResult(parcel, (a) null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CheckoutActivityResult[] newArray(int i10) {
            return new CheckoutActivityResult[i10];
        }
    }

    public /* synthetic */ CheckoutActivityResult(Parcel parcel, a aVar) {
        this(parcel);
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
            CheckoutActivityResult checkoutActivityResult = (CheckoutActivityResult) obj;
            if (this.f39279d == checkoutActivityResult.f39279d && Objects.equals(this.f39276a, checkoutActivityResult.f39276a) && Objects.equals(this.f39277b, checkoutActivityResult.f39277b) && Objects.equals(this.f39278c, checkoutActivityResult.f39278c)) {
                return true;
            }
        }
        return false;
    }

    public PaymentError getPaymentError() {
        return this.f39277b;
    }

    public String getResourcePath() {
        return this.f39278c;
    }

    public Transaction getTransaction() {
        return this.f39276a;
    }

    public int hashCode() {
        return Objects.hash(this.f39276a, this.f39277b, this.f39278c, Boolean.valueOf(this.f39279d));
    }

    public boolean isCanceled() {
        return this.f39279d;
    }

    public boolean isErrored() {
        return this.f39277b != null;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeParcelable(this.f39276a, 0);
        parcel.writeParcelable(this.f39277b, 0);
        parcel.writeString(this.f39278c);
        parcel.writeByte(this.f39279d ? (byte) 1 : (byte) 0);
    }

    public /* synthetic */ CheckoutActivityResult(Builder builder, a aVar) {
        this(builder);
    }

    private CheckoutActivityResult(Builder builder) {
        this.f39276a = builder.f39280a;
        this.f39277b = builder.f39281b;
        this.f39278c = builder.f39282c;
        this.f39279d = builder.f39283d;
    }

    private CheckoutActivityResult(Parcel parcel) {
        this.f39276a = (Transaction) parcel.readParcelable(Transaction.class.getClassLoader());
        this.f39277b = (PaymentError) parcel.readParcelable(PaymentError.class.getClassLoader());
        this.f39278c = parcel.readString();
        this.f39279d = parcel.readByte() != 0;
    }
}
