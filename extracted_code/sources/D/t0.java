package D;

import F.EnumC0338i0;
import P.F0;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGattServer;
import h0.C3497m0;
import h0.C3513y;
import h0.InterfaceC3509u;
import i1.C3641D;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import y.C5247E;
import y.C5252J;

/* loaded from: classes3.dex */
public final /* synthetic */ class t0 implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3004a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f3005b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f3006c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f3007d;

    public /* synthetic */ t0(Object obj, int i10, Object obj2, int i11) {
        this.f3004a = i11;
        this.f3007d = obj;
        this.f3006c = i10;
        this.f3005b = obj2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        InterfaceC3509u interfaceC3509u;
        InterfaceC3509u interfaceC3509u2;
        int i10;
        int i11 = this.f3004a;
        int i12 = this.f3006c;
        Object obj2 = this.f3005b;
        Object obj3 = this.f3007d;
        switch (i11) {
            case 0:
                v0 v0Var = (v0) obj3;
                Q0.b0 b0Var = (Q0.b0) obj2;
                Q0.a0 a0Var = (Q0.a0) obj;
                int f6 = v0Var.f3016o.f();
                if (f6 < 0) {
                    f6 = 0;
                }
                if (f6 <= i12) {
                    i12 = f6;
                }
                int i13 = -i12;
                boolean z5 = v0Var.f3017p;
                int i14 = z5 ? 0 : i13;
                if (!z5) {
                    i13 = 0;
                }
                a0Var.f12595a = true;
                Q0.a0.j(a0Var, b0Var, i14, i13);
                Unit unit = Unit.INSTANCE;
                a0Var.f12595a = false;
                break;
            case 1:
                F0 f02 = (F0) obj3;
                Q0.b0 b0Var2 = (Q0.b0) obj2;
                Q0.a0 a0Var2 = (Q0.a0) obj;
                int i15 = f02.f11634b;
                P.w0 w0Var = f02.f11633a;
                C3641D c3641d = f02.f11635c;
                P.y0 y0Var = (P.y0) f02.f11636d.invoke();
                w0Var.b(EnumC0338i0.f4684a, P.W.l(a0Var2, i15, c3641d, y0Var != null ? y0Var.f11994a : null, false, b0Var2.f12597a), i12, b0Var2.f12598b);
                Q0.a0.i(a0Var2, b0Var2, 0, Math.round(-w0Var.a()));
                break;
            case 2:
                C3497m0 c3497m0 = (C3497m0) obj3;
                C5247E c5247e = (C5247E) obj2;
                InterfaceC3509u interfaceC3509u3 = (InterfaceC3509u) obj;
                if (c3497m0.f45847e == i12 && Intrinsics.areEqual(c5247e, c3497m0.f45848f) && (interfaceC3509u3 instanceof C3513y)) {
                    long[] jArr = c5247e.f57847a;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i16 = 0;
                        while (true) {
                            long j10 = jArr[i16];
                            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i17 = 8;
                                int i18 = 8 - ((~(i16 - length)) >>> 31);
                                int i19 = 0;
                                while (i19 < i18) {
                                    if ((255 & j10) < 128) {
                                        int i20 = (i16 << 3) + i19;
                                        Object obj4 = c5247e.f57848b[i20];
                                        boolean z6 = c5247e.f57849c[i20] != i12;
                                        if (z6) {
                                            i10 = i17;
                                            C3513y c3513y = (C3513y) interfaceC3509u3;
                                            C5252J c5252j = c3513y.f45996g;
                                            Ol.l.Y(c5252j, obj4, c3497m0);
                                            interfaceC3509u2 = interfaceC3509u3;
                                            if (obj4 instanceof h0.F) {
                                                h0.F f10 = (h0.F) obj4;
                                                if (!c5252j.c(f10)) {
                                                    Ol.l.Z(c3513y.f45999j, f10);
                                                }
                                                C5252J c5252j2 = c3497m0.f45849g;
                                                if (c5252j2 != null) {
                                                    c5252j2.k(obj4);
                                                }
                                            }
                                        } else {
                                            interfaceC3509u2 = interfaceC3509u3;
                                            i10 = i17;
                                        }
                                        if (z6) {
                                            c5247e.g(i20);
                                        }
                                    } else {
                                        interfaceC3509u2 = interfaceC3509u3;
                                        i10 = i17;
                                    }
                                    j10 >>= i10;
                                    i19++;
                                    i17 = i10;
                                    interfaceC3509u3 = interfaceC3509u2;
                                }
                                interfaceC3509u = interfaceC3509u3;
                                if (i18 != i17) {
                                }
                            } else {
                                interfaceC3509u = interfaceC3509u3;
                            }
                            if (i16 != length) {
                                i16++;
                                interfaceC3509u3 = interfaceC3509u;
                            }
                        }
                    }
                }
                break;
            default:
                ug.h0 h0Var = (ug.h0) obj3;
                BluetoothDevice bluetoothDevice = (BluetoothDevice) obj2;
                Object value = ((Result) obj).getValue();
                ug.B b7 = (ug.B) (Result.m72isFailureimpl(value) ? null : value);
                int i21 = this.f3006c;
                if (b7 == null) {
                    BluetoothGattServer bluetoothGattServer = h0Var.f55673h;
                    if (bluetoothGattServer != null) {
                        bluetoothGattServer.sendResponse(bluetoothDevice, i21, 257, 0, h0Var.f55676k);
                    }
                } else {
                    BluetoothGattServer bluetoothGattServer2 = h0Var.f55673h;
                    if (bluetoothGattServer2 != null) {
                        Long b8 = b7.b();
                        int longValue = b8 != null ? (int) b8.longValue() : 0;
                        Long a2 = b7.a();
                        bluetoothGattServer2.sendResponse(bluetoothDevice, i21, longValue, a2 != null ? (int) a2.longValue() : 0, b7.c());
                    }
                }
                break;
        }
        return Unit.INSTANCE;
    }

    public /* synthetic */ t0(Object obj, Object obj2, int i10, int i11) {
        this.f3004a = i11;
        this.f3007d = obj;
        this.f3005b = obj2;
        this.f3006c = i10;
    }
}
