package o5;

import B5.M;
import Oh.b;
import Sh.p;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import io.flutter.embedding.engine.plugins.FlutterPlugin$FlutterPluginBinding;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.common.d;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import v.i;
import v.j;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lo5/a;", "LOh/b;", "Lio/flutter/plugin/common/d;", "LPh/a;", "LSh/p;", "<init>", "()V", "sign_in_with_apple_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: o5.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4489a implements b, d, Ph.a, p {

    /* renamed from: c, reason: collision with root package name */
    public static io.flutter.plugin.common.a f53400c;

    /* renamed from: d, reason: collision with root package name */
    public static M f53401d;

    /* renamed from: a, reason: collision with root package name */
    public MethodChannel f53402a;

    /* renamed from: b, reason: collision with root package name */
    public ActivityPluginBinding f53403b;

    @Override // Sh.p
    public final boolean onActivityResult(int i10, int i11, Intent intent) {
        io.flutter.plugin.common.a aVar;
        if (i10 != 1001 || (aVar = f53400c) == null) {
            return false;
        }
        aVar.error("authorization-error/canceled", "The user closed the Custom Tab", null);
        f53400c = null;
        f53401d = null;
        return false;
    }

    @Override // Ph.a
    public final void onAttachedToActivity(ActivityPluginBinding binding) {
        Intrinsics.d(binding, "binding");
        this.f53403b = binding;
        binding.d(this);
    }

    @Override // Oh.b
    public final void onAttachedToEngine(FlutterPlugin$FlutterPluginBinding flutterPluginBinding) {
        Intrinsics.d(flutterPluginBinding, "flutterPluginBinding");
        MethodChannel methodChannel = new MethodChannel(flutterPluginBinding.f47278c, "com.aboutyou.dart_packages.sign_in_with_apple");
        this.f53402a = methodChannel;
        methodChannel.b(this);
    }

    @Override // Ph.a
    public final void onDetachedFromActivity() {
        ActivityPluginBinding activityPluginBinding = this.f53403b;
        if (activityPluginBinding != null) {
            activityPluginBinding.b(this);
        }
        this.f53403b = null;
    }

    @Override // Ph.a
    public final void onDetachedFromActivityForConfigChanges() {
        onDetachedFromActivity();
    }

    @Override // Oh.b
    public final void onDetachedFromEngine(FlutterPlugin$FlutterPluginBinding binding) {
        Intrinsics.d(binding, "binding");
        MethodChannel methodChannel = this.f53402a;
        if (methodChannel != null) {
            methodChannel.b(null);
        }
        this.f53402a = null;
    }

    @Override // io.flutter.plugin.common.d
    public final void onMethodCall(MethodCall call, MethodChannel.Result result) {
        Intrinsics.d(call, "call");
        Object obj = call.f47338b;
        String str = call.f47337a;
        if (Intrinsics.areEqual(str, "isAvailable")) {
            ((io.flutter.plugin.common.a) result).success(Boolean.TRUE);
            return;
        }
        if (!Intrinsics.areEqual(str, "performAuthorizationRequest")) {
            ((io.flutter.plugin.common.a) result).notImplemented();
            return;
        }
        ActivityPluginBinding activityPluginBinding = this.f53403b;
        Activity activity = activityPluginBinding != null ? activityPluginBinding.getActivity() : null;
        if (activity == null) {
            ((io.flutter.plugin.common.a) result).error("MISSING_ACTIVITY", "Plugin is not attached to an activity", obj);
            return;
        }
        String str2 = (String) call.a("url");
        if (str2 == null) {
            ((io.flutter.plugin.common.a) result).error("MISSING_ARG", "Missing 'url' argument", obj);
            return;
        }
        io.flutter.plugin.common.a aVar = f53400c;
        if (aVar != null) {
            aVar.error("NEW_REQUEST", "A new request came in while this was still pending. The previous request (this one) was then cancelled.", null);
        }
        M m = f53401d;
        if (m != null) {
            Intrinsics.checkNotNull(m);
            m.invoke();
        }
        f53400c = (io.flutter.plugin.common.a) result;
        f53401d = new M(activity, 3);
        j a2 = new i().a();
        Intent intent = a2.f56537a;
        intent.setData(Uri.parse(str2));
        activity.startActivityForResult(intent, 1001, a2.f56538b);
    }

    @Override // Ph.a
    public final void onReattachedToActivityForConfigChanges(ActivityPluginBinding binding) {
        Intrinsics.d(binding, "binding");
        onAttachedToActivity(binding);
    }
}
