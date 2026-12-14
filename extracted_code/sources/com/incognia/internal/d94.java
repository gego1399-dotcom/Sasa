package com.incognia.internal;

import android.content.Context;
import android.content.IntentFilter;
import android.net.wifi.WifiManager;
import bg.a;
import dg.C2971b;
import dg.G;
import java.util.LinkedHashSet;
import kotlin.jvm.functions.Function0;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class d94 implements Gg {

    /* renamed from: P, reason: collision with root package name */
    public static final String f37076P = (String) wGk.f38467Rk.getValue();

    /* renamed from: J, reason: collision with root package name */
    public final KDK f37078J;
    public final S0A PqK;

    /* renamed from: R, reason: collision with root package name */
    public final Rm f37079R;

    /* renamed from: W, reason: collision with root package name */
    public final pl2 f37081W;

    /* renamed from: Y, reason: collision with root package name */
    public final G2 f37082Y;

    /* renamed from: b, reason: collision with root package name */
    public final Context f37083b;

    /* renamed from: f9, reason: collision with root package name */
    public final L8H f37084f9;
    public final Oqz gmP;

    /* renamed from: n9, reason: collision with root package name */
    public boolean f37085n9;
    public final WifiManager olU;
    public final tNn sVU;

    /* renamed from: V, reason: collision with root package name */
    public D5f f37080V = aNe.f36890b;
    public final VyX DOu = new VyX();
    public final cuf IB = new cuf();
    public final LinkedHashSet Qs = new LinkedHashSet();

    /* renamed from: E, reason: collision with root package name */
    public final LinkedHashSet f37077E = new LinkedHashSet();

    public d94(Context context, pl2 pl2Var, L8H l8h, tNn tnn, Oqz oqz, KDK kdk, S0A s0a, W6 w6) {
        this.f37083b = context;
        this.f37081W = pl2Var;
        this.f37084f9 = l8h;
        this.sVU = tnn;
        this.gmP = oqz;
        this.f37078J = kdk;
        this.PqK = s0a;
        this.olU = (WifiManager) context.getApplicationContext().getSystemService("wifi");
        this.f37079R = new Rm(w6);
        this.f37082Y = new G2(pl2Var, new Svj(this));
    }

    @Override // com.incognia.internal.Gg
    public final void J() {
        this.f37080V = tOI.f38169b;
    }

    public final boolean PqK() {
        return this.f37078J.b("android.permission.ACCESS_WIFI_STATE") && this.olU.isScanAlwaysAvailable();
    }

    public final void V() {
        boolean z5;
        boolean optBoolean = ((JSONObject) this.PqK.f36368b.get()).optBoolean(f37076P, true);
        if (gmP() && this.gmP.W() && this.sVU.gmP() && optBoolean && !this.f37085n9) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.wifi.SCAN_RESULTS");
            intentFilter.addAction("android.net.wifi.WIFI_STATE_CHANGED");
            wD.b(this.f37083b, this.f37082Y, intentFilter, this.f37081W.f37880W);
            this.f37085n9 = true;
            return;
        }
        if (!optBoolean && (z5 = this.f37085n9) && z5) {
            this.f37083b.unregisterReceiver(this.f37082Y);
            this.f37085n9 = false;
        }
    }

    public final void W(pYm pym) {
        njO.b(this, new G(this, pym, 1));
    }

    @Override // com.incognia.internal.Gg
    public final pl2 b() {
        return this.f37081W;
    }

    @Override // com.incognia.internal.Gg
    public final void f9() {
        this.f37080V = b66.f36939b;
        njO.b(this, new a(15, this));
    }

    public final boolean gmP() {
        return (this.f37078J.b("android.permission.ACCESS_WIFI_STATE") && this.olU.isWifiEnabled()) || PqK();
    }

    @Override // com.incognia.internal.Gg
    public final D5f sVU() {
        return this.f37080V;
    }

    public static final void W(d94 d94Var, pYm pym) {
        if (d94Var.Qs.isEmpty()) {
            d94Var.V();
        }
        d94Var.Qs.add(pym);
    }

    public static final void b(d94 d94Var, pYm pym) {
        d94Var.f37077E.add(pym);
        if (d94Var.Qs.isEmpty()) {
            d94Var.V();
        }
    }

    public final void f9(pYm pym) {
        njO.b(this, new C2971b(17, this, pym));
    }

    public static final void b(d94 d94Var) {
        if (!d94Var.gmP() || d94Var.Qs.isEmpty()) {
            return;
        }
        d94Var.V();
    }

    public static final void f9(d94 d94Var, pYm pym) {
        d94Var.Qs.remove(pym);
        if (d94Var.Qs.isEmpty() && d94Var.f37085n9) {
            d94Var.f37083b.unregisterReceiver(d94Var.f37082Y);
            d94Var.f37085n9 = false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002f, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual("00:00:00:00:00:00", r2) == false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0040, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual("<unknown ssid>", r3) == false) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.ArrayList W() {
        /*
            r5 = this;
            boolean r0 = r5.gmP()
            r1 = 0
            if (r0 == 0) goto L4d
            com.incognia.internal.Oqz r0 = r5.gmP
            boolean r0 = r0.W()
            if (r0 == 0) goto L4d
            com.incognia.internal.tNn r0 = r5.sVU
            boolean r0 = r0.gmP()
            if (r0 == 0) goto L4d
            android.net.wifi.WifiManager r0 = r5.olU
            android.net.wifi.WifiInfo r0 = r0.getConnectionInfo()
            if (r0 == 0) goto L43
            java.lang.String r2 = r0.getBSSID()
            java.lang.String r3 = r0.getSSID()
            if (r2 == 0) goto L31
            java.lang.String r4 = "00:00:00:00:00:00"
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r2)
            if (r2 == 0) goto L43
        L31:
            if (r3 == 0) goto L4d
            int r2 = r3.length()
            if (r2 != 0) goto L3a
            goto L4d
        L3a:
            java.lang.String r2 = "<unknown ssid>"
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
            if (r2 == 0) goto L43
            goto L4d
        L43:
            com.incognia.internal.VyX r2 = r5.DOu
            r2.getClass()
            com.incognia.internal.g9B r0 = com.incognia.internal.VyX.b(r0)
            goto L4e
        L4d:
            r0 = r1
        L4e:
            boolean r2 = r5.gmP()
            if (r2 == 0) goto L71
            com.incognia.internal.Oqz r2 = r5.gmP
            boolean r2 = r2.W()
            if (r2 == 0) goto L71
            com.incognia.internal.tNn r2 = r5.sVU
            boolean r2 = r2.gmP()
            if (r2 == 0) goto L71
            com.incognia.internal.Rm r1 = r5.f37079R
            android.net.wifi.WifiManager r2 = r5.olU
            java.util.List r2 = r2.getScanResults()
            java.util.ArrayList r0 = r1.b(r2, r0)
            return r0
        L71:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.incognia.internal.d94.W():java.util.ArrayList");
    }

    @Override // com.incognia.internal.Gg
    public final void b(Cj0 cj0) {
        njO.b(this, new C2971b(16, this, cj0));
    }

    public static final void b(d94 d94Var, Function0 function0) {
        d94Var.Qs.clear();
        d94Var.f37077E.clear();
        if (d94Var.f37085n9) {
            d94Var.f37083b.unregisterReceiver(d94Var.f37082Y);
            d94Var.f37085n9 = false;
        }
        d94Var.f37080V = L4.f35829b;
        function0.invoke();
    }

    public final boolean b(pYm pym) {
        if (this.f37078J.b("android.permission.CHANGE_WIFI_STATE") && this.gmP.W() && this.sVU.gmP() && gmP()) {
            S0A s0a = this.PqK;
            if (((JSONObject) s0a.f36368b.get()).optBoolean(f37076P, true)) {
                try {
                    boolean b7 = njO.b(this, new G(this, pym, 0));
                    if (!b7) {
                        return b7;
                    }
                    this.olU.startScan();
                    return b7;
                } catch (Throwable th2) {
                    this.f37084f9.b(th2, false);
                }
            }
        }
        return false;
    }
}
