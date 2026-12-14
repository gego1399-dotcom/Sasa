package androidx.fragment.app;

import android.content.res.Resources;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.huawei.hms.android.SystemUtils;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import com.talabat.R;
import g0.AbstractC3328c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import java.util.WeakHashMap;
import m2.AbstractC4195c;
import m2.C4194b;
import m2.C4206n;
import m2.C4207o;

/* loaded from: classes.dex */
public final class r0 {

    /* renamed from: a, reason: collision with root package name */
    public final Rh.J f21596a;

    /* renamed from: b, reason: collision with root package name */
    public final s0 f21597b;

    /* renamed from: c, reason: collision with root package name */
    public final I f21598c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f21599d = false;

    /* renamed from: e, reason: collision with root package name */
    public int f21600e = -1;

    public r0(Rh.J j10, s0 s0Var, I i10) {
        this.f21596a = j10;
        this.f21597b = s0Var;
        this.f21598c = i10;
    }

    public final void a() {
        I i10;
        View view;
        View view2;
        I i11 = this.f21598c;
        View view3 = i11.mContainer;
        while (true) {
            i10 = null;
            if (view3 == null) {
                break;
            }
            Object tag = view3.getTag(R.id.fragment_container_view_tag);
            I i12 = tag instanceof I ? (I) tag : null;
            if (i12 != null) {
                i10 = i12;
                break;
            } else {
                Object parent = view3.getParent();
                view3 = parent instanceof View ? (View) parent : null;
            }
        }
        I parentFragment = i11.getParentFragment();
        if (i10 != null && !i10.equals(parentFragment)) {
            int i13 = i11.mContainerId;
            C4194b c4194b = AbstractC4195c.f51596a;
            AbstractC4195c.b(new C4207o(i11, i10, i13));
            AbstractC4195c.a(i11).getClass();
        }
        ArrayList arrayList = this.f21597b.f21602a;
        ViewGroup viewGroup = i11.mContainer;
        int i14 = -1;
        if (viewGroup != null) {
            int indexOf = arrayList.indexOf(i11);
            int i15 = indexOf - 1;
            while (true) {
                if (i15 < 0) {
                    while (true) {
                        indexOf++;
                        if (indexOf >= arrayList.size()) {
                            break;
                        }
                        I i16 = (I) arrayList.get(indexOf);
                        if (i16.mContainer == viewGroup && (view = i16.mView) != null) {
                            i14 = viewGroup.indexOfChild(view);
                            break;
                        }
                    }
                } else {
                    I i17 = (I) arrayList.get(i15);
                    if (i17.mContainer == viewGroup && (view2 = i17.mView) != null) {
                        i14 = viewGroup.indexOfChild(view2) + 1;
                        break;
                    }
                    i15--;
                }
            }
        }
        i11.mContainer.addView(i11.mView, i14);
    }

    public final void b() {
        boolean L10 = k0.L(3);
        I i10 = this.f21598c;
        if (L10) {
            Objects.toString(i10);
        }
        I i11 = i10.mTarget;
        r0 r0Var = null;
        s0 s0Var = this.f21597b;
        if (i11 != null) {
            r0 r0Var2 = (r0) s0Var.f21603b.get(i11.mWho);
            if (r0Var2 == null) {
                throw new IllegalStateException("Fragment " + i10 + " declared target fragment " + i10.mTarget + " that does not belong to this FragmentManager!");
            }
            i10.mTargetWho = i10.mTarget.mWho;
            i10.mTarget = null;
            r0Var = r0Var2;
        } else {
            String str = i10.mTargetWho;
            if (str != null && (r0Var = (r0) s0Var.f21603b.get(str)) == null) {
                StringBuilder sb2 = new StringBuilder("Fragment ");
                sb2.append(i10);
                sb2.append(" declared target fragment ");
                throw new IllegalStateException(A.B.q(sb2, i10.mTargetWho, " that does not belong to this FragmentManager!"));
            }
        }
        if (r0Var != null) {
            r0Var.i();
        }
        k0 k0Var = i10.mFragmentManager;
        i10.mHost = k0Var.f21552x;
        i10.mParentFragment = k0Var.f21554z;
        Rh.J j10 = this.f21596a;
        j10.T(i10, false);
        i10.performAttach();
        j10.O(i10, false);
    }

    public final int c() {
        I i10 = this.f21598c;
        if (i10.mFragmentManager == null) {
            return i10.mState;
        }
        int i11 = this.f21600e;
        int ordinal = i10.mMaxState.ordinal();
        if (ordinal == 1) {
            i11 = Math.min(i11, 0);
        } else if (ordinal == 2) {
            i11 = Math.min(i11, 1);
        } else if (ordinal == 3) {
            i11 = Math.min(i11, 5);
        } else if (ordinal != 4) {
            i11 = Math.min(i11, -1);
        }
        if (i10.mFromLayout) {
            if (i10.mInLayout) {
                i11 = Math.max(this.f21600e, 2);
                View view = i10.mView;
                if (view != null && view.getParent() == null) {
                    i11 = Math.min(i11, 2);
                }
            } else {
                i11 = this.f21600e < 4 ? Math.min(i11, i10.mState) : Math.min(i11, 1);
            }
        }
        if (i10.mInDynamicContainer && i10.mContainer == null) {
            i11 = Math.min(i11, 4);
        }
        if (!i10.mAdded) {
            i11 = Math.min(i11, 1);
        }
        ViewGroup viewGroup = i10.mContainer;
        if (viewGroup != null) {
            C1317p j10 = C1317p.j(viewGroup, i10.getParentFragmentManager());
            H0 g8 = j10.g(i10);
            int i12 = g8 != null ? g8.f21436b : 0;
            H0 h6 = j10.h(i10);
            r3 = h6 != null ? h6.f21436b : 0;
            int i13 = i12 == 0 ? -1 : I0.f21447a[AbstractC3328c.d(i12)];
            if (i13 != -1 && i13 != 1) {
                r3 = i12;
            }
        }
        if (r3 == 2) {
            i11 = Math.min(i11, 6);
        } else if (r3 == 3) {
            i11 = Math.max(i11, 3);
        } else if (i10.mRemoving) {
            i11 = i10.isInBackStack() ? Math.min(i11, 1) : Math.min(i11, -1);
        }
        if (i10.mDeferStart && i10.mState < 5) {
            i11 = Math.min(i11, 4);
        }
        if (i10.mTransitioning) {
            i11 = Math.max(i11, 3);
        }
        if (k0.L(2)) {
            Objects.toString(i10);
        }
        return i11;
    }

    public final void d() {
        String str;
        I i10 = this.f21598c;
        if (i10.mFromLayout) {
            return;
        }
        if (k0.L(3)) {
            Objects.toString(i10);
        }
        Bundle bundle = i10.mSavedFragmentState;
        ViewGroup viewGroup = null;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        LayoutInflater performGetLayoutInflater = i10.performGetLayoutInflater(bundle2);
        ViewGroup viewGroup2 = i10.mContainer;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        } else {
            int i11 = i10.mContainerId;
            if (i11 != 0) {
                if (i11 == -1) {
                    throw new IllegalArgumentException(Rh.C.n("Cannot create fragment ", i10, " for a container view with no id"));
                }
                viewGroup = (ViewGroup) i10.mFragmentManager.f21553y.b(i11);
                if (viewGroup == null) {
                    if (!i10.mRestored && !i10.mInDynamicContainer) {
                        try {
                            str = i10.getResources().getResourceName(i10.mContainerId);
                        } catch (Resources.NotFoundException unused) {
                            str = SystemUtils.UNKNOWN;
                        }
                        throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(i10.mContainerId) + " (" + str + ") for fragment " + i10);
                    }
                } else if (!(viewGroup instanceof FragmentContainerView)) {
                    C4194b c4194b = AbstractC4195c.f51596a;
                    AbstractC4195c.b(new C4206n(i10, "Attempting to add fragment " + i10 + " to container " + viewGroup + " which is not a FragmentContainerView"));
                    AbstractC4195c.a(i10).getClass();
                }
            }
        }
        i10.mContainer = viewGroup;
        i10.performCreateView(performGetLayoutInflater, viewGroup, bundle2);
        if (i10.mView != null) {
            if (k0.L(3)) {
                Objects.toString(i10);
            }
            i10.mView.setSaveFromParentEnabled(false);
            i10.mView.setTag(R.id.fragment_container_view_tag, i10);
            if (viewGroup != null) {
                a();
            }
            if (i10.mHidden) {
                i10.mView.setVisibility(8);
            }
            if (i10.mView.isAttachedToWindow()) {
                View view = i10.mView;
                WeakHashMap weakHashMap = R1.W.f13115a;
                view.requestApplyInsets();
            } else {
                View view2 = i10.mView;
                view2.addOnAttachStateChangeListener(new q0(view2));
            }
            i10.performViewCreated();
            this.f21596a.Z(i10, i10.mView, bundle2, false);
            int visibility = i10.mView.getVisibility();
            i10.setPostOnViewCreatedAlpha(i10.mView.getAlpha());
            if (i10.mContainer != null && visibility == 0) {
                View findFocus = i10.mView.findFocus();
                if (findFocus != null) {
                    i10.setFocusedView(findFocus);
                    if (k0.L(2)) {
                        findFocus.toString();
                        Objects.toString(i10);
                    }
                }
                i10.mView.setAlpha(BitmapDescriptorFactory.HUE_RED);
            }
        }
        i10.mState = 2;
    }

    public final void e() {
        I b7;
        boolean L10 = k0.L(3);
        I i10 = this.f21598c;
        if (L10) {
            Objects.toString(i10);
        }
        boolean z5 = true;
        boolean z6 = i10.mRemoving && !i10.isInBackStack();
        s0 s0Var = this.f21597b;
        if (z6 && !i10.mBeingSaved) {
            s0Var.i(null, i10.mWho);
        }
        if (!z6) {
            n0 n0Var = s0Var.f21605d;
            if (!((n0Var.f21581y.containsKey(i10.mWho) && n0Var.f21578B) ? n0Var.f21579C : true)) {
                String str = i10.mTargetWho;
                if (str != null && (b7 = s0Var.b(str)) != null && b7.mRetainInstance) {
                    i10.mTarget = b7;
                }
                i10.mState = 0;
                return;
            }
        }
        T t9 = i10.mHost;
        if (t9 instanceof androidx.lifecycle.n0) {
            z5 = s0Var.f21605d.f21579C;
        } else {
            N n = t9.f21463b;
            if (n != null) {
                z5 = true ^ n.isChangingConfigurations();
            }
        }
        if ((z6 && !i10.mBeingSaved) || z5) {
            n0 n0Var2 = s0Var.f21605d;
            n0Var2.getClass();
            if (k0.L(3)) {
                Objects.toString(i10);
            }
            n0Var2.c(i10.mWho, false);
        }
        i10.performDestroy();
        this.f21596a.Q(i10, false);
        Iterator it = s0Var.d().iterator();
        while (it.hasNext()) {
            r0 r0Var = (r0) it.next();
            if (r0Var != null) {
                I i11 = r0Var.f21598c;
                if (i10.mWho.equals(i11.mTargetWho)) {
                    i11.mTarget = i10;
                    i11.mTargetWho = null;
                }
            }
        }
        String str2 = i10.mTargetWho;
        if (str2 != null) {
            i10.mTarget = s0Var.b(str2);
        }
        s0Var.h(this);
    }

    public final void f() {
        View view;
        boolean L10 = k0.L(3);
        I i10 = this.f21598c;
        if (L10) {
            Objects.toString(i10);
        }
        ViewGroup viewGroup = i10.mContainer;
        if (viewGroup != null && (view = i10.mView) != null) {
            viewGroup.removeView(view);
        }
        i10.performDestroyView();
        this.f21596a.a0(i10, false);
        i10.mContainer = null;
        i10.mView = null;
        i10.mViewLifecycleOwner = null;
        i10.mViewLifecycleOwnerLiveData.setValue(null);
        i10.mInLayout = false;
    }

    public final void g() {
        boolean L10 = k0.L(3);
        I i10 = this.f21598c;
        if (L10) {
            Objects.toString(i10);
        }
        i10.performDetach();
        this.f21596a.R(i10, false);
        i10.mState = -1;
        i10.mHost = null;
        i10.mParentFragment = null;
        i10.mFragmentManager = null;
        if (!i10.mRemoving || i10.isInBackStack()) {
            n0 n0Var = this.f21597b.f21605d;
            if (!((n0Var.f21581y.containsKey(i10.mWho) && n0Var.f21578B) ? n0Var.f21579C : true)) {
                return;
            }
        }
        if (k0.L(3)) {
            Objects.toString(i10);
        }
        i10.initState();
    }

    public final void h() {
        I i10 = this.f21598c;
        if (i10.mFromLayout && i10.mInLayout && !i10.mPerformedCreateView) {
            if (k0.L(3)) {
                Objects.toString(i10);
            }
            Bundle bundle = i10.mSavedFragmentState;
            Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
            i10.performCreateView(i10.performGetLayoutInflater(bundle2), null, bundle2);
            View view = i10.mView;
            if (view != null) {
                view.setSaveFromParentEnabled(false);
                i10.mView.setTag(R.id.fragment_container_view_tag, i10);
                if (i10.mHidden) {
                    i10.mView.setVisibility(8);
                }
                i10.performViewCreated();
                this.f21596a.Z(i10, i10.mView, bundle2, false);
                i10.mState = 2;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:74:0x017b, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void i() {
        /*
            Method dump skipped, instructions count: 568
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.r0.i():void");
    }

    public final void j(ClassLoader classLoader) {
        I i10 = this.f21598c;
        Bundle bundle = i10.mSavedFragmentState;
        if (bundle == null) {
            return;
        }
        bundle.setClassLoader(classLoader);
        if (i10.mSavedFragmentState.getBundle("savedInstanceState") == null) {
            i10.mSavedFragmentState.putBundle("savedInstanceState", new Bundle());
        }
        try {
            i10.mSavedViewState = i10.mSavedFragmentState.getSparseParcelableArray("viewState");
            i10.mSavedViewRegistryState = i10.mSavedFragmentState.getBundle("viewRegistryState");
            FragmentState fragmentState = (FragmentState) i10.mSavedFragmentState.getParcelable("state");
            if (fragmentState != null) {
                i10.mTargetWho = fragmentState.m;
                i10.mTargetRequestCode = fragmentState.n;
                Boolean bool = i10.mSavedUserVisibleHint;
                if (bool != null) {
                    i10.mUserVisibleHint = bool.booleanValue();
                    i10.mSavedUserVisibleHint = null;
                } else {
                    i10.mUserVisibleHint = fragmentState.f21432o;
                }
            }
            if (i10.mUserVisibleHint) {
                return;
            }
            i10.mDeferStart = true;
        } catch (BadParcelableException e10) {
            throw new IllegalStateException("Failed to restore view hierarchy state for fragment " + i10, e10);
        }
    }

    public final void k() {
        boolean L10 = k0.L(3);
        I i10 = this.f21598c;
        if (L10) {
            Objects.toString(i10);
        }
        View focusedView = i10.getFocusedView();
        if (focusedView != null) {
            if (focusedView != i10.mView) {
                for (ViewParent parent = focusedView.getParent(); parent != null; parent = parent.getParent()) {
                    if (parent != i10.mView) {
                    }
                }
            }
            focusedView.requestFocus();
            if (k0.L(2)) {
                focusedView.toString();
                Objects.toString(i10);
                Objects.toString(i10.mView.findFocus());
            }
        }
        i10.setFocusedView(null);
        i10.performResume();
        this.f21596a.V(i10, false);
        this.f21597b.i(null, i10.mWho);
        i10.mSavedFragmentState = null;
        i10.mSavedViewState = null;
        i10.mSavedViewRegistryState = null;
    }

    public final Bundle l() {
        Bundle bundle;
        Bundle bundle2 = new Bundle();
        I i10 = this.f21598c;
        if (i10.mState == -1 && (bundle = i10.mSavedFragmentState) != null) {
            bundle2.putAll(bundle);
        }
        bundle2.putParcelable("state", new FragmentState(i10));
        if (i10.mState > -1) {
            Bundle bundle3 = new Bundle();
            i10.performSaveInstanceState(bundle3);
            if (!bundle3.isEmpty()) {
                bundle2.putBundle("savedInstanceState", bundle3);
            }
            this.f21596a.W(i10, bundle3, false);
            Bundle bundle4 = new Bundle();
            i10.mSavedStateRegistryController.c(bundle4);
            if (!bundle4.isEmpty()) {
                bundle2.putBundle("registryState", bundle4);
            }
            Bundle X10 = i10.mChildFragmentManager.X();
            if (!X10.isEmpty()) {
                bundle2.putBundle("childFragmentManager", X10);
            }
            if (i10.mView != null) {
                m();
            }
            SparseArray<Parcelable> sparseArray = i10.mSavedViewState;
            if (sparseArray != null) {
                bundle2.putSparseParcelableArray("viewState", sparseArray);
            }
            Bundle bundle5 = i10.mSavedViewRegistryState;
            if (bundle5 != null) {
                bundle2.putBundle("viewRegistryState", bundle5);
            }
        }
        Bundle bundle6 = i10.mArguments;
        if (bundle6 != null) {
            bundle2.putBundle("arguments", bundle6);
        }
        return bundle2;
    }

    public final void m() {
        I i10 = this.f21598c;
        if (i10.mView == null) {
            return;
        }
        if (k0.L(2)) {
            Objects.toString(i10);
            Objects.toString(i10.mView);
        }
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        i10.mView.saveHierarchyState(sparseArray);
        if (sparseArray.size() > 0) {
            i10.mSavedViewState = sparseArray;
        }
        Bundle bundle = new Bundle();
        i10.mViewLifecycleOwner.f21383f.c(bundle);
        if (bundle.isEmpty()) {
            return;
        }
        i10.mSavedViewRegistryState = bundle;
    }

    public r0(Rh.J j10, s0 s0Var, ClassLoader classLoader, C1295b0 c1295b0, Bundle bundle) {
        this.f21596a = j10;
        this.f21597b = s0Var;
        I a2 = ((FragmentState) bundle.getParcelable("state")).a(c1295b0);
        this.f21598c = a2;
        a2.mSavedFragmentState = bundle;
        Bundle bundle2 = bundle.getBundle("arguments");
        if (bundle2 != null) {
            bundle2.setClassLoader(classLoader);
        }
        a2.setArguments(bundle2);
        if (k0.L(2)) {
            Objects.toString(a2);
        }
    }

    public r0(Rh.J j10, s0 s0Var, I i10, Bundle bundle) {
        this.f21596a = j10;
        this.f21597b = s0Var;
        this.f21598c = i10;
        i10.mSavedViewState = null;
        i10.mSavedViewRegistryState = null;
        i10.mBackStackNesting = 0;
        i10.mInLayout = false;
        i10.mAdded = false;
        I i11 = i10.mTarget;
        i10.mTargetWho = i11 != null ? i11.mWho : null;
        i10.mTarget = null;
        i10.mSavedFragmentState = bundle;
        i10.mArguments = bundle.getBundle("arguments");
    }
}
