package com.huawei.hms.flutter.map.circle;

import com.huawei.hms.maps.model.LatLng;
import com.huawei.hms.maps.model.PatternItem;
import com.huawei.hms.maps.model.animation.Animation;
import java.util.List;

/* loaded from: classes4.dex */
public interface CircleMethods {
    void delete();

    boolean isClickable();

    void setAnimation(Animation animation);

    void setCenter(LatLng latLng);

    void setClickable(boolean z5);

    void setFillColor(int i10);

    void setRadius(double d7);

    void setStrokeColor(int i10);

    void setStrokePattern(List<PatternItem> list);

    void setStrokeWidth(float f6);

    void setVisible(boolean z5);

    void setZIndex(float f6);

    void startAnimation();
}
