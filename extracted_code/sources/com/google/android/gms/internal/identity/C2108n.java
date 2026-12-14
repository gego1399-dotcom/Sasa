package com.google.android.gms.internal.identity;

import I3.k;
import Ve.a;
import android.app.PendingIntent;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.common.api.internal.TaskApiCall;
import com.google.android.gms.location.GeofencingClient;
import com.google.android.gms.location.GeofencingRequest;
import com.google.android.gms.tasks.Task;
import java.util.List;

/* renamed from: com.google.android.gms.internal.location.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2108n extends GoogleApi implements GeofencingClient {
    @Override // com.google.android.gms.location.GeofencingClient
    public final Task addGeofences(GeofencingRequest geofencingRequest, PendingIntent pendingIntent) {
        return doWrite(TaskApiCall.builder().run(new a(23, geofencingRequest, pendingIntent, false)).setMethodKey(2424).build());
    }

    @Override // com.google.android.gms.location.GeofencingClient
    public final Task removeGeofences(PendingIntent pendingIntent) {
        return doWrite(TaskApiCall.builder().run(new C2099e(4, pendingIntent)).setMethodKey(2425).build());
    }

    @Override // com.google.android.gms.location.GeofencingClient
    public final Task removeGeofences(List list) {
        return doWrite(TaskApiCall.builder().run(new k(list)).setMethodKey(2425).build());
    }
}
