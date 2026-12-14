package mh;

import Oh.b;
import android.content.Context;
import io.flutter.embedding.engine.plugins.FlutterPlugin$FlutterPluginBinding;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.common.d;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lmh/a;", "LOh/b;", "Lio/flutter/plugin/common/d;", "<init>", "()V", "zaincash_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: mh.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4257a implements b, d {

    /* renamed from: a, reason: collision with root package name */
    public MethodChannel f51912a;

    /* renamed from: b, reason: collision with root package name */
    public Context f51913b;

    @Override // Oh.b
    public final void onAttachedToEngine(FlutterPlugin$FlutterPluginBinding flutterPluginBinding) {
        Intrinsics.d(flutterPluginBinding, "flutterPluginBinding");
        Context context = flutterPluginBinding.f47276a;
        Intrinsics.c(context, "getApplicationContext(...)");
        this.f51913b = context;
        MethodChannel methodChannel = new MethodChannel(flutterPluginBinding.f47278c, "zaincash");
        this.f51912a = methodChannel;
        methodChannel.b(this);
    }

    @Override // Oh.b
    public final void onDetachedFromEngine(FlutterPlugin$FlutterPluginBinding binding) {
        Intrinsics.d(binding, "binding");
        MethodChannel methodChannel = this.f51912a;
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
        if (!Intrinsics.areEqual(call.f47337a, "isUserHaveZainCash")) {
            ((io.flutter.plugin.common.a) result).notImplemented();
            return;
        }
        Context context = this.f51913b;
        if (context == null) {
            Intrinsics.k("context");
            throw null;
        }
        boolean z5 = false;
        try {
            context.getPackageManager().getPackageInfo("mobi.foo.zaincash", 0);
            z5 = true;
        } catch (Exception unused) {
        }
        ((io.flutter.plugin.common.a) result).success(Boolean.valueOf(z5));
    }
}
