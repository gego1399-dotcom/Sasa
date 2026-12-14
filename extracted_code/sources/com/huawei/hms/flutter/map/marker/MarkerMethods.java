package com.huawei.hms.flutter.map.marker;

import com.huawei.hms.maps.model.BitmapDescriptor;
import com.huawei.hms.maps.model.LatLng;
import com.huawei.hms.maps.model.animation.AnimationSet;

/* loaded from: classes4.dex */
public interface MarkerMethods {
    void delete();

    void setAlpha(float f6);

    void setAnchor(float f6, float f10);

    void setAnimationSet(AnimationSet animationSet);

    void setClickable(boolean z5);

    void setClusterable(boolean z5);

    void setDraggable(boolean z5);

    void setFlat(boolean z5);

    void setIcon(BitmapDescriptor bitmapDescriptor);

    void setInfoWindowAnchor(float f6, float f10);

    void setInfoWindowText(String str, String str2);

    void setPosition(LatLng latLng);

    void setRotation(float f6);

    void setVisible(boolean z5);

    void setZIndex(float f6);

    void startAnimation();
}
