package nh;

import Sh.u;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.os.Build;
import android.util.Log;
import com.huawei.hms.actions.SearchIntents;
import io.flutter.embedding.engine.plugins.FlutterPlugin$FlutterPluginBinding;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.sentry.protocol.User;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes.dex */
public class p implements Oh.b, io.flutter.plugin.common.d {

    /* renamed from: h, reason: collision with root package name */
    public static String f53103h;

    /* renamed from: l, reason: collision with root package name */
    public static h f53107l;

    /* renamed from: a, reason: collision with root package name */
    public Context f53108a;

    /* renamed from: b, reason: collision with root package name */
    public MethodChannel f53109b;

    /* renamed from: c, reason: collision with root package name */
    public static final HashMap f53098c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public static final HashMap f53099d = new HashMap();

    /* renamed from: e, reason: collision with root package name */
    public static final Object f53100e = new Object();

    /* renamed from: f, reason: collision with root package name */
    public static final Object f53101f = new Object();

    /* renamed from: g, reason: collision with root package name */
    public static int f53102g = 0;

    /* renamed from: i, reason: collision with root package name */
    public static int f53104i = 0;

    /* renamed from: j, reason: collision with root package name */
    public static int f53105j = 1;

    /* renamed from: k, reason: collision with root package name */
    public static int f53106k = 0;

    public static void a(p pVar, e eVar) {
        try {
            if (eVar.f53048d >= 1) {
                eVar.h();
            }
            HashMap hashMap = eVar.f53051g;
            if (!hashMap.isEmpty() && eVar.f53048d >= 1) {
                eVar.h();
                hashMap.size();
            }
            eVar.f53053i.close();
        } catch (Exception e10) {
            Log.e("Sqflite", "error " + e10 + " while closing database " + f53106k);
        }
        synchronized (f53100e) {
            try {
                if (f53099d.isEmpty() && f53107l != null) {
                    if (eVar.f53048d >= 1) {
                        eVar.h();
                    }
                    f53107l.c();
                    f53107l = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static e b(MethodCall methodCall, io.flutter.plugin.common.a aVar) {
        Integer num = (Integer) methodCall.a(User.JsonKeys.ID);
        int intValue = num.intValue();
        e eVar = (e) f53099d.get(num);
        if (eVar != null) {
            return eVar;
        }
        aVar.error("sqlite_error", "database_closed " + intValue, null);
        return null;
    }

    public static HashMap c(int i10, boolean z5, boolean z6) {
        HashMap hashMap = new HashMap();
        hashMap.put(User.JsonKeys.ID, Integer.valueOf(i10));
        if (z5) {
            hashMap.put("recovered", Boolean.TRUE);
        }
        if (z6) {
            hashMap.put("recoveredInTransaction", Boolean.TRUE);
        }
        return hashMap;
    }

    @Override // Oh.b
    public final void onAttachedToEngine(FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding) {
        Context context = flutterPlugin$FlutterPluginBinding.f47276a;
        Sh.f fVar = flutterPlugin$FlutterPluginBinding.f47278c;
        this.f53108a = context;
        MethodChannel methodChannel = new MethodChannel(fVar, "com.tekartik.sqflite", u.f15103b, fVar.b());
        this.f53109b = methodChannel;
        methodChannel.b(this);
    }

    @Override // Oh.b
    public final void onDetachedFromEngine(FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding) {
        this.f53108a = null;
        this.f53109b.b(null);
        this.f53109b = null;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.flutter.plugin.common.d
    public final void onMethodCall(final MethodCall methodCall, MethodChannel.Result result) {
        final int i10;
        e eVar;
        String str = methodCall.f47337a;
        str.getClass();
        int i11 = 2;
        int i12 = 3;
        int i13 = 1;
        boolean z5 = false;
        Object[] objArr = 0;
        char c2 = 65535;
        switch (str.hashCode()) {
            case -1319569547:
                if (str.equals("execute")) {
                    c2 = 0;
                    break;
                }
                break;
            case -1253581933:
                if (str.equals("closeDatabase")) {
                    c2 = 1;
                    break;
                }
                break;
            case -1249474914:
                if (str.equals("options")) {
                    c2 = 2;
                    break;
                }
                break;
            case -1183792455:
                if (str.equals("insert")) {
                    c2 = 3;
                    break;
                }
                break;
            case -838846263:
                if (str.equals("update")) {
                    c2 = 4;
                    break;
                }
                break;
            case -396289107:
                if (str.equals("androidSetLocale")) {
                    c2 = 5;
                    break;
                }
                break;
            case -263511994:
                if (str.equals("deleteDatabase")) {
                    c2 = 6;
                    break;
                }
                break;
            case -198450538:
                if (str.equals("debugMode")) {
                    c2 = 7;
                    break;
                }
                break;
            case -17190427:
                if (str.equals("openDatabase")) {
                    c2 = '\b';
                    break;
                }
                break;
            case 93509434:
                if (str.equals("batch")) {
                    c2 = '\t';
                    break;
                }
                break;
            case 95458899:
                if (str.equals("debug")) {
                    c2 = '\n';
                    break;
                }
                break;
            case 107944136:
                if (str.equals(SearchIntents.EXTRA_QUERY)) {
                    c2 = 11;
                    break;
                }
                break;
            case 956410295:
                if (str.equals("databaseExists")) {
                    c2 = '\f';
                    break;
                }
                break;
            case 1193546321:
                if (str.equals("queryCursorNext")) {
                    c2 = '\r';
                    break;
                }
                break;
            case 1385449135:
                if (str.equals("getPlatformVersion")) {
                    c2 = 14;
                    break;
                }
                break;
            case 1863829223:
                if (str.equals("getDatabasesPath")) {
                    c2 = 15;
                    break;
                }
                break;
        }
        e eVar2 = null;
        switch (c2) {
            case 0:
                io.flutter.plugin.common.a aVar = (io.flutter.plugin.common.a) result;
                e b7 = b(methodCall, aVar);
                if (b7 == null) {
                    return;
                }
                f53107l.a(b7, new l(methodCall, aVar, b7, i11));
                return;
            case 1:
                Integer num = (Integer) methodCall.a(User.JsonKeys.ID);
                num.getClass();
                io.flutter.plugin.common.a aVar2 = (io.flutter.plugin.common.a) result;
                e b8 = b(methodCall, aVar2);
                if (b8 == null) {
                    return;
                }
                if (b8.f53048d >= 1) {
                    b8.h();
                }
                String str2 = b8.f53046b;
                synchronized (f53100e) {
                    try {
                        f53099d.remove(num);
                        if (b8.f53045a) {
                            f53098c.remove(str2);
                        }
                    } finally {
                    }
                }
                f53107l.a(b8, new n(this, b8, aVar2));
                return;
            case 2:
                Object a2 = methodCall.a("androidThreadPriority");
                if (a2 != null) {
                    f53104i = ((Integer) a2).intValue();
                }
                Object a10 = methodCall.a("androidThreadCount");
                if (a10 != null && !a10.equals(Integer.valueOf(f53105j))) {
                    f53105j = ((Integer) a10).intValue();
                    h hVar = f53107l;
                    if (hVar != null) {
                        hVar.c();
                        f53107l = null;
                    }
                }
                Integer num2 = (Integer) methodCall.a("logLevel");
                if (num2 != null) {
                    f53102g = num2.intValue();
                }
                ((io.flutter.plugin.common.a) result).success(null);
                return;
            case 3:
                io.flutter.plugin.common.a aVar3 = (io.flutter.plugin.common.a) result;
                e b10 = b(methodCall, aVar3);
                if (b10 == null) {
                    return;
                }
                f53107l.a(b10, new l(methodCall, aVar3, b10, objArr == true ? 1 : 0));
                return;
            case 4:
                io.flutter.plugin.common.a aVar4 = (io.flutter.plugin.common.a) result;
                e b11 = b(methodCall, aVar4);
                if (b11 == null) {
                    return;
                }
                f53107l.a(b11, new l(methodCall, aVar4, b11, i12));
                return;
            case 5:
                io.flutter.plugin.common.a aVar5 = (io.flutter.plugin.common.a) result;
                e b12 = b(methodCall, aVar5);
                if (b12 == null) {
                    return;
                }
                f53107l.a(b12, new k(methodCall, b12, aVar5));
                return;
            case 6:
                String str3 = (String) methodCall.a("path");
                synchronized (f53100e) {
                    try {
                        if (AbstractC4432a.a(f53102g)) {
                            Objects.toString(f53098c.keySet());
                        }
                        HashMap hashMap = f53098c;
                        Integer num3 = (Integer) hashMap.get(str3);
                        if (num3 != null) {
                            HashMap hashMap2 = f53099d;
                            e eVar3 = (e) hashMap2.get(num3);
                            if (eVar3 != null && eVar3.f53053i.isOpen()) {
                                if (AbstractC4432a.a(f53102g)) {
                                    eVar3.h();
                                    eVar3.j();
                                }
                                hashMap2.remove(num3);
                                hashMap.remove(str3);
                                eVar2 = eVar3;
                            }
                        }
                    } finally {
                    }
                }
                o oVar = new o(this, eVar2, str3, (io.flutter.plugin.common.a) result);
                h hVar2 = f53107l;
                if (hVar2 != null) {
                    hVar2.a(eVar2, oVar);
                    return;
                } else {
                    oVar.run();
                    return;
                }
            case 7:
                boolean equals = Boolean.TRUE.equals(methodCall.f47338b);
                if (!equals) {
                    f53102g = 0;
                } else if (equals) {
                    f53102g = 1;
                }
                ((io.flutter.plugin.common.a) result).success(null);
                return;
            case '\b':
                final String str4 = (String) methodCall.a("path");
                final Boolean bool = (Boolean) methodCall.a("readOnly");
                final boolean z6 = str4 == null || str4.equals(":memory:");
                boolean z10 = (Boolean.FALSE.equals(methodCall.a("singleInstance")) || z6) ? false : true;
                if (z10) {
                    synchronized (f53100e) {
                        try {
                            if (AbstractC4432a.a(f53102g)) {
                                Objects.toString(f53098c.keySet());
                            }
                            Integer num4 = (Integer) f53098c.get(str4);
                            if (num4 != null && (eVar = (e) f53099d.get(num4)) != null) {
                                if (eVar.f53053i.isOpen()) {
                                    if (AbstractC4432a.a(f53102g)) {
                                        eVar.h();
                                        eVar.j();
                                    }
                                    ((io.flutter.plugin.common.a) result).success(c(num4.intValue(), true, eVar.j()));
                                    return;
                                }
                                if (AbstractC4432a.a(f53102g)) {
                                    eVar.h();
                                }
                            }
                        } finally {
                        }
                    }
                }
                Object obj = f53100e;
                synchronized (obj) {
                    i10 = f53106k + 1;
                    f53106k = i10;
                }
                final e eVar4 = new e(this.f53108a, str4, i10, z10, f53102g);
                synchronized (obj) {
                    try {
                        if (f53107l == null) {
                            int i14 = f53105j;
                            int i15 = f53104i;
                            h gVar = i14 == 1 ? new Ll.g(i15, 3) : new i(i14, i15);
                            f53107l = gVar;
                            gVar.start();
                            if (eVar4.f53048d >= 1) {
                                eVar4.h();
                            }
                        }
                        eVar4.f53052h = f53107l;
                        if (eVar4.f53048d >= 1) {
                            eVar4.h();
                        }
                        final io.flutter.plugin.common.a aVar6 = (io.flutter.plugin.common.a) result;
                        final boolean z11 = z10;
                        f53107l.a(eVar4, new Runnable() { // from class: nh.m
                            @Override // java.lang.Runnable
                            public final void run() {
                                boolean z12 = z6;
                                String str5 = str4;
                                io.flutter.plugin.common.a aVar7 = aVar6;
                                Boolean bool2 = bool;
                                e eVar5 = eVar4;
                                MethodCall methodCall2 = methodCall;
                                boolean z13 = z11;
                                int i16 = i10;
                                synchronized (p.f53101f) {
                                    if (!z12) {
                                        File file = new File(new File(str5).getParent());
                                        if (!file.exists() && !file.mkdirs() && !file.exists()) {
                                            aVar7.error("sqlite_error", "open_failed " + str5, null);
                                            return;
                                        }
                                    }
                                    try {
                                        if (Boolean.TRUE.equals(bool2)) {
                                            eVar5.f53053i = SQLiteDatabase.openDatabase(eVar5.f53046b, null, 1, new d());
                                        } else {
                                            eVar5.k();
                                        }
                                        synchronized (p.f53100e) {
                                            if (z13) {
                                                try {
                                                    p.f53098c.put(str5, Integer.valueOf(i16));
                                                } finally {
                                                }
                                            }
                                            p.f53099d.put(Integer.valueOf(i16), eVar5);
                                        }
                                        if (eVar5.f53048d >= 1) {
                                            eVar5.h();
                                        }
                                        aVar7.success(p.c(i16, false, false));
                                    } catch (Exception e10) {
                                        eVar5.i(e10, new oh.c(methodCall2, aVar7));
                                    }
                                }
                            }
                        });
                    } finally {
                    }
                }
                return;
            case '\t':
                io.flutter.plugin.common.a aVar7 = (io.flutter.plugin.common.a) result;
                e b13 = b(methodCall, aVar7);
                if (b13 == null) {
                    return;
                }
                f53107l.a(b13, new l(methodCall, aVar7, b13));
                return;
            case '\n':
                String str5 = (String) methodCall.a("cmd");
                HashMap hashMap3 = new HashMap();
                if ("get".equals(str5)) {
                    int i16 = f53102g;
                    if (i16 > 0) {
                        hashMap3.put("logLevel", Integer.valueOf(i16));
                    }
                    HashMap hashMap4 = f53099d;
                    if (!hashMap4.isEmpty()) {
                        HashMap hashMap5 = new HashMap();
                        for (Map.Entry entry : hashMap4.entrySet()) {
                            e eVar5 = (e) entry.getValue();
                            HashMap hashMap6 = new HashMap();
                            hashMap6.put("path", eVar5.f53046b);
                            hashMap6.put("singleInstance", Boolean.valueOf(eVar5.f53045a));
                            int i17 = eVar5.f53048d;
                            if (i17 > 0) {
                                hashMap6.put("logLevel", Integer.valueOf(i17));
                            }
                            hashMap5.put(((Integer) entry.getKey()).toString(), hashMap6);
                        }
                        hashMap3.put("databases", hashMap5);
                    }
                }
                ((io.flutter.plugin.common.a) result).success(hashMap3);
                return;
            case 11:
                io.flutter.plugin.common.a aVar8 = (io.flutter.plugin.common.a) result;
                e b14 = b(methodCall, aVar8);
                if (b14 == null) {
                    return;
                }
                f53107l.a(b14, new l(methodCall, aVar8, b14, i13));
                return;
            case '\f':
                try {
                    z5 = new File((String) methodCall.a("path")).exists();
                } catch (Exception unused) {
                }
                ((io.flutter.plugin.common.a) result).success(Boolean.valueOf(z5));
                return;
            case '\r':
                io.flutter.plugin.common.a aVar9 = (io.flutter.plugin.common.a) result;
                e b15 = b(methodCall, aVar9);
                if (b15 == null) {
                    return;
                }
                f53107l.a(b15, new k(methodCall, aVar9, b15));
                return;
            case 14:
                ((io.flutter.plugin.common.a) result).success("Android " + Build.VERSION.RELEASE);
                return;
            case 15:
                if (f53103h == null) {
                    f53103h = this.f53108a.getDatabasePath("tekartik_sqflite.db").getParent();
                }
                ((io.flutter.plugin.common.a) result).success(f53103h);
                return;
            default:
                ((io.flutter.plugin.common.a) result).notImplemented();
                return;
        }
    }
}
