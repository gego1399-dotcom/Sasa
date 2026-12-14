package com.incognia.internal;

import android.net.ConnectivityManager;
import android.net.Network;
import dg.C2971b;
import dg.C2972c;
import dg.C2978i;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class qm4 extends ConnectivityManager.NetworkCallback {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ lhI f37957b;

    public qm4(lhI lhi) {
        this.f37957b = lhi;
    }

    public static final void W(lhI lhi, Network network) {
        lhi.f37625R = false;
        Iterator it = lhi.gmP.iterator();
        if (it.hasNext()) {
            throw Rh.C.h(it);
        }
    }

    public static final void b(lhI lhi, Network network) {
        lhi.f37625R = true;
        Iterator it = lhi.gmP.iterator();
        if (it.hasNext()) {
            throw Rh.C.h(it);
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
        lhI lhi = this.f37957b;
        njO.b(lhi, new C2972c(17, lhi, network));
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        lhI lhi = this.f37957b;
        njO.b(lhi, new C2971b(27, lhi, network));
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onUnavailable() {
        lhI lhi = this.f37957b;
        njO.b(lhi, new C2978i(10, lhi));
    }

    public static final void b(lhI lhi) {
        lhi.f37625R = false;
        Iterator it = lhi.gmP.iterator();
        if (it.hasNext()) {
            throw Rh.C.h(it);
        }
    }
}
