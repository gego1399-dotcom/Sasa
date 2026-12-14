package ya;

import Rd.A0;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.AsyncTask;
import com.facebook.AccessToken;
import java.util.Arrays;
import java.util.Date;
import java.util.HashSet;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.collections.G;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public abstract class o {

    /* renamed from: a, reason: collision with root package name */
    public static final HashSet f58431a = G.l(A.f58367d);

    /* renamed from: b, reason: collision with root package name */
    public static Executor f58432b;

    /* renamed from: c, reason: collision with root package name */
    public static volatile String f58433c;

    /* renamed from: d, reason: collision with root package name */
    public static volatile String f58434d;

    /* renamed from: e, reason: collision with root package name */
    public static volatile String f58435e;

    /* renamed from: f, reason: collision with root package name */
    public static volatile Boolean f58436f;

    /* renamed from: g, reason: collision with root package name */
    public static Context f58437g;

    /* renamed from: h, reason: collision with root package name */
    public static int f58438h;

    /* renamed from: i, reason: collision with root package name */
    public static final ReentrantLock f58439i;

    /* renamed from: j, reason: collision with root package name */
    public static final String f58440j;

    /* renamed from: k, reason: collision with root package name */
    public static boolean f58441k;

    /* renamed from: l, reason: collision with root package name */
    public static boolean f58442l;
    public static boolean m;
    public static final AtomicBoolean n;

    /* renamed from: o, reason: collision with root package name */
    public static volatile String f58443o;

    /* renamed from: p, reason: collision with root package name */
    public static volatile String f58444p;

    /* renamed from: q, reason: collision with root package name */
    public static final io.sentry.android.core.performance.d f58445q;

    /* renamed from: r, reason: collision with root package name */
    public static boolean f58446r;

    static {
        new AtomicLong(65536L);
        f58438h = 64206;
        f58439i = new ReentrantLock();
        f58440j = "v16.0";
        n = new AtomicBoolean(false);
        f58443o = "instagram.com";
        f58444p = "facebook.com";
        f58445q = new io.sentry.android.core.performance.d(26);
    }

    public static final Context a() {
        A0.R();
        Context context = f58437g;
        if (context != null) {
            return context;
        }
        Intrinsics.k("applicationContext");
        throw null;
    }

    public static final String b() {
        A0.R();
        String str = f58433c;
        if (str != null) {
            return str;
        }
        throw new i("A valid Facebook app id must be set in the AndroidManifest.xml or set by calling FacebookSdk.setApplicationId before initializing the sdk.");
    }

    public static final Executor c() {
        ReentrantLock reentrantLock = f58439i;
        reentrantLock.lock();
        try {
            if (f58432b == null) {
                f58432b = AsyncTask.THREAD_POOL_EXECUTOR;
            }
            Unit unit = Unit.INSTANCE;
            reentrantLock.unlock();
            Executor executor = f58432b;
            if (executor != null) {
                return executor;
            }
            throw new IllegalStateException("Required value was null.");
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public static final String d() {
        String str = f58440j;
        String.format("getGraphApiVersion: %s", Arrays.copyOf(new Object[]{str}, 1));
        return str;
    }

    public static final String e() {
        Date date = AccessToken.f26711l;
        AccessToken y6 = Vb.c.y();
        String str = y6 != null ? y6.f26722k : null;
        String str2 = f58444p;
        if (str != null) {
            if (Intrinsics.areEqual(str, "gaming")) {
                return kotlin.text.p.k1(str2, "facebook.com", "fb.gg");
            }
            if (Intrinsics.areEqual(str, "instagram")) {
                return kotlin.text.p.k1(str2, "facebook.com", "instagram.com");
            }
        }
        return str2;
    }

    public static final boolean f(Context context) {
        A0.R();
        return context.getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).getBoolean("limitEventUsage", false);
    }

    public static final synchronized boolean g() {
        boolean z5;
        synchronized (o.class) {
            z5 = f58446r;
        }
        return z5;
    }

    public static final void h(Context context) {
        if (context == null) {
            return;
        }
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            Intrinsics.c(applicationInfo, "try {\n          context.packageManager.getApplicationInfo(\n              context.packageName, PackageManager.GET_META_DATA)\n        } catch (e: PackageManager.NameNotFoundException) {\n          return\n        }");
            if (applicationInfo.metaData == null) {
                return;
            }
            if (f58433c == null) {
                Object obj = applicationInfo.metaData.get("com.facebook.sdk.ApplicationId");
                if (obj instanceof String) {
                    String str = (String) obj;
                    Locale ROOT = Locale.ROOT;
                    Intrinsics.c(ROOT, "ROOT");
                    String lowerCase = str.toLowerCase(ROOT);
                    Intrinsics.c(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
                    if (kotlin.text.p.m1(lowerCase, "fb", false)) {
                        String substring = str.substring(2);
                        Intrinsics.c(substring, "(this as java.lang.String).substring(startIndex)");
                        f58433c = substring;
                    } else {
                        f58433c = str;
                    }
                } else if (obj instanceof Number) {
                    throw new i("App Ids cannot be directly placed in the manifest.They must be prefixed by 'fb' or be placed in the string resource file.");
                }
            }
            if (f58434d == null) {
                f58434d = applicationInfo.metaData.getString("com.facebook.sdk.ApplicationName");
            }
            if (f58435e == null) {
                f58435e = applicationInfo.metaData.getString("com.facebook.sdk.ClientToken");
            }
            if (f58438h == 64206) {
                f58438h = applicationInfo.metaData.getInt("com.facebook.sdk.CallbackOffset", 64206);
            }
            if (f58436f == null) {
                f58436f = Boolean.valueOf(applicationInfo.metaData.getBoolean("com.facebook.sdk.CodelessDebugLogEnabled", false));
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0026 A[Catch: all -> 0x0077, TRY_ENTER, TryCatch #1 {all -> 0x0077, blocks: (B:4:0x0003, B:9:0x000d, B:11:0x0017, B:13:0x001e, B:15:0x0026, B:16:0x002b, B:18:0x0036, B:19:0x003b, B:21:0x004d, B:23:0x0054, B:25:0x005a, B:27:0x005e, B:29:0x0064, B:31:0x0074, B:32:0x007a, B:34:0x007e, B:36:0x0082, B:38:0x0088, B:40:0x008e, B:41:0x0096, B:42:0x009b, B:43:0x009c, B:46:0x00b6, B:48:0x00bc, B:51:0x00df, B:54:0x00c1, B:55:0x014e, B:56:0x0153, B:57:0x00a9, B:58:0x0154, B:59:0x0159, B:60:0x015a, B:61:0x0161, B:62:0x0162, B:63:0x0169, B:64:0x016a, B:65:0x016f), top: B:3:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0036 A[Catch: all -> 0x0077, TryCatch #1 {all -> 0x0077, blocks: (B:4:0x0003, B:9:0x000d, B:11:0x0017, B:13:0x001e, B:15:0x0026, B:16:0x002b, B:18:0x0036, B:19:0x003b, B:21:0x004d, B:23:0x0054, B:25:0x005a, B:27:0x005e, B:29:0x0064, B:31:0x0074, B:32:0x007a, B:34:0x007e, B:36:0x0082, B:38:0x0088, B:40:0x008e, B:41:0x0096, B:42:0x009b, B:43:0x009c, B:46:0x00b6, B:48:0x00bc, B:51:0x00df, B:54:0x00c1, B:55:0x014e, B:56:0x0153, B:57:0x00a9, B:58:0x0154, B:59:0x0159, B:60:0x015a, B:61:0x0161, B:62:0x0162, B:63:0x0169, B:64:0x016a, B:65:0x016f), top: B:3:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x004d A[Catch: all -> 0x0077, TryCatch #1 {all -> 0x0077, blocks: (B:4:0x0003, B:9:0x000d, B:11:0x0017, B:13:0x001e, B:15:0x0026, B:16:0x002b, B:18:0x0036, B:19:0x003b, B:21:0x004d, B:23:0x0054, B:25:0x005a, B:27:0x005e, B:29:0x0064, B:31:0x0074, B:32:0x007a, B:34:0x007e, B:36:0x0082, B:38:0x0088, B:40:0x008e, B:41:0x0096, B:42:0x009b, B:43:0x009c, B:46:0x00b6, B:48:0x00bc, B:51:0x00df, B:54:0x00c1, B:55:0x014e, B:56:0x0153, B:57:0x00a9, B:58:0x0154, B:59:0x0159, B:60:0x015a, B:61:0x0161, B:62:0x0162, B:63:0x0169, B:64:0x016a, B:65:0x016f), top: B:3:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x016a A[Catch: all -> 0x0077, TryCatch #1 {all -> 0x0077, blocks: (B:4:0x0003, B:9:0x000d, B:11:0x0017, B:13:0x001e, B:15:0x0026, B:16:0x002b, B:18:0x0036, B:19:0x003b, B:21:0x004d, B:23:0x0054, B:25:0x005a, B:27:0x005e, B:29:0x0064, B:31:0x0074, B:32:0x007a, B:34:0x007e, B:36:0x0082, B:38:0x0088, B:40:0x008e, B:41:0x0096, B:42:0x009b, B:43:0x009c, B:46:0x00b6, B:48:0x00bc, B:51:0x00df, B:54:0x00c1, B:55:0x014e, B:56:0x0153, B:57:0x00a9, B:58:0x0154, B:59:0x0159, B:60:0x015a, B:61:0x0161, B:62:0x0162, B:63:0x0169, B:64:0x016a, B:65:0x016f), top: B:3:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final synchronized void i(android.content.Context r7) {
        /*
            Method dump skipped, instructions count: 370
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ya.o.i(android.content.Context):void");
    }
}
