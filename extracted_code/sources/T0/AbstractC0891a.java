package T0;

import A.C0041j;
import A0.ViewOnAttachStateChangeListenerC0062f;
import D.C0229b;
import Gl.C0409f;
import android.content.Context;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.InterfaceC1349x;
import com.talabat.R;
import dl.C3049j0;
import h0.AbstractC3510v;
import h0.C3505q0;
import h0.EnumC3499n0;
import h0.InterfaceC3500o;
import java.lang.ref.WeakReference;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;
import p0.C4557b;
import t0.C4822c;
import t0.InterfaceC4839t;

/* renamed from: T0.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC0891a extends ViewGroup {

    /* renamed from: a, reason: collision with root package name */
    public WeakReference f15346a;

    /* renamed from: b, reason: collision with root package name */
    public IBinder f15347b;

    /* renamed from: c, reason: collision with root package name */
    public r1 f15348c;

    /* renamed from: d, reason: collision with root package name */
    public AbstractC3510v f15349d;

    /* renamed from: e, reason: collision with root package name */
    public Function0 f15350e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f15351f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f15352g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f15353h;

    public AbstractC0891a(Context context) {
        super(context, null, 0);
        setClipChildren(false);
        setClipToPadding(false);
        setImportantForAccessibility(1);
        ViewOnAttachStateChangeListenerC0062f viewOnAttachStateChangeListenerC0062f = new ViewOnAttachStateChangeListenerC0062f(2, this);
        addOnAttachStateChangeListener(viewOnAttachStateChangeListenerC0062f);
        W0 w02 = new W0(this);
        jc.g.B(this).f18151a.add(w02);
        this.f15350e = new C0409f(this, viewOnAttachStateChangeListenerC0062f, w02, 2);
    }

    private static /* synthetic */ void getDisposeViewCompositionStrategy$annotations() {
    }

    public static /* synthetic */ void getShowLayoutBounds$annotations() {
    }

    private final void setParentContext(AbstractC3510v abstractC3510v) {
        if (this.f15349d != abstractC3510v) {
            this.f15349d = abstractC3510v;
            if (abstractC3510v != null) {
                this.f15346a = null;
            }
            r1 r1Var = this.f15348c;
            if (r1Var != null) {
                r1Var.b();
                this.f15348c = null;
                if (isAttachedToWindow()) {
                    e();
                }
            }
        }
    }

    private final void setPreviousAttachedWindowToken(IBinder iBinder) {
        if (this.f15347b != iBinder) {
            this.f15347b = iBinder;
            this.f15346a = null;
        }
    }

    public abstract void a(InterfaceC3500o interfaceC3500o, int i10);

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        b();
        super.addView(view);
    }

    @Override // android.view.ViewGroup
    public final boolean addViewInLayout(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        b();
        return super.addViewInLayout(view, i10, layoutParams);
    }

    public final void b() {
        if (this.f15352g) {
            return;
        }
        throw new UnsupportedOperationException("Cannot add views to " + getClass().getSimpleName() + "; only Compose content is supported");
    }

    public final void c() {
        if (this.f15349d == null && !isAttachedToWindow()) {
            throw new IllegalStateException("createComposition requires either a parent reference or the View to be attachedto a window. Attach the View or call setParentCompositionReference.");
        }
        e();
    }

    public final void d() {
        r1 r1Var = this.f15348c;
        if (r1Var != null) {
            r1Var.b();
        }
        this.f15348c = null;
        requestLayout();
    }

    public final void e() {
        if (this.f15348c == null) {
            try {
                this.f15352g = true;
                this.f15348c = s1.a(this, h(), new C4557b(true, -656146368, new C0041j(1, this)));
            } finally {
                this.f15352g = false;
            }
        }
    }

    public void f(boolean z5, int i10, int i11, int i12, int i13) {
        View childAt = getChildAt(0);
        if (childAt != null) {
            childAt.layout(getPaddingLeft(), getPaddingTop(), (i12 - i10) - getPaddingRight(), (i13 - i11) - getPaddingBottom());
        }
    }

    public void g(int i10, int i11) {
        View childAt = getChildAt(0);
        if (childAt == null) {
            super.onMeasure(i10, i11);
            return;
        }
        childAt.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i10) - getPaddingLeft()) - getPaddingRight()), View.MeasureSpec.getMode(i10)), View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i11) - getPaddingTop()) - getPaddingBottom()), View.MeasureSpec.getMode(i11)));
        setMeasuredDimension(getPaddingRight() + getPaddingLeft() + childAt.getMeasuredWidth(), getPaddingBottom() + getPaddingTop() + childAt.getMeasuredHeight());
    }

    public final boolean getHasComposition() {
        return this.f15348c != null;
    }

    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return true;
    }

    public final boolean getShowLayoutBounds() {
        return this.f15351f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final AbstractC3510v h() {
        C3505q0 c3505q0;
        Aj.k kVar;
        Z z5;
        int i10;
        AbstractC3510v abstractC3510v = this.f15349d;
        if (abstractC3510v == null) {
            abstractC3510v = o1.b(this);
            if (abstractC3510v == null) {
                Object parent = getParent();
                while (abstractC3510v == null && (parent instanceof View)) {
                    View view = (View) parent;
                    abstractC3510v = o1.b(view);
                    parent = view.getParent();
                }
            }
            if (abstractC3510v != null) {
                AbstractC3510v abstractC3510v2 = (!(abstractC3510v instanceof C3505q0) || ((EnumC3499n0) ((C3505q0) abstractC3510v).f45898t.getValue()).compareTo(EnumC3499n0.f45852b) > 0) ? abstractC3510v : null;
                if (abstractC3510v2 != null) {
                    this.f15346a = new WeakReference(abstractC3510v2);
                }
            } else {
                abstractC3510v = null;
            }
            if (abstractC3510v == null) {
                WeakReference weakReference = this.f15346a;
                if (weakReference == null || (abstractC3510v = (AbstractC3510v) weakReference.get()) == null || ((abstractC3510v instanceof C3505q0) && ((EnumC3499n0) ((C3505q0) abstractC3510v).f45898t.getValue()).compareTo(EnumC3499n0.f45852b) <= 0)) {
                    abstractC3510v = null;
                }
                if (abstractC3510v == null) {
                    if (!isAttachedToWindow()) {
                        P0.a.b("Cannot locate windowRecomposer; View " + this + " is not attached to a window");
                    }
                    Object parent2 = getParent();
                    View view2 = this;
                    while (parent2 instanceof View) {
                        View view3 = (View) parent2;
                        if (view3.getId() == 16908290) {
                            break;
                        }
                        view2 = view3;
                        parent2 = view3.getParent();
                    }
                    AbstractC3510v b7 = o1.b(view2);
                    if (b7 == null) {
                        ((g1) h1.f15378a.get()).getClass();
                        Aj.l lVar = Aj.l.f841a;
                        Lazy lazy = X.f15326l;
                        if (Looper.myLooper() == Looper.getMainLooper()) {
                            kVar = (Aj.k) X.f15326l.getValue();
                        } else {
                            kVar = (Aj.k) X.m.get();
                            if (kVar == null) {
                                throw new IllegalStateException("no AndroidUiDispatcher for this thread");
                            }
                        }
                        Aj.k plus = kVar.plus(lVar);
                        h0.X x10 = (h0.X) plus.get(h0.W.f45772b);
                        if (x10 != null) {
                            Z z6 = new Z(x10);
                            A6.c cVar = (A6.c) z6.f15344c;
                            synchronized (cVar.f655b) {
                                cVar.f654a = false;
                                Unit unit = Unit.INSTANCE;
                                z5 = z6;
                            }
                        } else {
                            z5 = 0;
                        }
                        Ref.ObjectRef objectRef = new Ref.ObjectRef();
                        Aj.k kVar2 = (InterfaceC4839t) plus.get(C4822c.f54984p);
                        if (kVar2 == null) {
                            kVar2 = new J0();
                            objectRef.f50892a = kVar2;
                        }
                        if (z5 != 0) {
                            lVar = z5;
                        }
                        Aj.k plus2 = plus.plus(lVar).plus(kVar2);
                        C3505q0 c3505q02 = new C3505q0(plus2);
                        synchronized (c3505q02.f45882b) {
                            i10 = 1;
                            c3505q02.f45897s = true;
                            Unit unit2 = Unit.INSTANCE;
                        }
                        il.d b8 = dl.J.b(plus2);
                        InterfaceC1349x c2 = androidx.lifecycle.Z.c(view2);
                        androidx.lifecycle.r lifecycle = c2 != null ? c2.getLifecycle() : null;
                        if (lifecycle == null) {
                            P0.a.c("ViewTreeLifecycleOwner not found from " + view2);
                            throw new KotlinNothingValueException();
                        }
                        view2.addOnAttachStateChangeListener(new L4.j(i10, view2, c3505q02));
                        lifecycle.a(new l1(b8, z5, c3505q02, objectRef, view2));
                        view2.setTag(R.id.androidx_compose_ui_view_composition_context, c3505q02);
                        C3049j0 c3049j0 = C3049j0.f43008a;
                        Handler handler = view2.getHandler();
                        int i11 = el.d.f44246a;
                        view2.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC0062f(3, dl.J.x(c3049j0, new el.c(handler, "windowRecomposer cleanup", false).f44245e, null, new C0229b(c3505q02, view2, r1, 11), 2)));
                        c3505q0 = c3505q02;
                    } else {
                        if (!(b7 instanceof C3505q0)) {
                            throw new IllegalStateException("root viewTreeParentCompositionContext is not a Recomposer");
                        }
                        c3505q0 = (C3505q0) b7;
                    }
                    r1 = ((EnumC3499n0) c3505q0.f45898t.getValue()).compareTo(EnumC3499n0.f45852b) > 0 ? c3505q0 : null;
                    if (r1 != null) {
                        this.f15346a = new WeakReference(r1);
                    }
                    return c3505q0;
                }
            }
        }
        return abstractC3510v;
    }

    @Override // android.view.ViewGroup
    public final boolean isTransitionGroup() {
        return !this.f15353h || super.isTransitionGroup();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        setPreviousAttachedWindowToken(getWindowToken());
        if (getShouldCreateCompositionOnAttachedToWindow()) {
            e();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z5, int i10, int i11, int i12, int i13) {
        f(z5, i10, i11, i12, i13);
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        e();
        g(i10, i11);
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i10) {
        View childAt = getChildAt(0);
        if (childAt != null) {
            childAt.setLayoutDirection(i10);
        }
    }

    public final void setParentCompositionContext(AbstractC3510v abstractC3510v) {
        setParentContext(abstractC3510v);
    }

    public final void setShowLayoutBounds(boolean z5) {
        this.f15351f = z5;
        KeyEvent.Callback childAt = getChildAt(0);
        if (childAt != null) {
            ((S0.u0) childAt).setShowLayoutBounds(z5);
        }
    }

    @Override // android.view.ViewGroup
    public void setTransitionGroup(boolean z5) {
        super.setTransitionGroup(z5);
        this.f15353h = true;
    }

    public final void setViewCompositionStrategy(a1 a1Var) {
        Function0 function0 = this.f15350e;
        if (function0 != null) {
            function0.invoke();
        }
        this.f15350e = a1Var.a(this);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i10) {
        b();
        super.addView(view, i10);
    }

    @Override // android.view.ViewGroup
    public final boolean addViewInLayout(View view, int i10, ViewGroup.LayoutParams layoutParams, boolean z5) {
        b();
        return super.addViewInLayout(view, i10, layoutParams, z5);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i10, int i11) {
        b();
        super.addView(view, i10, i11);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        b();
        super.addView(view, layoutParams);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        b();
        super.addView(view, i10, layoutParams);
    }
}
