package com.google.android.gms.internal.identity;

import A.B;
import Rh.C;
import V3.C0984n;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.location.DeviceOrientationRequest;
import java.util.Collections;
import java.util.List;
import za.f;

/* loaded from: classes3.dex */
public final class zzh extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzh> CREATOR;

    /* renamed from: d, reason: collision with root package name */
    public static final List f29566d = Collections.EMPTY_LIST;

    /* renamed from: e, reason: collision with root package name */
    public static final DeviceOrientationRequest f29567e;

    /* renamed from: a, reason: collision with root package name */
    public final DeviceOrientationRequest f29568a;

    /* renamed from: b, reason: collision with root package name */
    public final List f29569b;

    /* renamed from: c, reason: collision with root package name */
    public final String f29570c;

    static {
        new StringBuilder(String.valueOf(20000L).length() + 102).append("Invalid interval: 20000 should be greater than or equal to 0. Note: Long.MAX_VALUE is not a valid interval.");
        f29567e = new DeviceOrientationRequest(20000L, false);
        CREATOR = new C0984n(25);
    }

    public zzh(DeviceOrientationRequest deviceOrientationRequest, List list, String str) {
        this.f29568a = deviceOrientationRequest;
        this.f29569b = list;
        this.f29570c = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzh)) {
            return false;
        }
        zzh zzhVar = (zzh) obj;
        return Objects.equal(this.f29568a, zzhVar.f29568a) && Objects.equal(this.f29569b, zzhVar.f29569b) && Objects.equal(this.f29570c, zzhVar.f29570c);
    }

    public final int hashCode() {
        return this.f29568a.hashCode();
    }

    public final String toString() {
        String valueOf = String.valueOf(this.f29568a);
        String valueOf2 = String.valueOf(this.f29569b);
        int length = valueOf.length();
        int length2 = valueOf2.length();
        String str = this.f29570c;
        StringBuilder sb2 = new StringBuilder(length + 68 + length2 + 7 + String.valueOf(str).length() + 2);
        B.z(sb2, "DeviceOrientationRequestInternal[deviceOrientationRequest=", valueOf, ", clients=", valueOf2);
        return C.u(sb2, ", tag='", str, "']");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = f.V0(20293, parcel);
        f.O0(parcel, 1, this.f29568a, i10);
        f.T0(parcel, 2, this.f29569b);
        f.P0(parcel, 3, this.f29570c, false);
        f.W0(V0, parcel);
    }
}
