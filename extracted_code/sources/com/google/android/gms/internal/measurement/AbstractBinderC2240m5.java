package com.google.android.gms.internal.measurement;

import android.os.Parcel;

/* renamed from: com.google.android.gms.internal.measurement.m5, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractBinderC2240m5 extends Q2 {
    @Override // com.google.android.gms.internal.measurement.Q2
    public final boolean E0(int i10, Parcel parcel, Parcel parcel2) {
        if (i10 != 2) {
            return false;
        }
        byte[] createByteArray = parcel.createByteArray();
        R2.d(parcel);
        BinderC2210j5 binderC2210j5 = (BinderC2210j5) this;
        binderC2210j5.f30269a.notifyListener(new C2190h5(binderC2210j5, createByteArray));
        return true;
    }
}
