package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* loaded from: classes3.dex */
public final class LocationSettingsResult extends AbstractSafeParcelable implements Fb.k {
    public static final Parcelable.Creator<LocationSettingsResult> CREATOR = new k(6);

    /* renamed from: a, reason: collision with root package name */
    public final Status f30618a;

    /* renamed from: b, reason: collision with root package name */
    public final LocationSettingsStates f30619b;

    public LocationSettingsResult(Status status, LocationSettingsStates locationSettingsStates) {
        this.f30618a = status;
        this.f30619b = locationSettingsStates;
    }

    @Override // Fb.k
    public final Status getStatus() {
        return this.f30618a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = za.f.V0(20293, parcel);
        za.f.O0(parcel, 1, this.f30618a, i10);
        za.f.O0(parcel, 2, this.f30619b, i10);
        za.f.W0(V0, parcel);
    }
}
