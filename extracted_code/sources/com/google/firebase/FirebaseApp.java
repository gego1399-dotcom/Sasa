package com.google.firebase;

import Dd.a;
import Dd.c;
import Dd.e;
import Dd.f;
import Id.b;
import Id.d;
import Id.g;
import Id.o;
import Jd.l;
import Rd.A0;
import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.os.Trace;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.api.internal.BackgroundDetector;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Base64Utils;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.common.util.ProcessUtils;
import com.google.firebase.FirebaseApp;
import com.google.firebase.components.ComponentDiscoveryService;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.provider.FirebaseInitProvider;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import xe.C5199c;
import y.C5261d;
import y.C5263f;
import ye.InterfaceC5344b;

/* loaded from: classes.dex */
public class FirebaseApp {

    /* renamed from: k, reason: collision with root package name */
    public static final Object f32988k = new Object();

    /* renamed from: l, reason: collision with root package name */
    public static final C5263f f32989l = new C5263f(0);

    /* renamed from: a, reason: collision with root package name */
    public final Context f32990a;

    /* renamed from: b, reason: collision with root package name */
    public final String f32991b;

    /* renamed from: c, reason: collision with root package name */
    public final FirebaseOptions f32992c;

    /* renamed from: d, reason: collision with root package name */
    public final g f32993d;

    /* renamed from: g, reason: collision with root package name */
    public final o f32996g;

    /* renamed from: h, reason: collision with root package name */
    public final InterfaceC5344b f32997h;

    /* renamed from: e, reason: collision with root package name */
    public final AtomicBoolean f32994e = new AtomicBoolean(false);

    /* renamed from: f, reason: collision with root package name */
    public final AtomicBoolean f32995f = new AtomicBoolean();

    /* renamed from: i, reason: collision with root package name */
    public final CopyOnWriteArrayList f32998i = new CopyOnWriteArrayList();

    /* renamed from: j, reason: collision with root package name */
    public final CopyOnWriteArrayList f32999j = new CopyOnWriteArrayList();

    public interface BackgroundStateChangeListener {
        void onBackgroundStateChanged(boolean z5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.util.List] */
    public FirebaseApp(Context context, FirebaseOptions firebaseOptions, String str) {
        ?? arrayList;
        int i10 = 0;
        this.f32990a = (Context) Preconditions.checkNotNull(context);
        this.f32991b = Preconditions.checkNotEmpty(str);
        this.f32992c = (FirebaseOptions) Preconditions.checkNotNull(firebaseOptions);
        a aVar = FirebaseInitProvider.f33167a;
        Trace.beginSection("Firebase");
        Trace.beginSection("ComponentDiscovery");
        ArrayList arrayList2 = new ArrayList();
        Bundle bundle = null;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                Log.w("ComponentDiscovery", "Context has no PackageManager.");
            } else {
                ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, (Class<?>) ComponentDiscoveryService.class), 128);
                if (serviceInfo == null) {
                    Log.w("ComponentDiscovery", ComponentDiscoveryService.class + " has no service info.");
                } else {
                    bundle = serviceInfo.metaData;
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
            Log.w("ComponentDiscovery", "Application info not found.");
        }
        if (bundle == null) {
            Log.w("ComponentDiscovery", "Could not retrieve metadata, returning empty list of registrars.");
            arrayList = Collections.EMPTY_LIST;
        } else {
            arrayList = new ArrayList();
            for (String str2 : bundle.keySet()) {
                if ("com.google.firebase.components.ComponentRegistrar".equals(bundle.get(str2)) && str2.startsWith("com.google.firebase.components:")) {
                    arrayList.add(str2.substring(31));
                }
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(new d(i10, (String) it.next()));
        }
        Trace.endSection();
        Trace.beginSection("Runtime");
        l lVar = l.f8480a;
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        arrayList3.addAll(arrayList2);
        int i11 = 1;
        arrayList3.add(new d(i11, new FirebaseCommonRegistrar()));
        arrayList3.add(new d(i11, new ExecutorsRegistrar()));
        arrayList4.add(b.c(context, Context.class, new Class[0]));
        arrayList4.add(b.c(this, FirebaseApp.class, new Class[0]));
        arrayList4.add(b.c(firebaseOptions, FirebaseOptions.class, new Class[0]));
        io.sentry.util.g gVar = new io.sentry.util.g(3);
        if (A0.B(context) && FirebaseInitProvider.f33168b.get()) {
            arrayList4.add(b.c(aVar, a.class, new Class[0]));
        }
        g gVar2 = new g(arrayList3, arrayList4, gVar);
        this.f32993d = gVar2;
        Trace.endSection();
        this.f32996g = new o(new c(i10, this, context));
        this.f32997h = gVar2.f(C5199c.class);
        addBackgroundStateChangeListener(new BackgroundStateChangeListener() { // from class: Dd.d
            @Override // com.google.firebase.FirebaseApp.BackgroundStateChangeListener
            public final void onBackgroundStateChanged(boolean z5) {
                if (z5) {
                    Object obj = FirebaseApp.f32988k;
                } else {
                    ((C5199c) FirebaseApp.this.f32997h.get()).b();
                }
            }
        });
        Trace.endSection();
    }

    public static ArrayList c() {
        ArrayList arrayList = new ArrayList();
        synchronized (f32988k) {
            try {
                Iterator it = ((C5261d) f32989l.values()).iterator();
                while (it.hasNext()) {
                    FirebaseApp firebaseApp = (FirebaseApp) it.next();
                    firebaseApp.a();
                    arrayList.add(firebaseApp.f32991b);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    public static FirebaseApp d() {
        FirebaseApp firebaseApp;
        synchronized (f32988k) {
            try {
                firebaseApp = (FirebaseApp) f32989l.get("[DEFAULT]");
                if (firebaseApp == null) {
                    throw new IllegalStateException("Default FirebaseApp is not initialized in this process " + ProcessUtils.getMyProcessName() + ". Make sure to call FirebaseApp.initializeApp(Context) first.");
                }
                ((C5199c) firebaseApp.f32997h.get()).b();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return firebaseApp;
    }

    public static FirebaseApp e(String str) {
        FirebaseApp firebaseApp;
        String str2;
        synchronized (f32988k) {
            try {
                firebaseApp = (FirebaseApp) f32989l.get(str.trim());
                if (firebaseApp == null) {
                    ArrayList c2 = c();
                    if (c2.isEmpty()) {
                        str2 = "";
                    } else {
                        str2 = "Available app names: " + TextUtils.join(", ", c2);
                    }
                    throw new IllegalStateException("FirebaseApp with name " + str + " doesn't exist. " + str2);
                }
                ((C5199c) firebaseApp.f32997h.get()).b();
            } finally {
            }
        }
        return firebaseApp;
    }

    public static FirebaseApp g(Context context, FirebaseOptions firebaseOptions, String str) {
        FirebaseApp firebaseApp;
        AtomicReference atomicReference = e.f3538a;
        if (PlatformVersion.isAtLeastIceCreamSandwich() && (context.getApplicationContext() instanceof Application)) {
            Application application = (Application) context.getApplicationContext();
            AtomicReference atomicReference2 = e.f3538a;
            if (atomicReference2.get() == null) {
                e eVar = new e();
                while (true) {
                    if (atomicReference2.compareAndSet(null, eVar)) {
                        BackgroundDetector.initialize(application);
                        BackgroundDetector.getInstance().addListener(eVar);
                        break;
                    }
                    if (atomicReference2.get() != null) {
                        break;
                    }
                }
            }
        }
        String trim = str.trim();
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        synchronized (f32988k) {
            C5263f c5263f = f32989l;
            Preconditions.checkState(!c5263f.containsKey(trim), "FirebaseApp name " + trim + " already exists!");
            Preconditions.checkNotNull(context, "Application context cannot be null.");
            firebaseApp = new FirebaseApp(context, firebaseOptions, trim);
            c5263f.put(trim, firebaseApp);
        }
        firebaseApp.f();
        return firebaseApp;
    }

    public static void h(Context context) {
        synchronized (f32988k) {
            try {
                if (f32989l.containsKey("[DEFAULT]")) {
                    d();
                    return;
                }
                FirebaseOptions a2 = FirebaseOptions.a(context);
                if (a2 == null) {
                    Log.w("FirebaseApp", "Default FirebaseApp failed to initialize because no default options were found. This usually means that com.google.gms:google-services was not applied to your gradle project.");
                } else {
                    g(context, a2, "[DEFAULT]");
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void a() {
        Preconditions.checkState(!this.f32995f.get(), "FirebaseApp was deleted");
    }

    public void addBackgroundStateChangeListener(BackgroundStateChangeListener backgroundStateChangeListener) {
        a();
        if (this.f32994e.get() && BackgroundDetector.getInstance().isInBackground()) {
            backgroundStateChangeListener.onBackgroundStateChanged(true);
        }
        this.f32998i.add(backgroundStateChangeListener);
    }

    public void addLifecycleEventListener(FirebaseAppLifecycleListener firebaseAppLifecycleListener) {
        a();
        Preconditions.checkNotNull(firebaseAppLifecycleListener);
        this.f32999j.add(firebaseAppLifecycleListener);
    }

    public final void b() {
        if (this.f32995f.compareAndSet(false, true)) {
            synchronized (f32988k) {
                f32989l.remove(this.f32991b);
            }
            Iterator it = this.f32999j.iterator();
            while (it.hasNext()) {
                ((FirebaseAppLifecycleListener) it.next()).a();
            }
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof FirebaseApp)) {
            return false;
        }
        FirebaseApp firebaseApp = (FirebaseApp) obj;
        firebaseApp.a();
        return this.f32991b.equals(firebaseApp.f32991b);
    }

    public final void f() {
        HashMap hashMap;
        if (!A0.B(this.f32990a)) {
            a();
            f.a(this.f32990a);
            return;
        }
        a();
        g gVar = this.f32993d;
        boolean isDefaultApp = isDefaultApp();
        AtomicReference atomicReference = gVar.f7892f;
        Boolean valueOf = Boolean.valueOf(isDefaultApp);
        while (true) {
            if (atomicReference.compareAndSet(null, valueOf)) {
                synchronized (gVar) {
                    hashMap = new HashMap(gVar.f7887a);
                }
                gVar.i(hashMap, isDefaultApp);
                break;
            } else if (atomicReference.get() != null) {
                break;
            }
        }
        ((C5199c) this.f32997h.get()).b();
    }

    public <T> T get(Class<T> cls) {
        a();
        return (T) this.f32993d.a(cls);
    }

    public String getPersistenceKey() {
        StringBuilder sb2 = new StringBuilder();
        a();
        sb2.append(Base64Utils.encodeUrlSafeNoPadding(this.f32991b.getBytes(Charset.defaultCharset())));
        sb2.append("+");
        a();
        sb2.append(Base64Utils.encodeUrlSafeNoPadding(this.f32992c.f33001b.getBytes(Charset.defaultCharset())));
        return sb2.toString();
    }

    public final int hashCode() {
        return this.f32991b.hashCode();
    }

    public final void i(boolean z5) {
        Iterator it = this.f32998i.iterator();
        while (it.hasNext()) {
            ((BackgroundStateChangeListener) it.next()).onBackgroundStateChanged(z5);
        }
    }

    public boolean isDataCollectionDefaultEnabled() {
        boolean z5;
        a();
        De.a aVar = (De.a) this.f32996g.get();
        synchronized (aVar) {
            z5 = aVar.f3549d;
        }
        return z5;
    }

    public boolean isDefaultApp() {
        a();
        return "[DEFAULT]".equals(this.f32991b);
    }

    public void removeBackgroundStateChangeListener(BackgroundStateChangeListener backgroundStateChangeListener) {
        a();
        this.f32998i.remove(backgroundStateChangeListener);
    }

    public void removeLifecycleEventListener(FirebaseAppLifecycleListener firebaseAppLifecycleListener) {
        a();
        Preconditions.checkNotNull(firebaseAppLifecycleListener);
        this.f32999j.remove(firebaseAppLifecycleListener);
    }

    public void setDataCollectionDefaultEnabled(Boolean bool) {
        a();
        De.a aVar = (De.a) this.f32996g.get();
        synchronized (aVar) {
            try {
                if (bool == null) {
                    aVar.f3547b.edit().remove("firebase_data_collection_default_enabled").apply();
                    aVar.b(aVar.a());
                } else {
                    boolean equals = Boolean.TRUE.equals(bool);
                    aVar.f3547b.edit().putBoolean("firebase_data_collection_default_enabled", equals).apply();
                    aVar.b(equals);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final String toString() {
        return Objects.toStringHelper(this).add("name", this.f32991b).add("options", this.f32992c).toString();
    }

    public static String getPersistenceKey(String str, FirebaseOptions firebaseOptions) {
        return Base64Utils.encodeUrlSafeNoPadding(str.getBytes(Charset.defaultCharset())) + "+" + Base64Utils.encodeUrlSafeNoPadding(firebaseOptions.f33001b.getBytes(Charset.defaultCharset()));
    }

    @Deprecated
    public void setDataCollectionDefaultEnabled(boolean z5) {
        setDataCollectionDefaultEnabled(Boolean.valueOf(z5));
    }
}
