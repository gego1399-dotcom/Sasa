package Hh;

import B.V0;
import Rd.A0;
import Rh.C0843i;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewStructure;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeProvider;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillValue;
import android.view.textservice.SpellCheckerSession;
import android.view.textservice.TextServicesManager;
import android.widget.FrameLayout;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import dl.InterfaceC3061p0;
import dl.W;
import fl.EnumC3320a;
import g0.AbstractC3328c;
import gl.C3441c;
import gl.InterfaceC3447i;
import gl.a0;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.plugin.common.MethodChannel;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import kl.C4061e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.chromium.net.impl.JavaUploadDataSinkBase;

/* loaded from: classes.dex */
public final class w extends FrameLayout implements Uh.a, E {

    /* renamed from: A, reason: collision with root package name */
    public int f6613A;

    /* renamed from: B, reason: collision with root package name */
    public int f6614B;

    /* renamed from: C, reason: collision with root package name */
    public x f6615C;

    /* renamed from: a, reason: collision with root package name */
    public final AtomicBoolean f6616a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f6617b;

    /* renamed from: c, reason: collision with root package name */
    public final p f6618c;

    /* renamed from: d, reason: collision with root package name */
    public final r f6619d;

    /* renamed from: e, reason: collision with root package name */
    public n f6620e;

    /* renamed from: f, reason: collision with root package name */
    public View f6621f;

    /* renamed from: g, reason: collision with root package name */
    public View f6622g;

    /* renamed from: h, reason: collision with root package name */
    public final HashSet f6623h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f6624i;

    /* renamed from: j, reason: collision with root package name */
    public Ih.c f6625j;

    /* renamed from: k, reason: collision with root package name */
    public final HashSet f6626k;

    /* renamed from: l, reason: collision with root package name */
    public Rh.J f6627l;
    public io.flutter.plugin.editing.k m;
    public io.flutter.plugin.editing.h n;

    /* renamed from: o, reason: collision with root package name */
    public Th.a f6628o;

    /* renamed from: p, reason: collision with root package name */
    public Bd.o f6629p;

    /* renamed from: q, reason: collision with root package name */
    public C0445a f6630q;

    /* renamed from: r, reason: collision with root package name */
    public io.flutter.view.f f6631r;

    /* renamed from: s, reason: collision with root package name */
    public TextServicesManager f6632s;

    /* renamed from: t, reason: collision with root package name */
    public C3.c f6633t;
    public final io.flutter.embedding.engine.renderer.h u;

    /* renamed from: v, reason: collision with root package name */
    public final C3.c f6634v;

    /* renamed from: w, reason: collision with root package name */
    public final t f6635w;

    /* renamed from: x, reason: collision with root package name */
    public final u f6636x;

    /* renamed from: y, reason: collision with root package name */
    public final C0446b f6637y;

    /* renamed from: z, reason: collision with root package name */
    public s f6638z;

    public w(Context context, p pVar) {
        super(context, null);
        this.f6616a = new AtomicBoolean(true);
        this.f6617b = false;
        this.f6623h = new HashSet();
        this.f6626k = new HashSet();
        this.u = new io.flutter.embedding.engine.renderer.h();
        this.f6634v = new C3.c((Object) this);
        this.f6635w = new t(this, new Handler(Looper.getMainLooper()), 0);
        this.f6636x = new u(this);
        this.f6637y = new C0446b(1, this);
        this.f6615C = new x();
        this.f6618c = pVar;
        this.f6621f = pVar;
        c();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [android.view.View, io.flutter.embedding.engine.renderer.l] */
    public final void a() {
        this.f6621f.pause();
        n nVar = this.f6620e;
        if (nVar == null) {
            n nVar2 = new n(getContext(), getWidth(), getHeight(), 1);
            this.f6620e = nVar2;
            addView(nVar2);
        } else {
            nVar.f(getWidth(), getHeight());
        }
        this.f6622g = this.f6621f;
        n nVar3 = this.f6620e;
        this.f6621f = nVar3;
        Ih.c cVar = this.f6625j;
        if (cVar != null) {
            nVar3.a(cVar.f8089b);
        }
    }

    @Override // android.view.View
    public final void autofill(SparseArray sparseArray) {
        V0 v02;
        V0 v03;
        io.flutter.plugin.editing.k kVar = this.m;
        Rh.G g8 = kVar.f47395f;
        if (g8 == null || kVar.f47396g == null || (v02 = g8.f14479j) == null) {
            return;
        }
        HashMap hashMap = new HashMap();
        for (int i10 = 0; i10 < sparseArray.size(); i10++) {
            Rh.G g9 = (Rh.G) kVar.f47396g.get(sparseArray.keyAt(i10));
            if (g9 != null && (v03 = g9.f14479j) != null) {
                String str = (String) v03.f1080e;
                String charSequence = ((AutofillValue) sparseArray.valueAt(i10)).getTextValue().toString();
                Rh.I i11 = new Rh.I(charSequence, charSequence.length(), charSequence.length(), -1, -1);
                if (str.equals((String) v02.f1080e)) {
                    kVar.f47397h.f(i11);
                } else {
                    hashMap.put(str, i11);
                }
            }
        }
        Rh.J j10 = kVar.f47393d;
        int i12 = kVar.f47394e.f30156b;
        j10.getClass();
        hashMap.size();
        HashMap hashMap2 = new HashMap();
        for (Map.Entry entry : hashMap.entrySet()) {
            Rh.I i13 = (Rh.I) entry.getValue();
            hashMap2.put((String) entry.getKey(), Rh.J.M(i13.f14485a, i13.f14486b, i13.f14487c, -1, -1));
        }
        ((MethodChannel) j10.f14492b).a("TextInputClient.updateEditingStateWithTag", Arrays.asList(Integer.valueOf(i12), hashMap2), null);
    }

    /* JADX WARN: Type inference failed for: r0v35, types: [android.view.View, io.flutter.embedding.engine.renderer.l] */
    public final void b() {
        Objects.toString(this.f6625j);
        if (d()) {
            Iterator it = this.f6626k.iterator();
            if (it.hasNext()) {
                A.B.u(it.next());
                throw null;
            }
            getContext().getContentResolver().unregisterContentObserver(this.f6635w);
            io.flutter.plugin.platform.r rVar = this.f6625j.f8103r;
            SparseArray sparseArray = rVar.f47472l;
            SparseArray sparseArray2 = rVar.m;
            SparseArray sparseArray3 = rVar.f47473o;
            for (int i10 = 0; i10 < sparseArray3.size(); i10++) {
                rVar.f47464d.removeView((io.flutter.plugin.platform.l) sparseArray3.valueAt(i10));
            }
            for (int i11 = 0; i11 < sparseArray2.size(); i11++) {
                rVar.f47464d.removeView((Nh.b) sparseArray2.valueAt(i11));
            }
            rVar.c();
            SparseArray sparseArray4 = rVar.n;
            if (rVar.f47464d == null) {
                Log.e("PlatformViewsController", "removeOverlaySurfaces called while flutter view is null");
            } else {
                for (int i12 = 0; i12 < sparseArray4.size(); i12++) {
                    rVar.f47464d.removeView((View) sparseArray4.valueAt(i12));
                }
                sparseArray4.clear();
            }
            rVar.f47464d = null;
            rVar.f47475q = false;
            for (int i13 = 0; i13 < sparseArray.size(); i13++) {
                ((io.flutter.plugin.platform.h) sparseArray.valueAt(i13)).onFlutterViewDetached();
            }
            io.flutter.plugin.platform.q qVar = this.f6625j.f8104s;
            SparseArray sparseArray5 = qVar.f47454i;
            SparseArray sparseArray6 = qVar.f47455j;
            for (int i14 = 0; i14 < sparseArray6.size(); i14++) {
                qVar.f47449d.removeView((Nh.b) sparseArray6.valueAt(i14));
            }
            Surface surface = qVar.n;
            if (surface != null) {
                surface.release();
                qVar.n = null;
                qVar.f47458o = null;
            }
            qVar.f47449d = null;
            for (int i15 = 0; i15 < sparseArray5.size(); i15++) {
                ((io.flutter.plugin.platform.h) sparseArray5.valueAt(i15)).onFlutterViewDetached();
            }
            this.f6625j.f8103r.K();
            this.f6625j.f8104s.K();
            io.flutter.view.f fVar = this.f6631r;
            fVar.u = true;
            fVar.f47587e.K();
            fVar.f47599s = null;
            AccessibilityManager accessibilityManager = fVar.f47585c;
            accessibilityManager.removeAccessibilityStateChangeListener(fVar.f47601v);
            accessibilityManager.removeTouchExplorationStateChangeListener(fVar.f47602w);
            fVar.f47588f.unregisterContentObserver(fVar.f47603x);
            Bd.o oVar = fVar.f47584b;
            oVar.f1975d = null;
            ((FlutterJNI) oVar.f1974c).setAccessibilityDelegate(null);
            this.f6631r = null;
            this.m.f47391b.restartInput(this);
            this.m.c();
            int size = ((HashSet) this.f6629p.f1974c).size();
            if (size > 0) {
                Log.w("KeyboardManager", "A KeyboardManager was destroyed with " + size + " unhandled redispatch event(s).");
            }
            io.flutter.plugin.editing.h hVar = this.n;
            if (hVar != null) {
                hVar.f47377a.f2418a = null;
                SpellCheckerSession spellCheckerSession = hVar.f47379c;
                if (spellCheckerSession != null) {
                    spellCheckerSession.close();
                }
            }
            Rh.J j10 = this.f6627l;
            if (j10 != null) {
                ((C0843i) j10.f14493c).f14503a = null;
            }
            io.flutter.embedding.engine.renderer.i iVar = this.f6625j.f8089b;
            this.f6624i = false;
            iVar.f47321a.removeIsDisplayingFlutterUiListener(this.f6637y);
            FlutterJNI flutterJNI = iVar.f47321a;
            if (this.f6617b) {
                flutterJNI.removeResizingFlutterUiListener(this.f6636x);
            }
            iVar.h();
            flutterJNI.setSemanticsEnabled(false);
            View view = this.f6622g;
            if (view != null && this.f6621f == this.f6620e) {
                this.f6621f = view;
            }
            this.f6621f.b();
            n nVar = this.f6620e;
            if (nVar != null) {
                nVar.d();
                removeView(this.f6620e);
                this.f6620e = null;
            }
            this.f6622g = null;
            this.f6625j = null;
        }
    }

    public final void c() {
        p pVar = this.f6618c;
        if (pVar != null) {
            addView(pVar);
        } else {
            r rVar = this.f6619d;
            if (rVar != null) {
                addView(rVar);
            } else {
                addView(this.f6620e);
            }
        }
        this.f6617b = A0.A(getContext());
        setFocusable(true);
        setFocusableInTouchMode(true);
        setImportantForAutofill(1);
    }

    @Override // android.view.View
    public final boolean checkInputConnectionProxy(View view) {
        Ih.c cVar = this.f6625j;
        if (cVar == null) {
            return super.checkInputConnectionProxy(view);
        }
        HashMap hashMap = cVar.f8103r.f47471k;
        if (view == null || !hashMap.containsKey(view.getContext())) {
            return false;
        }
        View view2 = (View) hashMap.get(view.getContext());
        if (view2 == view) {
            return true;
        }
        return view2.checkInputConnectionProxy(view);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [android.view.View, io.flutter.embedding.engine.renderer.l] */
    public final boolean d() {
        Ih.c cVar = this.f6625j;
        return cVar != null && cVar.f8089b == this.f6621f.getAttachedRenderer();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
            getKeyDispatcherState().startTracking(keyEvent, this);
        } else if (keyEvent.getAction() == 1) {
            getKeyDispatcherState().handleUpEvent(keyEvent);
        }
        return (d() && this.f6629p.I(keyEvent)) || super.dispatchKeyEvent(keyEvent);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [android.view.View, io.flutter.embedding.engine.renderer.l] */
    public final void e(Runnable runnable) {
        ?? r12;
        n nVar = this.f6620e;
        if (nVar == null || (r12 = this.f6622g) == 0) {
            return;
        }
        this.f6621f = r12;
        this.f6622g = null;
        io.flutter.embedding.engine.renderer.i iVar = this.f6625j.f8089b;
        if (iVar != null) {
            r12.resume();
            v vVar = new v(this, iVar, runnable);
            iVar.f47321a.addIsDisplayingFlutterUiListener(vVar);
            if (iVar.f47324d) {
                vVar.b();
                return;
            }
            return;
        }
        nVar.b();
        n nVar2 = this.f6620e;
        if (nVar2 != null) {
            nVar2.d();
            removeView(this.f6620e);
            this.f6620e = null;
        }
        runnable.run();
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x004a, code lost:
    
        if (r1 != false) goto L20;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void f() {
        /*
            Method dump skipped, instructions count: 272
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Hh.w.f():void");
    }

    public final void g() {
        if (!d()) {
            Log.w("FlutterView", "Tried to send viewport metrics from Android to Flutter but this FlutterView was not attached to a FlutterEngine.");
            return;
        }
        float f6 = getResources().getDisplayMetrics().density;
        io.flutter.embedding.engine.renderer.h hVar = this.u;
        hVar.f47302a = f6;
        hVar.f47319t = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        io.flutter.embedding.engine.renderer.i iVar = this.f6625j.f8089b;
        iVar.getClass();
        int i10 = hVar.f47303b;
        ArrayList arrayList = hVar.f47320v;
        ArrayList arrayList2 = hVar.u;
        if (i10 == 0) {
            int i11 = hVar.f47305d;
            int i12 = hVar.f47306e;
            if (i11 <= 0 && i12 <= 0) {
                return;
            }
        } else {
            int i13 = hVar.f47304c;
            if (i13 == 0) {
                int i14 = hVar.f47307f;
                int i15 = hVar.f47308g;
                if (i14 <= 0 && i15 <= 0) {
                    return;
                }
            } else if (i10 <= 0 || i13 <= 0 || hVar.f47302a <= BitmapDescriptorFactory.HUE_RED) {
                return;
            }
        }
        arrayList2.size();
        arrayList.size();
        int size = arrayList.size() + arrayList2.size();
        int[] iArr = new int[size * 4];
        int[] iArr2 = new int[size];
        int[] iArr3 = new int[size];
        for (int i16 = 0; i16 < arrayList2.size(); i16++) {
            io.flutter.embedding.engine.renderer.a aVar = (io.flutter.embedding.engine.renderer.a) arrayList2.get(i16);
            int i17 = i16 * 4;
            Rect rect = aVar.f47284a;
            iArr[i17] = rect.left;
            iArr[i17 + 1] = rect.top;
            iArr[i17 + 2] = rect.right;
            iArr[i17 + 3] = rect.bottom;
            iArr2[i16] = AbstractC3328c.d(aVar.f47285b);
            iArr3[i16] = AbstractC3328c.d(aVar.f47286c);
        }
        int size2 = arrayList2.size() * 4;
        for (int i18 = 0; i18 < arrayList.size(); i18++) {
            io.flutter.embedding.engine.renderer.a aVar2 = (io.flutter.embedding.engine.renderer.a) arrayList.get(i18);
            int i19 = (i18 * 4) + size2;
            Rect rect2 = aVar2.f47284a;
            iArr[i19] = rect2.left;
            iArr[i19 + 1] = rect2.top;
            iArr[i19 + 2] = rect2.right;
            iArr[i19 + 3] = rect2.bottom;
            iArr2[arrayList2.size() + i18] = AbstractC3328c.d(aVar2.f47285b);
            iArr3[arrayList2.size() + i18] = AbstractC3328c.d(aVar2.f47286c);
        }
        iVar.f47321a.setViewportMetrics(hVar.f47302a, hVar.f47303b, hVar.f47304c, hVar.f47309h, hVar.f47310i, hVar.f47311j, hVar.f47312k, hVar.f47313l, hVar.m, hVar.n, hVar.f47314o, hVar.f47315p, hVar.f47316q, hVar.f47317r, hVar.f47318s, hVar.f47319t, iArr, iArr2, iArr3, hVar.f47305d, hVar.f47306e, hVar.f47307f, hVar.f47308g);
    }

    @Override // android.view.View
    public AccessibilityNodeProvider getAccessibilityNodeProvider() {
        io.flutter.view.f fVar = this.f6631r;
        if (fVar == null || !fVar.f47585c.isEnabled()) {
            return null;
        }
        return this.f6631r;
    }

    public Ih.c getAttachedFlutterEngine() {
        return this.f6625j;
    }

    public Sh.f getBinaryMessenger() {
        return this.f6625j.f8090c;
    }

    public n getCurrentImageSurface() {
        return this.f6620e;
    }

    public io.flutter.embedding.engine.renderer.h getViewportMetrics() {
        return this.u;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x017e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x013d  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.WindowInsets onApplyWindowInsets(android.view.WindowInsets r18) {
        /*
            Method dump skipped, instructions count: 506
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Hh.w.onApplyWindowInsets(android.view.WindowInsets):android.view.WindowInsets");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        C3.c cVar;
        super.onAttachedToWindow();
        Continuation continuation = null;
        try {
            I4.g gVar = I4.h.b0;
            Context context = getContext();
            gVar.getClass();
            Intrinsics.d(context, "context");
            Object windowBackend = (J4.a) I4.g.f7491b.getValue();
            if (windowBackend == null) {
                L4.m mVar = L4.m.f9716c;
                windowBackend = jc.g.x(context);
            }
            int i10 = I4.p.f7506b;
            int i11 = I4.p.f7506b;
            Intrinsics.d(windowBackend, "windowBackend");
            C3.c cVar2 = new C3.c();
            cVar2.f2418a = windowBackend;
            I4.g.f7492c.getClass();
            Ae.d dVar = new Ae.d(6);
            Ae.d dVar2 = new Ae.d();
            dVar2.f803a = cVar2;
            dVar2.f804b = dVar;
            cVar = new C3.c(dVar2);
        } catch (NoClassDefFoundError unused) {
            cVar = null;
        }
        this.f6633t = cVar;
        Activity w6 = Vb.c.w(getContext());
        C3.c cVar3 = this.f6633t;
        if (cVar3 == null || w6 == null) {
            return;
        }
        int i12 = 0;
        this.f6638z = new s(0, this);
        Executor executor = F1.b.f(getContext());
        s consumer = this.f6638z;
        Ae.d dVar3 = (Ae.d) cVar3.f2418a;
        Intrinsics.d(executor, "executor");
        Intrinsics.d(consumer, "consumer");
        Ae.d dVar4 = (Ae.d) dVar3.f804b;
        C3.c cVar4 = (C3.c) dVar3.f803a;
        cVar4.getClass();
        C3441c c3441c = new C3441c(new I4.j(cVar4, w6, continuation, i12), Aj.l.f841a, -2, EnumC3320a.f44789a);
        C4061e c4061e = W.f42970a;
        InterfaceC3447i flow = a0.p(c3441c, il.o.f47249a);
        LinkedHashMap linkedHashMap = (LinkedHashMap) dVar4.f804b;
        Intrinsics.d(flow, "flow");
        ReentrantLock reentrantLock = (ReentrantLock) dVar4.f803a;
        reentrantLock.lock();
        try {
            if (linkedHashMap.get(consumer) == null) {
                linkedHashMap.put(consumer, dl.J.x(dl.J.b(dl.J.n(executor)), null, null, new G4.b(flow, consumer, continuation, i12), 3));
            }
            Unit unit = Unit.INSTANCE;
            reentrantLock.unlock();
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (this.f6625j != null) {
            this.f6628o.b(configuration);
            f();
            Vb.c.e(getContext(), this.f6625j);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x005e, code lost:
    
        if (r2.f14484c != false) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ba  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.inputmethod.InputConnection onCreateInputConnection(android.view.inputmethod.EditorInfo r17) {
        /*
            Method dump skipped, instructions count: 298
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Hh.w.onCreateInputConnection(android.view.inputmethod.EditorInfo):android.view.inputmethod.InputConnection");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        s sVar;
        C3.c cVar = this.f6633t;
        if (cVar != null && (sVar = this.f6638z) != null) {
            Ae.d dVar = (Ae.d) ((Ae.d) cVar.f2418a).f804b;
            LinkedHashMap linkedHashMap = (LinkedHashMap) dVar.f804b;
            ReentrantLock reentrantLock = (ReentrantLock) dVar.f803a;
            reentrantLock.lock();
            try {
                InterfaceC3061p0 interfaceC3061p0 = (InterfaceC3061p0) linkedHashMap.get(sVar);
                if (interfaceC3061p0 != null) {
                    interfaceC3061p0.b(null);
                }
                reentrantLock.unlock();
            } catch (Throwable th2) {
                reentrantLock.unlock();
                throw th2;
            }
        }
        this.f6638z = null;
        this.f6633t = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        if (d()) {
            C0445a c0445a = this.f6630q;
            Context context = getContext();
            c0445a.getClass();
            boolean isFromSource = motionEvent.isFromSource(2);
            boolean z5 = motionEvent.getActionMasked() == 7 || motionEvent.getActionMasked() == 8;
            if (isFromSource && z5) {
                int b7 = C0445a.b(motionEvent.getActionMasked());
                ByteBuffer allocateDirect = ByteBuffer.allocateDirect(motionEvent.getPointerCount() * 288);
                allocateDirect.order(ByteOrder.LITTLE_ENDIAN);
                c0445a.a(motionEvent, motionEvent.getActionIndex(), b7, 0, C0445a.f6545e, allocateDirect, context);
                if (allocateDirect.position() % 288 != 0) {
                    throw new AssertionError("Packet position is not on field boundary.");
                }
                c0445a.f6546a.f47321a.dispatchPointerDataPacket(allocateDirect, allocateDirect.position());
                return true;
            }
        }
        return super.onGenericMotionEvent(motionEvent);
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        return !d() ? super.onHoverEvent(motionEvent) : this.f6631r.f(motionEvent, false);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        this.f6613A = View.MeasureSpec.getMode(i10);
        this.f6614B = View.MeasureSpec.getMode(i11);
        super.onMeasure(i10, i11);
    }

    @Override // android.view.View
    public final void onProvideAutofillVirtualStructure(ViewStructure viewStructure, int i10) {
        Rect rect;
        super.onProvideAutofillVirtualStructure(viewStructure, i10);
        io.flutter.plugin.editing.k kVar = this.m;
        if (kVar.f47396g != null) {
            String str = (String) kVar.f47395f.f14479j.f1080e;
            AutofillId autofillId = viewStructure.getAutofillId();
            for (int i11 = 0; i11 < kVar.f47396g.size(); i11++) {
                int keyAt = kVar.f47396g.keyAt(i11);
                V0 v02 = ((Rh.G) kVar.f47396g.valueAt(i11)).f14479j;
                if (v02 != null) {
                    viewStructure.addChildCount(1);
                    ViewStructure newChild = viewStructure.newChild(i11);
                    newChild.setAutofillId(autofillId, keyAt);
                    String[] strArr = (String[]) v02.f1077b;
                    if (strArr.length > 0) {
                        newChild.setAutofillHints(strArr);
                    }
                    newChild.setAutofillType(1);
                    newChild.setVisibility(0);
                    String str2 = (String) v02.f1079d;
                    if (str2 != null) {
                        newChild.setHint(str2);
                    }
                    if (str.hashCode() != keyAt || (rect = kVar.m) == null) {
                        newChild.setDimens(0, 0, 0, 0, 1, 1);
                        newChild.setAutofillValue(AutofillValue.forText(((Rh.I) v02.f1078c).f14485a));
                    } else {
                        newChild.setDimens(rect.left, rect.top, 0, 0, rect.width(), kVar.m.height());
                        newChild.setAutofillValue(AutofillValue.forText(kVar.f47397h));
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        io.flutter.embedding.engine.renderer.h hVar = this.u;
        hVar.f47303b = i10;
        hVar.f47304c = i11;
        boolean z5 = this.f6617b;
        if (z5 && this.f6614B == 0) {
            hVar.f47307f = 0;
            hVar.f47308g = JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE;
        } else {
            hVar.f47307f = i11;
            hVar.f47308g = i11;
        }
        if (z5 && this.f6613A == 0) {
            hVar.f47305d = 0;
            hVar.f47306e = JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE;
        } else {
            hVar.f47305d = i10;
            hVar.f47306e = i10;
        }
        if (this.f6616a.compareAndSet(false, true)) {
            return;
        }
        g();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!d()) {
            return super.onTouchEvent(motionEvent);
        }
        requestUnbufferedDispatch(motionEvent);
        this.f6630q.c(motionEvent, C0445a.f6545e);
        return true;
    }

    public void setDelegate(x xVar) {
        this.f6615C = xVar;
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
        View view = this.f6621f;
        if (view instanceof p) {
            ((p) view).setVisibility(i10);
        }
    }

    public void setWindowInfoListenerDisplayFeatures(I4.k kVar) {
        List<I4.c> list = kVar.f7499a;
        ArrayList arrayList = new ArrayList();
        for (I4.c cVar : list) {
            cVar.a().toString();
            int i10 = 2;
            int i11 = cVar.b() == I4.b.f7474d ? 3 : 2;
            if (cVar.c() != I4.b.f7475e) {
                i10 = cVar.c() == I4.b.f7476f ? 3 : 1;
            }
            arrayList.add(new io.flutter.embedding.engine.renderer.a(cVar.a(), i11, i10));
        }
        ArrayList arrayList2 = this.u.u;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        g();
    }

    public w(Context context, r rVar) {
        super(context, null);
        this.f6616a = new AtomicBoolean(true);
        this.f6617b = false;
        this.f6623h = new HashSet();
        this.f6626k = new HashSet();
        this.u = new io.flutter.embedding.engine.renderer.h();
        this.f6634v = new C3.c((Object) this);
        this.f6635w = new t(this, new Handler(Looper.getMainLooper()), 0);
        this.f6636x = new u(this);
        this.f6637y = new C0446b(1, this);
        this.f6615C = new x();
        this.f6619d = rVar;
        this.f6621f = rVar;
        c();
    }
}
