package io.flutter.plugin.platform;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.hardware.display.VirtualDisplay;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import androidx.fragment.app.N;

/* loaded from: classes4.dex */
public final class B {

    /* renamed from: i, reason: collision with root package name */
    public static final A f47404i = new A();

    /* renamed from: a, reason: collision with root package name */
    public SingleViewPresentation f47405a;

    /* renamed from: b, reason: collision with root package name */
    public final Context f47406b;

    /* renamed from: c, reason: collision with root package name */
    public final C3775a f47407c;

    /* renamed from: d, reason: collision with root package name */
    public final int f47408d;

    /* renamed from: e, reason: collision with root package name */
    public final int f47409e;

    /* renamed from: f, reason: collision with root package name */
    public final k f47410f;

    /* renamed from: g, reason: collision with root package name */
    public final o f47411g;

    /* renamed from: h, reason: collision with root package name */
    public VirtualDisplay f47412h;

    public B(Context context, C3775a c3775a, VirtualDisplay virtualDisplay, h hVar, k kVar, o oVar, int i10) {
        this.f47406b = context;
        this.f47407c = c3775a;
        this.f47410f = kVar;
        this.f47411g = oVar;
        this.f47409e = i10;
        this.f47412h = virtualDisplay;
        this.f47408d = context.getResources().getDisplayMetrics().densityDpi;
        SingleViewPresentation singleViewPresentation = new SingleViewPresentation(context, this.f47412h.getDisplay(), hVar, c3775a, i10, oVar);
        this.f47405a = singleViewPresentation;
        singleViewPresentation.show();
    }

    public static B b(N n, C3775a c3775a, h hVar, k kVar, int i10, int i11, int i12, o oVar) {
        if (i10 == 0 || i11 == 0) {
            return null;
        }
        DisplayManager displayManager = (DisplayManager) n.getSystemService("display");
        DisplayMetrics displayMetrics = n.getResources().getDisplayMetrics();
        kVar.a(i10, i11);
        VirtualDisplay createVirtualDisplay = displayManager.createVirtualDisplay(j0.f.f(i12, "flutter-vd#"), i10, i11, displayMetrics.densityDpi, kVar.getSurface(), 0, f47404i, null);
        if (createVirtualDisplay == null) {
            return null;
        }
        return new B(n, c3775a, createVirtualDisplay, hVar, kVar, oVar, i12);
    }

    public final void a() {
        this.f47412h.setSurface(null);
    }

    public final void c(MotionEvent motionEvent) {
        SingleViewPresentation singleViewPresentation = this.f47405a;
        if (singleViewPresentation == null) {
            return;
        }
        singleViewPresentation.dispatchTouchEvent(motionEvent);
    }

    public final void d() {
        this.f47405a.cancel();
        this.f47405a.detachState();
        this.f47412h.release();
        this.f47410f.release();
    }

    public final int e() {
        k kVar = this.f47410f;
        if (kVar != null) {
            return kVar.getHeight();
        }
        return 0;
    }

    public final int f() {
        k kVar = this.f47410f;
        if (kVar != null) {
            return kVar.getWidth();
        }
        return 0;
    }

    public final View g() {
        SingleViewPresentation singleViewPresentation = this.f47405a;
        if (singleViewPresentation == null) {
            return null;
        }
        return singleViewPresentation.getView().getView();
    }

    public final void h() {
        SingleViewPresentation singleViewPresentation = this.f47405a;
        if (singleViewPresentation == null || singleViewPresentation.getView() == null) {
            return;
        }
        this.f47405a.getView().onInputConnectionLocked();
    }

    public final void i() {
        int f6 = f();
        int e10 = e();
        boolean isFocused = g().isFocused();
        w detachState = this.f47405a.detachState();
        this.f47412h.setSurface(null);
        this.f47412h.release();
        this.f47412h = ((DisplayManager) this.f47406b.getSystemService("display")).createVirtualDisplay("flutter-vd#" + this.f47409e, f6, e10, this.f47408d, this.f47410f.getSurface(), 0, f47404i, null);
        SingleViewPresentation singleViewPresentation = new SingleViewPresentation(this.f47406b, this.f47412h.getDisplay(), this.f47407c, detachState, this.f47411g, isFocused);
        singleViewPresentation.show();
        this.f47405a.cancel();
        this.f47405a = singleViewPresentation;
    }

    public final void j(int i10, int i11, p pVar) {
        if (i10 == f() && i11 == e()) {
            g().postDelayed(pVar, 0L);
            return;
        }
        int i12 = Build.VERSION.SDK_INT;
        k kVar = this.f47410f;
        if (i12 >= 31) {
            View g8 = g();
            kVar.a(i10, i11);
            this.f47412h.resize(i10, i11, this.f47408d);
            this.f47412h.setSurface(kVar.getSurface());
            g8.postDelayed(pVar, 0L);
            return;
        }
        boolean isFocused = g().isFocused();
        w detachState = this.f47405a.detachState();
        this.f47412h.setSurface(null);
        this.f47412h.release();
        DisplayManager displayManager = (DisplayManager) this.f47406b.getSystemService("display");
        kVar.a(i10, i11);
        this.f47412h = displayManager.createVirtualDisplay("flutter-vd#" + this.f47409e, i10, i11, this.f47408d, kVar.getSurface(), 0, f47404i, null);
        View g9 = g();
        g9.addOnAttachStateChangeListener(new L4.j(3, g9, pVar));
        SingleViewPresentation singleViewPresentation = new SingleViewPresentation(this.f47406b, this.f47412h.getDisplay(), this.f47407c, detachState, this.f47411g, isFocused);
        singleViewPresentation.show();
        this.f47405a.cancel();
        this.f47405a = singleViewPresentation;
    }
}
