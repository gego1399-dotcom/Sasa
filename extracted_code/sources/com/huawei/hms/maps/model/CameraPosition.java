package com.huawei.hms.maps.model;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import com.huawei.hms.common.parcel.ParcelReader;
import com.huawei.hms.common.parcel.ParcelWrite;
import com.huawei.hms.common.util.Objects;
import com.huawei.hms.maps.HuaweiMapOptions;

/* loaded from: classes4.dex */
public class CameraPosition implements Parcelable {
    public static final float BEARING_360 = 360.0f;
    public static final Parcelable.Creator<CameraPosition> CREATOR = new Parcelable.Creator<CameraPosition>() { // from class: com.huawei.hms.maps.model.CameraPosition.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CameraPosition createFromParcel(Parcel parcel) {
            return new CameraPosition(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CameraPosition[] newArray(int i10) {
            return new CameraPosition[i10];
        }
    };
    public static final int TILT_90 = 90;
    public final float bearing;
    public final LatLng target;
    public final float tilt;
    public final float zoom;

    public static class Builder {

        /* renamed from: a, reason: collision with root package name */
        private LatLng f34567a;

        /* renamed from: b, reason: collision with root package name */
        private float f34568b;

        /* renamed from: c, reason: collision with root package name */
        private float f34569c;

        /* renamed from: d, reason: collision with root package name */
        private float f34570d;

        public Builder() {
        }

        public Builder bearing(float f6) {
            this.f34570d = f6;
            return this;
        }

        public CameraPosition build() {
            return new CameraPosition(this.f34567a, this.f34568b, this.f34569c, this.f34570d);
        }

        public Builder target(LatLng latLng) {
            this.f34567a = latLng;
            return this;
        }

        public Builder tilt(float f6) {
            this.f34569c = f6;
            return this;
        }

        public Builder zoom(float f6) {
            this.f34568b = f6;
            return this;
        }

        public Builder(CameraPosition cameraPosition) {
            this.f34567a = cameraPosition.target;
            this.f34568b = cameraPosition.zoom;
            this.f34569c = cameraPosition.tilt;
            this.f34570d = cameraPosition.bearing;
        }
    }

    public CameraPosition(Parcel parcel) {
        ParcelReader parcelReader = new ParcelReader(parcel);
        this.target = (LatLng) parcelReader.readParcelable(2, LatLng.CREATOR, null);
        this.zoom = parcelReader.readFloat(3, BitmapDescriptorFactory.HUE_RED);
        this.tilt = parcelReader.readFloat(4, BitmapDescriptorFactory.HUE_RED);
        this.bearing = parcelReader.readFloat(5, BitmapDescriptorFactory.HUE_RED);
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CameraPosition createFromAttributes(Context context, AttributeSet attributeSet) {
        return HuaweiMapOptions.buildCameraPosition(context, attributeSet);
    }

    public static CameraPosition fromLatLngZoom(LatLng latLng, float f6) {
        return new CameraPosition(latLng, f6, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CameraPosition)) {
            return false;
        }
        CameraPosition cameraPosition = (CameraPosition) obj;
        return this.target.equals(cameraPosition.target) && Float.floatToIntBits(this.zoom) == Float.floatToIntBits(cameraPosition.zoom) && Float.floatToIntBits(this.tilt) == Float.floatToIntBits(cameraPosition.tilt) && Float.floatToIntBits(this.bearing) == Float.floatToIntBits(cameraPosition.bearing);
    }

    public final int hashCode() {
        return Objects.hashCode(this.target, Float.valueOf(this.zoom), Float.valueOf(this.tilt), Float.valueOf(this.bearing));
    }

    public final String toString() {
        return getClass().getSimpleName() + ":{bearing=" + this.bearing + ",zoom=" + this.zoom + ",tilt=" + this.tilt + ",target=" + this.target + "}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        ParcelWrite parcelWrite = new ParcelWrite(parcel);
        int beginObjectHeader = parcelWrite.beginObjectHeader();
        parcelWrite.writeParcelable(2, this.target, i10, false);
        parcelWrite.writeFloat(3, this.zoom);
        parcelWrite.writeFloat(4, this.tilt);
        parcelWrite.writeFloat(5, this.bearing);
        parcelWrite.finishObjectHeader(beginObjectHeader);
    }

    public CameraPosition(LatLng latLng, float f6, float f10, float f11) {
        if (latLng == null) {
            throw new NullPointerException("camera target is null");
        }
        this.target = latLng;
        this.zoom = f6;
        if (f10 < BitmapDescriptorFactory.HUE_RED || f10 > 90.0f) {
            throw new IllegalArgumentException("Tilt needs to be between 0 and 90 inclusive");
        }
        this.tilt = f10 + BitmapDescriptorFactory.HUE_RED;
        this.bearing = (((double) f11) <= 0.0d ? (f11 % 360.0f) + 360.0f : f11) % 360.0f;
    }

    public static Builder builder(CameraPosition cameraPosition) {
        return new Builder(cameraPosition);
    }
}
