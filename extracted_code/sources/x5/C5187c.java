package x5;

import android.content.Context;
import android.location.Location;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationCallback;
import com.google.android.gms.location.LocationResult;

/* renamed from: x5.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C5187c extends LocationCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f57402a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f57403b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C5188d f57404c;

    public C5187c(C5188d c5188d, i iVar, Context context) {
        this.f57404c = c5188d;
        this.f57402a = iVar;
        this.f57403b = context;
    }

    @Override // com.google.android.gms.location.LocationCallback
    public final synchronized void onLocationAvailability(LocationAvailability locationAvailability) {
        w5.a aVar;
        if (!locationAvailability.isLocationAvailable() && !g.a(this.f57403b) && (aVar = this.f57404c.f57411g) != null) {
            aVar.onError(3);
        }
    }

    @Override // com.google.android.gms.location.LocationCallback
    public final synchronized void onLocationResult(LocationResult locationResult) {
        if (this.f57404c.f57412h == null) {
            Log.e("FlutterGeolocator", "LocationCallback was called with empty locationResult or no positionChangedCallback was registered.");
            C5188d c5188d = this.f57404c;
            c5188d.f57407c.removeLocationUpdates(c5188d.f57406b);
            w5.a aVar = this.f57404c.f57411g;
            if (aVar != null) {
                aVar.onError(2);
            }
            return;
        }
        Location lastLocation = locationResult.getLastLocation();
        if (lastLocation == null) {
            return;
        }
        if (lastLocation.getExtras() == null) {
            lastLocation.setExtras(Bundle.EMPTY);
        }
        if (this.f57402a != null) {
            lastLocation.getExtras().putBoolean("geolocator_use_mslAltitude", this.f57402a.f57443d);
        }
        this.f57404c.f57408d.a(lastLocation);
        this.f57404c.f57412h.a(lastLocation);
    }
}
