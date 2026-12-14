package com.google.android.gms.measurement.internal;

import A.B;
import Fb.r;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* loaded from: classes.dex */
public final class zzbh extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzbh> CREATOR = new r(9);

    /* renamed from: a, reason: collision with root package name */
    public final String f30821a;

    /* renamed from: b, reason: collision with root package name */
    public final zzbf f30822b;

    /* renamed from: c, reason: collision with root package name */
    public final String f30823c;

    /* renamed from: d, reason: collision with root package name */
    public final long f30824d;

    /* renamed from: e, reason: collision with root package name */
    public final long f30825e;

    public zzbh(zzbh zzbhVar, long j10, long j11) {
        Preconditions.checkNotNull(zzbhVar);
        this.f30821a = zzbhVar.f30821a;
        this.f30822b = zzbhVar.f30822b;
        this.f30823c = zzbhVar.f30823c;
        this.f30824d = j10;
        this.f30825e = j11;
    }

    public final String toString() {
        String valueOf = String.valueOf(this.f30822b);
        String str = this.f30823c;
        int length = String.valueOf(str).length();
        String str2 = this.f30821a;
        StringBuilder sb2 = new StringBuilder(length + 13 + String.valueOf(str2).length() + 8 + valueOf.length());
        B.z(sb2, "origin=", str, ",name=", str2);
        return B.q(sb2, ",params=", valueOf);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        r.b(this, parcel, i10);
    }

    public zzbh(String str, zzbf zzbfVar, String str2, long j10, long j11) {
        this.f30821a = str;
        this.f30822b = zzbfVar;
        this.f30823c = str2;
        this.f30824d = j10;
        this.f30825e = j11;
    }
}
