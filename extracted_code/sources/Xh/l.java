package Xh;

import A.B;
import Rh.C;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import com.google.android.gms.tasks.Task;
import com.google.firebase.FirebaseApp;
import com.google.firebase.analytics.FirebaseAnalytics;
import io.flutter.embedding.engine.plugins.FlutterPlugin$FlutterPluginBinding;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugins.firebase.core.FlutterFirebasePlugin;
import io.flutter.plugins.firebase.core.FlutterFirebasePluginRegistry;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import tc.C4874j;
import tc.C4881q;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"LXh/l;", "Lio/flutter/plugins/firebase/core/FlutterFirebasePlugin;", "LOh/b;", "LXh/f;", "<init>", "()V", "firebase_analytics_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class l implements FlutterFirebasePlugin, Oh.b, f {

    /* renamed from: a, reason: collision with root package name */
    public FirebaseAnalytics f18383a;

    /* renamed from: b, reason: collision with root package name */
    public MethodChannel f18384b;

    /* renamed from: c, reason: collision with root package name */
    public Sh.f f18385c;

    public static Bundle a(Map map) {
        if (map == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (value instanceof String) {
                bundle.putString(str, (String) value);
            } else if (value instanceof Integer) {
                bundle.putLong(str, ((Number) value).intValue());
            } else if (value instanceof Long) {
                bundle.putLong(str, ((Number) value).longValue());
            } else if (value instanceof Double) {
                bundle.putDouble(str, ((Number) value).doubleValue());
            } else if (value instanceof Boolean) {
                bundle.putBoolean(str, ((Boolean) value).booleanValue());
            } else if (value == null) {
                bundle.putString(str, null);
            } else if (value instanceof Iterable) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : (Iterable) value) {
                    if (obj instanceof Map) {
                        Bundle a2 = a((Map) obj);
                        if (a2 != null) {
                            arrayList.add(a2);
                        }
                    } else if (obj != null) {
                        throw new IllegalArgumentException(B.B("Unsupported value type: ", obj.getClass().getCanonicalName(), " in list at key ", str));
                    }
                }
                bundle.putParcelableArray(str, (Parcelable[]) arrayList.toArray(new Parcelable[0]));
            } else {
                if (!(value instanceof Map)) {
                    throw new IllegalArgumentException(C.p("Unsupported value type: ", value.getClass().getCanonicalName()));
                }
                bundle.putParcelable(str, a((Map) value));
            }
        }
        return bundle;
    }

    public static void b(Function1 function1, Task task) {
        String str;
        if (task.m()) {
            Result.Companion companion = Result.INSTANCE;
            function1.invoke(Result.m65boximpl(Result.m66constructorimpl(task.j())));
            return;
        }
        Exception i10 = task.i();
        if (i10 == null || (str = i10.getMessage()) == null) {
            str = "An unknown error occurred";
        }
        Result.Companion companion2 = Result.INSTANCE;
        function1.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new g("firebase_analytics", str)))));
    }

    public static void c(Function1 function1, Task task) {
        String str;
        if (task.m()) {
            Result.Companion companion = Result.INSTANCE;
            function1.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
            return;
        }
        Exception i10 = task.i();
        if (i10 == null || (str = i10.getMessage()) == null) {
            str = "An unknown error occurred";
        }
        Result.Companion companion2 = Result.INSTANCE;
        function1.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new g("firebase_analytics", str)))));
    }

    @Override // io.flutter.plugins.firebase.core.FlutterFirebasePlugin
    public final Task didReinitializeFirebaseCore() {
        C4874j c4874j = new C4874j();
        FlutterFirebasePlugin.cachedThreadPool.execute(new k(0, c4874j));
        C4881q c4881q = c4874j.f55147a;
        Intrinsics.c(c4881q, "getTask(...)");
        return c4881q;
    }

    @Override // io.flutter.plugins.firebase.core.FlutterFirebasePlugin
    public final Task getPluginConstantsForFirebaseApp(FirebaseApp firebaseApp) {
        C4874j c4874j = new C4874j();
        FlutterFirebasePlugin.cachedThreadPool.execute(new h(0, c4874j));
        C4881q c4881q = c4874j.f55147a;
        Intrinsics.c(c4881q, "getTask(...)");
        return c4881q;
    }

    @Override // Oh.b
    public final void onAttachedToEngine(FlutterPlugin$FlutterPluginBinding binding) {
        Intrinsics.d(binding, "binding");
        Sh.f fVar = binding.f47278c;
        Intrinsics.c(fVar, "getBinaryMessenger(...)");
        Context context = binding.f47276a;
        Intrinsics.c(context, "getApplicationContext(...)");
        FirebaseAnalytics firebaseAnalytics = FirebaseAnalytics.getInstance(context);
        Intrinsics.c(firebaseAnalytics, "getInstance(...)");
        this.f18383a = firebaseAnalytics;
        this.f18384b = new MethodChannel(fVar, "plugins.flutter.io/firebase_analytics");
        e.b(f.f18369g0, fVar, this);
        FlutterFirebasePluginRegistry.registerPlugin("plugins.flutter.io/firebase_analytics", this);
        this.f18385c = fVar;
    }

    @Override // Oh.b
    public final void onDetachedFromEngine(FlutterPlugin$FlutterPluginBinding binding) {
        Intrinsics.d(binding, "binding");
        MethodChannel methodChannel = this.f18384b;
        if (methodChannel != null) {
            methodChannel.b(null);
        }
        Sh.f fVar = this.f18385c;
        if (fVar == null) {
            throw new IllegalStateException("Required value was null.");
        }
        Intrinsics.checkNotNull(fVar);
        e.b(f.f18369g0, fVar, null);
        this.f18384b = null;
        this.f18385c = null;
    }
}
