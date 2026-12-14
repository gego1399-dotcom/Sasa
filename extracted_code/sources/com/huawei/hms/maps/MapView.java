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
import android.widget.FrameLayout;
import com.huawei.hms.common.Preconditions;
import com.huawei.hms.feature.dynamic.ObjectWrapper;
import com.huawei.hms.feature.dynamic.OnDelegateCreatedListener;
import com.huawei.hms.maps.auth.AuthClient;
import com.huawei.hms.maps.internal.HmsUtil;
import com.huawei.hms.maps.internal.ICreator;
import com.huawei.hms.maps.internal.IHuaweiMapDelegate;
import com.huawei.hms.maps.internal.IMapViewDelegate;
import com.huawei.hms.maps.internal.IOnMapReadyCallback;
import com.huawei.hms.maps.model.RuntimeRemoteException;
import com.huawei.hms.maps.provider.inhuawei.MapViewDelegate;
import com.huawei.hms.maps.utils.LogM;
import com.huawei.hms.maps.utils.MapClientUtil;
import com.huawei.hms.maps.utils.MapsAdvUtil;
import com.shakebugs.shake.internal.domain.models.SystemEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes4.dex */
public class MapView extends FrameLayout {

    /* renamed from: a, reason: collision with root package name */
    protected MapLifecycleDelegate f34474a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f34475b;

    public static class maa extends com.huawei.hms.maps.maa<mab> implements MapLifecycleDelegate {

        /* renamed from: a, reason: collision with root package name */
        private final ViewGroup f34476a;

        /* renamed from: b, reason: collision with root package name */
        private final Context f34477b;

        /* renamed from: c, reason: collision with root package name */
        private OnDelegateCreatedListener<mab> f34478c;

        /* renamed from: d, reason: collision with root package name */
        private final HuaweiMapOptions f34479d;

        /* renamed from: e, reason: collision with root package name */
        private final List<OnMapReadyCallback> f34480e = new ArrayList();

        /* renamed from: f, reason: collision with root package name */
        private boolean f34481f = false;

        public maa(ViewGroup viewGroup, Context context, HuaweiMapOptions huaweiMapOptions) {
            this.f34476a = viewGroup;
            this.f34477b = context;
            this.f34479d = huaweiMapOptions;
        }

        public IMapViewDelegate a(ICreator iCreator, Context context, HuaweiMapOptions huaweiMapOptions) {
            if (MapsAdvUtil.containsMapsBasic()) {
                return new MapViewDelegate(context, huaweiMapOptions);
            }
            try {
                LogM.i("MapView", "createDelegate: createMapViewDelegateRemote");
                return iCreator.newMapViewDelegate(ObjectWrapper.wrap(context), huaweiMapOptions);
            } catch (RemoteException e10) {
                throw new RuntimeRemoteException(e10);
            }
        }

        @Override // com.huawei.hms.feature.dynamic.DeferredLifecycleHelper
        public void createDelegate(OnDelegateCreatedListener<mab> onDelegateCreatedListener) {
            com.huawei.hms.maps.common.util.maa.a(this.f34477b);
            this.f34478c = onDelegateCreatedListener;
            if (onDelegateCreatedListener == null || getDelegate() != 0) {
                LogM.e("MapView", "createDelegate: onDelegateCreatedListener = " + onDelegateCreatedListener + "; getDelegate = " + getDelegate());
                return;
            }
            MapsInitializer.initialize(this.f34477b);
            int isHmsAvailable = HmsUtil.isHmsAvailable(this.f34477b);
            if (isHmsAvailable != 0) {
                LogM.e("MapView", "not load map hmsState = " + isHmsAvailable);
                return;
            }
            MapClientIdentify.initApiKey(this.f34477b);
            if (TextUtils.isEmpty(MapClientIdentify.getAppId())) {
                MapClientIdentify.setAppId(MapClientUtil.getAppId(this.f34477b));
            }
            ICreator a2 = com.huawei.hms.maps.internal.mab.a(this.f34477b);
            if (a2 == null) {
                LogM.e("MapView", "createDelegate: creator == null");
                a(this.f34477b);
            } else {
                LogM.e("MapView", "createDelegate: innerCreateDelegate creator = " + a2);
                a(a2);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.huawei.hms.maps.MapLifecycleDelegate
        public final void getMapAsync(OnMapReadyCallback onMapReadyCallback) {
            LogM.i("MapView", "getMapAsync: getDelegate = " + getDelegate());
            if (getDelegate() != 0) {
                ((mab) getDelegate()).getMapAsync(onMapReadyCallback);
                return;
            }
            this.f34480e.add(onMapReadyCallback);
            LogM.i("MapView", "getMapAsync: mapReadyCallbacks.size = " + this.f34480e.size());
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.huawei.hms.maps.maa
        public void a(ICreator iCreator) {
            LogM.i("MapView", "createDelegate: initDelegateFlag = " + this.f34481f);
            if (this.f34481f) {
                return;
            }
            this.f34481f = true;
            try {
                MapClientIdentify mapClientIdentify = new MapClientIdentify();
                Context d7 = com.huawei.hms.maps.internal.mab.d(this.f34477b);
                iCreator.initAppContext(ObjectWrapper.wrap(this.f34477b));
                mapClientIdentify.regestIdentity(this.f34477b, iCreator);
                IMapViewDelegate a2 = d7 != null ? a(iCreator, d7, this.f34479d) : null;
                if (a2 == null) {
                    LogM.w("MapView", "createDelegate: mapReadyCallbacks: mapViewDelegate is null");
                    this.f34481f = false;
                    return;
                }
                LogM.i("MapView", "createDelegate: sdk MapView constructor mIMapViewDelegate:" + a2);
                a2.setActivity(ObjectWrapper.wrap(this.f34477b));
                OnDelegateCreatedListener<mab> onDelegateCreatedListener = this.f34478c;
                if (onDelegateCreatedListener != null) {
                    onDelegateCreatedListener.onDelegateCreated(new mab(this.f34476a, this.f34477b, a2));
                }
                LogM.i("MapView", "createDelegate: mapReadyCallbacks.size = " + this.f34480e.size());
                Iterator<OnMapReadyCallback> it = this.f34480e.iterator();
                while (it.hasNext()) {
                    ((mab) getDelegate()).getMapAsync(it.next());
                }
                this.f34480e.clear();
            } catch (RemoteException e10) {
                throw new RuntimeRemoteException(e10);
            }
        }
    }

    public static class mab extends com.huawei.hms.maps.mab implements MapLifecycleDelegate {

        /* renamed from: a, reason: collision with root package name */
        private ViewGroup f34482a;

        /* renamed from: b, reason: collision with root package name */
        private IMapViewDelegate f34483b;

        /* renamed from: c, reason: collision with root package name */
        private View f34484c;

        /* renamed from: d, reason: collision with root package name */
        private boolean f34485d = false;

        /* renamed from: e, reason: collision with root package name */
        private Context f34486e;

        public mab(ViewGroup viewGroup, Context context, IMapViewDelegate iMapViewDelegate) {
            this.f34482a = (ViewGroup) Preconditions.checkNotNull(viewGroup);
            this.f34483b = (IMapViewDelegate) Preconditions.checkNotNull(iMapViewDelegate);
            this.f34486e = context;
            MapsInitializer.initialize(context);
        }

        @Override // com.huawei.hms.maps.MapLifecycleDelegate
        public void getMapAsync(final OnMapReadyCallback onMapReadyCallback) {
            try {
                this.f34483b.getMapAsync(new IOnMapReadyCallback.Stub() { // from class: com.huawei.hms.maps.MapView.mab.1
                    @Override // com.huawei.hms.maps.internal.IOnMapReadyCallback
                    public void onMapReady(IHuaweiMapDelegate iHuaweiMapDelegate) {
                        if (onMapReadyCallback != null) {
                            LogM.i("MapView", "onMapReady: mapReadyCallback is not null");
                            if (MapsAdvUtil.containsMapsAdvance()) {
                                LogM.i("MapView", "onMapReady: fullsdk ");
                                onMapReadyCallback.onMapReady(mab.this.a((com.huawei.hms.maps.provider.inhuawei.IHuaweiMapDelegate) iHuaweiMapDelegate));
                            } else {
                                onMapReadyCallback.onMapReady(new HuaweiMap(iHuaweiMapDelegate));
                            }
                        } else {
                            LogM.w("MapView", "onMapReady: mapReadyCallback is null");
                        }
                        if (mab.this.f34482a != null) {
                            mab.this.f34482a.setBackground(null);
                        }
                    }
                });
            } catch (RemoteException e10) {
                throw new RuntimeRemoteException(e10);
            }
        }

        @Override // com.huawei.hms.feature.dynamic.LifecycleDelegate
        public void onCreate(Bundle bundle) {
            try {
                this.f34483b.onCreate(com.huawei.hms.maps.internal.mac.a(bundle));
                this.f34483b.setActivity(ObjectWrapper.wrap(this.f34486e));
                this.f34484c = !MapsAdvUtil.containsMapsBasic() ? (View) ObjectWrapper.unwrap(this.f34483b.getView()) : this.f34483b.getMapView();
                this.f34482a.removeAllViews();
                this.f34482a.addView(this.f34484c);
            } catch (RemoteException e10) {
                throw new RuntimeRemoteException(e10);
            }
        }

        @Override // com.huawei.hms.feature.dynamic.LifecycleDelegate
        public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
            throw new UnsupportedOperationException("onCreateView prohibited on MapViewDelegate");
        }

        @Override // com.huawei.hms.feature.dynamic.LifecycleDelegate
        public void onDestroy() {
            try {
                this.f34483b.onDestroy();
                if (this.f34485d) {
                    return;
                }
                a();
                LogM.d("MapView", this.f34485d ? "clearResource in onDestroy method" : "onDestroy: execute clearResource in onDestroy method, but activity is  running");
            } catch (RemoteException e10) {
                throw new RuntimeRemoteException(e10);
            }
        }

        @Override // com.huawei.hms.feature.dynamic.LifecycleDelegate
        public void onDestroyView() {
            throw new UnsupportedOperationException("onDestroyView prohibited on MapViewDelegate");
        }

        @Override // com.huawei.hms.feature.dynamic.LifecycleDelegate
        public final void onInflate(Activity activity, Bundle bundle, Bundle bundle2) {
            throw new UnsupportedOperationException("onInflate prohibited on MapViewDelegate");
        }

        @Override // com.huawei.hms.feature.dynamic.LifecycleDelegate
        public void onLowMemory() {
            try {
                this.f34483b.onLowMemory();
            } catch (RemoteException e10) {
                throw new RuntimeRemoteException(e10);
            }
        }

        @Override // com.huawei.hms.feature.dynamic.LifecycleDelegate
        public void onPause() {
            try {
                LogM.d("MapView", "MapView:onResume");
                this.f34483b.onPause();
                if (MapClientIdentify.getAppContext() instanceof Activity) {
                    a();
                    if (this.f34485d) {
                        LogM.d("MapView", "clearResource in onPause method");
                    }
                }
            } catch (RemoteException e10) {
                throw new RuntimeRemoteException(e10);
            }
        }

        @Override // com.huawei.hms.feature.dynamic.LifecycleDelegate
        public void onResume() {
            try {
                LogM.d("MapView", "MapView:onResume");
                this.f34483b.onResume();
            } catch (RemoteException e10) {
                throw new RuntimeRemoteException(e10);
            }
        }

        @Override // com.huawei.hms.feature.dynamic.LifecycleDelegate
        public void onSaveInstanceState(Bundle bundle) {
            try {
                this.f34483b.onSaveInstanceState(com.huawei.hms.maps.internal.mac.a(bundle));
            } catch (RemoteException e10) {
                throw new RuntimeRemoteException(e10);
            }
        }

        @Override // com.huawei.hms.feature.dynamic.LifecycleDelegate
        public void onStart() {
            try {
                this.f34483b.onStart();
            } catch (RemoteException e10) {
                throw new RuntimeRemoteException(e10);
            }
        }

        @Override // com.huawei.hms.feature.dynamic.LifecycleDelegate
        public void onStop() {
            try {
                this.f34483b.onStop();
            } catch (RemoteException e10) {
                throw new RuntimeRemoteException(e10);
            }
        }

        private void a() {
            Activity findActivity = HmsUtil.findActivity(MapClientIdentify.getAppContext());
            if (findActivity == null || !findActivity.isFinishing()) {
                return;
            }
            MapsInitializer.initialize(null);
            MapClientIdentify.setAppContext(null);
            com.huawei.hms.maps.internal.mab.a();
            this.f34485d = true;
        }
    }

    public MapView(Context context) {
        this(context, (AttributeSet) null, 0);
    }

    private void a(Context context, HuaweiMapOptions huaweiMapOptions) {
        MapLifecycleDelegate maaVar;
        LogM.d("MapView", "initMapView: ");
        if (!MapsInitializer.a()) {
            LogM.e("MapView", "MapsInitializer is not initialized.");
            this.f34474a = null;
            return;
        }
        if (MapClientIdentify.getMapAuthStartTime() == 0) {
            MapClientIdentify.setMapAuthStartTime(System.currentTimeMillis());
        }
        if (!this.f34475b) {
            if (MapsAdvUtil.containsMapsBasic()) {
                com.huawei.hms.maps.common.util.maa.a(context);
                AuthClient.getInstance().startAuth(context);
                maaVar = new mab(this, context, new MapViewDelegate(context, huaweiMapOptions));
            } else {
                maaVar = new maa(this, context, huaweiMapOptions);
            }
            this.f34474a = maaVar;
        }
        setClickable(true);
        setBackground(new mae().a(this));
    }

    public void getMapAsync(OnMapReadyCallback onMapReadyCallback) {
        LogM.d("MapView", "getMapAsync: ");
        MapLifecycleDelegate mapLifecycleDelegate = this.f34474a;
        if (mapLifecycleDelegate != null) {
            mapLifecycleDelegate.getMapAsync(onMapReadyCallback);
        }
    }

    public void onCreate(Bundle bundle) {
        if (this.f34474a == null) {
            LogM.e("MapView", "MapsInitializer is not initialized.");
            return;
        }
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitAll().build());
        MapClientIdentify.setMapAuthStartTime(System.currentTimeMillis());
        com.huawei.hms.maps.internal.mab.e(getContext());
        com.huawei.hms.maps.internal.mab.b(true);
        try {
            this.f34474a.onCreate(bundle);
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public void onDestroy() {
        MapLifecycleDelegate mapLifecycleDelegate = this.f34474a;
        if (mapLifecycleDelegate != null) {
            mapLifecycleDelegate.onDestroy();
        }
        HmsUtil.setRepeatFlag(true);
    }

    public final void onEnterAmbient(Bundle bundle) {
        LogM.d("MapView", "onEnterAmbient");
    }

    public final void onExitAmbient() {
        LogM.d("MapView", "onExitAmbient");
    }

    public final void onLowMemory() {
        MapLifecycleDelegate mapLifecycleDelegate = this.f34474a;
        if (mapLifecycleDelegate != null) {
            mapLifecycleDelegate.onLowMemory();
        }
    }

    public void onPause() {
        LogM.d("MapView", SystemEvent.STATE_BACKGROUND);
        MapLifecycleDelegate mapLifecycleDelegate = this.f34474a;
        if (mapLifecycleDelegate != null) {
            mapLifecycleDelegate.onPause();
        }
    }

    public void onResume() {
        MapLifecycleDelegate mapLifecycleDelegate = this.f34474a;
        if (mapLifecycleDelegate != null) {
            mapLifecycleDelegate.onResume();
        }
    }

    public void onSaveInstanceState(Bundle bundle) {
        MapLifecycleDelegate mapLifecycleDelegate = this.f34474a;
        if (mapLifecycleDelegate != null) {
            mapLifecycleDelegate.onSaveInstanceState(bundle);
        }
    }

    public void onStart() {
        MapLifecycleDelegate mapLifecycleDelegate = this.f34474a;
        if (mapLifecycleDelegate != null) {
            mapLifecycleDelegate.onStart();
        }
    }

    public void onStop() {
        MapLifecycleDelegate mapLifecycleDelegate = this.f34474a;
        if (mapLifecycleDelegate != null) {
            mapLifecycleDelegate.onStop();
        }
    }

    public MapView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MapView(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, false);
    }

    public MapView(Context context, AttributeSet attributeSet, int i10, boolean z5) {
        super(context, attributeSet, i10);
        this.f34475b = z5;
        a(context, attributeSet != null ? HuaweiMapOptions.createFromAttributes(context, attributeSet) : null);
    }

    public MapView(Context context, HuaweiMapOptions huaweiMapOptions) {
        this(context, huaweiMapOptions, false);
    }

    public MapView(Context context, HuaweiMapOptions huaweiMapOptions, boolean z5) {
        super(context);
        this.f34475b = z5;
        a(context, huaweiMapOptions);
    }
}
