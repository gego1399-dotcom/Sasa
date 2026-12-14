package Dh;

import Oh.b;
import android.content.Context;
import android.util.Log;
import com.google.android.gms.location.GeofencingClient;
import com.google.android.gms.location.LocationServices;
import io.flutter.embedding.engine.plugins.FlutterPlugin$FlutterPluginBinding;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.common.d;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"LDh/a;", "LOh/b;", "Lio/flutter/plugin/common/d;", "<init>", "()V", "geofence_notifications_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class a implements b, d {

    /* renamed from: a, reason: collision with root package name */
    public MethodChannel f3560a;

    /* renamed from: b, reason: collision with root package name */
    public Context f3561b;

    /* renamed from: c, reason: collision with root package name */
    public GeofencingClient f3562c;

    public a() {
        CollectionsKt.emptyList();
    }

    @Override // Oh.b
    public final void onAttachedToEngine(FlutterPlugin$FlutterPluginBinding binding) {
        Intrinsics.d(binding, "binding");
        Context context = binding.f47276a;
        Intrinsics.c(context, "getApplicationContext(...)");
        this.f3561b = context;
        MethodChannel methodChannel = new MethodChannel(binding.f47278c, "plugins.talabat.com/geofence_notifications");
        this.f3560a = methodChannel;
        methodChannel.b(this);
        Context context2 = this.f3561b;
        if (context2 == null) {
            Intrinsics.k("context");
            throw null;
        }
        GeofencingClient geofencingClient = LocationServices.getGeofencingClient(context2);
        Intrinsics.c(geofencingClient, "getGeofencingClient(...)");
        this.f3562c = geofencingClient;
    }

    @Override // Oh.b
    public final void onDetachedFromEngine(FlutterPlugin$FlutterPluginBinding binding) {
        Intrinsics.d(binding, "binding");
        MethodChannel methodChannel = this.f3560a;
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
        if (Intrinsics.areEqual(str, "preloadGeofences")) {
            ((io.flutter.plugin.common.a) result).success(null);
            return;
        }
        if (Intrinsics.areEqual(str, "scheduleLocationNotification")) {
            ((io.flutter.plugin.common.a) result).success(null);
        } else {
            Log.w("GeofencePlugin", "Method not implemented: " + str);
            ((io.flutter.plugin.common.a) result).notImplemented();
        }
    }
}
