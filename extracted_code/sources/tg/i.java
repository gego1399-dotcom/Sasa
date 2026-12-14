package tg;

import Sh.j;
import android.app.Activity;
import android.app.Application;
import androidx.lifecycle.r;
import io.flutter.embedding.engine.plugins.FlutterPlugin$FlutterPluginBinding;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.MethodChannel;
import ji.n;

/* loaded from: classes.dex */
public class i implements io.flutter.plugin.common.d, Oh.b, Ph.a {

    /* renamed from: i, reason: collision with root package name */
    public static String f55214i = null;

    /* renamed from: j, reason: collision with root package name */
    public static boolean f55215j = false;

    /* renamed from: k, reason: collision with root package name */
    public static boolean f55216k = false;

    /* renamed from: l, reason: collision with root package name */
    public static int f55217l;
    public static boolean m;

    /* renamed from: a, reason: collision with root package name */
    public ActivityPluginBinding f55218a;

    /* renamed from: b, reason: collision with root package name */
    public C4885c f55219b;

    /* renamed from: c, reason: collision with root package name */
    public Application f55220c;

    /* renamed from: d, reason: collision with root package name */
    public FlutterPlugin$FlutterPluginBinding f55221d;

    /* renamed from: e, reason: collision with root package name */
    public r f55222e;

    /* renamed from: f, reason: collision with root package name */
    public d f55223f;

    /* renamed from: g, reason: collision with root package name */
    public Activity f55224g;

    /* renamed from: h, reason: collision with root package name */
    public MethodChannel f55225h;

    @Override // Ph.a
    public final void onAttachedToActivity(ActivityPluginBinding activityPluginBinding) {
        this.f55218a = activityPluginBinding;
        FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding = this.f55221d;
        Sh.f fVar = flutterPlugin$FlutterPluginBinding.f47278c;
        Application application = (Application) flutterPlugin$FlutterPluginBinding.f47276a;
        Activity activity = activityPluginBinding.getActivity();
        ActivityPluginBinding activityPluginBinding2 = this.f55218a;
        this.f55224g = activity;
        this.f55220c = application;
        this.f55219b = new C4885c(activity);
        MethodChannel methodChannel = new MethodChannel(fVar, "miguelruivo.flutter.plugins.filepicker");
        this.f55225h = methodChannel;
        methodChannel.b(this);
        new j(fVar, "miguelruivo.flutter.plugins.filepickerevent").a(new n(1, this));
        this.f55223f = new d(activity);
        activityPluginBinding2.d(this.f55219b);
        r lifecycle = activityPluginBinding2.getLifecycle().getLifecycle();
        this.f55222e = lifecycle;
        lifecycle.a(this.f55223f);
    }

    @Override // Oh.b
    public final void onAttachedToEngine(FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding) {
        this.f55221d = flutterPlugin$FlutterPluginBinding;
    }

    @Override // Ph.a
    public final void onDetachedFromActivity() {
        this.f55218a.b(this.f55219b);
        this.f55218a = null;
        d dVar = this.f55223f;
        if (dVar != null) {
            this.f55222e.c(dVar);
            this.f55220c.unregisterActivityLifecycleCallbacks(this.f55223f);
        }
        this.f55222e = null;
        this.f55219b.f55202i = null;
        this.f55219b = null;
        this.f55225h.b(null);
        this.f55225h = null;
        this.f55220c = null;
    }

    @Override // Ph.a
    public final void onDetachedFromActivityForConfigChanges() {
        onDetachedFromActivity();
    }

    @Override // Oh.b
    public final void onDetachedFromEngine(FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding) {
        this.f55221d = null;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x027a  */
    @Override // io.flutter.plugin.common.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMethodCall(io.flutter.plugin.common.MethodCall r33, io.flutter.plugin.common.MethodChannel.Result r34) {
        /*
            Method dump skipped, instructions count: 904
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: tg.i.onMethodCall(io.flutter.plugin.common.MethodCall, io.flutter.plugin.common.MethodChannel$Result):void");
    }

    @Override // Ph.a
    public final void onReattachedToActivityForConfigChanges(ActivityPluginBinding activityPluginBinding) {
        onAttachedToActivity(activityPluginBinding);
    }
}
