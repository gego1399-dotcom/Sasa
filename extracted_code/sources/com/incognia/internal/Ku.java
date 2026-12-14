package com.incognia.internal;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.o;
import kotlin.text.Regex;

/* loaded from: classes.dex */
public final class Ku implements P0 {

    /* renamed from: f9, reason: collision with root package name */
    public static final List f35818f9 = CollectionsKt.listOf((String) wGk.g9M.getValue(), (String) wGk.wlX.getValue(), (String) wGk.ruG.getValue(), (String) wGk.ucK.getValue(), (String) wGk.dfn.getValue(), (String) wGk.Yvh.getValue());
    public static final List sVU = o.h((String) wGk.g21.getValue());

    /* renamed from: W, reason: collision with root package name */
    public final Lazy f35819W = LazyKt.lazy(Dr6.f35355b);

    /* renamed from: b, reason: collision with root package name */
    public final S0A f35820b;

    public Ku(nwv nwvVar, S0A s0a) {
        this.f35820b = s0a;
    }

    @Override // com.incognia.internal.P0
    public final String W() {
        return (String) this.f35819W.getValue();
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
            try {
                m66constructorimpl2 = Result.m66constructorimpl(System.getenv());
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                m66constructorimpl2 = Result.m66constructorimpl(ResultKt.createFailure(th2));
            }
            LinkedHashMap linkedHashMap = null;
            if (Result.m72isFailureimpl(m66constructorimpl2)) {
                m66constructorimpl2 = null;
            }
            Map map = (Map) m66constructorimpl2;
            Set K02 = CollectionsKt.K0(this.f35820b.b((String) wGk.LP0.getValue(), f35818f9));
            Irx irx = new Irx(CollectionsKt.K0(this.f35820b.b((String) wGk.f38523l.getValue(), sVU)));
            if (map != null) {
                linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : map.entrySet()) {
                    String str = (String) entry.getKey();
                    String str2 = (String) entry.getValue();
                    if (!K02.contains(str)) {
                        ArrayList arrayList = irx.f35712b;
                        if (arrayList == null || !arrayList.isEmpty()) {
                            int size = arrayList.size();
                            int i10 = 0;
                            while (i10 < size) {
                                Object obj = arrayList.get(i10);
                                i10++;
                                if (((Regex) obj).c(str2)) {
                                }
                            }
                        }
                    }
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            m66constructorimpl = Result.m66constructorimpl(new P7R((String) this.f35819W.getValue(), linkedHashMap, new u94(new r0B(linkedHashMap))));
        } catch (Throwable th3) {
            Result.Companion companion3 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th3));
        }
        Bo7.b(m66constructorimpl, wa2);
        Unit unit = Unit.INSTANCE;
    }
}
