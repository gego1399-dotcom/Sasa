package com.huawei.hms.maps.internal;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes4.dex */
public interface ICancelableCallback extends IInterface {

    public static abstract class Stub extends Binder implements ICancelableCallback {
        public Stub() {
            attachInterface(this, "com.huawei.hms.maps.internal.ICancelableCallback");
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) {
            if (i10 == 1) {
                parcel.enforceInterface("com.huawei.hms.maps.internal.ICancelableCallback");
                onFinish();
            } else {
                if (i10 != 2) {
                    if (i10 != 1598968902) {
                        return super.onTransact(i10, parcel, parcel2, i11);
                    }
                    parcel2.writeString("com.huawei.hms.maps.internal.ICancelableCallback");
                    return true;
                }
                parcel.enforceInterface("com.huawei.hms.maps.internal.ICancelableCallback");
                onCancel();
            }
            parcel2.writeNoException();
            return true;
        }
    }

    void onCancel();

    void onFinish();
}
