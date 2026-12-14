package com.google.android.gms.internal.identity;

import A.B;
import V3.C0984n;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.location.Geofence;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import java.util.Locale;
import za.f;

/* loaded from: classes3.dex */
public final class zzek extends AbstractSafeParcelable implements Geofence {
    public static final Parcelable.Creator<zzek> CREATOR = new C0984n(22);

    /* renamed from: a, reason: collision with root package name */
    public final String f29554a;

    /* renamed from: b, reason: collision with root package name */
    public final long f29555b;

    /* renamed from: c, reason: collision with root package name */
    public final short f29556c;

    /* renamed from: d, reason: collision with root package name */
    public final double f29557d;

    /* renamed from: e, reason: collision with root package name */
    public final double f29558e;

    /* renamed from: f, reason: collision with root package name */
    public final float f29559f;

    /* renamed from: g, reason: collision with root package name */
    public final int f29560g;

    /* renamed from: h, reason: collision with root package name */
    public final int f29561h;

    /* renamed from: i, reason: collision with root package name */
    public final int f29562i;

    public zzek(String str, int i10, short s6, double d7, double d8, float f6, long j10, int i11, int i12) {
        if (str == null || str.length() > 100) {
            throw new IllegalArgumentException("requestId is null or too long: ".concat(String.valueOf(str)));
        }
        if (f6 <= BitmapDescriptorFactory.HUE_RED) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(f6).length() + 16);
            sb2.append("invalid radius: ");
            sb2.append(f6);
            throw new IllegalArgumentException(sb2.toString());
        }
        if (d7 > 90.0d || d7 < -90.0d) {
            StringBuilder sb3 = new StringBuilder(String.valueOf(d7).length() + 18);
            sb3.append("invalid latitude: ");
            sb3.append(d7);
            throw new IllegalArgumentException(sb3.toString());
        }
        if (d8 > 180.0d || d8 < -180.0d) {
            StringBuilder sb4 = new StringBuilder(String.valueOf(d8).length() + 19);
            sb4.append("invalid longitude: ");
            sb4.append(d8);
            throw new IllegalArgumentException(sb4.toString());
        }
        int i13 = i10 & 7;
        if (i13 == 0) {
            throw new IllegalArgumentException(B.j(i10, "No supported transition specified: ", new StringBuilder(String.valueOf(i10).length() + 35)));
        }
        this.f29556c = s6;
        this.f29554a = str;
        this.f29557d = d7;
        this.f29558e = d8;
        this.f29559f = f6;
        this.f29555b = j10;
        this.f29560g = i13;
        this.f29561h = i11;
        this.f29562i = i12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzek) {
            zzek zzekVar = (zzek) obj;
            if (this.f29559f == zzekVar.f29559f && this.f29557d == zzekVar.f29557d && this.f29558e == zzekVar.f29558e && this.f29556c == zzekVar.f29556c && this.f29560g == zzekVar.f29560g) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.location.Geofence
    public final long getExpirationTime() {
        return this.f29555b;
    }

    @Override // com.google.android.gms.location.Geofence
    public final double getLatitude() {
        return this.f29557d;
    }

    @Override // com.google.android.gms.location.Geofence
    public final int getLoiteringDelay() {
        return this.f29562i;
    }

    @Override // com.google.android.gms.location.Geofence
    public final double getLongitude() {
        return this.f29558e;
    }

    @Override // com.google.android.gms.location.Geofence
    public final int getNotificationResponsiveness() {
        return this.f29561h;
    }

    @Override // com.google.android.gms.location.Geofence
    public final float getRadius() {
        return this.f29559f;
    }

    @Override // com.google.android.gms.location.Geofence
    public final String getRequestId() {
        return this.f29554a;
    }

    @Override // com.google.android.gms.location.Geofence
    public final int getTransitionTypes() {
        return this.f29560g;
    }

    public final int hashCode() {
        long doubleToLongBits = Double.doubleToLongBits(this.f29557d);
        long doubleToLongBits2 = Double.doubleToLongBits(this.f29558e);
        return ((((Float.floatToIntBits(this.f29559f) + ((((((int) (doubleToLongBits ^ (doubleToLongBits >>> 32))) + 31) * 31) + ((int) (doubleToLongBits2 ^ (doubleToLongBits2 >>> 32)))) * 31)) * 31) + this.f29556c) * 31) + this.f29560g;
    }

    public final String toString() {
        Locale locale = Locale.US;
        short s6 = this.f29556c;
        return String.format(locale, "Geofence[%s id:%s transitions:%d %.6f, %.6f %.0fm, resp=%ds, dwell=%dms, @%d]", s6 != -1 ? s6 != 1 ? GrsBaseInfo.CountryCodeSource.UNKNOWN : "CIRCLE" : "INVALID", this.f29554a.replaceAll("\\p{C}", "?"), Integer.valueOf(this.f29560g), Double.valueOf(this.f29557d), Double.valueOf(this.f29558e), Float.valueOf(this.f29559f), Integer.valueOf(this.f29561h / 1000), Integer.valueOf(this.f29562i), Long.valueOf(this.f29555b));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = f.V0(20293, parcel);
        f.P0(parcel, 1, this.f29554a, false);
        f.U0(parcel, 2, 8);
        parcel.writeLong(this.f29555b);
        f.U0(parcel, 3, 4);
        parcel.writeInt(this.f29556c);
        f.U0(parcel, 4, 8);
        parcel.writeDouble(this.f29557d);
        f.U0(parcel, 5, 8);
        parcel.writeDouble(this.f29558e);
        f.U0(parcel, 6, 4);
        parcel.writeFloat(this.f29559f);
        f.U0(parcel, 7, 4);
        parcel.writeInt(this.f29560g);
        f.U0(parcel, 8, 4);
        parcel.writeInt(this.f29561h);
        f.U0(parcel, 9, 4);
        parcel.writeInt(this.f29562i);
        f.W0(V0, parcel);
    }
}
