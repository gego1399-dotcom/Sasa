package com.huawei.hms.flutter.map.polygon;

import com.huawei.hms.maps.model.LatLng;
import com.huawei.hms.maps.model.PatternItem;
import com.huawei.hms.maps.model.Polygon;
import java.util.List;

/* loaded from: classes4.dex */
class PolygonController implements PolygonMethods {
    private boolean clickable;
    private final float compactness;
    private final String mapPolygonId;
    private final Polygon polygon;

    public PolygonController(Polygon polygon, boolean z5, float f6) {
        this.polygon = polygon;
        this.compactness = f6;
        this.clickable = z5;
        this.mapPolygonId = polygon.getId();
    }

    @Override // com.huawei.hms.flutter.map.polygon.PolygonMethods
    public void delete() {
        this.polygon.remove();
    }

    public String getMapPolygonId() {
        return this.mapPolygonId;
    }

    public boolean isClickable() {
        return this.clickable;
    }

    @Override // com.huawei.hms.flutter.map.polygon.PolygonMethods
    public void setClickable(boolean z5) {
        this.clickable = z5;
        this.polygon.setClickable(z5);
    }

    @Override // com.huawei.hms.flutter.map.polygon.PolygonMethods
    public void setFillColor(int i10) {
        this.polygon.setFillColor(i10);
    }

    @Override // com.huawei.hms.flutter.map.polygon.PolygonMethods
    public void setGeodesic(boolean z5) {
        this.polygon.setGeodesic(z5);
    }

    @Override // com.huawei.hms.flutter.map.polygon.PolygonMethods
    public void setHoles(List<List<LatLng>> list) {
        this.polygon.setHoles(list);
    }

    @Override // com.huawei.hms.flutter.map.polygon.PolygonMethods
    public void setPoints(List<LatLng> list) {
        this.polygon.setPoints(list);
    }

    @Override // com.huawei.hms.flutter.map.polygon.PolygonMethods
    public void setStrokeColor(int i10) {
        this.polygon.setStrokeColor(i10);
    }

    @Override // com.huawei.hms.flutter.map.polygon.PolygonMethods
    public void setStrokeJointType(int i10) {
        this.polygon.setStrokeJointType(i10);
    }

    @Override // com.huawei.hms.flutter.map.polygon.PolygonMethods
    public void setStrokePattern(List<PatternItem> list) {
        this.polygon.setStrokePattern(list);
    }

    @Override // com.huawei.hms.flutter.map.polygon.PolygonMethods
    public void setStrokeWidth(float f6) {
        this.polygon.setStrokeWidth(f6 * this.compactness);
    }

    @Override // com.huawei.hms.flutter.map.polygon.PolygonMethods
    public void setVisible(boolean z5) {
        this.polygon.setVisible(z5);
    }

    @Override // com.huawei.hms.flutter.map.polygon.PolygonMethods
    public void setZIndex(float f6) {
        this.polygon.setZIndex(f6);
    }
}
