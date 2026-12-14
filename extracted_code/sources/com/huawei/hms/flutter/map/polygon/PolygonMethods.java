package com.huawei.hms.flutter.map.polygon;

import com.huawei.hms.maps.model.LatLng;
import com.huawei.hms.maps.model.PatternItem;
import java.util.List;

/* loaded from: classes4.dex */
public interface PolygonMethods {
    void delete();

    void setClickable(boolean z5);

    void setFillColor(int i10);

    void setGeodesic(boolean z5);

    void setHoles(List<List<LatLng>> list);

    void setPoints(List<LatLng> list);

    void setStrokeColor(int i10);

    void setStrokeJointType(int i10);

    void setStrokePattern(List<PatternItem> list);

    void setStrokeWidth(float f6);

    void setVisible(boolean z5);

    void setZIndex(float f6);
}
