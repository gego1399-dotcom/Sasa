package com.huawei.hms.maps;

import android.app.Activity;
import android.app.Fragment;
import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.StrictMode;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.huawei.hms.common.Preconditions;
import com.huawei.hms.feature.dynamic.ObjectWrapper;
import com.huawei.hms.feature.dynamic.OnDelegateCreatedListener;
import com.huawei.hms.maps.auth.AuthClient;
import com.huawei.hms.maps.internal.HmsUtil;
import com.huawei.hms.maps.internal.ICreator;
import com.huawei.hms.maps.internal.IHuaweiMapDelegate;
import com.huawei.hms.maps.internal.IMapFragmentDelegate;
import com.huawei.hms.maps.internal.IOnMapReadyCallback;
import com.huawei.hms.maps.model.RuntimeRemoteException;
import com.huawei.hms.maps.provider.inhuawei.MapFragmentDelegate;
import com.huawei.hms.maps.utils.LogM;
import com.huawei.hms.maps.utils.MapClientUtil;
import com.huawei.hms.maps.utils.MapsAdvUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes4.dex */
public class MapFragment extends Fragment {

    /* renamed from: a, reason: collision with root package name */
    private static boolean f34457a = false;

    /* renamed from: b, reason: collision with root package name */
    private final mac f34458b;

    public static class maa extends com.huawei.hms.maps.maa<mab> implements mac {

        /* renamed from: a, reason: collision with root package name */
        private final Fragment f34459a;

        /* renamed from: c, reason: collision with root package name */
        private OnDelegateCreatedListener<mab> f34461c;

        /* renamed from: d, reason: collision with root package name */
        private Activity f34462d;

        /* renamed from: e, reason: collision with root package name */
        private HuaweiMapOptions f34463e;

        /* renamed from: f, reason: collision with root package name */
        private boolean f34464f;

        /* renamed from: b, reason: collision with root package name */
        private final List<OnMapReadyCallback> f34460b = new ArrayList();

        /* renamed from: g, reason: collision with root package name */
        private boolean f34465g = false;

        public maa(Fragment fragment) {
            this.f34459a = fragment;
        }

        private boolean b() {
            return this.f34462d == null || this.f34461c == null || getDelegate() != 0;
        }

        private void c() {
            if (b()) {
                return;
            }
            com.huawei.hms.maps.common.util.maa.a(this.f34462d.getApplicationContext());
            MapsInitializer.initialize(this.f34462d);
            int isHmsAvailable = HmsUtil.isHmsAvailable(this.f34462d);
            if (isHmsAvailable != 0) {
                LogM.e("MapFragment", "not load map hmsState = " + isHmsAvailable);
                return;
            }
            MapClientIdentify.initApiKey(this.f34462d.getApplicationContext());
            if (TextUtils.isEmpty(MapClientIdentify.getAppId())) {
                MapClientIdentify.setAppId(MapClientUtil.getAppId(this.f34462d.getApplicationContext()));
            }
            Bundle arguments = this.f34459a.getArguments();
            if (arguments != null && arguments.containsKey("HuaweiMapOptions")) {
                this.f34463e = (HuaweiMapOptions) arguments.getParcelable("HuaweiMapOptions");
            }
            ICreator a2 = com.huawei.hms.maps.internal.mab.a(this.f34462d);
            if (a2 == null) {
                a((Context) this.f34462d);
            } else {
                a(a2);
            }
        }

        public IMapFragmentDelegate a(ICreator iCreator, Context context, HuaweiMapOptions huaweiMapOptions) {
            try {
                return this.f34464f ? iCreator.newTextureMapFragmentDelegate(ObjectWrapper.wrap(context), huaweiMapOptions) : iCreator.newMapFragmentDelegate(ObjectWrapper.wrap(context), huaweiMapOptions);
            } catch (RemoteException e10) {
                throw new RuntimeRemoteException(e10);
            }
        }

        @Override // com.huawei.hms.feature.dynamic.DeferredLifecycleHelper
        public final void createDelegate(OnDelegateCreatedListener<mab> onDelegateCreatedListener) {
            if (MapFragment.b()) {
                return;
            }
            this.f34461c = onDelegateCreatedListener;
            StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
            StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitAll().build());
            try {
                c();
            } finally {
                StrictMode.setThreadPolicy(threadPolicy);
            }
        }

        public maa(Fragment fragment, boolean z5) {
            this.f34459a = fragment;
            this.f34464f = z5;
        }

        @Override // com.huawei.hms.maps.mac
        public void a(Activity activity) {
            this.f34462d = activity;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.huawei.hms.maps.mac
        public final void a(OnMapReadyCallback onMapReadyCallback) {
            if (getDelegate() != 0) {
                ((mab) getDelegate()).a(onMapReadyCallback);
            } else {
                this.f34460b.add(onMapReadyCallback);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.huawei.hms.maps.maa
        public void a(ICreator iCreator) {
            LogM.i("MapFragment", "initDelegate: initDelegateFlag = " + this.f34465g);
            if (this.f34465g) {
                return;
            }
            this.f34465g = true;
            try {
                MapClientIdentify mapClientIdentify = new MapClientIdentify();
                Context d7 = com.huawei.hms.maps.internal.mab.d(this.f34462d);
                iCreator.initAppContext(ObjectWrapper.wrap(this.f34462d));
                mapClientIdentify.regestIdentity(this.f34462d, iCreator);
                IMapFragmentDelegate a2 = d7 != null ? a(iCreator, d7, this.f34463e) : null;
                if (a2 == null) {
                    LogM.w("MapFragment", "createDelegate: createDelegateRemote == null");
                    this.f34465g = false;
                    return;
                }
                a2.onAttach(ObjectWrapper.wrap(this.f34462d));
                OnDelegateCreatedListener<mab> onDelegateCreatedListener = this.f34461c;
                if (onDelegateCreatedListener != null) {
                    onDelegateCreatedListener.onDelegateCreated(new mab(this.f34459a, a2, this.f34462d));
                }
                Iterator<OnMapReadyCallback> it = this.f34460b.iterator();
                while (it.hasNext()) {
                    ((mab) getDelegate()).a(it.next());
                }
                this.f34460b.clear();
            } catch (RemoteException e10) {
                throw new RuntimeRemoteException(e10);
            }
        }
    }

    public static class mab extends com.huawei.hms.maps.mab implements mac {

        /* renamed from: a, reason: collision with root package name */
        private final Fragment f34466a;

        /* renamed from: b, reason: collision with root package name */
        private IMapFragmentDelegate f34467b;

        /* renamed from: c, reason: collision with root package name */
        private Activity f34468c;

        /* renamed from: e, reason: collision with root package name */
        private HuaweiMapOptions f34470e;

        /* renamed from: d, reason: collision with root package name */
        private boolean f34469d = false;

        /* renamed from: f, reason: collision with root package name */
        private final List<OnMapReadyCallback> f34471f = new ArrayList();

        public mab(Fragment fragment) {
            this.f34466a = (Fragment) Preconditions.checkNotNull(fragment);
        }

        private void b() {
            MapsInitializer.initialize(null);
            MapClientIdentify.setAppContext(null);
            com.huawei.hms.maps.internal.mab.a();
        }

        @Override // com.huawei.hms.feature.dynamic.LifecycleDelegate
        public final void onCreate(Bundle bundle) {
            try {
                Bundle a2 = com.huawei.hms.maps.internal.mac.a(bundle);
                Bundle arguments = this.f34466a.getArguments();
                if (arguments != null && arguments.containsKey("HuaweiMapOptions")) {
                    HuaweiMapOptions huaweiMapOptions = (HuaweiMapOptions) arguments.getParcelable("HuaweiMapOptions");
                    this.f34470e = huaweiMapOptions;
                    com.huawei.hms.maps.internal.mac.a(a2, "HuaweiMapOptions", huaweiMapOptions);
                }
                if (MapsAdvUtil.containsMapsBasic()) {
                    a();
                }
                this.f34467b.onCreate(a2);
            } catch (RemoteException e10) {
                throw new RuntimeRemoteException(e10);
            }
        }

        @Override // com.huawei.hms.feature.dynamic.LifecycleDelegate
        public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
            return mad.a(this.f34468c, this.f34467b, layoutInflater, viewGroup, bundle);
        }

        @Override // com.huawei.hms.feature.dynamic.LifecycleDelegate
        public final void onDestroy() {
            try {
                this.f34467b.onDestroy();
                if (this.f34469d) {
                    return;
                }
                Activity activity = this.f34468c;
                if (activity == null || !activity.isFinishing()) {
                    LogM.d("MapFragment", "onDestroy: execute clearResource in onDestroy method, but activity is  running");
                } else {
                    LogM.d("MapFragment", "clearResource in onDestroy method");
                    b();
                }
            } catch (RemoteException e10) {
                throw new RuntimeRemoteException(e10);
            }
        }

        @Override // com.huawei.hms.feature.dynamic.LifecycleDelegate
        public final void onDestroyView() {
            try {
                this.f34467b.onDestroyView();
            } catch (RemoteException e10) {
                throw new RuntimeRemoteException(e10);
            }
        }

        @Override // com.huawei.hms.feature.dynamic.LifecycleDelegate
        public final void onInflate(Activity activity, Bundle bundle, Bundle bundle2) {
            if (bundle == null) {
                LogM.e("MapFragment", "onInflate Bundle is null!");
                return;
            }
            this.f34470e = (HuaweiMapOptions) bundle.getParcelable("HuaweiMapOptions");
            if (MapsAdvUtil.containsMapsBasic()) {
                a();
            }
            try {
                this.f34467b.onInflate(ObjectWrapper.wrap(activity), this.f34470e, com.huawei.hms.maps.internal.mac.a(bundle2));
            } catch (RemoteException e10) {
                throw new RuntimeRemoteException(e10);
            }
        }

        @Override // com.huawei.hms.feature.dynamic.LifecycleDelegate
        public final void onLowMemory() {
            try {
                this.f34467b.onLowMemory();
            } catch (RemoteException e10) {
                throw new RuntimeRemoteException(e10);
            }
        }

        @Override // com.huawei.hms.feature.dynamic.LifecycleDelegate
        public final void onPause() {
            try {
                this.f34467b.onPause();
                Activity activity = this.f34468c;
                if (activity == null || !activity.isFinishing()) {
                    return;
                }
                LogM.d("MapFragment", "clearResource in onPause method");
                b();
                this.f34469d = true;
            } catch (RemoteException e10) {
                throw new RuntimeRemoteException(e10);
            }
        }

        @Override // com.huawei.hms.feature.dynamic.LifecycleDelegate
        public final void onResume() {
            try {
                this.f34467b.onResume();
            } catch (RemoteException e10) {
                throw new RuntimeRemoteException(e10);
            }
        }

        @Override // com.huawei.hms.feature.dynamic.LifecycleDelegate
        public final void onSaveInstanceState(Bundle bundle) {
            try {
                this.f34467b.onSaveInstanceState(com.huawei.hms.maps.internal.mac.a(bundle));
            } catch (RemoteException e10) {
                throw new RuntimeRemoteException(e10);
            }
        }

        @Override // com.huawei.hms.feature.dynamic.LifecycleDelegate
        public final void onStart() {
            try {
                this.f34467b.onStart();
            } catch (RemoteException e10) {
                throw new RuntimeRemoteException(e10);
            }
        }

        @Override // com.huawei.hms.feature.dynamic.LifecycleDelegate
        public final void onStop() {
            try {
                this.f34467b.onStop();
            } catch (RemoteException e10) {
                throw new RuntimeRemoteException(e10);
            }
        }

        public mab(Fragment fragment, IMapFragmentDelegate iMapFragmentDelegate, Activity activity) {
            this.f34467b = (IMapFragmentDelegate) Preconditions.checkNotNull(iMapFragmentDelegate);
            this.f34466a = (Fragment) Preconditions.checkNotNull(fragment);
            this.f34468c = activity;
        }

        private void a() {
            MapsInitializer.initialize(this.f34468c);
            MapFragmentDelegate mapFragmentDelegate = new MapFragmentDelegate(this.f34468c, this.f34470e);
            this.f34467b = mapFragmentDelegate;
            try {
                mapFragmentDelegate.onAttach(ObjectWrapper.wrap(this.f34468c));
            } catch (RemoteException unused) {
                LogM.e("MapFragment", "delegate onAttach RemoteException.");
            }
            Iterator<OnMapReadyCallback> it = this.f34471f.iterator();
            while (it.hasNext()) {
                a(it.next());
            }
            this.f34471f.clear();
        }

        @Override // com.huawei.hms.maps.mac
        public void a(Activity activity) {
            this.f34468c = activity;
        }

        @Override // com.huawei.hms.maps.mac
        public final void a(final OnMapReadyCallback onMapReadyCallback) {
            IMapFragmentDelegate iMapFragmentDelegate = this.f34467b;
            if (iMapFragmentDelegate == null) {
                this.f34471f.add(onMapReadyCallback);
                return;
            }
            try {
                iMapFragmentDelegate.getMapAsync(new IOnMapReadyCallback.Stub() { // from class: com.huawei.hms.maps.MapFragment.mab.1
                    @Override // com.huawei.hms.maps.internal.IOnMapReadyCallback
                    public void onMapReady(IHuaweiMapDelegate iHuaweiMapDelegate) {
                        if (onMapReadyCallback != null) {
                            LogM.i("MapFragment", "onMapReady: mapReadyCallback is not null");
                            if (MapsAdvUtil.containsMapsAdvance()) {
                                LogM.i("MapFragment", "onMapReady: fullsdk ");
                                onMapReadyCallback.onMapReady(mab.this.a((com.huawei.hms.maps.provider.inhuawei.IHuaweiMapDelegate) iHuaweiMapDelegate));
                            } else {
                                onMapReadyCallback.onMapReady(new HuaweiMap(iHuaweiMapDelegate));
                            }
                        } else {
                            LogM.w("MapFragment", "onMapReady: mapReadyCallback is null");
                        }
                        if (mab.this.f34466a.getView() != null) {
                            mab.this.f34466a.getView().setBackground(null);
                        }
                    }
                });
            } catch (RemoteException e10) {
                throw new RuntimeRemoteException(e10);
            }
        }
    }

    public MapFragment() {
        mac mabVar;
        if (MapsInitializer.a()) {
            mabVar = MapsAdvUtil.containsMapsBasic() ? new mab(this) : new maa(this);
        } else {
            LogM.e("MapFragment", "MapsInitializer is not initialized.");
            mabVar = null;
        }
        this.f34458b = mabVar;
    }

    private static void a(boolean z5) {
        f34457a = z5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean b() {
        return f34457a;
    }

    public static MapFragment newInstance() {
        return new MapFragment();
    }

    public void getMapAsync(OnMapReadyCallback onMapReadyCallback) {
        LogM.d("MapFragment", "getMapAsync: ");
        mac macVar = this.f34458b;
        if (macVar != null) {
            macVar.a(onMapReadyCallback);
        }
    }

    @Override // android.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        if (bundle != null) {
            bundle.setClassLoader(MapFragment.class.getClassLoader());
        }
        super.onActivityCreated(bundle);
    }

    @Override // android.app.Fragment
    public void onAttach(Activity activity) {
        LogM.d("MapFragment", "onAttach: ");
        mac macVar = this.f34458b;
        if (macVar != null) {
            macVar.a(activity);
        }
        super.onAttach(activity);
    }

    @Override // android.app.Fragment
    public void onCreate(Bundle bundle) {
        LogM.d("MapFragment", "onCreate: ");
        super.onCreate(bundle);
        if (this.f34458b == null) {
            LogM.e("MapFragment", "MapsInitializer is not initialized.");
            return;
        }
        a(true);
        if (MapsAdvUtil.containsMapsBasic()) {
            com.huawei.hms.maps.common.util.maa.a(getActivity());
            AuthClient.getInstance().startAuth(getActivity());
        }
        com.huawei.hms.maps.internal.mab.e(getActivity());
        com.huawei.hms.maps.internal.mab.b(true);
        this.f34458b.onCreate(bundle);
    }

    @Override // android.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        LogM.d("MapFragment", "onCreateView: ");
        if (this.f34458b == null) {
            LogM.e("MapFragment", "MapsInitializer is not initialized.");
            return new View(getActivity());
        }
        if (MapClientIdentify.getMapAuthStartTime() == 0) {
            MapClientIdentify.setMapAuthStartTime(System.currentTimeMillis());
        }
        View onCreateView = this.f34458b.onCreateView(layoutInflater, viewGroup, bundle);
        onCreateView.setBackground(new mae().a(onCreateView));
        onCreateView.setClickable(true);
        return onCreateView;
    }

    @Override // android.app.Fragment
    public void onDestroy() {
        LogM.d("MapFragment", "onDestroy: ");
        mac macVar = this.f34458b;
        if (macVar != null) {
            macVar.onDestroy();
        }
        HmsUtil.setRepeatFlag(true);
        super.onDestroy();
    }

    @Override // android.app.Fragment
    public void onDestroyView() {
        mac macVar = this.f34458b;
        if (macVar != null) {
            macVar.onDestroyView();
        }
        super.onDestroyView();
    }

    public final void onEnterAmbient(Bundle bundle) {
        LogM.d("MapFragment", "onEnterAmbient: ");
    }

    public final void onExitAmbient() {
        LogM.d("MapFragment", "onExitAmbient: ");
    }

    @Override // android.app.Fragment
    public void onInflate(Activity activity, AttributeSet attributeSet, Bundle bundle) {
        LogM.d("MapFragment", "onInflate: ");
        if (this.f34458b == null) {
            super.onInflate(activity, attributeSet, bundle);
            return;
        }
        MapClientIdentify.setMapAuthStartTime(System.currentTimeMillis());
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitAll().build());
        try {
            HuaweiMapOptions createFromAttributes = HuaweiMapOptions.createFromAttributes(activity, attributeSet);
            super.onInflate(activity, attributeSet, bundle);
            Bundle bundle2 = new Bundle();
            bundle2.putParcelable("HuaweiMapOptions", createFromAttributes);
            if (getArguments() == null) {
                setArguments(bundle2);
            }
            this.f34458b.a(activity);
            this.f34458b.onInflate(activity, bundle2, bundle);
            StrictMode.setThreadPolicy(threadPolicy);
        } catch (Throwable th2) {
            StrictMode.setThreadPolicy(threadPolicy);
            throw th2;
        }
    }

    @Override // android.app.Fragment, android.content.ComponentCallbacks
    public void onLowMemory() {
        LogM.d("MapFragment", "onLowMemory: ");
        mac macVar = this.f34458b;
        if (macVar != null) {
            macVar.onLowMemory();
        }
        super.onLowMemory();
    }

    @Override // android.app.Fragment
    public void onPause() {
        LogM.d("MapFragment", "onPause: ");
        mac macVar = this.f34458b;
        if (macVar != null) {
            macVar.onPause();
        }
        super.onPause();
    }

    @Override // android.app.Fragment
    public void onResume() {
        super.onResume();
        a(false);
        mac macVar = this.f34458b;
        if (macVar != null) {
            macVar.onResume();
        }
    }

    @Override // android.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        LogM.d("MapFragment", "onSaveInstanceState: ");
        if (bundle != null) {
            bundle.setClassLoader(MapFragment.class.getClassLoader());
            super.onSaveInstanceState(bundle);
            mac macVar = this.f34458b;
            if (macVar != null) {
                macVar.onSaveInstanceState(bundle);
            }
        }
    }

    @Override // android.app.Fragment
    public void onStart() {
        super.onStart();
        mac macVar = this.f34458b;
        if (macVar != null) {
            macVar.onStart();
        }
    }

    @Override // android.app.Fragment
    public void onStop() {
        mac macVar = this.f34458b;
        if (macVar != null) {
            macVar.onStop();
        }
        super.onStop();
    }

    @Override // android.app.Fragment
    public void setArguments(Bundle bundle) {
        super.setArguments(bundle);
    }

    public static MapFragment newInstance(HuaweiMapOptions huaweiMapOptions) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("HuaweiMapOptions", huaweiMapOptions);
        MapFragment mapFragment = new MapFragment();
        mapFragment.setArguments(bundle);
        return mapFragment;
    }
}
