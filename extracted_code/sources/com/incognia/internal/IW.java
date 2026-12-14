package com.incognia.internal;

import dg.C2971b;
import dg.C2972c;
import dg.C2978i;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.t;
import kotlin.collections.z;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class IW implements P0 {

    /* renamed from: W, reason: collision with root package name */
    public final S0A f35691W;

    /* renamed from: b, reason: collision with root package name */
    public final pl2 f35692b;

    /* renamed from: f9, reason: collision with root package name */
    public final Lazy f35693f9 = LazyKt.lazy(Ibq.f35700b);
    public final AtomicReference sVU = new AtomicReference();

    public IW(pl2 pl2Var, S0A s0a, W6 w6) {
        this.f35692b = pl2Var;
        this.f35691W = s0a;
    }

    @Override // com.incognia.internal.P0
    public final String W() {
        return (String) this.f35693f9.getValue();
    }

    @Override // com.incognia.internal.P0
    public final boolean b() {
        return false;
    }

    public final void f9() {
        this.f35692b.b(new C2978i(0, this));
    }

    @Override // com.incognia.internal.P0
    public final void b(yE yEVar, WA wa2) {
        this.f35692b.b(new C2972c(4, this, wa2));
    }

    public static final void b(IW iw, Function1 function1) {
        Map map = (Map) iw.sVU.get();
        if (map != null) {
            ArrayList arrayList = new ArrayList(map.size());
            for (Map.Entry entry : map.entrySet()) {
                arrayList.add(new c7p((String) entry.getKey(), ((Number) entry.getValue()).longValue()));
            }
            Result.Companion companion = Result.INSTANCE;
            function1.invoke(Result.m65boximpl(Result.m66constructorimpl(new ieJ((String) iw.f35693f9.getValue(), arrayList))));
            return;
        }
        Result.Companion companion2 = Result.INSTANCE;
        function1.invoke(Result.m65boximpl(Result.m66constructorimpl(new ieJ((String) iw.f35693f9.getValue(), null))));
    }

    public final void b(String str) {
        this.f35692b.b(new C2971b(3, this, str));
    }

    public static final void b(IW iw, String str) {
        Map u;
        int collectionSizeOrDefault;
        Map map = (Map) iw.sVU.get();
        if (map == null) {
            map = t.f50853a;
        }
        if (map.containsKey(str)) {
            u = kotlin.collections.y.A(map);
            u.put(str, Long.valueOf(System.currentTimeMillis()));
        } else {
            int optInt = ((JSONObject) iw.f35691W.f36368b.get()).optInt((String) wGk.HZ.getValue(), 10);
            u = kotlin.collections.y.u(map, new Pair(str, Long.valueOf(System.currentTimeMillis())));
            if (u.size() > optInt) {
                List<Map.Entry> z02 = CollectionsKt.z0(CollectionsKt.w0(u.entrySet(), new sw()), optInt);
                collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(z02, 10);
                int l10 = z.l(collectionSizeOrDefault);
                if (l10 < 16) {
                    l10 = 16;
                }
                Map linkedHashMap = new LinkedHashMap(l10);
                for (Map.Entry entry : z02) {
                    Pair pair = new Pair(entry.getKey(), entry.getValue());
                    linkedHashMap.put(pair.getFirst(), pair.getSecond());
                }
                u = linkedHashMap;
            }
        }
        iw.sVU.set(u);
    }

    public static final void b(IW iw) {
        iw.sVU.set(null);
    }
}
