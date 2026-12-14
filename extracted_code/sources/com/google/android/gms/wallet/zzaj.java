package com.google.android.gms.wallet;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import nc.x1;
import za.f;

@Deprecated
/* loaded from: classes3.dex */
public final class zzaj extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzaj> CREATOR = new x1(14);

    /* renamed from: a, reason: collision with root package name */
    public final String f31086a;

    /* renamed from: b, reason: collision with root package name */
    public final String f31087b;

    /* renamed from: c, reason: collision with root package name */
    public final int f31088c;

    /* renamed from: d, reason: collision with root package name */
    public final int f31089d;

    public zzaj(String str, String str2, int i10, int i11) {
        this.f31086a = str;
        this.f31087b = str2;
        this.f31088c = i10;
        this.f31089d = i11;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = f.V0(20293, parcel);
        f.P0(parcel, 2, this.f31086a, false);
        f.P0(parcel, 3, this.f31087b, false);
        f.U0(parcel, 4, 4);
        parcel.writeInt(this.f31088c);
        f.U0(parcel, 5, 4);
        parcel.writeInt(this.f31089d);
        f.W0(V0, parcel);
    }
}
