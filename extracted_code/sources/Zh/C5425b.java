package zh;

import Gl.C;
import android.content.Context;
import io.flutter.embedding.engine.plugins.FlutterPlugin$FlutterPluginBinding;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.MethodChannel;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lzh/b;", "LOh/b;", "LPh/a;", "<init>", "()V", "share_plus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: zh.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5425b implements Oh.b, Ph.a {

    /* renamed from: a, reason: collision with root package name */
    public C f59192a;

    /* renamed from: b, reason: collision with root package name */
    public C5426c f59193b;

    /* renamed from: c, reason: collision with root package name */
    public MethodChannel f59194c;

    @Override // Ph.a
    public final void onAttachedToActivity(ActivityPluginBinding binding) {
        Intrinsics.d(binding, "binding");
        C5426c c5426c = this.f59193b;
        if (c5426c == null) {
            Intrinsics.k("manager");
            throw null;
        }
        binding.d(c5426c);
        C c2 = this.f59192a;
        if (c2 != null) {
            c2.f5825c = binding.getActivity();
        } else {
            Intrinsics.k("share");
            throw null;
        }
    }

    @Override // Oh.b
    public final void onAttachedToEngine(FlutterPlugin$FlutterPluginBinding binding) {
        Intrinsics.d(binding, "binding");
        this.f59194c = new MethodChannel(binding.f47278c, "dev.fluttercommunity.plus/share");
        Context context = binding.f47276a;
        Intrinsics.c(context, "getApplicationContext(...)");
        C5426c c5426c = new C5426c();
        c5426c.f59196b = new AtomicBoolean(true);
        this.f59193b = c5426c;
        C c2 = new C(context, c5426c);
        this.f59192a = c2;
        C5426c c5426c2 = this.f59193b;
        if (c5426c2 == null) {
            Intrinsics.k("manager");
            throw null;
        }
        C5424a c5424a = new C5424a(c2, c5426c2);
        MethodChannel methodChannel = this.f59194c;
        if (methodChannel != null) {
            methodChannel.b(c5424a);
        } else {
            Intrinsics.k("methodChannel");
            throw null;
        }
    }

    @Override // Ph.a
    public final void onDetachedFromActivity() {
        C c2 = this.f59192a;
        if (c2 != null) {
            c2.f5825c = null;
        } else {
            Intrinsics.k("share");
            throw null;
        }
    }

    @Override // Ph.a
    public final void onDetachedFromActivityForConfigChanges() {
        onDetachedFromActivity();
    }

    @Override // Oh.b
    public final void onDetachedFromEngine(FlutterPlugin$FlutterPluginBinding binding) {
        Intrinsics.d(binding, "binding");
        MethodChannel methodChannel = this.f59194c;
        if (methodChannel != null) {
            methodChannel.b(null);
        } else {
            Intrinsics.k("methodChannel");
            throw null;
        }
    }

    @Override // Ph.a
    public final void onReattachedToActivityForConfigChanges(ActivityPluginBinding binding) {
        Intrinsics.d(binding, "binding");
        onAttachedToActivity(binding);
    }
}
