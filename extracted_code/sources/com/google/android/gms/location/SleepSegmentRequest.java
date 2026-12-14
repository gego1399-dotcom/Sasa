package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public class SleepSegmentRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<SleepSegmentRequest> CREATOR = new k(9);

    /* renamed from: a, reason: collision with root package name */
    public final List f30626a;

    /* renamed from: b, reason: collision with root package name */
    public final int f30627b;

    public SleepSegmentRequest(int i10, ArrayList arrayList) {
        this.f30626a = arrayList;
        this.f30627b = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SleepSegmentRequest)) {
            return false;
        }
        SleepSegmentRequest sleepSegmentRequest = (SleepSegmentRequest) obj;
        return Objects.equal(this.f30626a, sleepSegmentRequest.f30626a) && this.f30627b == sleepSegmentRequest.f30627b;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f30626a, Integer.valueOf(this.f30627b));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        Preconditions.checkNotNull(parcel);
        int V0 = za.f.V0(20293, parcel);
        za.f.T0(parcel, 1, this.f30626a);
        za.f.U0(parcel, 2, 4);
        parcel.writeInt(this.f30627b);
        za.f.W0(V0, parcel);
    }
}
