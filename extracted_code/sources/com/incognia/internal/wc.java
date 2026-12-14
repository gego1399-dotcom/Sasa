package com.incognia.internal;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class wc implements P0 {

    /* renamed from: f9, reason: collision with root package name */
    public static final String f38580f9 = (String) wGk.f38510g.getValue();

    /* renamed from: W, reason: collision with root package name */
    public final Lazy f38581W = LazyKt.lazy(I4.f35670b);

    /* renamed from: b, reason: collision with root package name */
    public final S0A f38582b;

    public wc(gnv gnvVar, S0A s0a) {
        this.f38582b = s0a;
    }

    @Override // com.incognia.internal.P0
    public final String W() {
        return (String) this.f38581W.getValue();
    }

    @Override // com.incognia.internal.P0
    public final boolean b() {
        return true;
    }

    @Override // com.incognia.internal.P0
    public final void b(yE yEVar, WA wa2) {
        Object m66constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(new s7((String) wGk.Sn.getValue(), new Y2r(gnv.b(Tt.f36480b), ((JSONObject) this.f38582b.f36368b.get()).optBoolean(f38580f9, true) ? gnv.b(sP.f38084b) : null)));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        Bo7.b(m66constructorimpl, wa2);
        Unit unit = Unit.INSTANCE;
    }
}
