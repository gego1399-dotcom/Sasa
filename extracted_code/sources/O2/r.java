package o2;

import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.os.DeadObjectException;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import android.webkit.WebView;
import io.sentry.android.core.D0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import nc.J0;
import nf.C4430a;

/* loaded from: classes.dex */
public final class r implements AutoCloseable {

    /* renamed from: j, reason: collision with root package name */
    public static final AtomicBoolean f53380j = new AtomicBoolean(true);

    /* renamed from: a, reason: collision with root package name */
    public final Object f53381a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public final J0 f53382b;

    /* renamed from: c, reason: collision with root package name */
    public final Xl.j f53383c;

    /* renamed from: d, reason: collision with root package name */
    public final AtomicReference f53384d;

    /* renamed from: e, reason: collision with root package name */
    public final Mg.p f53385e;

    /* renamed from: f, reason: collision with root package name */
    public Set f53386f;

    /* renamed from: g, reason: collision with root package name */
    public int f53387g;

    /* renamed from: h, reason: collision with root package name */
    public final ExecutorService f53388h;

    /* renamed from: i, reason: collision with root package name */
    public final HashSet f53389i;

    public r(Mg.p pVar, q qVar, Xl.j jVar) {
        J0 j02;
        if (Build.VERSION.SDK_INT >= 30) {
            j02 = new J0(3, new C4476a());
        } else {
            int i10 = 3;
            j02 = new J0(i10, new C4430a(i10));
        }
        this.f53382b = j02;
        this.f53388h = Executors.newCachedThreadPool(new p(this));
        this.f53385e = pVar;
        this.f53384d = new AtomicReference(qVar);
        this.f53383c = jVar;
        Xl.h hVar = (Xl.h) jVar;
        hVar.getClass();
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(Xl.j.f18511h);
            if (!hVar.f18509a.transact(2, obtain, obtain2, 0)) {
                throw new RemoteException("Method getSupportedFeatures is unimplemented.");
            }
            obtain2.readException();
            ArrayList<String> createStringArrayList = obtain2.createStringArrayList();
            obtain2.recycle();
            obtain.recycle();
            HashSet hashSet = new HashSet();
            if (createStringArrayList.contains("ISOLATE_TERMINATION")) {
                hashSet.add("JS_FEATURE_ISOLATE_TERMINATION");
            }
            if (createStringArrayList.contains("WASM_FROM_ARRAY_BUFFER")) {
                hashSet.add("JS_FEATURE_PROMISE_RETURN");
                hashSet.add("JS_FEATURE_PROVIDE_CONSUME_ARRAY_BUFFER");
                hashSet.add("JS_FEATURE_WASM_COMPILATION");
            }
            if (createStringArrayList.contains("ISOLATE_MAX_HEAP_SIZE_LIMIT")) {
                hashSet.add("JS_FEATURE_ISOLATE_MAX_HEAP_SIZE");
            }
            if (createStringArrayList.contains("EVALUATE_WITHOUT_TRANSACTION_LIMIT")) {
                hashSet.add("JS_FEATURE_EVALUATE_WITHOUT_TRANSACTION_LIMIT");
            }
            if (createStringArrayList.contains("CONSOLE_MESSAGING")) {
                hashSet.add("JS_FEATURE_CONSOLE_MESSAGING");
            }
            if (createStringArrayList.contains("ISOLATE_CLIENT")) {
                hashSet.add("JS_FEATURE_ISOLATE_CLIENT");
            }
            if (createStringArrayList.contains("EVALUATE_FROM_FD")) {
                hashSet.add("JS_FEATURE_EVALUATE_FROM_FD");
            }
            if (createStringArrayList.contains("MESSAGE_PORTS")) {
                hashSet.add("JS_FEATURE_MESSAGE_PORTS");
            }
            this.f53389i = hashSet;
            this.f53386f = new HashSet();
            this.f53387g = 1;
            ((InterfaceC4477b) j02.f52359b).a();
        } catch (Throwable th2) {
            obtain2.recycle();
            obtain.recycle();
            throw th2;
        }
    }

    public static v1.m a(Mg.p pVar) {
        PackageInfo currentWebViewPackage = WebView.getCurrentWebViewPackage();
        if (currentWebViewPackage == null || !c()) {
            throw new u();
        }
        ComponentName componentName = new ComponentName(currentWebViewPackage.packageName, "org.chromium.android_webview.js_sandbox.service.JsSandboxService0");
        Intent intent = new Intent();
        intent.setComponent(componentName);
        return Vb.c.B(new Ca.c(14, pVar, intent));
    }

    public static boolean c() {
        PackageInfo currentWebViewPackage = WebView.getCurrentWebViewPackage();
        if (currentWebViewPackage == null) {
            return false;
        }
        long W5 = za.f.W(currentWebViewPackage);
        if (W5 < 497600000) {
            return 495102400 <= W5 && W5 < 495200000;
        }
        return true;
    }

    public final Xl.d b(C4430a c4430a, n nVar) {
        synchronized (this.f53381a) {
            try {
                if (this.f53389i.contains("JS_FEATURE_ISOLATE_CLIENT")) {
                    return ((Xl.h) this.f53383c).F0(nVar);
                }
                if (this.f53389i.contains("JS_FEATURE_ISOLATE_MAX_HEAP_SIZE")) {
                    return ((Xl.h) this.f53383c).G0();
                }
                return ((Xl.h) this.f53383c).E0();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        Set set;
        synchronized (this.f53381a) {
            try {
                if (this.f53387g == 3) {
                    return;
                }
                q qVar = (q) this.f53384d.getAndSet(null);
                if (qVar != null) {
                    this.f53385e.unbindService(qVar);
                }
                f53380j.set(true);
                this.f53387g = 3;
                synchronized (this.f53381a) {
                    set = this.f53386f;
                    this.f53386f = Collections.EMPTY_SET;
                }
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    ((o) it.next()).c(new v(2, "sandbox closed"));
                }
                this.f53388h.shutdown();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void d(Exception exc) {
        if (exc instanceof DeadObjectException) {
            Log.e("JavaScriptSandbox", "Sandbox died before or during during remote call", exc);
        } else {
            Log.e("JavaScriptSandbox", "Killing sandbox due to exception", exc);
        }
        q qVar = (q) this.f53384d.getAndSet(null);
        Mg.p pVar = this.f53385e;
        if (qVar != null) {
            pVar.unbindService(qVar);
        }
        F1.b.f(pVar).execute(new D0(10, this));
    }

    public final void e() {
        int i10;
        o[] oVarArr;
        synchronized (this.f53381a) {
            try {
                if (this.f53387g != 1) {
                    return;
                }
                this.f53387g = 2;
                q qVar = (q) this.f53384d.getAndSet(null);
                if (qVar != null) {
                    this.f53385e.unbindService(qVar);
                }
                synchronized (this.f53381a) {
                    oVarArr = (o[]) this.f53386f.toArray(new o[0]);
                }
                for (o oVar : oVarArr) {
                    oVar.d();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void finalize() {
        try {
            ((InterfaceC4477b) this.f53382b.f52359b).b();
            close();
        } finally {
            super.finalize();
        }
    }
}
