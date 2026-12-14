package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import cc.AbstractC1600a;

/* renamed from: com.google.android.gms.internal.measurement.e3, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2158e3 extends AbstractC1600a implements InterfaceC2168f3 {
    public C2158e3(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IBundleReceiver", 2);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2168f3
    public final void p0(Bundle bundle) {
        Parcel I02 = I0();
        R2.b(I02, bundle);
        L0(1, I02);
    }
}
