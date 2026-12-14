package com.huawei.hms.flutter.map.polyline;

import com.huawei.hms.maps.model.Cap;
import com.huawei.hms.maps.model.LatLng;
import com.huawei.hms.maps.model.PatternItem;
import com.huawei.hms.maps.model.Polyline;
import java.util.List;

/* loaded from: classes4.dex */
class PolylineController implements PolylineMethods {
    private boolean clickable;
    private final float compactness;
    private final String mapPolylineId;
    private final Polyline polyline;

    public PolylineController(Polyline polyline, boolean z5, float f6) {
        this.polyline = polyline;
        this.clickable = z5;
        this.compactness = f6;
        this.mapPolylineId = polyline.getId();
    }

    @Override // com.huawei.hms.flutter.map.polyline.PolylineMethods
    public void delete() {
        this.polyline.remove();
    }

    public String getMapPolylineId() {
        return this.mapPolylineId;
    }

    public boolean isClickable() {
        return this.clickable;
    }

    @Override // com.huawei.hms.flutter.map.polyline.PolylineMethods
    public void setClickable(boolean z5) {
        this.clickable = z5;
        this.polyline.setClickable(z5);
    }

    @Override // com.huawei.hms.flutter.map.polyline.PolylineMethods
    public void setColor(int i10) {
        this.polyline.setColor(i10);
    }

    @Override // com.huawei.hms.flutter.map.polyline.PolylineMethods
    public void setColorValues(List<Integer> list) {
        this.polyline.setColorValues(list);
    }

    @Override // com.huawei.hms.flutter.map.polyline.PolylineMethods
    public void setEndCap(Cap cap) {
        this.polyline.setEndCap(cap);
    }

    @Override // com.huawei.hms.flutter.map.polyline.PolylineMethods
    public void setGeodesic(boolean z5) {
        this.polyline.setGeodesic(z5);
    }

    @Override // com.huawei.hms.flutter.map.polyline.PolylineMethods
    public void setGradient(boolean z5) {
        this.polyline.setGradient(z5);
    }

    @Override // com.huawei.hms.flutter.map.polyline.PolylineMethods
    public void setJointType(int i10) {
        this.polyline.setJointType(i10);
    }

    @Override // com.huawei.hms.flutter.map.polyline.PolylineMethods
    public void setPattern(List<PatternItem> list) {
        this.polyline.setPattern(list);
    }

    @Override // com.huawei.hms.flutter.map.polyline.PolylineMethods
    public void setPoints(List<LatLng> list) {
        this.polyline.setPoints(list);
    }

    @Override // com.huawei.hms.flutter.map.polyline.PolylineMethods
    public void setStartCap(Cap cap) {
        this.polyline.setStartCap(cap);
    }

    @Override // com.huawei.hms.flutter.map.polyline.PolylineMethods
    public void setVisible(boolean z5) {
        this.polyline.setVisible(z5);
    }

    @Override // com.huawei.hms.flutter.map.polyline.PolylineMethods
    public void setWidth(float f6) {
        this.polyline.setWidth(f6 * this.compactness);
    }

    @Override // com.huawei.hms.flutter.map.polyline.PolylineMethods
    public void setZIndex(float f6) {
        this.polyline.setZIndex(f6);
    }
}
