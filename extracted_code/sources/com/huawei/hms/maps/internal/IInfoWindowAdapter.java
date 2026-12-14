package com.huawei.hms.maps.internal;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.huawei.hms.feature.dynamic.IObjectWrapper;
import com.huawei.hms.maps.model.internal.IMarkerDelegate;

/* loaded from: classes4.dex */
public interface IInfoWindowAdapter extends IInterface {

    public static abstract class Stub extends Binder implements IInfoWindowAdapter {
        public Stub() {
            attachInterface(this, "com.huawei.hms.maps.internal.IInfoWindowAdapter");
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) {
            if (i10 == 1) {
                parcel.enforceInterface("com.huawei.hms.maps.internal.IInfoWindowAdapter");
                IObjectWrapper infoWindow = getInfoWindow(IMarkerDelegate.Stub.asInterface(parcel.readStrongBinder()));
                parcel2.writeNoException();
                parcel2.writeStrongBinder(infoWindow != null ? infoWindow.asBinder() : null);
                return true;
            }
            if (i10 != 2) {
                if (i10 != 1598968902) {
                    return super.onTransact(i10, parcel, parcel2, i11);
                }
                parcel2.writeString("com.huawei.hms.maps.internal.IInfoWindowAdapter");
                return true;
            }
            parcel.enforceInterface("com.huawei.hms.maps.internal.IInfoWindowAdapter");
            IObjectWrapper infoContents = getInfoContents(IMarkerDelegate.Stub.asInterface(parcel.readStrongBinder()));
            parcel2.writeNoException();
            parcel2.writeStrongBinder(infoContents != null ? infoContents.asBinder() : null);
            return true;
        }
    }

    IObjectWrapper getInfoContents(IMarkerDelegate iMarkerDelegate);

    IObjectWrapper getInfoWindow(IMarkerDelegate iMarkerDelegate);
}
