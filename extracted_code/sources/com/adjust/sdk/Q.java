package com.adjust.sdk;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes.dex */
public final class Q implements IInterface {

    /* renamed from: a, reason: collision with root package name */
    public final IBinder f24173a;

    public Q(IBinder iBinder) {
        this.f24173a = iBinder;
    }

    public final String E0() {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
            this.f24173a.transact(1, obtain, obtain2, 0);
            obtain2.readException();
            return obtain2.readString();
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    public final Boolean F0() {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
            obtain.writeInt(1);
            this.f24173a.transact(2, obtain, obtain2, 0);
            obtain2.readException();
            boolean z5 = obtain2.readInt() != 0;
            obtain2.recycle();
            obtain.recycle();
            return Boolean.valueOf(!z5);
        } catch (Throwable th2) {
            obtain2.recycle();
            obtain.recycle();
            throw th2;
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f24173a;
    }
}
