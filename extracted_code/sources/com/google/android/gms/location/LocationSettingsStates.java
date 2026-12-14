package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* loaded from: classes3.dex */
public final class LocationSettingsStates extends AbstractSafeParcelable {
    public static final Parcelable.Creator<LocationSettingsStates> CREATOR = new k(7);

    /* renamed from: a, reason: collision with root package name */
    public final boolean f30620a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f30621b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f30622c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f30623d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f30624e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f30625f;

    public LocationSettingsStates(boolean z5, boolean z6, boolean z10, boolean z11, boolean z12, boolean z13) {
        this.f30620a = z5;
        this.f30621b = z6;
        this.f30622c = z10;
        this.f30623d = z11;
        this.f30624e = z12;
        this.f30625f = z13;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = za.f.V0(20293, parcel);
        za.f.U0(parcel, 1, 4);
        parcel.writeInt(this.f30620a ? 1 : 0);
        za.f.U0(parcel, 2, 4);
        parcel.writeInt(this.f30621b ? 1 : 0);
        za.f.U0(parcel, 3, 4);
        parcel.writeInt(this.f30622c ? 1 : 0);
        za.f.U0(parcel, 4, 4);
        parcel.writeInt(this.f30623d ? 1 : 0);
        za.f.U0(parcel, 5, 4);
        parcel.writeInt(this.f30624e ? 1 : 0);
        za.f.U0(parcel, 6, 4);
        parcel.writeInt(this.f30625f ? 1 : 0);
        za.f.W0(V0, parcel);
    }
}
