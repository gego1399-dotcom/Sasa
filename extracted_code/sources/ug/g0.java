package ug;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.bluetooth.BluetoothGattServerCallback;
import android.bluetooth.BluetoothGattService;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import th.RunnableC4886a;

/* loaded from: classes.dex */
public final class g0 extends BluetoothGattServerCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h0 f55659a;

    public g0(h0 h0Var) {
        this.f55659a = h0Var;
    }

    @Override // android.bluetooth.BluetoothGattServerCallback
    public final void onCharacteristicReadRequest(BluetoothDevice device, int i10, int i11, BluetoothGattCharacteristic characteristic) {
        Intrinsics.d(device, "device");
        Intrinsics.d(characteristic, "characteristic");
        super.onCharacteristicReadRequest(device, i10, i11, characteristic);
        h0 h0Var = this.f55659a;
        if (h0Var.f55673h == null) {
            return;
        }
        h0Var.f55671f.post(new RunnableC4929b0(h0Var, device, characteristic, i11, i10, 1));
    }

    @Override // android.bluetooth.BluetoothGattServerCallback
    public final void onCharacteristicWriteRequest(BluetoothDevice device, int i10, BluetoothGattCharacteristic characteristic, boolean z5, boolean z6, int i11, byte[] value) {
        Intrinsics.d(device, "device");
        Intrinsics.d(characteristic, "characteristic");
        Intrinsics.d(value, "value");
        super.onCharacteristicWriteRequest(device, i10, characteristic, z5, z6, i11, value);
        h0 h0Var = this.f55659a;
        h0Var.f55671f.post(new io.sentry.android.replay.screenshot.f(h0Var, device, characteristic, i11, value, z6, i10));
    }

    @Override // android.bluetooth.BluetoothGattServerCallback
    public final void onConnectionStateChange(BluetoothDevice device, int i10, int i11) {
        Intrinsics.d(device, "device");
        super.onConnectionStateChange(device, i10, i11);
        if (i11 == 0) {
            h0 h0Var = this.f55659a;
            synchronized (h0Var.f55674i) {
            }
            h0.a(this.f55659a, device, i10, i11);
            return;
        }
        if (i11 != 2) {
            return;
        }
        h0 h0Var2 = this.f55659a;
        synchronized (h0Var2.f55674i) {
            h0Var2.f55674i.put(device.getAddress(), device);
            Unit unit = Unit.INSTANCE;
        }
        h0 h0Var3 = this.f55659a;
        h0Var3.f55671f.post(new q9.j(8, h0Var3, device));
        h0.a(this.f55659a, device, i10, i11);
    }

    @Override // android.bluetooth.BluetoothGattServerCallback
    public final void onDescriptorReadRequest(BluetoothDevice device, int i10, int i11, BluetoothGattDescriptor descriptor) {
        Intrinsics.d(device, "device");
        Intrinsics.d(descriptor, "descriptor");
        super.onDescriptorReadRequest(device, i10, i11, descriptor);
        h0 h0Var = this.f55659a;
        h0Var.f55671f.post(new RunnableC4929b0(h0Var, device, descriptor, i11, i10, 0));
    }

    @Override // android.bluetooth.BluetoothGattServerCallback
    public final void onDescriptorWriteRequest(final BluetoothDevice device, final int i10, final BluetoothGattDescriptor descriptor, boolean z5, boolean z6, final int i11, final byte[] bArr) {
        Intrinsics.d(device, "device");
        Intrinsics.d(descriptor, "descriptor");
        super.onDescriptorWriteRequest(device, i10, descriptor, z5, z6, i11, bArr);
        descriptor.setValue(bArr);
        String uuid = descriptor.getUuid().toString();
        Intrinsics.c(uuid, "toString(...)");
        Locale locale = Locale.ROOT;
        String lowerCase = uuid.toLowerCase(locale);
        Intrinsics.c(lowerCase, "toLowerCase(...)");
        String lowerCase2 = "00002902-0000-1000-8000-00805f9b34fb".toLowerCase(locale);
        Intrinsics.c(lowerCase2, "toLowerCase(...)");
        if (Intrinsics.areEqual(lowerCase, lowerCase2)) {
            boolean z10 = Arrays.equals(BluetoothGattDescriptor.ENABLE_NOTIFICATION_VALUE, bArr) || Arrays.equals(BluetoothGattDescriptor.ENABLE_INDICATION_VALUE, bArr);
            String uuid2 = descriptor.getCharacteristic().getUuid().toString();
            Intrinsics.c(uuid2, "toString(...)");
            String address = device.getAddress();
            if (address != null) {
                h0 h0Var = this.f55659a;
                h0Var.f55671f.post(new RunnableC4886a(h0Var, address, uuid2, z10, device));
                synchronized (Y.d()) {
                    try {
                        HashMap d7 = Y.d();
                        Object obj = d7.get(address);
                        if (obj == null) {
                            obj = new LinkedHashSet();
                            d7.put(address, obj);
                        }
                        Set set = (Set) obj;
                        if (z10) {
                            set.add(uuid2);
                        } else {
                            set.remove(uuid2);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }
        if (z6) {
            final h0 h0Var2 = this.f55659a;
            h0Var2.f55671f.post(new Runnable() { // from class: ug.e0
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.lang.Runnable
                public final void run() {
                    h0 h0Var3 = h0.this;
                    U u = h0Var3.f55670e;
                    BluetoothDevice bluetoothDevice = device;
                    String address2 = bluetoothDevice.getAddress();
                    String str = address2 == null ? "" : address2;
                    BluetoothGattDescriptor bluetoothGattDescriptor = descriptor;
                    String uuid3 = bluetoothGattDescriptor.getCharacteristic().getUuid().toString();
                    Intrinsics.c(uuid3, "toString(...)");
                    String uuid4 = bluetoothGattDescriptor.getUuid().toString();
                    Intrinsics.c(uuid4, "toString(...)");
                    int i12 = i11;
                    long j10 = i12;
                    int i13 = i10;
                    byte[] bArr2 = bArr;
                    I.t0 t0Var = new I.t0(h0Var3, bluetoothDevice, i13, i12, bArr2);
                    u.getClass();
                    String str2 = u.f55600b;
                    String p10 = Rh.C.p("dev.flutter.pigeon.universal_ble.UniversalBlePeripheralCallback.onDescriptorWriteRequest", str2.length() > 0 ? ".".concat(str2) : "");
                    Sh.f fVar = u.f55599a;
                    Lazy lazy = U.f55598c;
                    new Em.X(fVar, p10, A2.k.u(), null, 3).p(CollectionsKt.listOf(str, uuid3, uuid4, Long.valueOf(j10), bArr2), new io.sentry.android.core.w0(14, t0Var, p10));
                }
            });
        }
    }

    @Override // android.bluetooth.BluetoothGattServerCallback
    public final void onMtuChanged(BluetoothDevice bluetoothDevice, int i10) {
        String address;
        super.onMtuChanged(bluetoothDevice, i10);
        if (bluetoothDevice == null || (address = bluetoothDevice.getAddress()) == null) {
            return;
        }
        h0 h0Var = this.f55659a;
        synchronized (h0Var.f55675j) {
            h0Var.f55675j.put(address, Integer.valueOf(i10));
            Unit unit = Unit.INSTANCE;
        }
        h0Var.f55671f.post(new e.l(h0Var, address, i10, 6));
    }

    @Override // android.bluetooth.BluetoothGattServerCallback
    public final void onServiceAdded(int i10, BluetoothGattService service) {
        Intrinsics.d(service, "service");
        super.onServiceAdded(i10, service);
        String str = i10 != 0 ? "Adding Service failed" : null;
        h0 h0Var = this.f55659a;
        h0Var.f55671f.post(new f0(h0Var, service, str, 0));
    }
}
