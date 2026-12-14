package androidx.fragment.app;

import android.animation.LayoutTransition;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.talabat.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import l2.AbstractC4130a;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u0013J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00028\u0000\"\n\b\u0000\u0010\u0010*\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Landroidx/fragment/app/FragmentContainerView;", "Landroid/widget/FrameLayout;", "Landroid/animation/LayoutTransition;", "transition", "", "setLayoutTransition", "(Landroid/animation/LayoutTransition;)V", "Landroid/view/View$OnApplyWindowInsetsListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setOnApplyWindowInsetsListener", "(Landroid/view/View$OnApplyWindowInsetsListener;)V", "", "drawDisappearingViewsFirst", "setDrawDisappearingViewsLast", "(Z)V", "Landroidx/fragment/app/I;", "F", "getFragment", "()Landroidx/fragment/app/I;", "Rj/J", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final class FragmentContainerView extends FrameLayout {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f21406a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f21407b;

    /* renamed from: c, reason: collision with root package name */
    public View.OnApplyWindowInsetsListener f21408c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f21409d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FragmentContainerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        String str;
        Intrinsics.d(context, "context");
        this.f21406a = new ArrayList();
        this.f21407b = new ArrayList();
        this.f21409d = true;
        if (attributeSet != null) {
            String classAttribute = attributeSet.getClassAttribute();
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC4130a.f51217b, 0, 0);
            if (classAttribute == null) {
                classAttribute = obtainStyledAttributes.getString(0);
                str = "android:name";
            } else {
                str = "class";
            }
            obtainStyledAttributes.recycle();
            if (classAttribute == null || isInEditMode()) {
                return;
            }
            throw new UnsupportedOperationException("FragmentContainerView must be within a FragmentActivity to use " + str + "=\"" + classAttribute + '\"');
        }
    }

    public final void a(View view) {
        if (this.f21407b.contains(view)) {
            this.f21406a.add(view);
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View child, int i10, ViewGroup.LayoutParams layoutParams) {
        Intrinsics.d(child, "child");
        Object tag = child.getTag(R.id.fragment_container_view_tag);
        if ((tag instanceof I ? (I) tag : null) != null) {
            super.addView(child, i10, layoutParams);
            return;
        }
        throw new IllegalStateException(("Views added to a FragmentContainerView must be associated with a Fragment. View " + child + " is not associated with a Fragment.").toString());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final WindowInsets dispatchApplyWindowInsets(WindowInsets insets) {
        R1.H0 h02;
        Intrinsics.d(insets, "insets");
        R1.H0 g8 = R1.H0.g(null, insets);
        View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = this.f21408c;
        if (onApplyWindowInsetsListener != null) {
            Intrinsics.checkNotNull(onApplyWindowInsetsListener);
            h02 = R1.H0.g(null, Rj.J.C(onApplyWindowInsetsListener, this, insets));
        } else {
            WeakHashMap weakHashMap = R1.W.f13115a;
            WindowInsets f6 = g8.f();
            if (f6 != null) {
                onApplyWindowInsets(f6);
                if (!f6.equals(f6)) {
                    g8 = R1.H0.g(this, f6);
                }
            }
            h02 = g8;
        }
        if (!h02.f13098a.s()) {
            int childCount = getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                R1.W.b(h02, getChildAt(i10));
            }
        }
        return insets;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Intrinsics.d(canvas, "canvas");
        if (this.f21409d) {
            Iterator it = this.f21406a.iterator();
            while (it.hasNext()) {
                super.drawChild(canvas, (View) it.next(), getDrawingTime());
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View child, long j10) {
        Intrinsics.d(canvas, "canvas");
        Intrinsics.d(child, "child");
        if (this.f21409d) {
            ArrayList arrayList = this.f21406a;
            if (!arrayList.isEmpty() && arrayList.contains(child)) {
                return false;
            }
        }
        return super.drawChild(canvas, child, j10);
    }

    @Override // android.view.ViewGroup
    public final void endViewTransition(View view) {
        Intrinsics.d(view, "view");
        this.f21407b.remove(view);
        if (this.f21406a.remove(view)) {
            this.f21409d = true;
        }
        super.endViewTransition(view);
    }

    public final <F extends I> F getFragment() {
        N n;
        I i10;
        k0 supportFragmentManager;
        View view = this;
        while (true) {
            n = null;
            if (view == null) {
                i10 = null;
                break;
            }
            Object tag = view.getTag(R.id.fragment_container_view_tag);
            i10 = tag instanceof I ? (I) tag : null;
            if (i10 != null) {
                break;
            }
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        if (i10 == null) {
            Context context = getContext();
            while (true) {
                if (!(context instanceof ContextWrapper)) {
                    break;
                }
                if (context instanceof N) {
                    n = (N) context;
                    break;
                }
                context = ((ContextWrapper) context).getBaseContext();
            }
            if (n == null) {
                throw new IllegalStateException("View " + this + " is not within a subclass of FragmentActivity.");
            }
            supportFragmentManager = n.getSupportFragmentManager();
        } else {
            if (!i10.isAdded()) {
                throw new IllegalStateException("The Fragment " + i10 + " that owns View " + this + " has already been destroyed. Nested fragments should always use the child FragmentManager.");
            }
            supportFragmentManager = i10.getChildFragmentManager();
        }
        return (F) supportFragmentManager.C(getId());
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets insets) {
        Intrinsics.d(insets, "insets");
        return insets;
    }

    @Override // android.view.ViewGroup
    public final void removeAllViewsInLayout() {
        int childCount = getChildCount();
        while (true) {
            childCount--;
            if (-1 >= childCount) {
                super.removeAllViewsInLayout();
                return;
            } else {
                View view = getChildAt(childCount);
                Intrinsics.c(view, "view");
                a(view);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View view) {
        Intrinsics.d(view, "view");
        a(view);
        super.removeView(view);
    }

    @Override // android.view.ViewGroup
    public final void removeViewAt(int i10) {
        View view = getChildAt(i10);
        Intrinsics.c(view, "view");
        a(view);
        super.removeViewAt(i10);
    }

    @Override // android.view.ViewGroup
    public final void removeViewInLayout(View view) {
        Intrinsics.d(view, "view");
        a(view);
        super.removeViewInLayout(view);
    }

    @Override // android.view.ViewGroup
    public final void removeViews(int i10, int i11) {
        int i12 = i10 + i11;
        for (int i13 = i10; i13 < i12; i13++) {
            View view = getChildAt(i13);
            Intrinsics.c(view, "view");
            a(view);
        }
        super.removeViews(i10, i11);
    }

    @Override // android.view.ViewGroup
    public final void removeViewsInLayout(int i10, int i11) {
        int i12 = i10 + i11;
        for (int i13 = i10; i13 < i12; i13++) {
            View view = getChildAt(i13);
            Intrinsics.c(view, "view");
            a(view);
        }
        super.removeViewsInLayout(i10, i11);
    }

    public final void setDrawDisappearingViewsLast(boolean drawDisappearingViewsFirst) {
        this.f21409d = drawDisappearingViewsFirst;
    }

    @Override // android.view.ViewGroup
    public void setLayoutTransition(LayoutTransition transition) {
        throw new UnsupportedOperationException("FragmentContainerView does not support Layout Transitions or animateLayoutChanges=\"true\".");
    }

    @Override // android.view.View
    public void setOnApplyWindowInsetsListener(View.OnApplyWindowInsetsListener listener) {
        Intrinsics.d(listener, "listener");
        this.f21408c = listener;
    }

    @Override // android.view.ViewGroup
    public final void startViewTransition(View view) {
        Intrinsics.d(view, "view");
        if (view.getParent() == this) {
            this.f21407b.add(view);
        }
        super.startViewTransition(view);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FragmentContainerView(Context context, AttributeSet attrs, k0 k0Var) {
        super(context, attrs);
        View view;
        Intrinsics.d(context, "context");
        Intrinsics.d(attrs, "attrs");
        this.f21406a = new ArrayList();
        this.f21407b = new ArrayList();
        this.f21409d = true;
        String classAttribute = attrs.getClassAttribute();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attrs, AbstractC4130a.f51217b, 0, 0);
        classAttribute = classAttribute == null ? obtainStyledAttributes.getString(0) : classAttribute;
        String string = obtainStyledAttributes.getString(1);
        obtainStyledAttributes.recycle();
        int id2 = getId();
        I C9 = k0Var.C(id2);
        if (classAttribute != null && C9 == null) {
            if (id2 == -1) {
                throw new IllegalStateException(A.B.m("FragmentContainerView must have an android:id to add Fragment ", classAttribute, string != null ? " with tag ".concat(string) : ""));
            }
            C1295b0 J10 = k0Var.J();
            context.getClassLoader();
            I a2 = J10.a(classAttribute);
            Intrinsics.c(a2, "fm.fragmentFactory.insta…ontext.classLoader, name)");
            a2.mFragmentId = id2;
            a2.mContainerId = id2;
            a2.mTag = string;
            a2.mFragmentManager = k0Var;
            a2.mHost = k0Var.f21552x;
            a2.onInflate(context, attrs, (Bundle) null);
            C1292a c1292a = new C1292a(k0Var);
            c1292a.f21633r = true;
            a2.mContainer = this;
            a2.mInDynamicContainer = true;
            c1292a.e(getId(), a2, string, 1);
            if (!c1292a.f21626i) {
                c1292a.f21627j = false;
                c1292a.f21475t.A(c1292a, true);
            } else {
                throw new IllegalStateException("This transaction is already being added to the back stack");
            }
        }
        Iterator it = k0Var.f21534c.d().iterator();
        while (it.hasNext()) {
            r0 r0Var = (r0) it.next();
            I i10 = r0Var.f21598c;
            if (i10.mContainerId == getId() && (view = i10.mView) != null && view.getParent() == null) {
                i10.mContainer = this;
                r0Var.a();
                r0Var.i();
            }
        }
    }
}
