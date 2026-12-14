package com.incognia.internal;

import android.location.Location;
import android.location.LocationListener;
import android.os.Bundle;
import dg.X;
import java.util.Iterator;
import kotlin.Pair;

/* loaded from: classes.dex */
public final class w5J implements LocationListener {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ tNn f38392b;

    public w5J(tNn tnn) {
        this.f38392b = tnn;
    }

    public static final void W(tNn tnn, String str) {
        Iterator it = tnn.f38164R.iterator();
        while (it.hasNext()) {
            ((toE) it.next()).b(str, true);
        }
    }

    public static final void b(tNn tnn, Location location) {
        BGx b7 = tnn.olU.b(new Pair(location, tnn.gmP.b(location)));
        Iterator it = tnn.f38164R.iterator();
        while (it.hasNext()) {
            ((toE) it.next()).b(b7);
        }
    }

    @Override // android.location.LocationListener
    public final void onLocationChanged(Location location) {
        tNn tnn = this.f38392b;
        njO.b(tnn, new dg.W(1, tnn, location));
    }

    @Override // android.location.LocationListener
    public final void onProviderDisabled(String str) {
        tNn tnn = this.f38392b;
        njO.b(tnn, new X(tnn, str, 1));
    }

    @Override // android.location.LocationListener
    public final void onProviderEnabled(String str) {
        tNn tnn = this.f38392b;
        njO.b(tnn, new X(tnn, str, 0));
    }

    @Override // android.location.LocationListener
    public final void onStatusChanged(String str, int i10, Bundle bundle) {
    }

    public static final void b(tNn tnn, String str) {
        Iterator it = tnn.f38164R.iterator();
        while (it.hasNext()) {
            ((toE) it.next()).b(str, false);
        }
    }
}
