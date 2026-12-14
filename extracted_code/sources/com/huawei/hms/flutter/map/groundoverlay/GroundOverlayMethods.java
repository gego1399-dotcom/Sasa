package com.huawei.hms.flutter.map.groundoverlay;

import com.huawei.hms.maps.model.BitmapDescriptor;
import com.huawei.hms.maps.model.LatLng;
import com.huawei.hms.maps.model.LatLngBounds;

/* loaded from: classes4.dex */
public interface GroundOverlayMethods {
    void delete();

    boolean isClickable();

    void setAnchor(float f6, float f10);

    void setBearing(float f6);

    void setClickable(boolean z5);

    void setImage(BitmapDescriptor bitmapDescriptor);

    void setPosition(LatLng latLng, float f6, float f10);

    void setPositionFromBounds(LatLngBounds latLngBounds);

    void setTransparency(float f6);

    void setVisible(boolean z5);

    void setZIndex(float f6);
}
