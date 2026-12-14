package ug;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.os.Parcelable;
import java.util.HashMap;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: ug.b0, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final /* synthetic */ class RunnableC4929b0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f55620a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h0 f55621b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ BluetoothDevice f55622c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f55623d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f55624e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Parcelable f55625f;

    public /* synthetic */ RunnableC4929b0(h0 h0Var, BluetoothDevice bluetoothDevice, Parcelable parcelable, int i10, int i11, int i12) {
        this.f55620a = i12;
        this.f55621b = h0Var;
        this.f55622c = bluetoothDevice;
        this.f55625f = parcelable;
        this.f55623d = i10;
        this.f55624e = i11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        byte[] bArr;
        switch (this.f55620a) {
            case 0:
                h0 h0Var = this.f55621b;
                BluetoothDevice bluetoothDevice = this.f55622c;
                BluetoothGattDescriptor bluetoothGattDescriptor = (BluetoothGattDescriptor) this.f55625f;
                int i10 = this.f55623d;
                int i11 = this.f55624e;
                U u = h0Var.f55670e;
                String address = bluetoothDevice.getAddress();
                Intrinsics.c(address, "getAddress(...)");
                String uuid = bluetoothGattDescriptor.getCharacteristic().getUuid().toString();
                Intrinsics.c(uuid, "toString(...)");
                String uuid2 = bluetoothGattDescriptor.getUuid().toString();
                Intrinsics.c(uuid2, "toString(...)");
                long j10 = i10;
                HashMap hashMap = Y.f55607b;
                synchronized (hashMap) {
                    String uuid3 = bluetoothGattDescriptor.getUuid().toString();
                    Intrinsics.c(uuid3, "toString(...)");
                    String lowerCase = uuid3.toLowerCase(Locale.ROOT);
                    Intrinsics.c(lowerCase, "toLowerCase(...)");
                    bArr = (byte[]) hashMap.get(lowerCase);
                }
                C4931c0 c4931c0 = new C4931c0(h0Var, bluetoothDevice, i11, i10);
                u.getClass();
                String str = u.f55600b;
                String p10 = Rh.C.p("dev.flutter.pigeon.universal_ble.UniversalBlePeripheralCallback.onDescriptorReadRequest", str.length() > 0 ? ".".concat(str) : "");
                Sh.f fVar = u.f55599a;
                Lazy lazy = U.f55598c;
                new Em.X(fVar, p10, A2.k.u(), null, 3).p(CollectionsKt.listOf(address, uuid, uuid2, Long.valueOf(j10), bArr), new io.sentry.android.core.w0(16, c4931c0, p10));
                return;
            default:
                h0 h0Var2 = this.f55621b;
                BluetoothDevice bluetoothDevice2 = this.f55622c;
                BluetoothGattCharacteristic bluetoothGattCharacteristic = (BluetoothGattCharacteristic) this.f55625f;
                int i12 = this.f55623d;
                int i13 = this.f55624e;
                U u6 = h0Var2.f55670e;
                String address2 = bluetoothDevice2.getAddress();
                Intrinsics.c(address2, "getAddress(...)");
                String uuid4 = bluetoothGattCharacteristic.getUuid().toString();
                Intrinsics.c(uuid4, "toString(...)");
                long j11 = i12;
                byte[] value = bluetoothGattCharacteristic.getValue();
                D.t0 t0Var = new D.t0(h0Var2, bluetoothDevice2, i13, 3);
                u6.getClass();
                String str2 = u6.f55600b;
                String p11 = Rh.C.p("dev.flutter.pigeon.universal_ble.UniversalBlePeripheralCallback.onReadRequest", str2.length() > 0 ? ".".concat(str2) : "");
                Sh.f fVar2 = u6.f55599a;
                Lazy lazy2 = U.f55598c;
                new Em.X(fVar2, p11, A2.k.u(), null, 3).p(CollectionsKt.listOf(address2, uuid4, Long.valueOf(j11), value), new io.sentry.android.core.w0(15, t0Var, p11));
                return;
        }
    }
}
