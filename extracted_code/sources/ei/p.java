package ei;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import com.oppwa.mobile.connect.checkout.uicomponent.UiComponentContainer;
import io.flutter.embedding.engine.plugins.FlutterPlugin$FlutterPluginBinding;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes.dex */
public class p implements Oh.b, Ph.a, h {

    /* renamed from: a, reason: collision with root package name */
    public FlutterPlugin$FlutterPluginBinding f44167a;

    /* renamed from: b, reason: collision with root package name */
    public Ud.c f44168b;

    public final b a() {
        b bVar;
        Eg.b bVar2;
        Set<String> stringSet;
        Ud.c cVar = this.f44168b;
        n nVar = (cVar == null || ((Activity) cVar.f16224c) == null) ? null : (n) cVar.f16225d;
        if (nVar == null) {
            throw new d("no_activity", "image_picker plugin requires a foreground activity.");
        }
        Eg.b bVar3 = nVar.f44156d;
        bVar3.getClass();
        HashMap hashMap = new HashMap();
        boolean z5 = false;
        SharedPreferences sharedPreferences = bVar3.f4282a.getSharedPreferences("flutter_image_picker_shared_preference", 0);
        boolean z6 = true;
        if (sharedPreferences.contains("flutter_image_picker_image_path") && (stringSet = sharedPreferences.getStringSet("flutter_image_picker_image_path", null)) != null) {
            hashMap.put("pathList", new ArrayList(stringSet));
            z5 = true;
        }
        if (sharedPreferences.contains("flutter_image_picker_error_code")) {
            hashMap.put(UiComponentContainer.RESULT_ERROR, new C3217a(sharedPreferences.getString("flutter_image_picker_error_code", ""), sharedPreferences.getString("flutter_image_picker_error_message", null)));
        } else {
            z6 = z5;
        }
        if (z6) {
            if (sharedPreferences.contains("flutter_image_picker_type")) {
                hashMap.put("type", sharedPreferences.getString("flutter_image_picker_type", "").equals("video") ? c.f44128d : c.f44127c);
            }
            bVar = null;
            bVar2 = bVar3;
            if (sharedPreferences.contains("flutter_image_picker_max_width")) {
                hashMap.put("maxWidth", Double.valueOf(Double.longBitsToDouble(sharedPreferences.getLong("flutter_image_picker_max_width", 0L))));
            }
            if (sharedPreferences.contains("flutter_image_picker_max_height")) {
                hashMap.put("maxHeight", Double.valueOf(Double.longBitsToDouble(sharedPreferences.getLong("flutter_image_picker_max_height", 0L))));
            }
            hashMap.put("imageQuality", Integer.valueOf(sharedPreferences.getInt("flutter_image_picker_image_quality", 100)));
        } else {
            bVar = null;
            bVar2 = bVar3;
        }
        if (hashMap.isEmpty()) {
            return bVar;
        }
        c cVar2 = (c) hashMap.get("type");
        ArrayList arrayList = (ArrayList) hashMap.get("pathList");
        if (cVar2 == null || arrayList == null) {
            bVar2.e();
            return bVar;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            Double d7 = (Double) hashMap.get("maxWidth");
            Double d8 = (Double) hashMap.get("maxHeight");
            Integer num = (Integer) hashMap.get("imageQuality");
            arrayList2.add(nVar.f44155c.h(str, d7, d8, num == null ? 100 : num.intValue()));
        }
        bVar2.e();
        return new b(cVar2, (C3217a) hashMap.get(UiComponentContainer.RESULT_ERROR), arrayList2);
    }

    @Override // Ph.a
    public final void onAttachedToActivity(ActivityPluginBinding activityPluginBinding) {
        FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding = this.f44167a;
        Sh.f fVar = flutterPlugin$FlutterPluginBinding.f47278c;
        Application application = (Application) flutterPlugin$FlutterPluginBinding.f47276a;
        Activity activity = activityPluginBinding.getActivity();
        Ud.c cVar = new Ud.c();
        cVar.f16223b = application;
        cVar.f16224c = activity;
        cVar.f16227f = activityPluginBinding;
        cVar.f16228g = fVar;
        Eg.b bVar = new Eg.b((Context) activity, (short) 0);
        new x5.f(11);
        Eg.b bVar2 = new Eg.b();
        bVar2.f4282a = activity;
        cVar.f16225d = new n(activity, bVar2, bVar);
        h.f44140x0.getClass();
        g.a(fVar, this);
        cVar.f16226e = new o(this, activity);
        activityPluginBinding.d((n) cVar.f16225d);
        activityPluginBinding.a((n) cVar.f16225d);
        androidx.lifecycle.r lifecycle = activityPluginBinding.getLifecycle().getLifecycle();
        cVar.f16229h = lifecycle;
        lifecycle.a((o) cVar.f16226e);
        this.f44168b = cVar;
    }

    @Override // Oh.b
    public final void onAttachedToEngine(FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding) {
        this.f44167a = flutterPlugin$FlutterPluginBinding;
    }

    @Override // Ph.a
    public final void onDetachedFromActivity() {
        Ud.c cVar = this.f44168b;
        if (cVar != null) {
            ActivityPluginBinding activityPluginBinding = (ActivityPluginBinding) cVar.f16227f;
            if (activityPluginBinding != null) {
                activityPluginBinding.b((n) cVar.f16225d);
                ((ActivityPluginBinding) cVar.f16227f).e((n) cVar.f16225d);
                cVar.f16227f = null;
            }
            androidx.lifecycle.r rVar = (androidx.lifecycle.r) cVar.f16229h;
            if (rVar != null) {
                rVar.c((o) cVar.f16226e);
                cVar.f16229h = null;
            }
            Sh.f fVar = (Sh.f) cVar.f16228g;
            h.f44140x0.getClass();
            g.a(fVar, null);
            Application application = (Application) cVar.f16223b;
            if (application != null) {
                application.unregisterActivityLifecycleCallbacks((o) cVar.f16226e);
                cVar.f16223b = null;
            }
            cVar.f16224c = null;
            cVar.f16226e = null;
            cVar.f16225d = null;
            this.f44168b = null;
        }
    }

    @Override // Ph.a
    public final void onDetachedFromActivityForConfigChanges() {
        onDetachedFromActivity();
    }

    @Override // Oh.b
    public final void onDetachedFromEngine(FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding) {
        this.f44167a = null;
    }

    @Override // Ph.a
    public final void onReattachedToActivityForConfigChanges(ActivityPluginBinding activityPluginBinding) {
        onAttachedToActivity(activityPluginBinding);
    }
}
