package P2;

import C2.InterfaceC0214g;
import C2.P;
import C4.w;
import L6.E;
import Qk.AbstractC0744z;
import Rh.C;
import S0.AbstractC0882q;
import S0.E0;
import Uj.C0945b0;
import Uj.F;
import Uj.H;
import Uj.J;
import Uj.L;
import Uj.N;
import Uj.Y;
import Uj.e0;
import Uj.r0;
import ak.C1195n;
import ak.InterfaceC1191j;
import ak.InterfaceC1193l;
import ak.InterfaceC1200s;
import ak.InterfaceC1201t;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.media.MediaCodec;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.GestureDetector;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import androidx.compose.ui.node.LayoutNode;
import bk.InterfaceC1536h;
import com.checkout.components.interfaces.component.CardCvvTokenizeHandler;
import com.google.android.gms.dynamic.DeferredLifecycleHelper;
import com.google.android.gms.dynamic.LifecycleDelegate;
import com.google.android.gms.dynamic.OnDelegateCreatedListener;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import dk.AbstractC3003C;
import dk.AbstractC3012h;
import dk.C3001A;
import dk.C3013i;
import dk.I;
import dk.K;
import dk.S;
import dk.y;
import g0.AbstractC3328c;
import h1.AbstractC3533l;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import zk.C5435f;

/* loaded from: classes3.dex */
public class u implements Pk.n, H3.m, Pf.a, InterfaceC1200s, T2.m, w, OnDelegateCreatedListener, InterfaceC1193l, CardCvvTokenizeHandler {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12195a;

    /* renamed from: b, reason: collision with root package name */
    public Object f12196b;

    public /* synthetic */ u(int i10, char c2) {
        this.f12195a = i10;
    }

    @Override // ak.InterfaceC1193l
    public Object A(C3013i c3013i, Object obj) {
        return G(c3013i, obj);
    }

    @Override // ak.InterfaceC1200s
    public InterfaceC1200s B() {
        return this;
    }

    @Override // ak.InterfaceC1200s
    public InterfaceC1200s C() {
        return this;
    }

    @Override // ak.InterfaceC1200s
    public InterfaceC1200s E(List parameters) {
        Intrinsics.d(parameters, "parameters");
        return this;
    }

    @Override // ak.InterfaceC1200s
    public InterfaceC1200s F(AbstractC0744z type) {
        Intrinsics.d(type, "type");
        return this;
    }

    @Override // ak.InterfaceC1193l
    public Object G(InterfaceC1201t interfaceC1201t, Object obj) {
        Unit data = (Unit) obj;
        Intrinsics.d(data, "data");
        return new H((F) this.f12196b, interfaceC1201t);
    }

    @Override // H3.m
    public int H() {
        return 2;
    }

    @Override // ak.InterfaceC1193l
    public Object I(y yVar, Object obj) {
        return null;
    }

    @Override // ak.InterfaceC1200s
    public InterfaceC1200s J() {
        return this;
    }

    public JSONObject K(View view) {
        switch (this.f12195a) {
            case 20:
                JSONObject a2 = Wf.c.a(0, 0, 0, 0);
                try {
                    a2.put("noOutputDevice", Wf.b.f18018a[AbstractC3328c.d(android.support.v4.media.session.a.d() != 1 ? 2 : com.bumptech.glide.d.f25489c)] == 1);
                } catch (JSONException e10) {
                    com.bumptech.glide.c.f(4, e10, "Error with setting output device status");
                }
                return a2;
            default:
                int[] iArr = (int[]) this.f12196b;
                if (view == null) {
                    return Wf.c.a(0, 0, 0, 0);
                }
                int width = view.getWidth();
                int height = view.getHeight();
                view.getLocationOnScreen(iArr);
                return Wf.c.a(iArr[0], iArr[1], width, height);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void L(View view, JSONObject jSONObject, Xf.a aVar, boolean z5, boolean z6) {
        switch (this.f12195a) {
            case 20:
                ArrayList arrayList = new ArrayList();
                Of.c cVar = Of.c.f11405c;
                if (cVar != null) {
                    Collection unmodifiableCollection = Collections.unmodifiableCollection(cVar.f11407b);
                    IdentityHashMap identityHashMap = new IdentityHashMap((unmodifiableCollection.size() * 2) + 3);
                    Iterator it = unmodifiableCollection.iterator();
                    while (it.hasNext()) {
                        View view2 = (View) ((Kf.l) it.next()).f9223d.get();
                        if (view2 != null && view2.isAttachedToWindow() && view2.isShown()) {
                            View view3 = view2;
                            while (true) {
                                if (view3 == null) {
                                    View rootView = view2.getRootView();
                                    if (rootView != null && !identityHashMap.containsKey(rootView)) {
                                        identityHashMap.put(rootView, rootView);
                                        float z10 = rootView.getZ();
                                        int size = arrayList.size();
                                        while (size > 0 && ((View) arrayList.get(size - 1)).getZ() > z10) {
                                            size--;
                                        }
                                        arrayList.add(size, rootView);
                                    }
                                } else {
                                    if (view3.getAlpha() == BitmapDescriptorFactory.HUE_RED) {
                                        break;
                                    }
                                    Object parent = view3.getParent();
                                    view3 = parent instanceof View ? (View) parent : null;
                                }
                            }
                        }
                    }
                }
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    aVar.a((View) it2.next(), (u) this.f12196b, jSONObject, z6);
                }
                break;
            default:
                if (view instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view;
                    int i10 = 0;
                    if (!z5) {
                        while (i10 < viewGroup.getChildCount()) {
                            aVar.a(viewGroup.getChildAt(i10), this, jSONObject, z6);
                            i10++;
                        }
                        break;
                    } else {
                        HashMap hashMap = new HashMap();
                        while (i10 < viewGroup.getChildCount()) {
                            View childAt = viewGroup.getChildAt(i10);
                            ArrayList arrayList2 = (ArrayList) hashMap.get(Float.valueOf(childAt.getZ()));
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                                hashMap.put(Float.valueOf(childAt.getZ()), arrayList2);
                            }
                            arrayList2.add(childAt);
                            i10++;
                        }
                        ArrayList arrayList3 = new ArrayList(hashMap.keySet());
                        Collections.sort(arrayList3);
                        Iterator it3 = arrayList3.iterator();
                        while (it3.hasNext()) {
                            Iterator it4 = ((ArrayList) hashMap.get((Float) it3.next())).iterator();
                            while (it4.hasNext()) {
                                aVar.a((View) it4.next(), this, jSONObject, z6);
                            }
                        }
                        break;
                    }
                }
                break;
        }
    }

    public void M(LayoutNode layoutNode) {
        if (!layoutNode.J()) {
            P0.a.b("DepthSortedSet.add called on an unattached node");
        }
        ((E0) this.f12196b).add(layoutNode);
    }

    public void N(int i10, S1.f fVar, String str, Bundle bundle) {
    }

    public WebView O() {
        return (WebView) this.f12196b;
    }

    public void P(String str) {
        WebView O6 = O();
        if (O6 == null || TextUtils.isEmpty(str)) {
            return;
        }
        String p10 = C.p("javascript: ", str);
        try {
            try {
                O6.evaluateJavascript(str, null);
            } catch (IllegalStateException unused) {
                O6.loadUrl(p10);
            }
        } catch (Exception e10) {
            com.bumptech.glide.c.l("Unable to inject javascript: " + e10.getMessage());
        }
    }

    public S1.f Q(int i10) {
        return null;
    }

    public S1.f R(int i10) {
        return null;
    }

    public Activity S() {
        return (Activity) this.f12196b;
    }

    public Pattern T(String str) {
        Object obj;
        C3.h hVar = (C3.h) this.f12196b;
        synchronized (hVar) {
            obj = ((Se.a) hVar.f2541c).get(str);
        }
        Pattern pattern = (Pattern) obj;
        if (pattern != null) {
            return pattern;
        }
        Pattern compile = Pattern.compile(str);
        C3.h hVar2 = (C3.h) this.f12196b;
        synchronized (hVar2) {
            ((Se.a) hVar2.f2541c).put(str, compile);
        }
        return compile;
    }

    public boolean U(CharSequence charSequence, Re.i iVar) {
        String str = iVar.f14420b;
        if (str.length() != 0) {
            Matcher matcher = ((u) this.f12196b).T(str).matcher(charSequence);
            return matcher.lookingAt() && matcher.matches();
        }
        return false;
    }

    public boolean V(int i10, int i11, Bundle bundle) {
        return false;
    }

    public boolean W(LayoutNode layoutNode) {
        if (!layoutNode.J()) {
            P0.a.b("DepthSortedSet.remove called on an unattached node");
        }
        return ((E0) this.f12196b).remove(layoutNode);
    }

    public void X(Intent intent, int i10) {
        ((Activity) this.f12196b).startActivityForResult(intent, i10);
    }

    @Override // Pf.a
    public void a(String str) {
        WebView O6 = O();
        if (O6 != null) {
            Handler handler = O6.getHandler();
            if (handler == null) {
                handler = new Handler(Looper.getMainLooper());
            }
            if (Looper.myLooper() == handler.getLooper()) {
                P(str);
            } else {
                handler.post(new Aa.c(28, this, str));
            }
        }
    }

    @Override // T2.m
    public void b(Bundle bundle) {
        ((MediaCodec) this.f12196b).setParameters(bundle);
    }

    @Override // ak.InterfaceC1200s
    public InterfaceC1201t build() {
        return (Sk.b) this.f12196b;
    }

    @Override // T2.m
    public void c(int i10, int i11, int i12, long j10) {
        ((MediaCodec) this.f12196b).queueInputBuffer(i10, 0, i11, j10, i12);
    }

    @Override // ak.InterfaceC1200s
    public InterfaceC1200s d(C1195n visibility) {
        Intrinsics.d(visibility, "visibility");
        return this;
    }

    @Override // ak.InterfaceC1193l
    public Object e(I descriptor, Object obj) {
        Unit data = (Unit) obj;
        F f6 = (F) this.f12196b;
        Intrinsics.d(descriptor, "descriptor");
        Intrinsics.d(data, "data");
        int i10 = (descriptor.f42796t != null ? 1 : 0) + (descriptor.u != null ? 1 : 0);
        if (descriptor.f42784f) {
            if (i10 == 0) {
                return new J(f6, descriptor);
            }
            if (i10 == 1) {
                return new L(f6, descriptor);
            }
            if (i10 == 2) {
                return new N(f6, descriptor);
            }
        } else {
            if (i10 == 0) {
                return new Y(f6, descriptor);
            }
            if (i10 == 1) {
                return new C0945b0(f6, descriptor);
            }
            if (i10 == 2) {
                return new e0(f6, descriptor);
            }
        }
        throw new r0("Unsupported property: " + descriptor);
    }

    @Override // ak.InterfaceC1193l
    public Object f(dk.u uVar, Object obj) {
        return null;
    }

    @Override // T2.m
    public void flush() {
    }

    @Override // ak.InterfaceC1200s
    public InterfaceC1200s g(List parameters) {
        Intrinsics.d(parameters, "parameters");
        return this;
    }

    @Override // H3.m
    public void h(byte[] bArr, int i10, int i11, H3.l lVar, InterfaceC0214g interfaceC0214g) {
        B2.b a2;
        C2.y yVar = (C2.y) this.f12196b;
        yVar.K(i10 + i11, bArr);
        yVar.M(i10);
        ArrayList arrayList = new ArrayList();
        while (yVar.a() > 0) {
            P4.y.j("Incomplete Mp4Webvtt Top Level box header found.", yVar.a() >= 8);
            int m = yVar.m();
            if (yVar.m() == 1987343459) {
                int i12 = m - 8;
                CharSequence charSequence = null;
                B2.a aVar = null;
                while (i12 > 0) {
                    P4.y.j("Incomplete vtt cue box header found.", i12 >= 8);
                    int m6 = yVar.m();
                    int m8 = yVar.m();
                    int i13 = m6 - 8;
                    byte[] bArr2 = yVar.f2399a;
                    int i14 = yVar.f2400b;
                    String str = P.f2293a;
                    String str2 = new String(bArr2, i14, i13, StandardCharsets.UTF_8);
                    yVar.N(i13);
                    i12 = (i12 - 8) - i13;
                    if (m8 == 1937011815) {
                        Q3.g gVar = new Q3.g();
                        Q3.h.e(str2, gVar);
                        aVar = gVar.a();
                    } else if (m8 == 1885436268) {
                        charSequence = Q3.h.f(null, str2.trim(), Collections.EMPTY_LIST);
                    }
                }
                if (charSequence == null) {
                    charSequence = "";
                }
                if (aVar != null) {
                    aVar.f1409a = charSequence;
                    aVar.f1410b = null;
                    a2 = aVar.a();
                } else {
                    Pattern pattern = Q3.h.f12755a;
                    Q3.g gVar2 = new Q3.g();
                    gVar2.f12746c = charSequence;
                    a2 = gVar2.a().a();
                }
                arrayList.add(a2);
            } else {
                yVar.N(m - 8);
            }
        }
        interfaceC0214g.accept(new H3.b(arrayList, -9223372036854775807L, -9223372036854775807L));
    }

    @Override // ak.InterfaceC1193l
    public Object i(AbstractC3012h abstractC3012h, Object obj) {
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x008c A[Catch: Exception -> 0x0033, IOException -> 0x0036, u -> 0x0039, t -> 0x003d, CancellationException -> 0x0041, TryCatch #2 {t -> 0x003d, u -> 0x0039, IOException -> 0x0036, CancellationException -> 0x0041, Exception -> 0x0033, blocks: (B:11:0x002f, B:12:0x007e, B:14:0x008c, B:18:0x0093, B:20:0x0098, B:25:0x0050), top: B:8:0x002b }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x004d  */
    @Override // com.checkout.components.interfaces.component.CardCvvTokenizeHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object invoke(java.lang.String r14, kotlin.coroutines.Continuation r15) {
        /*
            Method dump skipped, instructions count: 227
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: P2.u.invoke(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // ak.InterfaceC1200s
    public InterfaceC1200s j(int i10) {
        AbstractC3533l.p(i10, "kind");
        return this;
    }

    @Override // ak.InterfaceC1200s
    public InterfaceC1200s k() {
        return this;
    }

    @Override // ak.InterfaceC1200s
    public InterfaceC1200s l() {
        return this;
    }

    @Override // Pk.n
    public void lock() {
        ((ReentrantLock) this.f12196b).lock();
    }

    @Override // ak.InterfaceC1193l
    public Object m(K k10, Object obj) {
        return G(k10, obj);
    }

    @Override // ak.InterfaceC1200s
    public InterfaceC1200s n(dk.u uVar) {
        return this;
    }

    @Override // ak.InterfaceC1193l
    public Object o(Ok.t tVar, Object obj) {
        return null;
    }

    @Override // com.google.android.gms.dynamic.OnDelegateCreatedListener
    public void onDelegateCreated(LifecycleDelegate lifecycleDelegate) {
        DeferredLifecycleHelper deferredLifecycleHelper = (DeferredLifecycleHelper) this.f12196b;
        deferredLifecycleHelper.f29299a = lifecycleDelegate;
        Iterator it = deferredLifecycleHelper.f29301c.iterator();
        while (it.hasNext()) {
            ((Ub.i) it.next()).b();
        }
        deferredLifecycleHelper.f29301c.clear();
        deferredLifecycleHelper.f29300b = null;
    }

    @Override // C4.w
    public void onPostMessage(WebView webView, C4.n nVar, Uri uri, boolean z5, C4.a aVar) {
        u uVar = (u) this.f12196b;
        nVar.a(0);
        try {
            JSONObject jSONObject = new JSONObject(nVar.f2558b);
            String string = jSONObject.getString("method");
            JSONObject jSONObject2 = jSONObject.getJSONObject("data");
            ((E) uVar.f12196b).getClass();
            if ("attest".equals(string)) {
                android.support.v4.media.session.a.h(jSONObject2);
                return;
            }
            com.bumptech.glide.c.i("Unexpected method in AttestationMessageListener: " + string);
        } catch (JSONException e10) {
            com.bumptech.glide.c.f(4, e10, "Error parsing JS message");
        }
    }

    @Override // T2.m
    public void p() {
    }

    @Override // ak.InterfaceC1200s
    public InterfaceC1200s q() {
        return this;
    }

    @Override // ak.InterfaceC1193l
    public Object r(dk.J j10, Object obj) {
        return G(j10, obj);
    }

    @Override // ak.InterfaceC1200s
    public InterfaceC1200s s(InterfaceC1191j owner) {
        Intrinsics.d(owner, "owner");
        return this;
    }

    @Override // T2.m
    public void shutdown() {
    }

    @Override // T2.m
    public void start() {
    }

    @Override // ak.InterfaceC1193l
    public Object t(dk.w wVar, Object obj) {
        return null;
    }

    public String toString() {
        switch (this.f12195a) {
            case 6:
                return ((E0) this.f12196b).toString();
            default:
                return super.toString();
        }
    }

    @Override // ak.InterfaceC1200s
    public InterfaceC1200s u(int i10) {
        AbstractC3533l.p(i10, "modality");
        return this;
    }

    @Override // Pk.n
    public void unlock() {
        ((ReentrantLock) this.f12196b).unlock();
    }

    @Override // ak.InterfaceC1193l
    public Object v(S s6, Object obj) {
        return null;
    }

    @Override // ak.InterfaceC1193l
    public Object w(C3001A c3001a, Object obj) {
        return null;
    }

    @Override // ak.InterfaceC1200s
    public InterfaceC1200s x(InterfaceC1536h additionalAnnotations) {
        Intrinsics.d(additionalAnnotations, "additionalAnnotations");
        return this;
    }

    @Override // ak.InterfaceC1193l
    public Object y(AbstractC3003C abstractC3003C, Object obj) {
        return null;
    }

    @Override // ak.InterfaceC1200s
    public InterfaceC1200s z(C5435f name) {
        Intrinsics.d(name, "name");
        return this;
    }

    public /* synthetic */ u(int i10, Object obj) {
        this.f12195a = i10;
        this.f12196b = obj;
    }

    public u(WebView webView, E e10) {
        this.f12195a = 18;
        this.f12196b = e10;
    }

    @Override // Pf.a
    public void a() {
        WebView webView = (WebView) this.f12196b;
        if (webView != null) {
            webView.destroy();
            this.f12196b = null;
        }
    }

    public u(int i10) {
        this.f12195a = 9;
        C3.h hVar = new C3.h(5, false);
        hVar.f2540b = i10;
        hVar.f2541c = new Se.a(hVar, C.A(i10, 4, 3, 1));
        this.f12196b = hVar;
    }

    @Override // Pf.a
    public void a(String str, String str2) {
        if (str == null || TextUtils.isEmpty(str2)) {
            return;
        }
        a("(function() {this.omidVerificationProperties = this.omidVerificationProperties || {};Object.defineProperty(this.omidVerificationProperties, 'injectionId', {get: function() {var currentScript = document && document.currentScript;return currentScript && currentScript.getAttribute('data-injection-id');}, configurable: true});var script = document.createElement('script');script.setAttribute(\"type\",\"text/javascript\");script.setAttribute(\"src\",\"%SCRIPT_SRC%\");script.setAttribute(\"data-injection-id\",\"%INJECTION_ID%\");document.body.appendChild(script);})();".replace("%SCRIPT_SRC%", str).replace("%INJECTION_ID%", str2));
    }

    @Override // T2.m
    public void a(int i10, H2.b bVar, long j10, int i11) {
        ((MediaCodec) this.f12196b).queueSecureInputBuffer(i10, 0, bVar.f6100i, j10, i11);
    }

    public u(int i10, byte b7) {
        this.f12195a = i10;
        switch (i10) {
            case 2:
                this.f12196b = new C2.y();
                break;
            case 6:
                this.f12196b = new E0(AbstractC0882q.f14871a);
                break;
            case 7:
                this.f12196b = new S1.g(this);
                break;
            case 8:
                this.f12196b = new u(100);
                break;
            case 21:
                this.f12196b = new int[2];
                break;
            default:
                this.f12196b = new SparseArray();
                break;
        }
    }

    public u(Context context, androidx.recyclerview.widget.K k10) {
        this.f12195a = 3;
        this.f12196b = new GestureDetector(context, k10, null);
    }

    public u(Activity activity) {
        this.f12195a = 27;
        Intrinsics.d(activity, "activity");
        this.f12196b = activity;
    }
}
