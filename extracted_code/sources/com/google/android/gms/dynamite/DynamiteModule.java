package com.google.android.gms.dynamite;

import Bd.r;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.CrashUtils;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.huawei.hms.framework.common.ExceptionCode;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes.dex */
public final class DynamiteModule {
    public static final int LOCAL = -1;
    public static final int NONE = 0;
    public static final int NO_SELECTION = 0;
    public static final int REMOTE = 1;

    /* renamed from: b, reason: collision with root package name */
    public static Boolean f29308b = null;

    /* renamed from: c, reason: collision with root package name */
    public static String f29309c = null;

    /* renamed from: d, reason: collision with root package name */
    public static boolean f29310d = false;

    /* renamed from: e, reason: collision with root package name */
    public static int f29311e = -1;

    /* renamed from: f, reason: collision with root package name */
    public static Boolean f29312f;

    /* renamed from: j, reason: collision with root package name */
    public static Vb.f f29316j;

    /* renamed from: k, reason: collision with root package name */
    public static Vb.g f29317k;

    /* renamed from: a, reason: collision with root package name */
    public final Context f29318a;

    /* renamed from: g, reason: collision with root package name */
    public static final ThreadLocal f29313g = new ThreadLocal();

    /* renamed from: h, reason: collision with root package name */
    public static final r f29314h = new r(1);

    /* renamed from: i, reason: collision with root package name */
    public static final a f29315i = new a();
    public static final VersionPolicy PREFER_REMOTE = new b();
    public static final VersionPolicy PREFER_LOCAL = new c();
    public static final VersionPolicy PREFER_REMOTE_VERSION_NO_FORCE_STAGING = new d();
    public static final VersionPolicy PREFER_HIGHEST_OR_LOCAL_VERSION = new e();
    public static final VersionPolicy PREFER_HIGHEST_OR_LOCAL_VERSION_NO_FORCE_STAGING = new f();
    public static final VersionPolicy PREFER_HIGHEST_OR_REMOTE_VERSION = new g();

    public static class DynamiteLoaderClassLoader {
        public static ClassLoader sClassLoader;
    }

    public static class LoadingException extends Exception {
    }

    public interface VersionPolicy {

        public interface IVersions {
            int a(Context context, String str, boolean z5);

            int b(Context context, String str);
        }

        public static class SelectionResult {
            public int localVersion = 0;
            public int remoteVersion = 0;
            public int selection = 0;
        }

        SelectionResult selectModule(Context context, String str, IVersions iVersions) throws LoadingException;
    }

    public DynamiteModule(Context context) {
        Preconditions.checkNotNull(context);
        this.f29318a = context;
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x0181, code lost:
    
        if (r4 != false) goto L103;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int a(android.content.Context r13, java.lang.String r14, boolean r15) {
        /*
            Method dump skipped, instructions count: 515
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.dynamite.DynamiteModule.a(android.content.Context, java.lang.String, boolean):int");
    }

    public static boolean b(Context context) {
        ApplicationInfo applicationInfo;
        Boolean bool = Boolean.TRUE;
        if (bool.equals(null) || bool.equals(f29312f)) {
            return true;
        }
        boolean z5 = false;
        if (f29312f == null) {
            ProviderInfo resolveContentProvider = context.getPackageManager().resolveContentProvider("com.google.android.gms.chimera", true != PlatformVersion.isAtLeastQ() ? 0 : 268435456);
            if (GoogleApiAvailabilityLight.getInstance().isGooglePlayServicesAvailable(context, ExceptionCode.CRASH_EXCEPTION) == 0 && resolveContentProvider != null && "com.google.android.gms".equals(resolveContentProvider.packageName)) {
                z5 = true;
            }
            f29312f = Boolean.valueOf(z5);
            if (z5 && (applicationInfo = resolveContentProvider.applicationInfo) != null && (applicationInfo.flags & 129) == 0) {
                f29310d = true;
            }
        }
        if (!z5) {
            Log.e("DynamiteModule", "Invalid GmsCore APK, remote loading disabled.");
        }
        return z5;
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0137, code lost:
    
        if (r6 != false) goto L92;
     */
    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00e7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int c(android.content.Context r14, java.lang.String r15, boolean r16, boolean r17) {
        /*
            Method dump skipped, instructions count: 413
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.dynamite.DynamiteModule.c(android.content.Context, java.lang.String, boolean, boolean):int");
    }

    public static void d(ClassLoader classLoader) {
        try {
            Vb.g gVar = null;
            IBinder iBinder = (IBinder) classLoader.loadClass("com.google.android.gms.dynamiteloader.DynamiteLoaderV2").getConstructor(null).newInstance(null);
            if (iBinder != null) {
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoaderV2");
                gVar = queryLocalInterface instanceof Vb.g ? (Vb.g) queryLocalInterface : new Vb.g(iBinder, "com.google.android.gms.dynamite.IDynamiteLoaderV2", 0);
            }
            f29317k = gVar;
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e10) {
            throw new LoadingException("Failed to instantiate dynamite loader", e10);
        }
    }

    public static Vb.f e(Context context) {
        Vb.f fVar;
        synchronized (DynamiteModule.class) {
            Vb.f fVar2 = f29316j;
            if (fVar2 != null) {
                return fVar2;
            }
            try {
                IBinder iBinder = (IBinder) context.createPackageContext("com.google.android.gms", 3).getClassLoader().loadClass("com.google.android.gms.chimera.container.DynamiteLoaderImpl").newInstance();
                if (iBinder == null) {
                    fVar = null;
                } else {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoader");
                    fVar = queryLocalInterface instanceof Vb.f ? (Vb.f) queryLocalInterface : new Vb.f(iBinder);
                }
                if (fVar != null) {
                    f29316j = fVar;
                    return fVar;
                }
            } catch (Exception e10) {
                String message = e10.getMessage();
                StringBuilder sb2 = new StringBuilder(String.valueOf(message).length() + 45);
                sb2.append("Failed to load IDynamiteLoader from GmsCore: ");
                sb2.append(message);
                Log.e("DynamiteModule", sb2.toString());
            }
            return null;
        }
    }

    public static int getLocalVersion(Context context, String str) {
        try {
            ClassLoader classLoader = context.getApplicationContext().getClassLoader();
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 61);
            sb2.append("com.google.android.gms.dynamite.descriptors.");
            sb2.append(str);
            sb2.append(".ModuleDescriptor");
            Class<?> loadClass = classLoader.loadClass(sb2.toString());
            Field declaredField = loadClass.getDeclaredField("MODULE_ID");
            Field declaredField2 = loadClass.getDeclaredField("MODULE_VERSION");
            if (Objects.equal(declaredField.get(null), str)) {
                return declaredField2.getInt(null);
            }
            String valueOf = String.valueOf(declaredField.get(null));
            StringBuilder sb3 = new StringBuilder(valueOf.length() + 50 + String.valueOf(str).length() + 1);
            sb3.append("Module descriptor id '");
            sb3.append(valueOf);
            sb3.append("' didn't match expected id '");
            sb3.append(str);
            sb3.append("'");
            Log.e("DynamiteModule", sb3.toString());
            return 0;
        } catch (ClassNotFoundException unused) {
            StringBuilder sb4 = new StringBuilder(String.valueOf(str).length() + 45);
            sb4.append("Local module descriptor class for ");
            sb4.append(str);
            sb4.append(" not found.");
            Log.w("DynamiteModule", sb4.toString());
            return 0;
        } catch (Exception e10) {
            Log.e("DynamiteModule", "Failed to load module descriptor class: ".concat(String.valueOf(e10.getMessage())));
            return 0;
        }
    }

    public static int getRemoteVersion(Context context, String str) {
        return a(context, str, false);
    }

    public static DynamiteModule load(Context context, VersionPolicy versionPolicy, String str) throws LoadingException {
        long j10;
        DynamiteModule dynamiteModule;
        int i10;
        Boolean bool;
        Ub.c N02;
        Vb.g gVar;
        boolean z5;
        Ub.c N03;
        Context applicationContext = context.getApplicationContext();
        if (applicationContext == null) {
            throw new LoadingException("null application Context");
        }
        ThreadLocal threadLocal = f29313g;
        Vb.e eVar = (Vb.e) threadLocal.get();
        Vb.e eVar2 = new Vb.e();
        threadLocal.set(eVar2);
        r rVar = f29314h;
        Long l10 = (Long) rVar.get();
        long longValue = l10.longValue();
        try {
            j10 = longValue;
            try {
                rVar.set(Long.valueOf(SystemClock.uptimeMillis()));
                VersionPolicy.SelectionResult selectModule = versionPolicy.selectModule(context, str, f29315i);
                new StringBuilder(String.valueOf(str).length() + 26 + String.valueOf(selectModule.localVersion).length() + 19 + String.valueOf(str).length() + 1 + String.valueOf(selectModule.remoteVersion).length());
                int i11 = selectModule.selection;
                if (i11 != 0) {
                    if (i11 == -1) {
                        if (selectModule.localVersion != 0) {
                            i11 = -1;
                        }
                    }
                    if (i11 != 1 || selectModule.remoteVersion != 0) {
                        if (i11 == -1) {
                            "Selected local version of ".concat(String.valueOf(str));
                            DynamiteModule dynamiteModule2 = new DynamiteModule(applicationContext);
                            if (j10 == 0) {
                                rVar.remove();
                            } else {
                                rVar.set(l10);
                            }
                            Cursor cursor = eVar2.f16997a;
                            if (cursor != null) {
                                cursor.close();
                            }
                            threadLocal.set(eVar);
                            return dynamiteModule2;
                        }
                        if (i11 != 1) {
                            StringBuilder sb2 = new StringBuilder(String.valueOf(i11).length() + 36);
                            sb2.append("VersionPolicy returned invalid code:");
                            sb2.append(i11);
                            throw new LoadingException(sb2.toString());
                        }
                        try {
                            i10 = selectModule.remoteVersion;
                        } catch (LoadingException e10) {
                            String message = e10.getMessage();
                            StringBuilder sb3 = new StringBuilder(String.valueOf(message).length() + 30);
                            sb3.append("Failed to load remote module: ");
                            sb3.append(message);
                            Log.w("DynamiteModule", sb3.toString());
                            int i12 = selectModule.localVersion;
                            if (i12 == 0 || versionPolicy.selectModule(context, str, new h(i12)).selection != -1) {
                                throw new LoadingException("Remote load failed. No local fallback found.", e10);
                            }
                            "Selected local version of ".concat(String.valueOf(str));
                            dynamiteModule = new DynamiteModule(applicationContext);
                        }
                        try {
                            synchronized (DynamiteModule.class) {
                                if (!b(context)) {
                                    throw new LoadingException("Remote loading disabled");
                                }
                                bool = f29308b;
                            }
                            if (bool == null) {
                                throw new LoadingException("Failed to determine which loading route to use.");
                            }
                            if (bool.booleanValue()) {
                                new StringBuilder(String.valueOf(str).length() + 40 + String.valueOf(i10).length());
                                synchronized (DynamiteModule.class) {
                                    gVar = f29317k;
                                }
                                if (gVar == null) {
                                    throw new LoadingException("DynamiteLoaderV2 was not cached.");
                                }
                                Vb.e eVar3 = (Vb.e) threadLocal.get();
                                if (eVar3 == null || eVar3.f16997a == null) {
                                    throw new LoadingException("No result cursor");
                                }
                                Context applicationContext2 = context.getApplicationContext();
                                Cursor cursor2 = eVar3.f16997a;
                                ObjectWrapper.wrap(null);
                                synchronized (DynamiteModule.class) {
                                    z5 = f29311e >= 2;
                                }
                                if (z5) {
                                    N03 = gVar.O0(ObjectWrapper.wrap(applicationContext2), str, i10, ObjectWrapper.wrap(cursor2));
                                } else {
                                    Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to loadModule2");
                                    N03 = gVar.N0(ObjectWrapper.wrap(applicationContext2), str, i10, ObjectWrapper.wrap(cursor2));
                                }
                                Context context2 = (Context) ObjectWrapper.unwrap(N03);
                                if (context2 == null) {
                                    throw new LoadingException("Failed to get module context");
                                }
                                dynamiteModule = new DynamiteModule(context2);
                            } else {
                                new StringBuilder(String.valueOf(str).length() + 40 + String.valueOf(i10).length());
                                Vb.f e11 = e(context);
                                if (e11 == null) {
                                    throw new LoadingException("Failed to create IDynamiteLoader.");
                                }
                                int R02 = e11.R0();
                                if (R02 >= 3) {
                                    Vb.e eVar4 = (Vb.e) threadLocal.get();
                                    if (eVar4 == null) {
                                        throw new LoadingException("No cached result cursor holder");
                                    }
                                    N02 = e11.T0(ObjectWrapper.wrap(context), str, i10, ObjectWrapper.wrap(eVar4.f16997a));
                                } else if (R02 == 2) {
                                    Log.w("DynamiteModule", "IDynamite loader version = 2");
                                    N02 = e11.P0(ObjectWrapper.wrap(context), str, i10);
                                } else {
                                    Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to createModuleContext");
                                    N02 = e11.N0(ObjectWrapper.wrap(context), str, i10);
                                }
                                Object unwrap = ObjectWrapper.unwrap(N02);
                                if (unwrap == null) {
                                    throw new LoadingException("Failed to load remote module.");
                                }
                                dynamiteModule = new DynamiteModule((Context) unwrap);
                            }
                            if (j10 == 0) {
                                f29314h.remove();
                            } else {
                                f29314h.set(l10);
                            }
                            Cursor cursor3 = eVar2.f16997a;
                            if (cursor3 != null) {
                                cursor3.close();
                            }
                            f29313g.set(eVar);
                            return dynamiteModule;
                        } catch (RemoteException e12) {
                            throw new LoadingException("Failed to load remote module.", e12);
                        } catch (LoadingException e13) {
                            throw e13;
                        } catch (Throwable th2) {
                            CrashUtils.addDynamiteErrorToDropBox(context, th2);
                            throw new LoadingException("Failed to load remote module.", th2);
                        }
                    }
                }
                int i13 = selectModule.localVersion;
                int i14 = selectModule.remoteVersion;
                StringBuilder sb4 = new StringBuilder(String.valueOf(str).length() + 46 + String.valueOf(i13).length() + 23 + String.valueOf(i14).length() + 1);
                sb4.append("No acceptable module ");
                sb4.append(str);
                sb4.append(" found. Local version is ");
                sb4.append(i13);
                sb4.append(" and remote version is ");
                sb4.append(i14);
                sb4.append(".");
                throw new LoadingException(sb4.toString());
            } catch (Throwable th3) {
                th = th3;
                if (j10 == 0) {
                    f29314h.remove();
                } else {
                    f29314h.set(l10);
                }
                Cursor cursor4 = eVar2.f16997a;
                if (cursor4 != null) {
                    cursor4.close();
                }
                f29313g.set(eVar);
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            j10 = longValue;
        }
    }

    public Context getModuleContext() {
        return this.f29318a;
    }

    public IBinder instantiate(String str) throws LoadingException {
        try {
            return (IBinder) this.f29318a.getClassLoader().loadClass(str).newInstance();
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException e10) {
            throw new LoadingException("Failed to instantiate module class: ".concat(String.valueOf(str)), e10);
        }
    }
}
