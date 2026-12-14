package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.huawei.hms.flutter.map.constants.Param;
import h5.C3546a;
import lc.e;
import za.f;

/* loaded from: classes3.dex */
public final class LatLngBounds extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<LatLngBounds> CREATOR = new C3546a(18);

    /* renamed from: a, reason: collision with root package name */
    public final LatLng f30725a;

    /* renamed from: b, reason: collision with root package name */
    public final LatLng f30726b;

    public LatLngBounds(LatLng latLng, LatLng latLng2) {
        Preconditions.checkNotNull(latLng, "southwest must not be null.");
        Preconditions.checkNotNull(latLng2, "northeast must not be null.");
        double d7 = latLng2.f30723a;
        double d8 = latLng.f30723a;
        Preconditions.checkArgument(d7 >= d8, "southern latitude exceeds northern latitude (%s > %s)", Double.valueOf(d8), Double.valueOf(latLng2.f30723a));
        this.f30725a = latLng;
        this.f30726b = latLng2;
    }

    public static e f() {
        e eVar = new e();
        eVar.f51368a = Double.POSITIVE_INFINITY;
        eVar.f51369b = Double.NEGATIVE_INFINITY;
        eVar.f51370c = Double.NaN;
        eVar.f51371d = Double.NaN;
        return eVar;
    }

    public final boolean R(LatLng latLng) {
        LatLng latLng2 = (LatLng) Preconditions.checkNotNull(latLng, "point must not be null.");
        double d7 = latLng2.f30723a;
        LatLng latLng3 = this.f30725a;
        if (latLng3.f30723a > d7) {
            return false;
        }
        LatLng latLng4 = this.f30726b;
        if (d7 > latLng4.f30723a) {
            return false;
        }
        double d8 = latLng2.f30724b;
        double d10 = latLng3.f30724b;
        double d11 = latLng4.f30724b;
        return d10 <= d11 ? d10 <= d8 && d8 <= d11 : d10 <= d8 || d8 <= d11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LatLngBounds)) {
            return false;
        }
        LatLngBounds latLngBounds = (LatLngBounds) obj;
        return this.f30725a.equals(latLngBounds.f30725a) && this.f30726b.equals(latLngBounds.f30726b);
    }

    public final int hashCode() {
        return Objects.hashCode(this.f30725a, this.f30726b);
    }

    public final String toString() {
        return Objects.toStringHelper(this).add(Param.SOUTHWEST, this.f30725a).add(Param.NORTHEAST, this.f30726b).toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = f.V0(20293, parcel);
        f.O0(parcel, 2, this.f30725a, i10);
        f.O0(parcel, 3, this.f30726b, i10);
        f.W0(V0, parcel);
    }
}
