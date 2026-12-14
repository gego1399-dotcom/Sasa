package com.huawei.hms.flutter.map.map;

import Sh.f;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import androidx.lifecycle.r;
import com.huawei.hms.flutter.map.logger.HMSLogger;
import com.huawei.hms.maps.HuaweiMapOptions;
import com.huawei.hms.maps.model.BitmapDescriptor;
import com.huawei.hms.maps.model.CameraPosition;
import com.huawei.hms.maps.model.LatLngBounds;
import com.huawei.hms.maps.model.MyLocationStyle;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes4.dex */
class MapBuilder implements MapMethods {
    private Boolean allGesturesEnabled;
    private List<HashMap<String, Object>> circles;
    private Integer clusterMarkerColor;
    private Integer clusterMarkerTextColor;
    private List<HashMap<String, Object>> groundOverlays;
    private List<HashMap<String, Object>> heatMaps;
    private BitmapDescriptor iconDescriptor;
    private final HMSLogger logger;
    private int logoPosition;
    private List<HashMap<String, Object>> markers;
    private MyLocationStyle myLocationStyle;
    private Point pointToCenter;
    private List<HashMap<String, Object>> polygons;
    private List<HashMap<String, Object>> polylines;
    private List<HashMap<String, Object>> tileOverlays;
    private final HuaweiMapOptions options = new HuaweiMapOptions();
    private boolean trackCameraPosition = false;
    private boolean myLocationEnabled = false;
    private boolean myLocationButtonEnabled = false;
    private boolean trafficEnabled = false;
    private boolean buildingsEnabled = true;
    private boolean markersClustering = false;
    private boolean scrollGesturesEnabledDuringRotateOrZoom = true;
    private boolean gestureScaleByMapCenter = false;
    private Rect padding = new Rect(0, 0, 0, 0);
    private Rect logoPadding = new Rect(0, 0, 0, 0);

    public MapBuilder(Application application) {
        this.logger = HMSLogger.getInstance(application);
    }

    public MapController build(int i10, Context context, Activity activity, AtomicInteger atomicInteger, f fVar, Application application, r rVar, int i11) {
        MapController mapController = new MapController(i10, context, activity, atomicInteger, fVar, application, rVar, i11, this.options);
        mapController.init();
        mapController.setAllGesturesEnabled(this.allGesturesEnabled);
        mapController.setScrollGesturesEnabledDuringRotateOrZoom(this.scrollGesturesEnabledDuringRotateOrZoom);
        mapController.setGestureScaleByMapCenter(this.gestureScaleByMapCenter);
        mapController.setMyLocationEnabled(this.myLocationEnabled);
        mapController.setMyLocationButtonEnabled(this.myLocationButtonEnabled);
        mapController.setTrafficEnabled(this.trafficEnabled);
        mapController.setBuildingsEnabled(this.buildingsEnabled);
        mapController.setTrackCameraPosition(this.trackCameraPosition);
        mapController.setMarkers(this.markers);
        mapController.setPolygons(this.polygons);
        mapController.setPolylines(this.polylines);
        mapController.setCircles(this.circles);
        mapController.setHeatMaps(this.heatMaps);
        Rect rect = this.padding;
        mapController.setPadding(rect.top, rect.left, rect.bottom, rect.right);
        mapController.setPointToCenter(this.pointToCenter);
        mapController.setGroundOverlays(this.groundOverlays);
        mapController.setMarkersClustering(this.markersClustering);
        mapController.setTileOverlays(this.tileOverlays);
        mapController.setClusterMarkerColor(this.clusterMarkerColor);
        mapController.setClusterMarkerTextColor(this.clusterMarkerTextColor);
        mapController.setClusterMarkerIcon(this.iconDescriptor);
        mapController.setMyLocationStyle(this.myLocationStyle);
        mapController.setLogoPosition(this.logoPosition);
        Rect rect2 = this.logoPadding;
        mapController.setLogoPadding(rect2.left, rect2.top, rect2.right, rect2.bottom);
        return mapController;
    }

    @Override // com.huawei.hms.flutter.map.map.MapMethods
    public void setAllGesturesEnabled(Boolean bool) {
        this.allGesturesEnabled = bool;
    }

    @Override // com.huawei.hms.flutter.map.map.MapMethods
    public void setBuildingsEnabled(boolean z5) {
        this.buildingsEnabled = z5;
    }

    @Override // com.huawei.hms.flutter.map.map.MapMethods
    public void setCameraTargetBounds(LatLngBounds latLngBounds) {
        this.logger.startMethodExecutionTimer("setCameraTargetBounds");
        this.options.latLngBoundsForCameraTarget(latLngBounds);
        this.logger.sendSingleEvent("setCameraTargetBounds");
    }

    @Override // com.huawei.hms.flutter.map.map.MapMethods
    public void setCircles(List<HashMap<String, Object>> list) {
        this.circles = list;
    }

    @Override // com.huawei.hms.flutter.map.map.MapMethods
    public void setClusterMarkerColor(Integer num) {
        this.clusterMarkerColor = num;
    }

    @Override // com.huawei.hms.flutter.map.map.MapMethods
    public void setClusterMarkerIcon(BitmapDescriptor bitmapDescriptor) {
        this.iconDescriptor = bitmapDescriptor;
    }

    @Override // com.huawei.hms.flutter.map.map.MapMethods
    public void setClusterMarkerTextColor(Integer num) {
        this.clusterMarkerTextColor = num;
    }

    @Override // com.huawei.hms.flutter.map.map.MapMethods
    public void setCompassEnabled(boolean z5) {
        this.logger.startMethodExecutionTimer("setCompassEnabled");
        this.options.compassEnabled(z5);
        this.logger.sendSingleEvent("setCompassEnabled");
    }

    @Override // com.huawei.hms.flutter.map.map.MapMethods
    public void setDark(boolean z5) {
        this.logger.startMethodExecutionTimer("setDark");
        this.options.dark(z5);
        this.logger.sendSingleEvent("setDark");
    }

    @Override // com.huawei.hms.flutter.map.map.MapMethods
    public void setGestureScaleByMapCenter(boolean z5) {
        this.gestureScaleByMapCenter = z5;
    }

    @Override // com.huawei.hms.flutter.map.map.MapMethods
    public void setGroundOverlays(List<HashMap<String, Object>> list) {
        this.groundOverlays = list;
    }

    @Override // com.huawei.hms.flutter.map.map.MapMethods
    public void setHeatMaps(List<HashMap<String, Object>> list) {
        this.heatMaps = list;
    }

    public void setInitialCameraPosition(CameraPosition cameraPosition) {
        this.logger.startMethodExecutionTimer("setInitialCameraPosition");
        this.options.camera(cameraPosition);
        this.logger.sendSingleEvent("setInitialCameraPosition");
    }

    @Override // com.huawei.hms.flutter.map.map.MapMethods
    public void setLiteMode(Boolean bool) {
        this.logger.startMethodExecutionTimer("setLiteMode");
        this.options.liteMode(bool.booleanValue());
        this.logger.sendSingleEvent("setLiteMode");
    }

    @Override // com.huawei.hms.flutter.map.map.MapMethods
    public void setLogoPadding(int i10, int i11, int i12, int i13) {
        this.logoPadding = new Rect(i10, i11, i12, i13);
    }

    @Override // com.huawei.hms.flutter.map.map.MapMethods
    public void setLogoPosition(int i10) {
        this.logoPosition = i10;
    }

    @Override // com.huawei.hms.flutter.map.map.MapMethods
    public void setMapToolbarEnabled(boolean z5) {
        this.logger.startMethodExecutionTimer("setMapToolbarEnabled");
        this.options.mapToolbarEnabled(z5);
        this.logger.sendSingleEvent("setMapToolbarEnabled");
    }

    @Override // com.huawei.hms.flutter.map.map.MapMethods
    public void setMapType(int i10) {
        this.logger.startMethodExecutionTimer("setMapType");
        this.options.mapType(i10);
        this.logger.sendSingleEvent("setMapType");
    }

    @Override // com.huawei.hms.flutter.map.map.MapMethods
    public void setMarkers(List<HashMap<String, Object>> list) {
        this.markers = list;
    }

    @Override // com.huawei.hms.flutter.map.map.MapMethods
    public void setMarkersClustering(boolean z5) {
        this.markersClustering = z5;
    }

    @Override // com.huawei.hms.flutter.map.map.MapMethods
    public void setMinMaxZoomPreference(Float f6, Float f10) {
        if (f6 != null) {
            this.logger.startMethodExecutionTimer("setMinZoomPreference");
            this.options.minZoomPreference(f6.floatValue());
            this.logger.sendSingleEvent("setMinZoomPreference");
        }
        if (f10 != null) {
            this.logger.startMethodExecutionTimer("setMaxZoomPreference");
            this.options.maxZoomPreference(f10.floatValue());
            this.logger.sendSingleEvent("setMaxZoomPreference");
        }
    }

    @Override // com.huawei.hms.flutter.map.map.MapMethods
    public void setMyLocationButtonEnabled(boolean z5) {
        this.myLocationButtonEnabled = z5;
    }

    @Override // com.huawei.hms.flutter.map.map.MapMethods
    public void setMyLocationEnabled(boolean z5) {
        this.myLocationEnabled = z5;
    }

    @Override // com.huawei.hms.flutter.map.map.MapMethods
    public void setMyLocationStyle(MyLocationStyle myLocationStyle) {
        this.myLocationStyle = myLocationStyle;
    }

    @Override // com.huawei.hms.flutter.map.map.MapMethods
    public void setPadding(float f6, float f10, float f11, float f12) {
        this.padding = new Rect((int) f10, (int) f6, (int) f12, (int) f11);
    }

    @Override // com.huawei.hms.flutter.map.map.MapMethods
    public void setPointToCenter(Point point) {
        this.pointToCenter = point;
    }

    @Override // com.huawei.hms.flutter.map.map.MapMethods
    public void setPolygons(List<HashMap<String, Object>> list) {
        this.polygons = list;
    }

    @Override // com.huawei.hms.flutter.map.map.MapMethods
    public void setPolylines(List<HashMap<String, Object>> list) {
        this.polylines = list;
    }

    @Override // com.huawei.hms.flutter.map.map.MapMethods
    public void setPreviewId(String str) {
        this.logger.startMethodExecutionTimer("setPreviewId");
        this.options.previewId(str);
        this.logger.sendSingleEvent("setPreviewId");
    }

    @Override // com.huawei.hms.flutter.map.map.MapMethods
    public void setRotateGesturesEnabled(boolean z5) {
        this.logger.startMethodExecutionTimer("setRotateGesturesEnabled");
        this.options.rotateGesturesEnabled(z5);
        this.logger.startMethodExecutionTimer("setRotateGesturesEnabled");
    }

    @Override // com.huawei.hms.flutter.map.map.MapMethods
    public void setScrollGesturesEnabled(boolean z5) {
        this.logger.startMethodExecutionTimer("setScrollGesturesEnabled");
        this.options.scrollGesturesEnabled(z5);
        this.logger.sendSingleEvent("setScrollGesturesEnabled");
    }

    @Override // com.huawei.hms.flutter.map.map.MapMethods
    public void setScrollGesturesEnabledDuringRotateOrZoom(boolean z5) {
        this.scrollGesturesEnabledDuringRotateOrZoom = z5;
    }

    @Override // com.huawei.hms.flutter.map.map.MapMethods
    public void setStyleId(String str) {
        this.logger.startMethodExecutionTimer("setStyleId");
        this.options.styleId(str);
        this.logger.sendSingleEvent("setStyleId");
    }

    @Override // com.huawei.hms.flutter.map.map.MapMethods
    public void setTileOverlays(List<HashMap<String, Object>> list) {
        this.tileOverlays = list;
    }

    @Override // com.huawei.hms.flutter.map.map.MapMethods
    public void setTiltGesturesEnabled(boolean z5) {
        this.logger.startMethodExecutionTimer("setTiltGesturesEnabled");
        this.options.tiltGesturesEnabled(z5);
        this.logger.sendSingleEvent("setTiltGesturesEnabled");
    }

    @Override // com.huawei.hms.flutter.map.map.MapMethods
    public void setTrackCameraPosition(boolean z5) {
        this.trackCameraPosition = z5;
    }

    @Override // com.huawei.hms.flutter.map.map.MapMethods
    public void setTrafficEnabled(boolean z5) {
        this.trafficEnabled = z5;
    }

    @Override // com.huawei.hms.flutter.map.map.MapMethods
    public void setZoomControlsEnabled(boolean z5) {
        this.logger.startMethodExecutionTimer("setZoomControlsEnabled");
        this.options.zoomControlsEnabled(z5);
        this.logger.sendSingleEvent("setZoomControlsEnabled");
    }

    @Override // com.huawei.hms.flutter.map.map.MapMethods
    public void setZoomGesturesEnabled(boolean z5) {
        this.logger.startMethodExecutionTimer("setZoomGesturesEnabled");
        this.options.zoomGesturesEnabled(z5);
        this.logger.sendSingleEvent("setZoomGesturesEnabled");
    }
}
