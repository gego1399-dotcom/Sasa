package com.huawei.hms.maps.model;

/* loaded from: classes4.dex */
public final class Dash extends PatternItem {
    public static final float MIN_LENGTH = 0.0f;

    public Dash(float f6) {
        super(0, Math.max(f6, BitmapDescriptorFactory.HUE_RED));
    }

    @Override // com.huawei.hms.maps.model.PatternItem
    public String toString() {
        return "Type is Dash and the paramLength is" + String.valueOf(this.length);
    }
}
