package com.google.android.gms.internal.identity;

import android.os.IBinder;
import android.os.Parcel;
import cc.AbstractC1600a;
import com.google.android.gms.location.LocationRequest;

/* loaded from: classes.dex */
public final class T extends AbstractC1600a {
    public T(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.location.internal.IGoogleLocationManagerService", 1);
    }

    public final void N0(zzei zzeiVar) {
        Parcel I02 = I0();
        AbstractC2105k.b(I02, zzeiVar);
        L0(59, I02);
    }

    public final void O0(zzee zzeeVar, LocationRequest locationRequest, u uVar) {
        Parcel I02 = I0();
        AbstractC2105k.b(I02, zzeeVar);
        AbstractC2105k.b(I02, locationRequest);
        AbstractC2105k.c(I02, uVar);
        L0(88, I02);
    }
}
