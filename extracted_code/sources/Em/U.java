package Em;

import Hh.C0446b;
import Hh.ComponentCallbacks2C0456l;
import Hh.ViewTreeObserverOnPreDrawListenerC0447c;
import I2.C0491i;
import Rh.C0840f;
import android.content.Intent;
import android.net.Uri;
import android.os.Trace;
import android.util.Log;
import android.util.SparseArray;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.embedding.engine.plugins.FlutterPlugin$FlutterPluginBinding;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class U {

    /* renamed from: a, reason: collision with root package name */
    public boolean f4399a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f4400b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f4401c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f4402d;

    /* renamed from: e, reason: collision with root package name */
    public Object f4403e;

    /* renamed from: f, reason: collision with root package name */
    public Object f4404f;

    /* renamed from: g, reason: collision with root package name */
    public Object f4405g;

    /* renamed from: h, reason: collision with root package name */
    public Object f4406h;

    /* renamed from: i, reason: collision with root package name */
    public Object f4407i;

    /* renamed from: j, reason: collision with root package name */
    public Object f4408j;

    /* renamed from: k, reason: collision with root package name */
    public Object f4409k;

    /* renamed from: l, reason: collision with root package name */
    public final Object f4410l;

    public U(T t9) {
        this.f4403e = t9.f4379b;
        this.f4404f = t9.f4380c;
        this.f4405g = t9.f4378a.f4424c;
        this.f4406h = t9.f4390o;
        this.f4407i = t9.f4394s;
        this.f4408j = t9.f4395t;
        this.f4409k = t9.u;
        this.f4399a = t9.f4391p;
        this.f4400b = t9.f4392q;
        this.f4401c = t9.f4393r;
        this.f4410l = t9.f4397w;
        this.f4402d = t9.f4398x;
    }

    public void a(C0491i c0491i) {
        String string = ((ComponentCallbacks2C0456l) this.f4403e).getArguments().getString("app_bundle_path");
        if (string == null || string.isEmpty()) {
            string = (String) ((Mh.d) Bd.o.M().f1973b).f10317d.f9293c;
        }
        Jh.a aVar = new Jh.a(string, ((ComponentCallbacks2C0456l) this.f4403e).getArguments().getString("dart_entrypoint", "main"));
        String string2 = ((ComponentCallbacks2C0456l) this.f4403e).getArguments().getString("initial_route");
        if (string2 == null && (string2 = d(((ComponentCallbacks2C0456l) this.f4403e).getActivity().getIntent())) == null) {
            string2 = "/";
        }
        c0491i.f7247d = aVar;
        c0491i.f7248e = string2;
        c0491i.f7249f = ((ComponentCallbacks2C0456l) this.f4403e).getArguments().getStringArrayList("dart_entrypoint_args");
    }

    public void b() {
        if (((ComponentCallbacks2C0456l) this.f4403e).g0()) {
            throw new AssertionError("The internal FlutterEngine created by " + ((ComponentCallbacks2C0456l) this.f4403e) + " has been attached to by another activity. To persist a FlutterEngine beyond the ownership of this activity, explicitly create a FlutterEngine");
        }
        ComponentCallbacks2C0456l componentCallbacks2C0456l = (ComponentCallbacks2C0456l) this.f4403e;
        componentCallbacks2C0456l.getClass();
        Log.w("FlutterFragment", "FlutterFragment " + componentCallbacks2C0456l + " connection to the engine " + ((Ih.c) componentCallbacks2C0456l.f6582E.f4404f) + " evicted by another attaching activity");
        U u = componentCallbacks2C0456l.f6582E;
        if (u != null) {
            u.e();
            componentCallbacks2C0456l.f6582E.f();
        }
    }

    public void c() {
        if (((ComponentCallbacks2C0456l) this.f4403e) == null) {
            throw new IllegalStateException("Cannot execute method on a destroyed FlutterActivityAndFragmentDelegate.");
        }
    }

    public String d(Intent intent) {
        Uri data;
        if (!((ComponentCallbacks2C0456l) this.f4403e).getArguments().getBoolean("handle_deeplinking") || (data = intent.getData()) == null) {
            return null;
        }
        return data.toString();
    }

    public void e() {
        c();
        if (((ViewTreeObserverOnPreDrawListenerC0447c) this.f4408j) != null) {
            ((Hh.w) this.f4405g).getViewTreeObserver().removeOnPreDrawListener((ViewTreeObserverOnPreDrawListenerC0447c) this.f4408j);
            this.f4408j = null;
        }
        Hh.w wVar = (Hh.w) this.f4405g;
        if (wVar != null) {
            wVar.b();
            Hh.w wVar2 = (Hh.w) this.f4405g;
            wVar2.f6623h.remove((C0446b) this.f4410l);
        }
    }

    public void f() {
        if (this.f4402d) {
            c();
            ((ComponentCallbacks2C0456l) this.f4403e).b((Ih.c) this.f4404f);
            if (((ComponentCallbacks2C0456l) this.f4403e).getArguments().getBoolean("should_attach_engine_to_activity")) {
                if (((ComponentCallbacks2C0456l) this.f4403e).getActivity().isChangingConfigurations()) {
                    Ih.d dVar = ((Ih.c) this.f4404f).f8091d;
                    if (dVar.g()) {
                        Yl.a.c("FlutterEngineConnectionRegistry#detachFromActivityForConfigChanges");
                        try {
                            dVar.f8108a = true;
                            Iterator it = ((HashMap) dVar.f8110c).values().iterator();
                            while (it.hasNext()) {
                                ((Ph.a) it.next()).onDetachedFromActivityForConfigChanges();
                            }
                            dVar.d();
                            Trace.endSection();
                        } finally {
                        }
                    } else {
                        Log.e("FlutterEngineCxnRegstry", "Attempted to detach plugins from an Activity when no Activity was attached.");
                    }
                } else {
                    ((Ih.c) this.f4404f).f8091d.c();
                }
            }
            io.flutter.plugin.platform.g gVar = (io.flutter.plugin.platform.g) this.f4406h;
            if (gVar != null) {
                gVar.f47425b.f804b = null;
                this.f4406h = null;
            }
            Wh.a aVar = (Wh.a) this.f4407i;
            if (aVar != null) {
                aVar.f18028c.f2418a = null;
                aVar.f18026a = null;
                this.f4407i = null;
            }
            ((ComponentCallbacks2C0456l) this.f4403e).getClass();
            Ih.c cVar = (Ih.c) this.f4404f;
            if (cVar != null) {
                C0840f c0840f = cVar.f8094g;
                c0840f.a(1, c0840f.f14499c);
            }
            if (((ComponentCallbacks2C0456l) this.f4403e).g0()) {
                Ih.c cVar2 = (Ih.c) this.f4404f;
                FlutterJNI flutterJNI = cVar2.f8088a;
                Iterator it2 = cVar2.u.iterator();
                while (it2.hasNext()) {
                    ((Ih.b) it2.next()).b();
                }
                Ih.d dVar2 = cVar2.f8091d;
                dVar2.e();
                HashMap hashMap = (HashMap) dVar2.f8109b;
                Iterator it3 = new HashSet(hashMap.keySet()).iterator();
                while (it3.hasNext()) {
                    Class cls = (Class) it3.next();
                    Oh.b bVar = (Oh.b) hashMap.get(cls);
                    if (bVar != null) {
                        Yl.a.c("FlutterEngineConnectionRegistry#remove ".concat(cls.getSimpleName()));
                        try {
                            if (bVar instanceof Ph.a) {
                                if (dVar2.g()) {
                                    ((Ph.a) bVar).onDetachedFromActivity();
                                }
                                ((HashMap) dVar2.f8110c).remove(cls);
                            }
                            bVar.onDetachedFromEngine((FlutterPlugin$FlutterPluginBinding) dVar2.f8112e);
                            hashMap.remove(cls);
                            Trace.endSection();
                        } finally {
                        }
                    }
                }
                hashMap.clear();
                io.flutter.plugin.platform.r rVar = cVar2.f8103r;
                SparseArray sparseArray = rVar.f47472l;
                while (sparseArray.size() > 0) {
                    rVar.f47480w.s(sparseArray.keyAt(0));
                }
                io.flutter.plugin.platform.q qVar = cVar2.f8104s;
                SparseArray sparseArray2 = qVar.f47454i;
                while (sparseArray2.size() > 0) {
                    qVar.f47459p.s(sparseArray2.keyAt(0));
                }
                cVar2.f8090c.f8497a.setPlatformMessageHandler(null);
                flutterJNI.removeEngineLifecycleListener(cVar2.f8107w);
                flutterJNI.setDeferredComponentManager(null);
                flutterJNI.detachFromNativeAndReleaseResources();
                Bd.o.M().getClass();
                Ih.c.f8087y.remove(Long.valueOf(cVar2.f8106v));
                if (((ComponentCallbacks2C0456l) this.f4403e).e0() != null) {
                    Ih.g.d().g(((ComponentCallbacks2C0456l) this.f4403e).e0());
                }
                this.f4404f = null;
            }
            this.f4402d = false;
        }
    }

    public U(ComponentCallbacks2C0456l componentCallbacks2C0456l) {
        this.f4410l = new C0446b(0, this);
        this.f4403e = componentCallbacks2C0456l;
        this.f4401c = false;
    }
}
