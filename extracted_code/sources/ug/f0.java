package ug;

import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattService;
import android.os.Bundle;
import android.view.View;
import android.view.ViewParent;
import com.braze.ui.inappmessage.views.InAppMessageImmersiveBaseView;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import mi.K0;
import o2.C4479d;

/* loaded from: classes4.dex */
public final /* synthetic */ class f0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f55652a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f55653b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f55654c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f55655d;

    public /* synthetic */ f0(Object obj, Object obj2, Object obj3, int i10) {
        this.f55652a = i10;
        this.f55654c = obj;
        this.f55655d = obj2;
        this.f55653b = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        N n;
        int i10 = this.f55652a;
        Object obj = this.f55653b;
        Object obj2 = this.f55655d;
        Object obj3 = this.f55654c;
        switch (i10) {
            case 0:
                String str = (String) obj;
                U u = ((h0) obj3).f55670e;
                String uuid = ((BluetoothGattService) obj2).getUuid().toString();
                Intrinsics.c(uuid, "toString(...)");
                K0 k02 = new K0(26);
                u.getClass();
                String str2 = u.f55600b;
                String p10 = Rh.C.p("dev.flutter.pigeon.universal_ble.UniversalBlePeripheralCallback.onServiceAdded", str2.length() > 0 ? ".".concat(str2) : "");
                Sh.f fVar = u.f55599a;
                Lazy lazy = U.f55598c;
                new Em.X(fVar, p10, A2.k.u(), null, 3).p(CollectionsKt.listOf(uuid, str), new bh.l(k02, p10, 25));
                break;
            case 1:
                v0 v0Var = (v0) obj3;
                BluetoothGatt bluetoothGatt = (BluetoothGatt) obj2;
                String str3 = (String) obj;
                if (v0Var.f55784B.remove(bluetoothGatt)) {
                    EnumC4941m enumC4941m = T.f55596a;
                    T.b("No STATE_DISCONNECTED for " + str3 + ", closing gatt");
                    bluetoothGatt.close();
                    Intrinsics.checkNotNull(str3);
                    if (!S.g(str3) && (n = v0Var.f55793f) != null) {
                        n.a(str3, false, null, new n0(1));
                        break;
                    }
                }
                break;
            case 2:
                String callbackName = (String) obj;
                Bundle args = (Bundle) obj2;
                ((C4479d) obj3).getClass();
                Intrinsics.d(callbackName, "callbackName");
                Intrinsics.d(args, "args");
                break;
            default:
                InAppMessageImmersiveBaseView.setLargerCloseButtonClickArea$lambda$8((View) obj3, (InAppMessageImmersiveBaseView) obj2, (ViewParent) obj);
                break;
        }
    }

    public /* synthetic */ f0(C4479d c4479d, String str, Bundle bundle) {
        this.f55652a = 2;
        this.f55654c = c4479d;
        this.f55653b = str;
        this.f55655d = bundle;
    }
}
