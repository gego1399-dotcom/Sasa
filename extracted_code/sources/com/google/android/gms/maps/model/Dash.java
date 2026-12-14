package com.google.android.gms.maps.model;

import com.huawei.hms.maps.model.BitmapDescriptorFactory;

/* loaded from: classes3.dex */
public final class Dash extends PatternItem {

    /* renamed from: c, reason: collision with root package name */
    public final float f30709c;

    public Dash(float f6) {
        super(0, Float.valueOf(Math.max(f6, BitmapDescriptorFactory.HUE_RED)));
        this.f30709c = Math.max(f6, BitmapDescriptorFactory.HUE_RED);
    }

    @Override // com.google.android.gms.maps.model.PatternItem
    public final String toString() {
        return "[Dash: length=" + this.f30709c + "]";
    }
}
