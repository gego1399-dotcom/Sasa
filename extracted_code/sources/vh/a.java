package Vh;

import Ae.d;
import Oh.b;
import Sh.p;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Build;
import com.oppwa.mobile.connect.checkout.uicomponent.UiComponentContainer;
import io.flutter.embedding.engine.plugins.FlutterPlugin$FlutterPluginBinding;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.MethodChannel;
import java.util.HashMap;

/* loaded from: classes.dex */
public class a implements b, Ph.a, p {

    /* renamed from: a, reason: collision with root package name */
    public final PackageManager f17046a;

    /* renamed from: b, reason: collision with root package name */
    public ActivityPluginBinding f17047b;

    /* renamed from: c, reason: collision with root package name */
    public HashMap f17048c;

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f17049d = new HashMap();

    public a(d dVar) {
        this.f17046a = (PackageManager) dVar.f803a;
        dVar.f804b = this;
    }

    public final void a(String str, String str2, boolean z5, io.flutter.plugin.common.a aVar) {
        if (this.f17047b == null) {
            aVar.error(UiComponentContainer.RESULT_ERROR, "Plugin not bound to an Activity", null);
            return;
        }
        HashMap hashMap = this.f17048c;
        if (hashMap == null) {
            aVar.error(UiComponentContainer.RESULT_ERROR, "Can not process text actions before calling queryTextActions", null);
            return;
        }
        ResolveInfo resolveInfo = (ResolveInfo) hashMap.get(str);
        if (resolveInfo == null) {
            aVar.error(UiComponentContainer.RESULT_ERROR, "Text processing activity not found", null);
            return;
        }
        int hashCode = aVar.hashCode();
        this.f17049d.put(Integer.valueOf(hashCode), aVar);
        Intent intent = new Intent();
        ActivityInfo activityInfo = resolveInfo.activityInfo;
        intent.setClassName(activityInfo.packageName, activityInfo.name);
        intent.setAction("android.intent.action.PROCESS_TEXT");
        intent.setType("text/plain");
        intent.putExtra("android.intent.extra.PROCESS_TEXT", str2);
        intent.putExtra("android.intent.extra.PROCESS_TEXT_READONLY", z5);
        this.f17047b.getActivity().startActivityForResult(intent, hashCode);
    }

    public final HashMap b() {
        HashMap hashMap = this.f17048c;
        PackageManager packageManager = this.f17046a;
        if (hashMap == null) {
            this.f17048c = new HashMap();
            Intent type = new Intent().setAction("android.intent.action.PROCESS_TEXT").setType("text/plain");
            for (ResolveInfo resolveInfo : Build.VERSION.SDK_INT >= 33 ? packageManager.queryIntentActivities(type, PackageManager.ResolveInfoFlags.of(0L)) : packageManager.queryIntentActivities(type, 0)) {
                String str = resolveInfo.activityInfo.name;
                resolveInfo.loadLabel(packageManager).toString();
                this.f17048c.put(str, resolveInfo);
            }
        }
        HashMap hashMap2 = new HashMap();
        for (String str2 : this.f17048c.keySet()) {
            hashMap2.put(str2, ((ResolveInfo) this.f17048c.get(str2)).loadLabel(packageManager).toString());
        }
        return hashMap2;
    }

    @Override // Sh.p
    public final boolean onActivityResult(int i10, int i11, Intent intent) {
        Integer valueOf = Integer.valueOf(i10);
        HashMap hashMap = this.f17049d;
        if (!hashMap.containsKey(valueOf)) {
            return false;
        }
        ((MethodChannel.Result) hashMap.remove(Integer.valueOf(i10))).success(i11 == -1 ? intent.getStringExtra("android.intent.extra.PROCESS_TEXT") : null);
        return true;
    }

    @Override // Ph.a
    public final void onAttachedToActivity(ActivityPluginBinding activityPluginBinding) {
        this.f17047b = activityPluginBinding;
        activityPluginBinding.d(this);
    }

    @Override // Oh.b
    public final void onAttachedToEngine(FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding) {
    }

    @Override // Ph.a
    public final void onDetachedFromActivity() {
        this.f17047b.b(this);
        this.f17047b = null;
    }

    @Override // Ph.a
    public final void onDetachedFromActivityForConfigChanges() {
        this.f17047b.b(this);
        this.f17047b = null;
    }

    @Override // Oh.b
    public final void onDetachedFromEngine(FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding) {
    }

    @Override // Ph.a
    public final void onReattachedToActivityForConfigChanges(ActivityPluginBinding activityPluginBinding) {
        this.f17047b = activityPluginBinding;
        activityPluginBinding.d(this);
    }
}
