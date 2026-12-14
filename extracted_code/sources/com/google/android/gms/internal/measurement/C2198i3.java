package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import cc.AbstractC1600a;

/* renamed from: com.google.android.gms.internal.measurement.i3, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2198i3 extends AbstractC1600a implements InterfaceC2218k3 {
    public C2198i3(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IEventHandlerProxy", 2);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2218k3
    public final void h(String str, String str2, Bundle bundle, long j10) {
        Parcel I02 = I0();
        I02.writeString(str);
        I02.writeString(str2);
        R2.b(I02, bundle);
        I02.writeLong(j10);
        L0(1, I02);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2218k3
    public final int w() {
        Parcel H02 = H0(2, I0());
        int readInt = H02.readInt();
        H02.recycle();
        return readInt;
    }
}
