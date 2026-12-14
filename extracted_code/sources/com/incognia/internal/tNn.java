package com.incognia.internal;

import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import bg.a;
import com.huawei.hms.flutter.map.constants.Param;
import com.incognia.internal.fmh;
import com.incognia.internal.tNn;
import dg.C2971b;
import dg.C2972c;
import java.util.LinkedHashSet;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class tNn implements Gg {
    public final Executor PqK;

    /* renamed from: V, reason: collision with root package name */
    public final LocationManager f38165V;

    /* renamed from: W, reason: collision with root package name */
    public final L8H f38166W;

    /* renamed from: b, reason: collision with root package name */
    public final pl2 f38167b;

    /* renamed from: f9, reason: collision with root package name */
    public final Oqz f38168f9;
    public final lI gmP;
    public final mg olU;
    public final S0A sVU;
    public static final long IB = TimeUnit.MINUTES.toMillis(5);
    public static final String Qs = (String) wGk.C44.getValue();

    /* renamed from: E, reason: collision with root package name */
    public static final String f38162E = (String) wGk.mX.getValue();

    /* renamed from: J, reason: collision with root package name */
    public D5f f38163J = aNe.f36890b;

    /* renamed from: R, reason: collision with root package name */
    public final LinkedHashSet f38164R = new LinkedHashSet();
    public final w5J DOu = new w5J(this);

    public tNn(Context context, pl2 pl2Var, L8H l8h, Oqz oqz, S0A s0a, lI lIVar) {
        this.f38167b = pl2Var;
        this.f38166W = l8h;
        this.f38168f9 = oqz;
        this.sVU = s0a;
        this.gmP = lIVar;
        this.PqK = Q4n.b(pl2Var);
        this.f38165V = (LocationManager) context.getSystemService(Param.LOCATION);
        this.olU = new mg(oqz);
    }

    @Override // com.incognia.internal.Gg
    public final void J() {
        this.f38163J = tOI.f38169b;
    }

    public final void PqK() {
        if (W("passive")) {
            this.f38165V.requestLocationUpdates("passive", ((JSONObject) this.sVU.f36368b.get()).optLong(Qs, IB), (float) ((JSONObject) this.sVU.f36368b.get()).optDouble(f38162E, 200.0f), this.DOu, this.f38167b.f37880W.getLooper());
        }
    }

    public final void V() {
        this.f38165V.removeTestProvider("gps");
    }

    public final void W(wKp wkp) {
        njO.b(this, new dg.W(0, this, wkp));
    }

    @Override // com.incognia.internal.Gg
    public final pl2 b() {
        return this.f38167b;
    }

    @Override // com.incognia.internal.Gg
    public final void f9() {
        this.f38163J = b66.f36939b;
        njO.b(this, new a(23, this));
    }

    public final boolean gmP() {
        return CnH.b(CnH.f35271b, 28, 0, 2) ? this.f38165V.isLocationEnabled() : W("gps") || W("network");
    }

    @Override // com.incognia.internal.Gg
    public final D5f sVU() {
        return this.f38163J;
    }

    public static final void W(tNn tnn, toE toe) {
        tnn.f38164R.remove(toe);
        if (tnn.f38164R.isEmpty() && tnn.f38168f9.W()) {
            tnn.f38165V.removeUpdates(tnn.DOu);
        }
    }

    public final BGx b(String str) {
        if (!W(str)) {
            return null;
        }
        try {
            Location lastKnownLocation = this.f38165V.getLastKnownLocation(str);
            a1 b7 = this.gmP.b(lastKnownLocation);
            if (lastKnownLocation != null) {
                return this.olU.b(new Pair(lastKnownLocation, b7));
            }
            return null;
        } catch (Throwable th2) {
            this.f38166W.b(th2, false);
            return null;
        }
    }

    public final void W() {
        this.f38165V.addTestProvider("gps", false, false, false, false, true, true, true, 1, 1);
    }

    public final boolean W(String str) {
        if (Intrinsics.areEqual("passive", str)) {
            return this.f38168f9.W();
        }
        return Intrinsics.areEqual("gps", str) ? this.f38168f9.W() && this.f38165V.isProviderEnabled(str) : this.f38168f9.b() && this.f38165V.isProviderEnabled(str);
    }

    public final void b(wKp wkp) {
        njO.b(this, new C2972c(19, this, wkp));
    }

    public static final void b(tNn tnn, toE toe) {
        if (tnn.f38164R.isEmpty()) {
            tnn.PqK();
        }
        tnn.f38164R.add(toe);
    }

    public final boolean b(String str, kVL kvl) {
        if (!W(str)) {
            return false;
        }
        final fmh fmhVar = new fmh(kvl, this);
        if (CnH.b(CnH.f35271b, 30, 0, 2)) {
            this.f38165V.getCurrentLocation(str, null, this.PqK, new Consumer() { // from class: dg.V
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    tNn.b(fmh.this, (Location) obj);
                }
            });
            return true;
        }
        this.f38165V.requestSingleUpdate(str, new PRU(fmhVar), this.f38167b.f37880W.getLooper());
        return true;
    }

    public static final void b(Function1 function1, Location location) {
        function1.invoke(location);
    }

    public static final void b(tNn tnn) {
        if (tnn.f38164R.isEmpty() || !tnn.W("passive")) {
            return;
        }
        tnn.PqK();
    }

    @Override // com.incognia.internal.Gg
    public final void b(Cj0 cj0) {
        njO.b(this, new C2971b(29, this, cj0));
    }

    public static final void b(tNn tnn, Function0 function0) {
        tnn.f38164R.clear();
        if (tnn.f38168f9.W()) {
            tnn.f38165V.removeUpdates(tnn.DOu);
        }
        tnn.f38163J = L4.f35829b;
        function0.invoke();
    }
}
