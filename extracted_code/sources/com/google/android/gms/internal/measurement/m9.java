package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes3.dex */
public final class m9 extends AbstractC2134c {

    /* renamed from: b, reason: collision with root package name */
    public final Map f30326b;

    public m9(AbstractC2184h abstractC2184h, AbstractC2184h abstractC2184h2) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        d(linkedHashMap, abstractC2184h);
        d(linkedHashMap, abstractC2184h2);
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (((P8) entry.getKey()).f29932c) {
                entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
            }
        }
        this.f30326b = Collections.unmodifiableMap(linkedHashMap);
    }

    public static void d(LinkedHashMap linkedHashMap, AbstractC2184h abstractC2184h) {
        for (int i10 = 0; i10 < abstractC2184h.a(); i10++) {
            P8 c2 = abstractC2184h.c(i10);
            Object obj = linkedHashMap.get(c2);
            boolean z5 = c2.f29932c;
            Class cls = c2.f29931b;
            if (z5) {
                List list = (List) obj;
                if (list == null) {
                    list = new ArrayList();
                    linkedHashMap.put(c2, list);
                }
                list.add(cls.cast(abstractC2184h.d(i10)));
            } else {
                linkedHashMap.put(c2, cls.cast(abstractC2184h.d(i10)));
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2134c
    public final void a(i9 i9Var, c9 c9Var) {
        for (Map.Entry entry : this.f30326b.entrySet()) {
            P8 p82 = (P8) entry.getKey();
            Object value = entry.getValue();
            if (p82.f29932c) {
                i9Var.b(p82, ((List) value).iterator(), c9Var);
            } else {
                i9Var.a(p82, value, c9Var);
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2134c
    public final int b() {
        return this.f30326b.size();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2134c
    public final Set c() {
        return this.f30326b.keySet();
    }
}
