package com.huawei.hms.maps.internal;

import android.location.Location;
import android.os.RemoteException;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.huawei.hms.maps.LocationSource;
import com.huawei.hms.maps.internal.ILocationSourceDelegate;
import com.huawei.hms.maps.utils.LogM;

/* loaded from: classes4.dex */
public class maa extends ILocationSourceDelegate.Stub {

    /* renamed from: a, reason: collision with root package name */
    private LocationSource f34542a;

    /* renamed from: com.huawei.hms.maps.internal.maa$maa, reason: collision with other inner class name */
    public static class C0006maa implements LocationSource.OnLocationChangedListener {

        /* renamed from: a, reason: collision with root package name */
        IOnLocationChangeListener f34543a;

        public C0006maa(IOnLocationChangeListener iOnLocationChangeListener) {
            this.f34543a = iOnLocationChangeListener;
        }

        @Override // com.huawei.hms.maps.LocationSource.OnLocationChangedListener
        public void onLocationChanged(Location location) {
            try {
                this.f34543a.onLocationChange(location);
            } catch (RemoteException unused) {
                LogM.e("LocationSourceDelegate", "onLocationChanged RemoteException ");
            }
        }
    }

    public maa(LocationSource locationSource) {
        this.f34542a = locationSource;
    }

    @Override // com.huawei.hms.maps.internal.ILocationSourceDelegate
    public void activate(IOnLocationChangeListener iOnLocationChangeListener) {
        LogM.d("LocationSourceDelegate", AppMeasurementSdk.ConditionalUserProperty.ACTIVE);
        this.f34542a.activate(new C0006maa(iOnLocationChangeListener));
    }

    @Override // com.huawei.hms.maps.internal.ILocationSourceDelegate
    public void deactivate() {
        LogM.d("LocationSourceDelegate", "deactivate");
        this.f34542a.deactivate();
    }
}
