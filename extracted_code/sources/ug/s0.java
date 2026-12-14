package ug;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCallback;
import android.bluetooth.BluetoothGattService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class s0 extends BluetoothGattCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BluetoothDevice f55757a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.s f55758b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ B.H f55759c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v0 f55760d;

    public s0(BluetoothDevice bluetoothDevice, kotlin.jvm.internal.s sVar, B.H h6, v0 v0Var) {
        this.f55757a = bluetoothDevice;
        this.f55758b = sVar;
        this.f55759c = h6;
        this.f55760d = v0Var;
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onConnectionStateChange(BluetoothGatt bluetoothGatt, int i10, int i11) {
        B.H h6 = this.f55759c;
        kotlin.jvm.internal.s sVar = this.f55758b;
        if (i10 != 0 || i11 != 2) {
            v0.e(sVar, h6, null);
            return;
        }
        if (bluetoothGatt == null || !bluetoothGatt.discoverServices()) {
            v0.e(sVar, h6, null);
            String address = this.f55757a.getAddress();
            Intrinsics.c(address, "getAddress(...)");
            if (S.g(address) || bluetoothGatt == null) {
                return;
            }
            bluetoothGatt.disconnect();
        }
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onServicesDiscovered(BluetoothGatt bluetoothGatt, int i10) {
        ArrayList arrayList;
        List<BluetoothGattService> services;
        int collectionSizeOrDefault;
        BluetoothDevice bluetoothDevice = this.f55757a;
        if (i10 == 0) {
            if (bluetoothGatt == null || (services = bluetoothGatt.getServices()) == null) {
                arrayList = null;
            } else {
                List<BluetoothGattService> list = services;
                collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10);
                arrayList = new ArrayList(collectionSizeOrDefault);
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((BluetoothGattService) it.next()).getUuid().toString());
                }
            }
            if (arrayList != null) {
                String address = bluetoothDevice.getAddress();
                Intrinsics.c(address, "getAddress(...)");
                this.f55760d.i(address, arrayList);
            }
            v0.e(this.f55758b, this.f55759c, arrayList);
        }
        String address2 = bluetoothDevice.getAddress();
        Intrinsics.c(address2, "getAddress(...)");
        if (S.g(address2) || bluetoothGatt == null) {
            return;
        }
        bluetoothGatt.disconnect();
    }
}
