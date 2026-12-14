package com.incognia.internal;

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
public final class zjW implements P0 {

    /* renamed from: W, reason: collision with root package name */
    public final Vl f38766W;

    /* renamed from: b, reason: collision with root package name */
    public final EGE f38767b;

    /* renamed from: f9, reason: collision with root package name */
    public final Lazy f38768f9 = LazyKt.lazy(KYB.f35795b);
    public Set sVU;

    public zjW(EGE ege, Vl vl2) {
        this.f38767b = ege;
        this.f38766W = vl2;
    }

    @Override // com.incognia.internal.P0
    public final String W() {
        return (String) this.f38768f9.getValue();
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
            EGE ege = this.f38767b;
            S0A s0a = ege.f35396b;
            String str = EGE.gmP;
            ArrayList arrayList = EGE.f35389P;
            LinkedHashSet J02 = CollectionsKt.J0(s0a.b(str, arrayList));
            S0A s0a2 = ege.f35396b;
            if (((JSONObject) s0a2.f36368b.get()).optBoolean(EGE.DOu, false)) {
                J02.addAll(arrayList);
            }
            this.sVU = njx.b(CollectionsKt.J0(J02));
            Vl vl2 = this.f38766W;
            String str2 = (String) wGk.f38423H1.getValue();
            Set set = this.sVU;
            if (set == null) {
                set = null;
            }
            ArrayList b7 = vl2.b(str2, set);
            m66constructorimpl = Result.m66constructorimpl(new P7R((String) this.f38768f9.getValue(), b7, new QUz(new Ryv(b7))));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        Bo7.b(m66constructorimpl, wa2);
        Unit unit = Unit.INSTANCE;
    }
}
