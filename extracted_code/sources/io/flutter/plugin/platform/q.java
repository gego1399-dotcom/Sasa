package io.flutter.plugin.platform;

import A0.AbstractC0071o;
import Hh.C0445a;
import I2.C0484b;
import android.util.SparseArray;
import android.view.Surface;
import android.view.SurfaceControl;
import android.view.View;
import androidx.fragment.app.N;
import i1.C3642E;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.embedding.engine.FlutterOverlaySurface;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class q implements m {

    /* renamed from: a, reason: collision with root package name */
    public C0484b f47446a;

    /* renamed from: b, reason: collision with root package name */
    public C0445a f47447b;

    /* renamed from: c, reason: collision with root package name */
    public N f47448c;

    /* renamed from: d, reason: collision with root package name */
    public Hh.w f47449d;

    /* renamed from: f, reason: collision with root package name */
    public io.flutter.plugin.editing.k f47451f;

    /* renamed from: g, reason: collision with root package name */
    public Ae.d f47452g;

    /* renamed from: k, reason: collision with root package name */
    public final Ae.d f47456k;

    /* renamed from: e, reason: collision with root package name */
    public FlutterJNI f47450e = null;
    public Surface n = null;

    /* renamed from: o, reason: collision with root package name */
    public SurfaceControl f47458o = null;

    /* renamed from: p, reason: collision with root package name */
    public final Zg.a f47459p = new Zg.a(16, this);

    /* renamed from: h, reason: collision with root package name */
    public final C3775a f47453h = new C3775a();

    /* renamed from: i, reason: collision with root package name */
    public final SparseArray f47454i = new SparseArray();

    /* renamed from: j, reason: collision with root package name */
    public final SparseArray f47455j = new SparseArray();

    /* renamed from: l, reason: collision with root package name */
    public final ArrayList f47457l = new ArrayList();
    public final ArrayList m = new ArrayList();

    public q() {
        if (Ae.d.f802c == null) {
            Ae.d.f802c = new Ae.d(10);
        }
        this.f47456k = Ae.d.f802c;
    }

    @Override // io.flutter.plugin.platform.m
    public final boolean G(int i10) {
        return false;
    }

    @Override // io.flutter.plugin.platform.m
    public final void K() {
        this.f47453h.f47413a = null;
    }

    public final void a() {
        SurfaceControl.Transaction h6 = AbstractC0071o.h();
        int i10 = 0;
        while (true) {
            ArrayList arrayList = this.f47457l;
            if (i10 >= arrayList.size()) {
                h6.apply();
                arrayList.clear();
                return;
            } else {
                h6 = h6.merge(C3642E.d(arrayList.get(i10)));
                i10++;
            }
        }
    }

    public final FlutterOverlaySurface b() {
        if (this.n == null) {
            SurfaceControl.Builder g8 = AbstractC0071o.g();
            g8.setBufferSize(this.f47449d.getWidth(), this.f47449d.getHeight());
            g8.setFormat(1);
            g8.setName("Flutter Overlay Surface");
            g8.setOpaque(false);
            g8.setHidden(false);
            SurfaceControl build = g8.build();
            SurfaceControl.Transaction buildReparentTransaction = this.f47449d.getRootSurfaceControl().buildReparentTransaction(build);
            buildReparentTransaction.setLayer(build, 1000);
            buildReparentTransaction.apply();
            this.n = AbstractC0071o.f(build);
            this.f47458o = build;
        }
        return new FlutterOverlaySurface(0, this.n);
    }

    public final void c() {
        if (this.f47458o == null) {
            return;
        }
        SurfaceControl.Transaction h6 = AbstractC0071o.h();
        h6.setVisibility(this.f47458o, false);
        h6.apply();
    }

    @Override // io.flutter.plugin.platform.m
    public final void d(io.flutter.view.f fVar) {
        this.f47453h.f47413a = fVar;
    }

    public final boolean e(int i10) {
        h hVar = (h) this.f47454i.get(i10);
        if (hVar == null) {
            return false;
        }
        SparseArray sparseArray = this.f47455j;
        if (sparseArray.get(i10) != null) {
            return true;
        }
        View view = hVar.getView();
        if (view == null) {
            throw new IllegalStateException("PlatformView#getView() returned null, but an Android view reference was expected.");
        }
        if (view.getParent() != null) {
            throw new IllegalStateException("The Android view returned from PlatformView#getView() was already added to a parent view.");
        }
        N n = this.f47448c;
        Nh.b bVar = new Nh.b(n, n.getResources().getDisplayMetrics().density, this.f47447b);
        bVar.setOnDescendantFocusChangeListener(new n(this, i10, 1));
        sparseArray.put(i10, bVar);
        view.setImportantForAccessibility(4);
        bVar.addView(view);
        this.f47449d.addView(bVar);
        return true;
    }

    public final void f() {
        SurfaceControl.Transaction h6 = AbstractC0071o.h();
        int i10 = 0;
        while (true) {
            ArrayList arrayList = this.m;
            if (i10 >= arrayList.size()) {
                arrayList.clear();
                this.f47449d.invalidate();
                this.f47449d.getRootSurfaceControl().applyTransactionOnDraw(h6);
                return;
            }
            h6 = h6.merge(C3642E.d(arrayList.get(i10)));
            i10++;
        }
    }

    public final void g() {
        if (this.f47458o == null) {
            return;
        }
        SurfaceControl.Transaction h6 = AbstractC0071o.h();
        h6.setVisibility(this.f47458o, true);
        h6.apply();
    }

    public final synchronized void h() {
        try {
            this.m.clear();
            for (int i10 = 0; i10 < this.f47457l.size(); i10++) {
                this.m.add(C3642E.d(this.f47457l.get(i10)));
            }
            this.f47457l.clear();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // io.flutter.plugin.platform.m
    public final View v(int i10) {
        h hVar = (h) this.f47454i.get(i10);
        if (hVar == null) {
            return null;
        }
        return hVar.getView();
    }
}
