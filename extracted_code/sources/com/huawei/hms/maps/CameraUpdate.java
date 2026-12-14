package com.huawei.hms.maps;

import com.huawei.hms.maps.model.CameraUpdateParam;

/* loaded from: classes4.dex */
public final class CameraUpdate {

    /* renamed from: a, reason: collision with root package name */
    private CameraUpdateParam f34376a;

    public CameraUpdate(CameraUpdateParam cameraUpdateParam) {
        if (cameraUpdateParam == null) {
            throw new NullPointerException("Object is null");
        }
        this.f34376a = cameraUpdateParam;
    }

    @Deprecated
    public CameraUpdateParam getCameraUpdate() {
        return this.f34376a;
    }

    public CameraUpdateParam getCameraUpdateParam() {
        return this.f34376a;
    }
}
