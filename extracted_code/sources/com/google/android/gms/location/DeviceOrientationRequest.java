package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* loaded from: classes3.dex */
public final class DeviceOrientationRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<DeviceOrientationRequest> CREATOR = new k(20);

    /* renamed from: a, reason: collision with root package name */
    public final long f30609a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f30610b;

    public DeviceOrientationRequest(long j10, boolean z5) {
        this.f30609a = j10;
        this.f30610b = z5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DeviceOrientationRequest)) {
            return false;
        }
        DeviceOrientationRequest deviceOrientationRequest = (DeviceOrientationRequest) obj;
        return this.f30609a == deviceOrientationRequest.f30609a && this.f30610b == deviceOrientationRequest.f30610b;
    }

    public final int hashCode() {
        return Objects.hashCode(Long.valueOf(this.f30609a), Boolean.valueOf(this.f30610b));
    }

    public final String toString() {
        long j10 = this.f30609a;
        int length = String.valueOf(j10).length();
        String str = true != this.f30610b ? "" : ", withVelocity";
        StringBuilder sb2 = new StringBuilder(str.length() + length + 46 + 1);
        sb2.append("DeviceOrientationRequest[samplingPeriodMicros=");
        sb2.append(j10);
        sb2.append(str);
        sb2.append("]");
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = za.f.V0(20293, parcel);
        za.f.U0(parcel, 2, 8);
        parcel.writeLong(this.f30609a);
        za.f.U0(parcel, 6, 4);
        parcel.writeInt(this.f30610b ? 1 : 0);
        za.f.W0(V0, parcel);
    }
}
