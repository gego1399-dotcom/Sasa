package com.incognia.internal;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class kpT implements P0 {

    /* renamed from: W, reason: collision with root package name */
    public final Qfa f37571W;

    /* renamed from: b, reason: collision with root package name */
    public final Ssq f37572b;

    /* renamed from: f9, reason: collision with root package name */
    public final Lazy f37573f9 = LazyKt.lazy(bFN.f36959b);
    public Set gmP;
    public Set sVU;

    public kpT(Ssq ssq, Qfa qfa) {
        this.f37572b = ssq;
        this.f37571W = qfa;
    }

    @Override // com.incognia.internal.P0
    public final String W() {
        return (String) this.f37573f9.getValue();
    }

    @Override // com.incognia.internal.P0
    public final boolean b() {
        return true;
    }

    public final HashMap f9() {
        Bundle bundle;
        int collectionSizeOrDefault;
        HashMap hashMap = new HashMap();
        r3 b7 = this.f37572b.b();
        if (b7 != null && (bundle = b7.IB) != null) {
            Set<String> set = this.sVU;
            if (set == null) {
                set = null;
            }
            collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(set, 10);
            ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
            for (String str : set) {
                String string = bundle.getString(str);
                arrayList.add(string != null ? (String) hashMap.put(str, string) : null);
            }
        }
        if (b7 != null) {
            return hashMap;
        }
        return null;
    }

    @Override // com.incognia.internal.P0
    public final void b(yE yEVar, WA wa2) {
        Object m66constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            Qfa qfa = this.f37571W;
            S0A s0a = qfa.f36307b;
            String str = Qfa.f36305W;
            ArrayList arrayList = Qfa.gmP;
            LinkedHashSet J02 = CollectionsKt.J0(s0a.b(str, arrayList));
            S0A s0a2 = qfa.f36307b;
            String str2 = Qfa.sVU;
            if (((JSONObject) s0a2.f36368b.get()).optBoolean(str2, false)) {
                J02.addAll(arrayList);
            }
            this.sVU = J02;
            Qfa qfa2 = this.f37571W;
            S0A s0a3 = qfa2.f36307b;
            String str3 = Qfa.f36306f9;
            ArrayList arrayList2 = Qfa.f36304J;
            LinkedHashSet J03 = CollectionsKt.J0(s0a3.b(str3, arrayList2));
            if (((JSONObject) qfa2.f36307b.f36368b.get()).optBoolean(str2, false)) {
                J03.addAll(arrayList2);
            }
            this.gmP = J03;
            String str4 = (String) wGk.oRC.getValue();
            Set set = this.gmP;
            if (set == null) {
                set = null;
            }
            ArrayList arrayList3 = new ArrayList();
            for (Object obj : set) {
                try {
                    Class.forName((String) obj);
                    arrayList3.add(obj);
                } catch (Throwable unused) {
                }
            }
            m66constructorimpl = Result.m66constructorimpl(new eCz(str4, new py(arrayList3, f9())));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        Bo7.b(m66constructorimpl, wa2);
        Unit unit = Unit.INSTANCE;
    }
}
