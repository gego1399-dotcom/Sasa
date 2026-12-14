package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import h5.C3546a;
import za.f;

/* loaded from: classes3.dex */
public class PatternItem extends AbstractSafeParcelable {
    public static final Parcelable.Creator<PatternItem> CREATOR = new C3546a(22);

    /* renamed from: a, reason: collision with root package name */
    public final int f30744a;

    /* renamed from: b, reason: collision with root package name */
    public final Float f30745b;

    public PatternItem(int i10, Float f6) {
        boolean z5 = true;
        if (i10 != 1 && (f6 == null || f6.floatValue() < BitmapDescriptorFactory.HUE_RED)) {
            z5 = false;
        }
        Preconditions.checkArgument(z5, "Invalid PatternItem: type=" + i10 + " length=" + f6);
        this.f30744a = i10;
        this.f30745b = f6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PatternItem)) {
            return false;
        }
        PatternItem patternItem = (PatternItem) obj;
        return this.f30744a == patternItem.f30744a && Objects.equal(this.f30745b, patternItem.f30745b);
    }

    public final int hashCode() {
        return Objects.hashCode(Integer.valueOf(this.f30744a), this.f30745b);
    }

    public String toString() {
        return "[PatternItem: type=" + this.f30744a + " length=" + this.f30745b + "]";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = f.V0(20293, parcel);
        f.U0(parcel, 2, 4);
        parcel.writeInt(this.f30744a);
        f.I0(parcel, 3, this.f30745b);
        f.W0(V0, parcel);
    }
}
