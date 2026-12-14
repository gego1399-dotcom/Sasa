package com.incognia.internal;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class DKf implements P0 {

    /* renamed from: f9, reason: collision with root package name */
    public static final String f35317f9 = (String) wGk.EH.getValue();

    /* renamed from: W, reason: collision with root package name */
    public final Lazy f35318W = LazyKt.lazy(FF.f35440b);

    /* renamed from: b, reason: collision with root package name */
    public final S0A f35319b;

    public DKf(S0A s0a) {
        this.f35319b = s0a;
    }

    @Override // com.incognia.internal.P0
    public final String W() {
        return (String) this.f35318W.getValue();
    }

    @Override // com.incognia.internal.P0
    public final boolean b() {
        return true;
    }

    @Override // com.incognia.internal.P0
    public final void b(yE yEVar, WA wa2) {
        Object m66constructorimpl;
        ORV orv;
        try {
            Result.Companion companion = Result.INSTANCE;
            synchronized (qhx.f37952b) {
                ORV b7 = qhx.b();
                orv = new ORV(b7.f36098b, b7.f36097W);
                QHn.f36286b.b(qhx.f37951W, new ORV(), g6x.f37252b);
            }
            m66constructorimpl = Result.m66constructorimpl(new H5V((String) this.f35318W.getValue(), b(orv)));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        Bo7.b(m66constructorimpl, wa2);
        Unit unit = Unit.INSTANCE;
    }

    public final ORV b(ORV orv) {
        int optInt = ((JSONObject) this.f35319b.f36368b.get()).optInt(f35317f9, 100);
        return (orv.f36098b.size() > optInt || orv.f36097W.size() > optInt) ? new ORV(CollectionsKt.A0(optInt, orv.f36098b), CollectionsKt.A0(optInt, orv.f36097W)) : orv;
    }
}
