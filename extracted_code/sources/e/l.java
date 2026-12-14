package e;

import Em.X;
import S0.C0;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.AssetFileDescriptor;
import android.os.Bundle;
import com.google.android.gms.internal.auth.AbstractC2083t;
import f4.C3271a;
import f4.InterfaceC3273c;
import i.C3617d;
import i.InterfaceC3614a;
import j.C3899a;
import java.io.IOException;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import mi.K0;
import o2.BinderC4485j;
import o2.C4479d;
import p2.C4559a;
import r9.C4711i;
import ug.N;
import ug.S;
import ug.U;
import ug.h0;
import ug.n0;
import ug.v0;

/* loaded from: classes3.dex */
public final /* synthetic */ class l implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f43080a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f43081b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f43082c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f43083d;

    public /* synthetic */ l(Object obj, int i10, Object obj2, int i11) {
        this.f43080a = i11;
        this.f43081b = obj;
        this.f43082c = i10;
        this.f43083d = obj2;
    }

    /* JADX WARN: Type inference failed for: r0v48, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.i] */
    @Override // java.lang.Runnable
    public final void run() {
        int i10 = 0;
        switch (this.f43080a) {
            case 0:
                m mVar = (m) this.f43081b;
                int i11 = this.f43082c;
                Object obj = ((C3899a) this.f43083d).f49718a;
                String str = (String) mVar.f46500a.get(Integer.valueOf(i11));
                if (str == null) {
                    return;
                }
                C3617d c3617d = (C3617d) mVar.f46504e.get(str);
                if ((c3617d != null ? c3617d.f46490a : null) == null) {
                    mVar.f46506g.remove(str);
                    mVar.f46505f.put(str, obj);
                    return;
                }
                InterfaceC3614a interfaceC3614a = c3617d.f46490a;
                Intrinsics.b(interfaceC3614a, "null cannot be cast to non-null type androidx.activity.result.ActivityResultCallback<O of androidx.activity.result.ActivityResultRegistry.dispatchResult>");
                if (mVar.f46503d.remove(str)) {
                    interfaceC3614a.a(obj);
                    return;
                }
                return;
            case 1:
                ((m) this.f43081b).a(this.f43082c, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", (IntentSender.SendIntentException) this.f43083d));
                return;
            case 2:
                ((InterfaceC3273c) ((C3271a) this.f43081b).f44543d).d(this.f43082c, this.f43083d);
                return;
            case 3:
                ((Zg.a) this.f43081b).d(this.f43082c, this.f43083d);
                return;
            case 4:
                BinderC4485j binderC4485j = (BinderC4485j) this.f43081b;
                AssetFileDescriptor assetFileDescriptor = (AssetFileDescriptor) this.f43083d;
                int i12 = this.f43082c;
                C0 c0 = binderC4485j.f53362b;
                v1.i iVar = binderC4485j.f53361a;
                c0.w(iVar);
                try {
                    c0.p(iVar, i12, AbstractC2083t.E(assetFileDescriptor, c0.f14636a, true));
                    return;
                } catch (IOException e10) {
                    e = e10;
                    iVar.b(new o2.m("Retrieving error failed: " + e.getMessage()));
                    return;
                } catch (UnsupportedOperationException e11) {
                    e = e11;
                    iVar.b(new o2.m("Retrieving error failed: " + e.getMessage()));
                    return;
                } catch (C4559a unused) {
                    throw new AssertionError("unreachable");
                }
            case 5:
                h0 h0Var = (h0) this.f43081b;
                BluetoothDevice bluetoothDevice = (BluetoothDevice) this.f43083d;
                int i13 = this.f43082c;
                U u = h0Var.f55670e;
                String address = bluetoothDevice.getAddress();
                Intrinsics.c(address, "getAddress(...)");
                boolean z5 = i13 == 2;
                K0 k02 = new K0(22);
                u.getClass();
                String str2 = u.f55600b;
                String p10 = Rh.C.p("dev.flutter.pigeon.universal_ble.UniversalBlePeripheralCallback.onConnectionStateChange", str2.length() > 0 ? ".".concat(str2) : "");
                Sh.f fVar = u.f55599a;
                Lazy lazy = U.f55598c;
                new X(fVar, p10, A2.k.u(), null, 3).p(CollectionsKt.listOf(address, Boolean.valueOf(z5)), new bh.l(k02, p10, 26));
                return;
            case 6:
                h0 h0Var2 = (h0) this.f43081b;
                String str3 = (String) this.f43083d;
                int i14 = this.f43082c;
                U u6 = h0Var2.f55670e;
                long j10 = i14;
                K0 k03 = new K0(28);
                u6.getClass();
                String str4 = u6.f55600b;
                String p11 = Rh.C.p("dev.flutter.pigeon.universal_ble.UniversalBlePeripheralCallback.onMtuChange", str4.length() > 0 ? ".".concat(str4) : "");
                Sh.f fVar2 = u6.f55599a;
                Lazy lazy2 = U.f55598c;
                new X(fVar2, p11, A2.k.u(), null, 3).p(CollectionsKt.listOf(str3, Long.valueOf(j10)), new bh.l(k03, p11, 24));
                return;
            case 7:
                v0 v0Var = (v0) this.f43081b;
                BluetoothGatt bluetoothGatt = (BluetoothGatt) this.f43083d;
                int i15 = this.f43082c;
                N n = v0Var.f55793f;
                if (n != null) {
                    String address2 = bluetoothGatt.getDevice().getAddress();
                    Intrinsics.c(address2, "getAddress(...)");
                    n.a(address2, true, S.i(i15), new K0(29));
                    return;
                }
                return;
            case 8:
                v0 v0Var2 = (v0) this.f43081b;
                String str5 = (String) this.f43083d;
                int i16 = this.f43082c;
                N n3 = v0Var2.f55793f;
                if (n3 != null) {
                    Intrinsics.checkNotNull(str5);
                    n3.a(str5, false, S.i(i16), new n0(i10));
                    return;
                }
                return;
            case 9:
                C4479d c4479d = (C4479d) this.f43081b;
                int i17 = this.f43082c;
                Bundle extras = (Bundle) this.f43083d;
                c4479d.getClass();
                Intrinsics.d(extras, "extras");
                ?? r02 = ((C4711i) c4479d.f53358b).f54549f;
                if (r02 != 0) {
                    r02.invoke(Integer.valueOf(i17));
                    return;
                }
                return;
            default:
                ((v.p) this.f43081b).onGreatestScrollPercentageIncreased(this.f43082c, (Bundle) this.f43083d);
                return;
        }
    }

    public /* synthetic */ l(Object obj, Object obj2, int i10, int i11) {
        this.f43080a = i11;
        this.f43081b = obj;
        this.f43083d = obj2;
        this.f43082c = i10;
    }
}
