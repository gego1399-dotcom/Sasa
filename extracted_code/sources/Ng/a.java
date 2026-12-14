package Ng;

import Oh.b;
import Rh.C;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import com.huawei.hms.flutter.map.constants.Param;
import io.flutter.embedding.engine.plugins.FlutterPlugin$FlutterPluginBinding;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.common.d;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"LNg/a;", "LOh/b;", "Lio/flutter/plugin/common/d;", "<init>", "()V", "app_icon_switcher_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class a implements b, d {

    /* renamed from: a, reason: collision with root package name */
    public MethodChannel f10837a;

    /* renamed from: b, reason: collision with root package name */
    public Context f10838b;

    @Override // Oh.b
    public final void onAttachedToEngine(FlutterPlugin$FlutterPluginBinding flutterPluginBinding) {
        Intrinsics.d(flutterPluginBinding, "flutterPluginBinding");
        MethodChannel methodChannel = new MethodChannel(flutterPluginBinding.f47278c, "app_icon_switcher");
        this.f10837a = methodChannel;
        methodChannel.b(this);
        Context context = flutterPluginBinding.f47276a;
        Intrinsics.c(context, "getApplicationContext(...)");
        this.f10838b = context;
    }

    @Override // Oh.b
    public final void onDetachedFromEngine(FlutterPlugin$FlutterPluginBinding binding) {
        Intrinsics.d(binding, "binding");
        MethodChannel methodChannel = this.f10837a;
        if (methodChannel != null) {
            methodChannel.b(null);
        } else {
            Intrinsics.k("channel");
            throw null;
        }
    }

    @Override // io.flutter.plugin.common.d
    public final void onMethodCall(MethodCall call, MethodChannel.Result result) {
        String str;
        Intrinsics.d(call, "call");
        String str2 = call.f47337a;
        if (!Intrinsics.areEqual(str2, "changeIcon")) {
            if (!Intrinsics.areEqual(str2, "getIcon")) {
                ((io.flutter.plugin.common.a) result).notImplemented();
                return;
            }
            try {
                List list = (List) call.a("aliases");
                if (list == null) {
                    list = CollectionsKt.emptyList();
                }
                Context context = this.f10838b;
                if (context == null) {
                    Intrinsics.k("context");
                    throw null;
                }
                String packageName = context.getPackageName();
                Context context2 = this.f10838b;
                if (context2 == null) {
                    Intrinsics.k("context");
                    throw null;
                }
                PackageManager packageManager = context2.getPackageManager();
                if (list.isEmpty()) {
                    ((io.flutter.plugin.common.a) result).error("INVALID_ARGS", "Must provide 'aliases' list to check against.", null);
                    return;
                }
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        str = null;
                        break;
                    }
                    str = (String) it.next();
                    if (packageManager.getComponentEnabledSetting(new ComponentName(packageName, packageName + str)) == 1) {
                        break;
                    }
                }
                ((io.flutter.plugin.common.a) result).success(str);
                return;
            } catch (Exception e10) {
                ((io.flutter.plugin.common.a) result).error(Param.ERROR, C.p("Failed to get icon: ", e10.getMessage()), null);
                return;
            }
        }
        try {
            String str3 = (String) call.a("iconName");
            List<String> list2 = (List) call.a("aliases");
            if (list2 == null) {
                list2 = CollectionsKt.emptyList();
            }
            Context context3 = this.f10838b;
            if (context3 == null) {
                Intrinsics.k("context");
                throw null;
            }
            String packageName2 = context3.getPackageName();
            Context context4 = this.f10838b;
            if (context4 == null) {
                Intrinsics.k("context");
                throw null;
            }
            PackageManager packageManager2 = context4.getPackageManager();
            if (list2.isEmpty()) {
                ((io.flutter.plugin.common.a) result).error("INVALID_ARGS", "The 'aliases' list cannot be empty.", null);
                return;
            }
            if (str3 != null && str3.length() != 0) {
                packageManager2.setComponentEnabledSetting(new ComponentName(packageName2, packageName2 + str3), 1, 1);
            }
            for (String str4 : list2) {
                if (!Intrinsics.areEqual(str4, str3)) {
                    packageManager2.setComponentEnabledSetting(new ComponentName(packageName2, packageName2 + str4), 2, 1);
                }
            }
            ((io.flutter.plugin.common.a) result).success(null);
        } catch (Exception e11) {
            ((io.flutter.plugin.common.a) result).error(Param.ERROR, C.p("Failed to change icon: ", e11.getMessage()), null);
        }
    }
}
