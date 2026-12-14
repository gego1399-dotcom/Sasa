package com.huawei.hms.flutter.map.polyline;

import com.huawei.hms.maps.model.Cap;
import com.huawei.hms.maps.model.LatLng;
import com.huawei.hms.maps.model.PatternItem;
import com.huawei.hms.maps.model.PolylineOptions;
import java.util.List;

/* loaded from: classes4.dex */
class PolylineBuilder implements PolylineMethods {
    private boolean clickable;
    private final float compactness;
    private final PolylineOptions polylineOptions = new PolylineOptions();

    public PolylineBuilder(float f6) {
        this.compactness = f6;
    }

    public PolylineOptions build() {
        return this.polylineOptions;
    }

    @Override // com.huawei.hms.flutter.map.polyline.PolylineMethods
    public void delete() {
    }

    public boolean isClickable() {
        return this.clickable;
    }

    @Override // com.huawei.hms.flutter.map.polyline.PolylineMethods
    public void setClickable(boolean z5) {
        this.clickable = z5;
        this.polylineOptions.clickable(z5);
    }

    @Override // com.huawei.hms.flutter.map.polyline.PolylineMethods
    public void setColor(int i10) {
        this.polylineOptions.color(i10);
    }

    @Override // com.huawei.hms.flutter.map.polyline.PolylineMethods
    public void setColorValues(List<Integer> list) {
        this.polylineOptions.colorValues(list);
    }

    @Override // com.huawei.hms.flutter.map.polyline.PolylineMethods
    public void setEndCap(Cap cap) {
        this.polylineOptions.endCap(cap);
    }

    @Override // com.huawei.hms.flutter.map.polyline.PolylineMethods
    public void setGeodesic(boolean z5) {
        this.polylineOptions.geodesic(z5);
    }

    @Override // com.huawei.hms.flutter.map.polyline.PolylineMethods
    public void setGradient(boolean z5) {
        this.polylineOptions.gradient(z5);
    }

    @Override // com.huawei.hms.flutter.map.polyline.PolylineMethods
    public void setJointType(int i10) {
        this.polylineOptions.jointType(i10);
    }

    @Override // com.huawei.hms.flutter.map.polyline.PolylineMethods
    public void setPattern(List<PatternItem> list) {
        this.polylineOptions.pattern(list);
    }

    @Override // com.huawei.hms.flutter.map.polyline.PolylineMethods
    public void setPoints(List<LatLng> list) {
        this.polylineOptions.addAll(list);
    }

    @Override // com.huawei.hms.flutter.map.polyline.PolylineMethods
    public void setStartCap(Cap cap) {
        this.polylineOptions.startCap(cap);
    }

    @Override // com.huawei.hms.flutter.map.polyline.PolylineMethods
    public void setVisible(boolean z5) {
        this.polylineOptions.visible(z5);
    }

    @Override // com.huawei.hms.flutter.map.polyline.PolylineMethods
    public void setWidth(float f6) {
        this.polylineOptions.width(f6 * this.compactness);
    }

    @Override // com.huawei.hms.flutter.map.polyline.PolylineMethods
    public void setZIndex(float f6) {
        this.polylineOptions.zIndex(f6);
    }
}
