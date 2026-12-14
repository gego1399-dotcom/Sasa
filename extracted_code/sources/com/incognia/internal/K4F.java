package com.incognia.internal;

import android.content.Context;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import dg.C2979j;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public final class K4F {

    /* renamed from: J, reason: collision with root package name */
    public NnB f35771J;

    /* renamed from: W, reason: collision with root package name */
    public final pl2 f35772W;

    /* renamed from: b, reason: collision with root package name */
    public final Context f35773b;
    public hp gmP;

    /* renamed from: f9, reason: collision with root package name */
    public final Lazy f35774f9 = LazyKt.lazy(new Ln(this));
    public final ny sVU = new ny();

    public K4F(Context context, pl2 pl2Var) {
        this.f35773b = context;
        this.f35772W = pl2Var;
    }

    public final void b(BGx bGx, ayg aygVar) {
        this.f35772W.b(new C2979j(bGx, this, aygVar, 1));
    }

    public static final void b(BGx bGx, K4F k4f, Function1 function1) {
        double d7;
        double d8;
        hp hpVar;
        try {
            double d10 = bGx.f35197b;
            double d11 = bGx.f35196W;
            hp hpVar2 = new hp(d10, d11);
            if (k4f.f35771J == null || (hpVar = k4f.gmP) == null) {
                d7 = d10;
                d8 = d11;
            } else {
                float[] fArr = new float[3];
                d7 = d10;
                d8 = d11;
                Location.distanceBetween(d7, d8, hpVar.f37362b, hpVar.f37361W, fArr);
                if (fArr[0] < 10.0f) {
                    Result.Companion companion = Result.INSTANCE;
                    function1.invoke(Result.m65boximpl(Result.m66constructorimpl(k4f.f35771J)));
                    return;
                }
            }
            if (((Geocoder) k4f.f35774f9.getValue()) == null) {
                Result.Companion companion2 = Result.INSTANCE;
                function1.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new Ju()))));
            } else {
                if (CnH.b(CnH.f35271b, 33, 0, 2)) {
                    ((Geocoder) k4f.f35774f9.getValue()).getFromLocation(d7, d8, 1, new LoK(k4f, hpVar2, function1));
                    return;
                }
                List<Address> fromLocation = ((Geocoder) k4f.f35774f9.getValue()).getFromLocation(d7, d8, 1);
                if (fromLocation != null) {
                    k4f.b(fromLocation, hpVar2, function1);
                } else {
                    Result.Companion companion3 = Result.INSTANCE;
                    function1.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new KWv("synchronous geocoding error")))));
                }
            }
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            String message = th2.getMessage();
            if (message == null) {
                message = "geocoding error";
            }
            function1.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new KWv(message)))));
        }
    }

    public final void b(List list, hp hpVar, Function1 function1) {
        if (list.isEmpty()) {
            Result.Companion companion = Result.INSTANCE;
            function1.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new KWv("no available addresses for location")))));
            return;
        }
        Address address = (Address) list.get(0);
        address.setLatitude(hpVar.f37362b);
        address.setLongitude(hpVar.f37361W);
        this.sVU.getClass();
        NnB b7 = ny.b(address);
        this.gmP = hpVar;
        this.f35771J = b7;
        function1.invoke(Result.m65boximpl(Result.m66constructorimpl(b7)));
    }
}
