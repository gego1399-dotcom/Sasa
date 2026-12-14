package com.huawei.hms.flutter.map.marker;

import com.huawei.hms.maps.model.BitmapDescriptor;
import com.huawei.hms.maps.model.LatLng;
import com.huawei.hms.maps.model.Marker;
import com.huawei.hms.maps.model.animation.AnimationSet;

/* loaded from: classes4.dex */
class MarkerController implements MarkerMethods {
    private final boolean clusterable;
    private final String mapMarkerId;
    private final Marker marker;

    public MarkerController(Marker marker, boolean z5) {
        this.marker = marker;
        this.mapMarkerId = marker.getId();
        this.clusterable = z5;
    }

    @Override // com.huawei.hms.flutter.map.marker.MarkerMethods
    public void delete() {
        this.marker.remove();
    }

    public String getMapMarkerId() {
        return this.mapMarkerId;
    }

    public void hideInfoWindow() {
        this.marker.hideInfoWindow();
    }

    public boolean isClickable() {
        return this.marker.isClickable();
    }

    public boolean isClusterable() {
        return this.clusterable;
    }

    public boolean isInfoWindowShown() {
        return this.marker.isInfoWindowShown();
    }

    @Override // com.huawei.hms.flutter.map.marker.MarkerMethods
    public void setAlpha(float f6) {
        this.marker.setAlpha(f6);
    }

    @Override // com.huawei.hms.flutter.map.marker.MarkerMethods
    public void setAnchor(float f6, float f10) {
        this.marker.setMarkerAnchor(f6, f10);
    }

    @Override // com.huawei.hms.flutter.map.marker.MarkerMethods
    public void setAnimationSet(AnimationSet animationSet) {
        this.marker.setAnimation(animationSet);
    }

    @Override // com.huawei.hms.flutter.map.marker.MarkerMethods
    public void setClickable(boolean z5) {
        this.marker.setClickable(z5);
    }

    @Override // com.huawei.hms.flutter.map.marker.MarkerMethods
    public void setClusterable(boolean z5) {
    }

    @Override // com.huawei.hms.flutter.map.marker.MarkerMethods
    public void setDraggable(boolean z5) {
        this.marker.setDraggable(z5);
    }

    @Override // com.huawei.hms.flutter.map.marker.MarkerMethods
    public void setFlat(boolean z5) {
        this.marker.setFlat(z5);
    }

    @Override // com.huawei.hms.flutter.map.marker.MarkerMethods
    public void setIcon(BitmapDescriptor bitmapDescriptor) {
        this.marker.setIcon(bitmapDescriptor);
    }

    @Override // com.huawei.hms.flutter.map.marker.MarkerMethods
    public void setInfoWindowAnchor(float f6, float f10) {
        this.marker.setInfoWindowAnchor(f6, f10);
    }

    @Override // com.huawei.hms.flutter.map.marker.MarkerMethods
    public void setInfoWindowText(String str, String str2) {
        this.marker.setTitle(str);
        this.marker.setSnippet(str2);
    }

    @Override // com.huawei.hms.flutter.map.marker.MarkerMethods
    public void setPosition(LatLng latLng) {
        this.marker.setPosition(latLng);
    }

    @Override // com.huawei.hms.flutter.map.marker.MarkerMethods
    public void setRotation(float f6) {
        this.marker.setRotation(f6);
    }

    @Override // com.huawei.hms.flutter.map.marker.MarkerMethods
    public void setVisible(boolean z5) {
        this.marker.setVisible(z5);
    }

    @Override // com.huawei.hms.flutter.map.marker.MarkerMethods
    public void setZIndex(float f6) {
        this.marker.setZIndex(f6);
    }

    public void showInfoWindow() {
        this.marker.showInfoWindow();
    }

    @Override // com.huawei.hms.flutter.map.marker.MarkerMethods
    public void startAnimation() {
        this.marker.startAnimation();
    }
}
