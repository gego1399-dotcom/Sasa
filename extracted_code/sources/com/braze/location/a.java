package com.braze.location;

import com.braze.storage.GeofenceDataStoreProvider;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final GeofenceDataStoreProvider f24584a;

    public a(GeofenceDataStoreProvider geofenceDataStoreProvider) {
        Intrinsics.d(geofenceDataStoreProvider, "geofenceDataStoreProvider");
        this.f24584a = geofenceDataStoreProvider;
        try {
            Intrinsics.b(Class.forName("com.braze.location.BrazeInternalGeofenceApi").getDeclaredConstructor(null).newInstance(null), "null cannot be cast to non-null type com.braze.location.IBrazeGeofenceApi");
            throw new ClassCastException();
        } catch (Exception unused) {
        }
    }
}
