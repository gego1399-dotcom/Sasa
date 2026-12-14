package com.incognia.internal;

import dg.C2982m;
import dg.C2984o;
import dg.C2985p;
import io.sentry.SentryOptions;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class MDG {

    /* renamed from: W, reason: collision with root package name */
    public final b8P f35896W;

    /* renamed from: b, reason: collision with root package name */
    public final pl2 f35897b;

    /* renamed from: f9, reason: collision with root package name */
    public final oAd f35898f9;
    public final LinkedHashMap gmP = new LinkedHashMap();
    public final K sVU;

    public MDG(pl2 pl2Var, b8P b8p, oAd oad, K k10) {
        this.f35897b = pl2Var;
        this.f35896W = b8p;
        this.f35898f9 = oad;
        this.sVU = k10;
    }

    public static final void W(MDG mdg, String str, List list, rCM rcm) {
        mdg.b(str, list, rcm, false);
    }

    public final void b(List list, rCM rcm, Czx czx) {
        this.f35897b.b(new C2984o(list, czx, this, rcm, 0));
    }

    public static final void b(List list, Czx czx, MDG mdg, rCM rcm) {
        if (list.isEmpty()) {
            if (czx != null) {
                czx.b(true, CollectionsKt.emptyList());
                return;
            }
            return;
        }
        try {
            String uuid = UUID.randomUUID().toString();
            mdg.gmP.put(uuid, new HIN(CollectionsKt.J0(list), new LinkedHashSet(), new LinkedHashSet(), new NEA(czx)));
            mdg.b(uuid, rcm);
        } catch (Throwable unused) {
            if (czx != null) {
                czx.b(false, CollectionsKt.emptyList());
            }
        }
    }

    public static final void b(MDG mdg, String str, List list, rCM rcm, Object obj) {
        mdg.f35897b.b(new C2984o(mdg, str, list, rcm));
    }

    public static final void b(MDG mdg, String str, List list, rCM rcm) {
        mdg.b(str, list, rcm, true);
    }

    public static final void b(MDG mdg, String str, List list, rCM rcm, cQM cqm) {
        mdg.f35897b.b(new C2982m(mdg, str, list, rcm));
    }

    public final void b(String str, rCM rcm) {
        ArrayList arrayList;
        int collectionSizeOrDefault;
        HIN hin = (HIN) this.gmP.get(str);
        int i10 = 0;
        if (hin == null) {
            arrayList = null;
        } else {
            ArrayList I02 = CollectionsKt.I0(CollectionsKt.w0(hin.f35619b, new Qry()));
            arrayList = new ArrayList();
            int i11 = 0;
            while (!I02.isEmpty()) {
                XD xd = (XD) I02.remove(0);
                arrayList.add(xd);
                i11 += xd.b();
                if (i11 >= SentryOptions.MAX_EVENT_SIZE_BYTES) {
                    break;
                }
            }
        }
        if (arrayList == null) {
            return;
        }
        r3 b7 = this.f35898f9.f37790b.b();
        Long valueOf = b7 != null ? Long.valueOf(b7.f37988b) : null;
        String str2 = b7 != null ? b7.DOu : null;
        long currentTimeMillis = System.currentTimeMillis();
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10);
        ArrayList arrayList2 = new ArrayList(collectionSizeOrDefault);
        int size = arrayList.size();
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            JSONObject W5 = ((XD) obj).W();
            JSONObject jSONObject = new JSONObject();
            Iterator<String> keys = W5.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                jSONObject.put(next, W5.get(next));
            }
            String str3 = ZW.f36837b;
            JSONObject jSONObject2 = new JSONObject();
            if (valueOf != null) {
                jSONObject2.put(ZW.f36837b, valueOf.longValue());
            }
            if (str2 != null) {
                jSONObject2.put(ZW.f36836W, str2);
            }
            jSONObject2.put(ZW.f36838f9, 70901);
            jSONObject2.put(ZW.sVU, currentTimeMillis);
            Iterator<String> keys2 = jSONObject2.keys();
            while (keys2.hasNext()) {
                String next2 = keys2.next();
                jSONObject.put(next2, jSONObject2.get(next2));
            }
            arrayList2.add(jSONObject);
        }
        this.f35896W.b(new TOS(arrayList2), true, kotlin.collections.y.s(new Pair((String) wGk.eAe.getValue(), (String) wGk.nps.getValue()), new Pair((String) wGk.jz.getValue(), this.sVU.b().b().toUpperCase(Locale.US)), new Pair((String) wGk.ZSR.getValue(), rcm.b())), new C2985p(this, str, arrayList, rcm), new C2985p(this, str, arrayList, rcm));
    }

    public final void b(String str, List list, rCM rcm, boolean z5) {
        int collectionSizeOrDefault;
        int collectionSizeOrDefault2;
        HIN hin = (HIN) this.gmP.get(str);
        if (hin == null) {
            return;
        }
        if (z5) {
            LinkedHashSet linkedHashSet = hin.f35618W;
            collectionSizeOrDefault2 = CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10);
            ArrayList arrayList = new ArrayList(collectionSizeOrDefault2);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((XD) it.next()).gmP);
            }
            linkedHashSet.addAll(arrayList);
        } else {
            LinkedHashSet linkedHashSet2 = hin.f35620f9;
            collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10);
            ArrayList arrayList2 = new ArrayList(collectionSizeOrDefault);
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((XD) it2.next()).gmP);
            }
            linkedHashSet2.addAll(arrayList2);
        }
        hin.f35619b.removeAll(CollectionsKt.K0(list));
        if (hin.f35619b.isEmpty()) {
            hin.sVU.invoke(Boolean.valueOf(!hin.f35618W.isEmpty()), CollectionsKt.G0(hin.f35618W));
            this.gmP.remove(str);
        } else {
            b(str, rcm);
        }
    }
}
