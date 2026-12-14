package com.incognia.internal;

import android.net.DhcpInfo;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public final class zZe implements P0 {

    /* renamed from: W, reason: collision with root package name */
    public final pl2 f38755W;

    /* renamed from: b, reason: collision with root package name */
    public final d94 f38756b;

    /* renamed from: f9, reason: collision with root package name */
    public final Lazy f38757f9 = LazyKt.lazy(nQC.f37745b);

    public zZe(d94 d94Var, pl2 pl2Var) {
        this.f38756b = d94Var;
        this.f38755W = pl2Var;
    }

    @Override // com.incognia.internal.P0
    public final String W() {
        return (String) this.f38757f9.getValue();
    }

    @Override // com.incognia.internal.P0
    public final boolean b() {
        return false;
    }

    @Override // com.incognia.internal.P0
    public final void b(yE yEVar, WA wa2) {
        this.f38755W.b(new dg.W(2, wa2, this));
    }

    public static final void b(Function1 function1, zZe zze) {
        Object m66constructorimpl;
        GW gw;
        try {
            Result.Companion companion = Result.INSTANCE;
            String str = (String) zze.f38757f9.getValue();
            d94 d94Var = zze.f38756b;
            d94Var.getClass();
            try {
                cuf cufVar = d94Var.IB;
                DhcpInfo dhcpInfo = d94Var.olU.getDhcpInfo();
                cufVar.getClass();
                gw = new GW(Integer.valueOf(dhcpInfo.ipAddress), Integer.valueOf(dhcpInfo.gateway), Integer.valueOf(dhcpInfo.netmask), Integer.valueOf(dhcpInfo.dns1), Integer.valueOf(dhcpInfo.dns2), Integer.valueOf(dhcpInfo.serverAddress));
            } catch (Throwable unused) {
                gw = null;
            }
            m66constructorimpl = Result.m66constructorimpl(new lp1(str, gw));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        function1.invoke(Result.m65boximpl(m66constructorimpl));
    }
}
