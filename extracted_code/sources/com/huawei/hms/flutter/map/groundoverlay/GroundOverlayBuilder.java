package com.huawei.hms.flutter.map.groundoverlay;

import com.huawei.hms.maps.model.BitmapDescriptor;
import com.huawei.hms.maps.model.GroundOverlayOptions;
import com.huawei.hms.maps.model.LatLng;
import com.huawei.hms.maps.model.LatLngBounds;

/* loaded from: classes4.dex */
public class GroundOverlayBuilder implements GroundOverlayMethods {
    private boolean clickable;
    private final GroundOverlayOptions groundOverlayOptions = new GroundOverlayOptions();

    public GroundOverlayOptions build() {
        return this.groundOverlayOptions;
    }

    @Override // com.huawei.hms.flutter.map.groundoverlay.GroundOverlayMethods
    public void delete() {
    }

    @Override // com.huawei.hms.flutter.map.groundoverlay.GroundOverlayMethods
    public boolean isClickable() {
        return this.clickable;
    }

    @Override // com.huawei.hms.flutter.map.groundoverlay.GroundOverlayMethods
    public void setAnchor(float f6, float f10) {
        this.groundOverlayOptions.anchor(f6, f10);
    }

    @Override // com.huawei.hms.flutter.map.groundoverlay.GroundOverlayMethods
    public void setBearing(float f6) {
        this.groundOverlayOptions.bearing(f6);
    }

    @Override // com.huawei.hms.flutter.map.groundoverlay.GroundOverlayMethods
    public void setClickable(boolean z5) {
        this.clickable = z5;
        this.groundOverlayOptions.clickable(z5);
    }

    @Override // com.huawei.hms.flutter.map.groundoverlay.GroundOverlayMethods
    public void setImage(BitmapDescriptor bitmapDescriptor) {
        this.groundOverlayOptions.image(bitmapDescriptor);
    }

    @Override // com.huawei.hms.flutter.map.groundoverlay.GroundOverlayMethods
    public void setPosition(LatLng latLng, float f6, float f10) {
        this.groundOverlayOptions.position(latLng, f6, f10);
    }

    @Override // com.huawei.hms.flutter.map.groundoverlay.GroundOverlayMethods
    public void setPositionFromBounds(LatLngBounds latLngBounds) {
        this.groundOverlayOptions.positionFromBounds(latLngBounds);
    }

    @Override // com.huawei.hms.flutter.map.groundoverlay.GroundOverlayMethods
    public void setTransparency(float f6) {
        this.groundOverlayOptions.transparency(f6);
    }

    @Override // com.huawei.hms.flutter.map.groundoverlay.GroundOverlayMethods
    public void setVisible(boolean z5) {
        this.groundOverlayOptions.visible(z5);
    }

    @Override // com.huawei.hms.flutter.map.groundoverlay.GroundOverlayMethods
    public void setZIndex(float f6) {
        this.groundOverlayOptions.zIndex(f6);
    }
}
