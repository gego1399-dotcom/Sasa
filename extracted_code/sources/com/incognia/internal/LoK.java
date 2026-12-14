package com.incognia.internal;

import android.location.Geocoder$GeocodeListener;
import dg.C2971b;
import dg.C2982m;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes4.dex */
public final class LoK implements Geocoder$GeocodeListener {

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ hp f35867W;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ K4F f35868b;

    /* renamed from: f9, reason: collision with root package name */
    public final /* synthetic */ Function1 f35869f9;

    public LoK(K4F k4f, hp hpVar, Function1 function1) {
        this.f35868b = k4f;
        this.f35867W = hpVar;
        this.f35869f9 = function1;
    }

    public static final void b(K4F k4f, List list, hp hpVar, Function1 function1) {
        k4f.b(list, hpVar, function1);
    }

    public final void onError(String str) {
        super.onError(str);
        this.f35868b.f35772W.b(new C2971b(6, this.f35869f9, str));
    }

    public final void onGeocode(List list) {
        K4F k4f = this.f35868b;
        k4f.f35772W.b(new C2982m(k4f, list, this.f35867W, this.f35869f9));
    }

    public static final void b(Function1 function1, String str) {
        Result.Companion companion = Result.INSTANCE;
        if (str == null) {
            str = "unknown geocoding error";
        }
        function1.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new KWv(str)))));
    }
}
