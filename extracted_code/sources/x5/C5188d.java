package x5;

import O4.C0650q;
import Rh.p;
import a.AbstractC1046a;
import android.app.Activity;
import android.content.Context;
import android.location.LocationManager;
import android.os.Build;
import android.os.Looper;
import android.os.WorkSource;
import com.google.android.gms.common.api.internal.TaskApiCall;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.identity.C2110p;
import com.google.android.gms.internal.identity.C2111q;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.location.LocationSettingsRequest;
import com.google.android.gms.tasks.Task;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import g0.AbstractC3328c;
import java.security.SecureRandom;
import java.util.ArrayList;
import mi.C4321x0;
import tc.AbstractC4875k;
import tc.C4881q;

/* renamed from: x5.d, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C5188d implements g {

    /* renamed from: a, reason: collision with root package name */
    public final Context f57405a;

    /* renamed from: b, reason: collision with root package name */
    public final C5187c f57406b;

    /* renamed from: c, reason: collision with root package name */
    public final FusedLocationProviderClient f57407c;

    /* renamed from: d, reason: collision with root package name */
    public final m f57408d;

    /* renamed from: e, reason: collision with root package name */
    public final int f57409e;

    /* renamed from: f, reason: collision with root package name */
    public final i f57410f;

    /* renamed from: g, reason: collision with root package name */
    public w5.a f57411g;

    /* renamed from: h, reason: collision with root package name */
    public n f57412h;

    public C5188d(Context context, i iVar) {
        int nextInt;
        this.f57405a = context;
        this.f57407c = LocationServices.getFusedLocationProviderClient(context);
        this.f57410f = iVar;
        this.f57408d = new m(context, iVar);
        synchronized (this) {
            nextInt = new SecureRandom().nextInt(65536);
        }
        this.f57409e = nextInt;
        this.f57406b = new C5187c(this, iVar, context);
    }

    public static LocationRequest g(i iVar) {
        long j10;
        float f6;
        long j11;
        int i10 = Build.VERSION.SDK_INT;
        int i11 = LocationRequest.PRIORITY_LOW_POWER;
        int i12 = 102;
        if (i10 < 33) {
            LocationRequest create = LocationRequest.create();
            if (iVar != null) {
                long j12 = iVar.f57442c;
                int d7 = AbstractC3328c.d(iVar.f57440a);
                if (d7 == 0) {
                    i11 = 105;
                } else if (d7 != 1) {
                    i11 = d7 != 2 ? 100 : 102;
                }
                create.setPriority(i11);
                create.setInterval(j12);
                create.setFastestInterval(j12 / 2);
                create.setSmallestDisplacement(iVar.f57441b);
            }
            return create;
        }
        Preconditions.checkArgument(0 >= 0, "intervalMillis must be greater than or equal to 0");
        if (iVar != null) {
            j10 = iVar.f57442c;
            int d8 = AbstractC3328c.d(iVar.f57440a);
            if (d8 == 0) {
                i11 = 105;
            } else if (d8 != 1) {
                i11 = d8 != 2 ? 100 : 102;
            }
            AbstractC1046a.W(i11);
            Preconditions.checkArgument(j10 >= 0, "intervalMillis must be greater than or equal to 0");
            Preconditions.checkArgument(j10 == -1 || j10 >= 0, "minUpdateIntervalMillis must be greater than or equal to 0, or IMPLICIT_MIN_UPDATE_INTERVAL");
            float f10 = iVar.f57441b;
            Preconditions.checkArgument(f10 >= BitmapDescriptorFactory.HUE_RED, "minUpdateDistanceMeters must be greater than or equal to 0");
            f6 = f10;
            i12 = i11;
            j11 = j10;
        } else {
            j10 = 0;
            f6 = 0.0f;
            j11 = -1;
        }
        if (j11 == -1) {
            j11 = j10;
        } else if (i12 != 105) {
            j11 = Math.min(j11, j10);
        }
        return new LocationRequest(i12, j10, j11, Math.max(0L, j10), Long.MAX_VALUE, Long.MAX_VALUE, Integer.MAX_VALUE, f6, true, -1 == -1 ? j10 : -1L, 0, 0, false, new WorkSource(null), null);
    }

    @Override // x5.g
    public final void b(C5185a c5185a) {
        com.google.android.gms.location.j settingsClient = LocationServices.getSettingsClient(this.f57405a);
        LocationSettingsRequest locationSettingsRequest = new LocationSettingsRequest(new ArrayList(), false, false);
        C2110p c2110p = (C2110p) settingsClient;
        c2110p.getClass();
        c2110p.doRead(TaskApiCall.builder().run(new C2111q(0, locationSettingsRequest)).setMethodKey(2426).build()).c(new C4321x0(10, c5185a));
    }

    @Override // x5.g
    public final void c(Activity activity, n nVar, w5.a aVar) {
        this.f57412h = nVar;
        this.f57411g = aVar;
        LocationRequest g8 = g(this.f57410f);
        ArrayList arrayList = new ArrayList();
        if (g8 != null) {
            arrayList.add(g8);
        }
        LocationSettingsRequest locationSettingsRequest = new LocationSettingsRequest(arrayList, false, false);
        C2110p c2110p = (C2110p) LocationServices.getSettingsClient(this.f57405a);
        c2110p.getClass();
        Task doRead = c2110p.doRead(TaskApiCall.builder().run(new C2111q(0, locationSettingsRequest)).setMethodKey(2426).build());
        C4321x0 c4321x0 = new C4321x0(11, this);
        C4881q c4881q = (C4881q) doRead;
        c4881q.getClass();
        c4881q.f(AbstractC4875k.f55148a, c4321x0);
        c4881q.d(new C0650q(this, activity, aVar, 14));
    }

    @Override // x5.g
    public final void d(p pVar, p pVar2) {
        Task lastLocation = this.f57407c.getLastLocation();
        C4321x0 c4321x0 = new C4321x0(12, pVar);
        C4881q c4881q = (C4881q) lastLocation;
        c4881q.getClass();
        c4881q.f(AbstractC4875k.f55148a, c4321x0);
        c4881q.d(new C4321x0(13, pVar2));
    }

    @Override // x5.g
    public final boolean e(int i10, int i11) {
        if (i10 == this.f57409e) {
            if (i11 == -1) {
                i iVar = this.f57410f;
                if (iVar != null && this.f57412h != null && this.f57411g != null) {
                    h(iVar);
                    return true;
                }
            } else {
                w5.a aVar = this.f57411g;
                if (aVar != null) {
                    aVar.onError(3);
                }
            }
        }
        return false;
    }

    @Override // x5.g
    public final void f() {
        m mVar = this.f57408d;
        LocationManager locationManager = mVar.f57449b;
        if (mVar.f57450c != null && locationManager != null) {
            locationManager.removeNmeaListener(mVar.f57451d);
            locationManager.unregisterGnssStatusCallback(mVar.f57452e);
            mVar.f57457j = false;
        }
        this.f57407c.removeLocationUpdates(this.f57406b);
    }

    public final void h(i iVar) {
        LocationRequest g8 = g(iVar);
        this.f57408d.b();
        this.f57407c.requestLocationUpdates(g8, this.f57406b, Looper.getMainLooper());
    }
}
