package ug;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGattServer;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: ug.c0, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final /* synthetic */ class C4931c0 implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h0 f55629a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BluetoothDevice f55630b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f55631c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f55632d;

    public /* synthetic */ C4931c0(h0 h0Var, BluetoothDevice bluetoothDevice, int i10, int i11) {
        this.f55629a = h0Var;
        this.f55630b = bluetoothDevice;
        this.f55631c = i10;
        this.f55632d = i11;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Object value = ((Result) obj).getValue();
        if (Result.m72isFailureimpl(value)) {
            value = null;
        }
        B b7 = (B) value;
        h0 h0Var = this.f55629a;
        BluetoothDevice bluetoothDevice = this.f55630b;
        int i10 = this.f55631c;
        int i11 = this.f55632d;
        if (b7 == null) {
            BluetoothGattServer bluetoothGattServer = h0Var.f55673h;
            if (bluetoothGattServer != null) {
                bluetoothGattServer.sendResponse(bluetoothDevice, i10, 257, i11, h0Var.f55676k);
            }
        } else {
            BluetoothGattServer bluetoothGattServer2 = h0Var.f55673h;
            if (bluetoothGattServer2 != null) {
                Long b8 = b7.b();
                int longValue = b8 != null ? (int) b8.longValue() : 0;
                Long a2 = b7.a();
                if (a2 != null) {
                    i11 = (int) a2.longValue();
                }
                bluetoothGattServer2.sendResponse(bluetoothDevice, i10, longValue, i11, b7.c());
            }
        }
        return Unit.INSTANCE;
    }
}
