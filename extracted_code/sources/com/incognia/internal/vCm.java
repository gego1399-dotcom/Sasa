package com.incognia.internal;

import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class vCm implements P0 {
    public static final String sVU = (String) wGk.f38415F.getValue();

    /* renamed from: W, reason: collision with root package name */
    public final lBB f38333W;

    /* renamed from: b, reason: collision with root package name */
    public final S0A f38334b;

    /* renamed from: f9, reason: collision with root package name */
    public final Lazy f38335f9 = LazyKt.lazy(L0K.f35826b);

    public vCm(S0A s0a, lBB lbb) {
        this.f38334b = s0a;
        this.f38333W = lbb;
    }

    @Override // com.incognia.internal.P0
    public final String W() {
        return (String) this.f38335f9.getValue();
    }

    @Override // com.incognia.internal.P0
    public final boolean b() {
        return true;
    }

    @Override // com.incognia.internal.P0
    public final void b(yE yEVar, WA wa2) {
        Object m66constructorimpl;
        XOw xOw;
        List list;
        ivf ivfVar;
        try {
            Result.Companion companion = Result.INSTANCE;
            int optInt = ((JSONObject) this.f38334b.f36368b.get()).optInt(sVU, 5);
            if (optInt <= 0) {
                ivfVar = new ivf((String) this.f38335f9.getValue(), null);
            } else {
                lBB lbb = this.f38333W;
                try {
                    if (lbb.f37599J.b()) {
                        lbb.f37599J.b(lbb.b());
                    }
                    xOw = (XOw) lbb.f37599J.sVU;
                } catch (Throwable unused) {
                    xOw = null;
                }
                List list2 = xOw != null ? xOw.f36717b : null;
                if (list2 != null) {
                    int size = list2.size();
                    if (optInt > size) {
                        optInt = size;
                    }
                    list = list2.subList(0, optInt);
                } else {
                    list = null;
                }
                ivfVar = new ivf((String) this.f38335f9.getValue(), new XOw(list, xOw != null ? xOw.f36716W : null));
            }
            m66constructorimpl = Result.m66constructorimpl(ivfVar);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        Bo7.b(m66constructorimpl, wa2);
        Unit unit = Unit.INSTANCE;
    }
}
