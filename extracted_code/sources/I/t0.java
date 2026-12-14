package I;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGattServer;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes3.dex */
public final /* synthetic */ class t0 implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6894a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f6895b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f6896c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f6897d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f6898e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f6899f;

    public /* synthetic */ t0(u0 u0Var, int i10, Q0.b0 b0Var, int i11, Q0.O o3) {
        this.f6897d = u0Var;
        this.f6895b = i10;
        this.f6898e = b0Var;
        this.f6896c = i11;
        this.f6899f = o3;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte[] bArr;
        byte[] c2;
        Long a2;
        Long b7;
        switch (this.f6894a) {
            case 0:
                u0 u0Var = (u0) this.f6897d;
                Q0.a0.g((Q0.a0) obj, (Q0.b0) this.f6898e, ((q1.n) u0Var.f6903p.invoke(new q1.r(((this.f6895b - r1.f12597a) << 32) | ((this.f6896c - r1.f12598b) & 4294967295L)), ((Q0.O) this.f6899f).getLayoutDirection())).f54252a);
                break;
            default:
                ug.h0 h0Var = (ug.h0) this.f6897d;
                BluetoothDevice bluetoothDevice = (BluetoothDevice) this.f6898e;
                byte[] bArr2 = (byte[]) this.f6899f;
                Object value = ((Result) obj).getValue();
                if (Result.m72isFailureimpl(value)) {
                    value = null;
                }
                ug.E e10 = (ug.E) value;
                BluetoothGattServer bluetoothGattServer = h0Var.f55673h;
                if (bluetoothGattServer != null) {
                    int longValue = (e10 == null || (b7 = e10.b()) == null) ? 0 : (int) b7.longValue();
                    int longValue2 = (e10 == null || (a2 = e10.a()) == null) ? this.f6896c : (int) a2.longValue();
                    if (e10 == null || (c2 = e10.c()) == null) {
                        if (bArr2 == null) {
                            bArr2 = h0Var.f55676k;
                        }
                        bArr = bArr2;
                    } else {
                        bArr = c2;
                    }
                    bluetoothGattServer.sendResponse(bluetoothDevice, this.f6895b, longValue, longValue2, bArr);
                }
                break;
        }
        return Unit.INSTANCE;
    }

    public /* synthetic */ t0(ug.h0 h0Var, BluetoothDevice bluetoothDevice, int i10, int i11, byte[] bArr) {
        this.f6897d = h0Var;
        this.f6898e = bluetoothDevice;
        this.f6895b = i10;
        this.f6896c = i11;
        this.f6899f = bArr;
    }
}
