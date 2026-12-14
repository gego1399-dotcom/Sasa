package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.huawei.hms.flutter.map.constants.Param;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import h5.C3546a;
import za.f;

/* loaded from: classes3.dex */
public final class CameraPosition extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<CameraPosition> CREATOR = new C3546a(9);

    /* renamed from: a, reason: collision with root package name */
    public final LatLng f30691a;

    /* renamed from: b, reason: collision with root package name */
    public final float f30692b;

    /* renamed from: c, reason: collision with root package name */
    public final float f30693c;

    /* renamed from: d, reason: collision with root package name */
    public final float f30694d;

    public CameraPosition(LatLng latLng, float f6, float f10, float f11) {
        Preconditions.checkNotNull(latLng, "camera target must not be null.");
        boolean z5 = false;
        if (f10 >= BitmapDescriptorFactory.HUE_RED && f10 <= 90.0f) {
            z5 = true;
        }
        Preconditions.checkArgument(z5, "Tilt needs to be between 0 and 90 inclusive: %s", Float.valueOf(f10));
        this.f30691a = latLng;
        this.f30692b = f6;
        this.f30693c = f10 + BitmapDescriptorFactory.HUE_RED;
        this.f30694d = (((double) f11) <= 0.0d ? (f11 % 360.0f) + 360.0f : f11) % 360.0f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CameraPosition)) {
            return false;
        }
        CameraPosition cameraPosition = (CameraPosition) obj;
        return this.f30691a.equals(cameraPosition.f30691a) && Float.floatToIntBits(this.f30692b) == Float.floatToIntBits(cameraPosition.f30692b) && Float.floatToIntBits(this.f30693c) == Float.floatToIntBits(cameraPosition.f30693c) && Float.floatToIntBits(this.f30694d) == Float.floatToIntBits(cameraPosition.f30694d);
    }

    public final int hashCode() {
        return Objects.hashCode(this.f30691a, Float.valueOf(this.f30692b), Float.valueOf(this.f30693c), Float.valueOf(this.f30694d));
    }

    public final String toString() {
        return Objects.toStringHelper(this).add(Param.TARGET, this.f30691a).add(Param.ZOOM, Float.valueOf(this.f30692b)).add(Param.TILT, Float.valueOf(this.f30693c)).add(Param.BEARING, Float.valueOf(this.f30694d)).toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = f.V0(20293, parcel);
        f.O0(parcel, 2, this.f30691a, i10);
        f.U0(parcel, 3, 4);
        parcel.writeFloat(this.f30692b);
        f.U0(parcel, 4, 4);
        parcel.writeFloat(this.f30693c);
        f.U0(parcel, 5, 4);
        parcel.writeFloat(this.f30694d);
        f.W0(V0, parcel);
    }
}
