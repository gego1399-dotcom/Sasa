package v5;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import com.baseflow.geolocator.GeolocatorLocationService;
import io.flutter.embedding.engine.plugins.FlutterPlugin$FlutterPluginBinding;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.MethodChannel;
import x5.j;
import y5.C5323a;

/* renamed from: v5.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C5024d implements Oh.b, Ph.a {

    /* renamed from: a, reason: collision with root package name */
    public final C5323a f56631a;

    /* renamed from: b, reason: collision with root package name */
    public final x5.e f56632b;

    /* renamed from: c, reason: collision with root package name */
    public final x5.f f56633c;

    /* renamed from: d, reason: collision with root package name */
    public GeolocatorLocationService f56634d;

    /* renamed from: e, reason: collision with root package name */
    public g f56635e;

    /* renamed from: f, reason: collision with root package name */
    public h f56636f;

    /* renamed from: g, reason: collision with root package name */
    public final ServiceConnectionC5023c f56637g = new ServiceConnectionC5023c(this);

    /* renamed from: h, reason: collision with root package name */
    public C5025e f56638h;

    /* renamed from: i, reason: collision with root package name */
    public ActivityPluginBinding f56639i;

    public C5024d() {
        C5323a c5323a;
        x5.e eVar;
        x5.f fVar;
        synchronized (C5323a.class) {
            try {
                if (C5323a.f58355d == null) {
                    C5323a.f58355d = new C5323a();
                }
                c5323a = C5323a.f58355d;
            } finally {
            }
        }
        this.f56631a = c5323a;
        synchronized (x5.e.class) {
            try {
                if (x5.e.f57413b == null) {
                    x5.e.f57413b = new x5.e();
                }
                eVar = x5.e.f57413b;
            } finally {
            }
        }
        this.f56632b = eVar;
        synchronized (x5.f.class) {
            try {
                if (x5.f.f57415b == null) {
                    x5.f.f57415b = new x5.f(0);
                }
                fVar = x5.f.f57415b;
            } finally {
            }
        }
        this.f56633c = fVar;
    }

    @Override // Ph.a
    public final void onAttachedToActivity(ActivityPluginBinding activityPluginBinding) {
        this.f56639i = activityPluginBinding;
        if (activityPluginBinding != null) {
            activityPluginBinding.d(this.f56632b);
            this.f56639i.a(this.f56631a);
        }
        g gVar = this.f56635e;
        if (gVar != null) {
            gVar.f56653f = activityPluginBinding.getActivity();
        }
        h hVar = this.f56636f;
        if (hVar != null) {
            Activity activity = activityPluginBinding.getActivity();
            if (activity == null && hVar.f56661g != null && hVar.f56656b != null) {
                hVar.b();
            }
            hVar.f56658d = activity;
        }
        GeolocatorLocationService geolocatorLocationService = this.f56634d;
        if (geolocatorLocationService != null) {
            geolocatorLocationService.f24294e = this.f56639i.getActivity();
        }
    }

    @Override // Oh.b
    public final void onAttachedToEngine(FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding) {
        j jVar;
        x5.f fVar = this.f56633c;
        C5323a c5323a = this.f56631a;
        x5.e eVar = this.f56632b;
        g gVar = new g(c5323a, eVar, fVar);
        this.f56635e = gVar;
        Context context = flutterPlugin$FlutterPluginBinding.f47276a;
        Sh.f fVar2 = flutterPlugin$FlutterPluginBinding.f47278c;
        if (gVar.f56654g != null) {
            Log.w("MethodCallHandlerImpl", "Setting a method call handler before the last was disposed.");
            MethodChannel methodChannel = gVar.f56654g;
            if (methodChannel != null) {
                methodChannel.b(null);
                gVar.f56654g = null;
            }
        }
        MethodChannel methodChannel2 = new MethodChannel(fVar2, "flutter.baseflow.com/geolocator_android");
        gVar.f56654g = methodChannel2;
        methodChannel2.b(gVar);
        gVar.f56652e = context;
        h hVar = new h(c5323a, eVar);
        this.f56636f = hVar;
        if (hVar.f56656b != null) {
            Log.w("FlutterGeolocator", "Setting a event call handler before the last was disposed.");
            hVar.b();
        }
        Sh.j jVar2 = new Sh.j(fVar2, "flutter.baseflow.com/geolocator_updates_android");
        hVar.f56656b = jVar2;
        jVar2.a(hVar);
        hVar.f56657c = context;
        C5025e c5025e = new C5025e();
        this.f56638h = c5025e;
        c5025e.f56641b = context;
        if (c5025e.f56640a != null) {
            Log.w("LocationServiceHandler", "Setting a event call handler before the last was disposed.");
            if (c5025e.f56640a != null) {
                Context context2 = c5025e.f56641b;
                if (context2 != null && (jVar = c5025e.f56642c) != null) {
                    context2.unregisterReceiver(jVar);
                }
                c5025e.f56640a.a(null);
                c5025e.f56640a = null;
            }
        }
        Sh.j jVar3 = new Sh.j(fVar2, "flutter.baseflow.com/geolocator_service_updates_android");
        c5025e.f56640a = jVar3;
        jVar3.a(c5025e);
        c5025e.f56641b = context;
        context.bindService(new Intent(context, (Class<?>) GeolocatorLocationService.class), this.f56637g, 1);
    }

    @Override // Ph.a
    public final void onDetachedFromActivity() {
        ActivityPluginBinding activityPluginBinding = this.f56639i;
        if (activityPluginBinding != null) {
            activityPluginBinding.b(this.f56632b);
            this.f56639i.e(this.f56631a);
        }
        g gVar = this.f56635e;
        if (gVar != null) {
            gVar.f56653f = null;
        }
        h hVar = this.f56636f;
        if (hVar != null) {
            if (hVar.f56661g != null && hVar.f56656b != null) {
                hVar.b();
            }
            hVar.f56658d = null;
        }
        GeolocatorLocationService geolocatorLocationService = this.f56634d;
        if (geolocatorLocationService != null) {
            geolocatorLocationService.f24294e = null;
        }
        if (this.f56639i != null) {
            this.f56639i = null;
        }
    }

    @Override // Ph.a
    public final void onDetachedFromActivityForConfigChanges() {
        onDetachedFromActivity();
    }

    @Override // Oh.b
    public final void onDetachedFromEngine(FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding) {
        Context context = flutterPlugin$FlutterPluginBinding.f47276a;
        if (this.f56634d != null) {
            r0.f24292c--;
        }
        context.unbindService(this.f56637g);
        g gVar = this.f56635e;
        if (gVar != null) {
            MethodChannel methodChannel = gVar.f56654g;
            if (methodChannel != null) {
                methodChannel.b(null);
                gVar.f56654g = null;
            }
            this.f56635e.f56653f = null;
            this.f56635e = null;
        }
        h hVar = this.f56636f;
        if (hVar != null) {
            hVar.b();
            this.f56636f.f56659e = null;
            this.f56636f = null;
        }
        C5025e c5025e = this.f56638h;
        if (c5025e != null) {
            c5025e.f56641b = null;
            if (c5025e.f56640a != null) {
                c5025e.f56640a.a(null);
                c5025e.f56640a = null;
            }
            this.f56638h = null;
        }
        GeolocatorLocationService geolocatorLocationService = this.f56634d;
        if (geolocatorLocationService != null) {
            geolocatorLocationService.f24294e = null;
        }
    }

    @Override // Ph.a
    public final void onReattachedToActivityForConfigChanges(ActivityPluginBinding activityPluginBinding) {
        onAttachedToActivity(activityPluginBinding);
    }
}
