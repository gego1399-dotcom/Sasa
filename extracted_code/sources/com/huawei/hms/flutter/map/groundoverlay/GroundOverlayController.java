package com.huawei.hms.flutter.map.groundoverlay;

import com.huawei.hms.maps.model.BitmapDescriptor;
import com.huawei.hms.maps.model.GroundOverlay;
import com.huawei.hms.maps.model.LatLng;
import com.huawei.hms.maps.model.LatLngBounds;

/* loaded from: classes4.dex */
public class GroundOverlayController implements GroundOverlayMethods {
    private final boolean clickable;
    private final GroundOverlay groundOverlay;
    private final String mapGroundOverlayId;

    public GroundOverlayController(GroundOverlay groundOverlay, boolean z5) {
        this.groundOverlay = groundOverlay;
        this.clickable = z5;
        this.mapGroundOverlayId = groundOverlay.getId();
    }

    @Override // com.huawei.hms.flutter.map.groundoverlay.GroundOverlayMethods
    public void delete() {
        this.groundOverlay.remove();
    }

    public String getMapGroundOverlayId() {
        return this.mapGroundOverlayId;
    }

    @Override // com.huawei.hms.flutter.map.groundoverlay.GroundOverlayMethods
    public boolean isClickable() {
        return this.clickable;
    }

    @Override // com.huawei.hms.flutter.map.groundoverlay.GroundOverlayMethods
    public void setAnchor(float f6, float f10) {
    }

    @Override // com.huawei.hms.flutter.map.groundoverlay.GroundOverlayMethods
    public void setBearing(float f6) {
        this.groundOverlay.setBearing(f6);
    }

    @Override // com.huawei.hms.flutter.map.groundoverlay.GroundOverlayMethods
    public void setClickable(boolean z5) {
        this.groundOverlay.setClickable(z5);
    }

    @Override // com.huawei.hms.flutter.map.groundoverlay.GroundOverlayMethods
    public void setImage(BitmapDescriptor bitmapDescriptor) {
        this.groundOverlay.setImage(bitmapDescriptor);
    }

    @Override // com.huawei.hms.flutter.map.groundoverlay.GroundOverlayMethods
    public void setPosition(LatLng latLng, float f6, float f10) {
        this.groundOverlay.setPosition(latLng);
        this.groundOverlay.setDimensions(f6, f10);
    }

    @Override // com.huawei.hms.flutter.map.groundoverlay.GroundOverlayMethods
    public void setPositionFromBounds(LatLngBounds latLngBounds) {
        this.groundOverlay.setPositionFromBounds(latLngBounds);
    }

    @Override // com.huawei.hms.flutter.map.groundoverlay.GroundOverlayMethods
    public void setTransparency(float f6) {
        this.groundOverlay.setTransparency(f6);
    }

    @Override // com.huawei.hms.flutter.map.groundoverlay.GroundOverlayMethods
    public void setVisible(boolean z5) {
        this.groundOverlay.setVisible(z5);
    }

    @Override // com.huawei.hms.flutter.map.groundoverlay.GroundOverlayMethods
    public void setZIndex(float f6) {
        this.groundOverlay.setZIndex(f6);
    }
}
