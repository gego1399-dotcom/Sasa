package hh;

import android.content.Context;
import dl.J;
import dl.W;
import il.o;
import io.flutter.embedding.engine.plugins.FlutterPlugin$FlutterPluginBinding;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.sentry.hints.j;
import kl.C4061e;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lhh/d;", "LOh/b;", "Lio/flutter/plugin/common/d;", "<init>", "()V", "shield_service_plugin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: hh.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3600d implements Oh.b, io.flutter.plugin.common.d {

    /* renamed from: a, reason: collision with root package name */
    public final il.d f46380a;

    /* renamed from: b, reason: collision with root package name */
    public Context f46381b;

    /* renamed from: c, reason: collision with root package name */
    public MethodChannel f46382c;

    /* renamed from: d, reason: collision with root package name */
    public final j f46383d;

    public C3600d() {
        C4061e c4061e = W.f42970a;
        this.f46380a = J.b(o.f47249a);
        this.f46383d = new j(14);
    }

    @Override // Oh.b
    public final void onAttachedToEngine(FlutterPlugin$FlutterPluginBinding binding) {
        Intrinsics.d(binding, "binding");
        this.f46382c = new MethodChannel(binding.f47278c, "com.talabat.flutter/shield_service");
        Context context = binding.f47276a;
        Intrinsics.c(context, "getApplicationContext(...)");
        this.f46381b = context;
        MethodChannel methodChannel = this.f46382c;
        if (methodChannel != null) {
            methodChannel.b(this);
        } else {
            Intrinsics.k("channel");
            throw null;
        }
    }

    @Override // Oh.b
    public final void onDetachedFromEngine(FlutterPlugin$FlutterPluginBinding binding) {
        Intrinsics.d(binding, "binding");
        MethodChannel methodChannel = this.f46382c;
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
            il.d dVar = this.f46380a;
            if (hashCode != 719686015) {
                if (hashCode != 908759025) {
                    if (hashCode == 1884842272 && str.equals("playIntegrityVerdict")) {
                        J.x(dVar, null, null, new C3599c(this, (io.flutter.plugin.common.a) result, null), 3);
                        return;
                    }
                } else if (str.equals("packageName")) {
                    Context context = this.f46381b;
                    if (context == null) {
                        Intrinsics.k("applicationContext");
                        throw null;
                    }
                    this.f46383d.getClass();
                    String packageName = context.getPackageName();
                    if (packageName == null) {
                        packageName = "";
                    }
                    ((io.flutter.plugin.common.a) result).success(packageName);
                    return;
                }
            } else if (str.equals("installationPath")) {
                J.x(dVar, null, null, new C3597a(this, (io.flutter.plugin.common.a) result, null), 3);
                return;
            }
        }
        ((io.flutter.plugin.common.a) result).notImplemented();
    }
}
