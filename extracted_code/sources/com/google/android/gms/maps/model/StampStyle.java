package com.google.android.gms.maps.model;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.dynamic.ObjectWrapper;
import h5.C3546a;
import lc.C4151b;
import za.f;

/* loaded from: classes3.dex */
public class StampStyle extends AbstractSafeParcelable {
    public static final Parcelable.Creator<StampStyle> CREATOR = new C3546a(24);

    /* renamed from: a, reason: collision with root package name */
    public final C4151b f30776a;

    public StampStyle(IBinder iBinder) {
        this.f30776a = new C4151b(ObjectWrapper.G0(iBinder));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = f.V0(20293, parcel);
        f.J0(parcel, 2, this.f30776a.f51365a.asBinder());
        f.W0(V0, parcel);
    }
}
