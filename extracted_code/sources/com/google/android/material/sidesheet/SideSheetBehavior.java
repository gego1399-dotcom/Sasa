package com.google.android.material.sidesheet;

import A.B;
import C1.b;
import C1.e;
import Oc.h;
import R1.W;
import Rh.C;
import S1.c;
import S1.o;
import Tc.g;
import Tc.j;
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
import android.util.AttributeSet;
import android.util.Log;
import android.util.Property;
import android.util.TypedValue;
import android.view.AbsSavedState;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.sidesheet.SideSheetBehavior;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import com.talabat.R;
import e.C3080a;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;
import n2.C4338a;
import yc.AbstractC5339a;
import za.i;
import zc.AbstractC5415a;

/* loaded from: classes3.dex */
public class SideSheetBehavior<V extends View> extends b implements Oc.b {

    /* renamed from: a, reason: collision with root package name */
    public i f31362a;

    /* renamed from: b, reason: collision with root package name */
    public final g f31363b;

    /* renamed from: c, reason: collision with root package name */
    public final ColorStateList f31364c;

    /* renamed from: d, reason: collision with root package name */
    public final j f31365d;

    /* renamed from: e, reason: collision with root package name */
    public final Dc.g f31366e;

    /* renamed from: f, reason: collision with root package name */
    public final float f31367f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f31368g;

    /* renamed from: h, reason: collision with root package name */
    public int f31369h;

    /* renamed from: i, reason: collision with root package name */
    public d f31370i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f31371j;

    /* renamed from: k, reason: collision with root package name */
    public final float f31372k;

    /* renamed from: l, reason: collision with root package name */
    public int f31373l;
    public int m;
    public int n;

    /* renamed from: o, reason: collision with root package name */
    public int f31374o;

    /* renamed from: p, reason: collision with root package name */
    public WeakReference f31375p;

    /* renamed from: q, reason: collision with root package name */
    public WeakReference f31376q;

    /* renamed from: r, reason: collision with root package name */
    public final int f31377r;

    /* renamed from: s, reason: collision with root package name */
    public VelocityTracker f31378s;

    /* renamed from: t, reason: collision with root package name */
    public Oc.i f31379t;
    public int u;

    /* renamed from: v, reason: collision with root package name */
    public final LinkedHashSet f31380v;

    /* renamed from: w, reason: collision with root package name */
    public final Dc.d f31381w;

    public SideSheetBehavior() {
        this.f31366e = new Dc.g(this);
        this.f31368g = true;
        this.f31369h = 5;
        this.f31372k = 0.1f;
        this.f31377r = -1;
        this.f31380v = new LinkedHashSet();
        this.f31381w = new Dc.d(this, 1);
    }

    public final void A() {
        View view;
        WeakReference weakReference = this.f31375p;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        W.i(view, 262144);
        W.g(view, 0);
        W.i(view, 1048576);
        W.g(view, 0);
        final int i10 = 5;
        if (this.f31369h != 5) {
            W.j(view, c.f14917l, new o() { // from class: Uc.b
                @Override // S1.o
                public final boolean d(View view2) {
                    SideSheetBehavior.this.w(i10);
                    return true;
                }
            });
        }
        final int i11 = 3;
        if (this.f31369h != 3) {
            W.j(view, c.f14915j, new o() { // from class: Uc.b
                @Override // S1.o
                public final boolean d(View view2) {
                    SideSheetBehavior.this.w(i11);
                    return true;
                }
            });
        }
    }

    @Override // Oc.b
    public final void a(C3080a c3080a) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Oc.i iVar = this.f31379t;
        if (iVar == null) {
            return;
        }
        i iVar2 = this.f31362a;
        int i10 = (iVar2 == null || iVar2.Q() == 0) ? 5 : 3;
        if (iVar.f11270f == null) {
            Log.w("MaterialBackHelper", "Must call startBackProgress() before updateBackProgress()");
        }
        C3080a c3080a2 = iVar.f11270f;
        iVar.f11270f = c3080a;
        if (c3080a2 != null) {
            iVar.a(c3080a.f43061c, c3080a.f43062d == 0, i10);
        }
        WeakReference weakReference = this.f31375p;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        View view = (View) this.f31375p.get();
        WeakReference weakReference2 = this.f31376q;
        View view2 = weakReference2 != null ? (View) weakReference2.get() : null;
        if (view2 == null || (marginLayoutParams = (ViewGroup.MarginLayoutParams) view2.getLayoutParams()) == null) {
            return;
        }
        this.f31362a.s0(marginLayoutParams, (int) ((view.getScaleX() * this.f31373l) + this.f31374o));
        view2.requestLayout();
    }

    @Override // Oc.b
    public final void b() {
        Oc.i iVar = this.f31379t;
        if (iVar == null) {
            return;
        }
        View view = iVar.f11266b;
        if (iVar.f11270f == null) {
            Log.w("MaterialBackHelper", "Must call startBackProgress() and updateBackProgress() before cancelBackProgress()");
        }
        C3080a c3080a = iVar.f11270f;
        iVar.f11270f = null;
        if (c3080a == null) {
            return;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_Y, 1.0f));
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                animatorSet.playTogether(ObjectAnimator.ofFloat(viewGroup.getChildAt(i10), (Property<View, Float>) View.SCALE_Y, 1.0f));
            }
        }
        animatorSet.setDuration(iVar.f11269e);
        animatorSet.start();
    }

    @Override // Oc.b
    public final void c(C3080a c3080a) {
        Oc.i iVar = this.f31379t;
        if (iVar == null) {
            return;
        }
        iVar.f11270f = c3080a;
    }

    @Override // Oc.b
    public final void d() {
        int i10;
        final ViewGroup.MarginLayoutParams marginLayoutParams;
        Oc.i iVar = this.f31379t;
        if (iVar == null) {
            return;
        }
        C3080a c3080a = iVar.f11270f;
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = null;
        iVar.f11270f = null;
        int i11 = 5;
        if (c3080a == null || Build.VERSION.SDK_INT < 34) {
            w(5);
            return;
        }
        i iVar2 = this.f31362a;
        if (iVar2 != null && iVar2.Q() != 0) {
            i11 = 3;
        }
        Bc.a aVar = new Bc.a(3, this);
        WeakReference weakReference = this.f31376q;
        final View view = weakReference != null ? (View) weakReference.get() : null;
        if (view != null && (marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams()) != null) {
            final int B10 = this.f31362a.B(marginLayoutParams);
            animatorUpdateListener = new ValueAnimator.AnimatorUpdateListener() { // from class: Uc.c
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    SideSheetBehavior.this.f31362a.s0(marginLayoutParams, AbstractC5415a.c(valueAnimator.getAnimatedFraction(), B10, 0));
                    view.requestLayout();
                }
            };
        }
        View view2 = iVar.f11266b;
        boolean z5 = c3080a.f43062d == 0;
        WeakHashMap weakHashMap = W.f13115a;
        boolean z6 = (Gravity.getAbsoluteGravity(i11, view2.getLayoutDirection()) & 3) == 3;
        float scaleX = view2.getScaleX() * view2.getWidth();
        ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams;
            i10 = z6 ? marginLayoutParams2.leftMargin : marginLayoutParams2.rightMargin;
        } else {
            i10 = 0;
        }
        float f6 = scaleX + i10;
        Property property = View.TRANSLATION_X;
        if (z6) {
            f6 = -f6;
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) property, f6);
        if (animatorUpdateListener != null) {
            ofFloat.addUpdateListener(animatorUpdateListener);
        }
        ofFloat.setInterpolator(new C4338a(1));
        ofFloat.setDuration(AbstractC5415a.c(c3080a.f43061c, iVar.f11267c, iVar.f11268d));
        ofFloat.addListener(new h(iVar, z5, i11));
        ofFloat.addListener(aVar);
        ofFloat.start();
    }

    @Override // C1.b
    public final void g(e eVar) {
        this.f31375p = null;
        this.f31370i = null;
        this.f31379t = null;
    }

    @Override // C1.b
    public final void j() {
        this.f31375p = null;
        this.f31370i = null;
        this.f31379t = null;
    }

    @Override // C1.b
    public final boolean k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        d dVar;
        VelocityTracker velocityTracker;
        if ((!view.isShown() && W.d(view) == null) || !this.f31368g) {
            this.f31371j = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0 && (velocityTracker = this.f31378s) != null) {
            velocityTracker.recycle();
            this.f31378s = null;
        }
        if (this.f31378s == null) {
            this.f31378s = VelocityTracker.obtain();
        }
        this.f31378s.addMovement(motionEvent);
        if (actionMasked == 0) {
            this.u = (int) motionEvent.getX();
        } else if ((actionMasked == 1 || actionMasked == 3) && this.f31371j) {
            this.f31371j = false;
            return false;
        }
        return (this.f31371j || (dVar = this.f31370i) == null || !dVar.p(motionEvent)) ? false : true;
    }

    @Override // C1.b
    public final boolean l(CoordinatorLayout coordinatorLayout, View view, int i10) {
        View view2;
        View view3;
        int i11;
        View findViewById;
        WeakHashMap weakHashMap = W.f13115a;
        int i12 = 1;
        if (coordinatorLayout.getFitsSystemWindows() && !view.getFitsSystemWindows()) {
            view.setFitsSystemWindows(true);
        }
        WeakReference weakReference = this.f31375p;
        g gVar = this.f31363b;
        int i13 = 0;
        if (weakReference == null) {
            this.f31375p = new WeakReference(view);
            this.f31379t = new Oc.i(view);
            if (gVar != null) {
                view.setBackground(gVar);
                float f6 = this.f31367f;
                if (f6 == -1.0f) {
                    f6 = view.getElevation();
                }
                gVar.j(f6);
            } else {
                ColorStateList colorStateList = this.f31364c;
                if (colorStateList != null) {
                    view.setBackgroundTintList(colorStateList);
                }
            }
            int i14 = this.f31369h == 5 ? 4 : 0;
            if (view.getVisibility() != i14) {
                view.setVisibility(i14);
            }
            A();
            if (view.getImportantForAccessibility() == 0) {
                view.setImportantForAccessibility(1);
            }
            if (W.d(view) == null) {
                W.m(view, view.getResources().getString(R.string.side_sheet_accessibility_pane_title));
            }
        }
        int i15 = Gravity.getAbsoluteGravity(((e) view.getLayoutParams()).f2214c, i10) == 3 ? 1 : 0;
        i iVar = this.f31362a;
        if (iVar == null || iVar.Q() != i15) {
            e eVar = null;
            j jVar = this.f31365d;
            if (i15 == 0) {
                this.f31362a = new Uc.a(this, i12);
                if (jVar != null) {
                    WeakReference weakReference2 = this.f31375p;
                    if (weakReference2 != null && (view3 = (View) weakReference2.get()) != null && (view3.getLayoutParams() instanceof e)) {
                        eVar = (e) view3.getLayoutParams();
                    }
                    if (eVar == null || ((ViewGroup.MarginLayoutParams) eVar).rightMargin <= 0) {
                        Dl.c e10 = jVar.e();
                        e10.f3588f = new Tc.a(BitmapDescriptorFactory.HUE_RED);
                        e10.f3589g = new Tc.a(BitmapDescriptorFactory.HUE_RED);
                        j a2 = e10.a();
                        if (gVar != null) {
                            gVar.setShapeAppearanceModel(a2);
                        }
                    }
                }
            } else {
                if (i15 != 1) {
                    throw new IllegalArgumentException(C.j(i15, "Invalid sheet edge position value: ", ". Must be 0 or 1."));
                }
                this.f31362a = new Uc.a(this, i13);
                if (jVar != null) {
                    WeakReference weakReference3 = this.f31375p;
                    if (weakReference3 != null && (view2 = (View) weakReference3.get()) != null && (view2.getLayoutParams() instanceof e)) {
                        eVar = (e) view2.getLayoutParams();
                    }
                    if (eVar == null || ((ViewGroup.MarginLayoutParams) eVar).leftMargin <= 0) {
                        Dl.c e11 = jVar.e();
                        e11.f3587e = new Tc.a(BitmapDescriptorFactory.HUE_RED);
                        e11.f3590h = new Tc.a(BitmapDescriptorFactory.HUE_RED);
                        j a10 = e11.a();
                        if (gVar != null) {
                            gVar.setShapeAppearanceModel(a10);
                        }
                    }
                }
            }
        }
        if (this.f31370i == null) {
            this.f31370i = new d(coordinatorLayout.getContext(), coordinatorLayout, this.f31381w);
        }
        int M8 = this.f31362a.M(view);
        coordinatorLayout.k(view, i10);
        this.m = coordinatorLayout.getWidth();
        this.n = this.f31362a.N(coordinatorLayout);
        this.f31373l = view.getWidth();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        this.f31374o = marginLayoutParams != null ? this.f31362a.g(marginLayoutParams) : 0;
        int i16 = this.f31369h;
        if (i16 == 1 || i16 == 2) {
            i13 = M8 - this.f31362a.M(view);
        } else if (i16 != 3) {
            if (i16 != 5) {
                throw new IllegalStateException("Unexpected value: " + this.f31369h);
            }
            i13 = this.f31362a.H();
        }
        view.offsetLeftAndRight(i13);
        if (this.f31376q == null && (i11 = this.f31377r) != -1 && (findViewById = coordinatorLayout.findViewById(i11)) != null) {
            this.f31376q = new WeakReference(findViewById);
        }
        Iterator it = this.f31380v.iterator();
        while (it.hasNext()) {
            if (it.next() != null) {
                throw new ClassCastException();
            }
        }
        return true;
    }

    @Override // C1.b
    public final boolean m(CoordinatorLayout coordinatorLayout, View view, int i10, int i11, int i12) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i10, coordinatorLayout.getPaddingRight() + coordinatorLayout.getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i11, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i12, coordinatorLayout.getPaddingBottom() + coordinatorLayout.getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, marginLayoutParams.height));
        return true;
    }

    @Override // C1.b
    public final void r(View view, Parcelable parcelable) {
        int i10 = ((SavedState) parcelable).f31382c;
        if (i10 == 1 || i10 == 2) {
            i10 = 5;
        }
        this.f31369h = i10;
    }

    @Override // C1.b
    public final Parcelable s(View view) {
        AbsSavedState absSavedState = View.BaseSavedState.EMPTY_STATE;
        return new SavedState(this);
    }

    @Override // C1.b
    public final boolean v(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        if (!view.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.f31369h == 1 && actionMasked == 0) {
            return true;
        }
        if (y()) {
            this.f31370i.j(motionEvent);
        }
        if (actionMasked == 0 && (velocityTracker = this.f31378s) != null) {
            velocityTracker.recycle();
            this.f31378s = null;
        }
        if (this.f31378s == null) {
            this.f31378s = VelocityTracker.obtain();
        }
        this.f31378s.addMovement(motionEvent);
        if (y() && actionMasked == 2 && !this.f31371j && y()) {
            float abs = Math.abs(this.u - motionEvent.getX());
            d dVar = this.f31370i;
            if (abs > dVar.f19094b) {
                dVar.b(view, motionEvent.getPointerId(motionEvent.getActionIndex()));
            }
        }
        return !this.f31371j;
    }

    public final void w(int i10) {
        if (i10 != 1) {
            int i11 = 2;
            if (i10 != 2) {
                WeakReference weakReference = this.f31375p;
                if (weakReference == null || weakReference.get() == null) {
                    x(i10);
                    return;
                }
                View view = (View) this.f31375p.get();
                H1.j jVar = new H1.j(i10, i11, this);
                ViewParent parent = view.getParent();
                if (parent != null && parent.isLayoutRequested()) {
                    WeakHashMap weakHashMap = W.f13115a;
                    if (view.isAttachedToWindow()) {
                        view.post(jVar);
                        return;
                    }
                }
                jVar.run();
                return;
            }
        }
        throw new IllegalArgumentException(B.q(new StringBuilder("STATE_"), i10 == 1 ? "DRAGGING" : "SETTLING", " should not be set externally."));
    }

    public final void x(int i10) {
        View view;
        if (this.f31369h == i10) {
            return;
        }
        this.f31369h = i10;
        WeakReference weakReference = this.f31375p;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        int i11 = this.f31369h == 5 ? 4 : 0;
        if (view.getVisibility() != i11) {
            view.setVisibility(i11);
        }
        Iterator it = this.f31380v.iterator();
        if (it.hasNext()) {
            throw C.h(it);
        }
        A();
    }

    public final boolean y() {
        if (this.f31370i != null) {
            return this.f31368g || this.f31369h == 1;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002d, code lost:
    
        if (r1.o(r0, r3.getTop()) != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x004d, code lost:
    
        x(2);
        r2.f31366e.k(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0056, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004b, code lost:
    
        if (r3 != false) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void z(android.view.View r3, int r4, boolean r5) {
        /*
            r2 = this;
            r0 = 3
            if (r4 == r0) goto L19
            r0 = 5
            if (r4 != r0) goto Ld
            za.i r0 = r2.f31362a
            int r0 = r0.H()
            goto L1f
        Ld:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r5 = "Invalid state to get outer edge offset: "
            java.lang.String r4 = j0.f.f(r4, r5)
            r3.<init>(r4)
            throw r3
        L19:
            za.i r0 = r2.f31362a
            int r0 = r0.F()
        L1f:
            Z1.d r1 = r2.f31370i
            if (r1 == 0) goto L57
            if (r5 == 0) goto L30
            int r3 = r3.getTop()
            boolean r3 = r1.o(r0, r3)
            if (r3 == 0) goto L57
            goto L4d
        L30:
            int r5 = r3.getTop()
            r1.f19108r = r3
            r3 = -1
            r1.f19095c = r3
            r3 = 0
            boolean r3 = r1.h(r0, r5, r3, r3)
            if (r3 != 0) goto L4b
            int r5 = r1.f19093a
            if (r5 != 0) goto L4b
            android.view.View r5 = r1.f19108r
            if (r5 == 0) goto L4b
            r5 = 0
            r1.f19108r = r5
        L4b:
            if (r3 == 0) goto L57
        L4d:
            r3 = 2
            r2.x(r3)
            Dc.g r3 = r2.f31366e
            r3.k(r4)
            return
        L57:
            r2.x(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.sidesheet.SideSheetBehavior.z(android.view.View, int, boolean):void");
    }

    public static class SavedState extends androidx.customview.view.AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* renamed from: c, reason: collision with root package name */
        public final int f31382c;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f31382c = parcel.readInt();
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f31382c);
        }

        public SavedState(SideSheetBehavior sideSheetBehavior) {
            super(AbsSavedState.EMPTY_STATE);
            this.f31382c = sideSheetBehavior.f31369h;
        }
    }

    public SideSheetBehavior(Context context, AttributeSet attributeSet) {
        this.f31366e = new Dc.g(this);
        this.f31368g = true;
        this.f31369h = 5;
        this.f31372k = 0.1f;
        this.f31377r = -1;
        this.f31380v = new LinkedHashSet();
        this.f31381w = new Dc.d(this, 1);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC5339a.f58488A);
        if (obtainStyledAttributes.hasValue(3)) {
            this.f31364c = kotlin.jvm.internal.j.G(context, obtainStyledAttributes, 3);
        }
        if (obtainStyledAttributes.hasValue(6)) {
            this.f31365d = j.b(context, attributeSet, 0, R.style.Widget_Material3_SideSheet).a();
        }
        if (obtainStyledAttributes.hasValue(5)) {
            int resourceId = obtainStyledAttributes.getResourceId(5, -1);
            this.f31377r = resourceId;
            WeakReference weakReference = this.f31376q;
            if (weakReference != null) {
                weakReference.clear();
            }
            this.f31376q = null;
            WeakReference weakReference2 = this.f31375p;
            if (weakReference2 != null) {
                View view = (View) weakReference2.get();
                if (resourceId != -1) {
                    WeakHashMap weakHashMap = W.f13115a;
                    if (view.isLaidOut()) {
                        view.requestLayout();
                    }
                }
            }
        }
        j jVar = this.f31365d;
        if (jVar != null) {
            g gVar = new g(jVar);
            this.f31363b = gVar;
            gVar.i(context);
            ColorStateList colorStateList = this.f31364c;
            if (colorStateList != null) {
                this.f31363b.k(colorStateList);
            } else {
                TypedValue typedValue = new TypedValue();
                context.getTheme().resolveAttribute(android.R.attr.colorBackground, typedValue, true);
                this.f31363b.setTint(typedValue.data);
            }
        }
        this.f31367f = obtainStyledAttributes.getDimension(2, -1.0f);
        this.f31368g = obtainStyledAttributes.getBoolean(4, true);
        obtainStyledAttributes.recycle();
        ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }
}
