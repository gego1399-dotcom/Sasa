package com.oppwa.mobile.connect.payment.stcpay;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes4.dex */
public enum STCPayVerificationOption implements Parcelable {
    MOBILE_PHONE,
    QR_CODE;

    public static final Parcelable.Creator<STCPayVerificationOption> CREATOR = new Parcelable.Creator<STCPayVerificationOption>() { // from class: com.oppwa.mobile.connect.payment.stcpay.STCPayVerificationOption.a
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public STCPayVerificationOption createFromParcel(Parcel parcel) {
            return STCPayVerificationOption.values()[parcel.readInt()];
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public STCPayVerificationOption[] newArray(int i10) {
            return new STCPayVerificationOption[i10];
        }
    };

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(ordinal());
    }
}
