package com.google.android.gms.location;

import A.B;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

@Deprecated
/* loaded from: classes3.dex */
public final class zzal extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzal> CREATOR = new k(8);

    /* renamed from: a, reason: collision with root package name */
    public final int f30656a;

    /* renamed from: b, reason: collision with root package name */
    public final int f30657b;

    /* renamed from: c, reason: collision with root package name */
    public final long f30658c;

    /* renamed from: d, reason: collision with root package name */
    public final long f30659d;

    public zzal(int i10, int i11, long j10, long j11) {
        this.f30656a = i10;
        this.f30657b = i11;
        this.f30658c = j10;
        this.f30659d = j11;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzal) {
            zzal zzalVar = (zzal) obj;
            if (this.f30656a == zzalVar.f30656a && this.f30657b == zzalVar.f30657b && this.f30658c == zzalVar.f30658c && this.f30659d == zzalVar.f30659d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(Integer.valueOf(this.f30657b), Integer.valueOf(this.f30656a), Long.valueOf(this.f30659d), Long.valueOf(this.f30658c));
    }

    public final String toString() {
        int i10 = this.f30656a;
        int length = String.valueOf(i10).length();
        int i11 = this.f30657b;
        int length2 = String.valueOf(i11).length();
        long j10 = this.f30659d;
        int length3 = String.valueOf(j10).length();
        long j11 = this.f30658c;
        StringBuilder sb2 = new StringBuilder(length + 50 + length2 + 18 + length3 + 17 + String.valueOf(j11).length());
        B.x(sb2, "NetworkLocationStatus: Wifi status: ", i10, " Cell status: ", i11);
        B.y(sb2, " elapsed time NS: ", j10, " system time ms: ");
        sb2.append(j11);
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = za.f.V0(20293, parcel);
        za.f.U0(parcel, 1, 4);
        parcel.writeInt(this.f30656a);
        za.f.U0(parcel, 2, 4);
        parcel.writeInt(this.f30657b);
        za.f.U0(parcel, 3, 8);
        parcel.writeLong(this.f30658c);
        za.f.U0(parcel, 4, 8);
        parcel.writeLong(this.f30659d);
        za.f.W0(V0, parcel);
    }
}
