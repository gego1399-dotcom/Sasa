package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import h5.C3546a;
import za.f;

/* loaded from: classes3.dex */
public final class zzom extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzom> CREATOR = new C3546a(29);

    /* renamed from: a, reason: collision with root package name */
    public final long f30829a;

    /* renamed from: b, reason: collision with root package name */
    public byte[] f30830b;

    /* renamed from: c, reason: collision with root package name */
    public final String f30831c;

    /* renamed from: d, reason: collision with root package name */
    public final Bundle f30832d;

    /* renamed from: e, reason: collision with root package name */
    public final int f30833e;

    /* renamed from: f, reason: collision with root package name */
    public final long f30834f;

    /* renamed from: g, reason: collision with root package name */
    public String f30835g;

    public zzom(long j10, byte[] bArr, String str, Bundle bundle, int i10, long j11, String str2) {
        this.f30829a = j10;
        this.f30830b = bArr;
        this.f30831c = str;
        this.f30832d = bundle;
        this.f30833e = i10;
        this.f30834f = j11;
        this.f30835g = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = f.V0(20293, parcel);
        f.U0(parcel, 1, 8);
        parcel.writeLong(this.f30829a);
        f.G0(parcel, 2, this.f30830b, false);
        f.P0(parcel, 3, this.f30831c, false);
        f.F0(parcel, 4, this.f30832d, false);
        f.U0(parcel, 5, 4);
        parcel.writeInt(this.f30833e);
        f.U0(parcel, 6, 8);
        parcel.writeLong(this.f30834f);
        f.P0(parcel, 7, this.f30835g, false);
        f.W0(V0, parcel);
    }
}
