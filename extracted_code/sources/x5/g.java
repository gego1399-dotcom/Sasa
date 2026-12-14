package x5;

import Rh.p;
import android.app.Activity;
import android.content.Context;
import android.location.LocationManager;
import com.huawei.hms.flutter.map.constants.Param;

/* loaded from: classes3.dex */
public interface g {
    static boolean a(Context context) {
        LocationManager locationManager = (LocationManager) context.getSystemService(Param.LOCATION);
        return locationManager.isProviderEnabled("gps") || locationManager.isProviderEnabled("network");
    }

    void b(C5185a c5185a);

    void c(Activity activity, n nVar, w5.a aVar);

    void d(p pVar, p pVar2);

    boolean e(int i10, int i11);

    void f();
}
