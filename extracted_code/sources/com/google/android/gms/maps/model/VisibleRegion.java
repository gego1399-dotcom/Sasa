package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import h5.C3546a;
import za.f;

/* loaded from: classes3.dex */
public final class VisibleRegion extends AbstractSafeParcelable {
    public static final Parcelable.Creator<VisibleRegion> CREATOR = new C3546a(14);

    /* renamed from: a, reason: collision with root package name */
    public final LatLng f30792a;

    /* renamed from: b, reason: collision with root package name */
    public final LatLng f30793b;

    /* renamed from: c, reason: collision with root package name */
    public final LatLng f30794c;

    /* renamed from: d, reason: collision with root package name */
    public final LatLng f30795d;

    /* renamed from: e, reason: collision with root package name */
    public final LatLngBounds f30796e;

    public VisibleRegion(LatLng latLng, LatLng latLng2, LatLng latLng3, LatLng latLng4, LatLngBounds latLngBounds) {
        this.f30792a = latLng;
        this.f30793b = latLng2;
        this.f30794c = latLng3;
        this.f30795d = latLng4;
        this.f30796e = latLngBounds;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VisibleRegion)) {
            return false;
        }
        VisibleRegion visibleRegion = (VisibleRegion) obj;
        return this.f30792a.equals(visibleRegion.f30792a) && this.f30793b.equals(visibleRegion.f30793b) && this.f30794c.equals(visibleRegion.f30794c) && this.f30795d.equals(visibleRegion.f30795d) && this.f30796e.equals(visibleRegion.f30796e);
    }

    public final int hashCode() {
        return Objects.hashCode(this.f30792a, this.f30793b, this.f30794c, this.f30795d, this.f30796e);
    }

    public final String toString() {
        return Objects.toStringHelper(this).add("nearLeft", this.f30792a).add("nearRight", this.f30793b).add("farLeft", this.f30794c).add("farRight", this.f30795d).add("latLngBounds", this.f30796e).toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = f.V0(20293, parcel);
        f.O0(parcel, 2, this.f30792a, i10);
        f.O0(parcel, 3, this.f30793b, i10);
        f.O0(parcel, 4, this.f30794c, i10);
        f.O0(parcel, 5, this.f30795d, i10);
        f.O0(parcel, 6, this.f30796e, i10);
        f.W0(V0, parcel);
    }
}
