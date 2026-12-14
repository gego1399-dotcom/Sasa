package com.oppwa.mobile.connect.checkout.dialog;

import android.os.Parcel;
import android.os.Parcelable;
import com.oppwa.mobile.connect.exception.PaymentError;
import com.oppwa.mobile.connect.provider.Transaction;
import java.util.Objects;

/* loaded from: classes4.dex */
public class TransactionResult implements Parcelable {
    public static final Parcelable.Creator<TransactionResult> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    private final Transaction f39055a;

    /* renamed from: b, reason: collision with root package name */
    private final PaymentError f39056b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f39057c;

    public class a implements Parcelable.Creator<TransactionResult> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TransactionResult createFromParcel(Parcel parcel) {
            return new TransactionResult(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TransactionResult[] newArray(int i10) {
            return new TransactionResult[i10];
        }
    }

    public TransactionResult(Transaction transaction, PaymentError paymentError) {
        this.f39055a = transaction;
        this.f39056b = paymentError;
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
            TransactionResult transactionResult = (TransactionResult) obj;
            if (this.f39057c == transactionResult.f39057c && this.f39055a.equals(transactionResult.f39055a) && Objects.equals(this.f39056b, transactionResult.f39056b)) {
                return true;
            }
        }
        return false;
    }

    public PaymentError getError() {
        return this.f39056b;
    }

    public Transaction getTransaction() {
        return this.f39055a;
    }

    public int hashCode() {
        return Objects.hash(this.f39055a, this.f39056b, Boolean.valueOf(this.f39057c));
    }

    public boolean isHandled() {
        return this.f39057c;
    }

    public void setHandled(boolean z5) {
        this.f39057c = z5;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeParcelable(this.f39055a, 0);
        parcel.writeParcelable(this.f39056b, 0);
        parcel.writeByte(this.f39057c ? (byte) 1 : (byte) 0);
    }

    public TransactionResult(Parcel parcel) {
        this.f39055a = (Transaction) parcel.readParcelable(Transaction.class.getClassLoader());
        this.f39056b = (PaymentError) parcel.readParcelable(PaymentError.class.getClassLoader());
        this.f39057c = parcel.readByte() != 0;
    }
}
