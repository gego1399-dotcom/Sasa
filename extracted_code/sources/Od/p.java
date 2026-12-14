package Od;

import android.content.Context;
import android.util.Log;
import com.google.firebase.FirebaseApp;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;
import tc.C4874j;

/* loaded from: classes.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public final Context f11349a;

    /* renamed from: b, reason: collision with root package name */
    public final Ih.d f11350b;

    /* renamed from: c, reason: collision with root package name */
    public final Ae.d f11351c;

    /* renamed from: d, reason: collision with root package name */
    public final long f11352d;

    /* renamed from: e, reason: collision with root package name */
    public Ae.d f11353e;

    /* renamed from: f, reason: collision with root package name */
    public Ae.d f11354f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f11355g;

    /* renamed from: h, reason: collision with root package name */
    public l f11356h;

    /* renamed from: i, reason: collision with root package name */
    public final v f11357i;

    /* renamed from: j, reason: collision with root package name */
    public final Ud.c f11358j;

    /* renamed from: k, reason: collision with root package name */
    public final Kd.a f11359k;

    /* renamed from: l, reason: collision with root package name */
    public final Kd.a f11360l;
    public final i m;
    public final Ld.c n;

    /* renamed from: o, reason: collision with root package name */
    public final C3.c f11361o;

    /* renamed from: p, reason: collision with root package name */
    public final Pd.e f11362p;

    public p(FirebaseApp firebaseApp, v vVar, Ld.c cVar, Ih.d dVar, Kd.a aVar, Kd.a aVar2, Ud.c cVar2, i iVar, C3.c cVar3, Pd.e eVar) {
        this.f11350b = dVar;
        firebaseApp.a();
        this.f11349a = firebaseApp.f32990a;
        this.f11357i = vVar;
        this.n = cVar;
        this.f11359k = aVar;
        this.f11360l = aVar2;
        this.f11358j = cVar2;
        this.m = iVar;
        this.f11361o = cVar3;
        this.f11362p = eVar;
        this.f11352d = System.currentTimeMillis();
        this.f11351c = new Ae.d(21);
    }

    public final void a(Wd.d dVar) {
        Pd.e.a();
        Pd.e.a();
        this.f11353e.o();
        Log.isLoggable("FirebaseCrashlytics", 2);
        try {
            try {
                this.f11359k.g(new o(this));
                l lVar = this.f11356h;
                lVar.getClass();
                try {
                    String f6 = lVar.f();
                    if (f6 != null) {
                        lVar.h("com.crashlytics.version-control-info", f6);
                    }
                } catch (IOException e10) {
                    Log.w("FirebaseCrashlytics", "Unable to save version control info", e10);
                }
            } catch (Exception e11) {
                Log.e("FirebaseCrashlytics", "Crashlytics encountered a problem during asynchronous initialization.", e11);
            }
            if (!dVar.b().f17981b.f17977a) {
                Log.isLoggable("FirebaseCrashlytics", 3);
                throw new RuntimeException("Collection of crash reports disabled in Crashlytics settings.");
            }
            if (!this.f11356h.d(dVar)) {
                Log.w("FirebaseCrashlytics", "Previous sessions could not be finalized.", null);
            }
            this.f11356h.i(((C4874j) ((AtomicReference) dVar.f17994i).get()).f55147a);
            c();
        } catch (Throwable th2) {
            c();
            throw th2;
        }
    }

    public final void b(Wd.d dVar) {
        Future<?> submit = this.f11362p.f12446a.f12441a.submit(new Aa.c(23, this, dVar));
        Log.isLoggable("FirebaseCrashlytics", 3);
        try {
            submit.get(3L, TimeUnit.SECONDS);
        } catch (InterruptedException e10) {
            Log.e("FirebaseCrashlytics", "Crashlytics was interrupted during initialization.", e10);
            Thread.currentThread().interrupt();
        } catch (ExecutionException e11) {
            Log.e("FirebaseCrashlytics", "Crashlytics encountered a problem during initialization.", e11);
        } catch (TimeoutException e12) {
            Log.e("FirebaseCrashlytics", "Crashlytics timed out during initialization.", e12);
        }
    }

    public final void c() {
        Pd.e.a();
        try {
            Ae.d dVar = this.f11353e;
            Ud.c cVar = (Ud.c) dVar.f804b;
            String str = (String) dVar.f803a;
            cVar.getClass();
            if (new File((File) cVar.f16225d, str).delete()) {
                return;
            }
            Log.w("FirebaseCrashlytics", "Initialization marker file was not properly removed.", null);
        } catch (Exception e10) {
            Log.e("FirebaseCrashlytics", "Problem encountered deleting Crashlytics initialization marker.", e10);
        }
    }
}
