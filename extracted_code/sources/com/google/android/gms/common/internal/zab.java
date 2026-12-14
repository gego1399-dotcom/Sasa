package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import lc.m;

/* loaded from: classes3.dex */
public final class zab extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zab> CREATOR = new m(11);

    /* renamed from: a, reason: collision with root package name */
    public final int f29104a;

    /* renamed from: b, reason: collision with root package name */
    public final String f29105b;

    /* renamed from: c, reason: collision with root package name */
    public final long f29106c;

    /* renamed from: d, reason: collision with root package name */
    public final int f29107d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f29108e;

    public zab(int i10, int i11, long j10, String str, boolean z5) {
        this.f29104a = i10;
        this.f29105b = str;
        this.f29106c = j10;
        this.f29107d = i11;
        this.f29108e = z5;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = za.f.V0(20293, parcel);
        za.f.U0(parcel, 1, 4);
        parcel.writeInt(this.f29104a);
        za.f.P0(parcel, 2, this.f29105b, false);
        za.f.U0(parcel, 3, 8);
        parcel.writeLong(this.f29106c);
        za.f.U0(parcel, 4, 4);
        parcel.writeInt(this.f29107d);
        za.f.U0(parcel, 5, 4);
        parcel.writeInt(this.f29108e ? 1 : 0);
        za.f.W0(V0, parcel);
    }
}
