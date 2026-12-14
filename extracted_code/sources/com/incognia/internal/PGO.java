package com.incognia.internal;

import Vb.c;
import java.io.BufferedReader;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class PGO implements P0 {

    /* renamed from: W, reason: collision with root package name */
    public final Lazy f36193W = LazyKt.lazy(FfJ.f35510b);

    /* renamed from: b, reason: collision with root package name */
    public final rTO f36194b;

    public PGO(rTO rto, FVW fvw) {
        this.f36194b = rto;
    }

    @Override // com.incognia.internal.P0
    public final String W() {
        return (String) this.f36193W.getValue();
    }

    @Override // com.incognia.internal.P0
    public final boolean b() {
        return true;
    }

    @Override // com.incognia.internal.P0
    public final void b(yE yEVar, WA wa2) {
        Object m66constructorimpl;
        Set b7;
        ArrayList arrayList;
        ArrayList arrayList2;
        try {
            Result.Companion companion = Result.INSTANCE;
            rTO rto = this.f36194b;
            S0A s0a = rto.f38021b;
            String str = rTO.f38019W;
            ArrayList arrayList3 = rTO.sVU;
            LinkedHashSet J02 = CollectionsKt.J0(s0a.b(str, arrayList3));
            if (((JSONObject) rto.f38021b.f36368b.get()).optBoolean(rTO.f38020f9, true)) {
                J02.addAll(arrayList3);
            }
            b7 = njx.b(CollectionsKt.J0(J02));
            arrayList = null;
            if (b7 == null) {
                b7 = null;
            }
            arrayList2 = new ArrayList();
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        if (!b7.isEmpty()) {
            BufferedReader W5 = FVW.W();
            if (W5 == null) {
                m66constructorimpl = Result.m66constructorimpl(new P7R((String) this.f36193W.getValue(), arrayList, new QUz(new A3(arrayList))));
                Bo7.b(m66constructorimpl, wa2);
                Unit unit = Unit.INSTANCE;
            }
            c.u(W5, new kvD(b7, arrayList2));
        }
        arrayList = arrayList2;
        m66constructorimpl = Result.m66constructorimpl(new P7R((String) this.f36193W.getValue(), arrayList, new QUz(new A3(arrayList))));
        Bo7.b(m66constructorimpl, wa2);
        Unit unit2 = Unit.INSTANCE;
    }
}
