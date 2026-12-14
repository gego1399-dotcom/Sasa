package com.incognia.internal;

import android.bluetooth.BluetoothClass;
import android.bluetooth.BluetoothDevice;
import android.os.ParcelUuid;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class t1 {
    public static Ve b(BluetoothDevice bluetoothDevice) {
        ArrayList arrayList;
        BluetoothClass bluetoothClass = bluetoothDevice.getBluetoothClass();
        String alias = CnH.b(CnH.f35271b, 30, 0, 2) ? bluetoothDevice.getAlias() : null;
        ParcelUuid[] uuids = bluetoothDevice.getUuids();
        if (uuids != null) {
            ArrayList arrayList2 = new ArrayList(uuids.length);
            for (ParcelUuid parcelUuid : uuids) {
                arrayList2.add(parcelUuid.getUuid().toString());
            }
            arrayList = arrayList2;
        } else {
            arrayList = null;
        }
        return new Ve(bluetoothDevice.getName(), bluetoothDevice.getAddress(), alias, bluetoothDevice.getBondState(), bluetoothDevice.getType(), bluetoothClass != null ? Integer.valueOf(bluetoothClass.getMajorDeviceClass()) : null, bluetoothClass != null ? Integer.valueOf(bluetoothClass.getDeviceClass()) : null, arrayList, CnH.b(CnH.f35271b, 35, 0, 2) ? Integer.valueOf(bluetoothDevice.getAddressType()) : null);
    }
}
