package com.google.android.gms.maps.model;

import com.huawei.hms.maps.model.BitmapDescriptorFactory;

/* loaded from: classes3.dex */
public final class Gap extends PatternItem {

    /* renamed from: c, reason: collision with root package name */
    public final float f30710c;

    public Gap(float f6) {
        super(2, Float.valueOf(Math.max(f6, BitmapDescriptorFactory.HUE_RED)));
        this.f30710c = Math.max(f6, BitmapDescriptorFactory.HUE_RED);
    }

    @Override // com.google.android.gms.maps.model.PatternItem
    public final String toString() {
        return "[Gap: length=" + this.f30710c + "]";
    }
}
