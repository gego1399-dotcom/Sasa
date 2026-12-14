package com.google.android.gms.internal.identity;

import B.Z0;
import V2.r;
import Ve.a;
import W2.o;
import android.app.PendingIntent;
import android.location.Location;
import android.os.Looper;
import androidx.room.I;
import be.f;
import ci.y0;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.common.api.internal.ListenerHolder;
import com.google.android.gms.common.api.internal.ListenerHolders;
import com.google.android.gms.common.api.internal.RegistrationMethods;
import com.google.android.gms.common.api.internal.TaskApiCall;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.location.CurrentLocationRequest;
import com.google.android.gms.location.DeviceOrientationRequest;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LastLocationRequest;
import com.google.android.gms.location.LocationCallback;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.b;
import com.google.android.gms.location.n;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;
import tc.AbstractC4865a;
import tc.AbstractC4875k;
import tc.C4874j;
import tc.C4877m;
import tc.C4881q;

/* renamed from: com.google.android.gms.internal.location.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2104j extends GoogleApi implements FusedLocationProviderClient {
    public static final Api m = new Api("LocationServices.API", new C2101g(), new Api.ClientKey());
    public static final Object n = new Object();

    /* renamed from: o, reason: collision with root package name */
    public static Object f29519o;

    public final Task c(LocationRequest locationRequest, ListenerHolder listenerHolder) {
        C2103i c2103i = new C2103i(this, listenerHolder, y0.m);
        return doRegisterEventListener(RegistrationMethods.builder().register(new a(22, c2103i, locationRequest, false)).unregister(c2103i).withHolder(listenerHolder).setMethodKey(2435).build());
    }

    public final Task d(LocationRequest locationRequest, ListenerHolder listenerHolder) {
        C2103i c2103i = new C2103i(this, listenerHolder, y0.f24089i);
        return doRegisterEventListener(RegistrationMethods.builder().register(new r(20, c2103i, locationRequest)).unregister(c2103i).withHolder(listenerHolder).setMethodKey(2436).build());
    }

    public final Task e(DeviceOrientationRequest deviceOrientationRequest, ListenerHolder listenerHolder) {
        r rVar = new r(18, listenerHolder, deviceOrientationRequest);
        return doRegisterEventListener(RegistrationMethods.builder().register(rVar).unregister(new o(29, listenerHolder)).withHolder(listenerHolder).setMethodKey(2434).build());
    }

    @Override // com.google.android.gms.location.FusedLocationProviderClient
    public final Task flushLocations() {
        return doWrite(TaskApiCall.builder().run(y0.f24090j).setMethodKey(2422).build());
    }

    @Override // com.google.android.gms.location.FusedLocationProviderClient
    public final Task getCurrentLocation(int i10, AbstractC4865a abstractC4865a) {
        Z0 z02 = new Z0(4);
        z02.h(i10);
        CurrentLocationRequest c2 = z02.c();
        if (abstractC4865a != null) {
            Preconditions.checkArgument(!((C4877m) abstractC4865a).f55158a.l(), "cancellationToken may not be already canceled");
        }
        Task doRead = doRead(TaskApiCall.builder().run(new a(21, c2, abstractC4865a, false)).setMethodKey(2415).build());
        if (abstractC4865a == null) {
            return doRead;
        }
        C4874j c4874j = new C4874j(abstractC4865a);
        f fVar = new f(2, c4874j);
        C4881q c4881q = (C4881q) doRead;
        c4881q.getClass();
        c4881q.g(AbstractC4875k.f55148a, fVar);
        return c4874j.f55147a;
    }

    @Override // com.google.android.gms.location.FusedLocationProviderClient
    public final Task getLastLocation() {
        return doRead(TaskApiCall.builder().run(y0.f24088h).setMethodKey(2414).build());
    }

    @Override // com.google.android.gms.location.FusedLocationProviderClient
    public final Task getLocationAvailability() {
        return doRead(TaskApiCall.builder().run(y0.f24085e).setMethodKey(2416).build());
    }

    @Override // com.google.android.gms.location.FusedLocationProviderClient
    public final Task removeDeviceOrientationUpdates(b bVar) {
        return doUnregisterEventListener(ListenerHolders.createListenerKey(null, b.class.getSimpleName()), 2440).g(Af.a.f807d, y0.f24084d);
    }

    @Override // com.google.android.gms.location.FusedLocationProviderClient
    public final Task removeLocationUpdates(PendingIntent pendingIntent) {
        return doWrite(TaskApiCall.builder().run(new C2099e(3, pendingIntent)).setMethodKey(2418).build());
    }

    @Override // com.google.android.gms.location.FusedLocationProviderClient
    public final Task requestDeviceOrientationUpdates(DeviceOrientationRequest deviceOrientationRequest, b bVar, Looper looper) {
        if (looper == null) {
            looper = Looper.myLooper();
            Preconditions.checkNotNull(looper, "invalid null looper");
        }
        return e(deviceOrientationRequest, ListenerHolders.createListenerHolder((Object) null, looper, b.class.getSimpleName()));
    }

    @Override // com.google.android.gms.location.FusedLocationProviderClient
    public final Task requestLocationUpdates(LocationRequest locationRequest, PendingIntent pendingIntent) {
        return doWrite(TaskApiCall.builder().run(new r(19, pendingIntent, locationRequest)).setMethodKey(2417).build());
    }

    @Override // com.google.android.gms.location.FusedLocationProviderClient
    public final Task setMockLocation(Location location) {
        Preconditions.checkArgument(location != null);
        return doWrite(TaskApiCall.builder().run(new o(28, location)).setMethodKey(2421).build());
    }

    @Override // com.google.android.gms.location.FusedLocationProviderClient
    public final Task setMockMode(boolean z5) {
        synchronized (n) {
            try {
                if (!z5) {
                    Object obj = f29519o;
                    if (obj != null) {
                        f29519o = null;
                        return doUnregisterEventListener(ListenerHolders.createListenerKey(obj, "Object"), 2420).g(Af.a.f806c, y0.f24083c);
                    }
                } else if (f29519o == null) {
                    Object obj2 = new Object();
                    f29519o = obj2;
                    return doRegisterEventListener(RegistrationMethods.builder().register(y0.f24091k).unregister(y0.f24092l).withHolder(ListenerHolders.createListenerHolder(obj2, Looper.getMainLooper(), "Object")).setMethodKey(2420).build());
                }
                return I.Y0(null);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.google.android.gms.location.FusedLocationProviderClient
    public final Task getLastLocation(LastLocationRequest lastLocationRequest) {
        return doRead(TaskApiCall.builder().run(new o(27, lastLocationRequest)).setMethodKey(2414).setFeatures(n.f30645c).build());
    }

    @Override // com.google.android.gms.location.FusedLocationProviderClient
    public final Task removeLocationUpdates(LocationCallback locationCallback) {
        return doUnregisterEventListener(ListenerHolders.createListenerKey(locationCallback, "LocationCallback"), 2418).g(Af.a.f805b, y0.f24087g);
    }

    @Override // com.google.android.gms.location.FusedLocationProviderClient
    public final Task requestDeviceOrientationUpdates(DeviceOrientationRequest deviceOrientationRequest, Executor executor, b bVar) {
        return e(deviceOrientationRequest, ListenerHolders.createListenerHolder((Object) null, executor, b.class.getSimpleName()));
    }

    @Override // com.google.android.gms.location.FusedLocationProviderClient
    public final Task requestLocationUpdates(LocationRequest locationRequest, LocationCallback locationCallback, Looper looper) {
        if (looper == null) {
            looper = Looper.myLooper();
            Preconditions.checkNotNull(looper, "invalid null looper");
        }
        return d(locationRequest, ListenerHolders.createListenerHolder(locationCallback, looper, "LocationCallback"));
    }

    @Override // com.google.android.gms.location.FusedLocationProviderClient
    public final Task removeLocationUpdates(com.google.android.gms.location.f fVar) {
        return doUnregisterEventListener(ListenerHolders.createListenerKey(null, com.google.android.gms.location.f.class.getSimpleName()), 2418).g(Af.a.f808e, y0.f24086f);
    }

    @Override // com.google.android.gms.location.FusedLocationProviderClient
    public final Task requestLocationUpdates(LocationRequest locationRequest, com.google.android.gms.location.f fVar, Looper looper) {
        if (looper == null) {
            looper = Looper.myLooper();
            Preconditions.checkNotNull(looper, "invalid null looper");
        }
        return c(locationRequest, ListenerHolders.createListenerHolder((Object) null, looper, com.google.android.gms.location.f.class.getSimpleName()));
    }

    @Override // com.google.android.gms.location.FusedLocationProviderClient
    public final Task requestLocationUpdates(LocationRequest locationRequest, Executor executor, LocationCallback locationCallback) {
        return d(locationRequest, ListenerHolders.createListenerHolder(locationCallback, executor, "LocationCallback"));
    }

    @Override // com.google.android.gms.location.FusedLocationProviderClient
    public final Task getCurrentLocation(CurrentLocationRequest currentLocationRequest, AbstractC4865a abstractC4865a) {
        if (abstractC4865a != null) {
            Preconditions.checkArgument(!((C4877m) abstractC4865a).f55158a.l(), "cancellationToken may not be already canceled");
        }
        Task doRead = doRead(TaskApiCall.builder().run(new a(21, currentLocationRequest, abstractC4865a, false)).setMethodKey(2415).build());
        if (abstractC4865a == null) {
            return doRead;
        }
        C4874j c4874j = new C4874j(abstractC4865a);
        f fVar = new f(2, c4874j);
        C4881q c4881q = (C4881q) doRead;
        c4881q.getClass();
        c4881q.g(AbstractC4875k.f55148a, fVar);
        return c4874j.f55147a;
    }

    @Override // com.google.android.gms.location.FusedLocationProviderClient
    public final Task requestLocationUpdates(LocationRequest locationRequest, Executor executor, com.google.android.gms.location.f fVar) {
        return c(locationRequest, ListenerHolders.createListenerHolder((Object) null, executor, com.google.android.gms.location.f.class.getSimpleName()));
    }
}
