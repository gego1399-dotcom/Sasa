package com.huawei.hms.flutter.map.map;

import android.graphics.Point;
import com.huawei.hms.maps.model.BitmapDescriptor;
import com.huawei.hms.maps.model.LatLngBounds;
import com.huawei.hms.maps.model.MyLocationStyle;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes4.dex */
public interface MapMethods {
    void setAllGesturesEnabled(Boolean bool);

    void setBuildingsEnabled(boolean z5);

    void setCameraTargetBounds(LatLngBounds latLngBounds);

    void setCircles(List<HashMap<String, Object>> list);

    void setClusterMarkerColor(Integer num);

    void setClusterMarkerIcon(BitmapDescriptor bitmapDescriptor);

    void setClusterMarkerTextColor(Integer num);

    void setCompassEnabled(boolean z5);

    void setDark(boolean z5);

    void setGestureScaleByMapCenter(boolean z5);

    void setGroundOverlays(List<HashMap<String, Object>> list);

    void setHeatMaps(List<HashMap<String, Object>> list);

    void setLiteMode(Boolean bool);

    void setLogoPadding(int i10, int i11, int i12, int i13);

    void setLogoPosition(int i10);

    void setMapToolbarEnabled(boolean z5);

    void setMapType(int i10);

    void setMarkers(List<HashMap<String, Object>> list);

    void setMarkersClustering(boolean z5);

    void setMinMaxZoomPreference(Float f6, Float f10);

    void setMyLocationButtonEnabled(boolean z5);

    void setMyLocationEnabled(boolean z5);

    void setMyLocationStyle(MyLocationStyle myLocationStyle);

    void setPadding(float f6, float f10, float f11, float f12);

    void setPointToCenter(Point point);

    void setPolygons(List<HashMap<String, Object>> list);

    void setPolylines(List<HashMap<String, Object>> list);

    void setPreviewId(String str);

    void setRotateGesturesEnabled(boolean z5);

    void setScrollGesturesEnabled(boolean z5);

    void setScrollGesturesEnabledDuringRotateOrZoom(boolean z5);

    void setStyleId(String str);

    void setTileOverlays(List<HashMap<String, Object>> list);

    void setTiltGesturesEnabled(boolean z5);

    void setTrackCameraPosition(boolean z5);

    void setTrafficEnabled(boolean z5);

    void setZoomControlsEnabled(boolean z5);

    void setZoomGesturesEnabled(boolean z5);
}
