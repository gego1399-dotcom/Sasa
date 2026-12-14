package com.google.android.material.bottomsheet;

import A.B;
import C1.b;
import C1.e;
import C3.h;
import Dc.g;
import Dc.n;
import Nc.l;
import R1.C0745a;
import R1.C0747b;
import R1.N;
import R1.W;
import R1.m0;
import S1.c;
import Tc.j;
import Y.i;
import Z1.d;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Property;
import android.util.SparseIntArray;
import android.util.TypedValue;
import android.view.AbsSavedState;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.google.firebase.messaging.ServiceStarter;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import com.talabat.R;
import e.C3080a;
import j0.f;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.WeakHashMap;
import n2.C4338a;
import yc.AbstractC5339a;
import zc.AbstractC5415a;

/* loaded from: classes3.dex */
public class BottomSheetBehavior<V extends View> extends b implements Oc.b {

    /* renamed from: A, reason: collision with root package name */
    public final g f31143A;

    /* renamed from: B, reason: collision with root package name */
    public final ValueAnimator f31144B;

    /* renamed from: C, reason: collision with root package name */
    public final int f31145C;

    /* renamed from: D, reason: collision with root package name */
    public int f31146D;

    /* renamed from: E, reason: collision with root package name */
    public int f31147E;

    /* renamed from: F, reason: collision with root package name */
    public final float f31148F;

    /* renamed from: G, reason: collision with root package name */
    public int f31149G;

    /* renamed from: H, reason: collision with root package name */
    public final float f31150H;

    /* renamed from: I, reason: collision with root package name */
    public boolean f31151I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f31152J;

    /* renamed from: K, reason: collision with root package name */
    public boolean f31153K;

    /* renamed from: L, reason: collision with root package name */
    public int f31154L;

    /* renamed from: M, reason: collision with root package name */
    public d f31155M;

    /* renamed from: N, reason: collision with root package name */
    public boolean f31156N;

    /* renamed from: O, reason: collision with root package name */
    public int f31157O;

    /* renamed from: P, reason: collision with root package name */
    public boolean f31158P;

    /* renamed from: Q, reason: collision with root package name */
    public final float f31159Q;

    /* renamed from: R, reason: collision with root package name */
    public int f31160R;

    /* renamed from: S, reason: collision with root package name */
    public int f31161S;

    /* renamed from: T, reason: collision with root package name */
    public int f31162T;

    /* renamed from: U, reason: collision with root package name */
    public WeakReference f31163U;

    /* renamed from: V, reason: collision with root package name */
    public WeakReference f31164V;

    /* renamed from: W, reason: collision with root package name */
    public final ArrayList f31165W;

    /* renamed from: X, reason: collision with root package name */
    public VelocityTracker f31166X;

    /* renamed from: Y, reason: collision with root package name */
    public Oc.g f31167Y;

    /* renamed from: Z, reason: collision with root package name */
    public int f31168Z;

    /* renamed from: a, reason: collision with root package name */
    public final int f31169a;

    /* renamed from: a0, reason: collision with root package name */
    public int f31170a0;

    /* renamed from: b, reason: collision with root package name */
    public boolean f31171b;
    public boolean b0;

    /* renamed from: c, reason: collision with root package name */
    public final float f31172c;
    public HashMap c0;

    /* renamed from: d, reason: collision with root package name */
    public final int f31173d;

    /* renamed from: d0, reason: collision with root package name */
    public final SparseIntArray f31174d0;

    /* renamed from: e, reason: collision with root package name */
    public int f31175e;

    /* renamed from: e0, reason: collision with root package name */
    public final Dc.d f31176e0;

    /* renamed from: f, reason: collision with root package name */
    public boolean f31177f;

    /* renamed from: g, reason: collision with root package name */
    public int f31178g;

    /* renamed from: h, reason: collision with root package name */
    public final int f31179h;

    /* renamed from: i, reason: collision with root package name */
    public final Tc.g f31180i;

    /* renamed from: j, reason: collision with root package name */
    public final ColorStateList f31181j;

    /* renamed from: k, reason: collision with root package name */
    public final int f31182k;

    /* renamed from: l, reason: collision with root package name */
    public final int f31183l;
    public int m;
    public final boolean n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean f31184o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f31185p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean f31186q;

    /* renamed from: r, reason: collision with root package name */
    public final boolean f31187r;

    /* renamed from: s, reason: collision with root package name */
    public final boolean f31188s;

    /* renamed from: t, reason: collision with root package name */
    public final boolean f31189t;
    public final boolean u;

    /* renamed from: v, reason: collision with root package name */
    public int f31190v;

    /* renamed from: w, reason: collision with root package name */
    public int f31191w;

    /* renamed from: x, reason: collision with root package name */
    public final boolean f31192x;

    /* renamed from: y, reason: collision with root package name */
    public final j f31193y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f31194z;

    public BottomSheetBehavior() {
        this.f31169a = 0;
        this.f31171b = true;
        this.f31182k = -1;
        this.f31183l = -1;
        this.f31143A = new g(this);
        this.f31148F = 0.5f;
        this.f31150H = -1.0f;
        this.f31153K = true;
        this.f31154L = 4;
        this.f31159Q = 0.1f;
        this.f31165W = new ArrayList();
        this.f31170a0 = -1;
        this.f31174d0 = new SparseIntArray();
        this.f31176e0 = new Dc.d(this, 0);
    }

    public static View A(View view) {
        if (view.getVisibility() != 0) {
            return null;
        }
        WeakHashMap weakHashMap = W.f13115a;
        if (view.isNestedScrollingEnabled()) {
            return view;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View A9 = A(viewGroup.getChildAt(i10));
            if (A9 != null) {
                return A9;
            }
        }
        return null;
    }

    public static BottomSheetBehavior B(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof e)) {
            throw new IllegalArgumentException("The view is not a child of CoordinatorLayout");
        }
        b bVar = ((e) layoutParams).f2212a;
        if (bVar instanceof BottomSheetBehavior) {
            return (BottomSheetBehavior) bVar;
        }
        throw new IllegalArgumentException("The view is not associated with BottomSheetBehavior");
    }

    public static int C(int i10, int i11, int i12, int i13) {
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i10, i11, i13);
        if (i12 == -1) {
            return childMeasureSpec;
        }
        int mode = View.MeasureSpec.getMode(childMeasureSpec);
        int size = View.MeasureSpec.getSize(childMeasureSpec);
        if (mode == 1073741824) {
            return View.MeasureSpec.makeMeasureSpec(Math.min(size, i12), 1073741824);
        }
        if (size != 0) {
            i12 = Math.min(size, i12);
        }
        return View.MeasureSpec.makeMeasureSpec(i12, LinearLayoutManager.INVALID_OFFSET);
    }

    public final int D() {
        if (this.f31171b) {
            return this.f31146D;
        }
        return Math.max(this.f31145C, this.f31187r ? 0 : this.f31191w);
    }

    public final int E(int i10) {
        if (i10 == 3) {
            return D();
        }
        if (i10 == 4) {
            return this.f31149G;
        }
        if (i10 == 5) {
            return this.f31162T;
        }
        if (i10 == 6) {
            return this.f31147E;
        }
        throw new IllegalArgumentException(f.f(i10, "Invalid state to get top offset: "));
    }

    public final boolean F() {
        WeakReference weakReference = this.f31163U;
        if (weakReference != null && weakReference.get() != null) {
            int[] iArr = new int[2];
            ((View) this.f31163U.get()).getLocationOnScreen(iArr);
            if (iArr[1] == 0) {
                return true;
            }
        }
        return false;
    }

    public final void G() {
        this.f31168Z = -1;
        this.f31170a0 = -1;
        VelocityTracker velocityTracker = this.f31166X;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f31166X = null;
        }
    }

    public final void H(boolean z5) {
        if (this.f31151I != z5) {
            this.f31151I = z5;
            if (!z5 && this.f31154L == 5) {
                J(4);
            }
            N();
        }
    }

    public final void I(int i10) {
        if (i10 == -1) {
            if (this.f31177f) {
                return;
            } else {
                this.f31177f = true;
            }
        } else {
            if (!this.f31177f && this.f31175e == i10) {
                return;
            }
            this.f31177f = false;
            this.f31175e = Math.max(0, i10);
        }
        Q();
    }

    public final void J(int i10) {
        if (i10 == 1 || i10 == 2) {
            throw new IllegalArgumentException(B.q(new StringBuilder("STATE_"), i10 == 1 ? "DRAGGING" : "SETTLING", " should not be set externally."));
        }
        if (!this.f31151I && i10 == 5) {
            Log.w("BottomSheetBehavior", "Cannot set state: " + i10);
            return;
        }
        int i11 = (i10 == 6 && this.f31171b && E(i10) <= this.f31146D) ? 3 : i10;
        WeakReference weakReference = this.f31163U;
        if (weakReference == null || weakReference.get() == null) {
            K(i10);
            return;
        }
        View view = (View) this.f31163U.get();
        Dc.a aVar = new Dc.a(this, view, i11, 0);
        ViewParent parent = view.getParent();
        if (parent != null && parent.isLayoutRequested()) {
            WeakHashMap weakHashMap = W.f13115a;
            if (view.isAttachedToWindow()) {
                view.post(aVar);
                return;
            }
        }
        aVar.run();
    }

    public final void K(int i10) {
        View view;
        if (this.f31154L == i10) {
            return;
        }
        this.f31154L = i10;
        if (i10 != 4 && i10 != 3 && i10 != 6) {
            boolean z5 = this.f31151I;
        }
        WeakReference weakReference = this.f31163U;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        int i11 = 0;
        if (i10 == 3) {
            P(true);
        } else if (i10 == 6 || i10 == 5 || i10 == 4) {
            P(false);
        }
        O(i10, true);
        while (true) {
            ArrayList arrayList = this.f31165W;
            if (i11 >= arrayList.size()) {
                N();
                return;
            } else {
                ((Dc.e) arrayList.get(i11)).c(view, i10);
                i11++;
            }
        }
    }

    public final boolean L(View view, float f6) {
        if (this.f31152J) {
            return true;
        }
        if (view.getTop() < this.f31149G) {
            return false;
        }
        return Math.abs(((f6 * this.f31159Q) + ((float) view.getTop())) - ((float) this.f31149G)) / ((float) y()) > 0.5f;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0030, code lost:
    
        if (r3 != false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0012, code lost:
    
        if (r1.o(r3.getLeft(), r0) != false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0032, code lost:
    
        K(2);
        O(r4, true);
        r2.f31143A.k(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x003f, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void M(android.view.View r3, int r4, boolean r5) {
        /*
            r2 = this;
            int r0 = r2.E(r4)
            Z1.d r1 = r2.f31155M
            if (r1 == 0) goto L40
            if (r5 == 0) goto L15
            int r3 = r3.getLeft()
            boolean r3 = r1.o(r3, r0)
            if (r3 == 0) goto L40
            goto L32
        L15:
            int r5 = r3.getLeft()
            r1.f19108r = r3
            r3 = -1
            r1.f19095c = r3
            r3 = 0
            boolean r3 = r1.h(r5, r0, r3, r3)
            if (r3 != 0) goto L30
            int r5 = r1.f19093a
            if (r5 != 0) goto L30
            android.view.View r5 = r1.f19108r
            if (r5 == 0) goto L30
            r5 = 0
            r1.f19108r = r5
        L30:
            if (r3 == 0) goto L40
        L32:
            r3 = 2
            r2.K(r3)
            r3 = 1
            r2.O(r4, r3)
            Dc.g r3 = r2.f31143A
            r3.k(r4)
            return
        L40:
            r2.K(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.bottomsheet.BottomSheetBehavior.M(android.view.View, int, boolean):void");
    }

    public final void N() {
        View view;
        int i10;
        WeakReference weakReference = this.f31163U;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        W.i(view, 524288);
        W.g(view, 0);
        W.i(view, 262144);
        W.g(view, 0);
        W.i(view, 1048576);
        W.g(view, 0);
        SparseIntArray sparseIntArray = this.f31174d0;
        int i11 = sparseIntArray.get(0, -1);
        if (i11 != -1) {
            W.i(view, i11);
            W.g(view, 0);
            sparseIntArray.delete(0);
        }
        if (!this.f31171b && this.f31154L != 6) {
            String string = view.getResources().getString(R.string.bottomsheet_action_expand_halfway);
            h hVar = new h(r5, 1, this);
            ArrayList e10 = W.e(view);
            int i12 = 0;
            while (true) {
                if (i12 >= e10.size()) {
                    int i13 = 0;
                    int i14 = -1;
                    while (true) {
                        int[] iArr = W.f13118d;
                        if (i13 >= 32 || i14 != -1) {
                            break;
                        }
                        int i15 = iArr[i13];
                        boolean z5 = true;
                        for (int i16 = 0; i16 < e10.size(); i16++) {
                            z5 &= ((c) e10.get(i16)).b() != i15;
                        }
                        if (z5) {
                            i14 = i15;
                        }
                        i13++;
                    }
                    i10 = i14;
                } else {
                    if (TextUtils.equals(string, ((c) e10.get(i12)).c())) {
                        i10 = ((c) e10.get(i12)).b();
                        break;
                    }
                    i12++;
                }
            }
            if (i10 != -1) {
                c cVar = new c(null, i10, string, hVar, null);
                View.AccessibilityDelegate c2 = W.c(view);
                C0747b c0747b = c2 == null ? null : c2 instanceof C0745a ? ((C0745a) c2).f13126a : new C0747b(c2);
                if (c0747b == null) {
                    c0747b = new C0747b();
                }
                W.l(view, c0747b);
                W.i(view, cVar.b());
                W.e(view).add(cVar);
                W.g(view, 0);
            }
            sparseIntArray.put(0, i10);
        }
        if (this.f31151I) {
            int i17 = 5;
            if (this.f31154L != 5) {
                W.j(view, c.f14917l, new h(i17, 1, this));
            }
        }
        int i18 = this.f31154L;
        int i19 = 4;
        int i20 = 3;
        if (i18 == 3) {
            W.j(view, c.f14916k, new h(this.f31171b ? 4 : 6, 1, this));
            return;
        }
        if (i18 == 4) {
            W.j(view, c.f14915j, new h(this.f31171b ? 3 : 6, 1, this));
        } else {
            if (i18 != 6) {
                return;
            }
            W.j(view, c.f14916k, new h(i19, 1, this));
            W.j(view, c.f14915j, new h(i20, 1, this));
        }
    }

    public final void O(int i10, boolean z5) {
        Tc.g gVar;
        if (i10 == 2) {
            return;
        }
        boolean z6 = this.f31154L == 3 && (this.f31192x || F());
        if (this.f31194z == z6 || (gVar = this.f31180i) == null) {
            return;
        }
        this.f31194z = z6;
        ValueAnimator valueAnimator = this.f31144B;
        if (!z5 || valueAnimator == null) {
            if (valueAnimator != null && valueAnimator.isRunning()) {
                valueAnimator.cancel();
            }
            gVar.l(this.f31194z ? x() : 1.0f);
            return;
        }
        if (valueAnimator.isRunning()) {
            valueAnimator.reverse();
        } else {
            valueAnimator.setFloatValues(gVar.f15743a.f15736i, z6 ? x() : 1.0f);
            valueAnimator.start();
        }
    }

    public final void P(boolean z5) {
        WeakReference weakReference = this.f31163U;
        if (weakReference == null) {
            return;
        }
        ViewParent parent = ((View) weakReference.get()).getParent();
        if (parent instanceof CoordinatorLayout) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
            int childCount = coordinatorLayout.getChildCount();
            if (z5) {
                if (this.c0 != null) {
                    return;
                } else {
                    this.c0 = new HashMap(childCount);
                }
            }
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = coordinatorLayout.getChildAt(i10);
                if (childAt != this.f31163U.get() && z5) {
                    this.c0.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                }
            }
            if (z5) {
                return;
            }
            this.c0 = null;
        }
    }

    public final void Q() {
        View view;
        if (this.f31163U != null) {
            w();
            if (this.f31154L != 4 || (view = (View) this.f31163U.get()) == null) {
                return;
            }
            view.requestLayout();
        }
    }

    @Override // Oc.b
    public final void a(C3080a c3080a) {
        Oc.g gVar = this.f31167Y;
        if (gVar == null) {
            return;
        }
        if (gVar.f11270f == null) {
            Log.w("MaterialBackHelper", "Must call startBackProgress() before updateBackProgress()");
        }
        C3080a c3080a2 = gVar.f11270f;
        gVar.f11270f = c3080a;
        if (c3080a2 == null) {
            return;
        }
        gVar.b(c3080a.f43061c);
    }

    @Override // Oc.b
    public final void b() {
        Oc.g gVar = this.f31167Y;
        if (gVar == null) {
            return;
        }
        if (gVar.f11270f == null) {
            Log.w("MaterialBackHelper", "Must call startBackProgress() and updateBackProgress() before cancelBackProgress()");
        }
        C3080a c3080a = gVar.f11270f;
        gVar.f11270f = null;
        if (c3080a == null) {
            return;
        }
        AnimatorSet a2 = gVar.a();
        a2.setDuration(gVar.f11269e);
        a2.start();
    }

    @Override // Oc.b
    public final void c(C3080a c3080a) {
        Oc.g gVar = this.f31167Y;
        if (gVar == null) {
            return;
        }
        gVar.f11270f = c3080a;
    }

    @Override // Oc.b
    public final void d() {
        Oc.g gVar = this.f31167Y;
        if (gVar == null) {
            return;
        }
        int i10 = gVar.f11268d;
        int i11 = gVar.f11267c;
        C3080a c3080a = gVar.f11270f;
        gVar.f11270f = null;
        if (c3080a != null) {
            float f6 = c3080a.f43061c;
            if (Build.VERSION.SDK_INT >= 34) {
                if (!this.f31151I) {
                    AnimatorSet a2 = gVar.a();
                    a2.setDuration(AbstractC5415a.c(f6, i11, i10));
                    a2.start();
                    J(4);
                    return;
                }
                Bc.a aVar = new Bc.a(1, this);
                View view = gVar.f11266b;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, view.getScaleY() * view.getHeight());
                ofFloat.setInterpolator(new C4338a(1));
                ofFloat.setDuration(AbstractC5415a.c(f6, i11, i10));
                ofFloat.addListener(new Bc.a(2, gVar));
                ofFloat.addListener(aVar);
                ofFloat.start();
                return;
            }
        }
        J(this.f31151I ? 5 : 4);
    }

    @Override // C1.b
    public final void g(e eVar) {
        this.f31163U = null;
        this.f31155M = null;
        this.f31167Y = null;
    }

    @Override // C1.b
    public final void j() {
        this.f31163U = null;
        this.f31155M = null;
        this.f31167Y = null;
    }

    @Override // C1.b
    public final boolean k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        int i10;
        d dVar;
        if (!view.isShown() || !this.f31153K) {
            this.f31156N = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            G();
        }
        if (this.f31166X == null) {
            this.f31166X = VelocityTracker.obtain();
        }
        this.f31166X.addMovement(motionEvent);
        if (actionMasked == 0) {
            int x10 = (int) motionEvent.getX();
            this.f31170a0 = (int) motionEvent.getY();
            if (this.f31154L != 2) {
                WeakReference weakReference = this.f31164V;
                View view2 = weakReference != null ? (View) weakReference.get() : null;
                if (view2 != null && coordinatorLayout.i(view2, x10, this.f31170a0)) {
                    this.f31168Z = motionEvent.getPointerId(motionEvent.getActionIndex());
                    this.b0 = true;
                }
            }
            this.f31156N = this.f31168Z == -1 && !coordinatorLayout.i(view, x10, this.f31170a0);
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.b0 = false;
            this.f31168Z = -1;
            if (this.f31156N) {
                this.f31156N = false;
                return false;
            }
        }
        if (this.f31156N || (dVar = this.f31155M) == null || !dVar.p(motionEvent)) {
            WeakReference weakReference2 = this.f31164V;
            View view3 = weakReference2 != null ? (View) weakReference2.get() : null;
            if (actionMasked != 2 || view3 == null || this.f31156N || this.f31154L == 1 || coordinatorLayout.i(view3, (int) motionEvent.getX(), (int) motionEvent.getY()) || this.f31155M == null || (i10 = this.f31170a0) == -1 || Math.abs(i10 - motionEvent.getY()) <= this.f31155M.f19094b) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // C1.b
    public final boolean l(CoordinatorLayout coordinatorLayout, View view, int i10) {
        WeakHashMap weakHashMap = W.f13115a;
        if (coordinatorLayout.getFitsSystemWindows() && !view.getFitsSystemWindows()) {
            view.setFitsSystemWindows(true);
        }
        int i11 = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        if (this.f31163U == null) {
            this.f31178g = coordinatorLayout.getResources().getDimensionPixelSize(R.dimen.design_bottom_sheet_peek_height_min);
            boolean z5 = (Build.VERSION.SDK_INT < 29 || this.n || this.f31177f) ? false : true;
            if (this.f31184o || this.f31185p || this.f31186q || this.f31188s || this.f31189t || this.u || z5) {
                Dc.c cVar = new Dc.c(z5, (int) (objArr2 == true ? 1 : 0), (Object) this);
                int paddingStart = view.getPaddingStart();
                view.getPaddingTop();
                int paddingEnd = view.getPaddingEnd();
                int paddingBottom = view.getPaddingBottom();
                D2.j jVar = new D2.j();
                jVar.f3176a = paddingStart;
                jVar.f3177b = paddingEnd;
                jVar.f3178c = paddingBottom;
                N.c(view, new i(cVar, jVar, objArr == true ? 1 : 0));
                if (view.isAttachedToWindow()) {
                    view.requestApplyInsets();
                } else {
                    view.addOnAttachStateChangeListener(new l());
                }
            }
            m0.a(view, new n(view));
            this.f31163U = new WeakReference(view);
            this.f31167Y = new Oc.g(view);
            Tc.g gVar = this.f31180i;
            if (gVar != null) {
                view.setBackground(gVar);
                float f6 = this.f31150H;
                if (f6 == -1.0f) {
                    f6 = view.getElevation();
                }
                gVar.j(f6);
            } else {
                ColorStateList colorStateList = this.f31181j;
                if (colorStateList != null) {
                    view.setBackgroundTintList(colorStateList);
                }
            }
            N();
            if (view.getImportantForAccessibility() == 0) {
                view.setImportantForAccessibility(1);
            }
        }
        if (this.f31155M == null) {
            this.f31155M = new d(coordinatorLayout.getContext(), coordinatorLayout, this.f31176e0);
        }
        int top = view.getTop();
        coordinatorLayout.k(view, i10);
        this.f31161S = coordinatorLayout.getWidth();
        this.f31162T = coordinatorLayout.getHeight();
        int height = view.getHeight();
        this.f31160R = height;
        int i12 = this.f31162T;
        int i13 = i12 - height;
        int i14 = this.f31191w;
        if (i13 < i14) {
            boolean z6 = this.f31187r;
            int i15 = this.f31183l;
            if (z6) {
                if (i15 != -1) {
                    i12 = Math.min(i12, i15);
                }
                this.f31160R = i12;
            } else {
                int i16 = i12 - i14;
                if (i15 != -1) {
                    i16 = Math.min(i16, i15);
                }
                this.f31160R = i16;
            }
        }
        this.f31146D = Math.max(0, this.f31162T - this.f31160R);
        this.f31147E = (int) ((1.0f - this.f31148F) * this.f31162T);
        w();
        int i17 = this.f31154L;
        if (i17 == 3) {
            view.offsetTopAndBottom(D());
        } else if (i17 == 6) {
            view.offsetTopAndBottom(this.f31147E);
        } else if (this.f31151I && i17 == 5) {
            view.offsetTopAndBottom(this.f31162T);
        } else if (i17 == 4) {
            view.offsetTopAndBottom(this.f31149G);
        } else if (i17 == 1 || i17 == 2) {
            view.offsetTopAndBottom(top - view.getTop());
        }
        O(this.f31154L, false);
        this.f31164V = new WeakReference(A(view));
        while (true) {
            ArrayList arrayList = this.f31165W;
            if (i11 >= arrayList.size()) {
                return true;
            }
            ((Dc.e) arrayList.get(i11)).a(view);
            i11++;
        }
    }

    @Override // C1.b
    public final boolean m(CoordinatorLayout coordinatorLayout, View view, int i10, int i11, int i12) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(C(i10, coordinatorLayout.getPaddingRight() + coordinatorLayout.getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i11, this.f31182k, marginLayoutParams.width), C(i12, coordinatorLayout.getPaddingBottom() + coordinatorLayout.getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, this.f31183l, marginLayoutParams.height));
        return true;
    }

    @Override // C1.b
    public final boolean n(View view) {
        WeakReference weakReference = this.f31164V;
        return (weakReference == null || view != weakReference.get() || this.f31154L == 3) ? false : true;
    }

    @Override // C1.b
    public final void o(CoordinatorLayout coordinatorLayout, View view, View view2, int i10, int i11, int[] iArr, int i12) {
        if (i12 == 1) {
            return;
        }
        WeakReference weakReference = this.f31164V;
        if (view2 != (weakReference != null ? (View) weakReference.get() : null)) {
            return;
        }
        int top = view.getTop();
        int i13 = top - i11;
        if (i11 > 0) {
            if (i13 < D()) {
                int D10 = top - D();
                iArr[1] = D10;
                int i14 = -D10;
                WeakHashMap weakHashMap = W.f13115a;
                view.offsetTopAndBottom(i14);
                K(3);
            } else {
                if (!this.f31153K) {
                    return;
                }
                iArr[1] = i11;
                WeakHashMap weakHashMap2 = W.f13115a;
                view.offsetTopAndBottom(-i11);
                K(1);
            }
        } else if (i11 < 0 && !view2.canScrollVertically(-1)) {
            int i15 = this.f31149G;
            if (i13 > i15 && !this.f31151I) {
                int i16 = top - i15;
                iArr[1] = i16;
                int i17 = -i16;
                WeakHashMap weakHashMap3 = W.f13115a;
                view.offsetTopAndBottom(i17);
                K(4);
            } else {
                if (!this.f31153K) {
                    return;
                }
                iArr[1] = i11;
                WeakHashMap weakHashMap4 = W.f13115a;
                view.offsetTopAndBottom(-i11);
                K(1);
            }
        }
        z(view.getTop());
        this.f31157O = i11;
        this.f31158P = true;
    }

    @Override // C1.b
    public final void p(CoordinatorLayout coordinatorLayout, View view, int i10, int i11, int i12, int[] iArr) {
    }

    @Override // C1.b
    public final void r(View view, Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        int i10 = this.f31169a;
        if (i10 != 0) {
            if (i10 == -1 || (i10 & 1) == 1) {
                this.f31175e = savedState.f31196d;
            }
            if (i10 == -1 || (i10 & 2) == 2) {
                this.f31171b = savedState.f31197e;
            }
            if (i10 == -1 || (i10 & 4) == 4) {
                this.f31151I = savedState.f31198f;
            }
            if (i10 == -1 || (i10 & 8) == 8) {
                this.f31152J = savedState.f31199g;
            }
        }
        int i11 = savedState.f31195c;
        if (i11 == 1 || i11 == 2) {
            this.f31154L = 4;
        } else {
            this.f31154L = i11;
        }
    }

    @Override // C1.b
    public final Parcelable s(View view) {
        AbsSavedState absSavedState = View.BaseSavedState.EMPTY_STATE;
        return new SavedState(this);
    }

    @Override // C1.b
    public final boolean t(CoordinatorLayout coordinatorLayout, View view, View view2, int i10, int i11) {
        this.f31157O = 0;
        this.f31158P = false;
        return (i10 & 2) != 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0030, code lost:
    
        if (r4.getTop() <= r2.f31147E) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0071, code lost:
    
        if (java.lang.Math.abs(r3 - r2.f31146D) < java.lang.Math.abs(r3 - r2.f31149G)) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0080, code lost:
    
        if (r3 < java.lang.Math.abs(r3 - r2.f31149G)) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0090, code lost:
    
        if (java.lang.Math.abs(r3 - r1) < java.lang.Math.abs(r3 - r2.f31149G)) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00ac, code lost:
    
        if (java.lang.Math.abs(r3 - r2.f31147E) < java.lang.Math.abs(r3 - r2.f31149G)) goto L50;
     */
    @Override // C1.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void u(androidx.coordinatorlayout.widget.CoordinatorLayout r3, android.view.View r4, android.view.View r5, int r6) {
        /*
            r2 = this;
            int r3 = r4.getTop()
            int r6 = r2.D()
            r0 = 3
            if (r3 != r6) goto Lf
            r2.K(r0)
            return
        Lf:
            java.lang.ref.WeakReference r3 = r2.f31164V
            if (r3 == 0) goto Lb5
            java.lang.Object r3 = r3.get()
            if (r5 != r3) goto Lb5
            boolean r3 = r2.f31158P
            if (r3 != 0) goto L1f
            goto Lb5
        L1f:
            int r3 = r2.f31157O
            r5 = 6
            if (r3 <= 0) goto L34
            boolean r3 = r2.f31171b
            if (r3 == 0) goto L2a
            goto Laf
        L2a:
            int r3 = r4.getTop()
            int r6 = r2.f31147E
            if (r3 <= r6) goto Laf
            goto Lae
        L34:
            boolean r3 = r2.f31151I
            if (r3 == 0) goto L55
            android.view.VelocityTracker r3 = r2.f31166X
            if (r3 != 0) goto L3e
            r3 = 0
            goto L4d
        L3e:
            r6 = 1000(0x3e8, float:1.401E-42)
            float r1 = r2.f31172c
            r3.computeCurrentVelocity(r6, r1)
            android.view.VelocityTracker r3 = r2.f31166X
            int r6 = r2.f31168Z
            float r3 = r3.getYVelocity(r6)
        L4d:
            boolean r3 = r2.L(r4, r3)
            if (r3 == 0) goto L55
            r0 = 5
            goto Laf
        L55:
            int r3 = r2.f31157O
            r6 = 4
            if (r3 != 0) goto L93
            int r3 = r4.getTop()
            boolean r1 = r2.f31171b
            if (r1 == 0) goto L74
            int r5 = r2.f31146D
            int r5 = r3 - r5
            int r5 = java.lang.Math.abs(r5)
            int r1 = r2.f31149G
            int r3 = r3 - r1
            int r3 = java.lang.Math.abs(r3)
            if (r5 >= r3) goto L97
            goto Laf
        L74:
            int r1 = r2.f31147E
            if (r3 >= r1) goto L83
            int r6 = r2.f31149G
            int r6 = r3 - r6
            int r6 = java.lang.Math.abs(r6)
            if (r3 >= r6) goto Lae
            goto Laf
        L83:
            int r0 = r3 - r1
            int r0 = java.lang.Math.abs(r0)
            int r1 = r2.f31149G
            int r3 = r3 - r1
            int r3 = java.lang.Math.abs(r3)
            if (r0 >= r3) goto L97
            goto Lae
        L93:
            boolean r3 = r2.f31171b
            if (r3 == 0) goto L99
        L97:
            r0 = r6
            goto Laf
        L99:
            int r3 = r4.getTop()
            int r0 = r2.f31147E
            int r0 = r3 - r0
            int r0 = java.lang.Math.abs(r0)
            int r1 = r2.f31149G
            int r3 = r3 - r1
            int r3 = java.lang.Math.abs(r3)
            if (r0 >= r3) goto L97
        Lae:
            r0 = r5
        Laf:
            r3 = 0
            r2.M(r4, r0, r3)
            r2.f31158P = r3
        Lb5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.bottomsheet.BottomSheetBehavior.u(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.View, int):void");
    }

    @Override // C1.b
    public final boolean v(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        if (!view.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        int i10 = this.f31154L;
        if (i10 == 1 && actionMasked == 0) {
            return true;
        }
        d dVar = this.f31155M;
        if (dVar != null && (this.f31153K || i10 == 1)) {
            dVar.j(motionEvent);
        }
        if (actionMasked == 0) {
            G();
        }
        if (this.f31166X == null) {
            this.f31166X = VelocityTracker.obtain();
        }
        this.f31166X.addMovement(motionEvent);
        if (this.f31155M != null && ((this.f31153K || this.f31154L == 1) && actionMasked == 2 && !this.f31156N)) {
            float abs = Math.abs(this.f31170a0 - motionEvent.getY());
            d dVar2 = this.f31155M;
            if (abs > dVar2.f19094b) {
                dVar2.b(view, motionEvent.getPointerId(motionEvent.getActionIndex()));
            }
        }
        return !this.f31156N;
    }

    public final void w() {
        int y6 = y();
        if (this.f31171b) {
            this.f31149G = Math.max(this.f31162T - y6, this.f31146D);
        } else {
            this.f31149G = this.f31162T - y6;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final float x() {
        /*
            r5 = this;
            Tc.g r0 = r5.f31180i
            r1 = 0
            if (r0 == 0) goto L71
            java.lang.ref.WeakReference r0 = r5.f31163U
            if (r0 == 0) goto L71
            java.lang.Object r0 = r0.get()
            if (r0 == 0) goto L71
            int r0 = android.os.Build.VERSION.SDK_INT
            r2 = 31
            if (r0 < r2) goto L71
            java.lang.ref.WeakReference r0 = r5.f31163U
            java.lang.Object r0 = r0.get()
            android.view.View r0 = (android.view.View) r0
            boolean r2 = r5.F()
            if (r2 == 0) goto L71
            android.view.WindowInsets r0 = r0.getRootWindowInsets()
            if (r0 == 0) goto L71
            Tc.g r2 = r5.f31180i
            float r2 = r2.g()
            r3 = 0
            android.view.RoundedCorner r3 = r0.getRoundedCorner(r3)
            if (r3 == 0) goto L45
            int r3 = r3.getRadius()
            float r3 = (float) r3
            int r4 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r4 <= 0) goto L45
            int r4 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r4 <= 0) goto L45
            float r3 = r3 / r2
            goto L46
        L45:
            r3 = r1
        L46:
            Tc.g r2 = r5.f31180i
            Tc.f r4 = r2.f15743a
            Tc.j r4 = r4.f15728a
            Tc.c r4 = r4.f15769f
            android.graphics.RectF r2 = r2.f()
            float r2 = r4.a(r2)
            r4 = 1
            android.view.RoundedCorner r0 = r0.getRoundedCorner(r4)
            if (r0 == 0) goto L6c
            int r0 = r0.getRadius()
            float r0 = (float) r0
            int r4 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r4 <= 0) goto L6c
            int r4 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r4 <= 0) goto L6c
            float r1 = r0 / r2
        L6c:
            float r0 = java.lang.Math.max(r3, r1)
            return r0
        L71:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.bottomsheet.BottomSheetBehavior.x():float");
    }

    public final int y() {
        int i10;
        return this.f31177f ? Math.min(Math.max(this.f31178g, this.f31162T - ((this.f31161S * 9) / 16)), this.f31160R) + this.f31190v : (this.n || this.f31184o || (i10 = this.m) <= 0) ? this.f31175e + this.f31190v : Math.max(this.f31175e, i10 + this.f31179h);
    }

    public final void z(int i10) {
        View view = (View) this.f31163U.get();
        if (view != null) {
            ArrayList arrayList = this.f31165W;
            if (arrayList.isEmpty()) {
                return;
            }
            int i11 = this.f31149G;
            if (i10 <= i11 && i11 != D()) {
                D();
            }
            for (int i12 = 0; i12 < arrayList.size(); i12++) {
                ((Dc.e) arrayList.get(i12)).b(view);
            }
        }
    }

    public static class SavedState extends androidx.customview.view.AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* renamed from: c, reason: collision with root package name */
        public final int f31195c;

        /* renamed from: d, reason: collision with root package name */
        public final int f31196d;

        /* renamed from: e, reason: collision with root package name */
        public final boolean f31197e;

        /* renamed from: f, reason: collision with root package name */
        public final boolean f31198f;

        /* renamed from: g, reason: collision with root package name */
        public final boolean f31199g;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f31195c = parcel.readInt();
            this.f31196d = parcel.readInt();
            this.f31197e = parcel.readInt() == 1;
            this.f31198f = parcel.readInt() == 1;
            this.f31199g = parcel.readInt() == 1;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f31195c);
            parcel.writeInt(this.f31196d);
            parcel.writeInt(this.f31197e ? 1 : 0);
            parcel.writeInt(this.f31198f ? 1 : 0);
            parcel.writeInt(this.f31199g ? 1 : 0);
        }

        public SavedState(BottomSheetBehavior bottomSheetBehavior) {
            super(AbsSavedState.EMPTY_STATE);
            this.f31195c = bottomSheetBehavior.f31154L;
            this.f31196d = bottomSheetBehavior.f31175e;
            this.f31197e = bottomSheetBehavior.f31171b;
            this.f31198f = bottomSheetBehavior.f31151I;
            this.f31199g = bottomSheetBehavior.f31152J;
        }
    }

    public BottomSheetBehavior(Context context, AttributeSet attributeSet) {
        int i10;
        int i11 = 0;
        this.f31169a = 0;
        this.f31171b = true;
        this.f31182k = -1;
        this.f31183l = -1;
        this.f31143A = new g(this);
        this.f31148F = 0.5f;
        this.f31150H = -1.0f;
        this.f31153K = true;
        this.f31154L = 4;
        this.f31159Q = 0.1f;
        this.f31165W = new ArrayList();
        this.f31170a0 = -1;
        this.f31174d0 = new SparseIntArray();
        this.f31176e0 = new Dc.d(this, i11);
        this.f31179h = context.getResources().getDimensionPixelSize(R.dimen.mtrl_min_touch_target_size);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC5339a.f58496c);
        if (obtainStyledAttributes.hasValue(3)) {
            this.f31181j = kotlin.jvm.internal.j.G(context, obtainStyledAttributes, 3);
        }
        if (obtainStyledAttributes.hasValue(21)) {
            this.f31193y = j.b(context, attributeSet, R.attr.bottomSheetStyle, R.style.Widget_Design_BottomSheet_Modal).a();
        }
        j jVar = this.f31193y;
        if (jVar != null) {
            Tc.g gVar = new Tc.g(jVar);
            this.f31180i = gVar;
            gVar.i(context);
            ColorStateList colorStateList = this.f31181j;
            if (colorStateList != null) {
                this.f31180i.k(colorStateList);
            } else {
                TypedValue typedValue = new TypedValue();
                context.getTheme().resolveAttribute(android.R.attr.colorBackground, typedValue, true);
                this.f31180i.setTint(typedValue.data);
            }
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(x(), 1.0f);
        this.f31144B = ofFloat;
        ofFloat.setDuration(500L);
        this.f31144B.addUpdateListener(new Dc.b(i11, this));
        this.f31150H = obtainStyledAttributes.getDimension(2, -1.0f);
        if (obtainStyledAttributes.hasValue(0)) {
            this.f31182k = obtainStyledAttributes.getDimensionPixelSize(0, -1);
        }
        if (obtainStyledAttributes.hasValue(1)) {
            this.f31183l = obtainStyledAttributes.getDimensionPixelSize(1, -1);
        }
        TypedValue peekValue = obtainStyledAttributes.peekValue(9);
        if (peekValue != null && (i10 = peekValue.data) == -1) {
            I(i10);
        } else {
            I(obtainStyledAttributes.getDimensionPixelSize(9, -1));
        }
        H(obtainStyledAttributes.getBoolean(8, false));
        this.n = obtainStyledAttributes.getBoolean(13, false);
        boolean z5 = obtainStyledAttributes.getBoolean(6, true);
        if (this.f31171b != z5) {
            this.f31171b = z5;
            if (this.f31163U != null) {
                w();
            }
            K((this.f31171b && this.f31154L == 6) ? 3 : this.f31154L);
            O(this.f31154L, true);
            N();
        }
        this.f31152J = obtainStyledAttributes.getBoolean(12, false);
        this.f31153K = obtainStyledAttributes.getBoolean(4, true);
        this.f31169a = obtainStyledAttributes.getInt(10, 0);
        float f6 = obtainStyledAttributes.getFloat(7, 0.5f);
        if (f6 > BitmapDescriptorFactory.HUE_RED && f6 < 1.0f) {
            this.f31148F = f6;
            if (this.f31163U != null) {
                this.f31147E = (int) ((1.0f - f6) * this.f31162T);
            }
            TypedValue peekValue2 = obtainStyledAttributes.peekValue(5);
            if (peekValue2 != null && peekValue2.type == 16) {
                int i12 = peekValue2.data;
                if (i12 >= 0) {
                    this.f31145C = i12;
                    O(this.f31154L, true);
                } else {
                    throw new IllegalArgumentException("offset must be greater than or equal to 0");
                }
            } else {
                int dimensionPixelOffset = obtainStyledAttributes.getDimensionPixelOffset(5, 0);
                if (dimensionPixelOffset >= 0) {
                    this.f31145C = dimensionPixelOffset;
                    O(this.f31154L, true);
                } else {
                    throw new IllegalArgumentException("offset must be greater than or equal to 0");
                }
            }
            this.f31173d = obtainStyledAttributes.getInt(11, ServiceStarter.ERROR_UNKNOWN);
            this.f31184o = obtainStyledAttributes.getBoolean(17, false);
            this.f31185p = obtainStyledAttributes.getBoolean(18, false);
            this.f31186q = obtainStyledAttributes.getBoolean(19, false);
            this.f31187r = obtainStyledAttributes.getBoolean(20, true);
            this.f31188s = obtainStyledAttributes.getBoolean(14, false);
            this.f31189t = obtainStyledAttributes.getBoolean(15, false);
            this.u = obtainStyledAttributes.getBoolean(16, false);
            this.f31192x = obtainStyledAttributes.getBoolean(23, true);
            obtainStyledAttributes.recycle();
            this.f31172c = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
            return;
        }
        throw new IllegalArgumentException("ratio must be a float value between 0 and 1");
    }
}
