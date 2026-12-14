package com.incognia.internal;

import android.net.NetworkInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class Hs8 {

    /* renamed from: W, reason: collision with root package name */
    public final d94 f35658W;

    /* renamed from: b, reason: collision with root package name */
    public final KDK f35659b;

    /* renamed from: f9, reason: collision with root package name */
    public final tNn f35660f9;
    public final S gmP;
    public final lhI sVU;

    public Hs8(KDK kdk, d94 d94Var, tNn tnn, lhI lhi, S s6) {
        this.f35659b = kdk;
        this.f35658W = d94Var;
        this.f35660f9 = tnn;
        this.sVU = lhi;
        this.gmP = s6;
    }

    public final List b(nD nDVar) {
        boolean isConnectedOrConnecting;
        GNY gny = new GNY(Qnk.f36312b, this.f35658W.gmP() || this.f35658W.PqK());
        aYF ayf = aYF.f36897b;
        tNn tnn = this.f35660f9;
        GNY gny2 = new GNY(ayf, (this.f35659b.b("android.permission.ACCESS_FINE_LOCATION") && tnn.W("gps")) || ((this.f35659b.b("android.permission.ACCESS_COARSE_LOCATION") || this.f35659b.b("android.permission.ACCESS_FINE_LOCATION")) && tnn.W("network")));
        Tk tk2 = Tk.f36476b;
        lhI lhi = this.sVU;
        lhi.getClass();
        if (CnH.b(CnH.f35271b, 24, 0, 2) && lhi.olU.get()) {
            isConnectedOrConnecting = lhi.f37625R;
        } else {
            NetworkInfo activeNetworkInfo = lhi.f37624J.getActiveNetworkInfo();
            isConnectedOrConnecting = activeNetworkInfo != null ? activeNetworkInfo.isConnectedOrConnecting() : false;
        }
        ArrayList f02 = CollectionsKt.f0(gny, gny2, new GNY(tk2, isConnectedOrConnecting), new GNY(rG.f38000b, this.f35659b.b("android.permission.ACCESS_COARSE_LOCATION") || this.f35659b.b("android.permission.ACCESS_FINE_LOCATION")), new GNY(pYG.f37870b, this.gmP.f36367f9.get() != null));
        if (!Intrinsics.areEqual(nDVar, IG.f35680f9)) {
            f02.add(new GNY(w7.f38393b, Intrinsics.areEqual(nDVar, Cc5.f35252f9)));
        }
        return f02;
    }
}
