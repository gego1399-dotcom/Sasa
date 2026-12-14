package com.oppwa.mobile.connect.checkout.meta;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes4.dex */
public enum CheckoutSecurityPolicyMode implements Parcelable {
    DEVICE_AUTH_REQUIRED,
    DEVICE_AUTH_REQUIRED_IF_AVAILABLE,
    DEVICE_AUTH_NOT_REQUIRED;

    public static final Parcelable.Creator<CheckoutSecurityPolicyMode> CREATOR = new Parcelable.Creator<CheckoutSecurityPolicyMode>() { // from class: com.oppwa.mobile.connect.checkout.meta.CheckoutSecurityPolicyMode.a
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CheckoutSecurityPolicyMode createFromParcel(Parcel parcel) {
            return CheckoutSecurityPolicyMode.values()[parcel.readInt()];
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CheckoutSecurityPolicyMode[] newArray(int i10) {
            return new CheckoutSecurityPolicyMode[i10];
        }
    };

    public static CheckoutSecurityPolicyMode getByName(String str) {
        for (CheckoutSecurityPolicyMode checkoutSecurityPolicyMode : values()) {
            if (checkoutSecurityPolicyMode.name().equalsIgnoreCase(str)) {
                return checkoutSecurityPolicyMode;
            }
        }
        return null;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(ordinal());
    }
}
