package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes3.dex */
public final class LocationSettingsRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<LocationSettingsRequest> CREATOR = new k(5);

    /* renamed from: a, reason: collision with root package name */
    public final List f30615a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f30616b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f30617c;

    public LocationSettingsRequest(ArrayList arrayList, boolean z5, boolean z6) {
        this.f30615a = arrayList;
        this.f30616b = z5;
        this.f30617c = z6;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = za.f.V0(20293, parcel);
        za.f.T0(parcel, 1, Collections.unmodifiableList(this.f30615a));
        za.f.U0(parcel, 2, 4);
        parcel.writeInt(this.f30616b ? 1 : 0);
        za.f.U0(parcel, 3, 4);
        parcel.writeInt(this.f30617c ? 1 : 0);
        za.f.W0(V0, parcel);
    }
}
