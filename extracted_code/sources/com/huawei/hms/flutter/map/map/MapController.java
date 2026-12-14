package com.huawei.hms.flutter.map.map;

import Ph.b;
import Sh.f;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.location.Location;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.InterfaceC1349x;
import androidx.lifecycle.r;
import com.huawei.hms.flutter.map.constants.Method;
import com.huawei.hms.flutter.map.constants.Param;
import com.huawei.hms.flutter.map.logger.HMSLogger;
import com.huawei.hms.flutter.map.utils.Convert;
import com.huawei.hms.flutter.map.utils.ToJson;
import com.huawei.hms.maps.HuaweiMap;
import com.huawei.hms.maps.HuaweiMapOptions;
import com.huawei.hms.maps.LocationSource;
import com.huawei.hms.maps.MapView;
import com.huawei.hms.maps.OnMapReadyCallback;
import com.huawei.hms.maps.UiSettings;
import com.huawei.hms.maps.model.BitmapDescriptor;
import com.huawei.hms.maps.model.LatLng;
import com.huawei.hms.maps.model.LatLngBounds;
import com.huawei.hms.maps.model.MyLocationStyle;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.common.d;
import io.flutter.plugin.platform.h;
import java.io.ByteArrayOutputStream;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes4.dex */
final class MapController implements MapMethods, d, OnMapReadyCallback, DefaultLifecycleObserver, Application.ActivityLifecycleCallbacks, h, b, LocationSource {
    private final int activityHashCode;
    private final AtomicInteger activityState;
    private Boolean allGesturesEnabled;
    private Integer clusterMarkerColor;
    private Integer clusterMarkerTextColor;
    private final float compactness;
    private final Context context;
    private HuaweiMap huaweiMap;
    private BitmapDescriptor iconDescriptor;
    private List<HashMap<String, Object>> initCircles;
    private List<HashMap<String, Object>> initGroundOverlays;
    private List<HashMap<String, Object>> initHeatMaps;
    private List<HashMap<String, Object>> initMarkers;
    private List<HashMap<String, Object>> initPolygons;
    private List<HashMap<String, Object>> initPolylines;
    private List<HashMap<String, Object>> initTileOverlays;
    private final r lifecycle;
    private LocationSource.OnLocationChangedListener locationChangedListener;
    private final HMSLogger logger;
    private int logoPosition;
    private final Application mApplication;
    private final MapListenerHandler mapListenerHandler;
    private MethodChannel.Result mapReadyResult;
    private final MapUtils mapUtils;
    private final MapView mapView;
    private final f messenger;
    private final MethodChannel methodChannel;
    private MyLocationStyle myLocationStyle;
    private Point pointToCenter;
    private boolean trackCameraPosition = false;
    private boolean myLocationEnabled = false;
    private boolean myLocationButtonEnabled = false;
    private boolean zoomControlsEnabled = true;
    private boolean trafficEnabled = false;
    private boolean buildingsEnabled = true;
    private boolean disposed = false;
    private boolean markersClustering = false;
    private boolean isScrollGesturesEnabledDuringRotateOrZoom = true;
    private boolean gestureScaleByMapCenter = false;
    private Rect padding = new Rect(0, 0, 0, 0);
    private Rect logoPadding = new Rect(0, 0, 0, 0);

    public MapController(int i10, Context context, Activity activity, AtomicInteger atomicInteger, f fVar, Application application, r rVar, int i11, HuaweiMapOptions huaweiMapOptions) {
        this.context = context;
        this.activityState = atomicInteger;
        this.mapView = new MapView(activity, huaweiMapOptions);
        float f6 = context.getResources().getDisplayMetrics().density;
        this.compactness = f6;
        this.messenger = fVar;
        MethodChannel methodChannel = new MethodChannel(fVar, j0.f.f(i10, "com.huawei.hms.flutter.map/map_"));
        this.methodChannel = methodChannel;
        methodChannel.b(this);
        this.mApplication = application;
        this.lifecycle = rVar;
        this.activityHashCode = i11;
        MapUtils mapUtils = new MapUtils(methodChannel, f6, application);
        this.mapUtils = mapUtils;
        this.mapListenerHandler = new MapListenerHandler(i10, mapUtils, methodChannel, application);
        this.logger = HMSLogger.getInstance(application);
    }

    private int getActivityHashCode() {
        return this.activityHashCode;
    }

    private Application getApplication() {
        return this.mApplication;
    }

    private Location getLocation(LatLng latLng) {
        Location location = new Location("Provider");
        location.setLatitude(latLng.latitude);
        location.setLongitude(latLng.longitude);
        location.setAccuracy(200.0f);
        return location;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onMethodCall$0(MethodChannel.Result result, Bitmap bitmap) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.PNG, 85, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        bitmap.recycle();
        result.success(byteArray);
    }

    private void updateMyLocationSettings() {
        if (MapLocation.hasLocationPermission(this.context)) {
            this.logger.startMethodExecutionTimer("MapController-setMyLocationEnabled");
            this.huaweiMap.setMyLocationEnabled(this.myLocationEnabled);
            this.logger.sendSingleEvent("MapController-setMyLocationEnabled");
            this.logger.startMethodExecutionTimer("MapController-setMyLocationButtonEnabled");
            this.huaweiMap.getUiSettings().setMyLocationButtonEnabled(this.myLocationButtonEnabled);
            this.logger.sendSingleEvent("MapController-setMyLocationButtonEnabled");
        }
    }

    @Override // com.huawei.hms.maps.LocationSource
    public void activate(LocationSource.OnLocationChangedListener onLocationChangedListener) {
        this.locationChangedListener = onLocationChangedListener;
    }

    @Override // com.huawei.hms.maps.LocationSource
    public void deactivate() {
        this.locationChangedListener = null;
    }

    @Override // io.flutter.plugin.platform.h
    public void dispose() {
        if (this.disposed) {
            return;
        }
        this.disposed = true;
        this.methodChannel.b(null);
        this.mapListenerHandler.setMapListener(null);
        getApplication().unregisterActivityLifecycleCallbacks(this);
    }

    @Override // io.flutter.plugin.platform.h
    public View getView() {
        return this.mapView;
    }

    public void init() {
        switch (this.activityState.get()) {
            case 1:
                this.mapView.onCreate(null);
                break;
            case 2:
                this.mapView.onCreate(null);
                this.mapView.onStart();
                break;
            case 3:
                this.mapView.onCreate(null);
                this.mapView.onStart();
                this.mapView.onResume();
                break;
            case 4:
                this.mapView.onCreate(null);
                this.mapView.onStart();
                this.mapView.onResume();
                this.mapView.onPause();
                break;
            case 5:
                this.mapView.onCreate(null);
                this.mapView.onStart();
                this.mapView.onResume();
                this.mapView.onPause();
                this.mapView.onStop();
                break;
            case 6:
                break;
            default:
                throw new IllegalArgumentException("Cannot interpret " + this.activityState.get() + " as an activity state");
        }
        r rVar = this.lifecycle;
        if (rVar != null) {
            rVar.a(this);
        } else {
            getApplication().registerActivityLifecycleCallbacks(this);
        }
        this.mapView.getMapAsync(this);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        if (this.disposed || activity.hashCode() != getActivityHashCode()) {
            return;
        }
        this.mapView.onCreate(bundle);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        if (this.disposed || activity.hashCode() != getActivityHashCode()) {
            return;
        }
        this.mapView.onDestroy();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        if (this.disposed || activity.hashCode() != getActivityHashCode()) {
            return;
        }
        this.mapView.onPause();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        if (this.disposed || activity.hashCode() != getActivityHashCode()) {
            return;
        }
        this.mapView.onResume();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        if (this.disposed || activity.hashCode() != getActivityHashCode()) {
            return;
        }
        this.mapView.onSaveInstanceState(bundle);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        if (this.disposed || activity.hashCode() != getActivityHashCode()) {
            return;
        }
        this.mapView.onStart();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        if (this.disposed || activity.hashCode() != getActivityHashCode()) {
            return;
        }
        this.mapView.onStop();
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onCreate(InterfaceC1349x interfaceC1349x) {
        if (this.disposed) {
            return;
        }
        this.mapView.onCreate(null);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onDestroy(InterfaceC1349x interfaceC1349x) {
        if (this.disposed) {
            return;
        }
        this.mapView.onDestroy();
    }

    @Override // io.flutter.plugin.platform.h
    public /* bridge */ /* synthetic */ void onFlutterViewAttached(View view) {
    }

    @Override // io.flutter.plugin.platform.h
    public /* bridge */ /* synthetic */ void onFlutterViewDetached() {
    }

    @Override // io.flutter.plugin.platform.h
    public void onInputConnectionLocked() {
    }

    @Override // io.flutter.plugin.platform.h
    public void onInputConnectionUnlocked() {
    }

    @Override // com.huawei.hms.maps.OnMapReadyCallback
    public void onMapReady(HuaweiMap huaweiMap) {
        this.huaweiMap = huaweiMap;
        if (this.allGesturesEnabled != null) {
            this.logger.startMethodExecutionTimer("MapController-setAllGesturesEnabled");
            this.huaweiMap.getUiSettings().setAllGesturesEnabled(this.allGesturesEnabled.booleanValue());
            this.logger.sendSingleEvent("MapController-setAllGesturesEnabled");
        }
        this.logger.startMethodExecutionTimer("MapController-setTrafficEnabled");
        this.huaweiMap.setTrafficEnabled(this.trafficEnabled);
        this.logger.sendSingleEvent("MapController-setTrafficEnabled");
        this.logger.startMethodExecutionTimer("MapController-setBuildingsEnabled");
        this.huaweiMap.setBuildingsEnabled(this.buildingsEnabled);
        this.logger.sendSingleEvent("MapController-setBuildingsEnabled");
        this.logger.startMethodExecutionTimer("MapController-setMarkersClustering");
        this.huaweiMap.setMarkersClustering(this.markersClustering);
        this.logger.sendSingleEvent("MapController-setMarkersClustering");
        this.logger.startMethodExecutionTimer("MapController-setPadding");
        HuaweiMap huaweiMap2 = this.huaweiMap;
        float f6 = this.padding.left;
        float f10 = this.compactness;
        huaweiMap2.setPadding((int) (f6 * f10), (int) (r2.top * f10), (int) (r2.right * f10), (int) (r2.bottom * f10));
        this.logger.sendSingleEvent("MapController-setPadding");
        this.logger.startMethodExecutionTimer("MapController-setScrollGesturesEnabledDuringRotateOrZoom");
        this.huaweiMap.getUiSettings().setScrollGesturesEnabledDuringRotateOrZoom(this.isScrollGesturesEnabledDuringRotateOrZoom);
        this.logger.sendSingleEvent("MapController-setScrollGesturesEnabledDuringRotateOrZoom");
        this.logger.startMethodExecutionTimer("MapController-setGestureScaleByMapCenter");
        this.huaweiMap.getUiSettings().setGestureScaleByMapCenter(this.gestureScaleByMapCenter);
        this.logger.sendSingleEvent("MapController-setGestureScaleByMapCenter");
        this.logger.startMethodExecutionTimer("MapController-setMarkerClusterIcon");
        this.huaweiMap.getUiSettings().setMarkerClusterIcon(this.iconDescriptor);
        this.logger.sendSingleEvent("MapController-setMarkerClusterIcon");
        if (this.clusterMarkerTextColor != null) {
            this.logger.startMethodExecutionTimer("MapController-setMarkerClusterTextColor");
            this.huaweiMap.getUiSettings().setMarkerClusterTextColor(this.clusterMarkerTextColor.intValue());
            this.logger.sendSingleEvent("MapController-setMarkerClusterTextColor");
        }
        if (this.clusterMarkerColor != null) {
            this.logger.startMethodExecutionTimer("MapController-setMarkerClusterColor");
            this.huaweiMap.getUiSettings().setMarkerClusterColor(this.clusterMarkerColor.intValue());
            this.logger.sendSingleEvent("MapController-setMarkerClusterColor");
        }
        if (this.pointToCenter != null) {
            this.logger.startMethodExecutionTimer("MapController-setPointToCenter");
            HuaweiMap huaweiMap3 = this.huaweiMap;
            Point point = this.pointToCenter;
            huaweiMap3.setPointToCenter(point.x, point.y);
            this.logger.sendSingleEvent("MapController-setPointToCenter");
        }
        Log.e("TAG", "setMyLocationStyle dis", null);
        if (this.myLocationStyle != null) {
            this.logger.startMethodExecutionTimer("MapController-setMyLocationStyle");
            this.huaweiMap.setMyLocationStyle(this.myLocationStyle);
            Log.e("TAG", "setMyLocationStyle ic", null);
            this.logger.sendSingleEvent("MapController-setMyLocationStyle");
        }
        this.logger.startMethodExecutionTimer("MapController-setLogoPosition");
        huaweiMap.getUiSettings().setLogoPosition(this.logoPosition);
        this.logger.sendSingleEvent("MapController-setLogoPosition");
        this.logger.startMethodExecutionTimer("MapController-setLogoPadding");
        UiSettings uiSettings = huaweiMap.getUiSettings();
        float f11 = this.logoPadding.left;
        float f12 = this.compactness;
        uiSettings.setLogoPadding((int) (f11 * f12), (int) (r3.top * f12), (int) (r3.right * f12), (int) (r3.bottom * f12));
        this.logger.sendSingleEvent("MapController-setLogoPadding");
        MethodChannel.Result result = this.mapReadyResult;
        if (result != null) {
            result.success(null);
            this.mapReadyResult = null;
        }
        this.mapListenerHandler.init(huaweiMap);
        this.mapUtils.init(huaweiMap, this.initMarkers, this.initPolylines, this.initPolygons, this.initCircles, this.initGroundOverlays, this.initTileOverlays, this.initHeatMaps, this.markersClustering, this.messenger);
        updateMyLocationSettings();
    }

    @Override // io.flutter.plugin.common.d
    public void onMethodCall(MethodCall methodCall, final MethodChannel.Result result) {
        Object obj;
        String str = methodCall.f47337a;
        obj = methodCall.f47338b;
        str.getClass();
        switch (str) {
            case "[Map]waitForMap":
                if (this.huaweiMap == null) {
                    this.mapReadyResult = result;
                    break;
                } else {
                    result.success(null);
                    break;
                }
            case "[Camera]move":
                this.mapUtils.moveCamera(Convert.toCameraUpdate(methodCall.a(Param.CAMERA_UPDATE), this.compactness));
                result.success(null);
                break;
            case "[Map]takeSnapshot":
                this.logger.startMethodExecutionTimer(Method.MAP_TAKE_SNAPSHOT);
                HuaweiMap huaweiMap = this.huaweiMap;
                if (huaweiMap == null) {
                    result.error(Param.ERROR, Method.MAP_TAKE_SNAPSHOT, null);
                    this.logger.sendSingleEvent(Method.MAP_TAKE_SNAPSHOT, "snapshotError");
                    break;
                } else {
                    huaweiMap.snapshot(new HuaweiMap.SnapshotReadyCallback() { // from class: com.huawei.hms.flutter.map.map.a
                        @Override // com.huawei.hms.maps.HuaweiMap.SnapshotReadyCallback
                        public final void onSnapshotReady(Bitmap bitmap) {
                            MapController.lambda$onMethodCall$0(MethodChannel.Result.this, bitmap);
                        }
                    });
                    this.logger.sendSingleEvent(Method.MAP_TAKE_SNAPSHOT);
                    break;
                }
            case "[Map]stopAnimation":
                this.logger.startMethodExecutionTimer(Method.STOP_ANIMATION);
                this.huaweiMap.stopAnimation();
                this.logger.sendSingleEvent(Method.STOP_ANIMATION);
                break;
            case "[Map]setLocation":
                this.logger.startMethodExecutionTimer(Method.SET_LOCATION);
                if (this.locationChangedListener == null) {
                    result.error(Param.ERROR, "Please set location source first.", null);
                    this.logger.sendSingleEvent(Method.SET_LOCATION, "locationSourceError");
                    break;
                } else {
                    this.locationChangedListener.onLocationChanged(getLocation(Convert.toLatLng(obj)));
                    this.logger.sendSingleEvent(Method.SET_LOCATION);
                    break;
                }
            case "[Map]getLatLng":
                this.logger.startMethodExecutionTimer(Method.MAP_GET_LAT_LNG);
                if (this.huaweiMap == null) {
                    result.error(Param.ERROR, Method.MAP_GET_LAT_LNG, null);
                    this.logger.sendSingleEvent(Method.MAP_GET_LAT_LNG, "getProjection.fromScreenLocation error");
                    break;
                } else {
                    result.success(ToJson.latLng(this.huaweiMap.getProjection().fromScreenLocation(Convert.toPoint(obj))));
                    this.logger.sendSingleEvent(Method.MAP_GET_LAT_LNG);
                    break;
                }
            case "[Map]update":
                Convert.processHuaweiMapOptions(methodCall.a("options"), this);
                this.logger.startMethodExecutionTimer("getCameraPosition");
                result.success(ToJson.cameraPosition(this.mapUtils.getCameraPosition(this.trackCameraPosition)));
                this.logger.sendSingleEvent("getCameraPosition");
                break;
            case "[Map]deactivateLocationSource":
                this.logger.startMethodExecutionTimer(Method.DEACTIVATE_LOC_SOURCE);
                deactivate();
                this.logger.sendSingleEvent(Method.DEACTIVATE_LOC_SOURCE);
                break;
            case "[Map]getVisibleRegion":
                this.logger.startMethodExecutionTimer(Method.MAP_GET_VISIBLE_REGION);
                HuaweiMap huaweiMap2 = this.huaweiMap;
                if (huaweiMap2 == null) {
                    result.error(Param.ERROR, Method.MAP_GET_VISIBLE_REGION, null);
                    this.logger.sendSingleEvent(Method.MAP_GET_VISIBLE_REGION, "getProjection.getVisibleRegion error");
                    break;
                } else {
                    result.success(ToJson.latlngBounds(huaweiMap2.getProjection().getVisibleRegion().latLngBounds));
                    this.logger.sendSingleEvent(Method.MAP_GET_VISIBLE_REGION);
                    break;
                }
            case "[Map]getScalePerPixel":
                this.logger.startMethodExecutionTimer(Method.MAP_GET_SCALEPERPIXEL);
                HuaweiMap huaweiMap3 = this.huaweiMap;
                if (huaweiMap3 == null) {
                    result.error(Param.ERROR, Method.MAP_GET_SCALEPERPIXEL, null);
                    this.logger.sendSingleEvent(Method.MAP_GET_SCALEPERPIXEL, "Couldn't get scale per pixel.");
                    break;
                } else {
                    result.success(Float.valueOf(huaweiMap3.getScalePerPixel()));
                    this.logger.sendSingleEvent(Method.MAP_GET_SCALEPERPIXEL);
                    break;
                }
            case "[Map]setLocationSource":
                this.logger.startMethodExecutionTimer(Method.SET_LOCATION_SOURCE);
                this.huaweiMap.setLocationSource(this);
                this.logger.sendSingleEvent(Method.SET_LOCATION_SOURCE);
                break;
            case "[Map]getScreenCoordinate":
                this.logger.startMethodExecutionTimer(Method.MAP_GET_SCREEN_COORDINATE);
                if (this.huaweiMap == null) {
                    result.error(Param.ERROR, Method.MAP_GET_SCREEN_COORDINATE, null);
                    this.logger.sendSingleEvent(Method.MAP_GET_SCREEN_COORDINATE, "getProjection.toScreenLocation error");
                    break;
                } else {
                    result.success(ToJson.point(this.huaweiMap.getProjection().toScreenLocation(Convert.toLatLng(obj))));
                    this.logger.sendSingleEvent(Method.MAP_GET_SCREEN_COORDINATE);
                    break;
                }
            default:
                this.mapUtils.onMethodCallCamera(methodCall, result);
                break;
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onPause(InterfaceC1349x interfaceC1349x) {
        if (this.disposed) {
            return;
        }
        this.mapView.onResume();
    }

    @Override // Ph.b
    public void onRestoreInstanceState(Bundle bundle) {
        if (this.disposed) {
            return;
        }
        this.mapView.onCreate(bundle);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onResume(InterfaceC1349x interfaceC1349x) {
        if (this.disposed) {
            return;
        }
        this.mapView.onResume();
    }

    @Override // Ph.b
    public void onSaveInstanceState(Bundle bundle) {
        if (this.disposed) {
            return;
        }
        this.mapView.onSaveInstanceState(bundle);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onStart(InterfaceC1349x interfaceC1349x) {
        if (this.disposed) {
            return;
        }
        this.mapView.onStart();
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onStop(InterfaceC1349x interfaceC1349x) {
        if (this.disposed) {
            return;
        }
        this.mapView.onStop();
    }

    @Override // com.huawei.hms.flutter.map.map.MapMethods
    public void setAllGesturesEnabled(Boolean bool) {
        this.allGesturesEnabled = bool;
        if (this.huaweiMap == null || bool == null) {
            return;
        }
        this.logger.startMethodExecutionTimer("MapController-setAllGesturesEnabled");
        this.huaweiMap.getUiSettings().setAllGesturesEnabled(bool.booleanValue());
        this.logger.sendSingleEvent("MapController-setAllGesturesEnabled");
    }

    @Override // com.huawei.hms.flutter.map.map.MapMethods
    public void setBuildingsEnabled(boolean z5) {
        this.buildingsEnabled = z5;
    }

    @Override // com.huawei.hms.flutter.map.map.MapMethods
    public void setCameraTargetBounds(LatLngBounds latLngBounds) {
        this.logger.startMethodExecutionTimer("MapController-setLatLngBoundsForCameraTarget");
        this.huaweiMap.setLatLngBoundsForCameraTarget(latLngBounds);
        this.logger.sendSingleEvent("MapController-setLatLngBoundsForCameraTarget");
    }

    @Override // com.huawei.hms.flutter.map.map.MapMethods
    public void setCircles(List<HashMap<String, Object>> list) {
        this.initCircles = list;
        if (this.huaweiMap != null) {
            this.mapUtils.initCircles(list);
        }
    }

    @Override // com.huawei.hms.flutter.map.map.MapMethods
    public void setClusterMarkerColor(Integer num) {
        if (num == null) {
            return;
        }
        this.clusterMarkerColor = num;
        if (this.huaweiMap != null) {
            this.logger.startMethodExecutionTimer("MapController-setMarkerClusterColor");
            this.huaweiMap.getUiSettings().setMarkerClusterColor(num.intValue());
            this.logger.sendSingleEvent("MapController-setMarkerClusterColor");
        }
    }

    @Override // com.huawei.hms.flutter.map.map.MapMethods
    public void setClusterMarkerIcon(BitmapDescriptor bitmapDescriptor) {
        this.iconDescriptor = bitmapDescriptor;
        if (this.huaweiMap != null) {
            this.logger.startMethodExecutionTimer("MapController-setMarkerClusterIcon");
            this.huaweiMap.getUiSettings().setMarkerClusterIcon(bitmapDescriptor);
            this.logger.sendSingleEvent("MapController-setMarkerClusterIcon");
        }
    }

    @Override // com.huawei.hms.flutter.map.map.MapMethods
    public void setClusterMarkerTextColor(Integer num) {
        if (num == null) {
            return;
        }
        this.clusterMarkerTextColor = num;
        if (this.huaweiMap != null) {
            this.logger.startMethodExecutionTimer("MapController-setMarkerClusterTextColor");
            this.huaweiMap.getUiSettings().setMarkerClusterTextColor(num.intValue());
            this.logger.sendSingleEvent("MapController-setMarkerClusterTextColor");
        }
    }

    @Override // com.huawei.hms.flutter.map.map.MapMethods
    public void setCompassEnabled(boolean z5) {
        this.logger.startMethodExecutionTimer("MapController-setCompassEnabled");
        this.huaweiMap.getUiSettings().setCompassEnabled(z5);
        this.logger.sendSingleEvent("MapController-setCompassEnabled");
    }

    @Override // com.huawei.hms.flutter.map.map.MapMethods
    public void setDark(boolean z5) {
        this.logger.startMethodExecutionTimer("MapController-setDark");
        this.huaweiMap.setDark(z5);
        this.logger.sendSingleEvent("MapController-setDark");
    }

    @Override // com.huawei.hms.flutter.map.map.MapMethods
    public void setGestureScaleByMapCenter(boolean z5) {
        this.gestureScaleByMapCenter = z5;
        if (this.huaweiMap != null) {
            this.logger.startMethodExecutionTimer("MapController-setGestureScaleByMapCenter");
            this.huaweiMap.getUiSettings().setGestureScaleByMapCenter(z5);
            this.logger.sendSingleEvent("MapController-setGestureScaleByMapCenter");
        }
    }

    @Override // com.huawei.hms.flutter.map.map.MapMethods
    public void setGroundOverlays(List<HashMap<String, Object>> list) {
        this.initGroundOverlays = list;
        if (this.huaweiMap != null) {
            this.mapUtils.initGroundOverlays(list);
        }
    }

    @Override // com.huawei.hms.flutter.map.map.MapMethods
    public void setHeatMaps(List<HashMap<String, Object>> list) {
        this.initHeatMaps = list;
        if (this.huaweiMap != null) {
            this.mapUtils.initHeatMaps(list);
        }
    }

    @Override // com.huawei.hms.flutter.map.map.MapMethods
    public void setLiteMode(Boolean bool) {
    }

    @Override // com.huawei.hms.flutter.map.map.MapMethods
    public void setLogoPadding(int i10, int i11, int i12, int i13) {
        this.logoPadding = new Rect(i10, i11, i12, i13);
        if (this.huaweiMap != null) {
            this.logger.startMethodExecutionTimer("MapController-setLogoPadding");
            UiSettings uiSettings = this.huaweiMap.getUiSettings();
            float f6 = this.compactness;
            uiSettings.setLogoPadding((int) (i10 * f6), (int) (i11 * f6), (int) (i12 * f6), (int) (i13 * f6));
            this.logger.sendSingleEvent("MapController-setLogoPadding");
        }
    }

    @Override // com.huawei.hms.flutter.map.map.MapMethods
    public void setLogoPosition(int i10) {
        this.logoPosition = i10;
        if (this.huaweiMap != null) {
            this.logger.startMethodExecutionTimer("MapController-setLogoPosition");
            this.huaweiMap.getUiSettings().setLogoPosition(i10);
            this.logger.sendSingleEvent("MapController-setLogoPosition");
        }
    }

    @Override // com.huawei.hms.flutter.map.map.MapMethods
    public void setMapToolbarEnabled(boolean z5) {
        this.logger.startMethodExecutionTimer("MapController-setMapToolbarEnabled");
        this.huaweiMap.getUiSettings().setMapToolbarEnabled(z5);
        this.logger.sendSingleEvent("MapController-setMapToolbarEnabled");
    }

    @Override // com.huawei.hms.flutter.map.map.MapMethods
    public void setMapType(int i10) {
        this.logger.startMethodExecutionTimer("MapController-setMapType");
        this.huaweiMap.setMapType(i10);
        this.logger.sendSingleEvent("MapController-setMapType");
    }

    @Override // com.huawei.hms.flutter.map.map.MapMethods
    public void setMarkers(List<HashMap<String, Object>> list) {
        this.initMarkers = list;
        if (this.huaweiMap != null) {
            this.mapUtils.initMarkers(list);
        }
    }

    @Override // com.huawei.hms.flutter.map.map.MapMethods
    public void setMarkersClustering(boolean z5) {
        this.markersClustering = z5;
        if (this.huaweiMap == null) {
            return;
        }
        this.logger.startMethodExecutionTimer("MapController-setMarkersClustering");
        this.huaweiMap.setMarkersClustering(z5);
        this.logger.sendSingleEvent("MapController-setMarkersClustering");
    }

    @Override // com.huawei.hms.flutter.map.map.MapMethods
    public void setMinMaxZoomPreference(Float f6, Float f10) {
        this.logger.startMethodExecutionTimer("resetMinMaxZoomPreference");
        this.huaweiMap.resetMinMaxZoomPreference();
        this.logger.sendSingleEvent("resetMinMaxZoomPreference");
        if (f6 != null) {
            this.logger.startMethodExecutionTimer("MapController-setMinZoomPreference");
            this.huaweiMap.setMinZoomPreference(f6.floatValue());
            this.logger.sendSingleEvent("MapController-setMinZoomPreference");
        }
        if (f10 != null) {
            this.logger.startMethodExecutionTimer("MapController-setMaxZoomPreference");
            this.huaweiMap.setMaxZoomPreference(f10.floatValue());
            this.logger.sendSingleEvent("MapController-setMaxZoomPreference");
        }
    }

    @Override // com.huawei.hms.flutter.map.map.MapMethods
    public void setMyLocationButtonEnabled(boolean z5) {
        if (this.myLocationButtonEnabled == z5) {
            return;
        }
        this.myLocationButtonEnabled = z5;
        if (this.huaweiMap != null) {
            updateMyLocationSettings();
        }
    }

    @Override // com.huawei.hms.flutter.map.map.MapMethods
    public void setMyLocationEnabled(boolean z5) {
        if (this.myLocationEnabled == z5) {
            return;
        }
        this.myLocationEnabled = z5;
        if (this.huaweiMap != null) {
            updateMyLocationSettings();
        }
    }

    @Override // com.huawei.hms.flutter.map.map.MapMethods
    public void setMyLocationStyle(MyLocationStyle myLocationStyle) {
        if (myLocationStyle == null) {
            return;
        }
        this.myLocationStyle = myLocationStyle;
        if (this.huaweiMap != null) {
            this.logger.startMethodExecutionTimer("MapController-setMyLocationStyle");
            this.huaweiMap.setMyLocationStyle(myLocationStyle);
            this.logger.sendSingleEvent("MapController-setMyLocationStyle");
        }
    }

    @Override // com.huawei.hms.flutter.map.map.MapMethods
    public void setPadding(float f6, float f10, float f11, float f12) {
        this.padding = new Rect((int) f10, (int) f6, (int) f12, (int) f11);
        if (this.huaweiMap == null) {
            return;
        }
        this.logger.startMethodExecutionTimer("MapController-setPadding");
        HuaweiMap huaweiMap = this.huaweiMap;
        float f13 = this.compactness;
        huaweiMap.setPadding((int) (f10 * f13), (int) (f6 * f13), (int) (f12 * f13), (int) (f11 * f13));
        this.logger.sendSingleEvent("MapController-setPadding");
    }

    @Override // com.huawei.hms.flutter.map.map.MapMethods
    public void setPointToCenter(Point point) {
        if (point == null) {
            return;
        }
        this.pointToCenter = point;
        if (this.huaweiMap != null) {
            this.logger.startMethodExecutionTimer("MapController-setPointToCenter");
            this.huaweiMap.setPointToCenter(point.x, point.y);
            this.logger.sendSingleEvent("MapController-setPointToCenter");
        }
    }

    @Override // com.huawei.hms.flutter.map.map.MapMethods
    public void setPolygons(List<HashMap<String, Object>> list) {
        this.initPolygons = list;
        if (this.huaweiMap != null) {
            this.mapUtils.initPolygons(list);
        }
    }

    @Override // com.huawei.hms.flutter.map.map.MapMethods
    public void setPolylines(List<HashMap<String, Object>> list) {
        this.initPolylines = list;
        if (this.huaweiMap != null) {
            this.mapUtils.initPolylines(list);
        }
    }

    @Override // com.huawei.hms.flutter.map.map.MapMethods
    public void setPreviewId(String str) {
        if (str == null || this.huaweiMap == null) {
            return;
        }
        this.logger.startMethodExecutionTimer("MapController-setPreviewId");
        this.huaweiMap.previewId(str);
        this.logger.sendSingleEvent("MapController-setPreviewId");
    }

    @Override // com.huawei.hms.flutter.map.map.MapMethods
    public void setRotateGesturesEnabled(boolean z5) {
        this.logger.startMethodExecutionTimer("MapController-setRotateGesturesEnabled");
        this.huaweiMap.getUiSettings().setRotateGesturesEnabled(z5);
        this.logger.sendSingleEvent("MapController-setRotateGesturesEnabled");
    }

    @Override // com.huawei.hms.flutter.map.map.MapMethods
    public void setScrollGesturesEnabled(boolean z5) {
        this.logger.startMethodExecutionTimer("MapController-setScrollGesturesEnabled");
        this.huaweiMap.getUiSettings().setScrollGesturesEnabled(z5);
        this.logger.sendSingleEvent("MapController-setScrollGesturesEnabled");
    }

    @Override // com.huawei.hms.flutter.map.map.MapMethods
    public void setScrollGesturesEnabledDuringRotateOrZoom(boolean z5) {
        this.isScrollGesturesEnabledDuringRotateOrZoom = z5;
        if (this.huaweiMap != null) {
            this.logger.startMethodExecutionTimer("MapController-setScrollGesturesEnabledDuringRotateOrZoom");
            this.huaweiMap.getUiSettings().setScrollGesturesEnabledDuringRotateOrZoom(z5);
            this.logger.sendSingleEvent("MapController-setScrollGesturesEnabledDuringRotateOrZoom");
        }
    }

    @Override // com.huawei.hms.flutter.map.map.MapMethods
    public void setStyleId(String str) {
        if (str == null || this.huaweiMap == null) {
            return;
        }
        this.logger.startMethodExecutionTimer("MapController-setStyleId");
        this.huaweiMap.setStyleId(str);
        this.logger.sendSingleEvent("MapController-setStyleId");
    }

    @Override // com.huawei.hms.flutter.map.map.MapMethods
    public void setTileOverlays(List<HashMap<String, Object>> list) {
        this.initTileOverlays = list;
        if (this.huaweiMap != null) {
            this.mapUtils.initTileOverlays(list);
        }
    }

    @Override // com.huawei.hms.flutter.map.map.MapMethods
    public void setTiltGesturesEnabled(boolean z5) {
        this.logger.startMethodExecutionTimer("MapController-setTiltGesturesEnabled");
        this.huaweiMap.getUiSettings().setTiltGesturesEnabled(z5);
        this.logger.sendSingleEvent("MapController-setTiltGesturesEnabled");
    }

    @Override // com.huawei.hms.flutter.map.map.MapMethods
    public void setTrackCameraPosition(boolean z5) {
        this.trackCameraPosition = z5;
        this.mapListenerHandler.setTrackCameraPosition(z5);
    }

    @Override // com.huawei.hms.flutter.map.map.MapMethods
    public void setTrafficEnabled(boolean z5) {
        this.trafficEnabled = z5;
        if (this.huaweiMap == null) {
            return;
        }
        this.logger.startMethodExecutionTimer("MapController-setTrafficEnabled");
        this.huaweiMap.setTrafficEnabled(z5);
        this.logger.sendSingleEvent("MapController-setTrafficEnabled");
    }

    @Override // com.huawei.hms.flutter.map.map.MapMethods
    public void setZoomControlsEnabled(boolean z5) {
        if (this.zoomControlsEnabled == z5) {
            return;
        }
        this.zoomControlsEnabled = z5;
        if (this.huaweiMap != null) {
            this.logger.startMethodExecutionTimer("MapController-setZoomControlsEnabled");
            this.huaweiMap.getUiSettings().setZoomControlsEnabled(z5);
            this.logger.sendSingleEvent("MapController-setZoomControlsEnabled");
        }
    }

    @Override // com.huawei.hms.flutter.map.map.MapMethods
    public void setZoomGesturesEnabled(boolean z5) {
        this.logger.startMethodExecutionTimer("MapController-setZoomGesturesEnabled");
        this.huaweiMap.getUiSettings().setZoomGesturesEnabled(z5);
        this.logger.sendSingleEvent("MapController-setZoomGesturesEnabled");
    }
}
