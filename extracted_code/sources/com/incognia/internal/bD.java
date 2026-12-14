package com.incognia.internal;

import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.G;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class bD implements P0 {

    /* renamed from: W, reason: collision with root package name */
    public final Ol f36951W;

    /* renamed from: b, reason: collision with root package name */
    public final FW f36952b;

    /* renamed from: f9, reason: collision with root package name */
    public final Cc f36953f9;
    public final Lazy sVU = LazyKt.lazy(X7o.f36686b);

    public bD(FW fw, Ol ol2, Cc cc2) {
        this.f36952b = fw;
        this.f36951W = ol2;
        this.f36953f9 = cc2;
    }

    @Override // com.incognia.internal.P0
    public final String W() {
        return (String) this.sVU.getValue();
    }

    @Override // com.incognia.internal.P0
    public final boolean b() {
        return true;
    }

    @Override // com.incognia.internal.P0
    public final void b(yE yEVar, WA wa2) {
        Object m66constructorimpl;
        Object m66constructorimpl2;
        try {
            Result.Companion companion = Result.INSTANCE;
            LinkedHashSet q5 = G.q(this.f36951W.b(), this.f36951W.W());
            Ol ol2 = this.f36951W;
            S0A s0a = ol2.f36122b;
            String str = Ol.PqK;
            List list = Ol.f36118R;
            LinkedHashSet J02 = CollectionsKt.J0(s0a.b(str, list));
            if (((JSONObject) ol2.f36122b.f36368b.get()).optBoolean(Ol.sVU, false)) {
                J02.addAll(list);
            }
            List G02 = CollectionsKt.G0(G.q(G.q(q5, J02), this.f36953f9.b()));
            FW fw = this.f36952b;
            fw.getClass();
            Object obj = null;
            try {
                m66constructorimpl2 = Result.m66constructorimpl(((Boolean) Mui.f35963b.getValue()).booleanValue() ? fw.fep(G02) : null);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                m66constructorimpl2 = Result.m66constructorimpl(ResultKt.createFailure(th2));
            }
            if (!Result.m72isFailureimpl(m66constructorimpl2)) {
                obj = m66constructorimpl2;
            }
            List list2 = (List) obj;
            m66constructorimpl = Result.m66constructorimpl(new P7R((String) this.sVU.getValue(), list2, new QUz(new i75(list2))));
        } catch (Throwable th3) {
            Result.Companion companion3 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th3));
        }
        Bo7.b(m66constructorimpl, wa2);
        Unit unit = Unit.INSTANCE;
    }
}
