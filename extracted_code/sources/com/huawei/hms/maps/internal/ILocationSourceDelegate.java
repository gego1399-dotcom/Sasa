package com.huawei.hms.maps.internal;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.huawei.hms.maps.internal.IOnLocationChangeListener;

/* loaded from: classes4.dex */
public interface ILocationSourceDelegate extends IInterface {

    public static abstract class Stub extends Binder implements ILocationSourceDelegate {
        public Stub() {
            attachInterface(this, "com.huawei.hms.maps.internal.ILocationSourceDelegate");
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) {
            if (i10 == 1) {
                parcel.enforceInterface("com.huawei.hms.maps.internal.ILocationSourceDelegate");
                activate(IOnLocationChangeListener.Stub.asInterface(parcel.readStrongBinder()));
            } else {
                if (i10 != 2) {
                    if (i10 != 1598968902) {
                        return super.onTransact(i10, parcel, parcel2, i11);
                    }
                    parcel2.writeString("com.huawei.hms.maps.internal.ILocationSourceDelegate");
                    return true;
                }
                parcel.enforceInterface("com.huawei.hms.maps.internal.ILocationSourceDelegate");
                deactivate();
            }
            parcel2.writeNoException();
            return true;
        }
    }

    void activate(IOnLocationChangeListener iOnLocationChangeListener);

    void deactivate();
}
