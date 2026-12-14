package e;

import E1.AbstractActivityC0268h;
import E1.C0270j;
import E1.Y;
import E1.Z;
import E1.b0;
import R1.C0773q;
import R1.InterfaceC0769m;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Trace;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.window.OnBackInvokedDispatcher;
import androidx.fragment.app.C1293a0;
import androidx.lifecycle.C1351z;
import androidx.lifecycle.EnumC1342p;
import androidx.lifecycle.EnumC1343q;
import androidx.lifecycle.InterfaceC1337k;
import androidx.lifecycle.InterfaceC1349x;
import androidx.lifecycle.Q;
import androidx.lifecycle.T;
import androidx.lifecycle.c0;
import androidx.lifecycle.h0;
import androidx.lifecycle.i0;
import androidx.lifecycle.m0;
import androidx.lifecycle.n0;
import com.talabat.R;
import h.C3468a;
import h.InterfaceC3469b;
import i.AbstractC3615b;
import i.AbstractC3621h;
import i.InterfaceC3614a;
import i.InterfaceC3622i;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import m4.C4209a;
import o4.C4488a;
import t2.AbstractC4845c;
import t2.C4847e;

/* loaded from: classes.dex */
public abstract class n extends AbstractActivityC0268h implements n0, InterfaceC1337k, m4.f, InterfaceC3078D, Y3.d, InterfaceC3622i, F1.f, F1.g, Y, Z, InterfaceC0769m {
    private static final String ACTIVITY_RESULT_TAG = "android:support:activity-result";
    private static final h Companion = new h();
    private m0 _viewModelStore;
    private final AbstractC3621h activityResultRegistry;
    private int contentLayoutId;
    private final C3468a contextAwareHelper;
    private final Lazy defaultViewModelProviderFactory$delegate;
    private boolean dispatchingOnMultiWindowModeChanged;
    private boolean dispatchingOnPictureInPictureModeChanged;
    private final Lazy fullyDrawnReporter$delegate;
    private final C0773q menuHostHelper;
    private final AtomicInteger nextLocalRequestCode;
    private final Lazy onBackPressedDispatcher$delegate;
    private final Lazy onBackPressedInput$delegate;
    private final CopyOnWriteArrayList<Q1.a> onConfigurationChangedListeners;
    private final CopyOnWriteArrayList<Q1.a> onMultiWindowModeChangedListeners;
    private final CopyOnWriteArrayList<Q1.a> onNewIntentListeners;
    private final CopyOnWriteArrayList<Q1.a> onPictureInPictureModeChangedListeners;
    private final CopyOnWriteArrayList<Q1.a> onTrimMemoryListeners;
    private final CopyOnWriteArrayList<Runnable> onUserLeaveHintListeners;
    private final j reportFullyDrawnExecutor;
    private final m4.e savedStateRegistryController;

    public n() {
        this.contextAwareHelper = new C3468a();
        this.menuHostHelper = new C0773q(new RunnableC3081b(this, 0));
        m4.e eVar = new m4.e(new C4488a(this, new i4.q(2, this)));
        this.savedStateRegistryController = eVar;
        this.reportFullyDrawnExecutor = new k(this);
        final int i10 = 0;
        this.fullyDrawnReporter$delegate = LazyKt.lazy(new Function0(this) { // from class: e.d

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ n f43069b;

            {
                this.f43069b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i10) {
                    case 0:
                        return n.e(this.f43069b);
                    case 1:
                        Y3.a aVar = new Y3.a();
                        this.f43069b.getNavigationEventDispatcher().b(aVar);
                        return aVar;
                    case 2:
                        n nVar = this.f43069b;
                        return new c0(nVar.getApplication(), nVar, nVar.getIntent() != null ? nVar.getIntent().getExtras() : null);
                    default:
                        n nVar2 = this.f43069b;
                        C3077C c3077c = new C3077C(new RunnableC3081b(nVar2, 1));
                        if (Build.VERSION.SDK_INT >= 33) {
                            if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
                                nVar2.getLifecycle().a(new C3082c(c3077c, nVar2));
                            } else {
                                new Handler(Looper.getMainLooper()).post(new A2.j(27, nVar2, c3077c));
                            }
                        }
                        return c3077c;
                }
            }
        });
        this.nextLocalRequestCode = new AtomicInteger();
        this.activityResultRegistry = new m(this);
        this.onConfigurationChangedListeners = new CopyOnWriteArrayList<>();
        this.onTrimMemoryListeners = new CopyOnWriteArrayList<>();
        this.onNewIntentListeners = new CopyOnWriteArrayList<>();
        this.onMultiWindowModeChangedListeners = new CopyOnWriteArrayList<>();
        this.onPictureInPictureModeChangedListeners = new CopyOnWriteArrayList<>();
        this.onUserLeaveHintListeners = new CopyOnWriteArrayList<>();
        final int i11 = 1;
        this.onBackPressedInput$delegate = LazyKt.lazy(new Function0(this) { // from class: e.d

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ n f43069b;

            {
                this.f43069b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i11) {
                    case 0:
                        return n.e(this.f43069b);
                    case 1:
                        Y3.a aVar = new Y3.a();
                        this.f43069b.getNavigationEventDispatcher().b(aVar);
                        return aVar;
                    case 2:
                        n nVar = this.f43069b;
                        return new c0(nVar.getApplication(), nVar, nVar.getIntent() != null ? nVar.getIntent().getExtras() : null);
                    default:
                        n nVar2 = this.f43069b;
                        C3077C c3077c = new C3077C(new RunnableC3081b(nVar2, 1));
                        if (Build.VERSION.SDK_INT >= 33) {
                            if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
                                nVar2.getLifecycle().a(new C3082c(c3077c, nVar2));
                            } else {
                                new Handler(Looper.getMainLooper()).post(new A2.j(27, nVar2, c3077c));
                            }
                        }
                        return c3077c;
                }
            }
        });
        if (getLifecycle() == null) {
            throw new IllegalStateException("getLifecycle() returned null in ComponentActivity's constructor. Please make sure you are lazily constructing your Lifecycle in the first call to getLifecycle() rather than relying on field initialization.");
        }
        getLifecycle().a(new C3084e(0, this));
        getLifecycle().a(new C3084e(1, this));
        getLifecycle().a(new C4209a(this, 1));
        eVar.a();
        androidx.lifecycle.Z.b(this);
        getSavedStateRegistry().c(ACTIVITY_RESULT_TAG, new m4.c() { // from class: e.f
            @Override // m4.c
            public final Bundle a() {
                return n.c(n.this);
            }
        });
        addOnContextAvailableListener(new InterfaceC3469b() { // from class: e.g
            @Override // h.InterfaceC3469b
            public final void a(n nVar) {
                n.h(n.this, nVar);
            }
        });
        final int i12 = 2;
        this.defaultViewModelProviderFactory$delegate = LazyKt.lazy(new Function0(this) { // from class: e.d

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ n f43069b;

            {
                this.f43069b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i12) {
                    case 0:
                        return n.e(this.f43069b);
                    case 1:
                        Y3.a aVar = new Y3.a();
                        this.f43069b.getNavigationEventDispatcher().b(aVar);
                        return aVar;
                    case 2:
                        n nVar = this.f43069b;
                        return new c0(nVar.getApplication(), nVar, nVar.getIntent() != null ? nVar.getIntent().getExtras() : null);
                    default:
                        n nVar2 = this.f43069b;
                        C3077C c3077c = new C3077C(new RunnableC3081b(nVar2, 1));
                        if (Build.VERSION.SDK_INT >= 33) {
                            if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
                                nVar2.getLifecycle().a(new C3082c(c3077c, nVar2));
                            } else {
                                new Handler(Looper.getMainLooper()).post(new A2.j(27, nVar2, c3077c));
                            }
                        }
                        return c3077c;
                }
            }
        });
        final int i13 = 3;
        this.onBackPressedDispatcher$delegate = LazyKt.lazy(new Function0(this) { // from class: e.d

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ n f43069b;

            {
                this.f43069b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i13) {
                    case 0:
                        return n.e(this.f43069b);
                    case 1:
                        Y3.a aVar = new Y3.a();
                        this.f43069b.getNavigationEventDispatcher().b(aVar);
                        return aVar;
                    case 2:
                        n nVar = this.f43069b;
                        return new c0(nVar.getApplication(), nVar, nVar.getIntent() != null ? nVar.getIntent().getExtras() : null);
                    default:
                        n nVar2 = this.f43069b;
                        C3077C c3077c = new C3077C(new RunnableC3081b(nVar2, 1));
                        if (Build.VERSION.SDK_INT >= 33) {
                            if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
                                nVar2.getLifecycle().a(new C3082c(c3077c, nVar2));
                            } else {
                                new Handler(Looper.getMainLooper()).post(new A2.j(27, nVar2, c3077c));
                            }
                        }
                        return c3077c;
                }
            }
        });
    }

    public static final void access$ensureViewModelStore(n nVar) {
        if (nVar._viewModelStore == null) {
            i iVar = (i) nVar.getLastNonConfigurationInstance();
            if (iVar != null) {
                nVar._viewModelStore = iVar.f43075b;
            }
            if (nVar._viewModelStore == null) {
                nVar._viewModelStore = new m0();
            }
        }
    }

    public static Bundle c(n nVar) {
        Bundle bundle = new Bundle();
        AbstractC3621h abstractC3621h = nVar.activityResultRegistry;
        abstractC3621h.getClass();
        LinkedHashMap linkedHashMap = abstractC3621h.f46501b;
        bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(linkedHashMap.values()));
        bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(linkedHashMap.keySet()));
        bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(abstractC3621h.f46503d));
        bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", new Bundle(abstractC3621h.f46506g));
        return bundle;
    }

    public static void d(C3077C c3077c, n nVar, InterfaceC1349x interfaceC1349x, EnumC1342p enumC1342p) {
        if (enumC1342p == EnumC1342p.ON_CREATE) {
            OnBackInvokedDispatcher onBackInvokedDispatcher = nVar.getOnBackInvokedDispatcher();
            Intrinsics.c(onBackInvokedDispatcher, "getOnBackInvokedDispatcher(...)");
            c3077c.c(onBackInvokedDispatcher);
        }
    }

    public static w e(n nVar) {
        return new w(nVar.reportFullyDrawnExecutor, new com.deliveryhero.perseus.e(3, nVar));
    }

    public static void f(n nVar, InterfaceC1349x interfaceC1349x, EnumC1342p enumC1342p) {
        if (enumC1342p == EnumC1342p.ON_DESTROY) {
            nVar.contextAwareHelper.f45682b = null;
            if (!nVar.isChangingConfigurations()) {
                nVar.getViewModelStore().a();
            }
            k kVar = (k) nVar.reportFullyDrawnExecutor;
            n nVar2 = kVar.f43079d;
            nVar2.getWindow().getDecorView().removeCallbacks(kVar);
            nVar2.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(kVar);
        }
    }

    public static void g(n nVar) {
        try {
            super.onBackPressed();
        } catch (IllegalStateException e10) {
            if (!Intrinsics.areEqual(e10.getMessage(), "Can not perform this action after onSaveInstanceState")) {
                throw e10;
            }
        } catch (NullPointerException e11) {
            if (!Intrinsics.areEqual(e11.getMessage(), "Attempt to invoke virtual method 'android.os.Handler android.app.FragmentHostCallback.getHandler()' on a null object reference")) {
                throw e11;
            }
        }
    }

    public static void h(n nVar, Context it) {
        Intrinsics.d(it, "it");
        Bundle a2 = nVar.getSavedStateRegistry().a(ACTIVITY_RESULT_TAG);
        if (a2 != null) {
            AbstractC3621h abstractC3621h = nVar.activityResultRegistry;
            LinkedHashMap linkedHashMap = abstractC3621h.f46501b;
            LinkedHashMap linkedHashMap2 = abstractC3621h.f46500a;
            Bundle bundle = abstractC3621h.f46506g;
            ArrayList<Integer> integerArrayList = a2.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
            ArrayList<String> stringArrayList = a2.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
            if (stringArrayList == null || integerArrayList == null) {
                return;
            }
            ArrayList<String> stringArrayList2 = a2.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
            if (stringArrayList2 != null) {
                abstractC3621h.f46503d.addAll(stringArrayList2);
            }
            Bundle bundle2 = a2.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT");
            if (bundle2 != null) {
                bundle.putAll(bundle2);
            }
            int size = stringArrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                String str = stringArrayList.get(i10);
                if (linkedHashMap.containsKey(str)) {
                    Integer num = (Integer) linkedHashMap.remove(str);
                    if (!bundle.containsKey(str)) {
                        kotlin.jvm.internal.A.c(linkedHashMap2).remove(num);
                    }
                }
                Integer num2 = integerArrayList.get(i10);
                Intrinsics.c(num2, "get(...)");
                int intValue = num2.intValue();
                String str2 = stringArrayList.get(i10);
                Intrinsics.c(str2, "get(...)");
                String str3 = str2;
                linkedHashMap2.put(Integer.valueOf(intValue), str3);
                abstractC3621h.f46501b.put(str3, Integer.valueOf(intValue));
            }
        }
    }

    @Override // android.app.Activity
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        initializeViewTreeOwners();
        j jVar = this.reportFullyDrawnExecutor;
        View decorView = getWindow().getDecorView();
        Intrinsics.c(decorView, "getDecorView(...)");
        ((k) jVar).a(decorView);
        super.addContentView(view, layoutParams);
    }

    @Override // R1.InterfaceC0769m
    public void addMenuProvider(R1.r provider) {
        Intrinsics.d(provider, "provider");
        C0773q c0773q = this.menuHostHelper;
        c0773q.f13200b.add(provider);
        c0773q.f13199a.run();
    }

    @Override // F1.f
    public final void addOnConfigurationChangedListener(Q1.a listener) {
        Intrinsics.d(listener, "listener");
        this.onConfigurationChangedListeners.add(listener);
    }

    public final void addOnContextAvailableListener(InterfaceC3469b listener) {
        Intrinsics.d(listener, "listener");
        C3468a c3468a = this.contextAwareHelper;
        c3468a.getClass();
        n nVar = c3468a.f45682b;
        if (nVar != null) {
            listener.a(nVar);
        }
        c3468a.f45681a.add(listener);
    }

    @Override // E1.Y
    public final void addOnMultiWindowModeChangedListener(Q1.a listener) {
        Intrinsics.d(listener, "listener");
        this.onMultiWindowModeChangedListeners.add(listener);
    }

    public final void addOnNewIntentListener(Q1.a listener) {
        Intrinsics.d(listener, "listener");
        this.onNewIntentListeners.add(listener);
    }

    @Override // E1.Z
    public final void addOnPictureInPictureModeChangedListener(Q1.a listener) {
        Intrinsics.d(listener, "listener");
        this.onPictureInPictureModeChangedListeners.add(listener);
    }

    @Override // F1.g
    public final void addOnTrimMemoryListener(Q1.a listener) {
        Intrinsics.d(listener, "listener");
        this.onTrimMemoryListeners.add(listener);
    }

    public final void addOnUserLeaveHintListener(Runnable listener) {
        Intrinsics.d(listener, "listener");
        this.onUserLeaveHintListeners.add(listener);
    }

    @Override // i.InterfaceC3622i
    public final AbstractC3621h getActivityResultRegistry() {
        return this.activityResultRegistry;
    }

    @Override // androidx.lifecycle.InterfaceC1337k
    public AbstractC4845c getDefaultViewModelCreationExtras() {
        C4847e c4847e = new C4847e(0);
        Application application = getApplication();
        LinkedHashMap linkedHashMap = c4847e.f55089a;
        if (application != null) {
            linkedHashMap.put(h0.f21730d, getApplication());
        }
        linkedHashMap.put(androidx.lifecycle.Z.f21697a, this);
        linkedHashMap.put(androidx.lifecycle.Z.f21698b, this);
        Intent intent = getIntent();
        Bundle extras = intent != null ? intent.getExtras() : null;
        if (extras != null) {
            linkedHashMap.put(androidx.lifecycle.Z.f21699c, extras);
        }
        return c4847e;
    }

    @Override // androidx.lifecycle.InterfaceC1337k
    public i0 getDefaultViewModelProviderFactory() {
        return (i0) this.defaultViewModelProviderFactory$delegate.getValue();
    }

    public w getFullyDrawnReporter() {
        return (w) this.fullyDrawnReporter$delegate.getValue();
    }

    @kotlin.c
    public Object getLastCustomNonConfigurationInstance() {
        i iVar = (i) getLastNonConfigurationInstance();
        if (iVar != null) {
            return iVar.f43074a;
        }
        return null;
    }

    @Override // E1.AbstractActivityC0268h, androidx.lifecycle.InterfaceC1349x
    public androidx.lifecycle.r getLifecycle() {
        return super.getLifecycle();
    }

    @Override // Y3.d
    public Y3.c getNavigationEventDispatcher() {
        return getOnBackPressedDispatcher().b().f43051c;
    }

    @Override // e.InterfaceC3078D
    public final C3077C getOnBackPressedDispatcher() {
        return (C3077C) this.onBackPressedDispatcher$delegate.getValue();
    }

    @Override // m4.f
    public final m4.d getSavedStateRegistry() {
        return this.savedStateRegistryController.f51642b;
    }

    @Override // androidx.lifecycle.n0
    public m0 getViewModelStore() {
        if (getApplication() == null) {
            throw new IllegalStateException("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
        }
        if (this._viewModelStore == null) {
            i iVar = (i) getLastNonConfigurationInstance();
            if (iVar != null) {
                this._viewModelStore = iVar.f43075b;
            }
            if (this._viewModelStore == null) {
                this._viewModelStore = new m0();
            }
        }
        m0 m0Var = this._viewModelStore;
        Intrinsics.checkNotNull(m0Var);
        return m0Var;
    }

    public void initializeViewTreeOwners() {
        View decorView = getWindow().getDecorView();
        Intrinsics.c(decorView, "getDecorView(...)");
        androidx.lifecycle.Z.f(decorView, this);
        View decorView2 = getWindow().getDecorView();
        Intrinsics.c(decorView2, "getDecorView(...)");
        androidx.lifecycle.Z.g(decorView2, this);
        View decorView3 = getWindow().getDecorView();
        Intrinsics.c(decorView3, "getDecorView(...)");
        A2.k.V(decorView3, this);
        View decorView4 = getWindow().getDecorView();
        Intrinsics.c(decorView4, "getDecorView(...)");
        decorView4.setTag(R.id.view_tree_on_back_pressed_dispatcher_owner, this);
        View decorView5 = getWindow().getDecorView();
        Intrinsics.c(decorView5, "getDecorView(...)");
        decorView5.setTag(R.id.report_drawn, this);
        View decorView6 = getWindow().getDecorView();
        Intrinsics.c(decorView6, "getDecorView(...)");
        decorView6.setTag(R.id.view_tree_navigation_event_dispatcher_owner, this);
    }

    public void invalidateMenu() {
        invalidateOptionsMenu();
    }

    @Override // android.app.Activity
    public void onActivityResult(int i10, int i11, Intent intent) {
        if (this.activityResultRegistry.a(i10, i11, intent)) {
            return;
        }
        super.onActivityResult(i10, i11, intent);
    }

    @Override // android.app.Activity
    @kotlin.c
    public void onBackPressed() {
        ((Y3.a) this.onBackPressedInput$delegate.getValue()).a();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.d(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        Iterator<Q1.a> it = this.onConfigurationChangedListeners.iterator();
        Intrinsics.c(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().accept(newConfig);
        }
    }

    @Override // E1.AbstractActivityC0268h, android.app.Activity
    public void onCreate(Bundle bundle) {
        this.savedStateRegistryController.b(bundle);
        C3468a c3468a = this.contextAwareHelper;
        c3468a.getClass();
        c3468a.f45682b = this;
        Iterator it = c3468a.f45681a.iterator();
        while (it.hasNext()) {
            ((InterfaceC3469b) it.next()).a(this);
        }
        super.onCreate(bundle);
        int i10 = T.f21687b;
        Q.b(this);
        int i11 = this.contentLayoutId;
        if (i11 != 0) {
            setContentView(i11);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onCreatePanelMenu(int i10, Menu menu) {
        Intrinsics.d(menu, "menu");
        if (i10 != 0) {
            return true;
        }
        super.onCreatePanelMenu(i10, menu);
        C0773q c0773q = this.menuHostHelper;
        MenuInflater menuInflater = getMenuInflater();
        Iterator it = c0773q.f13200b.iterator();
        while (it.hasNext()) {
            ((C1293a0) ((R1.r) it.next())).f21477a.k(menu, menuInflater);
        }
        return true;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i10, MenuItem item) {
        Intrinsics.d(item, "item");
        if (super.onMenuItemSelected(i10, item)) {
            return true;
        }
        if (i10 == 0) {
            return this.menuHostHelper.c(item);
        }
        return false;
    }

    @Override // android.app.Activity
    @kotlin.c
    public void onMultiWindowModeChanged(boolean z5) {
        if (this.dispatchingOnMultiWindowModeChanged) {
            return;
        }
        Iterator<Q1.a> it = this.onMultiWindowModeChangedListeners.iterator();
        Intrinsics.c(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().accept(new C0270j(z5));
        }
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        Intrinsics.d(intent, "intent");
        super.onNewIntent(intent);
        Iterator<Q1.a> it = this.onNewIntentListeners.iterator();
        Intrinsics.c(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().accept(intent);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i10, Menu menu) {
        Intrinsics.d(menu, "menu");
        Iterator it = this.menuHostHelper.f13200b.iterator();
        while (it.hasNext()) {
            ((C1293a0) ((R1.r) it.next())).f21477a.q(menu);
        }
        super.onPanelClosed(i10, menu);
    }

    @Override // android.app.Activity
    @kotlin.c
    public void onPictureInPictureModeChanged(boolean z5) {
        if (this.dispatchingOnPictureInPictureModeChanged) {
            return;
        }
        Iterator<Q1.a> it = this.onPictureInPictureModeChangedListeners.iterator();
        Intrinsics.c(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().accept(new b0(z5));
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onPreparePanel(int i10, View view, Menu menu) {
        Intrinsics.d(menu, "menu");
        if (i10 != 0) {
            return true;
        }
        super.onPreparePanel(i10, view, menu);
        Iterator it = this.menuHostHelper.f13200b.iterator();
        while (it.hasNext()) {
            ((C1293a0) ((R1.r) it.next())).f21477a.t(menu);
        }
        return true;
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i10, String[] permissions, int[] grantResults) {
        Intrinsics.d(permissions, "permissions");
        Intrinsics.d(grantResults, "grantResults");
        if (this.activityResultRegistry.a(i10, -1, new Intent().putExtra("androidx.activity.result.contract.extra.PERMISSIONS", permissions).putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", grantResults))) {
            return;
        }
        super.onRequestPermissionsResult(i10, permissions, grantResults);
    }

    @kotlin.c
    public Object onRetainCustomNonConfigurationInstance() {
        return null;
    }

    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        i iVar;
        Object onRetainCustomNonConfigurationInstance = onRetainCustomNonConfigurationInstance();
        m0 m0Var = this._viewModelStore;
        if (m0Var == null && (iVar = (i) getLastNonConfigurationInstance()) != null) {
            m0Var = iVar.f43075b;
        }
        if (m0Var == null && onRetainCustomNonConfigurationInstance == null) {
            return null;
        }
        i iVar2 = new i();
        iVar2.f43074a = onRetainCustomNonConfigurationInstance;
        iVar2.f43075b = m0Var;
        return iVar2;
    }

    @Override // E1.AbstractActivityC0268h, android.app.Activity
    public void onSaveInstanceState(Bundle outState) {
        Intrinsics.d(outState, "outState");
        if (getLifecycle() instanceof C1351z) {
            androidx.lifecycle.r lifecycle = getLifecycle();
            Intrinsics.b(lifecycle, "null cannot be cast to non-null type androidx.lifecycle.LifecycleRegistry");
            ((C1351z) lifecycle).h(EnumC1343q.f21742c);
        }
        super.onSaveInstanceState(outState);
        this.savedStateRegistryController.c(outState);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public void onTrimMemory(int i10) {
        super.onTrimMemory(i10);
        Iterator<Q1.a> it = this.onTrimMemoryListeners.iterator();
        Intrinsics.c(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().accept(Integer.valueOf(i10));
        }
    }

    @Override // android.app.Activity
    public void onUserLeaveHint() {
        super.onUserLeaveHint();
        Iterator<Runnable> it = this.onUserLeaveHintListeners.iterator();
        Intrinsics.c(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().run();
        }
    }

    public Context peekAvailableContext() {
        return this.contextAwareHelper.f45682b;
    }

    public final <I, O> AbstractC3615b registerForActivityResult(j.b contract, AbstractC3621h registry, InterfaceC3614a callback) {
        Intrinsics.d(contract, "contract");
        Intrinsics.d(registry, "registry");
        Intrinsics.d(callback, "callback");
        return registry.c("activity_rq#" + this.nextLocalRequestCode.getAndIncrement(), this, contract, callback);
    }

    @Override // R1.InterfaceC0769m
    public void removeMenuProvider(R1.r provider) {
        Intrinsics.d(provider, "provider");
        this.menuHostHelper.d(provider);
    }

    @Override // F1.f
    public final void removeOnConfigurationChangedListener(Q1.a listener) {
        Intrinsics.d(listener, "listener");
        this.onConfigurationChangedListeners.remove(listener);
    }

    public final void removeOnContextAvailableListener(InterfaceC3469b listener) {
        Intrinsics.d(listener, "listener");
        C3468a c3468a = this.contextAwareHelper;
        c3468a.getClass();
        c3468a.f45681a.remove(listener);
    }

    @Override // E1.Y
    public final void removeOnMultiWindowModeChangedListener(Q1.a listener) {
        Intrinsics.d(listener, "listener");
        this.onMultiWindowModeChangedListeners.remove(listener);
    }

    public final void removeOnNewIntentListener(Q1.a listener) {
        Intrinsics.d(listener, "listener");
        this.onNewIntentListeners.remove(listener);
    }

    @Override // E1.Z
    public final void removeOnPictureInPictureModeChangedListener(Q1.a listener) {
        Intrinsics.d(listener, "listener");
        this.onPictureInPictureModeChangedListeners.remove(listener);
    }

    @Override // F1.g
    public final void removeOnTrimMemoryListener(Q1.a listener) {
        Intrinsics.d(listener, "listener");
        this.onTrimMemoryListeners.remove(listener);
    }

    public final void removeOnUserLeaveHintListener(Runnable listener) {
        Intrinsics.d(listener, "listener");
        this.onUserLeaveHintListeners.remove(listener);
    }

    @Override // android.app.Activity
    public void reportFullyDrawn() {
        try {
            if (A2.k.H()) {
                Trace.beginSection(A2.k.c0("reportFullyDrawn() for ComponentActivity"));
            }
            super.reportFullyDrawn();
            getFullyDrawnReporter().a();
            Trace.endSection();
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    @Override // android.app.Activity
    public void setContentView(int i10) {
        initializeViewTreeOwners();
        j jVar = this.reportFullyDrawnExecutor;
        View decorView = getWindow().getDecorView();
        Intrinsics.c(decorView, "getDecorView(...)");
        ((k) jVar).a(decorView);
        super.setContentView(i10);
    }

    @Override // android.app.Activity
    @kotlin.c
    public void startActivityForResult(Intent intent, int i10) {
        Intrinsics.d(intent, "intent");
        super.startActivityForResult(intent, i10);
    }

    @Override // android.app.Activity
    @kotlin.c
    public void startIntentSenderForResult(IntentSender intent, int i10, Intent intent2, int i11, int i12, int i13) throws IntentSender.SendIntentException {
        Intrinsics.d(intent, "intent");
        super.startIntentSenderForResult(intent, i10, intent2, i11, i12, i13);
    }

    @Override // android.app.Activity
    @kotlin.c
    public void startActivityForResult(Intent intent, int i10, Bundle bundle) {
        Intrinsics.d(intent, "intent");
        super.startActivityForResult(intent, i10, bundle);
    }

    @Override // android.app.Activity
    @kotlin.c
    public void startIntentSenderForResult(IntentSender intent, int i10, Intent intent2, int i11, int i12, int i13, Bundle bundle) throws IntentSender.SendIntentException {
        Intrinsics.d(intent, "intent");
        super.startIntentSenderForResult(intent, i10, intent2, i11, i12, i13, bundle);
    }

    public final <I, O> AbstractC3615b registerForActivityResult(j.b contract, InterfaceC3614a callback) {
        Intrinsics.d(contract, "contract");
        Intrinsics.d(callback, "callback");
        return registerForActivityResult(contract, this.activityResultRegistry, callback);
    }

    @Override // android.app.Activity
    public void onMultiWindowModeChanged(boolean z5, Configuration newConfig) {
        Intrinsics.d(newConfig, "newConfig");
        this.dispatchingOnMultiWindowModeChanged = true;
        try {
            super.onMultiWindowModeChanged(z5, newConfig);
            this.dispatchingOnMultiWindowModeChanged = false;
            Iterator<Q1.a> it = this.onMultiWindowModeChangedListeners.iterator();
            Intrinsics.c(it, "iterator(...)");
            while (it.hasNext()) {
                it.next().accept(new C0270j(z5, newConfig));
            }
        } catch (Throwable th2) {
            this.dispatchingOnMultiWindowModeChanged = false;
            throw th2;
        }
    }

    @Override // android.app.Activity
    public void onPictureInPictureModeChanged(boolean z5, Configuration newConfig) {
        Intrinsics.d(newConfig, "newConfig");
        this.dispatchingOnPictureInPictureModeChanged = true;
        try {
            super.onPictureInPictureModeChanged(z5, newConfig);
            this.dispatchingOnPictureInPictureModeChanged = false;
            Iterator<Q1.a> it = this.onPictureInPictureModeChangedListeners.iterator();
            Intrinsics.c(it, "iterator(...)");
            while (it.hasNext()) {
                it.next().accept(new b0(z5, newConfig));
            }
        } catch (Throwable th2) {
            this.dispatchingOnPictureInPictureModeChanged = false;
            throw th2;
        }
    }

    @Override // android.app.Activity
    public void setContentView(View view) {
        initializeViewTreeOwners();
        j jVar = this.reportFullyDrawnExecutor;
        View decorView = getWindow().getDecorView();
        Intrinsics.c(decorView, "getDecorView(...)");
        ((k) jVar).a(decorView);
        super.setContentView(view);
    }

    public void addMenuProvider(R1.r provider, InterfaceC1349x owner) {
        Intrinsics.d(provider, "provider");
        Intrinsics.d(owner, "owner");
        this.menuHostHelper.a(provider, owner);
    }

    public void addMenuProvider(R1.r provider, InterfaceC1349x owner, EnumC1343q state) {
        Intrinsics.d(provider, "provider");
        Intrinsics.d(owner, "owner");
        Intrinsics.d(state, "state");
        this.menuHostHelper.b(provider, owner, state);
    }

    @Override // android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        initializeViewTreeOwners();
        j jVar = this.reportFullyDrawnExecutor;
        View decorView = getWindow().getDecorView();
        Intrinsics.c(decorView, "getDecorView(...)");
        ((k) jVar).a(decorView);
        super.setContentView(view, layoutParams);
    }

    public n(int i10) {
        this();
        this.contentLayoutId = i10;
    }
}
