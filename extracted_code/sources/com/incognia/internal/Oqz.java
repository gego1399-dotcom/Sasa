package com.incognia.internal;

import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class Oqz {
    public static final String gmP = (String) wGk.gcA.getValue();

    /* renamed from: W, reason: collision with root package name */
    public final Ssq f36163W;

    /* renamed from: b, reason: collision with root package name */
    public final S0A f36164b;

    /* renamed from: f9, reason: collision with root package name */
    public final KDK f36165f9;
    public final K sVU;

    public Oqz(S0A s0a, Ssq ssq, KDK kdk, K k10) {
        this.f36164b = s0a;
        this.f36163W = ssq;
        this.f36165f9 = kdk;
        this.sVU = k10;
    }

    public final boolean W() {
        iA b7 = this.sVU.b();
        if (!Intrinsics.areEqual(b7, r.f37977b)) {
            if (Intrinsics.areEqual(b7, i.f37387b)) {
                return this.f36165f9.b("android.permission.ACCESS_FINE_LOCATION");
            }
            throw new NoWhenBranchMatchedException();
        }
        if (!((JSONObject) this.f36164b.f36368b.get()).optBoolean(gmP, true) && CnH.b(CnH.f35271b, 29, 0, 2)) {
            return this.f36165f9.b("android.permission.ACCESS_FINE_LOCATION");
        }
        if (this.f36165f9.b("android.permission.ACCESS_FINE_LOCATION")) {
            KDK kdk = this.f36165f9;
            r3 b8 = this.f36163W.b();
            List list = b8 != null ? b8.f37985V : null;
            kdk.getClass();
            if (CnH.b(CnH.f35271b, 29, 0, 2) ? kdk.b("android.permission.ACCESS_BACKGROUND_LOCATION") : list != null ? list.contains("android.permission.ACCESS_BACKGROUND_LOCATION") : false) {
                return true;
            }
        }
        return false;
    }

    public final boolean b() {
        iA b7 = this.sVU.b();
        if (!Intrinsics.areEqual(b7, r.f37977b)) {
            if (!Intrinsics.areEqual(b7, i.f37387b)) {
                throw new NoWhenBranchMatchedException();
            }
            KDK kdk = this.f36165f9;
            return kdk.b("android.permission.ACCESS_FINE_LOCATION") || kdk.b("android.permission.ACCESS_COARSE_LOCATION");
        }
        if (!((JSONObject) this.f36164b.f36368b.get()).optBoolean(gmP, true) && CnH.b(CnH.f35271b, 29, 0, 2)) {
            KDK kdk2 = this.f36165f9;
            return kdk2.b("android.permission.ACCESS_FINE_LOCATION") || kdk2.b("android.permission.ACCESS_COARSE_LOCATION");
        }
        KDK kdk3 = this.f36165f9;
        if (kdk3.b("android.permission.ACCESS_FINE_LOCATION") || kdk3.b("android.permission.ACCESS_COARSE_LOCATION")) {
            KDK kdk4 = this.f36165f9;
            r3 b8 = this.f36163W.b();
            List list = b8 != null ? b8.f37985V : null;
            kdk4.getClass();
            if (CnH.b(CnH.f35271b, 29, 0, 2) ? kdk4.b("android.permission.ACCESS_BACKGROUND_LOCATION") : list != null ? list.contains("android.permission.ACCESS_BACKGROUND_LOCATION") : false) {
                return true;
            }
        }
        return false;
    }
}
