package bh;

import Em.X;
import android.content.Context;
import eh.InterfaceC3213a;
import io.flutter.embedding.engine.plugins.FlutterPlugin$FlutterPluginBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lbh/g;", "LOh/b;", "<init>", "()V", "performance_flutter_kit_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class g implements Oh.b {

    /* renamed from: a, reason: collision with root package name */
    public X f23141a;

    @Override // Oh.b
    public final void onAttachedToEngine(FlutterPlugin$FlutterPluginBinding flutterPluginBinding) {
        Intrinsics.d(flutterPluginBinding, "flutterPluginBinding");
        e eVar = f.f23140j0;
        Sh.f fVar = flutterPluginBinding.f47278c;
        Intrinsics.c(fVar, "getBinaryMessenger(...)");
        Context context = flutterPluginBinding.f47276a;
        Intrinsics.c(context, "getApplicationContext(...)");
        e.a(eVar, fVar, new Eg.b(context, 3));
        X x10 = new X(context, new m(fVar));
        this.f23141a = x10;
        j.a(k.f23149k0, fVar, x10);
    }

    @Override // Oh.b
    public final void onDetachedFromEngine(FlutterPlugin$FlutterPluginBinding binding) {
        Intrinsics.d(binding, "binding");
        e eVar = f.f23140j0;
        Sh.f fVar = binding.f47278c;
        Intrinsics.c(fVar, "getBinaryMessenger(...)");
        e.a(eVar, fVar, null);
        j.a(k.f23149k0, fVar, null);
        X x10 = this.f23141a;
        if (x10 != null) {
            InterfaceC3213a interfaceC3213a = (InterfaceC3213a) x10.f4421e;
            if (interfaceC3213a != null) {
                interfaceC3213a.stop();
            }
            x10.f4421e = null;
        }
        this.f23141a = null;
    }
}
