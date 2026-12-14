package com.incognia.internal;

import android.content.Context;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import bg.a;
import dg.C2971b;
import java.net.NetworkInterface;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class lhI implements Gg {
    public static final String IB = (String) wGk.f38467Rk.getValue();

    /* renamed from: J, reason: collision with root package name */
    public final ConnectivityManager f37624J;
    public qm4 PqK;

    /* renamed from: R, reason: collision with root package name */
    public boolean f37625R;

    /* renamed from: V, reason: collision with root package name */
    public final Xqt f37626V;

    /* renamed from: W, reason: collision with root package name */
    public final pl2 f37627W;

    /* renamed from: b, reason: collision with root package name */
    public final Context f37628b;

    /* renamed from: f9, reason: collision with root package name */
    public final S0A f37629f9;
    public final E sVU = new E();
    public final LinkedHashSet gmP = new LinkedHashSet();
    public final AtomicBoolean olU = new AtomicBoolean(false);
    public D5f DOu = aNe.f36890b;

    public lhI(Context context, pl2 pl2Var, S0A s0a) {
        this.f37628b = context;
        this.f37627W = pl2Var;
        this.f37629f9 = s0a;
        this.f37624J = (ConnectivityManager) context.getSystemService("connectivity");
        this.f37626V = new Xqt(pl2Var, new GQ(this));
    }

    @Override // com.incognia.internal.Gg
    public final void J() {
        this.DOu = tOI.f38169b;
    }

    public final Boolean PqK() {
        int collectionSizeOrDefault;
        try {
            if (CnH.b(CnH.f35271b, 23, 0, 2)) {
                NetworkCapabilities networkCapabilities = this.f37624J.getNetworkCapabilities(this.f37624J.getActiveNetwork());
                if (networkCapabilities != null) {
                    return Boolean.valueOf(networkCapabilities.hasTransport(4));
                }
                return null;
            }
            ArrayList list = Collections.list(NetworkInterface.getNetworkInterfaces());
            ArrayList arrayList = new ArrayList();
            int size = list.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = list.get(i10);
                i10++;
                if (((NetworkInterface) obj).isUp()) {
                    arrayList.add(obj);
                }
            }
            collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10);
            ArrayList arrayList2 = new ArrayList(collectionSizeOrDefault);
            int size2 = arrayList.size();
            int i11 = 0;
            while (i11 < size2) {
                Object obj2 = arrayList.get(i11);
                i11++;
                arrayList2.add(((NetworkInterface) obj2).getName());
            }
            return Boolean.valueOf(arrayList2.contains("tun0") || arrayList2.contains("ppp0"));
        } catch (Throwable unused) {
            return null;
        }
    }

    public final G4 W() {
        try {
            if (!CnH.b(CnH.f35271b, 21, 0, 2)) {
                return null;
            }
            ConnectivityManager connectivityManager = this.f37624J;
            LinkProperties linkProperties = connectivityManager.getLinkProperties(connectivityManager.getActiveNetwork());
            if (linkProperties != null) {
                return this.sVU.b(linkProperties);
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // com.incognia.internal.Gg
    public final pl2 b() {
        return this.f37627W;
    }

    @Override // com.incognia.internal.Gg
    public final void f9() {
        this.DOu = b66.f36939b;
        njO.b(this, new a(21, this));
    }

    public final gh gmP() {
        NetworkInfo activeNetworkInfo = this.f37624J.getActiveNetworkInfo();
        if (activeNetworkInfo == null || !activeNetworkInfo.isConnectedOrConnecting()) {
            return null;
        }
        return new gh(String.valueOf(activeNetworkInfo.getType()), activeNetworkInfo.getType() == 0 ? String.valueOf(activeNetworkInfo.getSubtype()) : null);
    }

    @Override // com.incognia.internal.Gg
    public final D5f sVU() {
        return this.DOu;
    }

    @Override // com.incognia.internal.Gg
    public final void b(Cj0 cj0) {
        njO.b(this, new C2971b(25, this, cj0));
    }

    public static final void b(lhI lhi, Function0 function0) {
        lhi.gmP.clear();
        if (lhi.olU.get()) {
            if (CnH.b(CnH.f35271b, 24, 0, 2)) {
                ConnectivityManager connectivityManager = lhi.f37624J;
                qm4 qm4Var = lhi.PqK;
                if (qm4Var == null) {
                    qm4Var = null;
                }
                connectivityManager.unregisterNetworkCallback(qm4Var);
            } else {
                lhi.f37628b.unregisterReceiver(lhi.f37626V);
            }
            lhi.olU.compareAndSet(true, false);
        }
        lhi.DOu = L4.f35829b;
        function0.invoke();
    }

    public static final void b(lhI lhi) {
        if (lhi.olU.get()) {
            return;
        }
        CnH cnH = CnH.f35271b;
        if (CnH.b(cnH, 24, 0, 2)) {
            qm4 qm4Var = new qm4(lhi);
            lhi.PqK = qm4Var;
            try {
                lhi.f37624J.registerDefaultNetworkCallback(qm4Var);
                lhi.olU.compareAndSet(false, true);
                return;
            } catch (Throwable unused) {
                return;
            }
        }
        S0A s0a = lhi.f37629f9;
        if (!((JSONObject) s0a.f36368b.get()).optBoolean(IB, true)) {
            if (lhi.olU.get()) {
                if (CnH.b(cnH, 24, 0, 2)) {
                    ConnectivityManager connectivityManager = lhi.f37624J;
                    qm4 qm4Var2 = lhi.PqK;
                    if (qm4Var2 == null) {
                        qm4Var2 = null;
                    }
                    connectivityManager.unregisterNetworkCallback(qm4Var2);
                } else {
                    lhi.f37628b.unregisterReceiver(lhi.f37626V);
                }
                lhi.olU.compareAndSet(true, false);
                return;
            }
            return;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        wD.b(lhi.f37628b, lhi.f37626V, intentFilter, lhi.f37627W.f37880W);
        lhi.olU.compareAndSet(false, true);
    }
}
