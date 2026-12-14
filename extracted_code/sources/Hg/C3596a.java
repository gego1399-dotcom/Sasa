package hg;

import Oh.b;
import Sh.f;
import android.content.Context;
import ig.C3764b;
import ig.C3765c;
import io.flutter.embedding.engine.plugins.FlutterPlugin$FlutterPluginBinding;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.MethodChannel;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import jg.C3944a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lhg/a;", "LOh/b;", "LPh/a;", "<init>", "()V", "record_android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: hg.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3596a implements b, Ph.a {

    /* renamed from: a, reason: collision with root package name */
    public MethodChannel f46367a;

    /* renamed from: b, reason: collision with root package name */
    public C3764b f46368b;

    /* renamed from: c, reason: collision with root package name */
    public C3944a f46369c;

    /* renamed from: d, reason: collision with root package name */
    public ActivityPluginBinding f46370d;

    @Override // Ph.a
    public final void onAttachedToActivity(ActivityPluginBinding binding) {
        Intrinsics.d(binding, "binding");
        this.f46370d = binding;
        C3944a c3944a = this.f46369c;
        if (c3944a != null) {
            c3944a.f50068b = binding.getActivity();
            ActivityPluginBinding activityPluginBinding = this.f46370d;
            if (activityPluginBinding != null) {
                activityPluginBinding.a(c3944a);
            }
        }
    }

    @Override // Oh.b
    public final void onAttachedToEngine(FlutterPlugin$FlutterPluginBinding binding) {
        Intrinsics.d(binding, "binding");
        C3944a c3944a = new C3944a();
        this.f46369c = c3944a;
        Intrinsics.checkNotNull(c3944a);
        f fVar = binding.f47278c;
        Intrinsics.c(fVar, "getBinaryMessenger(...)");
        Context context = binding.f47276a;
        Intrinsics.c(context, "getApplicationContext(...)");
        this.f46368b = new C3764b(c3944a, fVar, context);
        MethodChannel methodChannel = new MethodChannel(fVar, "com.llfbandit.record/messages");
        this.f46367a = methodChannel;
        methodChannel.b(this.f46368b);
    }

    @Override // Ph.a
    public final void onDetachedFromActivity() {
        C3944a c3944a = this.f46369c;
        if (c3944a != null) {
            c3944a.f50068b = null;
            ActivityPluginBinding activityPluginBinding = this.f46370d;
            if (activityPluginBinding != null) {
                activityPluginBinding.e(c3944a);
            }
        }
        this.f46370d = null;
    }

    @Override // Ph.a
    public final void onDetachedFromActivityForConfigChanges() {
        onDetachedFromActivity();
    }

    @Override // Oh.b
    public final void onDetachedFromEngine(FlutterPlugin$FlutterPluginBinding binding) {
        Intrinsics.d(binding, "binding");
        MethodChannel methodChannel = this.f46367a;
        if (methodChannel != null) {
            methodChannel.b(null);
        }
        this.f46367a = null;
        C3764b c3764b = this.f46368b;
        if (c3764b != null) {
            ConcurrentHashMap concurrentHashMap = c3764b.f47171d;
            for (Object obj : concurrentHashMap.entrySet()) {
                Intrinsics.c(obj, "next(...)");
                Map.Entry entry = (Map.Entry) obj;
                Object value = entry.getValue();
                Intrinsics.c(value, "<get-value>(...)");
                Object key = entry.getKey();
                Intrinsics.c(key, "<get-key>(...)");
                ((C3765c) value).c();
                concurrentHashMap.remove((String) key);
            }
            concurrentHashMap.clear();
        }
        this.f46368b = null;
    }

    @Override // Ph.a
    public final void onReattachedToActivityForConfigChanges(ActivityPluginBinding binding) {
        Intrinsics.d(binding, "binding");
        onDetachedFromActivity();
        onAttachedToActivity(binding);
    }
}
