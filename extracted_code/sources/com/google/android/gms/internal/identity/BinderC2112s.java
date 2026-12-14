package com.google.android.gms.internal.identity;

import Yb.h;
import android.location.Location;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.TaskUtil;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationSettingsResult;
import tc.C4874j;

/* renamed from: com.google.android.gms.internal.location.s, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class BinderC2112s extends h {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f29526b;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ C4874j f29527q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BinderC2112s(int i10, C4874j c4874j) {
        super("com.google.android.gms.location.internal.ISettingsCallbacks", 3);
        this.f29526b = i10;
        switch (i10) {
            case 1:
                this.f29527q = c4874j;
                super("com.google.android.gms.location.internal.IGeofencerCallbacks", 3);
                break;
            case 2:
                this.f29527q = c4874j;
                super("com.google.android.gms.location.internal.ILocationStatusCallback", 3);
                break;
            case 3:
                this.f29527q = c4874j;
                super("com.google.android.gms.location.internal.ILocationAvailabilityStatusCallback", 3);
                break;
            default:
                this.f29527q = c4874j;
                break;
        }
    }

    @Override // Yb.h
    public final boolean G0(int i10, Parcel parcel) {
        switch (this.f29526b) {
            case 0:
                if (i10 == 1) {
                    LocationSettingsResult locationSettingsResult = (LocationSettingsResult) AbstractC2105k.a(parcel, LocationSettingsResult.CREATOR);
                    AbstractC2105k.d(parcel);
                    TaskUtil.setResultOrApiException(locationSettingsResult.f30618a, new com.google.android.gms.location.h(locationSettingsResult), this.f29527q);
                    break;
                }
                break;
            case 1:
                int i11 = 13;
                C4874j c4874j = this.f29527q;
                if (i10 == 1) {
                    int readInt = parcel.readInt();
                    parcel.createStringArray();
                    AbstractC2105k.d(parcel);
                    if (readInt == 0 || (readInt >= 1000 && readInt < 1006)) {
                        i11 = readInt;
                    }
                    TaskUtil.setResultOrApiException(new Status(i11, null, null, null), c4874j);
                    break;
                } else if (i10 == 2) {
                    int readInt2 = parcel.readInt();
                    parcel.createStringArray();
                    AbstractC2105k.d(parcel);
                    if (readInt2 == 0 || (readInt2 >= 1000 && readInt2 < 1006)) {
                        i11 = readInt2;
                    }
                    TaskUtil.setResultOrApiException(new Status(i11, null, null, null), c4874j);
                    break;
                } else if (i10 == 3) {
                    int readInt3 = parcel.readInt();
                    AbstractC2105k.d(parcel);
                    if (readInt3 == 0 || (readInt3 >= 1000 && readInt3 < 1006)) {
                        i11 = readInt3;
                    }
                    TaskUtil.setResultOrApiException(new Status(i11, null, null, null), c4874j);
                    break;
                }
                break;
            case 2:
                if (i10 == 1) {
                    Status status = (Status) AbstractC2105k.a(parcel, Status.CREATOR);
                    Location location = (Location) AbstractC2105k.a(parcel, Location.CREATOR);
                    AbstractC2105k.d(parcel);
                    TaskUtil.setResultOrApiException(status, location, this.f29527q);
                    break;
                }
                break;
            default:
                if (i10 == 1) {
                    Status status2 = (Status) AbstractC2105k.a(parcel, Status.CREATOR);
                    LocationAvailability locationAvailability = (LocationAvailability) AbstractC2105k.a(parcel, LocationAvailability.CREATOR);
                    AbstractC2105k.d(parcel);
                    TaskUtil.setResultOrApiException(status2, locationAvailability, this.f29527q);
                    break;
                }
                break;
        }
        return true;
    }
}
