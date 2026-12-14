package com.huawei.hms.flutter.map.circle;

import com.huawei.hms.maps.model.Circle;
import com.huawei.hms.maps.model.LatLng;
import com.huawei.hms.maps.model.PatternItem;
import com.huawei.hms.maps.model.animation.Animation;
import java.util.List;

/* loaded from: classes4.dex */
class CircleController implements CircleMethods {
    private final Circle circle;
    private final float compactness;
    private final String idOnMap;
    private boolean isClickable;

    public CircleController(Circle circle, boolean z5, float f6) {
        this.circle = circle;
        this.isClickable = z5;
        this.compactness = f6;
        this.idOnMap = circle.getId();
    }

    @Override // com.huawei.hms.flutter.map.circle.CircleMethods
    public void delete() {
        this.circle.remove();
    }

    public String getIdOnMap() {
        return this.idOnMap;
    }

    @Override // com.huawei.hms.flutter.map.circle.CircleMethods
    public boolean isClickable() {
        return this.isClickable;
    }

    @Override // com.huawei.hms.flutter.map.circle.CircleMethods
    public void setAnimation(Animation animation) {
        this.circle.setAnimation(animation);
    }

    @Override // com.huawei.hms.flutter.map.circle.CircleMethods
    public void setCenter(LatLng latLng) {
        this.circle.setCenter(latLng);
    }

    @Override // com.huawei.hms.flutter.map.circle.CircleMethods
    public void setClickable(boolean z5) {
        this.isClickable = z5;
        this.circle.setClickable(z5);
    }

    @Override // com.huawei.hms.flutter.map.circle.CircleMethods
    public void setFillColor(int i10) {
        this.circle.setFillColor(i10);
    }

    @Override // com.huawei.hms.flutter.map.circle.CircleMethods
    public void setRadius(double d7) {
        this.circle.setRadius(d7);
    }

    @Override // com.huawei.hms.flutter.map.circle.CircleMethods
    public void setStrokeColor(int i10) {
        this.circle.setStrokeColor(i10);
    }

    @Override // com.huawei.hms.flutter.map.circle.CircleMethods
    public void setStrokePattern(List<PatternItem> list) {
        this.circle.setStrokePattern(list);
    }

    @Override // com.huawei.hms.flutter.map.circle.CircleMethods
    public void setStrokeWidth(float f6) {
        this.circle.setStrokeWidth(f6 * this.compactness);
    }

    @Override // com.huawei.hms.flutter.map.circle.CircleMethods
    public void setVisible(boolean z5) {
        this.circle.setVisible(z5);
    }

    @Override // com.huawei.hms.flutter.map.circle.CircleMethods
    public void setZIndex(float f6) {
        this.circle.setZIndex(f6);
    }

    @Override // com.huawei.hms.flutter.map.circle.CircleMethods
    public void startAnimation() {
        this.circle.startAnimation();
    }
}
