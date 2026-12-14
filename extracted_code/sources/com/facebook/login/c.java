package com.facebook.login;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.login.DeviceAuthDialog;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class c implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        Intrinsics.d(parcel, "parcel");
        DeviceAuthDialog.RequestState requestState = new DeviceAuthDialog.RequestState();
        requestState.f26797a = parcel.readString();
        requestState.f26798b = parcel.readString();
        requestState.f26799c = parcel.readString();
        requestState.f26800d = parcel.readLong();
        requestState.f26801e = parcel.readLong();
        return requestState;
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i10) {
        return new DeviceAuthDialog.RequestState[i10];
    }
}
