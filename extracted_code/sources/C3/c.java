package C3;

import Bd.o;
import C2.AbstractC0209b;
import Em.InterfaceC0310o;
import Gl.L;
import Gl.w;
import K2.C0557w;
import K2.RunnableC0551p;
import K2.S;
import Kb.j;
import Kb.k;
import Kl.n;
import Od.p;
import P4.y;
import R1.F;
import Rh.A;
import Rh.C0844j;
import Rh.E;
import Rh.J;
import Sh.u;
import Vl.InterfaceC1021l;
import android.R;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.PointerIcon;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.inputmethod.InputMethodManager;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.internal.RemoteCall;
import com.google.android.gms.common.internal.TelemetryData;
import com.google.firebase.analytics.connector.AnalyticsConnector;
import com.google.gson.m;
import com.google.gson.x;
import com.huawei.hms.adapter.internal.AvailableCode;
import io.flutter.plugin.common.MethodChannel;
import java.net.Socket;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import tc.C4874j;

/* loaded from: classes.dex */
public class c implements InterfaceC0310o, I4.h, Oh.a, Sh.f, RemoteCall, Md.b, Nd.a, Md.a, Sh.b {

    /* renamed from: a, reason: collision with root package name */
    public Object f2418a;

    public /* synthetic */ c(Object obj) {
        this.f2418a = obj;
    }

    public static String p(Bundle bundle, String str) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        for (String str2 : bundle.keySet()) {
            jSONObject2.put(str2, bundle.get(str2));
        }
        jSONObject.put("name", str);
        jSONObject.put("parameters", jSONObject2);
        return jSONObject.toString();
    }

    @Override // Sh.f
    public void a(String str, Sh.d dVar) {
        ((Jh.i) this.f2418a).c(str, dVar, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.common.api.internal.RemoteCall
    public /* synthetic */ void accept(Object obj, Object obj2) {
        Api api = j.m;
        ((Kb.e) ((k) obj).getService()).K0((TelemetryData) this.f2418a);
        ((C4874j) obj2).b(null);
    }

    @Override // Sh.f
    public void c(String str, Sh.d dVar, io.sentry.hints.j jVar) {
        ((Jh.i) this.f2418a).c(str, dVar, jVar);
    }

    @Override // Sh.b
    public void d(Object obj, J j10) {
        HashMap hashMap;
        HashMap hashMap2;
        o oVar = (o) this.f2418a;
        if (((Zg.a) oVar.f1975d) == null) {
            j10.k(null);
            return;
        }
        hashMap = (HashMap) obj;
        String str = (String) hashMap.get("type");
        hashMap2 = (HashMap) hashMap.get("data");
        str.getClass();
        switch (str) {
            case "tooltip":
                String str2 = (String) hashMap2.get("message");
                if (str2 != null) {
                    io.flutter.view.f fVar = (io.flutter.view.f) ((Zg.a) oVar.f1975d).f19319b;
                    if (Build.VERSION.SDK_INT < 28) {
                        AccessibilityEvent e10 = fVar.e(0, 32);
                        e10.getText().add(str2);
                        fVar.i(e10);
                        break;
                    }
                }
                break;
            case "announce":
                String str3 = (String) hashMap2.get("message");
                if (str3 != null) {
                    Zg.a aVar = (Zg.a) oVar.f1975d;
                    if (Build.VERSION.SDK_INT >= 36) {
                        aVar.getClass();
                        Log.w("AccessibilityBridge", "Using AnnounceSemanticsEvent for accessibility is deprecated on Android. Migrate to using semantic properties for a more robust and accessible user experience.\nFlutter: If you are unsure why you are seeing this bug, it might be because you are using a widget that calls this method. See https://github.com/flutter/flutter/issues/165510 for more details.\nAndroid documentation: https://developer.android.com/reference/android/view/View#announceForAccessibility(java.lang.CharSequence)");
                    }
                    ((io.flutter.view.f) aVar.f19319b).f47583a.announceForAccessibility(str3);
                    break;
                }
                break;
            case "tap":
                Integer num = (Integer) hashMap.get("nodeId");
                if (num != null) {
                    Zg.a aVar2 = (Zg.a) oVar.f1975d;
                    ((io.flutter.view.f) aVar2.f19319b).h(num.intValue(), 1);
                    break;
                }
                break;
            case "focus":
                Integer num2 = (Integer) hashMap.get("nodeId");
                if (num2 != null) {
                    Zg.a aVar3 = (Zg.a) oVar.f1975d;
                    ((io.flutter.view.f) aVar3.f19319b).h(num2.intValue(), 8);
                    break;
                }
                break;
            case "longPress":
                Integer num3 = (Integer) hashMap.get("nodeId");
                if (num3 != null) {
                    Zg.a aVar4 = (Zg.a) oVar.f1975d;
                    ((io.flutter.view.f) aVar4.f19319b).h(num3.intValue(), 2);
                    break;
                }
                break;
        }
        j10.k(null);
    }

    @Override // Sh.f
    public void e(ByteBuffer byteBuffer, String str) {
        ((Jh.i) this.f2418a).f(str, byteBuffer, null);
    }

    @Override // Sh.f
    public void f(String str, ByteBuffer byteBuffer, Sh.e eVar) {
        ((Jh.i) this.f2418a).f(str, byteBuffer, eVar);
    }

    @Override // Nd.a
    public void g(Od.o oVar) {
        this.f2418a = oVar;
        Log.isLoggable("FirebaseCrashlytics", 3);
    }

    @Override // Em.InterfaceC0310o
    public Object h(Object obj) {
        Charset charset;
        L l10 = (L) obj;
        Gl.J j10 = l10.f5872a;
        if (j10 == null) {
            InterfaceC1021l c2 = l10.c();
            w b7 = l10.b();
            if (b7 == null || (charset = b7.a(kotlin.text.a.f50919a)) == null) {
                charset = kotlin.text.a.f50919a;
            }
            j10 = new Gl.J(c2, charset);
            l10.f5872a = j10;
        }
        Qe.a aVar = new Qe.a(j10);
        aVar.f12875b = false;
        try {
            Object b8 = ((x) this.f2418a).b(aVar);
            if (aVar.l() == 10) {
                return b8;
            }
            throw new m("JSON document was not fully consumed.");
        } finally {
            l10.close();
        }
    }

    @Override // Sh.f
    public io.sentry.hints.j i(Sh.m mVar) {
        return ((Jh.i) this.f2418a).i(mVar);
    }

    public void j(String str) {
        Uh.a aVar = (Uh.a) ((J) this.f2418a).f14492b;
        if (J.f14490d == null) {
            J.f14490d = new Dl.e();
        }
        aVar.setPointerIcon(PointerIcon.getSystemIcon(((Hh.w) aVar).getContext(), ((Integer) J.f14490d.getOrDefault(str, 1000)).intValue()));
    }

    public void k() {
        Socket socket;
        Kl.o oVar = (Kl.o) this.f2418a;
        Iterator it = oVar.f9349d.iterator();
        Intrinsics.c(it, "connections.iterator()");
        while (it.hasNext()) {
            n connection = (n) it.next();
            Intrinsics.c(connection, "connection");
            synchronized (connection) {
                if (connection.f9344p.isEmpty()) {
                    it.remove();
                    connection.f9340j = true;
                    socket = connection.f9334d;
                    Intrinsics.checkNotNull(socket);
                } else {
                    socket = null;
                }
            }
            if (socket != null) {
                Hl.b.e(socket);
            }
        }
        if (oVar.f9349d.isEmpty()) {
            oVar.f9347b.a();
        }
    }

    public String l(String str, String str2) {
        Th.a aVar = (Th.a) this.f2418a;
        Context context = aVar.f15826b;
        if (str2 != null) {
            Locale a2 = Th.a.a(str2);
            Configuration configuration = new Configuration(aVar.f15826b.getResources().getConfiguration());
            configuration.setLocale(a2);
            context = aVar.f15826b.createConfigurationContext(configuration);
        }
        int identifier = context.getResources().getIdentifier(str, "string", aVar.f15826b.getPackageName());
        if (identifier != 0) {
            return context.getResources().getString(identifier);
        }
        return null;
    }

    public void m() {
        View view = (View) this.f2418a;
        if (view != null) {
            ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    public void n(Exception exc) {
        AbstractC0209b.d("MediaCodecAudioRenderer", "Audio sink error", exc);
        C0557w c0557w = ((S) this.f2418a).f8938w1;
        Handler handler = c0557w.f9055a;
        if (handler != null) {
            handler.post(new RunnableC0551p(c0557w, exc, 1));
        }
    }

    public Wd.c o(JSONObject jSONObject) {
        Wd.e jVar;
        int i10 = jSONObject.getInt("settings_version");
        if (i10 != 3) {
            Log.e("FirebaseCrashlytics", "Could not determine SettingsJsonTransform for settings version " + i10 + ". Using default settings values.", null);
            jVar = new W4.f(7);
        } else {
            jVar = new io.sentry.hints.j(7);
        }
        return jVar.a((x5.f) this.f2418a, jSONObject);
    }

    public void q() {
        View view;
        View view2 = (View) this.f2418a;
        if (view2 == null) {
            return;
        }
        if (view2.isInEditMode() || view2.onCheckIsTextEditor()) {
            view2.requestFocus();
            view = view2;
        } else {
            view = view2.getRootView().findFocus();
        }
        if (view == null) {
            view = view2.getRootView().findViewById(R.id.content);
        }
        if (view == null || !view.hasWindowFocus()) {
            return;
        }
        view.post(new Nc.k(view, 1));
    }

    @Override // Md.b
    public void r(Bundle bundle, String str) {
        Od.o oVar = (Od.o) this.f2418a;
        if (oVar != null) {
            try {
                String str2 = "$A$:" + p(bundle, str);
                p pVar = oVar.f11348a;
                pVar.f11362p.f12446a.a(new Ha.a(pVar, System.currentTimeMillis() - pVar.f11352d, str2));
            } catch (JSONException unused) {
                Log.w("FirebaseCrashlytics", "Unable to serialize Firebase Analytics event to breadcrumb.", null);
            }
        }
    }

    @Override // Md.a
    public void v(Bundle bundle) {
        ((AnalyticsConnector) this.f2418a).logEvent("clx", "_ae", bundle);
    }

    public c(Jh.b bVar, int i10) {
        switch (i10) {
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                new MethodChannel(bVar, "flutter/sensitivecontent", u.f15103b, null).b(new A(this));
                break;
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                new MethodChannel(bVar, "flutter/spellcheck", u.f15103b, null).b(new E(this));
                break;
            default:
                C0844j c0844j = new C0844j();
                MethodChannel methodChannel = new MethodChannel(bVar, "flutter/navigation", Sh.m.f15102a, null);
                this.f2418a = methodChannel;
                methodChannel.b(c0844j);
                break;
        }
    }

    public c(int i10) {
        switch (i10) {
            case 14:
                this.f2418a = new LinkedHashSet();
                break;
            case 19:
                this.f2418a = y.J(Looper.getMainLooper());
                break;
            default:
                TimeUnit timeUnit = TimeUnit.MINUTES;
                Intrinsics.d(timeUnit, "timeUnit");
                this.f2418a = new Kl.o(Jl.e.f8617h);
                break;
        }
    }

    public c(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            F f6 = new F(view);
            f6.f13090b = view;
            this.f2418a = f6;
            return;
        }
        this.f2418a = new c((Object) view);
    }
}
