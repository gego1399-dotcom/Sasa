package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.ArrayList;
import java.util.List;
import nc.U0;
import nc.x1;
import za.f;

/* loaded from: classes3.dex */
public final class zzoo extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzoo> CREATOR = new x1(0);

    /* renamed from: a, reason: collision with root package name */
    public final List f30836a;

    public zzoo(ArrayList arrayList) {
        this.f30836a = arrayList;
    }

    public static zzoo f(U0... u0Arr) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(Integer.valueOf(u0Arr[0].f52454a));
        return new zzoo(arrayList);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = f.V0(20293, parcel);
        f.L0(parcel, 1, this.f30836a);
        f.W0(V0, parcel);
    }
}
