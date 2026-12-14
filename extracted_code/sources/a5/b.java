package A5;

import E1.AbstractC0262b;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.tagmanager.ModuleDescriptor;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes.dex */
public final class b implements io.flutter.plugin.common.d {

    /* renamed from: a, reason: collision with root package name */
    public final Context f642a;

    /* renamed from: b, reason: collision with root package name */
    public final d f643b;

    public b(Context context, W4.f fVar, d dVar, f fVar2) {
        this.f642a = context;
        this.f643b = dVar;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // io.flutter.plugin.common.d
    public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        String str = methodCall.f47337a;
        Object obj = methodCall.f47338b;
        str.getClass();
        char c2 = 65535;
        switch (str.hashCode()) {
            case -1544053025:
                if (str.equals("checkServiceStatus")) {
                    c2 = 0;
                    break;
                }
                break;
            case -1017315255:
                if (str.equals("shouldShowRequestPermissionRationale")) {
                    c2 = 1;
                    break;
                }
                break;
            case -576207927:
                if (str.equals("checkPermissionStatus")) {
                    c2 = 2;
                    break;
                }
                break;
            case 347240634:
                if (str.equals("openAppSettings")) {
                    c2 = 3;
                    break;
                }
                break;
            case 1669188213:
                if (str.equals("requestPermissions")) {
                    c2 = 4;
                    break;
                }
                break;
        }
        Context context = this.f642a;
        d dVar = this.f643b;
        switch (c2) {
            case 0:
                io.flutter.plugin.common.a aVar = (io.flutter.plugin.common.a) result;
                f.c(Integer.parseInt(obj.toString()), context, new a(aVar), new a(aVar));
                break;
            case 1:
                int parseInt = Integer.parseInt(obj.toString());
                Activity activity = dVar.f649c;
                if (activity == null) {
                    ((io.flutter.plugin.common.a) result).error("PermissionHandler.PermissionManager", "Unable to detect current Android Activity.", null);
                    break;
                } else {
                    ArrayList c4 = e.c(activity, parseInt);
                    if (c4 == null) {
                        ((io.flutter.plugin.common.a) result).success(Boolean.FALSE);
                        break;
                    } else if (c4.isEmpty()) {
                        ((io.flutter.plugin.common.a) result).success(Boolean.FALSE);
                        break;
                    } else {
                        ((io.flutter.plugin.common.a) result).success(Boolean.valueOf(AbstractC0262b.l(dVar.f649c, (String) c4.get(0))));
                        break;
                    }
                }
            case 2:
                ((io.flutter.plugin.common.a) result).success(Integer.valueOf(dVar.b(Integer.parseInt(obj.toString()))));
                break;
            case 3:
                if (context == null) {
                    ((io.flutter.plugin.common.a) result).error("PermissionHandler.AppSettingsManager", "Android context cannot be null.", null);
                    break;
                } else {
                    try {
                        Intent intent = new Intent();
                        intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intent.addCategory("android.intent.category.DEFAULT");
                        intent.setData(Uri.parse("package:" + context.getPackageName()));
                        intent.addFlags(268435456);
                        intent.addFlags(1073741824);
                        intent.addFlags(8388608);
                        context.startActivity(intent);
                        ((io.flutter.plugin.common.a) result).success(Boolean.TRUE);
                        break;
                    } catch (Exception unused) {
                        ((io.flutter.plugin.common.a) result).success(Boolean.FALSE);
                        return;
                    }
                }
            case 4:
                List<Integer> list = (List) obj;
                io.flutter.plugin.common.a aVar2 = (io.flutter.plugin.common.a) result;
                a aVar3 = new a(aVar2);
                if (dVar.f650d > 0) {
                    aVar2.error("PermissionHandler.PermissionManager", "A request for permissions is already running, please wait for it to finish before doing another request (note that you can request multiple permissions at the same time).", null);
                    break;
                } else if (dVar.f649c == null) {
                    aVar2.error("PermissionHandler.PermissionManager", "Unable to detect current Android Activity.", null);
                    break;
                } else {
                    dVar.f648b = aVar3;
                    dVar.f651e = new HashMap();
                    dVar.f650d = 0;
                    ArrayList arrayList = new ArrayList();
                    for (Integer num : list) {
                        if (dVar.b(num.intValue()) != 1) {
                            ArrayList c10 = e.c(dVar.f649c, num.intValue());
                            if (c10 != null && !c10.isEmpty()) {
                                int i10 = Build.VERSION.SDK_INT;
                                if (num.intValue() == 16) {
                                    dVar.d(209, "android.settings.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS");
                                } else if (i10 >= 30 && num.intValue() == 22) {
                                    dVar.d(210, "android.settings.MANAGE_APP_ALL_FILES_ACCESS_PERMISSION");
                                } else if (num.intValue() == 23) {
                                    dVar.d(211, "android.settings.action.MANAGE_OVERLAY_PERMISSION");
                                } else if (num.intValue() == 24) {
                                    dVar.d(212, "android.settings.MANAGE_UNKNOWN_APP_SOURCES");
                                } else if (num.intValue() == 27) {
                                    dVar.d(213, "android.settings.NOTIFICATION_POLICY_ACCESS_SETTINGS");
                                } else if (i10 >= 31 && num.intValue() == 34) {
                                    dVar.d(ModuleDescriptor.MODULE_VERSION, "android.settings.REQUEST_SCHEDULE_EXACT_ALARM");
                                } else if (num.intValue() != 37 && num.intValue() != 0) {
                                    arrayList.addAll(c10);
                                    dVar.f650d = c10.size() + dVar.f650d;
                                } else if (dVar.c()) {
                                    arrayList.add("android.permission.WRITE_CALENDAR");
                                    arrayList.add("android.permission.READ_CALENDAR");
                                    dVar.f650d += 2;
                                } else {
                                    dVar.f651e.put(num, 0);
                                }
                            } else if (!dVar.f651e.containsKey(num)) {
                                dVar.f651e.put(num, 0);
                                if (num.intValue() != 22 || Build.VERSION.SDK_INT >= 30) {
                                    dVar.f651e.put(num, 0);
                                } else {
                                    dVar.f651e.put(num, 2);
                                }
                            }
                        } else if (!dVar.f651e.containsKey(num)) {
                            dVar.f651e.put(num, 1);
                        }
                    }
                    if (arrayList.size() > 0) {
                        AbstractC0262b.k(dVar.f649c, (String[]) arrayList.toArray(new String[0]), 24);
                    }
                    a aVar4 = dVar.f648b;
                    if (aVar4 != null && dVar.f650d == 0) {
                        aVar4.f641a.success(dVar.f651e);
                        break;
                    }
                }
                break;
            default:
                ((io.flutter.plugin.common.a) result).notImplemented();
                break;
        }
    }
}
