package Xl;

import android.content.res.AssetFileDescriptor;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import o2.BinderC4484i;
import o2.BinderC4485j;
import o2.BinderC4487l;

/* loaded from: classes4.dex */
public final class b implements d {

    /* renamed from: a, reason: collision with root package name */
    public IBinder f18504a;

    public final void E0() {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(d.f18505d);
            if (!this.f18504a.transact(2, obtain, obtain2, 0)) {
                throw new RemoteException("Method close is unimplemented.");
            }
            obtain2.readException();
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    public final void F0(String str, BinderC4484i binderC4484i) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(d.f18505d);
            obtain.writeString(str);
            obtain.writeStrongInterface(binderC4484i);
            if (!this.f18504a.transact(1, obtain, obtain2, 0)) {
                throw new RemoteException("Method evaluateJavascript is unimplemented.");
            }
            obtain2.readException();
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    public final void G0(AssetFileDescriptor assetFileDescriptor, BinderC4485j binderC4485j) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(d.f18505d);
            obtain.writeTypedObject(assetFileDescriptor, 0);
            obtain.writeStrongInterface(binderC4485j);
            if (!this.f18504a.transact(4, obtain, obtain2, 0)) {
                throw new RemoteException("Method evaluateJavascriptWithFd is unimplemented.");
            }
            obtain2.readException();
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    public final void H0(BinderC4487l binderC4487l) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(d.f18505d);
            obtain.writeStrongInterface(binderC4487l);
            if (!this.f18504a.transact(5, obtain, obtain2, 0)) {
                throw new RemoteException("Method setConsoleCallback is unimplemented.");
            }
            obtain2.readException();
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f18504a;
    }
}
