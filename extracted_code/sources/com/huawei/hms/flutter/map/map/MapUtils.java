package com.huawei.hms.flutter.map.map;

import Sh.f;
import android.app.Application;
import com.huawei.hms.flutter.map.circle.CircleUtils;
import com.huawei.hms.flutter.map.constants.Method;
import com.huawei.hms.flutter.map.constants.Param;
import com.huawei.hms.flutter.map.groundoverlay.GroundOverlayUtils;
import com.huawei.hms.flutter.map.heatmap.HeatMapUtils;
import com.huawei.hms.flutter.map.logger.HMSLogger;
import com.huawei.hms.flutter.map.marker.MarkersUtils;
import com.huawei.hms.flutter.map.polygon.PolygonUtils;
import com.huawei.hms.flutter.map.polyline.PolylineUtils;
import com.huawei.hms.flutter.map.tileoverlay.TileOverlayUtils;
import com.huawei.hms.flutter.map.utils.Convert;
import com.huawei.hms.maps.CameraUpdate;
import com.huawei.hms.maps.HuaweiMap;
import com.huawei.hms.maps.model.CameraPosition;
import com.huawei.hms.maps.model.LatLng;
import com.huawei.hms.maps.model.MapStyleOptions;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes4.dex */
class MapUtils {
    private final CircleUtils circleUtils;
    private final float compactness;
    private final GroundOverlayUtils groundOverlayUtils;
    private final HeatMapUtils heatMapUtils;
    private HuaweiMap huaweiMap;
    private final HMSLogger logger;
    private final MarkersUtils markersUtils;
    private f messenger;
    private final PolygonUtils polygonUtils;
    private final PolylineUtils polylineUtils;
    private final TileOverlayUtils tileOverlayUtils;

    public MapUtils(MethodChannel methodChannel, float f6, Application application) {
        this.logger = HMSLogger.getInstance(application);
        this.compactness = f6;
        this.markersUtils = new MarkersUtils(methodChannel, application);
        this.polylineUtils = new PolylineUtils(methodChannel, f6, application);
        this.polygonUtils = new PolygonUtils(methodChannel, f6, application);
        this.circleUtils = new CircleUtils(methodChannel, f6, application);
        this.groundOverlayUtils = new GroundOverlayUtils(methodChannel, application);
        this.tileOverlayUtils = new TileOverlayUtils(application);
        this.heatMapUtils = new HeatMapUtils(methodChannel, application);
    }

    private void onMethodCallComponents(MethodCall methodCall, MethodChannel.Result result) {
        String str = methodCall.f47337a;
        str.getClass();
        switch (str) {
            case "[Polylines]update":
                this.polylineUtils.insertMulti((List) methodCall.a(Param.POLYLINES_TO_INSERT));
                this.polylineUtils.updateMulti((List) methodCall.a(Param.POLYLINES_TO_UPDATE));
                this.polylineUtils.deleteMulti((List) methodCall.a(Param.POLYLINES_TO_DELETE));
                result.success(Boolean.TRUE);
                break;
            case "[Polygons]update":
                this.polygonUtils.insertMulti((List) methodCall.a(Param.POLYGONS_TO_INSERT));
                this.polygonUtils.updateMulti((List) methodCall.a(Param.POLYGONS_TO_UPDATE));
                this.polygonUtils.deleteMulti((List) methodCall.a(Param.POLYGONS_TO_DELETE));
                result.success(Boolean.TRUE);
                break;
            case "[GroundOverlays]update":
                this.groundOverlayUtils.insertMulti((List) methodCall.a(Param.GROUND_OVERLAYS_TO_INSERT));
                this.groundOverlayUtils.updateMulti((List) methodCall.a(Param.GROUND_OVERLAYS_TO_UPDATE));
                this.groundOverlayUtils.deleteMulti((List) methodCall.a(Param.GROUND_OVERLAYS_TO_DELETE));
                result.success(Boolean.TRUE);
                break;
            case "[Markers]hideInfoWindow":
                Object a2 = methodCall.a(Param.MARKER_ID);
                this.logger.startMethodExecutionTimer(Method.MARKERS_HIDE_INFO_WINDOW);
                this.markersUtils.hideInfoWindow((String) a2, result);
                this.logger.sendSingleEvent(Method.MARKERS_HIDE_INFO_WINDOW);
                break;
            case "MarkerStartAnimation":
                Object a10 = methodCall.a(Param.MARKER_ID);
                this.logger.startMethodExecutionTimer(Method.MARKER_START_ANIMATION);
                this.markersUtils.startAnimation((String) a10);
                this.logger.sendSingleEvent(Method.MARKER_START_ANIMATION);
                break;
            case "[TileOverlays]update":
                this.tileOverlayUtils.insertMulti((List) methodCall.a(Param.TILE_OVERLAYS_TO_INSERT));
                this.tileOverlayUtils.updateMulti((List) methodCall.a(Param.TILE_OVERLAYS_TO_UPDATE));
                this.tileOverlayUtils.deleteMulti((List) methodCall.a(Param.TILE_OVERLAYS_TO_DELETE));
                result.success(Boolean.TRUE);
                break;
            case "[Markers]update":
                this.markersUtils.insertMulti((List) methodCall.a(Param.MARKERS_TO_INSERT), this.messenger);
                this.markersUtils.updateMulti((List) methodCall.a(Param.MARKERS_TO_UPDATE));
                this.markersUtils.deleteMulti((List) methodCall.a(Param.MARKERS_TO_DELETE));
                result.success(Boolean.TRUE);
                break;
            case "[HeatMap]update":
                this.heatMapUtils.insertMulti((List) methodCall.a(Param.HEAT_MAPS_TO_INSERT));
                this.heatMapUtils.updateMulti((List) methodCall.a(Param.HEAT_MAPS_TO_UPDATE));
                this.heatMapUtils.deleteMulti((List) methodCall.a(Param.HEAT_MAPS_TO_DELETE));
                result.success(Boolean.TRUE);
                break;
            case "[Circles]update":
                this.circleUtils.insertMulti((List) methodCall.a(Param.CIRCLES_TO_INSERT), this.messenger);
                this.circleUtils.updateMulti((List) methodCall.a(Param.CIRCLES_TO_UPDATE));
                this.circleUtils.deleteMulti((List) methodCall.a(Param.CIRCLES_TO_DELETE));
                result.success(Boolean.TRUE);
                break;
            case "[Markers]isMarkerClusterable":
                Object a11 = methodCall.a(Param.MARKER_ID);
                this.logger.startMethodExecutionTimer(Method.MARKER_IS_CLUSTERABLE);
                this.markersUtils.isMarkerClusterable((String) a11, result);
                this.logger.sendSingleEvent(Method.MARKER_IS_CLUSTERABLE);
                break;
            case "CircleStartAnimation":
                Object a12 = methodCall.a(Param.CIRCLE_ID);
                this.logger.startMethodExecutionTimer(Method.CIRCLE_START_ANIMATION);
                this.circleUtils.startAnimation((String) a12);
                this.logger.sendSingleEvent(Method.CIRCLE_START_ANIMATION);
                break;
            case "[Markers]showInfoWindow":
                Object a13 = methodCall.a(Param.MARKER_ID);
                this.logger.startMethodExecutionTimer(Method.MARKERS_SHOW_INFO_WINDOW);
                this.markersUtils.showInfoWindow((String) a13, result);
                this.logger.sendSingleEvent(Method.MARKERS_SHOW_INFO_WINDOW);
                break;
            case "[Markers]isInfoWindowShown":
                Object a14 = methodCall.a(Param.MARKER_ID);
                this.logger.startMethodExecutionTimer(Method.MARKERS_IS_INFO_WINDOW_SHOWN);
                this.markersUtils.isInfoWindowShown((String) a14, result);
                this.logger.sendSingleEvent(Method.MARKERS_IS_INFO_WINDOW_SHOWN);
                break;
            case "clearTileCache":
                this.tileOverlayUtils.clearTileCache((String) methodCall.a(Param.TILE_OVERLAY_ID));
                result.success(null);
                break;
            default:
                onMethodCallGetters(methodCall, result);
                break;
        }
    }

    private void onMethodCallGetters(MethodCall methodCall, MethodChannel.Result result) {
        String str = methodCall.f47337a;
        str.getClass();
        switch (str) {
            case "[Map]isZoomGesturesEnabled":
                this.logger.startMethodExecutionTimer(Method.MAP_IS_ZOOM_GESTURES_ENABLED);
                result.success(Boolean.valueOf(this.huaweiMap.getUiSettings().isZoomGesturesEnabled()));
                this.logger.sendSingleEvent(Method.MAP_IS_ZOOM_GESTURES_ENABLED);
                break;
            case "[Map]getMinMaxZoomLevels":
                this.logger.startMethodExecutionTimer(Method.MAP_GET_MIN_MAX_ZOOM_LEVELS);
                ArrayList arrayList = new ArrayList();
                arrayList.add(Float.valueOf(this.huaweiMap.getMinZoomLevel()));
                arrayList.add(Float.valueOf(this.huaweiMap.getMaxZoomLevel()));
                result.success(arrayList);
                this.logger.sendSingleEvent(Method.MAP_GET_MIN_MAX_ZOOM_LEVELS);
                break;
            case "[Map]isMapToolbarEnabled":
                this.logger.startMethodExecutionTimer(Method.MAP_IS_MAP_TOOLBAR_ENABLED);
                result.success(Boolean.valueOf(this.huaweiMap.getUiSettings().isMapToolbarEnabled()));
                this.logger.sendSingleEvent(Method.MAP_IS_MAP_TOOLBAR_ENABLED);
                break;
            case "[Map]isZoomControlsEnabled":
                this.logger.startMethodExecutionTimer(Method.MAP_IS_ZOOM_CONTROLS_ENABLED);
                result.success(Boolean.valueOf(this.huaweiMap.getUiSettings().isZoomControlsEnabled()));
                this.logger.sendSingleEvent(Method.MAP_IS_ZOOM_CONTROLS_ENABLED);
                break;
            case "[Map]isDark":
                this.logger.startMethodExecutionTimer(Method.MAP_IS_DARK);
                result.success(Boolean.valueOf(this.huaweiMap.isDark()));
                this.logger.sendSingleEvent(Method.MAP_IS_DARK);
                break;
            case "[Map]isCompassEnabled":
                this.logger.startMethodExecutionTimer(Method.MAP_IS_COMPASS_ENABLED);
                result.success(Boolean.valueOf(this.huaweiMap.getUiSettings().isCompassEnabled()));
                this.logger.sendSingleEvent(Method.MAP_IS_COMPASS_ENABLED);
                break;
            case "[Map]isScrollGesturesEnabled":
                this.logger.startMethodExecutionTimer(Method.MAP_IS_SCROLL_GESTURES_ENABLED);
                result.success(Boolean.valueOf(this.huaweiMap.getUiSettings().isScrollGesturesEnabled()));
                this.logger.sendSingleEvent(Method.MAP_IS_SCROLL_GESTURES_ENABLED);
                break;
            case "[Map]isRotateGesturesEnabled":
                this.logger.startMethodExecutionTimer(Method.MAP_IS_ROTATE_GESTURES_ENABLED);
                result.success(Boolean.valueOf(this.huaweiMap.getUiSettings().isRotateGesturesEnabled()));
                this.logger.sendSingleEvent(Method.MAP_IS_ROTATE_GESTURES_ENABLED);
                break;
            case "[Map]isTrafficEnabled":
                this.logger.startMethodExecutionTimer(Method.MAP_IS_TRAFFIC_ENABLED);
                result.success(Boolean.valueOf(this.huaweiMap.isTrafficEnabled()));
                this.logger.sendSingleEvent(Method.MAP_IS_TRAFFIC_ENABLED);
                break;
            case "[Map]isMyLocationButtonEnabled":
                this.logger.startMethodExecutionTimer(Method.MAP_IS_MY_LOCATION_BUTTON_ENABLED);
                result.success(Boolean.valueOf(this.huaweiMap.getUiSettings().isMyLocationButtonEnabled()));
                this.logger.sendSingleEvent(Method.MAP_IS_MY_LOCATION_BUTTON_ENABLED);
                break;
            case "[Map]isBuildingsEnabled":
                this.logger.startMethodExecutionTimer(Method.MAP_IS_BUILDINGS_ENABLED);
                result.success(Boolean.valueOf(this.huaweiMap.isBuildingsEnabled()));
                this.logger.sendSingleEvent(Method.MAP_IS_BUILDINGS_ENABLED);
                break;
            case "[Map]getZoomLevel":
                this.logger.startMethodExecutionTimer(Method.MAP_GET_ZOOM_LEVEL);
                result.success(Float.valueOf(this.huaweiMap.getCameraPosition().zoom));
                this.logger.sendSingleEvent(Method.MAP_GET_ZOOM_LEVEL);
                break;
            case "[Map]isTiltGesturesEnabled":
                this.logger.startMethodExecutionTimer(Method.MAP_IS_TILT_GESTURES_ENABLED);
                result.success(Boolean.valueOf(this.huaweiMap.getUiSettings().isTiltGesturesEnabled()));
                this.logger.sendSingleEvent(Method.MAP_IS_TILT_GESTURES_ENABLED);
                break;
            default:
                result.notImplemented();
                break;
        }
    }

    public void animateCamera(CameraUpdate cameraUpdate) {
        this.logger.startMethodExecutionTimer("animateCamera");
        this.huaweiMap.animateCamera(cameraUpdate);
        this.logger.sendSingleEvent("animateCamera");
    }

    public CameraPosition getCameraPosition(boolean z5) {
        if (z5) {
            return this.huaweiMap.getCameraPosition();
        }
        return null;
    }

    public void init(HuaweiMap huaweiMap, List<HashMap<String, Object>> list, List<HashMap<String, Object>> list2, List<HashMap<String, Object>> list3, List<HashMap<String, Object>> list4, List<HashMap<String, Object>> list5, List<HashMap<String, Object>> list6, List<HashMap<String, Object>> list7, boolean z5, f fVar) {
        this.huaweiMap = huaweiMap;
        this.markersUtils.setMap(huaweiMap);
        this.polylineUtils.setMap(huaweiMap);
        this.polygonUtils.setMap(huaweiMap);
        this.circleUtils.setMap(huaweiMap);
        this.groundOverlayUtils.setMap(huaweiMap);
        this.tileOverlayUtils.setMap(huaweiMap);
        this.heatMapUtils.setMap(huaweiMap);
        huaweiMap.setMarkersClustering(z5);
        initComponents(list, list2, list3, list4, list5, list6, list7, fVar);
    }

    public void initCircles(List<HashMap<String, Object>> list) {
        this.circleUtils.insertMulti(list, this.messenger);
    }

    public void initComponents(List<HashMap<String, Object>> list, List<HashMap<String, Object>> list2, List<HashMap<String, Object>> list3, List<HashMap<String, Object>> list4, List<HashMap<String, Object>> list5, List<HashMap<String, Object>> list6, List<HashMap<String, Object>> list7, f fVar) {
        this.messenger = fVar;
        initMarkers(list);
        initPolylines(list2);
        initPolygons(list3);
        initCircles(list4);
        initGroundOverlays(list5);
        initTileOverlays(list6);
        initHeatMaps(list7);
    }

    public void initGroundOverlays(List<HashMap<String, Object>> list) {
        this.groundOverlayUtils.insertMulti(list);
    }

    public void initHeatMaps(List<HashMap<String, Object>> list) {
        this.heatMapUtils.insertMulti(list);
    }

    public void initMarkers(List<HashMap<String, Object>> list) {
        this.markersUtils.insertMulti(list, this.messenger);
    }

    public void initPolygons(List<HashMap<String, Object>> list) {
        this.polygonUtils.insertMulti(list);
    }

    public void initPolylines(List<HashMap<String, Object>> list) {
        this.polylineUtils.insertMulti(list);
    }

    public void initTileOverlays(List<HashMap<String, Object>> list) {
        this.tileOverlayUtils.insertMulti(list);
    }

    public void moveCamera(CameraUpdate cameraUpdate) {
        this.logger.startMethodExecutionTimer("moveCamera");
        this.huaweiMap.moveCamera(cameraUpdate);
        this.logger.sendSingleEvent("moveCamera");
    }

    public void onCircleClick(String str) {
        this.logger.startMethodExecutionTimer("onCircleClick");
        this.circleUtils.onCircleClick(str);
        this.logger.sendSingleEvent("onCircleClick");
    }

    public void onGroundOverlayClick(String str) {
        this.logger.startMethodExecutionTimer("onGroundOverlayClick");
        this.groundOverlayUtils.onGroundOverlayClick(str);
        this.logger.sendSingleEvent("onGroundOverlayClick");
    }

    public void onInfoWindowClick(String str) {
        this.logger.startMethodExecutionTimer("onInfoWindowClick");
        this.markersUtils.onInfoWindowClick(str);
        this.logger.sendSingleEvent("onInfoWindowClick");
    }

    public void onInfoWindowClose(String str) {
        this.logger.startMethodExecutionTimer("onInfoWindowClose");
        this.markersUtils.onInfoWindowClose(str);
        this.logger.sendSingleEvent("onInfoWindowClose");
    }

    public void onInfoWindowLongClick(String str) {
        this.logger.startMethodExecutionTimer("onInfoWindowLongClick");
        this.markersUtils.onInfoWindowLongClick(str);
        this.logger.sendSingleEvent("onInfoWindowLongClick");
    }

    public boolean onMarkerClick(String str) {
        return this.markersUtils.onMarkerClick(str);
    }

    public void onMarkerDrag(String str, LatLng latLng) {
        this.logger.startMethodExecutionTimer("onMarkerDrag");
        this.markersUtils.onMarkerDrag(str, latLng);
        this.logger.sendSingleEvent("onMarkerDrag");
    }

    public void onMarkerDragEnd(String str, LatLng latLng) {
        this.logger.startMethodExecutionTimer("onMarkerDragEnd");
        this.markersUtils.onMarkerDragEnd(str, latLng);
        this.logger.sendSingleEvent("onMarkerDragEnd");
    }

    public void onMarkerDragStart(String str, LatLng latLng) {
        this.logger.startMethodExecutionTimer("onMarkerDragStart");
        this.markersUtils.onMarkerDragStart(str, latLng);
        this.logger.sendSingleEvent("onMarkerDragStart");
    }

    public void onMethodCallCamera(MethodCall methodCall, MethodChannel.Result result) {
        String str = methodCall.f47337a;
        str.getClass();
        if (!str.equals(Method.MAP_SET_STYLE)) {
            if (!str.equals(Method.CAMERA_ANIMATE)) {
                onMethodCallComponents(methodCall, result);
                return;
            } else {
                animateCamera(Convert.toCameraUpdate(methodCall.a(Param.CAMERA_UPDATE), this.compactness));
                result.success(Boolean.TRUE);
                return;
            }
        }
        String str2 = (String) methodCall.f47338b;
        this.logger.startMethodExecutionTimer(Method.MAP_SET_STYLE);
        boolean mapStyle = str2 == null ? this.huaweiMap.setMapStyle(null) : this.huaweiMap.setMapStyle(new MapStyleOptions(str2));
        ArrayList arrayList = new ArrayList();
        arrayList.add(Boolean.valueOf(mapStyle));
        if (!mapStyle) {
            arrayList.add(Param.ERROR);
        }
        result.success(arrayList);
        this.logger.sendSingleEvent(Method.MAP_SET_STYLE);
    }

    public void onPolygonClick(String str) {
        this.logger.startMethodExecutionTimer("onPolygonClick");
        this.polygonUtils.onPolygonClick(str);
        this.logger.sendSingleEvent("onPolygonClick");
    }

    public void onPolylineClick(String str) {
        this.logger.startMethodExecutionTimer("onPolylineClick");
        this.polylineUtils.onPolylineClick(str);
        this.logger.sendSingleEvent("onPolylineClick");
    }
}
