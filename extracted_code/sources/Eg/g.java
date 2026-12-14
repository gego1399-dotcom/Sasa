package eg;

import android.app.Activity;
import android.telephony.TelephonyManager;
import com.google.android.gms.tasks.Task;
import com.google.firebase.messaging.z;
import io.flutter.embedding.engine.plugins.FlutterPlugin$FlutterPluginBinding;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import tc.AbstractC4875k;
import tc.C4881q;

/* loaded from: classes.dex */
public class g implements Oh.b, Ph.a, io.flutter.plugin.common.d {

    /* renamed from: a, reason: collision with root package name */
    public Activity f44090a;

    /* renamed from: b, reason: collision with root package name */
    public io.flutter.plugin.common.a f44091b;

    /* renamed from: c, reason: collision with root package name */
    public MethodChannel f44092c;

    /* renamed from: d, reason: collision with root package name */
    public z f44093d;

    /* renamed from: e, reason: collision with root package name */
    public final C3212b f44094e = new C3212b(this);

    public final void a() {
        z zVar = this.f44093d;
        if (zVar != null) {
            try {
                this.f44090a.unregisterReceiver(zVar);
            } catch (Exception unused) {
            }
            this.f44093d = null;
        }
    }

    @Override // Ph.a
    public final void onAttachedToActivity(ActivityPluginBinding activityPluginBinding) {
        this.f44090a = activityPluginBinding.getActivity();
        activityPluginBinding.d(this.f44094e);
    }

    @Override // Oh.b
    public final void onAttachedToEngine(FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding) {
        MethodChannel methodChannel = new MethodChannel(flutterPlugin$FlutterPluginBinding.f47278c, "sms_autofill");
        this.f44092c = methodChannel;
        methodChannel.b(this);
    }

    @Override // Ph.a
    public final void onDetachedFromActivity() {
        a();
    }

    @Override // Ph.a
    public final void onDetachedFromActivityForConfigChanges() {
        a();
    }

    @Override // Oh.b
    public final void onDetachedFromEngine(FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding) {
        a();
    }

    @Override // io.flutter.plugin.common.d
    public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        String str = methodCall.f47337a;
        str.getClass();
        switch (str) {
            case "listenForCode":
                String str2 = (String) methodCall.a("smsCodeRegexPattern");
                Task c2 = Zl.b.w(this.f44090a).c();
                io.flutter.plugin.common.a aVar = (io.flutter.plugin.common.a) result;
                c cVar = new c(this, str2, aVar);
                C4881q c4881q = (C4881q) c2;
                c4881q.getClass();
                c4881q.f(AbstractC4875k.f55148a, cVar);
                c2.d(new d(aVar));
                break;
            case "unregisterListener":
                a();
                ((io.flutter.plugin.common.a) result).success("successfully unregister receiver");
                break;
            case "getAppSignature":
                ((io.flutter.plugin.common.a) result).success(new C3211a(this.f44090a.getApplicationContext()).a());
                break;
            case "requestPhoneHint":
                this.f44091b = (io.flutter.plugin.common.a) result;
                if (((TelephonyManager) this.f44090a.getSystemService("phone")).getSimState() == 1) {
                    io.flutter.plugin.common.a aVar2 = this.f44091b;
                    if (aVar2 != null) {
                        aVar2.success(null);
                        break;
                    }
                } else {
                    Task d7 = Mj.a.E(this.f44090a).d(K0.c.q());
                    f fVar = new f(this);
                    C4881q c4881q2 = (C4881q) d7;
                    c4881q2.getClass();
                    c4881q2.f(AbstractC4875k.f55148a, fVar);
                    c4881q2.d(new e(this));
                    break;
                }
                break;
            default:
                ((io.flutter.plugin.common.a) result).notImplemented();
                break;
        }
    }

    @Override // Ph.a
    public final void onReattachedToActivityForConfigChanges(ActivityPluginBinding activityPluginBinding) {
        this.f44090a = activityPluginBinding.getActivity();
        activityPluginBinding.d(this.f44094e);
    }
}
