package com.huawei.hms.flutter.map.polyline;

import com.huawei.hms.maps.model.Cap;
import com.huawei.hms.maps.model.LatLng;
import com.huawei.hms.maps.model.PatternItem;
import java.util.List;

/* loaded from: classes4.dex */
public interface PolylineMethods {
    void delete();

    void setClickable(boolean z5);

    void setColor(int i10);

    void setColorValues(List<Integer> list);

    void setEndCap(Cap cap);

    void setGeodesic(boolean z5);

    void setGradient(boolean z5);

    void setJointType(int i10);

    void setPattern(List<PatternItem> list);

    void setPoints(List<LatLng> list);

    void setStartCap(Cap cap);

    void setVisible(boolean z5);

    void setWidth(float f6);

    void setZIndex(float f6);
}
