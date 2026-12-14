package com.huawei.hms.maps.utils;

import android.content.Context;
import android.graphics.Bitmap;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;

/* loaded from: classes4.dex */
public class mad extends maa {

    /* renamed from: a, reason: collision with root package name */
    public static final mad f34767a = new mad(BitmapDescriptorFactory.HUE_RED);

    /* renamed from: b, reason: collision with root package name */
    private final float f34768b;

    public mad(float f6) {
        this.f34768b = f6 > 180.0f ? f6 - 360.0f : f6;
    }

    @Override // com.huawei.hms.maps.utils.maa
    public Bitmap a(Context context) {
        return null;
    }
}
