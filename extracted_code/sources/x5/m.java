package x5;

import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.location.OnNmeaMessageListener;
import android.os.Bundle;
import android.os.Handler;
import com.huawei.hms.flutter.map.constants.Param;
import java.util.Calendar;

/* loaded from: classes3.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public final Context f57448a;

    /* renamed from: b, reason: collision with root package name */
    public final LocationManager f57449b;

    /* renamed from: c, reason: collision with root package name */
    public final i f57450c;

    /* renamed from: f, reason: collision with root package name */
    public String f57453f;

    /* renamed from: g, reason: collision with root package name */
    public double f57454g;

    /* renamed from: h, reason: collision with root package name */
    public double f57455h;

    /* renamed from: i, reason: collision with root package name */
    public Calendar f57456i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f57457j = false;

    /* renamed from: d, reason: collision with root package name */
    public final k f57451d = new OnNmeaMessageListener() { // from class: x5.k
        @Override // android.location.OnNmeaMessageListener
        public final void onNmeaMessage(String str, long j10) {
            m mVar = m.this;
            mVar.getClass();
            if (str.trim().matches("^\\$..GGA.*$")) {
                mVar.f57453f = str;
                mVar.f57456i = Calendar.getInstance();
            }
        }
    };

    /* renamed from: e, reason: collision with root package name */
    public final l f57452e = new l(this);

    /* JADX WARN: Type inference failed for: r2v3, types: [x5.k] */
    public m(Context context, i iVar) {
        this.f57448a = context;
        this.f57450c = iVar;
        this.f57449b = (LocationManager) context.getSystemService(Param.LOCATION);
    }

    public final void a(Location location) {
        i iVar;
        if (location == null) {
            return;
        }
        if (location.getExtras() == null) {
            location.setExtras(Bundle.EMPTY);
        }
        location.getExtras().putDouble("geolocator_mslSatelliteCount", this.f57454g);
        location.getExtras().putDouble("geolocator_mslSatellitesUsedInFix", this.f57455h);
        if (this.f57453f == null || (iVar = this.f57450c) == null || !this.f57457j) {
            return;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.add(13, -5);
        Calendar calendar2 = this.f57456i;
        if ((calendar2 == null || !calendar2.before(calendar)) && iVar.f57443d) {
            String[] split = this.f57453f.split(",");
            String str = split[0];
            if (!this.f57453f.trim().matches("^\\$..GGA.*$") || split.length <= 9 || split[9].isEmpty()) {
                return;
            }
            double parseDouble = Double.parseDouble(split[9]);
            if (location.getExtras() == null) {
                location.setExtras(Bundle.EMPTY);
            }
            location.getExtras().putDouble("geolocator_mslAltitude", parseDouble);
        }
    }

    public final void b() {
        LocationManager locationManager;
        if (this.f57457j || this.f57450c == null || (locationManager = this.f57449b) == null || this.f57448a.checkSelfPermission("android.permission.ACCESS_FINE_LOCATION") != 0) {
            return;
        }
        locationManager.addNmeaListener(this.f57451d, (Handler) null);
        locationManager.registerGnssStatusCallback(this.f57452e, (Handler) null);
        this.f57457j = true;
    }
}
