package com.braze.requests;

import P4.y;
import java.util.LinkedHashMap;
import kotlin.collections.C4073c;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.z;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class m {

    /* renamed from: b, reason: collision with root package name */
    public static final l f25065b;

    /* renamed from: c, reason: collision with root package name */
    public static final LinkedHashMap f25066c;

    /* renamed from: d, reason: collision with root package name */
    public static final m f25067d;

    /* renamed from: e, reason: collision with root package name */
    public static final m f25068e;

    /* renamed from: f, reason: collision with root package name */
    public static final m f25069f;

    /* renamed from: g, reason: collision with root package name */
    public static final m f25070g;

    /* renamed from: h, reason: collision with root package name */
    public static final m f25071h;

    /* renamed from: i, reason: collision with root package name */
    public static final m f25072i;

    /* renamed from: j, reason: collision with root package name */
    public static final m f25073j;

    /* renamed from: k, reason: collision with root package name */
    public static final m f25074k;

    /* renamed from: l, reason: collision with root package name */
    public static final m f25075l;
    public static final m m;
    public static final m n;

    /* renamed from: o, reason: collision with root package name */
    public static final m f25076o;

    /* renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ m[] f25077p;

    /* renamed from: a, reason: collision with root package name */
    public final String f25078a;

    static {
        int collectionSizeOrDefault;
        m mVar = new m("CONTENT_CARD_SYNC", 0, "content_cards/sync");
        f25067d = mVar;
        m mVar2 = new m("FEATURE_FLAG_SYNC", 1, "feature_flags/sync");
        f25068e = mVar2;
        m mVar3 = new m("V3_DATA", 2, "data");
        f25069f = mVar3;
        m mVar4 = new m("TEMPLATE_REQUEST", 3, "template");
        f25070g = mVar4;
        m mVar5 = new m("PUSH_DELIVERY_EVENTS", 4, "push/delivery_events");
        f25071h = mVar5;
        m mVar6 = new m("GEOFENCE_REFRESH", 5, "geofence/request");
        f25072i = mVar6;
        m mVar7 = new m("GEOFENCE_REPORT", 6, "geofence/report");
        f25073j = mVar7;
        m mVar8 = new m("PUSH_REDELIVER", 7, "push/redeliver");
        f25074k = mVar8;
        m mVar9 = new m("BANNERS_SYNC", 8, "banners/sync");
        f25075l = mVar9;
        m mVar10 = new m("SDK_DEBUGGER_INIT", 9, "debugger/init");
        m = mVar10;
        m mVar11 = new m("SDK_DEBUGGER_LOG", 10, "debugger/log");
        n = mVar11;
        m mVar12 = new m("DUST_CONFIG", 11, "dust/config");
        f25076o = mVar12;
        m[] mVarArr = {mVar, mVar2, mVar3, mVar4, mVar5, mVar6, mVar7, mVar8, mVar9, mVar10, mVar11, mVar12};
        f25077p = mVarArr;
        Dj.b P5 = y.P(mVarArr);
        f25065b = new l();
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(P5, 10);
        int l10 = z.l(collectionSizeOrDefault);
        LinkedHashMap linkedHashMap = new LinkedHashMap(l10 < 16 ? 16 : l10);
        C4073c c4073c = new C4073c(P5);
        while (c4073c.hasNext()) {
            Object next = c4073c.next();
            linkedHashMap.put(((m) next).f25078a, next);
        }
        f25066c = linkedHashMap;
    }

    public m(String str, int i10, String str2) {
        this.f25078a = str2;
    }

    public static m valueOf(String str) {
        return (m) Enum.valueOf(m.class, str);
    }

    public static m[] values() {
        return (m[]) f25077p.clone();
    }
}
