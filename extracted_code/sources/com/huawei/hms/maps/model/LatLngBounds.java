package com.huawei.hms.maps.model;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import com.huawei.hms.common.Preconditions;
import com.huawei.hms.common.parcel.ParcelReader;
import com.huawei.hms.common.parcel.ParcelWrite;
import com.huawei.hms.common.util.Objects;
import com.huawei.hms.maps.HuaweiMapOptions;
import java.math.BigDecimal;

/* loaded from: classes4.dex */
public class LatLngBounds implements Parcelable {
    public static final Parcelable.Creator<LatLngBounds> CREATOR = new Parcelable.Creator<LatLngBounds>() { // from class: com.huawei.hms.maps.model.LatLngBounds.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public LatLngBounds createFromParcel(Parcel parcel) {
            return new LatLngBounds(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public LatLngBounds[] newArray(int i10) {
            return new LatLngBounds[i10];
        }
    };
    public final LatLng northeast;
    public final LatLng southwest;

    public static final class Builder {

        /* renamed from: a, reason: collision with root package name */
        private double f34636a = Double.MAX_VALUE;

        /* renamed from: b, reason: collision with root package name */
        private double f34637b = -1.7976931348623157E308d;

        /* renamed from: c, reason: collision with root package name */
        private double f34638c = Double.NaN;

        /* renamed from: d, reason: collision with root package name */
        private double f34639d = Double.NaN;

        public LatLngBounds build() {
            Preconditions.checkState(!Double.isNaN(this.f34638c), "no points in the bounds");
            return new LatLngBounds(new LatLng(this.f34636a, this.f34638c), new LatLng(this.f34637b, this.f34639d));
        }

        /* JADX WARN: Code restructure failed: missing block: B:12:0x004c, code lost:
        
            if (java.lang.Math.abs(r0 - r2) >= 1.0E-6d) goto L16;
         */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x0070, code lost:
        
            if (java.lang.Math.abs(r0 - r2) >= 1.0E-6d) goto L16;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public com.huawei.hms.maps.model.LatLngBounds.Builder include(com.huawei.hms.maps.model.LatLng r11) {
            /*
                r10 = this;
                double r0 = r10.f34636a
                double r2 = r11.latitude
                double r0 = java.lang.Math.min(r0, r2)
                r10.f34636a = r0
                double r0 = r10.f34637b
                double r2 = r11.latitude
                double r0 = java.lang.Math.max(r0, r2)
                r10.f34637b = r0
                double r0 = r11.longitude
                double r2 = r10.f34638c
                double r4 = r10.f34639d
                int r11 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                r6 = 1
                r7 = 0
                r8 = 4517329193108106637(0x3eb0c6f7a0b5ed8d, double:1.0E-6)
                if (r11 < 0) goto L53
                double r2 = r2 - r4
                double r2 = java.lang.Math.abs(r2)
                int r11 = (r2 > r8 ? 1 : (r2 == r8 ? 0 : -1))
                if (r11 >= 0) goto L2f
                goto L53
            L2f:
                double r2 = r10.f34638c
                int r11 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
                if (r11 < 0) goto L51
                double r2 = r2 - r0
                double r2 = java.lang.Math.abs(r2)
                int r11 = (r2 > r8 ? 1 : (r2 == r8 ? 0 : -1))
                if (r11 < 0) goto L51
                double r2 = r10.f34639d
                int r11 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r11 < 0) goto L51
                double r2 = r0 - r2
                double r2 = java.lang.Math.abs(r2)
                int r11 = (r2 > r8 ? 1 : (r2 == r8 ? 0 : -1))
                if (r11 >= 0) goto L4f
                goto L51
            L4f:
                r11 = r7
                goto L73
            L51:
                r11 = r6
                goto L73
            L53:
                double r2 = r10.f34638c
                int r11 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
                if (r11 < 0) goto L62
                double r2 = r2 - r0
                double r2 = java.lang.Math.abs(r2)
                int r11 = (r2 > r8 ? 1 : (r2 == r8 ? 0 : -1))
                if (r11 >= 0) goto L4f
            L62:
                double r2 = r10.f34639d
                int r11 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r11 < 0) goto L51
                double r2 = r0 - r2
                double r2 = java.lang.Math.abs(r2)
                int r11 = (r2 > r8 ? 1 : (r2 == r8 ? 0 : -1))
                if (r11 >= 0) goto L4f
                goto L51
            L73:
                double r2 = r10.f34638c
                double r2 = com.huawei.hms.maps.model.LatLngBounds.a(r2, r0)
                double r4 = r10.f34639d
                double r4 = com.huawei.hms.maps.model.LatLngBounds.b(r4, r0)
                int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                if (r2 >= 0) goto L84
                goto L85
            L84:
                r6 = r7
            L85:
                double r2 = r10.f34638c
                boolean r2 = java.lang.Double.isNaN(r2)
                if (r2 == 0) goto L90
                r10.f34638c = r0
                goto L98
            L90:
                if (r11 == 0) goto L93
                return r10
            L93:
                if (r6 == 0) goto L98
                r10.f34638c = r0
                return r10
            L98:
                r10.f34639d = r0
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.maps.model.LatLngBounds.Builder.include(com.huawei.hms.maps.model.LatLng):com.huawei.hms.maps.model.LatLngBounds$Builder");
        }
    }

    public LatLngBounds(Parcel parcel) {
        ParcelReader parcelReader = new ParcelReader(parcel);
        Parcelable.Creator<LatLng> creator = LatLng.CREATOR;
        this.southwest = (LatLng) parcelReader.readParcelable(2, creator, null);
        this.northeast = (LatLng) parcelReader.readParcelable(3, creator, null);
    }

    public static Builder builder() {
        return new Builder();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static double c(double d7, double d8) {
        return ((d7 - d8) + 360.0d) % 360.0d;
    }

    public static LatLngBounds createFromAttributes(Context context, AttributeSet attributeSet) {
        return HuaweiMapOptions.buildLatLngBounds(context, attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static double d(double d7, double d8) {
        return ((d8 - d7) + 360.0d) % 360.0d;
    }

    public final boolean contains(LatLng latLng) {
        double d7 = latLng.latitude;
        return this.southwest.latitude <= d7 && d7 <= this.northeast.latitude && a(latLng.longitude);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LatLngBounds)) {
            return false;
        }
        LatLngBounds latLngBounds = (LatLngBounds) obj;
        return this.southwest.equals(latLngBounds.southwest) && this.northeast.equals(latLngBounds.northeast);
    }

    public final LatLng getCenter() {
        double doubleValue = new BigDecimal(this.southwest.latitude).add(new BigDecimal(this.northeast.latitude)).divide(new BigDecimal("2.0")).doubleValue();
        double d7 = this.northeast.longitude;
        double d8 = this.southwest.longitude;
        if (d8 > d7) {
            d7 += 360.0d;
        }
        return new LatLng(doubleValue, (d7 + d8) / 2.0d);
    }

    public final int hashCode() {
        return Objects.hashCode(this.southwest, this.northeast);
    }

    public final LatLngBounds including(LatLng latLng) {
        LatLng latLng2 = new LatLng(Math.min(this.southwest.latitude, latLng.latitude), this.southwest.longitude);
        LatLng latLng3 = new LatLng(Math.max(this.northeast.latitude, latLng.latitude), this.northeast.longitude);
        if (a(latLng.longitude)) {
            return new LatLngBounds(latLng2, latLng3);
        }
        double d7 = c(latLng2.longitude, latLng.longitude) < d(latLng3.longitude, latLng.longitude) ? latLng.longitude : latLng2.longitude;
        latLng2.longitude = d7;
        latLng3.longitude = c(d7, latLng.longitude) < d(latLng3.longitude, latLng.longitude) ? latLng3.longitude : latLng.longitude;
        return new LatLngBounds(latLng2, latLng3);
    }

    public final String toString() {
        return "LatLngBounds:southwest point is" + this.southwest + ",northeast point is" + this.northeast;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        ParcelWrite parcelWrite = new ParcelWrite(parcel);
        int beginObjectHeader = parcelWrite.beginObjectHeader();
        parcelWrite.writeParcelable(2, this.southwest, i10, false);
        parcelWrite.writeParcelable(3, this.northeast, i10, false);
        parcelWrite.finishObjectHeader(beginObjectHeader);
    }

    public LatLngBounds(LatLng latLng, LatLng latLng2) {
        Preconditions.checkNotNull(latLng, "southwest can not be null");
        Preconditions.checkNotNull(latLng2, "northeast can not be null");
        if (!Double.isNaN(latLng2.latitude) && !Double.isNaN(latLng.latitude)) {
            double d7 = latLng2.latitude;
            double d8 = latLng.latitude;
            Preconditions.checkArgument(d7 >= d8, "southern latitude >= northern latitude", Double.valueOf(d8), Double.valueOf(latLng2.latitude));
        }
        this.southwest = latLng;
        this.northeast = latLng2;
    }

    private boolean a(double d7) {
        double d8 = this.southwest.longitude;
        if (d8 <= this.northeast.longitude) {
            if (d8 < d7 || Math.abs(d8 - d7) < 1.0E-6d) {
                double d10 = this.northeast.longitude;
                if (d7 < d10 || Math.abs(d7 - d10) < 1.0E-6d) {
                    return true;
                }
            }
            return false;
        }
        if (d8 >= d7 && Math.abs(d8 - d7) >= 1.0E-6d) {
            double d11 = this.northeast.longitude;
            if (d7 >= d11 && Math.abs(d7 - d11) >= 1.0E-6d) {
                return false;
            }
        }
        return true;
    }
}
