package com.huawei.hms.flutter.map.map;

import Sh.f;
import Sh.t;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import androidx.lifecycle.r;
import com.huawei.hms.flutter.map.constants.Param;
import com.huawei.hms.flutter.map.utils.Convert;
import io.flutter.plugin.platform.h;
import io.flutter.plugin.platform.i;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public class MapFactory extends i {
    private final int activityHashCode;
    private final Application application;
    private final f binaryMessenger;
    private final r lifecycle;
    private final Activity mActivity;
    private final AtomicInteger mActivityState;

    public MapFactory(AtomicInteger atomicInteger, f fVar, Activity activity, r rVar, int i10) {
        super(t.INSTANCE);
        this.mActivityState = atomicInteger;
        this.binaryMessenger = fVar;
        this.application = activity.getApplication();
        this.activityHashCode = i10;
        this.lifecycle = rVar;
        this.mActivity = activity;
    }

    @Override // io.flutter.plugin.platform.i
    public h create(Context context, int i10, Object obj) {
        Map hashMap = obj != null ? (Map) obj : new HashMap();
        MapBuilder mapBuilder = new MapBuilder(this.application);
        Convert.processHuaweiMapOptions(hashMap.get("options"), mapBuilder);
        if (hashMap.containsKey(Param.INITIAL_CAMERA_POSITION)) {
            mapBuilder.setInitialCameraPosition(Convert.toCameraPosition(hashMap.get(Param.INITIAL_CAMERA_POSITION)));
        }
        if (hashMap.containsKey(Param.MARKERS_TO_INSERT)) {
            mapBuilder.setMarkers((List) hashMap.get(Param.MARKERS_TO_INSERT));
        }
        if (hashMap.containsKey(Param.POLYGONS_TO_INSERT)) {
            mapBuilder.setPolygons((List) hashMap.get(Param.POLYGONS_TO_INSERT));
        }
        if (hashMap.containsKey(Param.POLYLINES_TO_INSERT)) {
            mapBuilder.setPolylines((List) hashMap.get(Param.POLYLINES_TO_INSERT));
        }
        if (hashMap.containsKey(Param.CIRCLES_TO_INSERT)) {
            mapBuilder.setCircles((List) hashMap.get(Param.CIRCLES_TO_INSERT));
        }
        if (hashMap.containsKey(Param.GROUND_OVERLAYS_TO_INSERT)) {
            mapBuilder.setGroundOverlays((List) hashMap.get(Param.GROUND_OVERLAYS_TO_INSERT));
        }
        if (hashMap.containsKey(Param.TILE_OVERLAYS_TO_INSERT)) {
            mapBuilder.setTileOverlays((List) hashMap.get(Param.TILE_OVERLAYS_TO_INSERT));
        }
        if (hashMap.containsKey(Param.HEAT_MAPS_TO_INSERT)) {
            mapBuilder.setHeatMaps((List) hashMap.get(Param.HEAT_MAPS_TO_INSERT));
        }
        return mapBuilder.build(i10, context, this.mActivity, this.mActivityState, this.binaryMessenger, this.application, this.lifecycle, this.activityHashCode);
    }
}
