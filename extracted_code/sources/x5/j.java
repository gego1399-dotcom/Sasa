package x5;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.location.LocationManager;
import com.huawei.hms.flutter.map.constants.Param;

/* loaded from: classes3.dex */
public final class j extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public final Sh.h f57444a;

    /* renamed from: b, reason: collision with root package name */
    public int f57445b;

    public j(Sh.h hVar) {
        this.f57444a = hVar;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if ("android.location.PROVIDERS_CHANGED".equals(intent.getAction())) {
            LocationManager locationManager = (LocationManager) context.getSystemService(Param.LOCATION);
            boolean isProviderEnabled = locationManager.isProviderEnabled("gps");
            boolean isProviderEnabled2 = locationManager.isProviderEnabled("network");
            Sh.h hVar = this.f57444a;
            if (isProviderEnabled || isProviderEnabled2) {
                int i10 = this.f57445b;
                if (i10 == 0 || i10 == 1) {
                    this.f57445b = 2;
                    hVar.success(1);
                    return;
                }
                return;
            }
            int i11 = this.f57445b;
            if (i11 == 0 || i11 == 2) {
                this.f57445b = 1;
                hVar.success(0);
            }
        }
    }
}
