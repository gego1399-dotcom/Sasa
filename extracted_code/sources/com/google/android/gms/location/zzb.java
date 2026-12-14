package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.WorkSource;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* loaded from: classes3.dex */
public final class zzb extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzb> CREATOR = new k(11);

    /* renamed from: a, reason: collision with root package name */
    public final long f30664a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f30665b;

    /* renamed from: c, reason: collision with root package name */
    public final WorkSource f30666c;

    /* renamed from: d, reason: collision with root package name */
    public final String f30667d;

    /* renamed from: e, reason: collision with root package name */
    public final int[] f30668e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f30669f;

    /* renamed from: g, reason: collision with root package name */
    public final String f30670g;

    /* renamed from: h, reason: collision with root package name */
    public final long f30671h;

    /* renamed from: i, reason: collision with root package name */
    public String f30672i;

    public zzb(long j10, boolean z5, WorkSource workSource, String str, int[] iArr, boolean z6, String str2, long j11, String str3) {
        this.f30664a = j10;
        this.f30665b = z5;
        this.f30666c = workSource;
        this.f30667d = str;
        this.f30668e = iArr;
        this.f30669f = z6;
        this.f30670g = str2;
        this.f30671h = j11;
        this.f30672i = str3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        Preconditions.checkNotNull(parcel);
        int V0 = za.f.V0(20293, parcel);
        za.f.U0(parcel, 1, 8);
        parcel.writeLong(this.f30664a);
        za.f.U0(parcel, 2, 4);
        parcel.writeInt(this.f30665b ? 1 : 0);
        za.f.O0(parcel, 3, this.f30666c, i10);
        za.f.P0(parcel, 4, this.f30667d, false);
        za.f.K0(parcel, 5, this.f30668e, false);
        za.f.U0(parcel, 6, 4);
        parcel.writeInt(this.f30669f ? 1 : 0);
        za.f.P0(parcel, 7, this.f30670g, false);
        za.f.U0(parcel, 8, 8);
        parcel.writeLong(this.f30671h);
        za.f.P0(parcel, 9, this.f30672i, false);
        za.f.W0(V0, parcel);
    }
}
