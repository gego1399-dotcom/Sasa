package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* loaded from: classes.dex */
public final class zzdb extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzdb> CREATOR = new C2258o3(0);

    /* renamed from: a, reason: collision with root package name */
    public final long f30535a;

    /* renamed from: b, reason: collision with root package name */
    public final long f30536b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f30537c;

    /* renamed from: d, reason: collision with root package name */
    public final Bundle f30538d;

    /* renamed from: e, reason: collision with root package name */
    public final String f30539e;

    public zzdb(long j10, long j11, boolean z5, Bundle bundle, String str) {
        this.f30535a = j10;
        this.f30536b = j11;
        this.f30537c = z5;
        this.f30538d = bundle;
        this.f30539e = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = za.f.V0(20293, parcel);
        za.f.U0(parcel, 1, 8);
        parcel.writeLong(this.f30535a);
        za.f.U0(parcel, 2, 8);
        parcel.writeLong(this.f30536b);
        za.f.U0(parcel, 3, 4);
        parcel.writeInt(this.f30537c ? 1 : 0);
        za.f.F0(parcel, 7, this.f30538d, false);
        za.f.P0(parcel, 8, this.f30539e, false);
        za.f.W0(V0, parcel);
    }
}
