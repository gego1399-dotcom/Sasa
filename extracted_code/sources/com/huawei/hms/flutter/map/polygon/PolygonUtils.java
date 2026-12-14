package com.huawei.hms.flutter.map.polygon;

import android.app.Application;
import com.huawei.hms.flutter.map.constants.Method;
import com.huawei.hms.flutter.map.constants.Param;
import com.huawei.hms.flutter.map.logger.HMSLogger;
import com.huawei.hms.flutter.map.utils.Convert;
import com.huawei.hms.flutter.map.utils.ToJson;
import com.huawei.hms.maps.HuaweiMap;
import com.huawei.hms.maps.model.Polygon;
import com.huawei.hms.maps.model.PolygonOptions;
import io.flutter.plugin.common.MethodChannel;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes4.dex */
public class PolygonUtils {
    private final float compactness;
    private HuaweiMap huaweiMap;
    private final HMSLogger logger;
    private final MethodChannel mChannel;
    private final Map<String, PolygonController> idsOnMap = new HashMap();
    private final Map<String, String> ids = new HashMap();

    public PolygonUtils(MethodChannel methodChannel, float f6, Application application) {
        this.mChannel = methodChannel;
        this.compactness = f6;
        this.logger = HMSLogger.getInstance(application);
    }

    private static String getId(HashMap<String, Object> hashMap) {
        return (String) hashMap.get(Param.POLYGON_ID);
    }

    private void insert(HashMap<String, Object> hashMap) {
        if (this.huaweiMap == null || hashMap == null) {
            return;
        }
        PolygonBuilder polygonBuilder = new PolygonBuilder(this.compactness);
        String processPolygonOptions = Convert.processPolygonOptions(hashMap, polygonBuilder);
        PolygonOptions build = polygonBuilder.build();
        this.logger.startMethodExecutionTimer("addPolygon");
        Polygon addPolygon = this.huaweiMap.addPolygon(build);
        this.logger.sendSingleEvent("addPolygon");
        this.idsOnMap.put(processPolygonOptions, new PolygonController(addPolygon, polygonBuilder.isClickable(), this.compactness));
        this.ids.put(addPolygon.getId(), processPolygonOptions);
    }

    private void update(HashMap<String, Object> hashMap) {
        if (hashMap == null) {
            return;
        }
        PolygonController polygonController = this.idsOnMap.get(getId(hashMap));
        if (polygonController == null) {
            return;
        }
        Convert.processPolygonOptions(hashMap, polygonController);
    }

    public void deleteMulti(List<String> list) {
        PolygonController remove;
        if (list == null) {
            return;
        }
        for (String str : list) {
            if (str != null && (remove = this.idsOnMap.remove(str)) != null) {
                this.logger.startMethodExecutionTimer("removePolygon");
                remove.delete();
                this.logger.sendSingleEvent("removePolygon");
                this.ids.remove(remove.getMapPolygonId());
            }
        }
    }

    public void insertMulti(List<HashMap<String, Object>> list) {
        if (list == null) {
            return;
        }
        Iterator<HashMap<String, Object>> it = list.iterator();
        while (it.hasNext()) {
            insert(it.next());
        }
    }

    public boolean onPolygonClick(String str) {
        String str2 = this.ids.get(str);
        if (str2 == null) {
            return false;
        }
        this.mChannel.a(Method.POLYGON_CLICK, ToJson.polygonId(str2), null);
        PolygonController polygonController = this.idsOnMap.get(str2);
        return polygonController != null && polygonController.isClickable();
    }

    public void setMap(HuaweiMap huaweiMap) {
        this.huaweiMap = huaweiMap;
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
