package com.google.android.gms.internal.measurement;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* loaded from: classes3.dex */
public final class zzjj extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzjj> CREATOR = new C2140c5(2);

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f30554a;

    public zzjj(byte[] bArr) {
        this.f30554a = bArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = za.f.V0(20293, parcel);
        za.f.G0(parcel, 2, this.f30554a, false);
        za.f.W0(V0, parcel);
    }
}
