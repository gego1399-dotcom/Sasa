package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import h5.C3546a;
import za.f;

/* loaded from: classes3.dex */
public final class LatLng extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<LatLng> CREATOR = new C3546a(19);

    /* renamed from: a, reason: collision with root package name */
    public final double f30723a;

    /* renamed from: b, reason: collision with root package name */
    public final double f30724b;

    public LatLng(double d7, double d8) {
        if (d8 < -180.0d || d8 >= 180.0d) {
            this.f30724b = ((((d8 - 180.0d) % 360.0d) + 360.0d) % 360.0d) - 180.0d;
        } else {
            this.f30724b = d8;
        }
        this.f30723a = Math.max(-90.0d, Math.min(90.0d, d7));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LatLng)) {
            return false;
        }
        LatLng latLng = (LatLng) obj;
        return Double.doubleToLongBits(this.f30723a) == Double.doubleToLongBits(latLng.f30723a) && Double.doubleToLongBits(this.f30724b) == Double.doubleToLongBits(latLng.f30724b);
    }

    public final int hashCode() {
        long doubleToLongBits = Double.doubleToLongBits(this.f30723a);
        long j10 = doubleToLongBits ^ (doubleToLongBits >>> 32);
        long doubleToLongBits2 = Double.doubleToLongBits(this.f30724b);
        return ((((int) j10) + 31) * 31) + ((int) (doubleToLongBits2 ^ (doubleToLongBits2 >>> 32)));
    }

    public final String toString() {
        return "lat/lng: (" + this.f30723a + "," + this.f30724b + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = f.V0(20293, parcel);
        f.U0(parcel, 2, 8);
        parcel.writeDouble(this.f30723a);
        f.U0(parcel, 3, 8);
        parcel.writeDouble(this.f30724b);
        f.W0(V0, parcel);
    }
}
