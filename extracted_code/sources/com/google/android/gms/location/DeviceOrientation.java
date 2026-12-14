package com.google.android.gms.location;

import Rh.C;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import java.util.Arrays;

/* loaded from: classes3.dex */
public class DeviceOrientation extends AbstractSafeParcelable {
    public static final Parcelable.Creator<DeviceOrientation> CREATOR = new k(19);

    /* renamed from: a, reason: collision with root package name */
    public final float[] f30602a;

    /* renamed from: b, reason: collision with root package name */
    public final float f30603b;

    /* renamed from: c, reason: collision with root package name */
    public final float f30604c;

    /* renamed from: d, reason: collision with root package name */
    public final long f30605d;

    /* renamed from: e, reason: collision with root package name */
    public final byte f30606e;

    /* renamed from: f, reason: collision with root package name */
    public final float f30607f;

    /* renamed from: g, reason: collision with root package name */
    public final float f30608g;

    public DeviceOrientation(float[] fArr, float f6, float f10, long j10, byte b7, float f11, float f12) {
        if (!(fArr != null && fArr.length == 4)) {
            throw new IllegalArgumentException("Input attitude array should be of length 4.");
        }
        if (!((Float.isNaN(fArr[0]) || Float.isNaN(fArr[1]) || Float.isNaN(fArr[2]) || Float.isNaN(fArr[3])) ? false : true)) {
            throw new IllegalArgumentException("Input attitude cannot contain NaNs.");
        }
        if (f6 < BitmapDescriptorFactory.HUE_RED || f6 >= 360.0f) {
            throw new IllegalArgumentException();
        }
        if (f10 < BitmapDescriptorFactory.HUE_RED || f10 > 180.0f) {
            throw new IllegalArgumentException();
        }
        if (f12 < BitmapDescriptorFactory.HUE_RED || f12 > 180.0f) {
            throw new IllegalArgumentException();
        }
        if (j10 < 0) {
            throw new IllegalArgumentException();
        }
        this.f30602a = fArr;
        this.f30603b = f6;
        this.f30604c = f10;
        this.f30607f = f11;
        this.f30608g = f12;
        this.f30605d = j10;
        this.f30606e = (byte) (((byte) (((byte) (b7 | 16)) | 4)) | 8);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof DeviceOrientation) {
                DeviceOrientation deviceOrientation = (DeviceOrientation) obj;
                byte b7 = deviceOrientation.f30606e;
                byte b8 = this.f30606e;
                boolean z5 = ((b8 & 32) != 0) == ((b7 & 32) != 0) && ((b8 & 32) == 0 || Float.compare(this.f30607f, deviceOrientation.f30607f) == 0);
                boolean z6 = ((b8 & 64) != 0) == ((b7 & 64) != 0) && ((b8 & 64) == 0 || Float.compare(this.f30608g, deviceOrientation.f30608g) == 0);
                if (Float.compare(this.f30603b, deviceOrientation.f30603b) != 0 || Float.compare(this.f30604c, deviceOrientation.f30604c) != 0 || !z5 || !z6 || this.f30605d != deviceOrientation.f30605d || !Arrays.equals(this.f30602a, deviceOrientation.f30602a)) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hashCode(Float.valueOf(this.f30603b), Float.valueOf(this.f30604c), Float.valueOf(this.f30608g), Long.valueOf(this.f30605d), this.f30602a, Byte.valueOf(this.f30606e));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("DeviceOrientation[attitude=");
        sb2.append(Arrays.toString(this.f30602a));
        sb2.append(", headingDegrees=");
        sb2.append(this.f30603b);
        sb2.append(", headingErrorDegrees=");
        sb2.append(this.f30604c);
        if ((this.f30606e & 64) != 0) {
            sb2.append(", conservativeHeadingErrorDegrees=");
            sb2.append(this.f30608g);
        }
        sb2.append(", elapsedRealtimeNs=");
        return C.r(sb2, this.f30605d, ']');
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = za.f.V0(20293, parcel);
        float[] fArr = (float[]) this.f30602a.clone();
        int V02 = za.f.V0(1, parcel);
        parcel.writeFloatArray(fArr);
        za.f.W0(V02, parcel);
        za.f.U0(parcel, 4, 4);
        parcel.writeFloat(this.f30603b);
        za.f.U0(parcel, 5, 4);
        parcel.writeFloat(this.f30604c);
        za.f.U0(parcel, 6, 8);
        parcel.writeLong(this.f30605d);
        za.f.U0(parcel, 7, 4);
        parcel.writeInt(this.f30606e);
        za.f.U0(parcel, 8, 4);
        parcel.writeFloat(this.f30607f);
        za.f.U0(parcel, 9, 4);
        parcel.writeFloat(this.f30608g);
        za.f.W0(V0, parcel);
    }
}
