package v5;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.baseflow.geolocator.GeolocatorLocationService;

/* renamed from: v5.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ServiceConnectionC5023c implements ServiceConnection {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C5024d f56630a;

    public ServiceConnectionC5023c(C5024d c5024d) {
        this.f56630a = c5024d;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (iBinder instanceof BinderC5022b) {
            GeolocatorLocationService geolocatorLocationService = ((BinderC5022b) iBinder).f56629a;
            C5024d c5024d = this.f56630a;
            c5024d.f56634d = geolocatorLocationService;
            geolocatorLocationService.f24295f = c5024d.f56632b;
            geolocatorLocationService.f24292c++;
            h hVar = c5024d.f56636f;
            if (hVar != null) {
                hVar.f56659e = geolocatorLocationService;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        C5024d c5024d = this.f56630a;
        GeolocatorLocationService geolocatorLocationService = c5024d.f56634d;
        if (geolocatorLocationService != null) {
            geolocatorLocationService.f24294e = null;
            c5024d.f56634d = null;
        }
    }
}
