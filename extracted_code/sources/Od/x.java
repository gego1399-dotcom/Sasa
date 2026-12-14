package Od;

import Em.X;
import Gl.C;
import Rd.Q0;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattServer;
import android.util.Log;
import android.view.View;
import android.webkit.WebView;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import mi.AbstractC4307q;
import mi.C4279c;
import mi.C4315u0;
import mi.K0;
import mi.X0;
import mi.Y0;
import ug.N;
import ug.h0;
import ug.n0;
import ug.v0;

/* loaded from: classes3.dex */
public final /* synthetic */ class x implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11391a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f11392b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f11393c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f11394d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f11395e;

    public /* synthetic */ x(int i10, Object obj, Object obj2, Object obj3, boolean z5) {
        this.f11391a = i10;
        this.f11393c = obj;
        this.f11394d = obj2;
        this.f11395e = obj3;
        this.f11392b = z5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f11391a;
        int i11 = 1;
        int i12 = 3;
        Object obj = this.f11395e;
        boolean z5 = this.f11392b;
        Object obj2 = this.f11394d;
        Object obj3 = this.f11393c;
        switch (i10) {
            case 0:
                Ud.c cVar = (Ud.c) obj3;
                cVar.getClass();
                Log.isLoggable("FirebaseCrashlytics", 3);
                ((Ud.a) cVar.f16224c).d((Q0) obj2, ((Qd.c) obj).b(), z5);
                return;
            case 1:
                io.sentry.android.replay.screenshot.i iVar = (io.sentry.android.replay.screenshot.i) obj3;
                try {
                    iVar.d((View) obj2, (io.sentry.android.replay.viewhierarchy.g) obj, !z5);
                    return;
                } finally {
                    iVar.h();
                }
            case 2:
                X0 x02 = (X0) obj3;
                WebView webViewArg = (WebView) obj2;
                String urlArg = (String) obj;
                Y0 y02 = x02.f51978a;
                K0 k02 = new K0(i11);
                y02.getClass();
                Intrinsics.d(webViewArg, "webViewArg");
                Intrinsics.d(urlArg, "urlArg");
                C c2 = y02.f52071a;
                c2.getClass();
                if (((C4279c) c2.f5825c).d(x02)) {
                    new X((Sh.f) c2.f5824b, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.doUpdateVisitedHistory", c2.e(), null, 3).p(CollectionsKt.listOf(x02, webViewArg, urlArg, Boolean.valueOf(z5)), new C4315u0(k02, i12));
                    return;
                }
                Result.Companion companion = Result.INSTANCE;
                AbstractC4307q.l("missing-instance-error", "Callback to `WebViewClient.doUpdateVisitedHistory` failed because native instance was not in the instance manager.", "");
                int i13 = X0.f51977c;
                return;
            case 3:
                BluetoothDevice bluetoothDevice = (BluetoothDevice) obj2;
                BluetoothGattCharacteristic bluetoothGattCharacteristic = (BluetoothGattCharacteristic) obj;
                BluetoothGattServer bluetoothGattServer = ((h0) obj3).f55673h;
                if (bluetoothGattServer != null) {
                    bluetoothGattServer.notifyCharacteristicChanged(bluetoothDevice, bluetoothGattCharacteristic, z5);
                    return;
                }
                return;
            default:
                String str = (String) obj2;
                String str2 = (String) obj;
                N n = ((v0) obj3).f55793f;
                if (n != null) {
                    n0 n0Var = new n0(i12);
                    String str3 = n.f55558b;
                    String p10 = Rh.C.p("dev.flutter.pigeon.universal_ble.UniversalBleCallbackChannel.onPairStateChange", str3.length() > 0 ? ".".concat(str3) : "");
                    new X(n.f55557a, p10, (Sh.n) N.f55556c.getValue(), null, 3).p(CollectionsKt.listOf(str, Boolean.valueOf(z5), str2), new bh.l(n0Var, p10, 23));
                    return;
                }
                return;
        }
    }

    public /* synthetic */ x(v0 v0Var, String str, boolean z5, String str2) {
        this.f11391a = 4;
        this.f11393c = v0Var;
        this.f11394d = str;
        this.f11392b = z5;
        this.f11395e = str2;
    }
}
