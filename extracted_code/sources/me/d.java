package Me;

import Rd.A0;
import android.app.Activity;
import android.app.Application;
import com.google.android.recaptcha.internal.S3;
import dl.J;
import dl.W;
import fd.C3301c;
import io.flutter.embedding.engine.plugins.FlutterPlugin$FlutterPluginBinding;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"LMe/d;", "LOh/b;", "Lio/flutter/plugin/common/d;", "LPh/a;", "<init>", "()V", "recaptcha_enterprise_flutter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class d implements Oh.b, io.flutter.plugin.common.d, Ph.a {

    /* renamed from: a, reason: collision with root package name */
    public MethodChannel f10261a;

    /* renamed from: b, reason: collision with root package name */
    public S3 f10262b;

    /* renamed from: c, reason: collision with root package name */
    public Application f10263c;

    /* renamed from: d, reason: collision with root package name */
    public final il.d f10264d = J.b(A0.L(J.d(), W.f42970a));

    @Override // Ph.a
    public final void onAttachedToActivity(ActivityPluginBinding binding) {
        Intrinsics.d(binding, "binding");
        Activity activity = binding.getActivity();
        Intrinsics.c(activity, "getActivity(...)");
        this.f10263c = activity.getApplication();
    }

    @Override // Oh.b
    public final void onAttachedToEngine(FlutterPlugin$FlutterPluginBinding flutterPluginBinding) {
        Intrinsics.d(flutterPluginBinding, "flutterPluginBinding");
        MethodChannel methodChannel = new MethodChannel(flutterPluginBinding.f47278c, "recaptcha_enterprise");
        this.f10261a = methodChannel;
        methodChannel.b(this);
    }

    @Override // Ph.a
    public final void onDetachedFromActivity() {
    }

    @Override // Ph.a
    public final void onDetachedFromActivityForConfigChanges() {
    }

    @Override // Oh.b
    public final void onDetachedFromEngine(FlutterPlugin$FlutterPluginBinding binding) {
        Intrinsics.d(binding, "binding");
        MethodChannel methodChannel = this.f10261a;
        if (methodChannel != null) {
            methodChannel.b(null);
        } else {
            Intrinsics.k("channel");
            throw null;
        }
    }

    @Override // io.flutter.plugin.common.d
    public final void onMethodCall(MethodCall call, MethodChannel.Result result) {
        Intrinsics.d(call, "call");
        String str = call.f47337a;
        if (str != null) {
            int hashCode = str.hashCode();
            il.d dVar = this.f10264d;
            if (hashCode != -1319569547) {
                if (hashCode != -206751493) {
                    if (hashCode == 86995749 && str.equals("fetchClient")) {
                        Application application = this.f10263c;
                        if (application == null) {
                            ((io.flutter.plugin.common.a) result).error("FL_INIT_FAILED", "No application registered", null);
                            return;
                        }
                        String str2 = (String) call.a("siteKey");
                        if (str2 != null) {
                            J.x(dVar, null, null, new b(this, application, str2, (io.flutter.plugin.common.a) result, null), 3);
                            return;
                        }
                        return;
                    }
                } else if (str.equals("initClient")) {
                    Application application2 = this.f10263c;
                    if (application2 == null) {
                        ((io.flutter.plugin.common.a) result).error("FL_INIT_FAILED", "No application registered", null);
                        return;
                    }
                    String str3 = (String) call.a("siteKey");
                    Double d7 = (Double) call.a("timeout");
                    if (str3 != null) {
                        J.x(dVar, null, null, new c(d7, application2, str3, this, (io.flutter.plugin.common.a) result, null), 3);
                        return;
                    }
                    return;
                }
            } else if (str.equals("execute")) {
                if (this.f10262b == null) {
                    ((io.flutter.plugin.common.a) result).error("FL_EXECUTE_FAILED", "Initialize client first", null);
                    return;
                }
                if (this.f10263c == null) {
                    ((io.flutter.plugin.common.a) result).error("FL_INIT_FAILED", "No application registered", null);
                    return;
                }
                String str4 = (String) call.a("action");
                if (str4 == null) {
                    ((io.flutter.plugin.common.a) result).error("FL_EXECUTE_FAILED", "Missing action", null);
                    return;
                } else {
                    J.x(dVar, null, null, new a(this, (Double) call.a("timeout"), str4.equals("login") ? C3301c.f44660b : str4.equals("signup") ? C3301c.f44661c : Qb.a.h(str4), (io.flutter.plugin.common.a) result, null), 3);
                    return;
                }
            }
        }
        ((io.flutter.plugin.common.a) result).notImplemented();
    }

    @Override // Ph.a
    public final void onReattachedToActivityForConfigChanges(ActivityPluginBinding binding) {
        Intrinsics.d(binding, "binding");
    }
}
