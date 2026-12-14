package Hh;

import Em.U;
import I2.C0491i;
import Rh.C0838d;
import Rh.C0840f;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Trace;
import android.util.Log;
import android.view.View;
import androidx.fragment.app.N;
import com.adjust.sdk.Constants;
import com.shakebugs.shake.internal.domain.models.SystemEvent;
import e.C3077C;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.plugin.common.MethodChannel;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;

/* renamed from: Hh.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class ComponentCallbacks2C0456l extends androidx.fragment.app.I implements InterfaceC0448d, ComponentCallbacks2 {

    /* renamed from: H, reason: collision with root package name */
    public static final int f6580H = View.generateViewId();

    /* renamed from: E, reason: collision with root package name */
    public U f6582E;

    /* renamed from: D, reason: collision with root package name */
    public final ViewTreeObserverOnWindowFocusChangeListenerC0451g f6581D = new ViewTreeObserverOnWindowFocusChangeListenerC0451g(this);

    /* renamed from: F, reason: collision with root package name */
    public final ComponentCallbacks2C0456l f6583F = this;

    /* renamed from: G, reason: collision with root package name */
    public final C0452h f6584G = new C0452h(this);

    public ComponentCallbacks2C0456l() {
        setArguments(new Bundle());
    }

    @Override // Hh.InterfaceC0450f
    public final Ih.c Y() {
        F1.f activity = getActivity();
        if (!(activity instanceof InterfaceC0450f)) {
            return null;
        }
        getContext();
        return ((InterfaceC0450f) activity).Y();
    }

    @Override // Hh.InterfaceC0449e
    public final void a(Ih.c cVar) {
        F1.f activity = getActivity();
        if (activity instanceof InterfaceC0449e) {
            ((InterfaceC0449e) activity).a(cVar);
        }
    }

    @Override // Hh.InterfaceC0449e
    public final void b(Ih.c cVar) {
        F1.f activity = getActivity();
        if (activity instanceof InterfaceC0449e) {
            ((InterfaceC0449e) activity).b(cVar);
        }
    }

    public final String e0() {
        return getArguments().getString("cached_engine_id", null);
    }

    public final void f0() {
        if (i0("onBackPressed")) {
            U u = this.f6582E;
            u.c();
            Ih.c cVar = (Ih.c) u.f4404f;
            if (cVar != null) {
                ((MethodChannel) cVar.f8096i.f2418a).a("popRoute", null, null);
            } else {
                Log.w("FlutterActivityAndFragmentDelegate", "Invoked onBackPressed() before FlutterFragment was attached to an Activity.");
            }
        }
    }

    public final boolean g0() {
        boolean z5 = getArguments().getBoolean("destroy_engine_with_fragment", false);
        return (e0() != null || this.f6582E.f4399a) ? z5 : getArguments().getBoolean("destroy_engine_with_fragment", true);
    }

    public final boolean h0() {
        return getArguments().containsKey("enable_state_restoration") ? getArguments().getBoolean("enable_state_restoration") : e0() == null;
    }

    public final boolean i0(String str) {
        U u = this.f6582E;
        if (u == null) {
            Log.w("FlutterFragment", "FlutterFragment " + hashCode() + " " + str + " called after release.");
            return false;
        }
        if (u.f4402d) {
            return true;
        }
        Log.w("FlutterFragment", "FlutterFragment " + hashCode() + " " + str + " called after detach.");
        return false;
    }

    @Override // androidx.fragment.app.I
    public final void onActivityResult(int i10, int i11, Intent intent) {
        if (i0("onActivityResult")) {
            U u = this.f6582E;
            u.c();
            if (((Ih.c) u.f4404f) == null) {
                Log.w("FlutterActivityAndFragmentDelegate", "onActivityResult() invoked before FlutterFragment was attached to an Activity.");
                return;
            }
            Objects.toString(intent);
            Ih.d dVar = ((Ih.c) u.f4404f).f8091d;
            if (!dVar.g()) {
                Log.e("FlutterEngineCxnRegstry", "Attempted to notify ActivityAware plugins of onActivityResult, but no Activity was attached.");
                return;
            }
            Yl.a.c("FlutterEngineConnectionRegistry#onActivityResult");
            try {
                Ud.c cVar = (Ud.c) dVar.f8114g;
                cVar.getClass();
                Iterator it = new HashSet((HashSet) cVar.f16226e).iterator();
                while (true) {
                    boolean z5 = false;
                    while (it.hasNext()) {
                        if (((Sh.p) it.next()).onActivityResult(i10, i11, intent) || z5) {
                            z5 = true;
                        }
                    }
                    Trace.endSection();
                    return;
                }
            } catch (Throwable th2) {
                try {
                    Trace.endSection();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        }
    }

    @Override // androidx.fragment.app.I
    public final void onAttach(Context context) {
        io.flutter.plugin.platform.g gVar;
        super.onAttach(context);
        this.f6583F.getClass();
        U u = new U(this);
        this.f6582E = u;
        u.c();
        if (((Ih.c) u.f4404f) == null) {
            String e02 = ((ComponentCallbacks2C0456l) u.f4403e).e0();
            if (e02 != null) {
                Ih.c a2 = Ih.g.d().a(e02);
                u.f4404f = a2;
                u.f4399a = true;
                if (a2 == null) {
                    throw new IllegalStateException(A.B.m("The requested cached FlutterEngine did not exist in the FlutterEngineCache: '", e02, "'"));
                }
            } else {
                ComponentCallbacks2C0456l componentCallbacks2C0456l = (ComponentCallbacks2C0456l) u.f4403e;
                componentCallbacks2C0456l.getContext();
                Ih.c Y10 = componentCallbacks2C0456l.Y();
                u.f4404f = Y10;
                if (Y10 != null) {
                    u.f4399a = true;
                } else {
                    String string = ((ComponentCallbacks2C0456l) u.f4403e).getArguments().getString("cached_engine_group_id", null);
                    if (string != null) {
                        Ih.f b7 = Ih.g.c().b(string);
                        if (b7 == null) {
                            throw new IllegalStateException(A.B.m("The requested cached FlutterEngineGroup did not exist in the FlutterEngineGroupCache: '", string, "'"));
                        }
                        C0491i c0491i = new C0491i(((ComponentCallbacks2C0456l) u.f4403e).getContext());
                        u.a(c0491i);
                        u.f4404f = b7.a(c0491i);
                        u.f4399a = false;
                    } else {
                        Context context2 = ((ComponentCallbacks2C0456l) u.f4403e).getContext();
                        String[] stringArray = ((ComponentCallbacks2C0456l) u.f4403e).getArguments().getStringArray("initialization_args");
                        if (stringArray == null) {
                            stringArray = new String[0];
                        }
                        HashSet hashSet = new HashSet(Arrays.asList(stringArray));
                        Ih.f fVar = new Ih.f(context2, (String[]) hashSet.toArray(new String[hashSet.size()]));
                        C0491i c0491i2 = new C0491i(((ComponentCallbacks2C0456l) u.f4403e).getContext());
                        c0491i2.f7244a = false;
                        c0491i2.f7245b = ((ComponentCallbacks2C0456l) u.f4403e).h0();
                        u.a(c0491i2);
                        u.f4404f = fVar.a(c0491i2);
                        u.f4399a = false;
                    }
                }
            }
        }
        if (((ComponentCallbacks2C0456l) u.f4403e).getArguments().getBoolean("should_attach_engine_to_activity")) {
            Ih.d dVar = ((Ih.c) u.f4404f).f8091d;
            androidx.lifecycle.r lifecycle = ((ComponentCallbacks2C0456l) u.f4403e).getLifecycle();
            dVar.getClass();
            Yl.a.c("FlutterEngineConnectionRegistry#attachToActivity");
            try {
                U u6 = (U) dVar.f8113f;
                if (u6 != null) {
                    u6.b();
                }
                dVar.e();
                dVar.f8113f = u;
                N activity = ((ComponentCallbacks2C0456l) u.f4403e).getActivity();
                if (activity == null) {
                    throw new AssertionError("FlutterActivityAndFragmentDelegate's getAppComponent should only be queried after onAttach, when the host's activity should always be non-null");
                }
                dVar.b(activity, lifecycle);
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
        N activity2 = ((ComponentCallbacks2C0456l) u.f4403e).getActivity();
        ComponentCallbacks2C0456l componentCallbacks2C0456l2 = (ComponentCallbacks2C0456l) u.f4403e;
        Ih.c cVar = (Ih.c) u.f4404f;
        if (activity2 != null) {
            gVar = new io.flutter.plugin.platform.g(componentCallbacks2C0456l2.getActivity(), cVar.f8098k, componentCallbacks2C0456l2);
        } else {
            componentCallbacks2C0456l2.getClass();
            gVar = null;
        }
        u.f4406h = gVar;
        ComponentCallbacks2C0456l componentCallbacks2C0456l3 = (ComponentCallbacks2C0456l) u.f4403e;
        Ih.c cVar2 = (Ih.c) u.f4404f;
        componentCallbacks2C0456l3.getClass();
        u.f4407i = activity2 != null ? new Wh.a(f6580H, activity2, cVar2.m) : null;
        ((ComponentCallbacks2C0456l) u.f4403e).a((Ih.c) u.f4404f);
        u.f4402d = true;
        if (getArguments().getBoolean("should_automatically_handle_on_back_pressed", false)) {
            C3077C onBackPressedDispatcher = requireActivity().getOnBackPressedDispatcher();
            C0452h c0452h = this.f6584G;
            onBackPressedDispatcher.a(this, c0452h);
            c0452h.setEnabled(false);
        }
        context.registerComponentCallbacks(this);
    }

    @Override // androidx.fragment.app.I
    public final void onCreate(Bundle bundle) {
        byte[] bArr;
        Bundle bundle2;
        super.onCreate(bundle);
        if (bundle != null) {
            this.f6584G.setEnabled(bundle.getBoolean("enableOnBackInvokedCallbackState"));
        }
        U u = this.f6582E;
        u.c();
        if (bundle != null) {
            bundle2 = bundle.getBundle("plugins");
            bArr = bundle.getByteArray("framework");
        } else {
            bArr = null;
            bundle2 = null;
        }
        if (((ComponentCallbacks2C0456l) u.f4403e).h0()) {
            Rh.x xVar = ((Ih.c) u.f4404f).f8097j;
            xVar.f14549e = true;
            io.flutter.plugin.common.a aVar = xVar.f14548d;
            if (aVar != null) {
                aVar.success(Rh.x.a(bArr));
                xVar.f14548d = null;
                xVar.f14546b = bArr;
            } else if (xVar.f14550f) {
                xVar.f14547c.a(Constants.PUSH, Rh.x.a(bArr), new Rh.v(xVar, bArr));
            } else {
                xVar.f14546b = bArr;
            }
        }
        if (((ComponentCallbacks2C0456l) u.f4403e).getArguments().getBoolean("should_attach_engine_to_activity")) {
            Ih.d dVar = ((Ih.c) u.f4404f).f8091d;
            if (!dVar.g()) {
                Log.e("FlutterEngineCxnRegstry", "Attempted to notify ActivityAware plugins of onRestoreInstanceState, but no Activity was attached.");
                return;
            }
            Yl.a.c("FlutterEngineConnectionRegistry#onRestoreInstanceState");
            try {
                Iterator it = ((HashSet) ((Ud.c) dVar.f8114g).f16229h).iterator();
                while (it.hasNext()) {
                    ((Ph.b) it.next()).onRestoreInstanceState(bundle2);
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
    }

    /* JADX WARN: Can't wrap try/catch for region: R(31:0|1|(3:3|(1:5)(1:76)|6)(3:77|(1:79)(1:81)|80)|7|(6:9|(1:11)|12|(2:14|(3:16|(1:18)|19)(2:20|21))|23|24)|25|(1:27)|28|(1:30)|31|32|33|34|(2:(1:72)(1:38)|39)(1:73)|40|(2:43|41)|44|45|(2:48|46)|49|50|(2:53|51)|54|55|(2:58|56)|59|60|(2:63|61)|64|65|(6:67|(1:69)|12|(0)|23|24)(2:70|71)) */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x012b, code lost:
    
        android.util.Log.e("FlutterView", "TextServicesManager not supported by device, spell check disabled.");
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0283  */
    /* JADX WARN: Type inference failed for: r10v7, types: [android.view.View, io.flutter.embedding.engine.renderer.l] */
    @Override // androidx.fragment.app.I
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View onCreateView(android.view.LayoutInflater r17, android.view.ViewGroup r18, android.os.Bundle r19) {
        /*
            Method dump skipped, instructions count: 719
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Hh.ComponentCallbacks2C0456l.onCreateView(android.view.LayoutInflater, android.view.ViewGroup, android.os.Bundle):android.view.View");
    }

    @Override // androidx.fragment.app.I
    public final void onDestroyView() {
        super.onDestroyView();
        requireView().getViewTreeObserver().removeOnWindowFocusChangeListener(this.f6581D);
        if (i0("onDestroyView")) {
            this.f6582E.e();
        }
    }

    @Override // androidx.fragment.app.I
    public final void onDetach() {
        getContext().unregisterComponentCallbacks(this);
        super.onDetach();
        U u = this.f6582E;
        if (u == null) {
            toString();
            return;
        }
        u.f();
        U u6 = this.f6582E;
        u6.f4403e = null;
        u6.f4404f = null;
        u6.f4405g = null;
        u6.f4406h = null;
        u6.f4407i = null;
        this.f6582E = null;
    }

    @Override // androidx.fragment.app.I
    public final void onPause() {
        super.onPause();
        if (i0(SystemEvent.STATE_BACKGROUND)) {
            U u = this.f6582E;
            u.c();
            ((ComponentCallbacks2C0456l) u.f4403e).getClass();
            Ih.c cVar = (Ih.c) u.f4404f;
            if (cVar != null) {
                C0840f c0840f = cVar.f8094g;
                c0840f.a(3, c0840f.f14499c);
            }
        }
    }

    @Override // androidx.fragment.app.I
    public final void onRequestPermissionsResult(int i10, String[] strArr, int[] iArr) {
        if (i0("onRequestPermissionsResult")) {
            U u = this.f6582E;
            u.c();
            if (((Ih.c) u.f4404f) == null) {
                Log.w("FlutterActivityAndFragmentDelegate", "onRequestPermissionResult() invoked before FlutterFragment was attached to an Activity.");
                return;
            }
            Arrays.toString(strArr);
            Arrays.toString(iArr);
            Ih.d dVar = ((Ih.c) u.f4404f).f8091d;
            if (!dVar.g()) {
                Log.e("FlutterEngineCxnRegstry", "Attempted to notify ActivityAware plugins of onRequestPermissionsResult, but no Activity was attached.");
                return;
            }
            Yl.a.c("FlutterEngineConnectionRegistry#onRequestPermissionsResult");
            try {
                Iterator it = ((HashSet) ((Ud.c) dVar.f8114g).f16225d).iterator();
                while (true) {
                    boolean z5 = false;
                    while (it.hasNext()) {
                        if (((Sh.r) it.next()).a(i10, strArr, iArr) || z5) {
                            z5 = true;
                        }
                    }
                    Trace.endSection();
                    return;
                }
            } catch (Throwable th2) {
                try {
                    Trace.endSection();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        }
    }

    @Override // androidx.fragment.app.I
    public final void onResume() {
        super.onResume();
        if (i0(SystemEvent.STATE_FOREGROUND)) {
            U u = this.f6582E;
            u.c();
            ((Ih.c) u.f4404f).f8089b.g();
            ((ComponentCallbacks2C0456l) u.f4403e).getClass();
            Ih.c cVar = (Ih.c) u.f4404f;
            if (cVar != null) {
                C0840f c0840f = cVar.f8094g;
                c0840f.a(2, c0840f.f14499c);
            }
        }
    }

    @Override // androidx.fragment.app.I
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        if (i0("onSaveInstanceState")) {
            U u = this.f6582E;
            u.c();
            if (((ComponentCallbacks2C0456l) u.f4403e).h0()) {
                bundle.putByteArray("framework", ((Ih.c) u.f4404f).f8097j.f14546b);
            }
            if (((ComponentCallbacks2C0456l) u.f4403e).getArguments().getBoolean("should_attach_engine_to_activity")) {
                Bundle bundle2 = new Bundle();
                Ih.d dVar = ((Ih.c) u.f4404f).f8091d;
                if (dVar.g()) {
                    Yl.a.c("FlutterEngineConnectionRegistry#onSaveInstanceState");
                    try {
                        Iterator it = ((HashSet) ((Ud.c) dVar.f8114g).f16229h).iterator();
                        while (it.hasNext()) {
                            ((Ph.b) it.next()).onSaveInstanceState(bundle2);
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
                } else {
                    Log.e("FlutterEngineCxnRegstry", "Attempted to notify ActivityAware plugins of onSaveInstanceState, but no Activity was attached.");
                }
                bundle.putBundle("plugins", bundle2);
            }
            if (((ComponentCallbacks2C0456l) u.f4403e).e0() == null || ((ComponentCallbacks2C0456l) u.f4403e).g0()) {
                return;
            }
            bundle.putBoolean("enableOnBackInvokedCallbackState", ((ComponentCallbacks2C0456l) u.f4403e).f6584G.isEnabled());
        }
    }

    @Override // androidx.fragment.app.I
    public final void onStart() {
        super.onStart();
        if (i0("onStart")) {
            U u = this.f6582E;
            u.c();
            if (((ComponentCallbacks2C0456l) u.f4403e).e0() == null && !((Ih.c) u.f4404f).f8090c.f8502f) {
                String string = ((ComponentCallbacks2C0456l) u.f4403e).getArguments().getString("initial_route");
                if (string == null && (string = u.d(((ComponentCallbacks2C0456l) u.f4403e).getActivity().getIntent())) == null) {
                    string = "/";
                }
                String string2 = ((ComponentCallbacks2C0456l) u.f4403e).getArguments().getString("dart_entrypoint_uri");
                ((ComponentCallbacks2C0456l) u.f4403e).getArguments().getString("dart_entrypoint", "main");
                ((MethodChannel) ((Ih.c) u.f4404f).f8096i.f2418a).a("setInitialRoute", string, null);
                String string3 = ((ComponentCallbacks2C0456l) u.f4403e).getArguments().getString("app_bundle_path");
                if (string3 == null || string3.isEmpty()) {
                    string3 = (String) ((Mh.d) Bd.o.M().f1973b).f10317d.f9293c;
                }
                ((Ih.c) u.f4404f).f8090c.d(string2 == null ? new Jh.a(string3, ((ComponentCallbacks2C0456l) u.f4403e).getArguments().getString("dart_entrypoint", "main")) : new Jh.a(string3, string2, ((ComponentCallbacks2C0456l) u.f4403e).getArguments().getString("dart_entrypoint", "main")), ((ComponentCallbacks2C0456l) u.f4403e).getArguments().getStringArrayList("dart_entrypoint_args"));
            }
            Integer num = (Integer) u.f4409k;
            if (num != null) {
                ((w) u.f4405g).setVisibility(num.intValue());
            }
        }
    }

    @Override // androidx.fragment.app.I
    public final void onStop() {
        super.onStop();
        if (i0("onStop")) {
            U u = this.f6582E;
            u.c();
            ((ComponentCallbacks2C0456l) u.f4403e).getClass();
            Ih.c cVar = (Ih.c) u.f4404f;
            if (cVar != null) {
                C0840f c0840f = cVar.f8094g;
                c0840f.a(5, c0840f.f14499c);
            }
            u.f4409k = Integer.valueOf(((w) u.f4405g).getVisibility());
            ((w) u.f4405g).setVisibility(8);
            Ih.c cVar2 = (Ih.c) u.f4404f;
            if (cVar2 != null) {
                cVar2.f8089b.e(40);
            }
        }
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i10) {
        if (i0("onTrimMemory")) {
            U u = this.f6582E;
            u.c();
            Ih.c cVar = (Ih.c) u.f4404f;
            if (cVar != null) {
                if (u.f4401c && i10 >= 10) {
                    FlutterJNI flutterJNI = cVar.f8090c.f8497a;
                    if (flutterJNI.isAttached()) {
                        flutterJNI.notifyLowMemoryWarning();
                    }
                    C0838d c0838d = ((Ih.c) u.f4404f).f8101p;
                    c0838d.getClass();
                    HashMap hashMap = new HashMap(1);
                    hashMap.put("type", "memoryPressure");
                    c0838d.f14494a.p(hashMap, null);
                }
                ((Ih.c) u.f4404f).f8089b.e(i10);
                io.flutter.plugin.platform.r rVar = ((Ih.c) u.f4404f).f8103r;
                if (i10 < 40) {
                    rVar.getClass();
                    return;
                }
                Iterator it = rVar.f47470j.values().iterator();
                while (it.hasNext()) {
                    ((io.flutter.plugin.platform.B) it.next()).a();
                }
            }
        }
    }

    @Override // androidx.fragment.app.I
    public final void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        view.getViewTreeObserver().addOnWindowFocusChangeListener(this.f6581D);
    }
}
