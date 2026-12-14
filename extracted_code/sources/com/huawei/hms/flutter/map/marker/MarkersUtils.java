package com.huawei.hms.flutter.map.marker;

import Sh.f;
import android.app.Application;
import com.huawei.hms.flutter.map.constants.Method;
import com.huawei.hms.flutter.map.constants.Param;
import com.huawei.hms.flutter.map.logger.HMSLogger;
import com.huawei.hms.flutter.map.utils.Convert;
import com.huawei.hms.flutter.map.utils.ToJson;
import com.huawei.hms.maps.HuaweiMap;
import com.huawei.hms.maps.model.LatLng;
import com.huawei.hms.maps.model.Marker;
import com.huawei.hms.maps.model.MarkerOptions;
import io.flutter.plugin.common.MethodChannel;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes4.dex */
public class MarkersUtils {
    private HuaweiMap huaweiMap;
    private final HMSLogger logger;
    private final MethodChannel mChannel;
    private f messenger;
    private final Map<String, MarkerController> idsOnMap = new HashMap();
    private final Map<String, String> ids = new HashMap();

    public MarkersUtils(MethodChannel methodChannel, Application application) {
        this.mChannel = methodChannel;
        this.logger = HMSLogger.getInstance(application);
    }

    private static String getId(HashMap<String, Object> hashMap) {
        return (String) hashMap.get(Param.MARKER_ID);
    }

    private void insert(HashMap<String, Object> hashMap, f fVar) {
        if (this.huaweiMap == null || hashMap == null) {
            return;
        }
        MarkerBuilder markerBuilder = new MarkerBuilder();
        String processMarkerOptions = Convert.processMarkerOptions(hashMap, markerBuilder, fVar);
        MarkerOptions build = markerBuilder.build();
        this.logger.startMethodExecutionTimer("addMarker");
        Marker addMarker = this.huaweiMap.addMarker(build);
        this.logger.sendSingleEvent("addMarker");
        MarkerController markerController = new MarkerController(addMarker, markerBuilder.isClusterable());
        markerController.setAnimationSet(markerBuilder.getAnimationSet());
        this.idsOnMap.put(processMarkerOptions, markerController);
        this.ids.put(addMarker.getId(), processMarkerOptions);
    }

    private static HashMap<String, Object> markerIdToJson(String str) {
        if (str == null) {
            return null;
        }
        HashMap<String, Object> hashMap = new HashMap<>();
        hashMap.put(Param.MARKER_ID, str);
        return hashMap;
    }

    private void update(HashMap<String, Object> hashMap) {
        if (hashMap == null) {
            return;
        }
        MarkerController markerController = this.idsOnMap.get(getId(hashMap));
        if (markerController != null) {
            Convert.processMarkerOptions(hashMap, markerController, this.messenger);
        }
    }

    public void deleteMulti(List<String> list) {
        MarkerController remove;
        if (list == null) {
            return;
        }
        for (String str : list) {
            if (str != null && (remove = this.idsOnMap.remove(str)) != null) {
                this.logger.startMethodExecutionTimer("removeMarker");
                remove.delete();
                this.logger.sendSingleEvent("removeMarker");
                this.ids.remove(remove.getMapMarkerId());
            }
        }
    }

    public void hideInfoWindow(String str, MethodChannel.Result result) {
        MarkerController markerController = this.idsOnMap.get(str);
        if (markerController == null) {
            return;
        }
        markerController.hideInfoWindow();
        result.success(null);
    }

    public void insertMulti(List<HashMap<String, Object>> list, f fVar) {
        this.messenger = fVar;
        if (list == null) {
            return;
        }
        Iterator<HashMap<String, Object>> it = list.iterator();
        while (it.hasNext()) {
            insert(it.next(), fVar);
        }
    }

    public void isInfoWindowShown(String str, MethodChannel.Result result) {
        MarkerController markerController = this.idsOnMap.get(str);
        if (markerController == null) {
            return;
        }
        result.success(Boolean.valueOf(markerController.isInfoWindowShown()));
    }

    public void isMarkerClusterable(String str, MethodChannel.Result result) {
        MarkerController markerController = this.idsOnMap.get(str);
        if (markerController == null) {
            return;
        }
        result.success(Boolean.valueOf(markerController.isClusterable()));
    }

    public void onInfoWindowClick(String str) {
        String str2 = this.ids.get(str);
        if (str2 == null) {
            return;
        }
        this.mChannel.a(Method.INFO_WINDOW_CLICK, markerIdToJson(str2), null);
    }

    public void onInfoWindowClose(String str) {
        String str2 = this.ids.get(str);
        if (str2 == null) {
            return;
        }
        this.mChannel.a(Method.INFO_WINDOW_CLOSE, markerIdToJson(str2), null);
    }

    public void onInfoWindowLongClick(String str) {
        String str2 = this.ids.get(str);
        if (str2 == null) {
            return;
        }
        this.mChannel.a(Method.INFO_WINDOW_LONG_CLICK, markerIdToJson(str2), null);
    }

    public boolean onMarkerClick(String str) {
        this.logger.startMethodExecutionTimer("onMarkerClick");
        String str2 = this.ids.get(str);
        if (str2 == null) {
            return false;
        }
        this.mChannel.a(Method.MARKER_CLICK, markerIdToJson(str2), null);
        this.logger.sendSingleEvent("onMarkerClick");
        MarkerController markerController = this.idsOnMap.get(str2);
        if (markerController == null) {
            return false;
        }
        markerController.showInfoWindow();
        return markerController.isClickable();
    }

    public void onMarkerDrag(String str, LatLng latLng) {
        String str2 = this.ids.get(str);
        if (str2 == null) {
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put(Param.MARKER_ID, str2);
        hashMap.put(Param.POSITION, ToJson.latLng(latLng));
        this.mChannel.a(Method.MARKER_ON_DRAG, hashMap, null);
    }

    public void onMarkerDragEnd(String str, LatLng latLng) {
        String str2 = this.ids.get(str);
        if (str2 == null) {
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put(Param.MARKER_ID, str2);
        hashMap.put(Param.POSITION, ToJson.latLng(latLng));
        this.mChannel.a(Method.MARKER_ON_DRAG_END, hashMap, null);
    }

    public void onMarkerDragStart(String str, LatLng latLng) {
        String str2 = this.ids.get(str);
        if (str2 == null) {
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put(Param.MARKER_ID, str2);
        hashMap.put(Param.POSITION, ToJson.latLng(latLng));
        this.mChannel.a(Method.MARKER_ON_DRAG_START, hashMap, null);
    }

    public void setMap(HuaweiMap huaweiMap) {
        this.huaweiMap = huaweiMap;
    }

    public void showInfoWindow(String str, MethodChannel.Result result) {
        MarkerController markerController = this.idsOnMap.get(str);
        if (markerController == null) {
            return;
        }
        markerController.showInfoWindow();
        result.success(null);
    }

    public void startAnimation(String str) {
        MarkerController markerController = this.idsOnMap.get(str);
        if (markerController != null) {
            markerController.startAnimation();
        }
    }

    public void updateMulti(List<HashMap<String, Object>> list) {
        if (list == null) {
            return;
        }
        Iterator<HashMap<String, Object>> it = list.iterator();
        while (it.hasNext()) {
            update(it.next());
        }
    }
}
