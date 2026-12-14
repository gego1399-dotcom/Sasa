package Zh;

import I2.a0;
import La.e;
import Od.p;
import Sh.f;
import Sh.g;
import Sh.h;
import Sh.i;
import Sh.j;
import Xh.k;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.android.gms.tasks.Task;
import com.google.firebase.FirebaseApp;
import io.flutter.embedding.engine.plugins.FlutterPlugin$FlutterPluginBinding;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.common.d;
import io.flutter.plugins.firebase.core.FlutterFirebasePlugin;
import io.flutter.plugins.firebase.core.FlutterFirebasePluginRegistry;
import java.io.File;
import java.io.RandomAccessFile;
import java.util.Map;
import java.util.Objects;
import tc.C4874j;
import tc.C4881q;

/* loaded from: classes.dex */
public class c implements FlutterFirebasePlugin, Oh.b, d, i {

    /* renamed from: a, reason: collision with root package name */
    public MethodChannel f19327a;

    /* renamed from: b, reason: collision with root package name */
    public j f19328b;

    /* renamed from: c, reason: collision with root package name */
    public h f19329c;

    /* renamed from: d, reason: collision with root package name */
    public String f19330d;

    public static boolean a(c cVar, FirebaseApp firebaseApp) {
        Boolean bool;
        PackageManager packageManager;
        ApplicationInfo applicationInfo;
        Bundle bundle;
        firebaseApp.a();
        Context context = firebaseApp.f32990a;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.firebase.crashlytics", 0);
        if (sharedPreferences.contains("firebase_crashlytics_collection_enabled")) {
            return sharedPreferences.getBoolean("firebase_crashlytics_collection_enabled", true);
        }
        firebaseApp.a();
        try {
            packageManager = context.getPackageManager();
        } catch (PackageManager.NameNotFoundException e10) {
            Log.e("FirebaseCrashlytics", "Could not read data collection permission from manifest", e10);
        }
        if (packageManager != null && (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128)) != null && (bundle = applicationInfo.metaData) != null && bundle.containsKey("firebase_crashlytics_collection_enabled")) {
            bool = Boolean.valueOf(applicationInfo.metaData.getBoolean("firebase_crashlytics_collection_enabled"));
            Kd.d.a().c(bool);
            return bool.booleanValue();
        }
        bool = Boolean.TRUE;
        Kd.d.a().c(bool);
        return bool.booleanValue();
    }

    public static StackTraceElement b(Map map) {
        try {
            String str = (String) map.get("file");
            String str2 = (String) map.get("line");
            String str3 = (String) map.get("class");
            String str4 = (String) map.get("method");
            if (str3 == null) {
                str3 = "";
            }
            Objects.requireNonNull(str2);
            return new StackTraceElement(str3, str4, str, Integer.parseInt(str2));
        } catch (Exception unused) {
            Log.e("FLTFirebaseCrashlytics", "Unable to generate stack trace element from Dart error.");
            return null;
        }
    }

    @Override // io.flutter.plugins.firebase.core.FlutterFirebasePlugin
    public final Task didReinitializeFirebaseCore() {
        C4874j c4874j = new C4874j();
        FlutterFirebasePlugin.cachedThreadPool.execute(new k(2, c4874j));
        return c4874j.f55147a;
    }

    @Override // io.flutter.plugins.firebase.core.FlutterFirebasePlugin
    public final Task getPluginConstantsForFirebaseApp(FirebaseApp firebaseApp) {
        C4874j c4874j = new C4874j();
        FlutterFirebasePlugin.cachedThreadPool.execute(new a0(this, c4874j, firebaseApp, 7));
        return c4874j.f55147a;
    }

    @Override // Oh.b
    public final void onAttachedToEngine(FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding) {
        File file;
        String f6;
        Context context = flutterPlugin$FlutterPluginBinding.f47276a;
        String str = null;
        try {
            file = new File(context.getApplicationInfo().nativeLibraryDir, "libapp.so");
        } catch (Exception unused) {
        }
        if (file.exists()) {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
            try {
                f6 = a.e(randomAccessFile);
                randomAccessFile.close();
            } finally {
            }
        } else {
            f6 = a.f(context.getApplicationInfo().sourceDir);
            if (f6 == null) {
                String[] strArr = context.getApplicationInfo().splitSourceDirs;
                if (strArr != null) {
                    int length = strArr.length;
                    int i10 = 0;
                    while (true) {
                        if (i10 >= length) {
                            break;
                        }
                        String f10 = a.f(strArr[i10]);
                        if (f10 != null) {
                            str = f10;
                            break;
                        }
                        i10++;
                    }
                }
                this.f19330d = str;
                f fVar = flutterPlugin$FlutterPluginBinding.f47278c;
                MethodChannel methodChannel = new MethodChannel(fVar, "plugins.flutter.io/firebase_crashlytics");
                this.f19327a = methodChannel;
                methodChannel.b(this);
                FlutterFirebasePluginRegistry.registerPlugin("plugins.flutter.io/firebase_crashlytics", this);
                j jVar = new j(fVar, "plugins.flutter.io/firebase_crashlytics_test_stream");
                this.f19328b = jVar;
                jVar.a(this);
            }
        }
        str = f6;
        this.f19330d = str;
        f fVar2 = flutterPlugin$FlutterPluginBinding.f47278c;
        MethodChannel methodChannel2 = new MethodChannel(fVar2, "plugins.flutter.io/firebase_crashlytics");
        this.f19327a = methodChannel2;
        methodChannel2.b(this);
        FlutterFirebasePluginRegistry.registerPlugin("plugins.flutter.io/firebase_crashlytics", this);
        j jVar2 = new j(fVar2, "plugins.flutter.io/firebase_crashlytics_test_stream");
        this.f19328b = jVar2;
        jVar2.a(this);
    }

    @Override // Sh.i
    public final void onCancel(Object obj) {
        this.f19329c = null;
    }

    @Override // Oh.b
    public final void onDetachedFromEngine(FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding) {
        MethodChannel methodChannel = this.f19327a;
        if (methodChannel != null) {
            methodChannel.b(null);
            this.f19327a = null;
        }
        j jVar = this.f19328b;
        if (jVar != null) {
            jVar.a(null);
            this.f19328b = null;
        }
    }

    @Override // Sh.i
    public final void onListen(Object obj, g gVar) {
        this.f19329c = (h) gVar;
    }

    @Override // io.flutter.plugin.common.d
    public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        Object obj;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        final int i15;
        final int i16;
        final int i17;
        C4881q c4881q;
        String str = methodCall.f47337a;
        obj = methodCall.f47338b;
        str.getClass();
        i10 = 8;
        i11 = 6;
        i12 = 5;
        i13 = 4;
        i14 = 3;
        i15 = 2;
        i16 = 1;
        i17 = 0;
        switch (str) {
            case "Crashlytics#didCrashOnPreviousExecution":
                C4874j c4874j = new C4874j();
                FlutterFirebasePlugin.cachedThreadPool.execute(new k(this, c4874j, i11));
                c4881q = c4874j.f55147a;
                c4881q.c(new A5.a((io.flutter.plugin.common.a) result));
                break;
            case "Crashlytics#recordError":
                C4874j c4874j2 = new C4874j();
                FlutterFirebasePlugin.cachedThreadPool.execute(new e(this, (Map) obj, new Handler(Looper.getMainLooper()), c4874j2, 7));
                c4881q = c4874j2.f55147a;
                c4881q.c(new A5.a((io.flutter.plugin.common.a) result));
                break;
            case "Crashlytics#checkForUnsentReports":
                C4874j c4874j3 = new C4874j();
                FlutterFirebasePlugin.cachedThreadPool.execute(new k(this, c4874j3, i14));
                c4881q = c4874j3.f55147a;
                c4881q.c(new A5.a((io.flutter.plugin.common.a) result));
                break;
            case "Crashlytics#sendUnsentReports":
                C4874j c4874j4 = new C4874j();
                FlutterFirebasePlugin.cachedThreadPool.execute(new k(i12, c4874j4));
                c4881q = c4874j4.f55147a;
                c4881q.c(new A5.a((io.flutter.plugin.common.a) result));
                break;
            case "Crashlytics#setCrashlyticsCollectionEnabled":
                C4874j c4874j5 = new C4874j();
                FlutterFirebasePlugin.cachedThreadPool.execute(new Ch.b(this, (Map) obj, c4874j5, 11));
                c4881q = c4874j5.f55147a;
                c4881q.c(new A5.a((io.flutter.plugin.common.a) result));
                break;
            case "Crashlytics#log":
                final Map map = (Map) obj;
                final C4874j c4874j6 = new C4874j();
                FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: Zh.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i16) {
                            case 0:
                                Map map2 = map;
                                C4874j c4874j7 = c4874j6;
                                try {
                                    Object obj2 = map2.get("key");
                                    Objects.requireNonNull(obj2);
                                    Object obj3 = map2.get(AppMeasurementSdk.ConditionalUserProperty.VALUE);
                                    Objects.requireNonNull(obj3);
                                    p pVar = Kd.d.a().f9134a;
                                    pVar.f11362p.f12446a.a(new a0(pVar, (String) obj2, (String) obj3, 1));
                                    c4874j7.b(null);
                                    break;
                                } catch (Exception e10) {
                                    c4874j7.a(e10);
                                    return;
                                }
                            case 1:
                                Map map3 = map;
                                C4874j c4874j8 = c4874j6;
                                try {
                                    Object obj4 = map3.get("message");
                                    Objects.requireNonNull(obj4);
                                    p pVar2 = Kd.d.a().f9134a;
                                    pVar2.f11362p.f12446a.a(new Ha.a(pVar2, System.currentTimeMillis() - pVar2.f11352d, (String) obj4));
                                    c4874j8.b(null);
                                    break;
                                } catch (Exception e11) {
                                    c4874j8.a(e11);
                                    return;
                                }
                            default:
                                Map map4 = map;
                                C4874j c4874j9 = c4874j6;
                                try {
                                    Object obj5 = map4.get("identifier");
                                    Objects.requireNonNull(obj5);
                                    p pVar3 = Kd.d.a().f9134a;
                                    pVar3.f11362p.f12446a.a(new A2.j(15, pVar3, (String) obj5));
                                    c4874j9.b(null);
                                    break;
                                } catch (Exception e12) {
                                    c4874j9.a(e12);
                                }
                        }
                    }
                });
                c4881q = c4874j6.f55147a;
                c4881q.c(new A5.a((io.flutter.plugin.common.a) result));
                break;
            case "Crashlytics#setCustomKey":
                final Map map2 = (Map) obj;
                final C4874j c4874j7 = new C4874j();
                FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: Zh.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i17) {
                            case 0:
                                Map map22 = map2;
                                C4874j c4874j72 = c4874j7;
                                try {
                                    Object obj2 = map22.get("key");
                                    Objects.requireNonNull(obj2);
                                    Object obj3 = map22.get(AppMeasurementSdk.ConditionalUserProperty.VALUE);
                                    Objects.requireNonNull(obj3);
                                    p pVar = Kd.d.a().f9134a;
                                    pVar.f11362p.f12446a.a(new a0(pVar, (String) obj2, (String) obj3, 1));
                                    c4874j72.b(null);
                                    break;
                                } catch (Exception e10) {
                                    c4874j72.a(e10);
                                    return;
                                }
                            case 1:
                                Map map3 = map2;
                                C4874j c4874j8 = c4874j7;
                                try {
                                    Object obj4 = map3.get("message");
                                    Objects.requireNonNull(obj4);
                                    p pVar2 = Kd.d.a().f9134a;
                                    pVar2.f11362p.f12446a.a(new Ha.a(pVar2, System.currentTimeMillis() - pVar2.f11352d, (String) obj4));
                                    c4874j8.b(null);
                                    break;
                                } catch (Exception e11) {
                                    c4874j8.a(e11);
                                    return;
                                }
                            default:
                                Map map4 = map2;
                                C4874j c4874j9 = c4874j7;
                                try {
                                    Object obj5 = map4.get("identifier");
                                    Objects.requireNonNull(obj5);
                                    p pVar3 = Kd.d.a().f9134a;
                                    pVar3.f11362p.f12446a.a(new A2.j(15, pVar3, (String) obj5));
                                    c4874j9.b(null);
                                    break;
                                } catch (Exception e12) {
                                    c4874j9.a(e12);
                                }
                        }
                    }
                });
                c4881q = c4874j7.f55147a;
                c4881q.c(new A5.a((io.flutter.plugin.common.a) result));
                break;
            case "Crashlytics#deleteUnsentReports":
                C4874j c4874j8 = new C4874j();
                FlutterFirebasePlugin.cachedThreadPool.execute(new k(i13, c4874j8));
                c4881q = c4874j8.f55147a;
                c4881q.c(new A5.a((io.flutter.plugin.common.a) result));
                break;
            case "Crashlytics#setUserIdentifier":
                final Map map3 = (Map) obj;
                final C4874j c4874j9 = new C4874j();
                FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: Zh.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i15) {
                            case 0:
                                Map map22 = map3;
                                C4874j c4874j72 = c4874j9;
                                try {
                                    Object obj2 = map22.get("key");
                                    Objects.requireNonNull(obj2);
                                    Object obj3 = map22.get(AppMeasurementSdk.ConditionalUserProperty.VALUE);
                                    Objects.requireNonNull(obj3);
                                    p pVar = Kd.d.a().f9134a;
                                    pVar.f11362p.f12446a.a(new a0(pVar, (String) obj2, (String) obj3, 1));
                                    c4874j72.b(null);
                                    break;
                                } catch (Exception e10) {
                                    c4874j72.a(e10);
                                    return;
                                }
                            case 1:
                                Map map32 = map3;
                                C4874j c4874j82 = c4874j9;
                                try {
                                    Object obj4 = map32.get("message");
                                    Objects.requireNonNull(obj4);
                                    p pVar2 = Kd.d.a().f9134a;
                                    pVar2.f11362p.f12446a.a(new Ha.a(pVar2, System.currentTimeMillis() - pVar2.f11352d, (String) obj4));
                                    c4874j82.b(null);
                                    break;
                                } catch (Exception e11) {
                                    c4874j82.a(e11);
                                    return;
                                }
                            default:
                                Map map4 = map3;
                                C4874j c4874j92 = c4874j9;
                                try {
                                    Object obj5 = map4.get("identifier");
                                    Objects.requireNonNull(obj5);
                                    p pVar3 = Kd.d.a().f9134a;
                                    pVar3.f11362p.f12446a.a(new A2.j(15, pVar3, (String) obj5));
                                    c4874j92.b(null);
                                    break;
                                } catch (Exception e12) {
                                    c4874j92.a(e12);
                                }
                        }
                    }
                });
                c4881q = c4874j9.f55147a;
                c4881q.c(new A5.a((io.flutter.plugin.common.a) result));
                break;
            case "Crashlytics#crash":
                new Handler(Looper.myLooper()).postDelayed(new Fa.b(i10), 50L);
                break;
            default:
                ((io.flutter.plugin.common.a) result).notImplemented();
                break;
        }
    }
}
