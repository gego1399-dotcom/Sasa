package com.huawei.hms.flutter.map.circle;

import com.huawei.hms.maps.model.CircleOptions;
import com.huawei.hms.maps.model.LatLng;
import com.huawei.hms.maps.model.PatternItem;
import com.huawei.hms.maps.model.animation.Animation;
import java.util.List;

/* loaded from: classes4.dex */
class CircleBuilder implements CircleMethods {
    private Animation animation;
    private final CircleOptions circleOptions = new CircleOptions();
    private boolean clickable;
    private final float compactness;

    public CircleBuilder(float f6) {
        this.compactness = f6;
    }

    public CircleOptions build() {
        return this.circleOptions;
    }

    @Override // com.huawei.hms.flutter.map.circle.CircleMethods
    public void delete() {
    }

    public Animation getAnimation() {
        return this.animation;
    }

    @Override // com.huawei.hms.flutter.map.circle.CircleMethods
    public boolean isClickable() {
        return this.clickable;
    }

    @Override // com.huawei.hms.flutter.map.circle.CircleMethods
    public void setAnimation(Animation animation) {
        this.animation = animation;
    }

    @Override // com.huawei.hms.flutter.map.circle.CircleMethods
    public void setCenter(LatLng latLng) {
        this.circleOptions.center(latLng);
    }

    @Override // com.huawei.hms.flutter.map.circle.CircleMethods
    public void setClickable(boolean z5) {
        this.clickable = z5;
        this.circleOptions.clickable(z5);
    }

    @Override // com.huawei.hms.flutter.map.circle.CircleMethods
    public void setFillColor(int i10) {
        this.circleOptions.fillColor(i10);
    }

    @Override // com.huawei.hms.flutter.map.circle.CircleMethods
    public void setRadius(double d7) {
        this.circleOptions.radius(d7);
    }

    @Override // com.huawei.hms.flutter.map.circle.CircleMethods
    public void setStrokeColor(int i10) {
        this.circleOptions.strokeColor(i10);
    }

    @Override // com.huawei.hms.flutter.map.circle.CircleMethods
    public void setStrokePattern(List<PatternItem> list) {
        this.circleOptions.strokePattern(list);
    }

    @Override // com.huawei.hms.flutter.map.circle.CircleMethods
    public void setStrokeWidth(float f6) {
        this.circleOptions.strokeWidth(f6 * this.compactness);
    }

    @Override // com.huawei.hms.flutter.map.circle.CircleMethods
    public void setVisible(boolean z5) {
        this.circleOptions.visible(z5);
    }

    @Override // com.huawei.hms.flutter.map.circle.CircleMethods
    public void setZIndex(float f6) {
        this.circleOptions.zIndex(f6);
    }

    @Override // com.huawei.hms.flutter.map.circle.CircleMethods
    public void startAnimation() {
    }
}
