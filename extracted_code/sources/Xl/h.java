package Xl;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes.dex */
public final class h implements j {

    /* renamed from: a, reason: collision with root package name */
    public IBinder f18509a;

    public final d E0() {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(j.f18511h);
            if (!this.f18509a.transact(1, obtain, obtain2, 0)) {
                throw new RemoteException("Method createIsolate is unimplemented.");
            }
            obtain2.readException();
            return c.E0(obtain2.readStrongBinder());
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    public final d F0(f fVar) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(j.f18511h);
            obtain.writeLong(0L);
            obtain.writeStrongInterface(fVar);
            if (!this.f18509a.transact(4, obtain, obtain2, 0)) {
                throw new RemoteException("Method createIsolate2 is unimplemented.");
            }
            obtain2.readException();
            return c.E0(obtain2.readStrongBinder());
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    public final d G0() {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(j.f18511h);
            obtain.writeLong(0L);
            if (!this.f18509a.transact(3, obtain, obtain2, 0)) {
                throw new RemoteException("Method createIsolateWithMaxHeapSizeBytes is unimplemented.");
            }
            obtain2.readException();
            return c.E0(obtain2.readStrongBinder());
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f18509a;
    }
}
