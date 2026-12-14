package com.google.android.gms.common.moduleinstall;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import lc.m;
import za.f;

/* loaded from: classes3.dex */
public class ModuleAvailabilityResponse extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ModuleAvailabilityResponse> CREATOR = new m(16);

    /* renamed from: a, reason: collision with root package name */
    public final boolean f29130a;

    /* renamed from: b, reason: collision with root package name */
    public final int f29131b;

    public ModuleAvailabilityResponse(boolean z5, int i10) {
        this.f29130a = z5;
        this.f29131b = i10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = f.V0(20293, parcel);
        f.U0(parcel, 1, 4);
        parcel.writeInt(this.f29130a ? 1 : 0);
        f.U0(parcel, 2, 4);
        parcel.writeInt(this.f29131b);
        f.W0(V0, parcel);
    }
}
