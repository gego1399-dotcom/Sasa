package ug;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGattServer;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes4.dex */
public final /* synthetic */ class d0 implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f55636a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h0 f55637b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ BluetoothDevice f55638c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f55639d;

    public /* synthetic */ d0(boolean z5, h0 h0Var, BluetoothDevice bluetoothDevice, int i10) {
        this.f55636a = z5;
        this.f55637b = h0Var;
        this.f55638c = bluetoothDevice;
        this.f55639d = i10;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        h0 h0Var;
        BluetoothGattServer bluetoothGattServer;
        byte[] bArr;
        Long a2;
        Long b7;
        Object value = ((Result) obj).getValue();
        if (Result.m72isFailureimpl(value)) {
            value = null;
        }
        E e10 = (E) value;
        if (this.f55636a && (bluetoothGattServer = (h0Var = this.f55637b).f55673h) != null) {
            int i10 = 0;
            int longValue = (e10 == null || (b7 = e10.b()) == null) ? 0 : (int) b7.longValue();
            if (e10 != null && (a2 = e10.a()) != null) {
                i10 = (int) a2.longValue();
            }
            int i11 = i10;
            if (e10 == null || (bArr = e10.c()) == null) {
                bArr = h0Var.f55676k;
            }
            bluetoothGattServer.sendResponse(this.f55638c, this.f55639d, longValue, i11, bArr);
        }
        return Unit.INSTANCE;
    }
}
