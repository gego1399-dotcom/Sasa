package gg;

import Oh.b;
import Sh.g;
import Sh.h;
import Sh.i;
import Sh.j;
import Sh.q;
import android.content.Intent;
import io.flutter.embedding.engine.plugins.FlutterPlugin$FlutterPluginBinding;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.common.d;

/* renamed from: gg.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C3376a implements b, d, i, Ph.a, q {

    /* renamed from: a, reason: collision with root package name */
    public MethodChannel f45349a;

    /* renamed from: b, reason: collision with root package name */
    public j f45350b;

    /* renamed from: c, reason: collision with root package name */
    public h f45351c;

    /* renamed from: d, reason: collision with root package name */
    public ActivityPluginBinding f45352d;

    /* renamed from: e, reason: collision with root package name */
    public String f45353e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f45354f = false;

    /* renamed from: g, reason: collision with root package name */
    public String f45355g;

    public final boolean a(Intent intent) {
        if (intent == null) {
            return false;
        }
        intent.toString();
        if ((intent.getFlags() & 1048576) == 1048576) {
            return false;
        }
        String action = intent.getAction();
        String dataString = ("android.intent.action.SEND".equals(action) || "android.intent.action.SEND_MULTIPLE".equals(action) || "android.intent.action.SENDTO".equals(action)) ? null : intent.getDataString();
        if (dataString == null) {
            return false;
        }
        if (this.f45353e == null) {
            this.f45353e = dataString;
        }
        this.f45355g = dataString;
        h hVar = this.f45351c;
        if (hVar != null) {
            this.f45354f = true;
            hVar.success(dataString);
        }
        return true;
    }

    @Override // Ph.a
    public final void onAttachedToActivity(ActivityPluginBinding activityPluginBinding) {
        this.f45352d = activityPluginBinding;
        activityPluginBinding.c(this);
        a(activityPluginBinding.getActivity().getIntent());
    }

    @Override // Oh.b
    public final void onAttachedToEngine(FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding) {
        MethodChannel methodChannel = new MethodChannel(flutterPlugin$FlutterPluginBinding.f47278c, "com.llfbandit.app_links/messages");
        this.f45349a = methodChannel;
        methodChannel.b(this);
        j jVar = new j(flutterPlugin$FlutterPluginBinding.f47278c, "com.llfbandit.app_links/events");
        this.f45350b = jVar;
        jVar.a(this);
    }

    @Override // Sh.i
    public final void onCancel(Object obj) {
        this.f45351c = null;
    }

    @Override // Ph.a
    public final void onDetachedFromActivity() {
        ActivityPluginBinding activityPluginBinding = this.f45352d;
        if (activityPluginBinding != null) {
            activityPluginBinding.f(this);
        }
        this.f45352d = null;
    }

    @Override // Ph.a
    public final void onDetachedFromActivityForConfigChanges() {
        onDetachedFromActivity();
    }

    @Override // Oh.b
    public final void onDetachedFromEngine(FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding) {
        this.f45349a.b(null);
        this.f45350b.a(null);
    }

    @Override // Sh.i
    public final void onListen(Object obj, g gVar) {
        String str;
        h hVar = (h) gVar;
        this.f45351c = hVar;
        if (this.f45354f || (str = this.f45353e) == null) {
            return;
        }
        this.f45354f = true;
        hVar.success(str);
    }

    @Override // io.flutter.plugin.common.d
    public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        if (methodCall.f47337a.equals("getLatestLink")) {
            ((io.flutter.plugin.common.a) result).success(this.f45355g);
        } else if (!methodCall.f47337a.equals("getInitialLink")) {
            ((io.flutter.plugin.common.a) result).notImplemented();
        } else {
            ((io.flutter.plugin.common.a) result).success(this.f45353e);
        }
    }

    @Override // Sh.q
    public final boolean onNewIntent(Intent intent) {
        return a(intent);
    }

    @Override // Ph.a
    public final void onReattachedToActivityForConfigChanges(ActivityPluginBinding activityPluginBinding) {
        this.f45352d = activityPluginBinding;
        activityPluginBinding.c(this);
    }
}
