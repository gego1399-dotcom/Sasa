package androidx.fragment.app;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import l2.AbstractC4130a;
import m2.AbstractC4195c;
import m2.C4194b;
import m2.C4196d;

/* loaded from: classes.dex */
public final class V implements LayoutInflater.Factory2 {

    /* renamed from: a, reason: collision with root package name */
    public final k0 f21468a;

    public V(k0 k0Var) {
        this.f21468a = k0Var;
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z5;
        r0 g8;
        boolean equals = FragmentContainerView.class.getName().equals(str);
        k0 k0Var = this.f21468a;
        if (equals) {
            return new FragmentContainerView(context, attributeSet, k0Var);
        }
        if ("fragment".equals(str)) {
            String attributeValue = attributeSet.getAttributeValue(null, "class");
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC4130a.f51216a);
            if (attributeValue == null) {
                attributeValue = obtainStyledAttributes.getString(0);
            }
            int resourceId = obtainStyledAttributes.getResourceId(1, -1);
            String string = obtainStyledAttributes.getString(2);
            obtainStyledAttributes.recycle();
            if (attributeValue != null) {
                try {
                    z5 = I.class.isAssignableFrom(C1295b0.b(attributeValue, context.getClassLoader()));
                } catch (ClassNotFoundException unused) {
                    z5 = false;
                }
                if (z5) {
                    int id2 = view != null ? view.getId() : 0;
                    if (id2 == -1 && resourceId == -1 && string == null) {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
                    }
                    I C9 = resourceId != -1 ? k0Var.C(resourceId) : null;
                    if (C9 == null && string != null) {
                        C9 = k0Var.D(string);
                    }
                    if (C9 == null && id2 != -1) {
                        C9 = k0Var.C(id2);
                    }
                    if (C9 == null) {
                        C1295b0 J10 = k0Var.J();
                        context.getClassLoader();
                        C9 = J10.a(attributeValue);
                        C9.mFromLayout = true;
                        C9.mFragmentId = resourceId != 0 ? resourceId : id2;
                        C9.mContainerId = id2;
                        C9.mTag = string;
                        C9.mInLayout = true;
                        C9.mFragmentManager = k0Var;
                        T t9 = k0Var.f21552x;
                        C9.mHost = t9;
                        C9.onInflate((Context) t9.f21463b, attributeSet, C9.mSavedFragmentState);
                        g8 = k0Var.a(C9);
                        if (k0.L(2)) {
                            C9.toString();
                            Integer.toHexString(resourceId);
                        }
                    } else {
                        if (C9.mInLayout) {
                            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id2) + " with another fragment for " + attributeValue);
                        }
                        C9.mInLayout = true;
                        C9.mFragmentManager = k0Var;
                        T t10 = k0Var.f21552x;
                        C9.mHost = t10;
                        C9.onInflate((Context) t10.f21463b, attributeSet, C9.mSavedFragmentState);
                        g8 = k0Var.g(C9);
                        if (k0.L(2)) {
                            C9.toString();
                            Integer.toHexString(resourceId);
                        }
                    }
                    ViewGroup viewGroup = (ViewGroup) view;
                    C4194b c4194b = AbstractC4195c.f51596a;
                    AbstractC4195c.b(new C4196d(C9, viewGroup));
                    AbstractC4195c.a(C9).getClass();
                    C9.mContainer = viewGroup;
                    g8.i();
                    g8.h();
                    View view2 = C9.mView;
                    if (view2 == null) {
                        throw new IllegalStateException(A.B.m("Fragment ", attributeValue, " did not create a view."));
                    }
                    if (resourceId != 0) {
                        view2.setId(resourceId);
                    }
                    if (C9.mView.getTag() == null) {
                        C9.mView.setTag(string);
                    }
                    C9.mView.addOnAttachStateChangeListener(new U(this, g8));
                    return C9.mView;
                }
            }
        }
        return null;
    }
}
