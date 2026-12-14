package androidx.fragment.app;

import Ak.C0111h;
import E1.AbstractC0262b;
import android.animation.Animator;
import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.activity.result.IntentSenderRequest;
import androidx.lifecycle.C1351z;
import androidx.lifecycle.EnumC1342p;
import androidx.lifecycle.EnumC1343q;
import androidx.lifecycle.InterfaceC1337k;
import androidx.lifecycle.InterfaceC1349x;
import i.AbstractC3615b;
import i.AbstractC3621h;
import i.InterfaceC3614a;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.Intrinsics;
import m2.AbstractC4195c;
import m2.C4194b;
import m2.C4197e;
import m2.C4198f;
import m2.C4199g;
import m2.C4201i;
import m2.C4202j;
import m2.C4203k;
import o4.C4488a;
import t.InterfaceC4819a;
import t2.AbstractC4845c;
import t2.C4847e;
import w2.AbstractC5080a;

/* loaded from: classes.dex */
public abstract class I implements ComponentCallbacks, View.OnCreateContextMenuListener, InterfaceC1349x, androidx.lifecycle.n0, InterfaceC1337k, m4.f {
    static final int ACTIVITY_CREATED = 4;
    static final int ATTACHED = 0;
    static final int AWAITING_ENTER_EFFECTS = 6;
    static final int AWAITING_EXIT_EFFECTS = 3;
    static final int CREATED = 1;
    static final int INITIALIZING = -1;
    static final int RESUMED = 7;
    static final int STARTED = 5;
    static final Object USE_DEFAULT_TRANSITION = new Object();
    static final int VIEW_CREATED = 2;
    boolean mAdded;
    E mAnimationInfo;
    Bundle mArguments;
    int mBackStackNesting;
    boolean mBeingSaved;
    private boolean mCalled;
    k0 mChildFragmentManager;
    ViewGroup mContainer;
    int mContainerId;
    private int mContentLayoutId;
    androidx.lifecycle.i0 mDefaultFactory;
    boolean mDeferStart;
    boolean mDetached;
    int mFragmentId;
    k0 mFragmentManager;
    boolean mFromLayout;
    boolean mHasMenu;
    boolean mHidden;
    boolean mHiddenChanged;
    T mHost;
    boolean mInDynamicContainer;
    boolean mInLayout;
    boolean mIsCreated;
    private Boolean mIsPrimaryNavigationFragment;
    LayoutInflater mLayoutInflater;
    C1351z mLifecycleRegistry;
    EnumC1343q mMaxState;
    boolean mMenuVisible;
    private final AtomicInteger mNextLocalRequestCode;
    private final ArrayList<G> mOnPreAttachedListeners;
    I mParentFragment;
    boolean mPerformedCreateView;
    Runnable mPostponedDurationRunnable;
    Handler mPostponedHandler;
    public String mPreviousWho;
    boolean mRemoving;
    boolean mRestored;
    boolean mRetainInstance;
    boolean mRetainInstanceChangedWhileDetached;
    Bundle mSavedFragmentState;
    private final G mSavedStateAttachListener;
    m4.e mSavedStateRegistryController;
    Boolean mSavedUserVisibleHint;
    Bundle mSavedViewRegistryState;
    SparseArray<Parcelable> mSavedViewState;
    int mState;
    String mTag;
    I mTarget;
    int mTargetRequestCode;
    String mTargetWho;
    boolean mTransitioning;
    boolean mUserVisibleHint;
    View mView;
    D0 mViewLifecycleOwner;
    androidx.lifecycle.J mViewLifecycleOwnerLiveData;
    String mWho;

    public I() {
        this.mState = -1;
        this.mWho = UUID.randomUUID().toString();
        this.mTargetWho = null;
        this.mIsPrimaryNavigationFragment = null;
        this.mChildFragmentManager = new l0();
        this.mMenuVisible = true;
        this.mUserVisibleHint = true;
        this.mPostponedDurationRunnable = new RunnableC1325y(0, this);
        this.mMaxState = EnumC1343q.f21744e;
        this.mViewLifecycleOwnerLiveData = new androidx.lifecycle.J();
        this.mNextLocalRequestCode = new AtomicInteger();
        this.mOnPreAttachedListeners = new ArrayList<>();
        this.mSavedStateAttachListener = new C1326z(this);
        c0();
    }

    @Deprecated
    public static I instantiate(Context context, String str) {
        return instantiate(context, str, null);
    }

    public final E Z() {
        if (this.mAnimationInfo == null) {
            E e10 = new E();
            e10.f21392i = null;
            Object obj = USE_DEFAULT_TRANSITION;
            e10.f21393j = obj;
            e10.f21394k = null;
            e10.f21395l = obj;
            e10.m = null;
            e10.n = obj;
            e10.f21398q = 1.0f;
            e10.f21399r = null;
            this.mAnimationInfo = e10;
        }
        return this.mAnimationInfo;
    }

    public final int a0() {
        EnumC1343q enumC1343q = this.mMaxState;
        return (enumC1343q == EnumC1343q.f21741b || this.mParentFragment == null) ? enumC1343q.ordinal() : Math.min(enumC1343q.ordinal(), this.mParentFragment.a0());
    }

    public final I b0(boolean z5) {
        String str;
        if (z5) {
            C4194b c4194b = AbstractC4195c.f51596a;
            AbstractC4195c.b(new C4199g(this));
            AbstractC4195c.a(this).getClass();
        }
        I i10 = this.mTarget;
        if (i10 != null) {
            return i10;
        }
        k0 k0Var = this.mFragmentManager;
        if (k0Var == null || (str = this.mTargetWho) == null) {
            return null;
        }
        return k0Var.f21534c.b(str);
    }

    public final void c0() {
        this.mLifecycleRegistry = new C1351z(this, true);
        this.mSavedStateRegistryController = new m4.e(new C4488a(this, new i4.q(2, this)));
        this.mDefaultFactory = null;
        if (this.mOnPreAttachedListeners.contains(this.mSavedStateAttachListener)) {
            return;
        }
        G g8 = this.mSavedStateAttachListener;
        if (this.mState >= 0) {
            g8.a();
        } else {
            this.mOnPreAttachedListeners.add(g8);
        }
    }

    public void callStartTransitionListener(boolean z5) {
        ViewGroup viewGroup;
        k0 k0Var;
        E e10 = this.mAnimationInfo;
        if (e10 != null) {
            e10.f21400s = false;
        }
        if (this.mView == null || (viewGroup = this.mContainer) == null || (k0Var = this.mFragmentManager) == null) {
            return;
        }
        C1317p j10 = C1317p.j(viewGroup, k0Var);
        j10.l();
        if (z5) {
            this.mHost.f21464c.post(new RunnableC1318q(2, j10));
        } else {
            j10.e();
        }
        Handler handler = this.mPostponedHandler;
        if (handler != null) {
            handler.removeCallbacks(this.mPostponedDurationRunnable);
            this.mPostponedHandler = null;
        }
    }

    public Q createFragmentContainer() {
        return new A(this);
    }

    public final C1324x d0(j.b bVar, InterfaceC4819a interfaceC4819a, InterfaceC3614a interfaceC3614a) {
        if (this.mState > 1) {
            throw new IllegalStateException(Rh.C.n("Fragment ", this, " is attempting to registerForActivityResult after being created. Fragments must call registerForActivityResult() before they are created (i.e. initialization, onAttach(), or onCreate())."));
        }
        AtomicReference atomicReference = new AtomicReference();
        D d7 = new D(this, interfaceC4819a, atomicReference, bVar, interfaceC3614a);
        if (this.mState >= 0) {
            d7.a();
        } else {
            this.mOnPreAttachedListeners.add(d7);
        }
        return new C1324x(atomicReference);
    }

    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.print(str);
        printWriter.print("mFragmentId=#");
        printWriter.print(Integer.toHexString(this.mFragmentId));
        printWriter.print(" mContainerId=#");
        printWriter.print(Integer.toHexString(this.mContainerId));
        printWriter.print(" mTag=");
        printWriter.println(this.mTag);
        printWriter.print(str);
        printWriter.print("mState=");
        printWriter.print(this.mState);
        printWriter.print(" mWho=");
        printWriter.print(this.mWho);
        printWriter.print(" mBackStackNesting=");
        printWriter.println(this.mBackStackNesting);
        printWriter.print(str);
        printWriter.print("mAdded=");
        printWriter.print(this.mAdded);
        printWriter.print(" mRemoving=");
        printWriter.print(this.mRemoving);
        printWriter.print(" mFromLayout=");
        printWriter.print(this.mFromLayout);
        printWriter.print(" mInLayout=");
        printWriter.println(this.mInLayout);
        printWriter.print(str);
        printWriter.print("mHidden=");
        printWriter.print(this.mHidden);
        printWriter.print(" mDetached=");
        printWriter.print(this.mDetached);
        printWriter.print(" mMenuVisible=");
        printWriter.print(this.mMenuVisible);
        printWriter.print(" mHasMenu=");
        printWriter.println(this.mHasMenu);
        printWriter.print(str);
        printWriter.print("mRetainInstance=");
        printWriter.print(this.mRetainInstance);
        printWriter.print(" mUserVisibleHint=");
        printWriter.println(this.mUserVisibleHint);
        if (this.mFragmentManager != null) {
            printWriter.print(str);
            printWriter.print("mFragmentManager=");
            printWriter.println(this.mFragmentManager);
        }
        if (this.mHost != null) {
            printWriter.print(str);
            printWriter.print("mHost=");
            printWriter.println(this.mHost);
        }
        if (this.mParentFragment != null) {
            printWriter.print(str);
            printWriter.print("mParentFragment=");
            printWriter.println(this.mParentFragment);
        }
        if (this.mArguments != null) {
            printWriter.print(str);
            printWriter.print("mArguments=");
            printWriter.println(this.mArguments);
        }
        if (this.mSavedFragmentState != null) {
            printWriter.print(str);
            printWriter.print("mSavedFragmentState=");
            printWriter.println(this.mSavedFragmentState);
        }
        if (this.mSavedViewState != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewState=");
            printWriter.println(this.mSavedViewState);
        }
        if (this.mSavedViewRegistryState != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewRegistryState=");
            printWriter.println(this.mSavedViewRegistryState);
        }
        I b0 = b0(false);
        if (b0 != null) {
            printWriter.print(str);
            printWriter.print("mTarget=");
            printWriter.print(b0);
            printWriter.print(" mTargetRequestCode=");
            printWriter.println(this.mTargetRequestCode);
        }
        printWriter.print(str);
        printWriter.print("mPopDirection=");
        printWriter.println(getPopDirection());
        if (getEnterAnim() != 0) {
            printWriter.print(str);
            printWriter.print("getEnterAnim=");
            printWriter.println(getEnterAnim());
        }
        if (getExitAnim() != 0) {
            printWriter.print(str);
            printWriter.print("getExitAnim=");
            printWriter.println(getExitAnim());
        }
        if (getPopEnterAnim() != 0) {
            printWriter.print(str);
            printWriter.print("getPopEnterAnim=");
            printWriter.println(getPopEnterAnim());
        }
        if (getPopExitAnim() != 0) {
            printWriter.print(str);
            printWriter.print("getPopExitAnim=");
            printWriter.println(getPopExitAnim());
        }
        if (this.mContainer != null) {
            printWriter.print(str);
            printWriter.print("mContainer=");
            printWriter.println(this.mContainer);
        }
        if (this.mView != null) {
            printWriter.print(str);
            printWriter.print("mView=");
            printWriter.println(this.mView);
        }
        if (getAnimatingAway() != null) {
            printWriter.print(str);
            printWriter.print("mAnimatingAway=");
            printWriter.println(getAnimatingAway());
        }
        if (getContext() != null) {
            AbstractC5080a.a(this).b(str, printWriter);
        }
        printWriter.print(str);
        printWriter.println("Child " + this.mChildFragmentManager + ":");
        this.mChildFragmentManager.v(j0.f.h(str, "  "), fileDescriptor, printWriter, strArr);
    }

    public final boolean equals(Object obj) {
        return super.equals(obj);
    }

    public I findFragmentByWho(String str) {
        return str.equals(this.mWho) ? this : this.mChildFragmentManager.f21534c.c(str);
    }

    public String generateActivityResultKey() {
        return "fragment_" + this.mWho + "_rq#" + this.mNextLocalRequestCode.getAndIncrement();
    }

    public final N getActivity() {
        T t9 = this.mHost;
        if (t9 == null) {
            return null;
        }
        return t9.f21462a;
    }

    public boolean getAllowEnterTransitionOverlap() {
        Boolean bool;
        E e10 = this.mAnimationInfo;
        if (e10 == null || (bool = e10.f21397p) == null) {
            return true;
        }
        return bool.booleanValue();
    }

    public boolean getAllowReturnTransitionOverlap() {
        Boolean bool;
        E e10 = this.mAnimationInfo;
        if (e10 == null || (bool = e10.f21396o) == null) {
            return true;
        }
        return bool.booleanValue();
    }

    public View getAnimatingAway() {
        E e10 = this.mAnimationInfo;
        if (e10 == null) {
            return null;
        }
        e10.getClass();
        return null;
    }

    public final Bundle getArguments() {
        return this.mArguments;
    }

    public final k0 getChildFragmentManager() {
        if (this.mHost != null) {
            return this.mChildFragmentManager;
        }
        throw new IllegalStateException(Rh.C.n("Fragment ", this, " has not been attached yet."));
    }

    public Context getContext() {
        T t9 = this.mHost;
        if (t9 == null) {
            return null;
        }
        return t9.f21463b;
    }

    @Override // androidx.lifecycle.InterfaceC1337k
    public AbstractC4845c getDefaultViewModelCreationExtras() {
        Application application;
        Context applicationContext = requireContext().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        if (application == null && k0.L(3)) {
            Objects.toString(requireContext().getApplicationContext());
        }
        C4847e c4847e = new C4847e(0);
        LinkedHashMap linkedHashMap = c4847e.f55089a;
        if (application != null) {
            linkedHashMap.put(androidx.lifecycle.h0.f21730d, application);
        }
        linkedHashMap.put(androidx.lifecycle.Z.f21697a, this);
        linkedHashMap.put(androidx.lifecycle.Z.f21698b, this);
        if (getArguments() != null) {
            linkedHashMap.put(androidx.lifecycle.Z.f21699c, getArguments());
        }
        return c4847e;
    }

    @Override // androidx.lifecycle.InterfaceC1337k
    public androidx.lifecycle.i0 getDefaultViewModelProviderFactory() {
        Application application;
        if (this.mFragmentManager == null) {
            throw new IllegalStateException("Can't access ViewModels from detached fragment");
        }
        if (this.mDefaultFactory == null) {
            Context applicationContext = requireContext().getApplicationContext();
            while (true) {
                if (!(applicationContext instanceof ContextWrapper)) {
                    application = null;
                    break;
                }
                if (applicationContext instanceof Application) {
                    application = (Application) applicationContext;
                    break;
                }
                applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
            }
            if (application == null && k0.L(3)) {
                Objects.toString(requireContext().getApplicationContext());
            }
            this.mDefaultFactory = new androidx.lifecycle.c0(application, this, getArguments());
        }
        return this.mDefaultFactory;
    }

    public int getEnterAnim() {
        E e10 = this.mAnimationInfo;
        if (e10 == null) {
            return 0;
        }
        return e10.f21385b;
    }

    public Object getEnterTransition() {
        E e10 = this.mAnimationInfo;
        if (e10 == null) {
            return null;
        }
        return e10.f21392i;
    }

    public E1.d0 getEnterTransitionCallback() {
        E e10 = this.mAnimationInfo;
        if (e10 == null) {
            return null;
        }
        e10.getClass();
        return null;
    }

    public int getExitAnim() {
        E e10 = this.mAnimationInfo;
        if (e10 == null) {
            return 0;
        }
        return e10.f21386c;
    }

    public Object getExitTransition() {
        E e10 = this.mAnimationInfo;
        if (e10 == null) {
            return null;
        }
        return e10.f21394k;
    }

    public E1.d0 getExitTransitionCallback() {
        E e10 = this.mAnimationInfo;
        if (e10 == null) {
            return null;
        }
        e10.getClass();
        return null;
    }

    public View getFocusedView() {
        E e10 = this.mAnimationInfo;
        if (e10 == null) {
            return null;
        }
        return e10.f21399r;
    }

    @Deprecated
    public final k0 getFragmentManager() {
        return this.mFragmentManager;
    }

    public final Object getHost() {
        T t9 = this.mHost;
        if (t9 == null) {
            return null;
        }
        return ((M) t9).f21453e;
    }

    public final int getId() {
        return this.mFragmentId;
    }

    public final LayoutInflater getLayoutInflater() {
        LayoutInflater layoutInflater = this.mLayoutInflater;
        return layoutInflater == null ? performGetLayoutInflater(null) : layoutInflater;
    }

    @Override // androidx.lifecycle.InterfaceC1349x
    public androidx.lifecycle.r getLifecycle() {
        return this.mLifecycleRegistry;
    }

    public Activity getLifecycleActivity() {
        return getActivity();
    }

    @Deprecated
    public AbstractC5080a getLoaderManager() {
        return AbstractC5080a.a(this);
    }

    public int getNextTransition() {
        E e10 = this.mAnimationInfo;
        if (e10 == null) {
            return 0;
        }
        return e10.f21389f;
    }

    public final I getParentFragment() {
        return this.mParentFragment;
    }

    public final k0 getParentFragmentManager() {
        k0 k0Var = this.mFragmentManager;
        if (k0Var != null) {
            return k0Var;
        }
        throw new IllegalStateException(Rh.C.n("Fragment ", this, " not associated with a fragment manager."));
    }

    public boolean getPopDirection() {
        E e10 = this.mAnimationInfo;
        if (e10 == null) {
            return false;
        }
        return e10.f21384a;
    }

    public int getPopEnterAnim() {
        E e10 = this.mAnimationInfo;
        if (e10 == null) {
            return 0;
        }
        return e10.f21387d;
    }

    public int getPopExitAnim() {
        E e10 = this.mAnimationInfo;
        if (e10 == null) {
            return 0;
        }
        return e10.f21388e;
    }

    public float getPostOnViewCreatedAlpha() {
        E e10 = this.mAnimationInfo;
        if (e10 == null) {
            return 1.0f;
        }
        return e10.f21398q;
    }

    public Object getReenterTransition() {
        E e10 = this.mAnimationInfo;
        if (e10 == null) {
            return null;
        }
        Object obj = e10.f21395l;
        return obj == USE_DEFAULT_TRANSITION ? getExitTransition() : obj;
    }

    public final Resources getResources() {
        return requireContext().getResources();
    }

    @Deprecated
    public final boolean getRetainInstance() {
        C4194b c4194b = AbstractC4195c.f51596a;
        AbstractC4195c.b(new C4197e(this));
        AbstractC4195c.a(this).getClass();
        return this.mRetainInstance;
    }

    public Object getReturnTransition() {
        E e10 = this.mAnimationInfo;
        if (e10 == null) {
            return null;
        }
        Object obj = e10.f21393j;
        return obj == USE_DEFAULT_TRANSITION ? getEnterTransition() : obj;
    }

    @Override // m4.f
    public final m4.d getSavedStateRegistry() {
        return this.mSavedStateRegistryController.f51642b;
    }

    public Object getSharedElementEnterTransition() {
        E e10 = this.mAnimationInfo;
        if (e10 == null) {
            return null;
        }
        return e10.m;
    }

    public Object getSharedElementReturnTransition() {
        E e10 = this.mAnimationInfo;
        if (e10 == null) {
            return null;
        }
        Object obj = e10.n;
        return obj == USE_DEFAULT_TRANSITION ? getSharedElementEnterTransition() : obj;
    }

    public ArrayList<String> getSharedElementSourceNames() {
        ArrayList<String> arrayList;
        E e10 = this.mAnimationInfo;
        return (e10 == null || (arrayList = e10.f21390g) == null) ? new ArrayList<>() : arrayList;
    }

    public ArrayList<String> getSharedElementTargetNames() {
        ArrayList<String> arrayList;
        E e10 = this.mAnimationInfo;
        return (e10 == null || (arrayList = e10.f21391h) == null) ? new ArrayList<>() : arrayList;
    }

    public final String getString(int i10) {
        return getResources().getString(i10);
    }

    public final String getTag() {
        return this.mTag;
    }

    @Deprecated
    public final I getTargetFragment() {
        return b0(true);
    }

    @Deprecated
    public final int getTargetRequestCode() {
        C4194b c4194b = AbstractC4195c.f51596a;
        AbstractC4195c.b(new C4198f(this));
        AbstractC4195c.a(this).getClass();
        return this.mTargetRequestCode;
    }

    public final CharSequence getText(int i10) {
        return getResources().getText(i10);
    }

    @Deprecated
    public boolean getUserVisibleHint() {
        return this.mUserVisibleHint;
    }

    public View getView() {
        return this.mView;
    }

    public InterfaceC1349x getViewLifecycleOwner() {
        D0 d02 = this.mViewLifecycleOwner;
        if (d02 != null) {
            return d02;
        }
        throw new IllegalStateException(Rh.C.n("Can't access the Fragment View's LifecycleOwner for ", this, " when getView() is null i.e., before onCreateView() or after onDestroyView()"));
    }

    public androidx.lifecycle.G getViewLifecycleOwnerLiveData() {
        return this.mViewLifecycleOwnerLiveData;
    }

    @Override // androidx.lifecycle.n0
    public androidx.lifecycle.m0 getViewModelStore() {
        if (this.mFragmentManager == null) {
            throw new IllegalStateException("Can't access ViewModels from detached fragment");
        }
        int a02 = a0();
        EnumC1343q enumC1343q = EnumC1343q.f21740a;
        if (a02 == 1) {
            throw new IllegalStateException("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
        }
        HashMap hashMap = this.mFragmentManager.f21530P.f21577A;
        androidx.lifecycle.m0 m0Var = (androidx.lifecycle.m0) hashMap.get(this.mWho);
        if (m0Var != null) {
            return m0Var;
        }
        androidx.lifecycle.m0 m0Var2 = new androidx.lifecycle.m0();
        hashMap.put(this.mWho, m0Var2);
        return m0Var2;
    }

    public final boolean hasOptionsMenu() {
        return this.mHasMenu;
    }

    public final int hashCode() {
        return super.hashCode();
    }

    public void initState() {
        c0();
        this.mPreviousWho = this.mWho;
        this.mWho = UUID.randomUUID().toString();
        this.mAdded = false;
        this.mRemoving = false;
        this.mFromLayout = false;
        this.mInLayout = false;
        this.mRestored = false;
        this.mBackStackNesting = 0;
        this.mFragmentManager = null;
        this.mChildFragmentManager = new l0();
        this.mHost = null;
        this.mFragmentId = 0;
        this.mContainerId = 0;
        this.mTag = null;
        this.mHidden = false;
        this.mDetached = false;
    }

    public final boolean isAdded() {
        return this.mHost != null && this.mAdded;
    }

    public final boolean isDetached() {
        return this.mDetached;
    }

    public final boolean isHidden() {
        if (this.mHidden) {
            return true;
        }
        k0 k0Var = this.mFragmentManager;
        if (k0Var != null) {
            I i10 = this.mParentFragment;
            k0Var.getClass();
            if (i10 == null ? false : i10.isHidden()) {
                return true;
            }
        }
        return false;
    }

    public final boolean isInBackStack() {
        return this.mBackStackNesting > 0;
    }

    public final boolean isInLayout() {
        return this.mInLayout;
    }

    public final boolean isMenuVisible() {
        if (!this.mMenuVisible) {
            return false;
        }
        if (this.mFragmentManager != null) {
            I i10 = this.mParentFragment;
            if (!(i10 == null ? true : i10.isMenuVisible())) {
                return false;
            }
        }
        return true;
    }

    public boolean isPostponed() {
        E e10 = this.mAnimationInfo;
        if (e10 == null) {
            return false;
        }
        return e10.f21400s;
    }

    public final boolean isRemoving() {
        return this.mRemoving;
    }

    public final boolean isResumed() {
        return this.mState >= 7;
    }

    public final boolean isStateSaved() {
        k0 k0Var = this.mFragmentManager;
        if (k0Var == null) {
            return false;
        }
        return k0Var.f21523I || k0Var.f21524J;
    }

    public final boolean isVisible() {
        View view;
        return (!isAdded() || isHidden() || (view = this.mView) == null || view.getWindowToken() == null || this.mView.getVisibility() != 0) ? false : true;
    }

    public void noteStateNotSaved() {
        this.mChildFragmentManager.Q();
    }

    @Deprecated
    public void onActivityCreated(Bundle bundle) {
        this.mCalled = true;
    }

    @Deprecated
    public void onActivityResult(int i10, int i11, Intent intent) {
        if (k0.L(2)) {
            toString();
            Objects.toString(intent);
        }
    }

    public void onAttach(Context context) {
        this.mCalled = true;
        T t9 = this.mHost;
        N n = t9 == null ? null : t9.f21462a;
        if (n != null) {
            this.mCalled = false;
            onAttach((Activity) n);
        }
    }

    @Deprecated
    public void onAttachFragment(I i10) {
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        this.mCalled = true;
    }

    public boolean onContextItemSelected(MenuItem menuItem) {
        return false;
    }

    public void onCreate(Bundle bundle) {
        this.mCalled = true;
        restoreChildFragmentState();
        k0 k0Var = this.mChildFragmentManager;
        if (k0Var.f21551w >= 1) {
            return;
        }
        k0Var.f21523I = false;
        k0Var.f21524J = false;
        k0Var.f21530P.f21580D = false;
        k0Var.u(1);
    }

    public Animation onCreateAnimation(int i10, boolean z5, int i11) {
        return null;
    }

    public Animator onCreateAnimator(int i10, boolean z5, int i11) {
        return null;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        requireActivity().onCreateContextMenu(contextMenu, view, contextMenuInfo);
    }

    @Deprecated
    public void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i10 = this.mContentLayoutId;
        if (i10 != 0) {
            return layoutInflater.inflate(i10, viewGroup, false);
        }
        return null;
    }

    public void onDestroy() {
        this.mCalled = true;
    }

    @Deprecated
    public void onDestroyOptionsMenu() {
    }

    public void onDestroyView() {
        this.mCalled = true;
    }

    public void onDetach() {
        this.mCalled = true;
    }

    public LayoutInflater onGetLayoutInflater(Bundle bundle) {
        return getLayoutInflater(bundle);
    }

    public void onHiddenChanged(boolean z5) {
    }

    public void onInflate(Context context, AttributeSet attributeSet, Bundle bundle) {
        this.mCalled = true;
        T t9 = this.mHost;
        N n = t9 == null ? null : t9.f21462a;
        if (n != null) {
            this.mCalled = false;
            onInflate((Activity) n, attributeSet, bundle);
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        this.mCalled = true;
    }

    public void onMultiWindowModeChanged(boolean z5) {
    }

    @Deprecated
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        return false;
    }

    @Deprecated
    public void onOptionsMenuClosed(Menu menu) {
    }

    public void onPause() {
        this.mCalled = true;
    }

    public void onPictureInPictureModeChanged(boolean z5) {
    }

    @Deprecated
    public void onPrepareOptionsMenu(Menu menu) {
    }

    public void onPrimaryNavigationFragmentChanged(boolean z5) {
    }

    @Deprecated
    public void onRequestPermissionsResult(int i10, String[] strArr, int[] iArr) {
    }

    public void onResume() {
        this.mCalled = true;
    }

    public void onSaveInstanceState(Bundle bundle) {
    }

    public void onStart() {
        this.mCalled = true;
    }

    public void onStop() {
        this.mCalled = true;
    }

    public void onViewCreated(View view, Bundle bundle) {
    }

    public void onViewStateRestored(Bundle bundle) {
        this.mCalled = true;
    }

    public void performActivityCreated(Bundle bundle) {
        this.mChildFragmentManager.Q();
        this.mState = 3;
        this.mCalled = false;
        onActivityCreated(bundle);
        if (!this.mCalled) {
            throw new J0(Rh.C.n("Fragment ", this, " did not call through to super.onActivityCreated()"));
        }
        if (k0.L(3)) {
            toString();
        }
        if (this.mView != null) {
            Bundle bundle2 = this.mSavedFragmentState;
            restoreViewState(bundle2 != null ? bundle2.getBundle("savedInstanceState") : null);
        }
        this.mSavedFragmentState = null;
        k0 k0Var = this.mChildFragmentManager;
        k0Var.f21523I = false;
        k0Var.f21524J = false;
        k0Var.f21530P.f21580D = false;
        k0Var.u(4);
    }

    public void performAttach() {
        Iterator<G> it = this.mOnPreAttachedListeners.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
        this.mOnPreAttachedListeners.clear();
        this.mChildFragmentManager.b(this.mHost, createFragmentContainer(), this);
        this.mState = 0;
        this.mCalled = false;
        onAttach((Context) this.mHost.f21463b);
        if (!this.mCalled) {
            throw new J0(Rh.C.n("Fragment ", this, " did not call through to super.onAttach()"));
        }
        Iterator it2 = this.mFragmentManager.f21546q.iterator();
        while (it2.hasNext()) {
            ((o0) it2.next()).a(this);
        }
        k0 k0Var = this.mChildFragmentManager;
        k0Var.f21523I = false;
        k0Var.f21524J = false;
        k0Var.f21530P.f21580D = false;
        k0Var.u(0);
    }

    public void performConfigurationChanged(Configuration configuration) {
        onConfigurationChanged(configuration);
    }

    public boolean performContextItemSelected(MenuItem menuItem) {
        if (this.mHidden) {
            return false;
        }
        if (onContextItemSelected(menuItem)) {
            return true;
        }
        return this.mChildFragmentManager.j(menuItem);
    }

    public void performCreate(Bundle bundle) {
        this.mChildFragmentManager.Q();
        this.mState = 1;
        this.mCalled = false;
        this.mLifecycleRegistry.a(new B(this));
        onCreate(bundle);
        this.mIsCreated = true;
        if (!this.mCalled) {
            throw new J0(Rh.C.n("Fragment ", this, " did not call through to super.onCreate()"));
        }
        this.mLifecycleRegistry.f(EnumC1342p.ON_CREATE);
    }

    public boolean performCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        boolean z5 = false;
        if (this.mHidden) {
            return false;
        }
        if (this.mHasMenu && this.mMenuVisible) {
            onCreateOptionsMenu(menu, menuInflater);
            z5 = true;
        }
        return this.mChildFragmentManager.k(menu, menuInflater) | z5;
    }

    public void performCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.mChildFragmentManager.Q();
        this.mPerformedCreateView = true;
        this.mViewLifecycleOwner = new D0(this, getViewModelStore(), new RunnableC1323w(this));
        View onCreateView = onCreateView(layoutInflater, viewGroup, bundle);
        this.mView = onCreateView;
        if (onCreateView == null) {
            if (this.mViewLifecycleOwner.f21382e != null) {
                throw new IllegalStateException("Called getViewLifecycleOwner() but onCreateView() returned null");
            }
            this.mViewLifecycleOwner = null;
            return;
        }
        this.mViewLifecycleOwner.b();
        if (k0.L(3)) {
            Objects.toString(this.mView);
            toString();
        }
        androidx.lifecycle.Z.f(this.mView, this.mViewLifecycleOwner);
        androidx.lifecycle.Z.g(this.mView, this.mViewLifecycleOwner);
        A2.k.V(this.mView, this.mViewLifecycleOwner);
        this.mViewLifecycleOwnerLiveData.setValue(this.mViewLifecycleOwner);
    }

    public void performDestroy() {
        this.mChildFragmentManager.l();
        this.mLifecycleRegistry.f(EnumC1342p.ON_DESTROY);
        this.mState = 0;
        this.mCalled = false;
        this.mIsCreated = false;
        onDestroy();
        if (!this.mCalled) {
            throw new J0(Rh.C.n("Fragment ", this, " did not call through to super.onDestroy()"));
        }
    }

    public void performDestroyView() {
        this.mChildFragmentManager.u(1);
        if (this.mView != null) {
            D0 d02 = this.mViewLifecycleOwner;
            d02.b();
            if (d02.f21382e.f21754d.compareTo(EnumC1343q.f21742c) >= 0) {
                this.mViewLifecycleOwner.a(EnumC1342p.ON_DESTROY);
            }
        }
        this.mState = 1;
        this.mCalled = false;
        onDestroyView();
        if (!this.mCalled) {
            throw new J0(Rh.C.n("Fragment ", this, " did not call through to super.onDestroyView()"));
        }
        AbstractC5080a.a(this).c();
        this.mPerformedCreateView = false;
    }

    public void performDetach() {
        this.mState = -1;
        this.mCalled = false;
        onDetach();
        this.mLayoutInflater = null;
        if (!this.mCalled) {
            throw new J0(Rh.C.n("Fragment ", this, " did not call through to super.onDetach()"));
        }
        k0 k0Var = this.mChildFragmentManager;
        if (k0Var.f21525K) {
            return;
        }
        k0Var.l();
        this.mChildFragmentManager = new l0();
    }

    public LayoutInflater performGetLayoutInflater(Bundle bundle) {
        LayoutInflater onGetLayoutInflater = onGetLayoutInflater(bundle);
        this.mLayoutInflater = onGetLayoutInflater;
        return onGetLayoutInflater;
    }

    public void performLowMemory() {
        onLowMemory();
    }

    public void performMultiWindowModeChanged(boolean z5) {
        onMultiWindowModeChanged(z5);
    }

    public boolean performOptionsItemSelected(MenuItem menuItem) {
        if (this.mHidden) {
            return false;
        }
        if (this.mHasMenu && this.mMenuVisible && onOptionsItemSelected(menuItem)) {
            return true;
        }
        return this.mChildFragmentManager.p(menuItem);
    }

    public void performOptionsMenuClosed(Menu menu) {
        if (this.mHidden) {
            return;
        }
        if (this.mHasMenu && this.mMenuVisible) {
            onOptionsMenuClosed(menu);
        }
        this.mChildFragmentManager.q(menu);
    }

    public void performPause() {
        this.mChildFragmentManager.u(5);
        if (this.mView != null) {
            this.mViewLifecycleOwner.a(EnumC1342p.ON_PAUSE);
        }
        this.mLifecycleRegistry.f(EnumC1342p.ON_PAUSE);
        this.mState = 6;
        this.mCalled = false;
        onPause();
        if (!this.mCalled) {
            throw new J0(Rh.C.n("Fragment ", this, " did not call through to super.onPause()"));
        }
    }

    public void performPictureInPictureModeChanged(boolean z5) {
        onPictureInPictureModeChanged(z5);
    }

    public boolean performPrepareOptionsMenu(Menu menu) {
        boolean z5 = false;
        if (this.mHidden) {
            return false;
        }
        if (this.mHasMenu && this.mMenuVisible) {
            onPrepareOptionsMenu(menu);
            z5 = true;
        }
        return this.mChildFragmentManager.t(menu) | z5;
    }

    public void performPrimaryNavigationFragmentChanged() {
        this.mFragmentManager.getClass();
        boolean O6 = k0.O(this);
        Boolean bool = this.mIsPrimaryNavigationFragment;
        if (bool == null || bool.booleanValue() != O6) {
            this.mIsPrimaryNavigationFragment = Boolean.valueOf(O6);
            onPrimaryNavigationFragmentChanged(O6);
            k0 k0Var = this.mChildFragmentManager;
            k0Var.h0();
            k0Var.r(k0Var.f21515A);
        }
    }

    public void performResume() {
        this.mChildFragmentManager.Q();
        this.mChildFragmentManager.z(true);
        this.mState = 7;
        this.mCalled = false;
        onResume();
        if (!this.mCalled) {
            throw new J0(Rh.C.n("Fragment ", this, " did not call through to super.onResume()"));
        }
        C1351z c1351z = this.mLifecycleRegistry;
        EnumC1342p enumC1342p = EnumC1342p.ON_RESUME;
        c1351z.f(enumC1342p);
        if (this.mView != null) {
            this.mViewLifecycleOwner.f21382e.f(enumC1342p);
        }
        k0 k0Var = this.mChildFragmentManager;
        k0Var.f21523I = false;
        k0Var.f21524J = false;
        k0Var.f21530P.f21580D = false;
        k0Var.u(7);
    }

    public void performSaveInstanceState(Bundle bundle) {
        onSaveInstanceState(bundle);
    }

    public void performStart() {
        this.mChildFragmentManager.Q();
        this.mChildFragmentManager.z(true);
        this.mState = 5;
        this.mCalled = false;
        onStart();
        if (!this.mCalled) {
            throw new J0(Rh.C.n("Fragment ", this, " did not call through to super.onStart()"));
        }
        C1351z c1351z = this.mLifecycleRegistry;
        EnumC1342p enumC1342p = EnumC1342p.ON_START;
        c1351z.f(enumC1342p);
        if (this.mView != null) {
            this.mViewLifecycleOwner.f21382e.f(enumC1342p);
        }
        k0 k0Var = this.mChildFragmentManager;
        k0Var.f21523I = false;
        k0Var.f21524J = false;
        k0Var.f21530P.f21580D = false;
        k0Var.u(5);
    }

    public void performStop() {
        k0 k0Var = this.mChildFragmentManager;
        k0Var.f21524J = true;
        k0Var.f21530P.f21580D = true;
        k0Var.u(4);
        if (this.mView != null) {
            this.mViewLifecycleOwner.a(EnumC1342p.ON_STOP);
        }
        this.mLifecycleRegistry.f(EnumC1342p.ON_STOP);
        this.mState = 4;
        this.mCalled = false;
        onStop();
        if (!this.mCalled) {
            throw new J0(Rh.C.n("Fragment ", this, " did not call through to super.onStop()"));
        }
    }

    public void performViewCreated() {
        Bundle bundle = this.mSavedFragmentState;
        onViewCreated(this.mView, bundle != null ? bundle.getBundle("savedInstanceState") : null);
        this.mChildFragmentManager.u(2);
    }

    public void postponeEnterTransition() {
        Z().f21400s = true;
    }

    public final <I, O> AbstractC3615b registerForActivityResult(j.b bVar, InterfaceC3614a interfaceC3614a) {
        return d0(bVar, new C(0, this), interfaceC3614a);
    }

    public void registerForContextMenu(View view) {
        view.setOnCreateContextMenuListener(this);
    }

    @Deprecated
    public final void requestPermissions(String[] permissions, int i10) {
        if (this.mHost == null) {
            throw new IllegalStateException(Rh.C.n("Fragment ", this, " not attached to Activity"));
        }
        k0 parentFragmentManager = getParentFragmentManager();
        if (parentFragmentManager.f21520F == null) {
            parentFragmentManager.f21552x.getClass();
            Intrinsics.d(permissions, "permissions");
        } else {
            parentFragmentManager.f21521G.addLast(new FragmentManager$LaunchedFragmentInfo(this.mWho, i10));
            parentFragmentManager.f21520F.a(permissions);
        }
    }

    public final N requireActivity() {
        N activity = getActivity();
        if (activity != null) {
            return activity;
        }
        throw new IllegalStateException(Rh.C.n("Fragment ", this, " not attached to an activity."));
    }

    public final Bundle requireArguments() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            return arguments;
        }
        throw new IllegalStateException(Rh.C.n("Fragment ", this, " does not have any arguments."));
    }

    public final Context requireContext() {
        Context context = getContext();
        if (context != null) {
            return context;
        }
        throw new IllegalStateException(Rh.C.n("Fragment ", this, " not attached to a context."));
    }

    @Deprecated
    public final k0 requireFragmentManager() {
        return getParentFragmentManager();
    }

    public final Object requireHost() {
        Object host = getHost();
        if (host != null) {
            return host;
        }
        throw new IllegalStateException(Rh.C.n("Fragment ", this, " not attached to a host."));
    }

    public final I requireParentFragment() {
        I parentFragment = getParentFragment();
        if (parentFragment != null) {
            return parentFragment;
        }
        if (getContext() == null) {
            throw new IllegalStateException(Rh.C.n("Fragment ", this, " is not attached to any Fragment or host"));
        }
        throw new IllegalStateException("Fragment " + this + " is not a child Fragment, it is directly attached to " + getContext());
    }

    public final View requireView() {
        View view = getView();
        if (view != null) {
            return view;
        }
        throw new IllegalStateException(Rh.C.n("Fragment ", this, " did not return a View from onCreateView() or this was called before onCreateView()."));
    }

    public void restoreChildFragmentState() {
        Bundle bundle;
        Bundle bundle2 = this.mSavedFragmentState;
        if (bundle2 == null || (bundle = bundle2.getBundle("childFragmentManager")) == null) {
            return;
        }
        this.mChildFragmentManager.W(bundle);
        k0 k0Var = this.mChildFragmentManager;
        k0Var.f21523I = false;
        k0Var.f21524J = false;
        k0Var.f21530P.f21580D = false;
        k0Var.u(1);
    }

    public final void restoreViewState(Bundle bundle) {
        SparseArray<Parcelable> sparseArray = this.mSavedViewState;
        if (sparseArray != null) {
            this.mView.restoreHierarchyState(sparseArray);
            this.mSavedViewState = null;
        }
        this.mCalled = false;
        onViewStateRestored(bundle);
        if (!this.mCalled) {
            throw new J0(Rh.C.n("Fragment ", this, " did not call through to super.onViewStateRestored()"));
        }
        if (this.mView != null) {
            this.mViewLifecycleOwner.a(EnumC1342p.ON_CREATE);
        }
    }

    public void setAllowEnterTransitionOverlap(boolean z5) {
        Z().f21397p = Boolean.valueOf(z5);
    }

    public void setAllowReturnTransitionOverlap(boolean z5) {
        Z().f21396o = Boolean.valueOf(z5);
    }

    public void setAnimations(int i10, int i11, int i12, int i13) {
        if (this.mAnimationInfo == null && i10 == 0 && i11 == 0 && i12 == 0 && i13 == 0) {
            return;
        }
        Z().f21385b = i10;
        Z().f21386c = i11;
        Z().f21387d = i12;
        Z().f21388e = i13;
    }

    public void setArguments(Bundle bundle) {
        if (this.mFragmentManager != null && isStateSaved()) {
            throw new IllegalStateException("Fragment already added and state has been saved");
        }
        this.mArguments = bundle;
    }

    public void setEnterSharedElementCallback(E1.d0 d0Var) {
        Z().getClass();
    }

    public void setEnterTransition(Object obj) {
        Z().f21392i = obj;
    }

    public void setExitSharedElementCallback(E1.d0 d0Var) {
        Z().getClass();
    }

    public void setExitTransition(Object obj) {
        Z().f21394k = obj;
    }

    public void setFocusedView(View view) {
        Z().f21399r = view;
    }

    @Deprecated
    public void setHasOptionsMenu(boolean z5) {
        if (this.mHasMenu != z5) {
            this.mHasMenu = z5;
            if (!isAdded() || isHidden()) {
                return;
            }
            ((M) this.mHost).f21453e.invalidateMenu();
        }
    }

    public void setInitialSavedState(Fragment$SavedState fragment$SavedState) {
        Bundle bundle;
        if (this.mFragmentManager != null) {
            throw new IllegalStateException("Fragment already added");
        }
        if (fragment$SavedState == null || (bundle = fragment$SavedState.f21405a) == null) {
            bundle = null;
        }
        this.mSavedFragmentState = bundle;
    }

    public void setMenuVisibility(boolean z5) {
        if (this.mMenuVisible != z5) {
            this.mMenuVisible = z5;
            if (this.mHasMenu && isAdded() && !isHidden()) {
                ((M) this.mHost).f21453e.invalidateMenu();
            }
        }
    }

    public void setNextTransition(int i10) {
        if (this.mAnimationInfo == null && i10 == 0) {
            return;
        }
        Z();
        this.mAnimationInfo.f21389f = i10;
    }

    public void setPopDirection(boolean z5) {
        if (this.mAnimationInfo == null) {
            return;
        }
        Z().f21384a = z5;
    }

    public void setPostOnViewCreatedAlpha(float f6) {
        Z().f21398q = f6;
    }

    public void setReenterTransition(Object obj) {
        Z().f21395l = obj;
    }

    @Deprecated
    public void setRetainInstance(boolean z5) {
        C4194b c4194b = AbstractC4195c.f51596a;
        AbstractC4195c.b(new C4201i(this));
        AbstractC4195c.a(this).getClass();
        this.mRetainInstance = z5;
        k0 k0Var = this.mFragmentManager;
        if (k0Var == null) {
            this.mRetainInstanceChangedWhileDetached = true;
        } else if (z5) {
            k0Var.f21530P.a(this);
        } else {
            k0Var.f21530P.d(this);
        }
    }

    public void setReturnTransition(Object obj) {
        Z().f21393j = obj;
    }

    public void setSharedElementEnterTransition(Object obj) {
        Z().m = obj;
    }

    public void setSharedElementNames(ArrayList<String> arrayList, ArrayList<String> arrayList2) {
        Z();
        E e10 = this.mAnimationInfo;
        e10.f21390g = arrayList;
        e10.f21391h = arrayList2;
    }

    public void setSharedElementReturnTransition(Object obj) {
        Z().n = obj;
    }

    @Deprecated
    public void setTargetFragment(I i10, int i11) {
        if (i10 != null) {
            C4194b c4194b = AbstractC4195c.f51596a;
            AbstractC4195c.b(new C4202j(this, i10, i11));
            AbstractC4195c.a(this).getClass();
        }
        k0 k0Var = this.mFragmentManager;
        k0 k0Var2 = i10 != null ? i10.mFragmentManager : null;
        if (k0Var != null && k0Var2 != null && k0Var != k0Var2) {
            throw new IllegalArgumentException(Rh.C.n("Fragment ", i10, " must share the same FragmentManager to be set as a target fragment"));
        }
        for (I i12 = i10; i12 != null; i12 = i12.b0(false)) {
            if (i12.equals(this)) {
                throw new IllegalArgumentException("Setting " + i10 + " as the target of " + this + " would create a target cycle");
            }
        }
        if (i10 == null) {
            this.mTargetWho = null;
            this.mTarget = null;
        } else if (this.mFragmentManager == null || i10.mFragmentManager == null) {
            this.mTargetWho = null;
            this.mTarget = i10;
        } else {
            this.mTargetWho = i10.mWho;
            this.mTarget = null;
        }
        this.mTargetRequestCode = i11;
    }

    @Deprecated
    public void setUserVisibleHint(boolean z5) {
        C4194b c4194b = AbstractC4195c.f51596a;
        AbstractC4195c.b(new C4203k(this, z5));
        AbstractC4195c.a(this).getClass();
        boolean z6 = false;
        if (!this.mUserVisibleHint && z5 && this.mState < 5 && this.mFragmentManager != null && isAdded() && this.mIsCreated) {
            k0 k0Var = this.mFragmentManager;
            r0 g8 = k0Var.g(this);
            I i10 = g8.f21598c;
            if (i10.mDeferStart) {
                if (k0Var.f21533b) {
                    k0Var.f21526L = true;
                } else {
                    i10.mDeferStart = false;
                    g8.i();
                }
            }
        }
        this.mUserVisibleHint = z5;
        if (this.mState < 5 && !z5) {
            z6 = true;
        }
        this.mDeferStart = z6;
        if (this.mSavedFragmentState != null) {
            this.mSavedUserVisibleHint = Boolean.valueOf(z5);
        }
    }

    public boolean shouldShowRequestPermissionRationale(String str) {
        T t9 = this.mHost;
        if (t9 != null) {
            return AbstractC0262b.l(((M) t9).f21453e, str);
        }
        return false;
    }

    public void startActivity(Intent intent) {
        startActivity(intent, null);
    }

    @Deprecated
    public void startActivityForResult(Intent intent, int i10) {
        startActivityForResult(intent, i10, null);
    }

    @Deprecated
    public void startIntentSenderForResult(IntentSender intent, int i10, Intent intent2, int i11, int i12, int i13, Bundle bundle) throws IntentSender.SendIntentException {
        if (this.mHost == null) {
            throw new IllegalStateException(Rh.C.n("Fragment ", this, " not attached to Activity"));
        }
        if (k0.L(2)) {
            toString();
            Objects.toString(intent);
            Objects.toString(intent2);
            Objects.toString(bundle);
        }
        k0 parentFragmentManager = getParentFragmentManager();
        if (parentFragmentManager.f21519E == null) {
            T t9 = parentFragmentManager.f21552x;
            t9.getClass();
            Intrinsics.d(intent, "intent");
            if (i10 != -1) {
                throw new IllegalStateException("Starting intent sender with a requestCode requires a FragmentActivity host");
            }
            N n = t9.f21462a;
            if (n == null) {
                throw new IllegalStateException("Starting intent sender with a requestCode requires a FragmentActivity host");
            }
            n.startIntentSenderForResult(intent, i10, intent2, i11, i12, i13, bundle);
            return;
        }
        if (bundle != null) {
            if (intent2 == null) {
                intent2 = new Intent();
                intent2.putExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", true);
            }
            if (k0.L(2)) {
                bundle.toString();
                intent2.toString();
                Objects.toString(this);
            }
            intent2.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
        }
        C0111h c0111h = new C0111h(intent);
        c0111h.y(intent2);
        c0111h.z(i12, i11);
        IntentSenderRequest a2 = c0111h.a();
        parentFragmentManager.f21521G.addLast(new FragmentManager$LaunchedFragmentInfo(this.mWho, i10));
        if (k0.L(2)) {
            toString();
        }
        parentFragmentManager.f21519E.a(a2);
    }

    public void startPostponedEnterTransition() {
        if (this.mAnimationInfo == null || !Z().f21400s) {
            return;
        }
        if (this.mHost == null) {
            Z().f21400s = false;
        } else if (Looper.myLooper() != this.mHost.f21464c.getLooper()) {
            this.mHost.f21464c.postAtFrontOfQueue(new RunnableC1318q(1, this));
        } else {
            callStartTransitionListener(true);
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append(getClass().getSimpleName());
        sb2.append("{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append("} (");
        sb2.append(this.mWho);
        if (this.mFragmentId != 0) {
            sb2.append(" id=0x");
            sb2.append(Integer.toHexString(this.mFragmentId));
        }
        if (this.mTag != null) {
            sb2.append(" tag=");
            sb2.append(this.mTag);
        }
        sb2.append(")");
        return sb2.toString();
    }

    public void unregisterForContextMenu(View view) {
        view.setOnCreateContextMenuListener(null);
    }

    @Deprecated
    public static I instantiate(Context context, String str, Bundle bundle) {
        try {
            I i10 = (I) C1295b0.c(str, context.getClassLoader()).getConstructor(null).newInstance(null);
            if (bundle == null) {
                return i10;
            }
            bundle.setClassLoader(i10.getClass().getClassLoader());
            i10.setArguments(bundle);
            return i10;
        } catch (IllegalAccessException e10) {
            throw new F(A.B.m("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e10);
        } catch (InstantiationException e11) {
            throw new F(A.B.m("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e11);
        } catch (NoSuchMethodException e12) {
            throw new F(A.B.m("Unable to instantiate fragment ", str, ": could not find Fragment constructor"), e12);
        } catch (InvocationTargetException e13) {
            throw new F(A.B.m("Unable to instantiate fragment ", str, ": calling Fragment constructor caused an exception"), e13);
        }
    }

    public final String getString(int i10, Object... objArr) {
        return getResources().getString(i10, objArr);
    }

    public final void postponeEnterTransition(long j10, TimeUnit timeUnit) {
        Z().f21400s = true;
        Handler handler = this.mPostponedHandler;
        if (handler != null) {
            handler.removeCallbacks(this.mPostponedDurationRunnable);
        }
        k0 k0Var = this.mFragmentManager;
        if (k0Var != null) {
            this.mPostponedHandler = k0Var.f21552x.f21464c;
        } else {
            this.mPostponedHandler = new Handler(Looper.getMainLooper());
        }
        this.mPostponedHandler.removeCallbacks(this.mPostponedDurationRunnable);
        this.mPostponedHandler.postDelayed(this.mPostponedDurationRunnable, timeUnit.toMillis(j10));
    }

    public final <I, O> AbstractC3615b registerForActivityResult(j.b bVar, AbstractC3621h abstractC3621h, InterfaceC3614a interfaceC3614a) {
        return d0(bVar, new C(1, abstractC3621h), interfaceC3614a);
    }

    public void startActivity(Intent intent, Bundle bundle) {
        T t9 = this.mHost;
        if (t9 == null) {
            throw new IllegalStateException(Rh.C.n("Fragment ", this, " not attached to Activity"));
        }
        Intrinsics.d(intent, "intent");
        t9.f21463b.startActivity(intent, bundle);
    }

    @Deprecated
    public void startActivityForResult(Intent intent, int i10, Bundle bundle) {
        if (this.mHost == null) {
            throw new IllegalStateException(Rh.C.n("Fragment ", this, " not attached to Activity"));
        }
        k0 parentFragmentManager = getParentFragmentManager();
        if (parentFragmentManager.f21518D != null) {
            parentFragmentManager.f21521G.addLast(new FragmentManager$LaunchedFragmentInfo(this.mWho, i10));
            if (bundle != null) {
                intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
            }
            parentFragmentManager.f21518D.a(intent);
            return;
        }
        T t9 = parentFragmentManager.f21552x;
        t9.getClass();
        Intrinsics.d(intent, "intent");
        if (i10 != -1) {
            throw new IllegalStateException("Starting activity with a requestCode requires a FragmentActivity host");
        }
        t9.f21463b.startActivity(intent, bundle);
    }

    @Deprecated
    public LayoutInflater getLayoutInflater(Bundle bundle) {
        T t9 = this.mHost;
        if (t9 != null) {
            N n = ((M) t9).f21453e;
            LayoutInflater cloneInContext = n.getLayoutInflater().cloneInContext(n);
            cloneInContext.setFactory2(this.mChildFragmentManager.f21537f);
            return cloneInContext;
        }
        throw new IllegalStateException("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
    }

    @Deprecated
    public void onAttach(Activity activity) {
        this.mCalled = true;
    }

    @Deprecated
    public void onInflate(Activity activity, AttributeSet attributeSet, Bundle bundle) {
        this.mCalled = true;
    }

    public I(int i10) {
        this();
        this.mContentLayoutId = i10;
    }
}
