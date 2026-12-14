package com.huawei.hms.flutter.map.marker;

import com.huawei.hms.maps.model.BitmapDescriptor;
import com.huawei.hms.maps.model.LatLng;
import com.huawei.hms.maps.model.MarkerOptions;
import com.huawei.hms.maps.model.animation.AnimationSet;

/* loaded from: classes4.dex */
class MarkerBuilder implements MarkerMethods {
    private AnimationSet animationSet;
    private final MarkerOptions markerOptions = new MarkerOptions();

    public MarkerOptions build() {
        return this.markerOptions;
    }

    @Override // com.huawei.hms.flutter.map.marker.MarkerMethods
    public void delete() {
    }

    public AnimationSet getAnimationSet() {
        return this.animationSet;
    }

    public boolean isClickable() {
        return this.markerOptions.isClickable();
    }

    public boolean isClusterable() {
        return this.markerOptions.ismClusterable();
    }

    @Override // com.huawei.hms.flutter.map.marker.MarkerMethods
    public void setAlpha(float f6) {
        this.markerOptions.alpha(f6);
    }

    @Override // com.huawei.hms.flutter.map.marker.MarkerMethods
    public void setAnchor(float f6, float f10) {
        this.markerOptions.anchorMarker(f6, f10);
    }

    @Override // com.huawei.hms.flutter.map.marker.MarkerMethods
    public void setAnimationSet(AnimationSet animationSet) {
        this.animationSet = animationSet;
    }

    @Override // com.huawei.hms.flutter.map.marker.MarkerMethods
    public void setClickable(boolean z5) {
        this.markerOptions.clickable(z5);
    }

    @Override // com.huawei.hms.flutter.map.marker.MarkerMethods
    public void setClusterable(boolean z5) {
        this.markerOptions.clusterable(z5);
    }

    @Override // com.huawei.hms.flutter.map.marker.MarkerMethods
    public void setDraggable(boolean z5) {
        this.markerOptions.draggable(z5);
    }

    @Override // com.huawei.hms.flutter.map.marker.MarkerMethods
    public void setFlat(boolean z5) {
        this.markerOptions.flat(z5);
    }

    @Override // com.huawei.hms.flutter.map.marker.MarkerMethods
    public void setIcon(BitmapDescriptor bitmapDescriptor) {
        this.markerOptions.icon(bitmapDescriptor);
    }

    @Override // com.huawei.hms.flutter.map.marker.MarkerMethods
    public void setInfoWindowAnchor(float f6, float f10) {
        this.markerOptions.infoWindowAnchor(f6, f10);
    }

    @Override // com.huawei.hms.flutter.map.marker.MarkerMethods
    public void setInfoWindowText(String str, String str2) {
        this.markerOptions.title(str);
        this.markerOptions.snippet(str2);
    }

    @Override // com.huawei.hms.flutter.map.marker.MarkerMethods
    public void setPosition(LatLng latLng) {
        this.markerOptions.position(latLng);
    }

    @Override // com.huawei.hms.flutter.map.marker.MarkerMethods
    public void setRotation(float f6) {
        this.markerOptions.rotation(f6);
    }

    @Override // com.huawei.hms.flutter.map.marker.MarkerMethods
    public void setVisible(boolean z5) {
        this.markerOptions.visible(z5);
    }

    @Override // com.huawei.hms.flutter.map.marker.MarkerMethods
    public void setZIndex(float f6) {
        this.markerOptions.zIndex(f6);
    }

    @Override // com.huawei.hms.flutter.map.marker.MarkerMethods
    public void startAnimation() {
    }
}
