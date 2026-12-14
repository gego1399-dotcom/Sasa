package com.incognia.internal;

import com.google.firebase.messaging.ServiceStarter;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class xV implements P0 {
    public static final String gmP = (String) wGk.WQ.getValue();

    /* renamed from: W, reason: collision with root package name */
    public final Dv f38624W;

    /* renamed from: b, reason: collision with root package name */
    public final S0A f38625b;

    /* renamed from: f9, reason: collision with root package name */
    public final Lazy f38626f9 = LazyKt.lazy(qcw.f37947b);
    public final F4x sVU = new F4x();

    public xV(S0A s0a, Dv dv) {
        this.f38625b = s0a;
        this.f38624W = dv;
    }

    @Override // com.incognia.internal.P0
    public final String W() {
        return (String) this.f38626f9.getValue();
    }

    @Override // com.incognia.internal.P0
    public final boolean b() {
        return true;
    }

    @Override // com.incognia.internal.P0
    public final void b(yE yEVar, WA wa2) {
        Object m66constructorimpl;
        int collectionSizeOrDefault;
        pAe pae;
        try {
            Result.Companion companion = Result.INSTANCE;
            U6T b7 = this.f38624W.b(OFM.f36083b);
            List list = b7 != null ? b7.f36487b : null;
            if (list == null) {
                pae = new pAe((String) this.f38626f9.getValue(), null);
            } else {
                int min = Math.min(((JSONObject) this.f38625b.f36368b.get()).optInt(gmP, 20), ServiceStarter.ERROR_UNKNOWN);
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (!((r3) obj).sVU) {
                        arrayList.add(obj);
                    }
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                int size = arrayList.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj2 = arrayList.get(i10);
                    i10++;
                    Long valueOf = Long.valueOf(((r3) obj2).f37989f9);
                    Object obj3 = linkedHashMap.get(valueOf);
                    if (obj3 == null) {
                        obj3 = new ArrayList();
                        linkedHashMap.put(valueOf, obj3);
                    }
                    ((List) obj3).add(obj2);
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    if (((List) entry.getValue()).size() == 1) {
                        linkedHashMap2.put(entry.getKey(), entry.getValue());
                    }
                }
                List<r3> z02 = CollectionsKt.z0(CollectionsKt.w0(CollectionsKt.M(linkedHashMap2.values()), new Vis()), min);
                collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(z02, 10);
                ArrayList arrayList2 = new ArrayList(collectionSizeOrDefault);
                for (r3 r3Var : z02) {
                    this.sVU.getClass();
                    arrayList2.add(new D(r3Var.f37988b, r3Var.f37986W, r3Var.f37989f9, r3Var.f37983P, r3Var.DOu, r3Var.f37984R, null, r3Var.f37990n9, r3Var.f37982L));
                }
                Integer valueOf2 = Integer.valueOf(list.size());
                ArrayList arrayList3 = new ArrayList();
                for (Object obj4 : list) {
                    if (((r3) obj4).sVU) {
                        arrayList3.add(obj4);
                    }
                }
                pae = new pAe((String) this.f38626f9.getValue(), new Kq(arrayList2, valueOf2, Integer.valueOf(arrayList3.size()), Boolean.valueOf(b7.b(OFM.f36083b))));
            }
            m66constructorimpl = Result.m66constructorimpl(pae);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        Bo7.b(m66constructorimpl, wa2);
        Unit unit = Unit.INSTANCE;
    }
}
