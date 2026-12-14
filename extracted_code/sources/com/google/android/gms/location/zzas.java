package com.google.android.gms.location;

import A.B;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* loaded from: classes3.dex */
public final class zzas extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzas> CREATOR = new k(10);

    /* renamed from: a, reason: collision with root package name */
    public final int f30660a;

    /* renamed from: b, reason: collision with root package name */
    public final int f30661b;

    /* renamed from: c, reason: collision with root package name */
    public final int f30662c;

    /* renamed from: d, reason: collision with root package name */
    public final int f30663d;

    public zzas(int i10, int i11, int i12, int i13) {
        Preconditions.checkState(i10 >= 0 && i10 <= 23, "Start hour must be in range [0, 23].");
        Preconditions.checkState(i11 >= 0 && i11 <= 59, "Start minute must be in range [0, 59].");
        Preconditions.checkState(i12 >= 0 && i12 <= 23, "End hour must be in range [0, 23].");
        Preconditions.checkState(i13 >= 0 && i13 <= 59, "End minute must be in range [0, 59].");
        Preconditions.checkState(((i10 + i11) + i12) + i13 > 0, "Parameters can't be all 0.");
        this.f30660a = i10;
        this.f30661b = i11;
        this.f30662c = i12;
        this.f30663d = i13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzas)) {
            return false;
        }
        zzas zzasVar = (zzas) obj;
        return this.f30660a == zzasVar.f30660a && this.f30661b == zzasVar.f30661b && this.f30662c == zzasVar.f30662c && this.f30663d == zzasVar.f30663d;
    }

    public final int hashCode() {
        return Objects.hashCode(Integer.valueOf(this.f30660a), Integer.valueOf(this.f30661b), Integer.valueOf(this.f30662c), Integer.valueOf(this.f30663d));
    }

    public final String toString() {
        int i10 = this.f30660a;
        int length = String.valueOf(i10).length();
        int i11 = this.f30661b;
        int length2 = String.valueOf(i11).length();
        int i12 = this.f30662c;
        int length3 = String.valueOf(i12).length();
        int i13 = this.f30663d;
        StringBuilder sb2 = new StringBuilder(length + 50 + length2 + 10 + length3 + 12 + String.valueOf(i13).length() + 1);
        B.x(sb2, "UserPreferredSleepWindow [startHour=", i10, ", startMinute=", i11);
        B.x(sb2, ", endHour=", i12, ", endMinute=", i13);
        sb2.append("]");
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        Preconditions.checkNotNull(parcel);
        int V0 = za.f.V0(20293, parcel);
        za.f.U0(parcel, 1, 4);
        parcel.writeInt(this.f30660a);
        za.f.U0(parcel, 2, 4);
        parcel.writeInt(this.f30661b);
        za.f.U0(parcel, 3, 4);
        parcel.writeInt(this.f30662c);
        za.f.U0(parcel, 4, 4);
        parcel.writeInt(this.f30663d);
        za.f.W0(V0, parcel);
    }
}
