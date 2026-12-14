package androidx.appcompat.widget;

import R1.C0778w;
import R1.InterfaceC0776u;
import R1.InterfaceC0777v;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.OverScroller;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.talabat.R;
import java.util.WeakHashMap;
import l.C4093L;
import p.C4552j;

/* loaded from: classes3.dex */
public class ActionBarOverlayLayout extends ViewGroup implements InterfaceC1239l0, InterfaceC0776u, InterfaceC0777v {

    /* renamed from: C, reason: collision with root package name */
    public static final int[] f20281C = {R.attr.actionBarSize, android.R.attr.windowContentOverlay};

    /* renamed from: D, reason: collision with root package name */
    public static final R1.H0 f20282D;

    /* renamed from: E, reason: collision with root package name */
    public static final Rect f20283E;

    /* renamed from: A, reason: collision with root package name */
    public final C0778w f20284A;

    /* renamed from: B, reason: collision with root package name */
    public final C1228g f20285B;

    /* renamed from: a, reason: collision with root package name */
    public int f20286a;

    /* renamed from: b, reason: collision with root package name */
    public int f20287b;

    /* renamed from: c, reason: collision with root package name */
    public ContentFrameLayout f20288c;

    /* renamed from: d, reason: collision with root package name */
    public ActionBarContainer f20289d;

    /* renamed from: e, reason: collision with root package name */
    public InterfaceC1241m0 f20290e;

    /* renamed from: f, reason: collision with root package name */
    public Drawable f20291f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f20292g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f20293h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f20294i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f20295j;

    /* renamed from: k, reason: collision with root package name */
    public int f20296k;

    /* renamed from: l, reason: collision with root package name */
    public int f20297l;
    public final Rect m;
    public final Rect n;

    /* renamed from: o, reason: collision with root package name */
    public final Rect f20298o;

    /* renamed from: p, reason: collision with root package name */
    public final Rect f20299p;

    /* renamed from: q, reason: collision with root package name */
    public R1.H0 f20300q;

    /* renamed from: r, reason: collision with root package name */
    public R1.H0 f20301r;

    /* renamed from: s, reason: collision with root package name */
    public R1.H0 f20302s;

    /* renamed from: t, reason: collision with root package name */
    public R1.H0 f20303t;
    public InterfaceC1224e u;

    /* renamed from: v, reason: collision with root package name */
    public OverScroller f20304v;

    /* renamed from: w, reason: collision with root package name */
    public ViewPropertyAnimator f20305w;

    /* renamed from: x, reason: collision with root package name */
    public final Bc.a f20306x;

    /* renamed from: y, reason: collision with root package name */
    public final RunnableC1222d f20307y;

    /* renamed from: z, reason: collision with root package name */
    public final RunnableC1222d f20308z;

    static {
        int i10 = Build.VERSION.SDK_INT;
        R1.v0 u0Var = i10 >= 36 ? new R1.u0() : i10 >= 35 ? new R1.t0() : i10 >= 34 ? new R1.s0() : i10 >= 31 ? new R1.r0() : i10 >= 30 ? new R1.q0() : i10 >= 29 ? new R1.p0() : new R1.n0();
        u0Var.h(I1.b.c(0, 1, 0, 1));
        f20282D = u0Var.b();
        f20283E = new Rect();
    }

    public ActionBarOverlayLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f20287b = 0;
        this.m = new Rect();
        this.n = new Rect();
        this.f20298o = new Rect();
        this.f20299p = new Rect();
        new Rect();
        new Rect();
        new Rect();
        new Rect();
        R1.H0 h02 = R1.H0.f13097b;
        this.f20300q = h02;
        this.f20301r = h02;
        this.f20302s = h02;
        this.f20303t = h02;
        this.f20306x = new Bc.a(5, this);
        this.f20307y = new RunnableC1222d(this, 0);
        this.f20308z = new RunnableC1222d(this, 1);
        c(context);
        this.f20284A = new C0778w();
        C1228g c1228g = new C1228g(context);
        c1228g.setWillNotDraw(true);
        this.f20285B = c1228g;
        addView(c1228g);
    }

    public static boolean a(View view, Rect rect, boolean z5) {
        boolean z6;
        C1226f c1226f = (C1226f) view.getLayoutParams();
        int i10 = ((ViewGroup.MarginLayoutParams) c1226f).leftMargin;
        int i11 = rect.left;
        if (i10 != i11) {
            ((ViewGroup.MarginLayoutParams) c1226f).leftMargin = i11;
            z6 = true;
        } else {
            z6 = false;
        }
        int i12 = ((ViewGroup.MarginLayoutParams) c1226f).topMargin;
        int i13 = rect.top;
        if (i12 != i13) {
            ((ViewGroup.MarginLayoutParams) c1226f).topMargin = i13;
            z6 = true;
        }
        int i14 = ((ViewGroup.MarginLayoutParams) c1226f).rightMargin;
        int i15 = rect.right;
        if (i14 != i15) {
            ((ViewGroup.MarginLayoutParams) c1226f).rightMargin = i15;
            z6 = true;
        }
        if (z5) {
            int i16 = ((ViewGroup.MarginLayoutParams) c1226f).bottomMargin;
            int i17 = rect.bottom;
            if (i16 != i17) {
                ((ViewGroup.MarginLayoutParams) c1226f).bottomMargin = i17;
                return true;
            }
        }
        return z6;
    }

    public final void b() {
        removeCallbacks(this.f20307y);
        removeCallbacks(this.f20308z);
        ViewPropertyAnimator viewPropertyAnimator = this.f20305w;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    public final void c(Context context) {
        TypedArray obtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(f20281C);
        this.f20286a = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = obtainStyledAttributes.getDrawable(1);
        this.f20291f = drawable;
        setWillNotDraw(drawable == null);
        obtainStyledAttributes.recycle();
        this.f20304v = new OverScroller(context);
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C1226f;
    }

    public final void d(int i10) {
        e();
        if (i10 == 2) {
            this.f20290e.getClass();
        } else if (i10 == 5) {
            this.f20290e.getClass();
        } else {
            if (i10 != 109) {
                return;
            }
            setOverlayMode(true);
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int i10;
        super.draw(canvas);
        if (this.f20291f != null) {
            if (this.f20289d.getVisibility() == 0) {
                i10 = (int) (this.f20289d.getTranslationY() + this.f20289d.getBottom() + 0.5f);
            } else {
                i10 = 0;
            }
            this.f20291f.setBounds(0, i10, getWidth(), this.f20291f.getIntrinsicHeight() + i10);
            this.f20291f.draw(canvas);
        }
    }

    public final void e() {
        InterfaceC1241m0 wrapper;
        if (this.f20288c == null) {
            this.f20288c = (ContentFrameLayout) findViewById(R.id.action_bar_activity_content);
            this.f20289d = (ActionBarContainer) findViewById(R.id.action_bar_container);
            KeyEvent.Callback findViewById = findViewById(R.id.action_bar);
            if (findViewById instanceof InterfaceC1241m0) {
                wrapper = (InterfaceC1241m0) findViewById;
            } else {
                if (!(findViewById instanceof Toolbar)) {
                    throw new IllegalStateException("Can't make a decor toolbar out of ".concat(findViewById.getClass().getSimpleName()));
                }
                wrapper = ((Toolbar) findViewById).getWrapper();
            }
            this.f20290e = wrapper;
        }
    }

    public final void f(Menu menu, q.v vVar) {
        e();
        k1 k1Var = (k1) this.f20290e;
        Toolbar toolbar = k1Var.f20532a;
        if (k1Var.m == null) {
            k1Var.m = new C1240m(toolbar.getContext());
        }
        C1240m c1240m = k1Var.m;
        c1240m.f20550e = vVar;
        toolbar.setMenu((q.k) menu, c1240m);
    }

    @Override // android.view.View
    public final boolean fitSystemWindows(Rect rect) {
        return super.fitSystemWindows(rect);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C1226f(-1, -1);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C1226f(getContext(), attributeSet);
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.f20289d;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        C0778w c0778w = this.f20284A;
        return c0778w.f13212b | c0778w.f13211a;
    }

    public CharSequence getTitle() {
        e();
        return ((k1) this.f20290e).f20532a.getTitle();
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        e();
        R1.H0 g8 = R1.H0.g(this, windowInsets);
        boolean a2 = a(this.f20289d, new Rect(g8.b(), g8.d(), g8.c(), g8.a()), false);
        WeakHashMap weakHashMap = R1.W.f13115a;
        Rect rect = this.m;
        R1.N.b(this, g8, rect);
        int i10 = rect.left;
        int i11 = rect.top;
        int i12 = rect.right;
        int i13 = rect.bottom;
        R1.E0 e02 = g8.f13098a;
        R1.H0 r5 = e02.r(i10, i11, i12, i13);
        this.f20300q = r5;
        boolean z5 = true;
        if (!this.f20301r.equals(r5)) {
            this.f20301r = this.f20300q;
            a2 = true;
        }
        Rect rect2 = this.n;
        if (rect2.equals(rect)) {
            z5 = a2;
        } else {
            rect2.set(rect);
        }
        if (z5) {
            requestLayout();
        }
        return e02.a().f13098a.c().f13098a.b().f();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        c(getContext());
        WeakHashMap weakHashMap = R1.W.f13115a;
        requestApplyInsets();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z5, int i10, int i11, int i12, int i13) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getChildAt(i14);
            if (childAt.getVisibility() != 8) {
                C1226f c1226f = (C1226f) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i15 = ((ViewGroup.MarginLayoutParams) c1226f).leftMargin + paddingLeft;
                int i16 = ((ViewGroup.MarginLayoutParams) c1226f).topMargin + paddingTop;
                childAt.layout(i15, i16, measuredWidth + i15, measuredHeight + i16);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0125  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMeasure(int r13, int r14) {
        /*
            Method dump skipped, instructions count: 412
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActionBarOverlayLayout.onMeasure(int, int):void");
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f6, float f10, boolean z5) {
        if (!this.f20294i || !z5) {
            return false;
        }
        this.f20304v.fling(0, 0, 0, (int) f10, 0, 0, LinearLayoutManager.INVALID_OFFSET, Integer.MAX_VALUE);
        if (this.f20304v.getFinalY() > this.f20289d.getHeight()) {
            b();
            this.f20308z.run();
        } else {
            b();
            this.f20307y.run();
        }
        this.f20295j = true;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f6, float f10) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i10, int i11, int[] iArr) {
    }

    @Override // R1.InterfaceC0777v
    public final void onNestedScroll(View view, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
        onNestedScroll(view, i10, i11, i12, i13, i14);
    }

    @Override // R1.InterfaceC0776u
    public final void onNestedScrollAccepted(View view, View view2, int i10, int i11) {
        if (i11 == 0) {
            onNestedScrollAccepted(view, view2, i10);
        }
    }

    @Override // R1.InterfaceC0776u
    public final boolean onStartNestedScroll(View view, View view2, int i10, int i11) {
        return i11 == 0 && onStartNestedScroll(view, view2, i10);
    }

    @Override // R1.InterfaceC0776u
    public final void onStopNestedScroll(View view, int i10) {
        if (i10 == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // android.view.View
    public final void onWindowSystemUiVisibilityChanged(int i10) {
        super.onWindowSystemUiVisibilityChanged(i10);
        e();
        int i11 = this.f20297l ^ i10;
        this.f20297l = i10;
        boolean z5 = (i10 & 4) == 0;
        boolean z6 = (i10 & 256) != 0;
        InterfaceC1224e interfaceC1224e = this.u;
        if (interfaceC1224e != null) {
            C4093L c4093l = (C4093L) interfaceC1224e;
            c4093l.f51052o = !z6;
            if (z5 || !z6) {
                if (c4093l.f51054q) {
                    c4093l.f51054q = false;
                    c4093l.B(true);
                }
            } else if (!c4093l.f51054q) {
                c4093l.f51054q = true;
                c4093l.B(true);
            }
        }
        if ((i11 & 256) == 0 || this.u == null) {
            return;
        }
        WeakHashMap weakHashMap = R1.W.f13115a;
        requestApplyInsets();
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i10) {
        super.onWindowVisibilityChanged(i10);
        this.f20287b = i10;
        InterfaceC1224e interfaceC1224e = this.u;
        if (interfaceC1224e != null) {
            ((C4093L) interfaceC1224e).n = i10;
        }
    }

    public void setActionBarHideOffset(int i10) {
        b();
        this.f20289d.setTranslationY(-Math.max(0, Math.min(i10, this.f20289d.getHeight())));
    }

    public void setActionBarVisibilityCallback(InterfaceC1224e interfaceC1224e) {
        this.u = interfaceC1224e;
        if (getWindowToken() != null) {
            ((C4093L) this.u).n = this.f20287b;
            int i10 = this.f20297l;
            if (i10 != 0) {
                onWindowSystemUiVisibilityChanged(i10);
                WeakHashMap weakHashMap = R1.W.f13115a;
                requestApplyInsets();
            }
        }
    }

    public void setHasNonEmbeddedTabs(boolean z5) {
        this.f20293h = z5;
    }

    public void setHideOnContentScrollEnabled(boolean z5) {
        if (z5 != this.f20294i) {
            this.f20294i = z5;
            if (z5) {
                return;
            }
            b();
            setActionBarHideOffset(0);
        }
    }

    public void setIcon(int i10) {
        e();
        k1 k1Var = (k1) this.f20290e;
        k1Var.f20535d = i10 != 0 ? Hf.c.D(k1Var.f20532a.getContext(), i10) : null;
        k1Var.c();
    }

    public void setLogo(int i10) {
        e();
        k1 k1Var = (k1) this.f20290e;
        k1Var.f20536e = i10 != 0 ? Hf.c.D(k1Var.f20532a.getContext(), i10) : null;
        k1Var.c();
    }

    public void setOverlayMode(boolean z5) {
        this.f20292g = z5;
    }

    public void setShowingForActionMode(boolean z5) {
    }

    public void setUiOptions(int i10) {
    }

    @Override // androidx.appcompat.widget.InterfaceC1239l0
    public void setWindowCallback(Window.Callback callback) {
        e();
        ((k1) this.f20290e).f20542k = callback;
    }

    @Override // androidx.appcompat.widget.InterfaceC1239l0
    public void setWindowTitle(CharSequence charSequence) {
        e();
        k1 k1Var = (k1) this.f20290e;
        if (k1Var.f20538g) {
            return;
        }
        Toolbar toolbar = k1Var.f20532a;
        k1Var.f20539h = charSequence;
        if ((k1Var.f20533b & 8) != 0) {
            toolbar.setTitle(charSequence);
            if (k1Var.f20538g) {
                R1.W.m(toolbar.getRootView(), charSequence);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // R1.InterfaceC0776u
    public final void onNestedPreScroll(View view, int i10, int i11, int[] iArr, int i12) {
    }

    @Override // R1.InterfaceC0776u
    public final void onNestedScroll(View view, int i10, int i11, int i12, int i13, int i14) {
        if (i14 == 0) {
            onNestedScroll(view, i10, i11, i12, i13);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i10) {
        C4093L c4093l;
        C4552j c4552j;
        this.f20284A.f13211a = i10;
        this.f20296k = getActionBarHideOffset();
        b();
        InterfaceC1224e interfaceC1224e = this.u;
        if (interfaceC1224e == null || (c4552j = (c4093l = (C4093L) interfaceC1224e).f51057t) == null) {
            return;
        }
        c4552j.a();
        c4093l.f51057t = null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i10) {
        if ((i10 & 2) == 0 || this.f20289d.getVisibility() != 0) {
            return false;
        }
        return this.f20294i;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        if (!this.f20294i || this.f20295j) {
            return;
        }
        if (this.f20296k <= this.f20289d.getHeight()) {
            b();
            postDelayed(this.f20307y, 600L);
        } else {
            b();
            postDelayed(this.f20308z, 600L);
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new C1226f(layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i10, int i11, int i12, int i13) {
        int i14 = this.f20296k + i11;
        this.f20296k = i14;
        setActionBarHideOffset(i14);
    }

    public void setIcon(Drawable drawable) {
        e();
        k1 k1Var = (k1) this.f20290e;
        k1Var.f20535d = drawable;
        k1Var.c();
    }
}
