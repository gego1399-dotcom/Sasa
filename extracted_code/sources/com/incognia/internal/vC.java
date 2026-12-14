package com.incognia.internal;

import android.util.Log;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class vC extends Lambda implements Function1 {

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ List f38330W;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Me f38331b;

    /* renamed from: f9, reason: collision with root package name */
    public final /* synthetic */ AZ f38332f9;
    public final /* synthetic */ jNy sVU;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vC(Me me2, List list, AZ az, jNy jny) {
        super(1);
        this.f38331b = me2;
        this.f38330W = list;
        this.f38332f9 = az;
        this.sVU = jny;
    }

    public final void b(boolean z5) {
        Me me2 = this.f38331b;
        njO.b(me2, new dg.N(z5, this.f38330W, me2, this.f38332f9, this.sVU));
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        b(((Boolean) obj).booleanValue());
        return Unit.INSTANCE;
    }

    public static final void b(boolean z5, List list, Me me2, AZ az, jNy jny) {
        if (z5) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                U91 u91 = (U91) it.next();
                String str = Me.f35928K;
                me2.getClass();
                u91.getClass();
                if ((u91 instanceof dlT) || (u91 instanceof jU9) || (u91 instanceof eZh) || (u91 instanceof m3v) || (u91 instanceof U3g)) {
                    if (eSs.f37155b.get()) {
                        u91.b();
                    }
                }
            }
            me2.f35942b.b(new Ri(Cc5.f35252f9));
            return;
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            U91 u912 = (U91) it2.next();
            String str2 = Me.f35928K;
            me2.getClass();
            u912.getClass();
            if ((u912 instanceof dlT) || (u912 instanceof jU9) || (u912 instanceof eZh) || (u912 instanceof m3v) || (u912 instanceof U3g)) {
                if (eSs.f37155b.get()) {
                    Log.w("Incognia", "Failed to send " + u912.b());
                }
            }
        }
        me2.getClass();
        kT kTVar = QHn.f36287f9;
        String str3 = Me.f35932s0;
        Long sVU = kTVar.sVU(str3);
        kTVar.b(str3, Long.valueOf((sVU != null ? sVU.longValue() : 0L) + 1));
        me2.f35942b.b(new Ri(HCj.f35617f9));
        me2.f35942b.b(new AZ(az.f35155b, az.f35154W, az.f35156f9, az.sVU, new jNy(jny.f37473b + 1, jny.f37472W, jny.f37474f9, jny.sVU, jny.gmP, jny.f37471J)));
    }
}
