package com.google.android.gms.internal.wallet;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import h5.C3546a;
import za.f;

/* loaded from: classes3.dex */
public final class zzi extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzi> CREATOR = new C3546a(5);

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f30583a;

    public zzi(byte[] bArr) {
        this.f30583a = bArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = f.V0(20293, parcel);
        f.G0(parcel, 1, this.f30583a, false);
        f.W0(V0, parcel);
    }
}
