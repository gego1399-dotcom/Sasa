package com.incognia.internal;

import android.content.Context;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;

/* loaded from: classes.dex */
public final class N8B {

    /* renamed from: b, reason: collision with root package name */
    public final FusedLocationProviderClient f35974b;

    public N8B(Context context) {
        this.f35974b = LocationServices.getFusedLocationProviderClient(context);
    }
}
