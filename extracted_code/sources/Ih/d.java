package Ih;

import Em.U;
import F2.InterfaceC0374g;
import I2.C0496n;
import K2.C0537b;
import Rh.J;
import android.content.Context;
import android.os.Trace;
import android.util.Log;
import android.view.Surface;
import androidx.fragment.app.N;
import androidx.lifecycle.r;
import androidx.media3.exoplayer.dash.DashMediaSource$Factory;
import androidx.media3.exoplayer.hls.HlsMediaSource$Factory;
import androidx.media3.exoplayer.rtsp.RtspMediaSource$Factory;
import androidx.media3.exoplayer.smoothstreaming.SsMediaSource$Factory;
import c3.InterfaceC1549B;
import com.google.firebase.FirebaseApp;
import gd.s;
import io.flutter.embedding.engine.plugins.FlutterPlugin$FlutterPluginBinding;
import io.flutter.plugin.platform.q;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public boolean f8108a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f8109b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f8110c;

    /* renamed from: d, reason: collision with root package name */
    public Object f8111d;

    /* renamed from: e, reason: collision with root package name */
    public Object f8112e;

    /* renamed from: f, reason: collision with root package name */
    public Object f8113f;

    /* renamed from: g, reason: collision with root package name */
    public Object f8114g;

    /* JADX WARN: Removed duplicated region for block: B:17:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0077  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public d(com.google.firebase.FirebaseApp r8) {
        /*
            r7 = this;
            r7.<init>()
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            r7.f8111d = r0
            tc.j r1 = new tc.j
            r1.<init>()
            r7.f8112e = r1
            r1 = 0
            r7.f8108a = r1
            tc.j r2 = new tc.j
            r2.<init>()
            r7.f8114g = r2
            r8.a()
            android.content.Context r2 = r8.f32990a
            r7.f8110c = r8
            java.lang.String r8 = "com.google.firebase.crashlytics"
            android.content.SharedPreferences r8 = r2.getSharedPreferences(r8, r1)
            r7.f8109b = r8
            java.lang.String r1 = "firebase_crashlytics_collection_enabled"
            boolean r3 = r8.contains(r1)
            r4 = 0
            r5 = 1
            if (r3 == 0) goto L3d
            boolean r8 = r8.getBoolean(r1, r5)
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r8)
            goto L3e
        L3d:
            r8 = r4
        L3e:
            if (r8 != 0) goto L81
            java.lang.String r8 = "firebase_crashlytics_collection_enabled"
            r1 = 0
            android.content.pm.PackageManager r3 = r2.getPackageManager()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L6a
            if (r3 == 0) goto L72
            java.lang.String r2 = r2.getPackageName()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L6a
            r6 = 128(0x80, float:1.794E-43)
            android.content.pm.ApplicationInfo r2 = r3.getApplicationInfo(r2, r6)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L6a
            if (r2 == 0) goto L72
            android.os.Bundle r3 = r2.metaData     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L6a
            if (r3 == 0) goto L72
            boolean r3 = r3.containsKey(r8)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L6a
            if (r3 == 0) goto L72
            android.os.Bundle r2 = r2.metaData     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L6a
            boolean r8 = r2.getBoolean(r8)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L6a
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r8)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L6a
            goto L73
        L6a:
            r8 = move-exception
            java.lang.String r2 = "Could not read data collection permission from manifest"
            java.lang.String r3 = "FirebaseCrashlytics"
            android.util.Log.e(r3, r2, r8)
        L72:
            r8 = r1
        L73:
            if (r8 != 0) goto L77
            r8 = r1
            goto L81
        L77:
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            boolean r8 = r1.equals(r8)
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r8)
        L81:
            r7.f8113f = r8
            monitor-enter(r0)
            boolean r8 = r7.h()     // Catch: java.lang.Throwable -> L94
            if (r8 == 0) goto L96
            java.lang.Object r8 = r7.f8112e     // Catch: java.lang.Throwable -> L94
            tc.j r8 = (tc.C4874j) r8     // Catch: java.lang.Throwable -> L94
            r8.d(r4)     // Catch: java.lang.Throwable -> L94
            r7.f8108a = r5     // Catch: java.lang.Throwable -> L94
            goto L96
        L94:
            r8 = move-exception
            goto L98
        L96:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L94
            return
        L98:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L94
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: Ih.d.<init>(com.google.firebase.FirebaseApp):void");
    }

    public void a(Oh.b bVar) {
        HashMap hashMap = (HashMap) this.f8109b;
        Yl.a.c("FlutterEngineConnectionRegistry#add ".concat(bVar.getClass().getSimpleName()));
        try {
            if (hashMap.containsKey(bVar.getClass())) {
                Log.w("FlutterEngineCxnRegstry", "Attempted to register plugin (" + bVar + ") but it was already registered with this FlutterEngine (" + ((c) this.f8111d) + ").");
                Trace.endSection();
                return;
            }
            bVar.toString();
            hashMap.put(bVar.getClass(), bVar);
            bVar.onAttachedToEngine((FlutterPlugin$FlutterPluginBinding) this.f8112e);
            if (bVar instanceof Ph.a) {
                Ph.a aVar = (Ph.a) bVar;
                ((HashMap) this.f8110c).put(bVar.getClass(), aVar);
                if (g()) {
                    aVar.onAttachedToActivity((Ud.c) this.f8114g);
                }
            }
            Trace.endSection();
        } catch (Throwable th2) {
            try {
                Trace.endSection();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    public void b(N n, r rVar) {
        this.f8114g = new Ud.c(n, rVar);
        boolean booleanExtra = n.getIntent() != null ? n.getIntent().getBooleanExtra("enable-software-rendering", false) : false;
        c cVar = (c) this.f8111d;
        cVar.f8103r.f47479v = booleanExtra;
        J j10 = cVar.f8105t;
        io.flutter.embedding.engine.renderer.i iVar = cVar.f8089b;
        Jh.b bVar = cVar.f8090c;
        io.flutter.plugin.platform.r rVar2 = (io.flutter.plugin.platform.r) j10.f14492b;
        if (rVar2.f47463c != null) {
            throw new AssertionError("A PlatformViewsController can only be attached to a single output target.\nattach was called while the PlatformViewsController was already attached.");
        }
        rVar2.f47463c = n;
        rVar2.f47466f = iVar;
        rVar2.f47468h = new Ae.d(bVar, 28);
        q qVar = (q) j10.f14493c;
        if (qVar.f47448c != null) {
            throw new AssertionError("A PlatformViewsController can only be attached to a single output target.\nattach was called while the PlatformViewsController was already attached.");
        }
        qVar.f47448c = n;
        Ae.d dVar = new Ae.d(bVar, 27);
        qVar.f47452g = dVar;
        dVar.f804b = qVar.f47459p;
        rVar2.f47468h.f804b = j10;
        for (Ph.a aVar : ((HashMap) this.f8110c).values()) {
            if (this.f8108a) {
                aVar.onReattachedToActivityForConfigChanges((Ud.c) this.f8114g);
            } else {
                aVar.onAttachedToActivity((Ud.c) this.f8114g);
            }
        }
        this.f8108a = false;
    }

    public void c() {
        if (!g()) {
            Log.e("FlutterEngineCxnRegstry", "Attempted to detach plugins from an Activity when no Activity was attached.");
            return;
        }
        Yl.a.c("FlutterEngineConnectionRegistry#detachFromActivity");
        try {
            Iterator it = ((HashMap) this.f8110c).values().iterator();
            while (it.hasNext()) {
                ((Ph.a) it.next()).onDetachedFromActivity();
            }
            d();
            Trace.endSection();
        } catch (Throwable th2) {
            try {
                Trace.endSection();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    public void d() {
        c cVar = (c) this.f8111d;
        io.flutter.plugin.platform.r rVar = cVar.f8103r;
        Ae.d dVar = rVar.f47468h;
        if (dVar != null) {
            dVar.f804b = null;
        }
        rVar.c();
        rVar.f47468h = null;
        rVar.f47463c = null;
        rVar.f47466f = null;
        q qVar = cVar.f8104s;
        Ae.d dVar2 = qVar.f47452g;
        if (dVar2 != null) {
            dVar2.f804b = null;
        }
        Surface surface = qVar.n;
        if (surface != null) {
            surface.release();
            qVar.n = null;
            qVar.f47458o = null;
        }
        qVar.f47452g = null;
        qVar.f47448c = null;
        this.f8113f = null;
        this.f8114g = null;
    }

    public void e() {
        if (g()) {
            c();
        }
    }

    public InterfaceC1549B f(int i10) {
        s sVar;
        s c0496n;
        HashMap hashMap = (HashMap) this.f8110c;
        InterfaceC1549B interfaceC1549B = (InterfaceC1549B) hashMap.get(Integer.valueOf(i10));
        if (interfaceC1549B != null) {
            return interfaceC1549B;
        }
        HashMap hashMap2 = (HashMap) this.f8109b;
        s sVar2 = (s) hashMap2.get(Integer.valueOf(i10));
        if (sVar2 == null) {
            final InterfaceC0374g interfaceC0374g = (InterfaceC0374g) this.f8112e;
            interfaceC0374g.getClass();
            if (i10 == 0) {
                final Class asSubclass = DashMediaSource$Factory.class.asSubclass(InterfaceC1549B.class);
                final int i11 = 0;
                sVar = new s() { // from class: c3.o
                    @Override // gd.s
                    public final Object get() {
                        switch (i11) {
                            case 0:
                                return C1572p.f((Class) asSubclass, interfaceC0374g);
                            case 1:
                                return C1572p.f((Class) asSubclass, interfaceC0374g);
                            case 2:
                                return C1572p.f((Class) asSubclass, interfaceC0374g);
                            default:
                                return new Y(interfaceC0374g, (k3.q) ((Ih.d) asSubclass).f8111d);
                        }
                    }
                };
            } else if (i10 == 1) {
                final Class asSubclass2 = SsMediaSource$Factory.class.asSubclass(InterfaceC1549B.class);
                final int i12 = 1;
                sVar = new s() { // from class: c3.o
                    @Override // gd.s
                    public final Object get() {
                        switch (i12) {
                            case 0:
                                return C1572p.f((Class) asSubclass2, interfaceC0374g);
                            case 1:
                                return C1572p.f((Class) asSubclass2, interfaceC0374g);
                            case 2:
                                return C1572p.f((Class) asSubclass2, interfaceC0374g);
                            default:
                                return new Y(interfaceC0374g, (k3.q) ((Ih.d) asSubclass2).f8111d);
                        }
                    }
                };
            } else if (i10 != 2) {
                if (i10 == 3) {
                    c0496n = new C0496n(2, RtspMediaSource$Factory.class.asSubclass(InterfaceC1549B.class));
                } else {
                    if (i10 != 4) {
                        throw new IllegalArgumentException(j0.f.f(i10, "Unrecognized contentType: "));
                    }
                    final int i13 = 3;
                    c0496n = new s() { // from class: c3.o
                        @Override // gd.s
                        public final Object get() {
                            switch (i13) {
                                case 0:
                                    return C1572p.f((Class) this, interfaceC0374g);
                                case 1:
                                    return C1572p.f((Class) this, interfaceC0374g);
                                case 2:
                                    return C1572p.f((Class) this, interfaceC0374g);
                                default:
                                    return new Y(interfaceC0374g, (k3.q) ((Ih.d) this).f8111d);
                            }
                        }
                    };
                }
                sVar2 = c0496n;
                hashMap2.put(Integer.valueOf(i10), sVar2);
            } else {
                final Class asSubclass3 = HlsMediaSource$Factory.class.asSubclass(InterfaceC1549B.class);
                final int i14 = 2;
                sVar = new s() { // from class: c3.o
                    @Override // gd.s
                    public final Object get() {
                        switch (i14) {
                            case 0:
                                return C1572p.f((Class) asSubclass3, interfaceC0374g);
                            case 1:
                                return C1572p.f((Class) asSubclass3, interfaceC0374g);
                            case 2:
                                return C1572p.f((Class) asSubclass3, interfaceC0374g);
                            default:
                                return new Y(interfaceC0374g, (k3.q) ((Ih.d) asSubclass3).f8111d);
                        }
                    }
                };
            }
            sVar2 = sVar;
            hashMap2.put(Integer.valueOf(i10), sVar2);
        }
        InterfaceC1549B interfaceC1549B2 = (InterfaceC1549B) sVar2.get();
        Je.c cVar = (Je.c) this.f8114g;
        if (cVar != null) {
            interfaceC1549B2.e(cVar);
        }
        interfaceC1549B2.a((io.sentry.util.g) this.f8113f);
        interfaceC1549B2.d(this.f8108a);
        interfaceC1549B2.b();
        hashMap.put(Integer.valueOf(i10), interfaceC1549B2);
        return interfaceC1549B2;
    }

    public boolean g() {
        return ((U) this.f8113f) != null;
    }

    public synchronized boolean h() {
        boolean z5;
        Boolean bool = (Boolean) this.f8113f;
        if (bool != null) {
            z5 = bool.booleanValue();
        } else {
            try {
                z5 = ((FirebaseApp) this.f8110c).isDataCollectionDefaultEnabled();
            } catch (IllegalStateException unused) {
                z5 = false;
            }
        }
        Log.isLoggable("FirebaseCrashlytics", 3);
        return z5;
    }

    public d(Context context, c cVar, Mh.d dVar) {
        this.f8109b = new HashMap();
        this.f8110c = new HashMap();
        this.f8108a = false;
        new HashMap();
        new HashMap();
        new HashMap();
        this.f8111d = cVar;
        this.f8112e = new FlutterPlugin$FlutterPluginBinding(context, cVar, cVar.f8090c, cVar.f8089b, cVar.f8103r.f47461a, new C3.c(dVar));
    }

    public d(Context context) {
        this.f8109b = context;
        this.f8110c = C0537b.f8968c;
    }

    public d(k3.q qVar, io.sentry.util.g gVar) {
        this.f8111d = qVar;
        this.f8113f = gVar;
        this.f8109b = new HashMap();
        this.f8110c = new HashMap();
        this.f8108a = true;
    }
}
