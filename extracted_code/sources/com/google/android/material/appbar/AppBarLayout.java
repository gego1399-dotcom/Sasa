package com.google.android.material.appbar;

import A.s0;
import Ac.f;
import Ac.h;
import Ac.i;
import C1.e;
import D4.AbstractC0257e;
import Nc.j;
import Ol.l;
import R1.H0;
import R1.InterfaceC0774s;
import R1.N;
import R1.W;
import Tc.g;
import android.animation.AnimatorInflater;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.animation.AnimationUtils;
import android.widget.AbsListView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.appbar.AppBarLayout;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import com.talabat.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import kc.d;
import x8.AbstractC5192a;
import y.U;
import yc.AbstractC5339a;
import zc.AbstractC5415a;

/* loaded from: classes3.dex */
public class AppBarLayout extends LinearLayout implements C1.a {

    /* renamed from: y, reason: collision with root package name */
    public static final /* synthetic */ int f31092y = 0;

    /* renamed from: a, reason: collision with root package name */
    public int f31093a;

    /* renamed from: b, reason: collision with root package name */
    public int f31094b;

    /* renamed from: c, reason: collision with root package name */
    public int f31095c;

    /* renamed from: d, reason: collision with root package name */
    public int f31096d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f31097e;

    /* renamed from: f, reason: collision with root package name */
    public int f31098f;

    /* renamed from: g, reason: collision with root package name */
    public H0 f31099g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f31100h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f31101i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f31102j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f31103k;

    /* renamed from: l, reason: collision with root package name */
    public int f31104l;
    public WeakReference m;
    public final boolean n;

    /* renamed from: o, reason: collision with root package name */
    public ValueAnimator f31105o;

    /* renamed from: p, reason: collision with root package name */
    public final ValueAnimator.AnimatorUpdateListener f31106p;

    /* renamed from: q, reason: collision with root package name */
    public final ArrayList f31107q;

    /* renamed from: r, reason: collision with root package name */
    public final long f31108r;

    /* renamed from: s, reason: collision with root package name */
    public final TimeInterpolator f31109s;

    /* renamed from: t, reason: collision with root package name */
    public int[] f31110t;
    public Drawable u;

    /* renamed from: v, reason: collision with root package name */
    public Integer f31111v;

    /* renamed from: w, reason: collision with root package name */
    public final float f31112w;

    /* renamed from: x, reason: collision with root package name */
    public Behavior f31113x;

    public static class Behavior extends BaseBehavior<AppBarLayout> {
        public Behavior() {
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    public static class ScrollingViewBehavior extends f {
        public ScrollingViewBehavior() {
        }

        public static AppBarLayout z(ArrayList arrayList) {
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                View view = (View) arrayList.get(i10);
                if (view instanceof AppBarLayout) {
                    return (AppBarLayout) view;
                }
            }
            return null;
        }

        @Override // C1.b
        public final boolean f(View view, View view2) {
            return view2 instanceof AppBarLayout;
        }

        @Override // C1.b
        public boolean h(CoordinatorLayout coordinatorLayout, View view, View view2) {
            C1.b bVar = ((e) view2.getLayoutParams()).f2212a;
            if (bVar instanceof BaseBehavior) {
                int bottom = (((view2.getBottom() - view.getTop()) + ((BaseBehavior) bVar).f31114j) + this.f741e) - y(view2);
                WeakHashMap weakHashMap = W.f13115a;
                view.offsetTopAndBottom(bottom);
            }
            if (!(view2 instanceof AppBarLayout)) {
                return false;
            }
            AppBarLayout appBarLayout = (AppBarLayout) view2;
            if (!appBarLayout.f31103k) {
                return false;
            }
            appBarLayout.e(appBarLayout.f(view));
            return false;
        }

        @Override // C1.b
        public final void i(CoordinatorLayout coordinatorLayout, View view) {
            if (view instanceof AppBarLayout) {
                W.l(coordinatorLayout, null);
            }
        }

        @Override // C1.b
        public final boolean q(CoordinatorLayout coordinatorLayout, View view, Rect rect, boolean z5) {
            AppBarLayout z6 = z(coordinatorLayout.d(view));
            if (z6 != null) {
                Rect rect2 = new Rect(rect);
                rect2.offset(view.getLeft(), view.getTop());
                int width = coordinatorLayout.getWidth();
                int height = coordinatorLayout.getHeight();
                Rect rect3 = this.f739c;
                rect3.set(0, 0, width, height);
                if (!rect3.contains(rect2)) {
                    z6.d(false, !z5, true);
                    return true;
                }
            }
            return false;
        }

        public ScrollingViewBehavior(Context context, AttributeSet attributeSet) {
            super(0);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC5339a.f58515y);
            this.f742f = obtainStyledAttributes.getDimensionPixelSize(0, 0);
            obtainStyledAttributes.recycle();
        }
    }

    /* JADX WARN: Finally extract failed */
    public AppBarLayout(Context context, AttributeSet attributeSet) {
        super(Yc.a.a(context, attributeSet, R.attr.appBarLayoutStyle, R.style.Widget_Design_AppBarLayout), attributeSet, R.attr.appBarLayoutStyle);
        Integer num;
        this.f31094b = -1;
        this.f31095c = -1;
        this.f31096d = -1;
        int i10 = 0;
        this.f31098f = 0;
        this.f31107q = new ArrayList();
        Context context2 = getContext();
        setOrientation(1);
        if (getOutlineProvider() == ViewOutlineProvider.BACKGROUND) {
            setOutlineProvider(ViewOutlineProvider.BOUNDS);
        }
        Context context3 = getContext();
        TypedArray f6 = j.f(context3, attributeSet, i.f750a, R.attr.appBarLayoutStyle, R.style.Widget_Design_AppBarLayout, new int[0]);
        try {
            if (f6.hasValue(0)) {
                setStateListAnimator(AnimatorInflater.loadStateListAnimator(context3, f6.getResourceId(0, 0)));
            }
            f6.recycle();
            TypedArray f10 = j.f(context2, attributeSet, AbstractC5339a.f58494a, R.attr.appBarLayoutStyle, R.style.Widget_Design_AppBarLayout, new int[0]);
            Drawable drawable = f10.getDrawable(0);
            WeakHashMap weakHashMap = W.f13115a;
            setBackground(drawable);
            final ColorStateList G5 = kotlin.jvm.internal.j.G(context2, f10, 6);
            this.n = G5 != null;
            final ColorStateList c2 = AbstractC0257e.c(getBackground());
            if (c2 != null) {
                final g gVar = new g();
                gVar.k(c2);
                if (G5 != null) {
                    Context context4 = getContext();
                    TypedValue I10 = d.I(context4, R.attr.colorSurface);
                    if (I10 != null) {
                        int i11 = I10.resourceId;
                        num = Integer.valueOf(i11 != 0 ? context4.getColor(i11) : I10.data);
                    } else {
                        num = null;
                    }
                    final Integer num2 = num;
                    this.f31106p = new ValueAnimator.AnimatorUpdateListener() { // from class: Ac.a
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            Integer num3;
                            AppBarLayout appBarLayout = AppBarLayout.this;
                            ArrayList arrayList = appBarLayout.f31107q;
                            int I11 = AbstractC5192a.I(((Float) valueAnimator.getAnimatedValue()).floatValue(), c2.getDefaultColor(), G5.getDefaultColor());
                            ColorStateList valueOf = ColorStateList.valueOf(I11);
                            Tc.g gVar2 = gVar;
                            gVar2.k(valueOf);
                            if (appBarLayout.u != null && (num3 = appBarLayout.f31111v) != null && num3.equals(num2)) {
                                appBarLayout.u.setTint(I11);
                            }
                            if (arrayList.isEmpty()) {
                                return;
                            }
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                if (it.next() != null) {
                                    throw new ClassCastException();
                                }
                                if (gVar2.f15743a.f15730c != null) {
                                    throw null;
                                }
                            }
                        }
                    };
                    setBackground(gVar);
                } else {
                    gVar.i(context2);
                    this.f31106p = new Ac.b(i10, this, gVar);
                    setBackground(gVar);
                }
            }
            this.f31108r = Ol.d.L(context2, R.attr.motionDurationMedium2, getResources().getInteger(R.integer.app_bar_elevation_anim_duration));
            this.f31109s = Ol.d.M(context2, R.attr.motionEasingStandardInterpolator, AbstractC5415a.f59143a);
            if (f10.hasValue(4)) {
                d(f10.getBoolean(4, false), false, false);
            }
            int i12 = 3;
            if (f10.hasValue(3)) {
                i.a(this, f10.getDimensionPixelSize(3, 0));
            }
            if (f10.hasValue(2)) {
                setKeyboardNavigationCluster(f10.getBoolean(2, false));
            }
            if (f10.hasValue(1)) {
                setTouchscreenBlocksFocus(f10.getBoolean(1, false));
            }
            this.f31112w = getResources().getDimension(R.dimen.design_appbar_elevation);
            this.f31103k = f10.getBoolean(5, false);
            this.f31104l = f10.getResourceId(7, -1);
            setStatusBarForeground(f10.getDrawable(8));
            f10.recycle();
            N.c(this, new s0(i12, this));
        } catch (Throwable th2) {
            f6.recycle();
            throw th2;
        }
    }

    public static Ac.c b(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof LinearLayout.LayoutParams) {
            Ac.c cVar = new Ac.c((LinearLayout.LayoutParams) layoutParams);
            cVar.f725a = 1;
            return cVar;
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            Ac.c cVar2 = new Ac.c((ViewGroup.MarginLayoutParams) layoutParams);
            cVar2.f725a = 1;
            return cVar2;
        }
        Ac.c cVar3 = new Ac.c(layoutParams);
        cVar3.f725a = 1;
        return cVar3;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Ac.c generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        Ac.c cVar = new Ac.c(context, attributeSet);
        cVar.f725a = 1;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC5339a.f58495b);
        cVar.f725a = obtainStyledAttributes.getInt(1, 0);
        cVar.f726b = obtainStyledAttributes.getInt(0, 0) != 1 ? null : new io.sentry.internal.debugmeta.b(1);
        if (obtainStyledAttributes.hasValue(2)) {
            cVar.f727c = AnimationUtils.loadInterpolator(context, obtainStyledAttributes.getResourceId(2, 0));
        }
        obtainStyledAttributes.recycle();
        return cVar;
    }

    public final void c() {
        Behavior behavior = this.f31113x;
        BaseBehavior.SavedState F5 = (behavior == null || this.f31094b == -1 || this.f31098f != 0) ? null : behavior.F(AbsSavedState.f21198b, this);
        this.f31094b = -1;
        this.f31095c = -1;
        this.f31096d = -1;
        if (F5 != null) {
            Behavior behavior2 = this.f31113x;
            if (behavior2.m != null) {
                return;
            }
            behavior2.m = F5;
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof Ac.c;
    }

    public final void d(boolean z5, boolean z6, boolean z10) {
        this.f31098f = (z5 ? 1 : 2) | (z6 ? 4 : 0) | (z10 ? 8 : 0);
        requestLayout();
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.u == null || getTopInset() <= 0) {
            return;
        }
        int save = canvas.save();
        canvas.translate(BitmapDescriptorFactory.HUE_RED, -this.f31093a);
        this.u.draw(canvas);
        canvas.restoreToCount(save);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.u;
        if (drawable != null && drawable.isStateful() && drawable.setState(drawableState)) {
            invalidateDrawable(drawable);
        }
    }

    public final boolean e(boolean z5) {
        if (this.f31100h || this.f31102j == z5) {
            return false;
        }
        this.f31102j = z5;
        refreshDrawableState();
        if (!(getBackground() instanceof g)) {
            return true;
        }
        boolean z6 = this.n;
        float f6 = BitmapDescriptorFactory.HUE_RED;
        if (z6) {
            float f10 = z5 ? 0.0f : 1.0f;
            if (z5) {
                f6 = 1.0f;
            }
            g(f10, f6);
            return true;
        }
        if (!this.f31103k) {
            return true;
        }
        float f11 = this.f31112w;
        float f12 = z5 ? 0.0f : f11;
        if (z5) {
            f6 = f11;
        }
        g(f12, f6);
        return true;
    }

    public final boolean f(View view) {
        int i10;
        if (this.m == null && (i10 = this.f31104l) != -1) {
            View findViewById = view != null ? view.findViewById(i10) : null;
            if (findViewById == null && (getParent() instanceof ViewGroup)) {
                findViewById = ((ViewGroup) getParent()).findViewById(this.f31104l);
            }
            if (findViewById != null) {
                this.m = new WeakReference(findViewById);
            }
        }
        WeakReference weakReference = this.m;
        View view2 = weakReference != null ? (View) weakReference.get() : null;
        if (view2 != null) {
            view = view2;
        }
        if (view != null) {
            return view.canScrollVertically(-1) || view.getScrollY() > 0;
        }
        return false;
    }

    public final void g(float f6, float f10) {
        ValueAnimator valueAnimator = this.f31105o;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f6, f10);
        this.f31105o = ofFloat;
        ofFloat.setDuration(this.f31108r);
        this.f31105o.setInterpolator(this.f31109s);
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = this.f31106p;
        if (animatorUpdateListener != null) {
            this.f31105o.addUpdateListener(animatorUpdateListener);
        }
        this.f31105o.start();
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        Ac.c cVar = new Ac.c(-1, -2);
        cVar.f725a = 1;
        return cVar;
    }

    @Override // C1.a
    public C1.b getBehavior() {
        Behavior behavior = new Behavior();
        this.f31113x = behavior;
        return behavior;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int getDownNestedPreScrollRange() {
        /*
            r9 = this;
            int r0 = r9.f31095c
            r1 = -1
            if (r0 == r1) goto L6
            return r0
        L6:
            int r0 = r9.getChildCount()
            int r0 = r0 + (-1)
            r1 = 0
            r2 = r1
        Le:
            if (r0 < 0) goto L69
            android.view.View r3 = r9.getChildAt(r0)
            int r4 = r3.getVisibility()
            r5 = 8
            if (r4 != r5) goto L1d
            goto L66
        L1d:
            android.view.ViewGroup$LayoutParams r4 = r3.getLayoutParams()
            Ac.c r4 = (Ac.c) r4
            int r5 = r3.getMeasuredHeight()
            int r6 = r4.f725a
            r7 = r6 & 5
            r8 = 5
            if (r7 != r8) goto L63
            int r7 = r4.topMargin
            int r4 = r4.bottomMargin
            int r7 = r7 + r4
            r4 = r6 & 8
            if (r4 == 0) goto L3f
            java.util.WeakHashMap r4 = R1.W.f13115a
            int r4 = r3.getMinimumHeight()
        L3d:
            int r4 = r4 + r7
            goto L4e
        L3f:
            r4 = r6 & 2
            if (r4 == 0) goto L4c
            java.util.WeakHashMap r4 = R1.W.f13115a
            int r4 = r3.getMinimumHeight()
            int r4 = r5 - r4
            goto L3d
        L4c:
            int r4 = r7 + r5
        L4e:
            if (r0 != 0) goto L61
            java.util.WeakHashMap r6 = R1.W.f13115a
            boolean r3 = r3.getFitsSystemWindows()
            if (r3 == 0) goto L61
            int r3 = r9.getTopInset()
            int r5 = r5 - r3
            int r4 = java.lang.Math.min(r4, r5)
        L61:
            int r2 = r2 + r4
            goto L66
        L63:
            if (r2 <= 0) goto L66
            goto L69
        L66:
            int r0 = r0 + (-1)
            goto Le
        L69:
            int r0 = java.lang.Math.max(r1, r2)
            r9.f31095c = r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.appbar.AppBarLayout.getDownNestedPreScrollRange():int");
    }

    public int getDownNestedScrollRange() {
        int i10 = this.f31096d;
        if (i10 != -1) {
            return i10;
        }
        int childCount = getChildCount();
        int i11 = 0;
        int i12 = 0;
        while (true) {
            if (i11 >= childCount) {
                break;
            }
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() != 8) {
                Ac.c cVar = (Ac.c) childAt.getLayoutParams();
                int measuredHeight = ((LinearLayout.LayoutParams) cVar).topMargin + ((LinearLayout.LayoutParams) cVar).bottomMargin + childAt.getMeasuredHeight();
                int i13 = cVar.f725a;
                if ((i13 & 1) == 0) {
                    break;
                }
                i12 += measuredHeight;
                if ((i13 & 2) != 0) {
                    WeakHashMap weakHashMap = W.f13115a;
                    i12 -= childAt.getMinimumHeight();
                    break;
                }
            }
            i11++;
        }
        int max = Math.max(0, i12);
        this.f31096d = max;
        return max;
    }

    public int getLiftOnScrollTargetViewId() {
        return this.f31104l;
    }

    public g getMaterialShapeBackground() {
        Drawable background = getBackground();
        if (background instanceof g) {
            return (g) background;
        }
        return null;
    }

    public final int getMinimumHeightForVisibleOverlappingContent() {
        int topInset = getTopInset();
        WeakHashMap weakHashMap = W.f13115a;
        int minimumHeight = getMinimumHeight();
        if (minimumHeight == 0) {
            int childCount = getChildCount();
            minimumHeight = childCount >= 1 ? getChildAt(childCount - 1).getMinimumHeight() : 0;
            if (minimumHeight == 0) {
                return getHeight() / 3;
            }
        }
        return (minimumHeight * 2) + topInset;
    }

    public int getPendingAction() {
        return this.f31098f;
    }

    public Drawable getStatusBarForeground() {
        return this.u;
    }

    @Deprecated
    public float getTargetElevation() {
        return BitmapDescriptorFactory.HUE_RED;
    }

    public final int getTopInset() {
        H0 h02 = this.f31099g;
        if (h02 != null) {
            return h02.d();
        }
        return 0;
    }

    public final int getTotalScrollRange() {
        int i10 = this.f31094b;
        if (i10 != -1) {
            return i10;
        }
        int childCount = getChildCount();
        int i11 = 0;
        int i12 = 0;
        while (true) {
            if (i11 >= childCount) {
                break;
            }
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() != 8) {
                Ac.c cVar = (Ac.c) childAt.getLayoutParams();
                int measuredHeight = childAt.getMeasuredHeight();
                int i13 = cVar.f725a;
                if ((i13 & 1) == 0) {
                    break;
                }
                int i14 = measuredHeight + ((LinearLayout.LayoutParams) cVar).topMargin + ((LinearLayout.LayoutParams) cVar).bottomMargin + i12;
                if (i11 == 0) {
                    WeakHashMap weakHashMap = W.f13115a;
                    if (childAt.getFitsSystemWindows()) {
                        i14 -= getTopInset();
                    }
                }
                i12 = i14;
                if ((i13 & 2) != 0) {
                    WeakHashMap weakHashMap2 = W.f13115a;
                    i12 -= childAt.getMinimumHeight();
                    break;
                }
            }
            i11++;
        }
        int max = Math.max(0, i12);
        this.f31094b = max;
        return max;
    }

    public int getUpNestedPreScrollRange() {
        return getTotalScrollRange();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable background = getBackground();
        if (background instanceof g) {
            Zl.b.H(this, (g) background);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final int[] onCreateDrawableState(int i10) {
        if (this.f31110t == null) {
            this.f31110t = new int[4];
        }
        int[] iArr = this.f31110t;
        int[] onCreateDrawableState = super.onCreateDrawableState(i10 + iArr.length);
        boolean z5 = this.f31101i;
        iArr[0] = z5 ? R.attr.state_liftable : -2130969755;
        iArr[1] = (z5 && this.f31102j) ? R.attr.state_lifted : -2130969756;
        iArr[2] = z5 ? R.attr.state_collapsible : -2130969751;
        iArr[3] = (z5 && this.f31102j) ? R.attr.state_collapsed : -2130969750;
        return View.mergeDrawableStates(onCreateDrawableState, iArr);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        WeakReference weakReference = this.m;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.m = null;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z5, int i10, int i11, int i12, int i13) {
        super.onLayout(z5, i10, i11, i12, i13);
        WeakHashMap weakHashMap = W.f13115a;
        boolean z6 = true;
        if (getFitsSystemWindows() && getChildCount() > 0) {
            View childAt = getChildAt(0);
            if (childAt.getVisibility() != 8 && !childAt.getFitsSystemWindows()) {
                int topInset = getTopInset();
                for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
                    getChildAt(childCount).offsetTopAndBottom(topInset);
                }
            }
        }
        c();
        this.f31097e = false;
        int childCount2 = getChildCount();
        int i14 = 0;
        while (true) {
            if (i14 >= childCount2) {
                break;
            }
            if (((Ac.c) getChildAt(i14).getLayoutParams()).f727c != null) {
                this.f31097e = true;
                break;
            }
            i14++;
        }
        Drawable drawable = this.u;
        if (drawable != null) {
            drawable.setBounds(0, 0, getWidth(), getTopInset());
        }
        if (this.f31100h) {
            return;
        }
        if (!this.f31103k) {
            int childCount3 = getChildCount();
            int i15 = 0;
            while (true) {
                if (i15 >= childCount3) {
                    z6 = false;
                    break;
                }
                int i16 = ((Ac.c) getChildAt(i15).getLayoutParams()).f725a;
                if ((i16 & 1) == 1 && (i16 & 10) != 0) {
                    break;
                } else {
                    i15++;
                }
            }
        }
        if (this.f31101i != z6) {
            this.f31101i = z6;
            refreshDrawableState();
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        int mode = View.MeasureSpec.getMode(i11);
        if (mode != 1073741824) {
            WeakHashMap weakHashMap = W.f13115a;
            if (getFitsSystemWindows() && getChildCount() > 0) {
                View childAt = getChildAt(0);
                if (childAt.getVisibility() != 8 && !childAt.getFitsSystemWindows()) {
                    int measuredHeight = getMeasuredHeight();
                    if (mode == Integer.MIN_VALUE) {
                        measuredHeight = l.p(getTopInset() + getMeasuredHeight(), 0, View.MeasureSpec.getSize(i11));
                    } else if (mode == 0) {
                        measuredHeight += getTopInset();
                    }
                    setMeasuredDimension(getMeasuredWidth(), measuredHeight);
                }
            }
        }
        c();
    }

    @Override // android.view.View
    public void setElevation(float f6) {
        super.setElevation(f6);
        Drawable background = getBackground();
        if (background instanceof g) {
            ((g) background).j(f6);
        }
    }

    public void setExpanded(boolean z5) {
        WeakHashMap weakHashMap = W.f13115a;
        d(z5, isLaidOut(), true);
    }

    public void setLiftOnScroll(boolean z5) {
        this.f31103k = z5;
    }

    public void setLiftOnScrollTargetView(View view) {
        this.f31104l = -1;
        if (view != null) {
            this.m = new WeakReference(view);
            return;
        }
        WeakReference weakReference = this.m;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.m = null;
    }

    public void setLiftOnScrollTargetViewId(int i10) {
        this.f31104l = i10;
        WeakReference weakReference = this.m;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.m = null;
    }

    public void setLiftableOverrideEnabled(boolean z5) {
        this.f31100h = z5;
    }

    @Override // android.widget.LinearLayout
    public void setOrientation(int i10) {
        if (i10 != 1) {
            throw new IllegalArgumentException("AppBarLayout is always vertical and does not support horizontal orientation");
        }
        super.setOrientation(i10);
    }

    public void setStatusBarForeground(Drawable drawable) {
        Drawable drawable2 = this.u;
        if (drawable2 != drawable) {
            Integer num = null;
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable mutate = drawable != null ? drawable.mutate() : null;
            this.u = mutate;
            if (mutate instanceof g) {
                num = Integer.valueOf(((g) mutate).u);
            } else {
                ColorStateList c2 = AbstractC0257e.c(mutate);
                if (c2 != null) {
                    num = Integer.valueOf(c2.getDefaultColor());
                }
            }
            this.f31111v = num;
            Drawable drawable3 = this.u;
            boolean z5 = false;
            if (drawable3 != null) {
                if (drawable3.isStateful()) {
                    this.u.setState(getDrawableState());
                }
                Drawable drawable4 = this.u;
                WeakHashMap weakHashMap = W.f13115a;
                drawable4.setLayoutDirection(getLayoutDirection());
                this.u.setVisible(getVisibility() == 0, false);
                this.u.setCallback(this);
            }
            if (this.u != null && getTopInset() > 0) {
                z5 = true;
            }
            setWillNotDraw(!z5);
            WeakHashMap weakHashMap2 = W.f13115a;
            postInvalidateOnAnimation();
        }
    }

    public void setStatusBarForegroundColor(int i10) {
        setStatusBarForeground(new ColorDrawable(i10));
    }

    public void setStatusBarForegroundResource(int i10) {
        setStatusBarForeground(Hf.c.D(getContext(), i10));
    }

    @Deprecated
    public void setTargetElevation(float f6) {
        i.a(this, f6);
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
        boolean z5 = i10 == 0;
        Drawable drawable = this.u;
        if (drawable != null) {
            drawable.setVisible(z5, false);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.u;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return b(layoutParams);
    }

    public static class BaseBehavior<T extends AppBarLayout> extends Ac.e {

        /* renamed from: j, reason: collision with root package name */
        public int f31114j;

        /* renamed from: k, reason: collision with root package name */
        public int f31115k;

        /* renamed from: l, reason: collision with root package name */
        public ValueAnimator f31116l;
        public SavedState m;
        public WeakReference n;

        public static class SavedState extends AbsSavedState {
            public static final Parcelable.Creator<SavedState> CREATOR = new c();

            /* renamed from: c, reason: collision with root package name */
            public boolean f31117c;

            /* renamed from: d, reason: collision with root package name */
            public boolean f31118d;

            /* renamed from: e, reason: collision with root package name */
            public int f31119e;

            /* renamed from: f, reason: collision with root package name */
            public float f31120f;

            /* renamed from: g, reason: collision with root package name */
            public boolean f31121g;

            public SavedState(Parcel parcel, ClassLoader classLoader) {
                super(parcel, classLoader);
                this.f31117c = parcel.readByte() != 0;
                this.f31118d = parcel.readByte() != 0;
                this.f31119e = parcel.readInt();
                this.f31120f = parcel.readFloat();
                this.f31121g = parcel.readByte() != 0;
            }

            @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
            public final void writeToParcel(Parcel parcel, int i10) {
                super.writeToParcel(parcel, i10);
                parcel.writeByte(this.f31117c ? (byte) 1 : (byte) 0);
                parcel.writeByte(this.f31118d ? (byte) 1 : (byte) 0);
                parcel.writeInt(this.f31119e);
                parcel.writeFloat(this.f31120f);
                parcel.writeByte(this.f31121g ? (byte) 1 : (byte) 0);
            }
        }

        public BaseBehavior() {
            this.f735f = -1;
            this.f737h = -1;
        }

        public static View B(BaseBehavior baseBehavior, CoordinatorLayout coordinatorLayout) {
            int childCount = coordinatorLayout.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = coordinatorLayout.getChildAt(i10);
                if (((e) childAt.getLayoutParams()).f2212a instanceof ScrollingViewBehavior) {
                    return childAt;
                }
            }
            return null;
        }

        public static View D(CoordinatorLayout coordinatorLayout) {
            int childCount = coordinatorLayout.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = coordinatorLayout.getChildAt(i10);
                if ((childAt instanceof InterfaceC0774s) || (childAt instanceof AbsListView) || (childAt instanceof ScrollView)) {
                    return childAt;
                }
            }
            return null;
        }

        public static void H(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i10, int i11, boolean z5) {
            View view;
            boolean z6;
            int abs = Math.abs(i10);
            int childCount = appBarLayout.getChildCount();
            int i12 = 0;
            while (true) {
                if (i12 >= childCount) {
                    view = null;
                    break;
                }
                view = appBarLayout.getChildAt(i12);
                if (abs >= view.getTop() && abs <= view.getBottom()) {
                    break;
                } else {
                    i12++;
                }
            }
            if (view != null) {
                int i13 = ((Ac.c) view.getLayoutParams()).f725a;
                if ((i13 & 1) != 0) {
                    WeakHashMap weakHashMap = W.f13115a;
                    int minimumHeight = view.getMinimumHeight();
                    z6 = true;
                    if (i11 > 0) {
                    }
                }
            }
            z6 = false;
            if (appBarLayout.f31103k) {
                z6 = appBarLayout.f(D(coordinatorLayout));
            }
            boolean e10 = appBarLayout.e(z6);
            if (!z5) {
                if (e10) {
                    List list = (List) ((U) coordinatorLayout.f21134b.f1077b).get(appBarLayout);
                    ArrayList arrayList = coordinatorLayout.f21136d;
                    arrayList.clear();
                    if (list != null) {
                        arrayList.addAll(list);
                    }
                    int size = arrayList.size();
                    for (int i14 = 0; i14 < size; i14++) {
                        C1.b bVar = ((e) ((View) arrayList.get(i14)).getLayoutParams()).f2212a;
                        if (bVar instanceof ScrollingViewBehavior) {
                            if (((ScrollingViewBehavior) bVar).f742f == 0) {
                                return;
                            }
                        }
                    }
                    return;
                }
                return;
            }
            if (appBarLayout.getBackground() != null) {
                appBarLayout.getBackground().jumpToCurrentState();
            }
            if (appBarLayout.getForeground() != null) {
                appBarLayout.getForeground().jumpToCurrentState();
            }
            if (appBarLayout.getStateListAnimator() != null) {
                appBarLayout.getStateListAnimator().jumpToCurrentState();
            }
        }

        public final void C(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i10) {
            int abs = Math.abs(y() - i10);
            float abs2 = Math.abs(BitmapDescriptorFactory.HUE_RED);
            int round = abs2 > BitmapDescriptorFactory.HUE_RED ? Math.round((abs / abs2) * 1000.0f) * 3 : (int) (((abs / appBarLayout.getHeight()) + 1.0f) * 150.0f);
            int y6 = y();
            if (y6 == i10) {
                ValueAnimator valueAnimator = this.f31116l;
                if (valueAnimator == null || !valueAnimator.isRunning()) {
                    return;
                }
                this.f31116l.cancel();
                return;
            }
            ValueAnimator valueAnimator2 = this.f31116l;
            if (valueAnimator2 == null) {
                ValueAnimator valueAnimator3 = new ValueAnimator();
                this.f31116l = valueAnimator3;
                valueAnimator3.setInterpolator(AbstractC5415a.f59147e);
                this.f31116l.addUpdateListener(new a(coordinatorLayout, this, appBarLayout));
            } else {
                valueAnimator2.cancel();
            }
            this.f31116l.setDuration(Math.min(round, 600));
            this.f31116l.setIntValues(y6, i10);
            this.f31116l.start();
        }

        /* JADX WARN: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:9:0x0030  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void E(androidx.coordinatorlayout.widget.CoordinatorLayout r9, com.google.android.material.appbar.AppBarLayout r10, android.view.View r11, int r12, int[] r13) {
            /*
                r8 = this;
                if (r12 == 0) goto L2b
                if (r12 >= 0) goto L11
                int r0 = r10.getTotalScrollRange()
                int r0 = -r0
                int r1 = r10.getDownNestedPreScrollRange()
                int r1 = r1 + r0
            Le:
                r6 = r0
                r7 = r1
                goto L18
            L11:
                int r0 = r10.getUpNestedPreScrollRange()
                int r0 = -r0
                r1 = 0
                goto Le
            L18:
                if (r6 == r7) goto L2b
                int r0 = r8.y()
                int r5 = r0 - r12
                r2 = r8
                r3 = r9
                r4 = r10
                int r9 = r2.z(r3, r4, r5, r6, r7)
                r10 = 1
                r13[r10] = r9
                goto L2c
            L2b:
                r4 = r10
            L2c:
                boolean r9 = r4.f31103k
                if (r9 == 0) goto L37
                boolean r9 = r4.f(r11)
                r4.e(r9)
            L37:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.appbar.AppBarLayout.BaseBehavior.E(androidx.coordinatorlayout.widget.CoordinatorLayout, com.google.android.material.appbar.AppBarLayout, android.view.View, int, int[]):void");
        }

        public final SavedState F(Parcelable parcelable, AppBarLayout appBarLayout) {
            int w6 = w();
            int childCount = appBarLayout.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = appBarLayout.getChildAt(i10);
                int bottom = childAt.getBottom() + w6;
                if (childAt.getTop() + w6 <= 0 && bottom >= 0) {
                    if (parcelable == null) {
                        parcelable = AbsSavedState.f21198b;
                    }
                    SavedState savedState = new SavedState(parcelable);
                    boolean z5 = w6 == 0;
                    savedState.f31118d = z5;
                    savedState.f31117c = !z5 && (-w6) >= appBarLayout.getTotalScrollRange();
                    savedState.f31119e = i10;
                    WeakHashMap weakHashMap = W.f13115a;
                    savedState.f31121g = bottom == appBarLayout.getTopInset() + childAt.getMinimumHeight();
                    savedState.f31120f = bottom / childAt.getHeight();
                    return savedState;
                }
            }
            return null;
        }

        public final void G(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
            int paddingTop = appBarLayout.getPaddingTop() + appBarLayout.getTopInset();
            int y6 = y() - paddingTop;
            int childCount = appBarLayout.getChildCount();
            int i10 = 0;
            while (true) {
                if (i10 >= childCount) {
                    i10 = -1;
                    break;
                }
                View childAt = appBarLayout.getChildAt(i10);
                int top = childAt.getTop();
                int bottom = childAt.getBottom();
                Ac.c cVar = (Ac.c) childAt.getLayoutParams();
                if ((cVar.f725a & 32) == 32) {
                    top -= ((LinearLayout.LayoutParams) cVar).topMargin;
                    bottom += ((LinearLayout.LayoutParams) cVar).bottomMargin;
                }
                int i11 = -y6;
                if (top <= i11 && bottom >= i11) {
                    break;
                } else {
                    i10++;
                }
            }
            if (i10 >= 0) {
                View childAt2 = appBarLayout.getChildAt(i10);
                Ac.c cVar2 = (Ac.c) childAt2.getLayoutParams();
                int i12 = cVar2.f725a;
                if ((i12 & 17) == 17) {
                    int i13 = -childAt2.getTop();
                    int i14 = -childAt2.getBottom();
                    if (i10 == 0) {
                        WeakHashMap weakHashMap = W.f13115a;
                        if (appBarLayout.getFitsSystemWindows() && childAt2.getFitsSystemWindows()) {
                            i13 -= appBarLayout.getTopInset();
                        }
                    }
                    if ((i12 & 2) == 2) {
                        WeakHashMap weakHashMap2 = W.f13115a;
                        i14 += childAt2.getMinimumHeight();
                    } else if ((i12 & 5) == 5) {
                        WeakHashMap weakHashMap3 = W.f13115a;
                        int minimumHeight = childAt2.getMinimumHeight() + i14;
                        if (y6 < minimumHeight) {
                            i13 = minimumHeight;
                        } else {
                            i14 = minimumHeight;
                        }
                    }
                    if ((i12 & 32) == 32) {
                        i13 += ((LinearLayout.LayoutParams) cVar2).topMargin;
                        i14 -= ((LinearLayout.LayoutParams) cVar2).bottomMargin;
                    }
                    if (y6 < (i14 + i13) / 2) {
                        i13 = i14;
                    }
                    C(coordinatorLayout, appBarLayout, l.p(i13 + paddingTop, -appBarLayout.getTotalScrollRange(), 0));
                }
            }
        }

        @Override // Ac.g, C1.b
        public final boolean l(CoordinatorLayout coordinatorLayout, View view, int i10) {
            int round;
            AppBarLayout appBarLayout = (AppBarLayout) view;
            super.l(coordinatorLayout, appBarLayout, i10);
            int pendingAction = appBarLayout.getPendingAction();
            SavedState savedState = this.m;
            if (savedState == null || (pendingAction & 8) != 0) {
                if (pendingAction != 0) {
                    boolean z5 = (pendingAction & 4) != 0;
                    if ((pendingAction & 2) != 0) {
                        int i11 = -appBarLayout.getUpNestedPreScrollRange();
                        if (z5) {
                            C(coordinatorLayout, appBarLayout, i11);
                        } else {
                            A(coordinatorLayout, appBarLayout, i11);
                        }
                    } else if ((pendingAction & 1) != 0) {
                        if (z5) {
                            C(coordinatorLayout, appBarLayout, 0);
                        } else {
                            A(coordinatorLayout, appBarLayout, 0);
                        }
                    }
                }
            } else if (savedState.f31117c) {
                A(coordinatorLayout, appBarLayout, -appBarLayout.getTotalScrollRange());
            } else if (savedState.f31118d) {
                A(coordinatorLayout, appBarLayout, 0);
            } else {
                View childAt = appBarLayout.getChildAt(savedState.f31119e);
                int i12 = -childAt.getBottom();
                if (this.m.f31121g) {
                    WeakHashMap weakHashMap = W.f13115a;
                    round = appBarLayout.getTopInset() + childAt.getMinimumHeight() + i12;
                } else {
                    round = Math.round(childAt.getHeight() * this.m.f31120f) + i12;
                }
                A(coordinatorLayout, appBarLayout, round);
            }
            appBarLayout.f31098f = 0;
            this.m = null;
            int p10 = l.p(w(), -appBarLayout.getTotalScrollRange(), 0);
            h hVar = this.f743a;
            if (hVar == null) {
                this.f744b = p10;
            } else if (hVar.f748d != p10) {
                hVar.f748d = p10;
                hVar.e();
            }
            H(coordinatorLayout, appBarLayout, w(), 0, true);
            appBarLayout.f31093a = w();
            if (!appBarLayout.willNotDraw()) {
                WeakHashMap weakHashMap2 = W.f13115a;
                appBarLayout.postInvalidateOnAnimation();
            }
            if (W.c(coordinatorLayout) != null) {
                return true;
            }
            W.l(coordinatorLayout, new b(coordinatorLayout, this, appBarLayout));
            return true;
        }

        @Override // C1.b
        public final boolean m(CoordinatorLayout coordinatorLayout, View view, int i10, int i11, int i12) {
            AppBarLayout appBarLayout = (AppBarLayout) view;
            if (((ViewGroup.MarginLayoutParams) ((e) appBarLayout.getLayoutParams())).height != -2) {
                return false;
            }
            coordinatorLayout.l(appBarLayout, i10, i11, View.MeasureSpec.makeMeasureSpec(0, 0));
            return true;
        }

        @Override // C1.b
        public final /* bridge */ /* synthetic */ void o(CoordinatorLayout coordinatorLayout, View view, View view2, int i10, int i11, int[] iArr, int i12) {
            E(coordinatorLayout, (AppBarLayout) view, view2, i11, iArr);
        }

        @Override // C1.b
        public final void p(CoordinatorLayout coordinatorLayout, View view, int i10, int i11, int i12, int[] iArr) {
            CoordinatorLayout coordinatorLayout2;
            AppBarLayout appBarLayout = (AppBarLayout) view;
            if (i12 < 0) {
                coordinatorLayout2 = coordinatorLayout;
                iArr[1] = z(coordinatorLayout2, appBarLayout, y() - i12, -appBarLayout.getDownNestedScrollRange(), 0);
            } else {
                coordinatorLayout2 = coordinatorLayout;
            }
            if (i12 == 0 && W.c(coordinatorLayout2) == null) {
                W.l(coordinatorLayout2, new b(coordinatorLayout2, this, appBarLayout));
            }
        }

        @Override // C1.b
        public final void r(View view, Parcelable parcelable) {
            if (parcelable instanceof SavedState) {
                this.m = (SavedState) parcelable;
            } else {
                this.m = null;
            }
        }

        @Override // C1.b
        public final Parcelable s(View view) {
            android.view.AbsSavedState absSavedState = View.BaseSavedState.EMPTY_STATE;
            SavedState F5 = F(absSavedState, (AppBarLayout) view);
            return F5 == null ? absSavedState : F5;
        }

        @Override // C1.b
        public final boolean t(CoordinatorLayout coordinatorLayout, View view, View view2, int i10, int i11) {
            ValueAnimator valueAnimator;
            AppBarLayout appBarLayout = (AppBarLayout) view;
            boolean z5 = (i10 & 2) != 0 && (appBarLayout.f31103k || (appBarLayout.getTotalScrollRange() != 0 && coordinatorLayout.getHeight() - view2.getHeight() <= appBarLayout.getHeight()));
            if (z5 && (valueAnimator = this.f31116l) != null) {
                valueAnimator.cancel();
            }
            this.n = null;
            this.f31115k = i11;
            return z5;
        }

        @Override // C1.b
        public final void u(CoordinatorLayout coordinatorLayout, View view, View view2, int i10) {
            AppBarLayout appBarLayout = (AppBarLayout) view;
            if (this.f31115k == 0 || i10 == 1) {
                G(coordinatorLayout, appBarLayout);
                if (appBarLayout.f31103k) {
                    appBarLayout.e(appBarLayout.f(view2));
                }
            }
            this.n = new WeakReference(view2);
        }

        @Override // Ac.e
        public final int y() {
            return w() + this.f31114j;
        }

        /* JADX WARN: Removed duplicated region for block: B:35:0x00af  */
        /* JADX WARN: Removed duplicated region for block: B:72:0x0174  */
        /* JADX WARN: Removed duplicated region for block: B:81:0x0196  */
        /* JADX WARN: Removed duplicated region for block: B:83:0x019d  */
        @Override // Ac.e
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final int z(androidx.coordinatorlayout.widget.CoordinatorLayout r19, android.view.View r20, int r21, int r22, int r23) {
            /*
                Method dump skipped, instructions count: 437
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.appbar.AppBarLayout.BaseBehavior.z(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, int, int, int):int");
        }

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            super(0);
            this.f735f = -1;
            this.f737h = -1;
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final LinearLayout.LayoutParams generateDefaultLayoutParams() {
        Ac.c cVar = new Ac.c(-1, -2);
        cVar.f725a = 1;
        return cVar;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ LinearLayout.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return b(layoutParams);
    }
}
