package com.google.android.gms.common.internal;

import Fb.r;
import android.os.IBinder;
import android.os.Parcel;

/* loaded from: classes.dex */
public final class f implements IGmsServiceBroker {

    /* renamed from: a, reason: collision with root package name */
    public final IBinder f29092a;

    public f(IBinder iBinder) {
        this.f29092a = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f29092a;
    }

    @Override // com.google.android.gms.common.internal.IGmsServiceBroker
    public final void getService(Ib.d dVar, GetServiceRequest getServiceRequest) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("com.google.android.gms.common.internal.IGmsServiceBroker");
            obtain.writeStrongBinder(dVar != null ? dVar.asBinder() : null);
            if (getServiceRequest != null) {
                obtain.writeInt(1);
                r.a(getServiceRequest, obtain, 0);
            } else {
                obtain.writeInt(0);
            }
            this.f29092a.transact(46, obtain, obtain2, 0);
            obtain2.readException();
            obtain2.recycle();
            obtain.recycle();
        } catch (Throwable th2) {
            obtain2.recycle();
            obtain.recycle();
            throw th2;
        }
    }
}
