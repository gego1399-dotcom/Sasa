package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.ArrayList;
import java.util.List;
import nc.x1;
import za.f;

/* loaded from: classes3.dex */
public final class zzoq extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzoq> CREATOR = new x1(1);

    /* renamed from: a, reason: collision with root package name */
    public final List f30837a;

    public zzoq(ArrayList arrayList) {
        this.f30837a = arrayList;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = f.V0(20293, parcel);
        f.T0(parcel, 1, this.f30837a);
        f.W0(V0, parcel);
    }
}
