package com.google.android.gms.internal.gtm;

import android.os.Parcel;
import android.os.Parcelable;
import dc.C2929q;

/* loaded from: classes3.dex */
public final class zzbk implements Parcelable {

    @Deprecated
    public static final Parcelable.Creator<zzbk> CREATOR = new C2929q();

    /* renamed from: a, reason: collision with root package name */
    public String f29484a;

    /* renamed from: b, reason: collision with root package name */
    public String f29485b;

    /* renamed from: c, reason: collision with root package name */
    public String f29486c;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f29484a);
        parcel.writeString(this.f29485b);
        parcel.writeString(this.f29486c);
    }
}
