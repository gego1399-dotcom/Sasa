package com.google.android.gms.recaptchabase;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import nc.x1;
import za.f;

/* loaded from: classes3.dex */
public final class InitResult extends AbstractSafeParcelable {
    public static final Parcelable.Creator<InitResult> CREATOR = new x1(5);

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof InitResult);
    }

    public final int hashCode() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        f.W0(f.V0(20293, parcel), parcel);
    }
}
