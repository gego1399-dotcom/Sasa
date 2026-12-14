package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.Parcel;

/* renamed from: com.google.android.gms.internal.measurement.j3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractBinderC2208j3 extends Q2 implements InterfaceC2218k3 {
    public AbstractBinderC2208j3() {
        super("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
    }

    @Override // com.google.android.gms.internal.measurement.Q2
    public final boolean E0(int i10, Parcel parcel, Parcel parcel2) {
        if (i10 != 1) {
            if (i10 != 2) {
                return false;
            }
            int w6 = w();
            parcel2.writeNoException();
            parcel2.writeInt(w6);
            return true;
        }
        String readString = parcel.readString();
        String readString2 = parcel.readString();
        Bundle bundle = (Bundle) R2.a(parcel, Bundle.CREATOR);
        long readLong = parcel.readLong();
        R2.d(parcel);
        h(readString, readString2, bundle, readLong);
        parcel2.writeNoException();
        return true;
    }
}
