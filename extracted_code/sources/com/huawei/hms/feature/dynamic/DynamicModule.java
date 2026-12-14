package com.huawei.hms.feature.dynamic;

import A.B;
import Rh.C;
import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.text.TextUtils;
import com.huawei.hms.common.util.FileUtils;
import com.huawei.hms.common.util.Logger;
import com.huawei.hms.feature.dynamic.IDynamicInstall;
import com.huawei.hms.feature.dynamic.IDynamicLoader;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* loaded from: classes4.dex */
public class DynamicModule {
    public static final int MODULE_INTER_ERROR = 3;
    public static final int MODULE_NEED_UPDATE = 2;
    public static final int MODULE_NORMAL = 0;
    public static final int MODULE_NOT_EXIST = 1;
    public static final int MODULE_NOT_PRESET_HSF = 5;
    public static final int MODULE_NOT_READY = 4;

    /* renamed from: b, reason: collision with root package name */
    private static final int f33931b = 256;

    /* renamed from: c, reason: collision with root package name */
    private static final int f33932c = -100;

    /* renamed from: h, reason: collision with root package name */
    private static final String f33937h = "com.huawei.hms.min_api_level:dynamic-api:huawei_module_dynamicloader";

    /* renamed from: i, reason: collision with root package name */
    private static final String f33938i = "com.huawei.hms.kit.api_level:huawei_module_dynamicloader";

    /* renamed from: j, reason: collision with root package name */
    private static final int f33939j = -1;

    /* renamed from: k, reason: collision with root package name */
    private static int f33940k = 0;

    /* renamed from: l, reason: collision with root package name */
    private static final int f33941l = 1;
    private static final int m = 2;
    private static int n;

    /* renamed from: q, reason: collision with root package name */
    private Context f33944q;
    public static final VersionPolicy PREFER_REMOTE = new com.huawei.hms.feature.dynamic.e.e();
    public static final VersionPolicy PREFER_HIGHEST_OR_LOCAL_VERSION = new com.huawei.hms.feature.dynamic.e.c();
    public static final VersionPolicy PREFER_HIGHEST_OR_REMOTE_VERSION = new com.huawei.hms.feature.dynamic.e.d();
    public static final VersionPolicy PREFER_HIGHEST_OR_LOCAL_VERSION_NO_FORCE_STAGING = new com.huawei.hms.feature.dynamic.e.e();

    /* renamed from: a, reason: collision with root package name */
    private static final String f33930a = "DynamicModule";

    /* renamed from: d, reason: collision with root package name */
    private static final ThreadLocal<HashMap<String, Boolean>> f33933d = new ThreadLocal<>();

    /* renamed from: e, reason: collision with root package name */
    private static final ThreadLocal<HashMap<String, String>> f33934e = new ThreadLocal<>();

    /* renamed from: f, reason: collision with root package name */
    private static final ThreadLocal<HashMap<String, IDynamicLoader>> f33935f = new ThreadLocal<>();

    /* renamed from: g, reason: collision with root package name */
    private static final ThreadLocal<HashMap<String, ClassLoader>> f33936g = new ThreadLocal<>();

    /* renamed from: o, reason: collision with root package name */
    private static HashMap<String, Boolean> f33942o = new HashMap<>();

    /* renamed from: p, reason: collision with root package name */
    private static HashMap<String, Boolean> f33943p = new HashMap<>();

    public static class DynamicLoaderClassLoader {

        /* renamed from: a, reason: collision with root package name */
        private static HashMap<String, ClassLoader> f33945a = new HashMap<>();

        public static ClassLoader getsClassLoader(String str) {
            return f33945a.get(str);
        }

        public static void setsClassLoader(String str, ClassLoader classLoader) {
            f33945a.put(str, classLoader);
        }
    }

    public static class LoadingException extends Exception {

        /* renamed from: a, reason: collision with root package name */
        private Bundle f33946a;

        public LoadingException(String str) {
            super(str);
        }

        public Bundle getBundle() {
            return this.f33946a;
        }

        public LoadingException(String str, Bundle bundle) {
            super(str);
            this.f33946a = bundle;
        }
    }

    public interface VersionPolicy {
        Bundle getModuleInfo(Context context, String str) throws LoadingException;
    }

    public class a extends HashMap<String, ClassLoader> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f33947a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ ClassLoader f33948b;

        public a(String str, ClassLoader classLoader) {
            this.f33947a = str;
            this.f33948b = classLoader;
            put(str, classLoader);
        }
    }

    public class b extends HashMap<String, ClassLoader> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f33949a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ ClassLoader f33950b;

        public b(String str, ClassLoader classLoader) {
            this.f33949a = str;
            this.f33950b = classLoader;
            put(str, classLoader);
        }
    }

    public class c implements Callable<Bundle> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Context f33951a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Bundle f33952b;

        public c(Context context, Bundle bundle) {
            this.f33951a = context;
            this.f33952b = bundle;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Bundle call() {
            try {
                return DynamicModule.queryHMSModuleBundle(this.f33951a, com.huawei.hms.feature.dynamic.b.f33994e, this.f33952b);
            } catch (Exception e10) {
                Logger.w(DynamicModule.f33930a, "Query provider error.", e10);
                return new Bundle();
            }
        }
    }

    public class d extends HashMap<String, Boolean> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f33953a;

        public d(String str) {
            this.f33953a = str;
            put(str, Boolean.TRUE);
        }
    }

    public class e extends HashMap<String, String> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f33954a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f33955b;

        public e(String str, String str2) {
            this.f33954a = str;
            this.f33955b = str2;
            put(str, str2);
        }
    }

    public class f extends HashMap<String, IDynamicLoader> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f33956a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ IBinder f33957b;

        public f(String str, IBinder iBinder) {
            this.f33956a = str;
            this.f33957b = iBinder;
            put(str, IDynamicLoader.Stub.asInterface(iBinder));
        }
    }

    public static class g extends Exception {
        private g(String str) {
            super(str);
        }

        public /* synthetic */ g(String str, a aVar) {
            this(str);
        }
    }

    private DynamicModule(Context context) {
        this.f33944q = context;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0088 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static int a(android.content.Context r10, java.lang.String r11, android.os.Bundle r12) throws com.huawei.hms.feature.dynamic.DynamicModule.LoadingException {
        /*
            Method dump skipped, instructions count: 285
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.feature.dynamic.DynamicModule.a(android.content.Context, java.lang.String, android.os.Bundle):int");
    }

    private static Bundle b(Context context, String str) throws LoadingException {
        boolean z5 = false;
        try {
            try {
                Class<?> a2 = a(context);
                Method declaredMethod = a2.getDeclaredMethod("getsClassLoader", String.class);
                Method declaredMethod2 = a2.getDeclaredMethod("setsClassLoader", String.class, ClassLoader.class);
                ClassLoader classLoader = (ClassLoader) declaredMethod.invoke(null, str);
                if (classLoader == null) {
                    try {
                        String str2 = f33930a;
                        Logger.i(str2, "No available cached loader, query remote.");
                        Bundle d7 = d(context, str);
                        synchronized (DynamicModule.class) {
                            try {
                                HashMap<String, String> hashMap = f33934e.get();
                                Objects.requireNonNull(hashMap);
                                String str3 = hashMap.get(str);
                                if (TextUtils.isEmpty(str3)) {
                                    return d7;
                                }
                                if (!com.huawei.hms.feature.dynamic.f.c.a(context, str3)) {
                                    Logger.w(str2, "The loaderPath is invalid.");
                                    throw new LoadingException("getHMSModuleInfo: checkPathValidity failed.");
                                }
                                com.huawei.hms.feature.dynamic.e.a aVar = new com.huawei.hms.feature.dynamic.e.a(str3, ClassLoader.getSystemClassLoader());
                                a(str, aVar);
                                declaredMethod2.invoke(null, str, aVar);
                                f33933d.set(new d(str));
                                return d7;
                            } finally {
                            }
                        }
                    } catch (g unused) {
                    }
                } else if (classLoader != ClassLoader.getSystemClassLoader()) {
                    Logger.i(f33930a, "Cached loader is available, ready to use it.");
                    try {
                        a(str, classLoader);
                    } catch (LoadingException e10) {
                        Logger.w(f33930a, "Get loader interface failed.", e10);
                    }
                    z5 = true;
                }
            } catch (LoadingException e11) {
                throw e11;
            }
        } catch (Exception e12) {
            Logger.w(f33930a, "failed to load.", e12);
        }
        HashMap<String, Boolean> hashMap2 = new HashMap<>();
        hashMap2.put(str, Boolean.valueOf(z5));
        f33933d.set(hashMap2);
        return new Bundle();
    }

    private static int c(Context context) {
        Bundle bundle;
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            if (applicationInfo != null && (bundle = applicationInfo.metaData) != null) {
                return bundle.getInt(f33937h, -1);
            }
            Logger.w(f33930a, "applicationInfo or metaData is null.");
            return -1;
        } catch (Throwable unused) {
            Logger.w(f33930a, "failed to getLoaderMinApiLevel.");
            return -1;
        }
    }

    private static Bundle d(Context context, String str) throws LoadingException, g {
        try {
            Bundle queryHMSModuleBundle = queryHMSModuleBundle(context, str);
            String string = queryHMSModuleBundle.getString(com.huawei.hms.feature.dynamic.b.f34005r);
            if (!TextUtils.isEmpty(string) && new File(string).exists()) {
                f33934e.set(new e(str, string));
                Logger.i(f33930a, "Query remote version by module name:" + str + " success.");
                return queryHMSModuleBundle;
            }
            Logger.w(f33930a, "The loader_path:" + string + " in query bundle is not available,change the module version to:-100");
            queryHMSModuleBundle.putInt(com.huawei.hms.feature.dynamic.b.f34000k, f33932c);
            return queryHMSModuleBundle;
        } catch (LoadingException e10) {
            throw e10;
        } catch (Exception unused) {
            throw new g("failed to Query remote version.", null);
        }
    }

    public static void enable3rdPhone(String str, boolean z5) {
        f33942o.put(str, Boolean.valueOf(z5));
    }

    public static void enableLowEMUI(String str, boolean z5) {
        f33943p.put(str, Boolean.valueOf(z5));
    }

    public static Set<String> getInstalledModuleInfo() {
        return com.huawei.hms.feature.dynamic.d.a().f34020c;
    }

    public static Bundle getLocalModuleInfo(Context context, String str) {
        int localVersion = getLocalVersion(context, str);
        Bundle bundle = new Bundle();
        bundle.putString(com.huawei.hms.feature.dynamic.b.f33999j, str);
        bundle.putInt(com.huawei.hms.feature.dynamic.b.f34001l, localVersion);
        return bundle;
    }

    public static int getLocalVersion(Context context, String str) {
        if (context == null || str.length() == 0 || str.length() > f33931b) {
            Logger.e(f33930a, "Invalid context or moduleName.");
            return 0;
        }
        try {
            String str2 = "com.huawei.hms.feature.dynamic.descriptors." + str + ".ModuleDescriptor";
            if (context.getApplicationContext() != null) {
                context = context.getApplicationContext();
            }
            return context.getClassLoader().loadClass(str2).getDeclaredField("MODULE_VERSION").getInt(null);
        } catch (ClassNotFoundException unused) {
            Logger.w(f33930a, "Cannot find the class of module descriptor for ".concat(str));
            return 0;
        } catch (Exception e10) {
            Logger.w(f33930a, "Get local module info failed.", e10);
            return 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.os.Bundle getRemoteModuleInfo(android.content.Context r4, java.lang.String r5) throws com.huawei.hms.feature.dynamic.DynamicModule.LoadingException {
        /*
            java.lang.Class<com.huawei.hms.feature.dynamic.DynamicModule> r0 = com.huawei.hms.feature.dynamic.DynamicModule.class
            monitor-enter(r0)     // Catch: java.lang.Exception -> L52 com.huawei.hms.feature.dynamic.DynamicModule.LoadingException -> L7d
            java.lang.ThreadLocal<java.util.HashMap<java.lang.String, java.lang.Boolean>> r1 = com.huawei.hms.feature.dynamic.DynamicModule.f33933d     // Catch: java.lang.Throwable -> L2a
            java.lang.Object r2 = r1.get()     // Catch: java.lang.Throwable -> L2a
            if (r2 == 0) goto L2c
            java.lang.Object r2 = r1.get()     // Catch: java.lang.Throwable -> L2a
            java.util.HashMap r2 = (java.util.HashMap) r2     // Catch: java.lang.Throwable -> L2a
            java.lang.Object r2 = r2.get(r5)     // Catch: java.lang.Throwable -> L2a
            if (r2 == 0) goto L2c
            java.lang.Object r2 = r1.get()     // Catch: java.lang.Throwable -> L2a
            java.util.HashMap r2 = (java.util.HashMap) r2     // Catch: java.lang.Throwable -> L2a
            java.lang.Object r2 = r2.get(r5)     // Catch: java.lang.Throwable -> L2a
            java.lang.Boolean r2 = (java.lang.Boolean) r2     // Catch: java.lang.Throwable -> L2a
            boolean r2 = r2.booleanValue()     // Catch: java.lang.Throwable -> L2a
            if (r2 != 0) goto L3a
            goto L2c
        L2a:
            r4 = move-exception
            goto L5d
        L2c:
            android.os.Bundle r2 = b(r4, r5)     // Catch: java.lang.Throwable -> L2a
            java.lang.String r3 = "module_version"
            int r3 = r2.getInt(r3)     // Catch: java.lang.Throwable -> L2a
            if (r3 <= 0) goto L3a
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L2a
            return r2
        L3a:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L2a
            java.lang.Object r0 = r1.get()     // Catch: java.lang.Exception -> L52 com.huawei.hms.feature.dynamic.DynamicModule.LoadingException -> L7d
            java.util.HashMap r0 = (java.util.HashMap) r0     // Catch: java.lang.Exception -> L52 com.huawei.hms.feature.dynamic.DynamicModule.LoadingException -> L7d
            java.lang.Object r0 = r0.get(r5)     // Catch: java.lang.Exception -> L52 com.huawei.hms.feature.dynamic.DynamicModule.LoadingException -> L7d
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch: java.lang.Exception -> L52 com.huawei.hms.feature.dynamic.DynamicModule.LoadingException -> L7d
            boolean r0 = r0.booleanValue()     // Catch: java.lang.Exception -> L52 com.huawei.hms.feature.dynamic.DynamicModule.LoadingException -> L7d
            if (r0 == 0) goto L77
            android.os.Bundle r4 = d(r4, r5)     // Catch: java.lang.Exception -> L52 com.huawei.hms.feature.dynamic.DynamicModule.g -> L54 com.huawei.hms.feature.dynamic.DynamicModule.LoadingException -> L7d
            return r4
        L52:
            r4 = move-exception
            goto L5f
        L54:
            r4 = move-exception
            java.lang.String r0 = com.huawei.hms.feature.dynamic.DynamicModule.f33930a     // Catch: java.lang.Exception -> L52 com.huawei.hms.feature.dynamic.DynamicModule.LoadingException -> L7d
            java.lang.String r1 = "Query remote module info in HMS failed."
            com.huawei.hms.common.util.Logger.w(r0, r1, r4)     // Catch: java.lang.Exception -> L52 com.huawei.hms.feature.dynamic.DynamicModule.LoadingException -> L7d
            goto L77
        L5d:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L2a
            throw r4     // Catch: java.lang.Exception -> L52 com.huawei.hms.feature.dynamic.DynamicModule.LoadingException -> L7d
        L5f:
            java.lang.String r0 = com.huawei.hms.feature.dynamic.DynamicModule.f33930a
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Get remote module info for "
            r1.<init>(r2)
            r1.append(r5)
            java.lang.String r5 = " failed."
            r1.append(r5)
            java.lang.String r5 = r1.toString()
            com.huawei.hms.common.util.Logger.w(r0, r5, r4)
        L77:
            android.os.Bundle r4 = new android.os.Bundle
            r4.<init>()
            return r4
        L7d:
            r4 = move-exception
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.feature.dynamic.DynamicModule.getRemoteModuleInfo(android.content.Context, java.lang.String):android.os.Bundle");
    }

    public static int getRemoteVersion(Context context, String str) throws LoadingException {
        try {
            Bundle d7 = d(context, str);
            if (d7 != null && !d7.isEmpty()) {
                return d7.getInt(com.huawei.hms.feature.dynamic.b.f34000k);
            }
            Logger.w(f33930a, "Query remote module:" + str + " info failed.");
            throw new LoadingException("Query remote module info failed: null or empty.");
        } catch (g e10) {
            Logger.w(f33930a, "Query remote module:" + str + " exception:" + e10);
            return 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void install(android.content.Context r3, int r4) {
        /*
            java.lang.String r0 = "Query HMS provider timeOut is set to:"
            java.lang.String r1 = com.huawei.hms.feature.dynamic.DynamicModule.f33930a
            java.lang.String r2 = "dynamic-api version: 10025300"
            com.huawei.hms.common.util.Logger.i(r1, r2)
            if (r3 != 0) goto L11
            java.lang.String r3 = "The input context is null."
            com.huawei.hms.common.util.Logger.e(r1, r3)
            return
        L11:
            com.huawei.hms.feature.dynamic.DynamicModule.n = r4     // Catch: java.lang.NullPointerException -> L4b android.os.RemoteException -> L4d com.huawei.hms.feature.dynamic.DynamicModule.LoadingException -> L4f
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.NullPointerException -> L4b android.os.RemoteException -> L4d com.huawei.hms.feature.dynamic.DynamicModule.LoadingException -> L4f
            r4.<init>(r0)     // Catch: java.lang.NullPointerException -> L4b android.os.RemoteException -> L4d com.huawei.hms.feature.dynamic.DynamicModule.LoadingException -> L4f
            int r0 = com.huawei.hms.feature.dynamic.DynamicModule.n     // Catch: java.lang.NullPointerException -> L4b android.os.RemoteException -> L4d com.huawei.hms.feature.dynamic.DynamicModule.LoadingException -> L4f
            r4.append(r0)     // Catch: java.lang.NullPointerException -> L4b android.os.RemoteException -> L4d com.huawei.hms.feature.dynamic.DynamicModule.LoadingException -> L4f
            java.lang.String r0 = " ms."
            r4.append(r0)     // Catch: java.lang.NullPointerException -> L4b android.os.RemoteException -> L4d com.huawei.hms.feature.dynamic.DynamicModule.LoadingException -> L4f
            java.lang.String r4 = r4.toString()     // Catch: java.lang.NullPointerException -> L4b android.os.RemoteException -> L4d com.huawei.hms.feature.dynamic.DynamicModule.LoadingException -> L4f
            com.huawei.hms.common.util.Logger.i(r1, r4)     // Catch: java.lang.NullPointerException -> L4b android.os.RemoteException -> L4d com.huawei.hms.feature.dynamic.DynamicModule.LoadingException -> L4f
            com.huawei.hms.feature.dynamic.IDynamicInstall r4 = b(r3)     // Catch: java.lang.NullPointerException -> L4b android.os.RemoteException -> L4d com.huawei.hms.feature.dynamic.DynamicModule.LoadingException -> L4f
            if (r4 == 0) goto L59
            com.huawei.hms.feature.dynamic.IObjectWrapper r0 = com.huawei.hms.feature.dynamic.ObjectWrapper.wrap(r3)     // Catch: java.lang.NullPointerException -> L4b android.os.RemoteException -> L4d com.huawei.hms.feature.dynamic.DynamicModule.LoadingException -> L4f
            android.os.Bundle r2 = new android.os.Bundle     // Catch: java.lang.NullPointerException -> L4b android.os.RemoteException -> L4d com.huawei.hms.feature.dynamic.DynamicModule.LoadingException -> L4f
            r2.<init>()     // Catch: java.lang.NullPointerException -> L4b android.os.RemoteException -> L4d com.huawei.hms.feature.dynamic.DynamicModule.LoadingException -> L4f
            android.os.Bundle r4 = r4.install(r0, r2)     // Catch: java.lang.NullPointerException -> L4b android.os.RemoteException -> L4d com.huawei.hms.feature.dynamic.DynamicModule.LoadingException -> L4f
            if (r4 == 0) goto L51
            com.huawei.hms.feature.dynamic.d r0 = com.huawei.hms.feature.dynamic.d.a()     // Catch: java.lang.NullPointerException -> L4b android.os.RemoteException -> L4d com.huawei.hms.feature.dynamic.DynamicModule.LoadingException -> L4f
            r0.a(r4)     // Catch: java.lang.NullPointerException -> L4b android.os.RemoteException -> L4d com.huawei.hms.feature.dynamic.DynamicModule.LoadingException -> L4f
            java.lang.String r4 = "Install module success."
            com.huawei.hms.common.util.Logger.i(r1, r4)     // Catch: java.lang.NullPointerException -> L4b android.os.RemoteException -> L4d com.huawei.hms.feature.dynamic.DynamicModule.LoadingException -> L4f
            return
        L4b:
            r4 = move-exception
            goto L61
        L4d:
            r4 = move-exception
            goto L61
        L4f:
            r4 = move-exception
            goto L61
        L51:
            com.huawei.hms.feature.dynamic.DynamicModule$LoadingException r4 = new com.huawei.hms.feature.dynamic.DynamicModule$LoadingException     // Catch: java.lang.NullPointerException -> L4b android.os.RemoteException -> L4d com.huawei.hms.feature.dynamic.DynamicModule.LoadingException -> L4f
            java.lang.String r0 = "Get install info failed: moduleBundle is null."
            r4.<init>(r0)     // Catch: java.lang.NullPointerException -> L4b android.os.RemoteException -> L4d com.huawei.hms.feature.dynamic.DynamicModule.LoadingException -> L4f
            throw r4     // Catch: java.lang.NullPointerException -> L4b android.os.RemoteException -> L4d com.huawei.hms.feature.dynamic.DynamicModule.LoadingException -> L4f
        L59:
            com.huawei.hms.feature.dynamic.DynamicModule$LoadingException r4 = new com.huawei.hms.feature.dynamic.DynamicModule$LoadingException     // Catch: java.lang.NullPointerException -> L4b android.os.RemoteException -> L4d com.huawei.hms.feature.dynamic.DynamicModule.LoadingException -> L4f
            java.lang.String r0 = "Get dynamicInstaller failed."
            r4.<init>(r0)     // Catch: java.lang.NullPointerException -> L4b android.os.RemoteException -> L4d com.huawei.hms.feature.dynamic.DynamicModule.LoadingException -> L4f
            throw r4     // Catch: java.lang.NullPointerException -> L4b android.os.RemoteException -> L4d com.huawei.hms.feature.dynamic.DynamicModule.LoadingException -> L4f
        L61:
            int r0 = com.huawei.hms.feature.dynamic.DynamicModule.f33940k
            r1 = 2
            if (r0 == r1) goto Laa
            java.lang.String r0 = "huawei_module_dynamicloader"
            int r0 = getLocalVersion(r3, r0)
            if (r0 <= 0) goto Laa
            java.lang.String r4 = com.huawei.hms.feature.dynamic.DynamicModule.f33930a
            java.lang.String r0 = "Ready to use local loader-fallback to retry:"
            com.huawei.hms.common.util.Logger.i(r4, r0)
            com.huawei.hms.feature.dynamic.IDynamicInstall r0 = d(r3)     // Catch: java.lang.NullPointerException -> L9d android.os.RemoteException -> L9f com.huawei.hms.feature.dynamic.DynamicModule.LoadingException -> La1
            com.huawei.hms.feature.dynamic.IObjectWrapper r3 = com.huawei.hms.feature.dynamic.ObjectWrapper.wrap(r3)     // Catch: java.lang.NullPointerException -> L9d android.os.RemoteException -> L9f com.huawei.hms.feature.dynamic.DynamicModule.LoadingException -> La1
            android.os.Bundle r1 = new android.os.Bundle     // Catch: java.lang.NullPointerException -> L9d android.os.RemoteException -> L9f com.huawei.hms.feature.dynamic.DynamicModule.LoadingException -> La1
            r1.<init>()     // Catch: java.lang.NullPointerException -> L9d android.os.RemoteException -> L9f com.huawei.hms.feature.dynamic.DynamicModule.LoadingException -> La1
            android.os.Bundle r3 = r0.install(r3, r1)     // Catch: java.lang.NullPointerException -> L9d android.os.RemoteException -> L9f com.huawei.hms.feature.dynamic.DynamicModule.LoadingException -> La1
            if (r3 == 0) goto L95
            com.huawei.hms.feature.dynamic.d r0 = com.huawei.hms.feature.dynamic.d.a()     // Catch: java.lang.NullPointerException -> L9d android.os.RemoteException -> L9f com.huawei.hms.feature.dynamic.DynamicModule.LoadingException -> La1
            r0.a(r3)     // Catch: java.lang.NullPointerException -> L9d android.os.RemoteException -> L9f com.huawei.hms.feature.dynamic.DynamicModule.LoadingException -> La1
            java.lang.String r3 = "Retry install module with local loader-fallback success."
            com.huawei.hms.common.util.Logger.i(r4, r3)     // Catch: java.lang.NullPointerException -> L9d android.os.RemoteException -> L9f com.huawei.hms.feature.dynamic.DynamicModule.LoadingException -> La1
            goto Lb1
        L95:
            com.huawei.hms.feature.dynamic.DynamicModule$LoadingException r3 = new com.huawei.hms.feature.dynamic.DynamicModule$LoadingException     // Catch: java.lang.NullPointerException -> L9d android.os.RemoteException -> L9f com.huawei.hms.feature.dynamic.DynamicModule.LoadingException -> La1
            java.lang.String r4 = "Retry: get install info failed: moduleBundle is null."
            r3.<init>(r4)     // Catch: java.lang.NullPointerException -> L9d android.os.RemoteException -> L9f com.huawei.hms.feature.dynamic.DynamicModule.LoadingException -> La1
            throw r3     // Catch: java.lang.NullPointerException -> L9d android.os.RemoteException -> L9f com.huawei.hms.feature.dynamic.DynamicModule.LoadingException -> La1
        L9d:
            r3 = move-exception
            goto La2
        L9f:
            r3 = move-exception
            goto La2
        La1:
            r3 = move-exception
        La2:
            java.lang.String r4 = com.huawei.hms.feature.dynamic.DynamicModule.f33930a
            java.lang.String r0 = "Retry failed with local loader-fallback."
            com.huawei.hms.common.util.Logger.w(r4, r0, r3)
            goto Lb1
        Laa:
            java.lang.String r3 = com.huawei.hms.feature.dynamic.DynamicModule.f33930a
            java.lang.String r0 = "Install module failed."
            com.huawei.hms.common.util.Logger.w(r3, r0, r4)
        Lb1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.feature.dynamic.DynamicModule.install(android.content.Context, int):void");
    }

    public static DynamicModule load(Context context, VersionPolicy versionPolicy, String str) throws LoadingException {
        return b(context, versionPolicy, str, new Bundle());
    }

    public static DynamicModule loadV2(Context context, VersionPolicy versionPolicy, String str) throws LoadingException {
        Bundle bundle = new Bundle();
        bundle.putString(com.huawei.hms.feature.dynamic.b.f34006s, com.huawei.hms.feature.dynamic.b.f34007t);
        return b(context, versionPolicy, str, bundle);
    }

    public static DynamicModule loadV3(Context context, VersionPolicy versionPolicy, String str) throws LoadingException {
        return loadV3(context, versionPolicy, str, new Bundle());
    }

    public static Bundle queryHMSModuleBundle(Context context, String str) throws LoadingException, g {
        return queryHMSModuleBundle(context, str, null);
    }

    public final Context getModuleContext() {
        return this.f33944q;
    }

    private static int a(Bundle bundle) {
        if (bundle.containsKey(f33937h)) {
            return bundle.getInt(f33937h, -1);
        }
        return -1;
    }

    private static DynamicModule b(Context context, VersionPolicy versionPolicy, String str, Bundle bundle) throws LoadingException {
        String str2 = f33930a;
        Logger.i(str2, "dynamic-api version: 10025300");
        a(context, versionPolicy, str, bundle);
        try {
            int a2 = a(context, str, bundle);
            if (a2 >= 10015300) {
                Logger.i(str2, "Load start in new-version-policy.");
                return a(context, str, versionPolicy, bundle);
            }
            if (a2 <= 0) {
                throw new LoadingException("Cannot find a valid dynamicLoader in HMS and local.");
            }
            Logger.i(str2, "Load start in old-version-policy.");
            return a(context, str, versionPolicy);
        } catch (LoadingException e10) {
            throw e10;
        } catch (Exception e11) {
            Logger.e(f33930a, "Other exception:" + e11);
            throw new LoadingException("Load failed.");
        }
    }

    private static int c(Context context, String str) {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        try {
            PackageInfo packageArchiveInfo = context.getPackageManager().getPackageArchiveInfo(str, 128);
            if (packageArchiveInfo != null && (applicationInfo = packageArchiveInfo.applicationInfo) != null && (bundle = applicationInfo.metaData) != null) {
                return bundle.getInt(f33938i, -1);
            }
            Logger.w(f33930a, "packageInfo or applicationInfo or metaData is null.");
            return -1;
        } catch (Throwable th2) {
            Logger.w(f33930a, "failed to getLoaderApiLevel: " + th2.getMessage());
            return -1;
        }
    }

    private static IDynamicInstall d(Context context) throws LoadingException {
        try {
            return (IDynamicInstall) context.getClassLoader().loadClass(com.huawei.hms.feature.dynamic.b.f33996g).newInstance();
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException e10) {
            throw new LoadingException("getLocalLoaderFallback: failed to instantiate dynamic loader: " + e10.getMessage());
        }
    }

    public static DynamicModule loadV3(Context context, VersionPolicy versionPolicy, String str, Bundle bundle) throws LoadingException {
        bundle.putString(com.huawei.hms.feature.dynamic.b.f34006s, com.huawei.hms.feature.dynamic.b.u);
        return b(context, versionPolicy, str, bundle);
    }

    public static Bundle queryHMSModuleBundle(Context context, String str, Bundle bundle) throws LoadingException, g {
        a aVar = null;
        try {
            if (!com.huawei.hms.feature.dynamic.f.c.a(context)) {
                Logger.w(f33930a, "No valid HMS Core in this device.");
                throw new g("HMS Core is not installed.", aVar);
            }
            ContentResolver contentResolver = context.getContentResolver();
            if (contentResolver == null) {
                throw new g("Query remote version failed: null contentResolver.", aVar);
            }
            Bundle call = contentResolver.call(Uri.parse(com.huawei.hms.feature.dynamic.b.f33990a), str, (String) null, bundle);
            if (call == null) {
                Logger.w(f33930a, "Failed to get bundle info:null.");
                throw new g("Query remote version failed: null bundle info.", aVar);
            }
            int i10 = call.getInt(com.huawei.hms.feature.dynamic.b.f33997h);
            String string = call.getString(com.huawei.hms.feature.dynamic.b.f34005r);
            String str2 = f33930a;
            Logger.i(str2, "bundle info: errorCode:" + i10 + ", moduleVersion:" + call.getInt(com.huawei.hms.feature.dynamic.b.f34000k) + ", modulePath:" + call.getString(com.huawei.hms.feature.dynamic.b.n) + ", loader_version:" + call.getInt(com.huawei.hms.feature.dynamic.b.f34004q) + ", loaderPath:" + string + ", armeabiType:" + call.getInt(com.huawei.hms.feature.dynamic.b.f34008v));
            if (i10 == 0) {
                return call;
            }
            Logger.w(str2, "Failed to get " + str + " bundle info, errcode:" + i10);
            throw new LoadingException("Query " + str + " unavailable, errorCode:" + i10, call);
        } catch (LoadingException e10) {
            throw e10;
        } catch (Exception unused) {
            throw new g(B.m("failed to get :", str, " info from HMS Core."), aVar);
        }
    }

    private static int a(VersionPolicy versionPolicy) {
        if (versionPolicy instanceof com.huawei.hms.feature.dynamic.e.e) {
            return 1;
        }
        if (versionPolicy instanceof com.huawei.hms.feature.dynamic.e.d) {
            return 2;
        }
        return versionPolicy instanceof com.huawei.hms.feature.dynamic.e.c ? 3 : 0;
    }

    private static DynamicModule b(Context context, String str, Bundle bundle) throws LoadingException {
        ClassLoader classLoader;
        synchronized (DynamicModule.class) {
            try {
                ThreadLocal<HashMap<String, ClassLoader>> threadLocal = f33936g;
                if (threadLocal.get() != null && threadLocal.get().get(str) != null) {
                    Logger.i(f33930a, "Cached loader for module is available, ready to use it.");
                    classLoader = threadLocal.get().get(str);
                }
                Logger.i(f33930a, "No available cached loader for module:" + str);
                classLoader = null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        IDynamicLoader a2 = a(context, str, bundle.getString(com.huawei.hms.feature.dynamic.b.f34005r), classLoader);
        if (a2 == null) {
            throw new LoadingException("Failed to get iDynamicLoader: null.");
        }
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        Context a10 = a(context, str, bundle, a2);
        if (a10 != null) {
            return new DynamicModule(a10);
        }
        throw new LoadingException("New version policy: Failed to get module context: null.");
    }

    private static DynamicModule c(Context context, String str, Bundle bundle) throws LoadingException {
        Boolean bool;
        IDynamicLoader iDynamicLoader;
        try {
            synchronized (DynamicModule.class) {
                HashMap<String, Boolean> hashMap = f33933d.get();
                Objects.requireNonNull(hashMap);
                bool = hashMap.get(str);
                HashMap<String, IDynamicLoader> hashMap2 = f33935f.get();
                Objects.requireNonNull(hashMap2);
                iDynamicLoader = hashMap2.get(str);
            }
            if (bool == null || iDynamicLoader == null) {
                throw new LoadingException("The loader for " + str + " was not prepared.");
            }
            if (context.getApplicationContext() != null) {
                context = context.getApplicationContext();
            }
            Context a2 = a(context, str, bundle, iDynamicLoader);
            if (a2 != null) {
                return new DynamicModule(a2);
            }
            throw new LoadingException("Failed to get remote module context: null");
        } catch (LoadingException e10) {
            throw e10;
        } catch (Exception unused) {
            throw new LoadingException("Load Module Error.");
        }
    }

    private static Context a(Context context, String str, Bundle bundle, IDynamicLoader iDynamicLoader) throws LoadingException {
        try {
            IObjectWrapper load = iDynamicLoader.load(ObjectWrapper.wrap(context), str, bundle.getInt(com.huawei.hms.feature.dynamic.b.f34000k), ObjectWrapper.wrap(bundle));
            Object unwrap = ObjectWrapper.unwrap(load);
            if (unwrap == null) {
                Logger.w(f33930a, "Get remote context is null, module:" + str);
                return null;
            }
            if (unwrap instanceof Context) {
                Logger.i(f33930a, "Get context for module:" + str + " success.");
                return (Context) unwrap;
            }
            if (unwrap instanceof Bundle) {
                Logger.i(f33930a, "Get module info bundle for " + str);
                return a(context, str, bundle, iDynamicLoader, (Bundle) unwrap);
            }
            if (unwrap.getClass().getName().equals(LoadingException.class.getName())) {
                Bundle bundle2 = (Bundle) ObjectWrapper.unwrap(load).getClass().getDeclaredMethod("getBundle", null).invoke(ObjectWrapper.unwrap(load), null);
                Logger.w(f33930a, "Successfully get the bundle in exception.");
                throw new LoadingException("Failed to load, please check the bundle in exception.", bundle2);
            }
            Logger.w(f33930a, "Get remote context is null, module:" + str);
            return null;
        } catch (LoadingException e10) {
            throw e10;
        } catch (Exception e11) {
            Logger.w(f33930a, "Failed to get module context for:" + str, e11);
            return null;
        }
    }

    private static IDynamicInstall b(Context context) throws LoadingException {
        int i10;
        String str = null;
        int i11 = 0;
        try {
            Bundle a2 = a(context, (Bundle) null);
            str = a2.getString(com.huawei.hms.feature.dynamic.b.f34005r);
            i10 = a2.getInt(com.huawei.hms.feature.dynamic.b.f34004q);
        } catch (Exception e10) {
            Logger.w(f33930a, "Cannot get remote HMS dynamicLoader.", e10);
            i10 = 0;
        }
        try {
            i11 = getLocalVersion(context, com.huawei.hms.feature.dynamic.b.f33994e);
        } catch (Exception e11) {
            Logger.w(f33930a, "Cannot find local dynamicLoader fallback.", e11);
        }
        String str2 = f33930a;
        Logger.i(str2, "DynamicLoader remoteHMSVersion:" + i10 + ", hmsLoaderPath:" + str + ", localLoaderVersion:" + i11);
        int max = Math.max(i10, i11);
        if (max <= 10009300) {
            Logger.w(str2, "The current version:" + max + " is too low.");
            throw new LoadingException(C.j(max, "The loader version:", " is too low to support HFF."));
        }
        if (i10 <= i11) {
            Logger.i(str2, "Choose local dynamicLoader fallback: ");
            f33940k = 2;
            return d(context);
        }
        Logger.i(str2, "Choose hms dynamicLoader: " + str);
        f33940k = 1;
        return a(context, str);
    }

    private static Context a(Context context, String str, Bundle bundle, IDynamicLoader iDynamicLoader, Bundle bundle2) throws LoadingException {
        Object obj;
        bundle.putInt(com.huawei.hms.feature.dynamic.b.f34009w, 4);
        if (AssetLoadManager.getAssetModuleInfo(context, str).getInt(com.huawei.hms.feature.dynamic.b.m, 0) <= 0) {
            Logger.i(f33930a, "No fallback module in assets.");
            throw new LoadingException("Load exception, please check the bundle in exception.", bundle2);
        }
        try {
            obj = ObjectWrapper.unwrap(iDynamicLoader.load(ObjectWrapper.wrap(context), str, bundle.getInt(com.huawei.hms.feature.dynamic.b.f34000k), ObjectWrapper.wrap(bundle)));
        } catch (RemoteException e10) {
            Logger.w(f33930a, "tryWithAssetsModule RemoteException.", e10);
            obj = null;
        }
        if (!(obj instanceof Context)) {
            Logger.w(f33930a, "tryWithAssetsModule get dynamicContext failed: null or wrong type.");
            throw new LoadingException("Load exception, please check the bundle in exception.", bundle2);
        }
        Logger.i(f33930a, "get dynamic module context for:" + str + " from assets fallback success.");
        return (Context) obj;
    }

    private static Bundle a(Context context, Bundle bundle) throws g {
        a aVar = null;
        try {
            ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor();
            FutureTask futureTask = new FutureTask(new c(context, bundle));
            newSingleThreadExecutor.execute(futureTask);
            Bundle bundle2 = (Bundle) futureTask.get(n, TimeUnit.MILLISECONDS);
            String string = bundle2.getString(com.huawei.hms.feature.dynamic.b.f34005r);
            if (!TextUtils.isEmpty(string) && new File(string).exists()) {
                Logger.i(f33930a, "Query HMS module:huawei_module_dynamicloader info success.");
                return bundle2;
            }
            Logger.w(f33930a, "The loader_path:" + string + " is not available.");
            throw new g("The loader_path in queryBundle is empty or not exist.", aVar);
        } catch (TimeoutException unused) {
            Logger.w(f33930a, "Query hms provider timeout: over " + n + " ms, choose the local loader fallback.");
            return new Bundle();
        } catch (Exception e10) {
            Logger.w(f33930a, "FutureTask: query provider exception.", e10);
            throw new g("failed to get :huawei_module_dynamicloader info.", aVar);
        }
    }

    private static DynamicModule a(Context context, String str, VersionPolicy versionPolicy) throws LoadingException {
        Bundle moduleInfo = versionPolicy.getModuleInfo(context, str);
        if (moduleInfo.getInt(com.huawei.hms.feature.dynamic.b.f34000k) <= 0) {
            if (moduleInfo.getInt(com.huawei.hms.feature.dynamic.b.f34001l) <= 0) {
                throw new LoadingException("Query remote version and local version failed.");
            }
            Logger.i(f33930a, "Remote version is invalid, use local context.");
            return new DynamicModule(context.getApplicationContext());
        }
        try {
            return c(context, str, moduleInfo);
        } catch (LoadingException e10) {
            Logger.w(f33930a, "Failed to load remote module.", e10);
            if (getLocalVersion(context, str) <= 0) {
                throw e10;
            }
            Logger.d(f33930a, "Local module version is valid, use local fallback.");
            return new DynamicModule(context.getApplicationContext());
        }
    }

    private static DynamicModule a(Context context, String str, VersionPolicy versionPolicy, Bundle bundle) throws LoadingException {
        int a2 = a(versionPolicy);
        String string = bundle.getString(com.huawei.hms.feature.dynamic.b.f34005r);
        String str2 = f33930a;
        StringBuilder p10 = j0.f.p("The loader path for module:", str, " is:", string, ", and versionType is:");
        p10.append(a2);
        Logger.i(str2, p10.toString());
        if (ModuleCopy.isPathInvalid(string)) {
            throw new LoadingException("Cannot find a valid dynamic loader in HMS or local.");
        }
        File file = new File(string);
        if (!file.exists()) {
            throw new LoadingException("dynamic loader does not exist.");
        }
        if (ModuleCopy.isLocalModuleFile(context, string) && !FileUtils.a(file)) {
            Logger.w(str2, "To set loader readOnly, isReadOnly: false.");
        }
        Boolean bool = f33943p.get(str);
        Boolean bool2 = f33942o.get(str);
        bundle.putString(com.huawei.hms.feature.dynamic.b.f33999j, str);
        bundle.putInt(com.huawei.hms.feature.dynamic.b.f34009w, a2);
        bundle.putBoolean(com.huawei.hms.feature.dynamic.b.f34010x, bool != null ? bool.booleanValue() : false);
        bundle.putBoolean(com.huawei.hms.feature.dynamic.b.f34011y, bool2 != null ? bool2.booleanValue() : false);
        try {
            return b(context, str, bundle);
        } catch (LoadingException e10) {
            throw e10;
        } catch (Exception e11) {
            Logger.e(f33930a, "Other exception,", e11);
            if (context.getApplicationContext() != null) {
                context = context.getApplicationContext();
            }
            return new DynamicModule(context);
        }
    }

    private static IDynamicInstall a(Context context, String str) throws LoadingException {
        if (str != null) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    if (com.huawei.hms.feature.dynamic.f.c.a(context, str)) {
                        return IDynamicInstall.Stub.asInterface((IBinder) new com.huawei.hms.feature.dynamic.e.a(str, ClassLoader.getSystemClassLoader()).loadClass(com.huawei.hms.feature.dynamic.b.f33996g).getConstructor(null).newInstance(null));
                    }
                    Logger.w(f33930a, "check path failed: invalid.");
                    throw new LoadingException("getHMSDynamicInstaller: checkPathValidity failed.");
                }
            } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e10) {
                throw new LoadingException("getHMSDynamicInstaller: failed to instantiate dynamic loader:" + e10.getMessage());
            }
        }
        throw new LoadingException("Failed to get dynamicLoader path.");
    }

    private static IDynamicLoader a(Context context, String str, String str2, ClassLoader classLoader) {
        if (classLoader == null) {
            try {
                classLoader = new com.huawei.hms.feature.dynamic.e.a(str2, ClassLoader.getSystemClassLoader());
                f33936g.set(new b(str, classLoader));
            } catch (Exception e10) {
                Logger.w(f33930a, "Get iDynamicLoader failed.", e10);
                return null;
            }
        }
        return IDynamicLoader.Stub.asInterface((IBinder) classLoader.loadClass(com.huawei.hms.feature.dynamic.b.f33995f).getConstructor(null).newInstance(null));
    }

    private static Class<?> a(Context context) throws LoadingException {
        Class<?> cls;
        try {
            if (context.getApplicationContext() != null) {
                context = context.getApplicationContext();
            }
            cls = context.getClassLoader().loadClass(DynamicLoaderClassLoader.class.getName());
        } catch (ClassNotFoundException unused) {
            Logger.w(f33930a, "ClassLoader class not found when use client context.");
            cls = null;
        }
        if (cls == null) {
            try {
                ClassLoader classLoader = DynamicModule.class.getClassLoader();
                Objects.requireNonNull(classLoader);
                cls = classLoader.loadClass(DynamicLoaderClassLoader.class.getName());
                if (cls == null) {
                    throw new LoadingException("ClassLoader class is null.");
                }
            } catch (ClassNotFoundException unused2) {
                throw new LoadingException("ClassLoader class not found when use DynamicModule's classLoader.");
            }
        }
        return cls;
    }

    private static void a(Context context, VersionPolicy versionPolicy, String str, Bundle bundle) throws LoadingException {
        if (context == null || versionPolicy == null || str == null || str.length() == 0 || str.length() > f33931b || bundle == null) {
            throw new LoadingException("Null param, please check it.");
        }
    }

    private static void a(String str, ClassLoader classLoader) throws LoadingException {
        try {
            f33935f.set(new f(str, (IBinder) classLoader.loadClass(com.huawei.hms.feature.dynamic.b.f33995f).getConstructor(null).newInstance(null)));
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e10) {
            throw new LoadingException("Failed to get loader interface:" + e10.getMessage());
        }
    }

    private static boolean a(Context context, Bundle bundle, String str) {
        int c2 = c(context, str);
        int a2 = a(bundle);
        if (a2 == -1) {
            a2 = c(context);
        }
        Logger.i(f33930a, "Required api_level: " + a2 + ",  dynamicloader api_level : " + c2);
        return a2 <= c2 && a2 != -1;
    }

    private static boolean a(String str, int i10) {
        Logger.i(f33930a, "copyType: " + i10);
        if (i10 == 1) {
            Boolean bool = f33943p.get(str);
            if (bool != null) {
                return bool.booleanValue();
            }
            return false;
        }
        if (i10 != 2) {
            return i10 == 3 || i10 == 4;
        }
        Boolean bool2 = f33942o.get(str);
        if (bool2 != null) {
            return bool2.booleanValue();
        }
        return false;
    }

    private static boolean a(boolean z5) {
        return Build.VERSION.SDK_INT >= 34 && z5;
    }
}
