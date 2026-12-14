package com.huawei.hms.maps;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.StrictMode;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.I;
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
import io.sentry.SentryEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes4.dex */
public class SupportMapFragment extends I {

    /* renamed from: a, reason: collision with root package name */
    private static boolean f34502a = false;

    /* renamed from: b, reason: collision with root package name */
    private final mac f34503b;

    public static class maa extends com.huawei.hms.maps.maa<mab> implements mac {

        /* renamed from: a, reason: collision with root package name */
        private final I f34504a;

        /* renamed from: c, reason: collision with root package name */
        private OnDelegateCreatedListener<mab> f34506c;

        /* renamed from: d, reason: collision with root package name */
        private Activity f34507d;

        /* renamed from: e, reason: collision with root package name */
        private HuaweiMapOptions f34508e;

        /* renamed from: f, reason: collision with root package name */
        private boolean f34509f;

        /* renamed from: b, reason: collision with root package name */
        private final List<OnMapReadyCallback> f34505b = new ArrayList();

        /* renamed from: g, reason: collision with root package name */
        private boolean f34510g = false;

        public maa(I i10) {
            this.f34504a = i10;
        }

        private boolean b() {
            return this.f34507d == null || this.f34506c == null || getDelegate() != 0;
        }

        private void c() {
            if (b()) {
                return;
            }
            com.huawei.hms.maps.common.util.maa.a(this.f34507d.getApplicationContext());
            MapsInitializer.initialize(this.f34507d);
            int isHmsAvailable = HmsUtil.isHmsAvailable(this.f34507d);
            if (isHmsAvailable != 0) {
                LogM.e("SupportMapFragment", "not load map hmsState = " + isHmsAvailable);
                return;
            }
            MapClientIdentify.initApiKey(this.f34507d.getApplicationContext());
            if (TextUtils.isEmpty(MapClientIdentify.getAppId())) {
                MapClientIdentify.setAppId(MapClientUtil.getAppId(this.f34507d.getApplicationContext()));
            }
            Bundle arguments = this.f34504a.getArguments();
            if (arguments != null && arguments.containsKey("HuaweiMapOptions")) {
                this.f34508e = (HuaweiMapOptions) arguments.getParcelable("HuaweiMapOptions");
            }
            ICreator a2 = com.huawei.hms.maps.internal.mab.a(this.f34507d);
            if (a2 == null) {
                a((Context) this.f34507d);
            } else {
                a(a2);
            }
        }

        public IMapFragmentDelegate a(ICreator iCreator, Context context, HuaweiMapOptions huaweiMapOptions) {
            try {
                return this.f34509f ? iCreator.newTextureMapFragmentDelegate(ObjectWrapper.wrap(context), huaweiMapOptions) : iCreator.newMapFragmentDelegate(ObjectWrapper.wrap(context), huaweiMapOptions);
            } catch (RemoteException e10) {
                throw new RuntimeRemoteException(e10);
            }
        }

        @Override // com.huawei.hms.feature.dynamic.DeferredLifecycleHelper
        public final void createDelegate(OnDelegateCreatedListener<mab> onDelegateCreatedListener) {
            if (SupportMapFragment.b()) {
                return;
            }
            this.f34506c = onDelegateCreatedListener;
            StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
            StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitAll().build());
            try {
                c();
            } finally {
                StrictMode.setThreadPolicy(threadPolicy);
            }
        }

        public maa(I i10, boolean z5) {
            this.f34504a = i10;
            this.f34509f = z5;
        }

        @Override // com.huawei.hms.maps.mac
        public void a(Activity activity) {
            this.f34507d = activity;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.huawei.hms.maps.mac
        public final void a(OnMapReadyCallback onMapReadyCallback) {
            if (getDelegate() != 0) {
                ((mab) getDelegate()).a(onMapReadyCallback);
            } else {
                this.f34505b.add(onMapReadyCallback);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.huawei.hms.maps.maa
        public void a(ICreator iCreator) {
            LogM.i("SupportMapFragment", "initDelegate: initDelegateFlag = " + this.f34510g);
            if (this.f34510g) {
                return;
            }
            this.f34510g = true;
            try {
                MapClientIdentify mapClientIdentify = new MapClientIdentify();
                Context d7 = com.huawei.hms.maps.internal.mab.d(this.f34507d);
                iCreator.initAppContext(ObjectWrapper.wrap(this.f34507d));
                mapClientIdentify.regestIdentity(this.f34507d, iCreator);
                IMapFragmentDelegate a2 = d7 != null ? a(iCreator, d7, this.f34508e) : null;
                if (a2 == null) {
                    LogM.w("SupportMapFragment", "innerCreateDelegate: supportMapFragmentDelegate is null");
                    this.f34510g = false;
                    return;
                }
                a2.onAttach(ObjectWrapper.wrap(this.f34507d));
                OnDelegateCreatedListener<mab> onDelegateCreatedListener = this.f34506c;
                if (onDelegateCreatedListener != null) {
                    onDelegateCreatedListener.onDelegateCreated(new mab(this.f34504a, a2, this.f34507d));
                }
                Iterator<OnMapReadyCallback> it = this.f34505b.iterator();
                while (it.hasNext()) {
                    ((mab) getDelegate()).a(it.next());
                }
                this.f34505b.clear();
            } catch (RemoteException e10) {
                throw new RuntimeRemoteException(e10);
            }
        }
    }

    public static class mab extends com.huawei.hms.maps.mab implements mac {

        /* renamed from: a, reason: collision with root package name */
        private final I f34511a;

        /* renamed from: b, reason: collision with root package name */
        private IMapFragmentDelegate f34512b;

        /* renamed from: c, reason: collision with root package name */
        private Activity f34513c;

        /* renamed from: d, reason: collision with root package name */
        private boolean f34514d;

        /* renamed from: e, reason: collision with root package name */
        private boolean f34515e;

        /* renamed from: f, reason: collision with root package name */
        private HuaweiMapOptions f34516f;

        /* renamed from: g, reason: collision with root package name */
        private final List<OnMapReadyCallback> f34517g;

        public mab(I i10, IMapFragmentDelegate iMapFragmentDelegate, Activity activity) {
            this.f34514d = false;
            this.f34515e = false;
            this.f34517g = new ArrayList();
            this.f34512b = (IMapFragmentDelegate) Preconditions.checkNotNull(iMapFragmentDelegate);
            this.f34511a = (I) Preconditions.checkNotNull(i10);
            this.f34513c = activity;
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
                Bundle arguments = this.f34511a.getArguments();
                if (arguments != null && arguments.containsKey("HuaweiMapOptions")) {
                    HuaweiMapOptions huaweiMapOptions = (HuaweiMapOptions) arguments.getParcelable("HuaweiMapOptions");
                    this.f34516f = huaweiMapOptions;
                    com.huawei.hms.maps.internal.mac.a(a2, "HuaweiMapOptions", huaweiMapOptions);
                }
                if (MapsAdvUtil.containsMapsBasic()) {
                    a();
                }
                this.f34512b.onCreate(a2);
            } catch (RemoteException e10) {
                throw new RuntimeRemoteException(e10);
            }
        }

        @Override // com.huawei.hms.feature.dynamic.LifecycleDelegate
        public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
            return mad.a(this.f34513c, this.f34512b, layoutInflater, viewGroup, bundle);
        }

        @Override // com.huawei.hms.feature.dynamic.LifecycleDelegate
        public final void onDestroy() {
            try {
                this.f34512b.onDestroy();
                if (this.f34514d) {
                    return;
                }
                Activity activity = this.f34513c;
                if (activity == null || !activity.isFinishing()) {
                    LogM.d("SupportMapFragment", "onDestroy: execute clearResource in onDestroy method, but activity is  running");
                } else {
                    LogM.d("SupportMapFragment", "clearResource in onDestroy method");
                    b();
                }
            } catch (RemoteException e10) {
                throw new RuntimeRemoteException(e10);
            }
        }

        @Override // com.huawei.hms.feature.dynamic.LifecycleDelegate
        public final void onDestroyView() {
            try {
                this.f34512b.onDestroyView();
            } catch (RemoteException e10) {
                throw new RuntimeRemoteException(e10);
            }
        }

        @Override // com.huawei.hms.feature.dynamic.LifecycleDelegate
        public final void onInflate(Activity activity, Bundle bundle, Bundle bundle2) {
            if (bundle == null) {
                LogM.e("SupportMapFragment", "onInflate Bundle is null!");
                return;
            }
            this.f34516f = (HuaweiMapOptions) bundle.getParcelable("HuaweiMapOptions");
            try {
                if (MapsAdvUtil.containsMapsBasic()) {
                    a();
                }
                this.f34512b.onInflate(ObjectWrapper.wrap(activity), this.f34516f, com.huawei.hms.maps.internal.mac.a(bundle2));
            } catch (RemoteException e10) {
                throw new RuntimeRemoteException(e10);
            }
        }

        @Override // com.huawei.hms.feature.dynamic.LifecycleDelegate
        public final void onLowMemory() {
            try {
                this.f34512b.onLowMemory();
            } catch (RemoteException e10) {
                throw new RuntimeRemoteException(e10);
            }
        }

        @Override // com.huawei.hms.feature.dynamic.LifecycleDelegate
        public final void onPause() {
            try {
                this.f34512b.onPause();
                Activity activity = this.f34513c;
                if (activity == null || !activity.isFinishing()) {
                    return;
                }
                LogM.d("SupportMapFragment", "clearResource in onPause method");
                b();
                this.f34514d = true;
            } catch (RemoteException e10) {
                throw new RuntimeRemoteException(e10);
            }
        }

        @Override // com.huawei.hms.feature.dynamic.LifecycleDelegate
        public final void onResume() {
            try {
                this.f34512b.onResume();
            } catch (RemoteException e10) {
                throw new RuntimeRemoteException(e10);
            }
        }

        @Override // com.huawei.hms.feature.dynamic.LifecycleDelegate
        public final void onSaveInstanceState(Bundle bundle) {
            try {
                this.f34512b.onSaveInstanceState(com.huawei.hms.maps.internal.mac.a(bundle));
            } catch (RemoteException e10) {
                throw new RuntimeRemoteException(e10);
            }
        }

        @Override // com.huawei.hms.feature.dynamic.LifecycleDelegate
        public final void onStart() {
            try {
                this.f34512b.onStart();
            } catch (RemoteException e10) {
                throw new RuntimeRemoteException(e10);
            }
        }

        @Override // com.huawei.hms.feature.dynamic.LifecycleDelegate
        public final void onStop() {
            try {
                this.f34512b.onStop();
            } catch (RemoteException e10) {
                throw new RuntimeRemoteException(e10);
            }
        }

        public mab(I i10, boolean z5) {
            this.f34514d = false;
            this.f34515e = false;
            this.f34517g = new ArrayList();
            this.f34515e = z5;
            this.f34511a = (I) Preconditions.checkNotNull(i10);
        }

        private void a() {
            MapsInitializer.initialize(this.f34513c);
            MapFragmentDelegate mapFragmentDelegate = new MapFragmentDelegate(this.f34513c, this.f34516f, this.f34515e);
            this.f34512b = mapFragmentDelegate;
            try {
                mapFragmentDelegate.onAttach(ObjectWrapper.wrap(this.f34513c));
            } catch (RemoteException unused) {
                LogM.w("SupportMapFragment", SentryEvent.JsonKeys.EXCEPTION);
            }
            Iterator<OnMapReadyCallback> it = this.f34517g.iterator();
            while (it.hasNext()) {
                a(it.next());
            }
            this.f34517g.clear();
        }

        @Override // com.huawei.hms.maps.mac
        public void a(Activity activity) {
            this.f34513c = activity;
        }

        @Override // com.huawei.hms.maps.mac
        public final void a(final OnMapReadyCallback onMapReadyCallback) {
            IMapFragmentDelegate iMapFragmentDelegate = this.f34512b;
            if (iMapFragmentDelegate == null) {
                this.f34517g.add(onMapReadyCallback);
                return;
            }
            try {
                iMapFragmentDelegate.getMapAsync(new IOnMapReadyCallback.Stub() { // from class: com.huawei.hms.maps.SupportMapFragment.mab.1
                    @Override // com.huawei.hms.maps.internal.IOnMapReadyCallback
                    public void onMapReady(IHuaweiMapDelegate iHuaweiMapDelegate) {
                        if (onMapReadyCallback != null) {
                            LogM.i("SupportMapFragment", "onMapReady: mapReadyCallback is not null");
                            if (MapsAdvUtil.containsMapsAdvance()) {
                                LogM.i("SupportMapFragment", "onMapReady: fullsdk ");
                                onMapReadyCallback.onMapReady(mab.this.a((com.huawei.hms.maps.provider.inhuawei.IHuaweiMapDelegate) iHuaweiMapDelegate));
                            } else {
                                onMapReadyCallback.onMapReady(new HuaweiMap(iHuaweiMapDelegate));
                            }
                        } else {
                            LogM.w("SupportMapFragment", "onMapReady: mapReadyCallback is null");
                        }
                        if (mab.this.f34511a.getView() != null) {
                            mab.this.f34511a.getView().setBackground(null);
                        }
                    }
                });
            } catch (RemoteException e10) {
                throw new RuntimeRemoteException(e10);
            }
        }
    }

    public SupportMapFragment() {
        mac mabVar;
        if (MapsInitializer.a()) {
            mabVar = MapsAdvUtil.containsMapsBasic() ? new mab(this, false) : new maa(this);
        } else {
            LogM.e("SupportMapFragment", "MapsInitializer is not initialized.");
            mabVar = null;
        }
        this.f34503b = mabVar;
    }

    private static void a(boolean z5) {
        f34502a = z5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean b() {
        return f34502a;
    }

    public static SupportMapFragment newInstance() {
        return new SupportMapFragment();
    }

    public void getMapAsync(OnMapReadyCallback onMapReadyCallback) {
        LogM.d("SupportMapFragment", "getMapAsync: ");
        mac macVar = this.f34503b;
        if (macVar != null) {
            macVar.a(onMapReadyCallback);
        }
    }

    @Override // androidx.fragment.app.I
    public void onActivityCreated(Bundle bundle) {
        if (bundle != null) {
            bundle.setClassLoader(SupportMapFragment.class.getClassLoader());
        }
        super.onActivityCreated(bundle);
    }

    @Override // androidx.fragment.app.I
    public void onAttach(Activity activity) {
        LogM.d("SupportMapFragment", "onAttach");
        super.onAttach(activity);
        mac macVar = this.f34503b;
        if (macVar != null) {
            macVar.a(activity);
        }
    }

    @Override // androidx.fragment.app.I
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (this.f34503b == null) {
            LogM.e("SupportMapFragment", "MapsInitializer is not initialized.");
            return;
        }
        a(true);
        com.huawei.hms.maps.internal.mab.e(getActivity());
        com.huawei.hms.maps.internal.mab.b(true);
        if (MapsAdvUtil.containsMapsBasic()) {
            com.huawei.hms.maps.common.util.maa.a(getActivity());
            AuthClient.getInstance().startAuth(getActivity());
        }
        this.f34503b.onCreate(bundle);
    }

    @Override // androidx.fragment.app.I
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        LogM.d("SupportMapFragment", "onCreateView: ");
        if (this.f34503b == null) {
            LogM.e("SupportMapFragment", "MapsInitializer is not initialized.");
            return new View(getActivity());
        }
        if (MapClientIdentify.getMapAuthStartTime() == 0) {
            MapClientIdentify.setMapAuthStartTime(System.currentTimeMillis());
        }
        View onCreateView = this.f34503b.onCreateView(layoutInflater, viewGroup, bundle);
        onCreateView.setBackground(new mae().a(onCreateView));
        onCreateView.setClickable(true);
        return onCreateView;
    }

    @Override // androidx.fragment.app.I
    public void onDestroy() {
        LogM.d("SupportMapFragment", "onDestroy");
        mac macVar = this.f34503b;
        if (macVar != null) {
            macVar.onDestroy();
        }
        HmsUtil.setRepeatFlag(true);
        super.onDestroy();
    }

    @Override // androidx.fragment.app.I
    public void onDestroyView() {
        LogM.d("SupportMapFragment", "onDestroyView");
        mac macVar = this.f34503b;
        if (macVar != null) {
            macVar.onDestroyView();
        }
        super.onDestroyView();
    }

    public final void onEnterAmbient(Bundle bundle) {
        LogM.d("SupportMapFragment", "onEnterAmbient: ");
    }

    public final void onExitAmbient() {
        LogM.d("SupportMapFragment", "onExitAmbient: ");
    }

    @Override // androidx.fragment.app.I
    public void onInflate(Activity activity, AttributeSet attributeSet, Bundle bundle) {
        LogM.d("SupportMapFragment", "onInflate");
        if (this.f34503b == null) {
            LogM.e("SupportMapFragment", "MapsInitializer is not initialized.");
            super.onInflate(activity, attributeSet, bundle);
            return;
        }
        MapClientIdentify.setMapAuthStartTime(System.currentTimeMillis());
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitAll().build());
        try {
            LogM.d("SupportMapFragment", "onInflate");
            super.onInflate(activity, attributeSet, bundle);
            HuaweiMapOptions createFromAttributes = HuaweiMapOptions.createFromAttributes(activity, attributeSet);
            Bundle bundle2 = new Bundle();
            bundle2.putParcelable("HuaweiMapOptions", createFromAttributes);
            if (getArguments() == null) {
                setArguments(bundle2);
            }
            this.f34503b.a(activity);
            this.f34503b.onInflate(activity, bundle2, bundle);
            StrictMode.setThreadPolicy(threadPolicy);
        } catch (Throwable th2) {
            StrictMode.setThreadPolicy(threadPolicy);
            throw th2;
        }
    }

    @Override // androidx.fragment.app.I, android.content.ComponentCallbacks
    public void onLowMemory() {
        LogM.d("SupportMapFragment", "onLowMemory");
        mac macVar = this.f34503b;
        if (macVar != null) {
            macVar.onLowMemory();
        }
        super.onLowMemory();
    }

    @Override // androidx.fragment.app.I
    public void onPause() {
        super.onPause();
        mac macVar = this.f34503b;
        if (macVar != null) {
            macVar.onPause();
        }
    }

    @Override // androidx.fragment.app.I
    public void onResume() {
        super.onResume();
        a(false);
        mac macVar = this.f34503b;
        if (macVar != null) {
            macVar.onResume();
        }
    }

    @Override // androidx.fragment.app.I
    public void onSaveInstanceState(Bundle bundle) {
        LogM.d("SupportMapFragment", "onSaveInstanceState");
        if (bundle != null) {
            bundle.setClassLoader(SupportMapFragment.class.getClassLoader());
            super.onSaveInstanceState(bundle);
            mac macVar = this.f34503b;
            if (macVar != null) {
                macVar.onSaveInstanceState(bundle);
            }
        }
    }

    @Override // androidx.fragment.app.I
    public void onStart() {
        super.onStart();
        mac macVar = this.f34503b;
        if (macVar != null) {
            macVar.onStart();
        }
    }

    @Override // androidx.fragment.app.I
    public void onStop() {
        mac macVar = this.f34503b;
        if (macVar != null) {
            macVar.onStop();
        }
        super.onStop();
    }

    @Override // androidx.fragment.app.I
    public void setArguments(Bundle bundle) {
        super.setArguments(bundle);
    }

    public static SupportMapFragment newInstance(HuaweiMapOptions huaweiMapOptions) {
        LogM.i("SupportMapFragment", "SupportMapFragment construct");
        SupportMapFragment supportMapFragment = new SupportMapFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("HuaweiMapOptions", huaweiMapOptions);
        supportMapFragment.setArguments(bundle);
        return supportMapFragment;
    }
}
