package io.flutter.plugin.platform;

import Hh.C0445a;
import Hh.K;
import I2.C0484b;
import L.I;
import android.content.MutableContextWrapper;
import android.os.Build;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.View;
import androidx.fragment.app.N;
import io.flutter.embedding.engine.FlutterJNI;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/* loaded from: classes.dex */
public final class r implements m {

    /* renamed from: x, reason: collision with root package name */
    public static final Class[] f47460x = {SurfaceView.class};

    /* renamed from: b, reason: collision with root package name */
    public C0445a f47462b;

    /* renamed from: c, reason: collision with root package name */
    public N f47463c;

    /* renamed from: d, reason: collision with root package name */
    public Hh.w f47464d;

    /* renamed from: f, reason: collision with root package name */
    public io.flutter.view.p f47466f;

    /* renamed from: g, reason: collision with root package name */
    public io.flutter.plugin.editing.k f47467g;

    /* renamed from: h, reason: collision with root package name */
    public Ae.d f47468h;
    public final Ae.d u;

    /* renamed from: e, reason: collision with root package name */
    public FlutterJNI f47465e = null;

    /* renamed from: p, reason: collision with root package name */
    public int f47474p = 0;

    /* renamed from: q, reason: collision with root package name */
    public boolean f47475q = false;

    /* renamed from: r, reason: collision with root package name */
    public boolean f47476r = true;

    /* renamed from: v, reason: collision with root package name */
    public boolean f47479v = false;

    /* renamed from: w, reason: collision with root package name */
    public final Zg.a f47480w = new Zg.a(15, this);

    /* renamed from: a, reason: collision with root package name */
    public final C0484b f47461a = new C0484b(1);

    /* renamed from: j, reason: collision with root package name */
    public final HashMap f47470j = new HashMap();

    /* renamed from: i, reason: collision with root package name */
    public final C3775a f47469i = new C3775a();

    /* renamed from: k, reason: collision with root package name */
    public final HashMap f47471k = new HashMap();
    public final SparseArray n = new SparseArray();

    /* renamed from: s, reason: collision with root package name */
    public final HashSet f47477s = new HashSet();

    /* renamed from: t, reason: collision with root package name */
    public final HashSet f47478t = new HashSet();

    /* renamed from: o, reason: collision with root package name */
    public final SparseArray f47473o = new SparseArray();

    /* renamed from: l, reason: collision with root package name */
    public final SparseArray f47472l = new SparseArray();
    public final SparseArray m = new SparseArray();

    public r() {
        if (Ae.d.f802c == null) {
            Ae.d.f802c = new Ae.d(10);
        }
        this.u = Ae.d.f802c;
    }

    public static void a(r rVar, Rh.n nVar) {
        int i10 = nVar.f14517g;
        if (i10 == 0 || i10 == 1) {
            return;
        }
        throw new IllegalStateException(Rh.C.k(nVar.f14511a, ")", j0.f.l(i10, "Trying to create a view with unknown direction value: ", "(view id: ")));
    }

    public static void e(int i10) {
        int i11 = Build.VERSION.SDK_INT;
        if (i11 < i10) {
            throw new IllegalStateException(j0.f.g(i11, "Trying to use platform views with API ", i10, ", required API level is: "));
        }
    }

    public static k h(io.flutter.view.p pVar) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 29) {
            return new y(0, ((io.flutter.embedding.engine.renderer.i) pVar).c(i10 <= 34 ? 2 : 1));
        }
        return i10 >= 29 ? new C3777c(((io.flutter.embedding.engine.renderer.i) pVar).b()) : new I(((io.flutter.embedding.engine.renderer.i) pVar).d());
    }

    @Override // io.flutter.plugin.platform.m
    public final boolean G(int i10) {
        return this.f47470j.containsKey(Integer.valueOf(i10));
    }

    @Override // io.flutter.plugin.platform.m
    public final void K() {
        this.f47469i.f47413a = null;
    }

    public final h b(Rh.n nVar, boolean z5) {
        String str = nVar.f14512b;
        int i10 = nVar.f14511a;
        ByteBuffer byteBuffer = nVar.f14519i;
        i iVar = (i) this.f47461a.f7155a.get(str);
        if (iVar == null) {
            throw new IllegalStateException("Trying to create a platform view of unregistered type: " + str);
        }
        h create = iVar.create(z5 ? new MutableContextWrapper(this.f47463c) : this.f47463c, i10, byteBuffer != null ? iVar.getCreateArgsCodec().decodeMessage(byteBuffer) : null);
        View view = create.getView();
        if (view == null) {
            throw new IllegalStateException("PlatformView#getView() returned null, but an Android view reference was expected.");
        }
        view.setLayoutDirection(nVar.f14517g);
        this.f47472l.put(i10, create);
        Hh.w wVar = this.f47464d;
        if (wVar == null) {
            return create;
        }
        create.onFlutterViewAttached(wVar);
        return create;
    }

    public final void c() {
        int i10 = 0;
        while (true) {
            SparseArray sparseArray = this.n;
            if (i10 >= sparseArray.size()) {
                return;
            }
            d dVar = (d) sparseArray.valueAt(i10);
            dVar.b();
            dVar.d();
            i10++;
        }
    }

    @Override // io.flutter.plugin.platform.m
    public final void d(io.flutter.view.f fVar) {
        this.f47469i.f47413a = fVar;
    }

    public final void f(boolean z5) {
        int i10 = 0;
        while (true) {
            SparseArray sparseArray = this.n;
            if (i10 >= sparseArray.size()) {
                break;
            }
            int keyAt = sparseArray.keyAt(i10);
            d dVar = (d) sparseArray.valueAt(i10);
            if (this.f47477s.contains(Integer.valueOf(keyAt))) {
                Ih.c cVar = this.f47464d.f6625j;
                if (cVar != null) {
                    dVar.a(cVar.f8089b);
                }
                z5 &= dVar.c();
            } else {
                if (!this.f47475q) {
                    dVar.b();
                }
                dVar.setVisibility(8);
                this.f47464d.removeView(dVar);
            }
            i10++;
        }
        int i11 = 0;
        while (true) {
            SparseArray sparseArray2 = this.m;
            if (i11 >= sparseArray2.size()) {
                return;
            }
            int keyAt2 = sparseArray2.keyAt(i11);
            View view = (View) sparseArray2.get(keyAt2);
            if (!this.f47478t.contains(Integer.valueOf(keyAt2)) || (!z5 && this.f47476r)) {
                view.setVisibility(8);
            } else {
                view.setVisibility(0);
            }
            i11++;
        }
    }

    public final float g() {
        return this.f47463c.getResources().getDisplayMetrics().density;
    }

    public final MotionEvent i(float f6, Rh.o oVar, boolean z5) {
        long j10 = oVar.f14533p;
        int i10 = oVar.f14524e;
        MotionEvent w6 = this.u.w(K.c(j10));
        List<List> list = (List) oVar.f14526g;
        ArrayList arrayList = new ArrayList();
        for (List list2 : list) {
            MotionEvent.PointerCoords pointerCoords = new MotionEvent.PointerCoords();
            pointerCoords.orientation = (float) ((Double) list2.get(0)).doubleValue();
            pointerCoords.pressure = (float) ((Double) list2.get(1)).doubleValue();
            pointerCoords.size = (float) ((Double) list2.get(2)).doubleValue();
            double d7 = f6;
            pointerCoords.toolMajor = (float) (((Double) list2.get(3)).doubleValue() * d7);
            pointerCoords.toolMinor = (float) (((Double) list2.get(4)).doubleValue() * d7);
            pointerCoords.touchMajor = (float) (((Double) list2.get(5)).doubleValue() * d7);
            pointerCoords.touchMinor = (float) (((Double) list2.get(6)).doubleValue() * d7);
            pointerCoords.x = (float) (((Double) list2.get(7)).doubleValue() * d7);
            pointerCoords.y = (float) (((Double) list2.get(8)).doubleValue() * d7);
            arrayList.add(pointerCoords);
        }
        MotionEvent.PointerCoords[] pointerCoordsArr = (MotionEvent.PointerCoords[]) arrayList.toArray(new MotionEvent.PointerCoords[i10]);
        List<List> list3 = (List) oVar.f14525f;
        ArrayList arrayList2 = new ArrayList();
        for (List list4 : list3) {
            MotionEvent.PointerProperties pointerProperties = new MotionEvent.PointerProperties();
            pointerProperties.id = ((Integer) list4.get(0)).intValue();
            pointerProperties.toolType = ((Integer) list4.get(1)).intValue();
            arrayList2.add(pointerProperties);
        }
        MotionEvent.PointerProperties[] pointerPropertiesArr = (MotionEvent.PointerProperties[]) arrayList2.toArray(new MotionEvent.PointerProperties[i10]);
        if (z5 || w6 == null) {
            return MotionEvent.obtain(oVar.f14521b.longValue(), oVar.f14522c.longValue(), oVar.f14523d, oVar.f14524e, pointerPropertiesArr, pointerCoordsArr, oVar.f14527h, oVar.f14528i, oVar.f14529j, oVar.f14530k, oVar.f14531l, oVar.m, oVar.n, oVar.f14532o);
        }
        if (w6.getPointerCount() != i10 || w6.getAction() != oVar.f14523d) {
            return MotionEvent.obtain(w6.getDownTime(), w6.getEventTime(), oVar.f14523d, oVar.f14524e, pointerPropertiesArr, pointerCoordsArr, w6.getMetaState(), w6.getButtonState(), w6.getXPrecision(), w6.getYPrecision(), w6.getDeviceId(), w6.getEdgeFlags(), w6.getSource(), w6.getFlags());
        }
        if (pointerCoordsArr.length < 1) {
            return w6;
        }
        w6.offsetLocation(pointerCoordsArr[0].x - w6.getX(), pointerCoordsArr[0].y - w6.getY());
        return w6;
    }

    public final int j(double d7) {
        return (int) Math.round(d7 * g());
    }

    @Override // io.flutter.plugin.platform.m
    public final View v(int i10) {
        if (G(i10)) {
            return ((B) this.f47470j.get(Integer.valueOf(i10))).g();
        }
        h hVar = (h) this.f47472l.get(i10);
        if (hVar == null) {
            return null;
        }
        return hVar.getView();
    }
}
