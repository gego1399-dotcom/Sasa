package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import lc.m;

/* loaded from: classes3.dex */
public final class BinderWrapper implements Parcelable {
    public static final Parcelable.Creator<BinderWrapper> CREATOR = new m(14);

    /* renamed from: a, reason: collision with root package name */
    public final IBinder f29009a;

    public BinderWrapper(IBinder iBinder) {
        this.f29009a = iBinder;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeStrongBinder(this.f29009a);
    }

    public /* synthetic */ BinderWrapper(Parcel parcel) {
        this.f29009a = parcel.readStrongBinder();
    }
}
