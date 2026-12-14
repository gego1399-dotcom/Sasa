package com.huawei.hms.maps;

import android.graphics.Point;
import android.os.RemoteException;
import com.huawei.hms.maps.internal.IProjectionDelegate;
import com.huawei.hms.maps.model.LatLng;
import com.huawei.hms.maps.model.VisibleRegion;
import com.huawei.hms.maps.utils.LogM;

/* loaded from: classes4.dex */
public final class Projection {

    /* renamed from: a, reason: collision with root package name */
    private final IProjectionDelegate f34491a;

    public Projection(IProjectionDelegate iProjectionDelegate) {
        this.f34491a = iProjectionDelegate;
    }

    public LatLng fromScreenLocation(Point point) {
        try {
            return this.f34491a.fromScreenLocation(point);
        } catch (RemoteException e10) {
            LogM.e("Projection", "fromScreenLocation: " + e10.getMessage());
            return null;
        }
    }

    public VisibleRegion getVisibleRegion() {
        try {
            return this.f34491a.getVisibleRegion();
        } catch (RemoteException e10) {
            LogM.e("Projection", "getVisibleRegion: " + e10.getMessage());
            return null;
        }
    }

    public Point toScreenLocation(LatLng latLng) {
        try {
            return this.f34491a.toScreenLocation(latLng);
        } catch (RemoteException e10) {
            LogM.e("Projection", "toScreenLocation: " + e10.getMessage());
            return null;
        }
    }
}
