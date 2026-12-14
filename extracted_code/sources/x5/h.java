package x5;

import C2.AbstractC0226t;
import Rd.A0;
import Rh.p;
import android.app.Activity;
import android.content.Context;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.location.LocationRequest;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.internal.measurement.AbstractC2205j0;
import com.huawei.hms.flutter.map.constants.Param;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import g0.AbstractC3328c;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* loaded from: classes3.dex */
public final class h implements g, LocationListener {

    /* renamed from: a, reason: collision with root package name */
    public final LocationManager f57431a;

    /* renamed from: b, reason: collision with root package name */
    public final m f57432b;

    /* renamed from: c, reason: collision with root package name */
    public final i f57433c;

    /* renamed from: d, reason: collision with root package name */
    public final Context f57434d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f57435e = false;

    /* renamed from: f, reason: collision with root package name */
    public Location f57436f;

    /* renamed from: g, reason: collision with root package name */
    public String f57437g;

    /* renamed from: h, reason: collision with root package name */
    public n f57438h;

    /* renamed from: i, reason: collision with root package name */
    public w5.a f57439i;

    public h(Context context, i iVar) {
        this.f57431a = (LocationManager) context.getSystemService(Param.LOCATION);
        this.f57433c = iVar;
        this.f57434d = context;
        this.f57432b = new m(context, iVar);
    }

    public static boolean g(Location location, Location location2) {
        if (location2 == null) {
            return true;
        }
        long time = location.getTime() - location2.getTime();
        boolean z5 = time > 120000;
        boolean z6 = time < -120000;
        boolean z10 = time > 0;
        if (z5) {
            return true;
        }
        if (z6) {
            return false;
        }
        float accuracy = (int) (location.getAccuracy() - location2.getAccuracy());
        boolean z11 = accuracy > BitmapDescriptorFactory.HUE_RED;
        boolean z12 = accuracy < BitmapDescriptorFactory.HUE_RED;
        boolean z13 = accuracy > 200.0f;
        boolean equals = location.getProvider() != null ? location.getProvider().equals(location2.getProvider()) : false;
        if (z12) {
            return true;
        }
        if (!z10 || z11) {
            return z10 && !z13 && equals;
        }
        return true;
    }

    @Override // x5.g
    public final void b(C5185a c5185a) {
        io.flutter.plugin.common.a aVar = c5185a.f57393a;
        if (this.f57431a == null) {
            aVar.success(Boolean.FALSE);
        } else {
            aVar.success(Boolean.valueOf(g.a(this.f57434d)));
        }
    }

    @Override // x5.g
    public final void c(Activity activity, n nVar, w5.a aVar) {
        long j10;
        float f6;
        long j11;
        int i10;
        String str;
        int i11;
        if (!g.a(this.f57434d)) {
            aVar.onError(3);
            return;
        }
        this.f57438h = nVar;
        this.f57439i = aVar;
        int i12 = 5;
        i iVar = this.f57433c;
        if (iVar != null) {
            float f10 = iVar.f57441b;
            int i13 = iVar.f57440a;
            long j12 = i13 == 1 ? Long.MAX_VALUE : iVar.f57442c;
            int d7 = AbstractC3328c.d(i13);
            if (d7 == 0 || d7 == 1) {
                j10 = Long.MAX_VALUE;
                i11 = 104;
            } else {
                j10 = Long.MAX_VALUE;
                i11 = (d7 == 3 || d7 == 4 || d7 == 5) ? 100 : 102;
            }
            f6 = f10;
            long j13 = j12;
            i10 = i11;
            i12 = i13;
            j11 = j13;
        } else {
            j10 = Long.MAX_VALUE;
            f6 = 0.0f;
            j11 = 0;
            i10 = 102;
        }
        List<String> providers = this.f57431a.getProviders(true);
        int i14 = 0;
        if (i12 == 1) {
            str = "passive";
        } else {
            str = "fused";
            if (!providers.contains("fused") || Build.VERSION.SDK_INT < 31) {
                str = "gps";
                if (!providers.contains("gps")) {
                    str = "network";
                    if (!providers.contains("network")) {
                        str = !providers.isEmpty() ? providers.get(0) : null;
                    }
                }
            }
        }
        this.f57437g = str;
        if (str == null) {
            aVar.onError(3);
            return;
        }
        A0.i(j11, "intervalMillis");
        Float valueOf = Float.valueOf(BitmapDescriptorFactory.HUE_RED);
        Float valueOf2 = Float.valueOf(Float.MAX_VALUE);
        if (f6 < BitmapDescriptorFactory.HUE_RED) {
            throw new IllegalArgumentException(String.format(Locale.US, "%s is out of range of [%f, %f] (too low)", "minUpdateDistanceMeters", valueOf, valueOf2));
        }
        if (f6 > Float.MAX_VALUE) {
            throw new IllegalArgumentException(String.format(Locale.US, "%s is out of range of [%f, %f] (too high)", "minUpdateDistanceMeters", valueOf, valueOf2));
        }
        A0.i(j11, "minUpdateIntervalMillis");
        boolean z5 = i10 == 104 || i10 == 102 || i10 == 100;
        Object[] objArr = {Integer.valueOf(i10)};
        if (!z5) {
            throw new IllegalArgumentException(String.format("quality must be a defined QUALITY constant, not %d", objArr));
        }
        A0.l("passive location requests must have an explicit minimum update interval", (j11 == j10 && j11 == -1) ? false : true);
        L1.b bVar = new L1.b(j11, i10, Math.min(j11, j11), f6);
        this.f57435e = true;
        this.f57432b.b();
        String str2 = this.f57437g;
        Looper mainLooper = Looper.getMainLooper();
        int i15 = L1.a.f9535a;
        int i16 = Build.VERSION.SDK_INT;
        LocationManager locationManager = this.f57431a;
        if (i16 >= 31) {
            AbstractC0226t.k(locationManager, str2, AbstractC0226t.o(bVar), new N1.d(i14, new Handler(mainLooper)), this);
            return;
        }
        try {
            if (AbstractC2205j0.f30262a == null) {
                AbstractC2205j0.f30262a = Class.forName("android.location.LocationRequest");
            }
            if (AbstractC2205j0.f30263b == null) {
                Method declaredMethod = LocationManager.class.getDeclaredMethod("requestLocationUpdates", AbstractC2205j0.f30262a, LocationListener.class, Looper.class);
                AbstractC2205j0.f30263b = declaredMethod;
                declaredMethod.setAccessible(true);
            }
            LocationRequest a2 = bVar.a(str2);
            if (a2 != null) {
                AbstractC2205j0.f30263b.invoke(locationManager, a2, this, mainLooper);
                return;
            }
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | UnsupportedOperationException | InvocationTargetException unused) {
        }
        locationManager.requestLocationUpdates(str2, bVar.f9537b, bVar.f9539d, this, mainLooper);
    }

    @Override // x5.g
    public final void d(p pVar, p pVar2) {
        LocationManager locationManager = this.f57431a;
        Iterator<String> it = locationManager.getProviders(true).iterator();
        Location location = null;
        while (it.hasNext()) {
            Location lastKnownLocation = locationManager.getLastKnownLocation(it.next());
            if (lastKnownLocation != null && g(lastKnownLocation, location)) {
                location = lastKnownLocation;
            }
        }
        pVar.a(location);
    }

    @Override // x5.g
    public final boolean e(int i10, int i11) {
        return false;
    }

    @Override // x5.g
    public final void f() {
        this.f57435e = false;
        m mVar = this.f57432b;
        LocationManager locationManager = mVar.f57449b;
        if (mVar.f57450c != null && locationManager != null) {
            locationManager.removeNmeaListener(mVar.f57451d);
            locationManager.unregisterGnssStatusCallback(mVar.f57452e);
            mVar.f57457j = false;
        }
        this.f57431a.removeUpdates(this);
    }

    @Override // android.location.LocationListener
    public final void onFlushComplete(int i10) {
    }

    @Override // android.location.LocationListener
    public final void onLocationChanged(List list) {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            onLocationChanged((Location) list.get(i10));
        }
    }

    @Override // android.location.LocationListener
    public final void onProviderDisabled(String str) {
        if (str.equals(this.f57437g)) {
            if (this.f57435e) {
                this.f57431a.removeUpdates(this);
            }
            w5.a aVar = this.f57439i;
            if (aVar != null) {
                aVar.onError(3);
            }
            this.f57437g = null;
        }
    }

    @Override // android.location.LocationListener
    public final void onProviderEnabled(String str) {
    }

    @Override // android.location.LocationListener
    public final void onStatusChanged(String str, int i10, Bundle bundle) {
        if (i10 != 2 && i10 == 0) {
            onProviderDisabled(str);
        }
    }

    @Override // android.location.LocationListener
    public final synchronized void onLocationChanged(Location location) {
        if (g(location, this.f57436f)) {
            this.f57436f = location;
            if (this.f57438h != null) {
                this.f57432b.a(location);
                this.f57438h.a(this.f57436f);
            }
        }
    }
}
