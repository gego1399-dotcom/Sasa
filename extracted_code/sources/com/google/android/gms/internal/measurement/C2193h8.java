package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.List;
import java.util.concurrent.Callable;

/* renamed from: com.google.android.gms.internal.measurement.h8, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2193h8 extends U1 {

    /* renamed from: c, reason: collision with root package name */
    public final V2 f30235c;

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f30236d;

    public C2193h8(V2 v22) {
        super("require");
        this.f30236d = new HashMap();
        this.f30235c = v22;
    }

    @Override // com.google.android.gms.internal.measurement.U1
    public final G2 b(B.V0 v02, List list) {
        G2 g22;
        K0.c.S("require", 1, list);
        String c2 = ((M2) v02.f1077b).d(v02, (G2) list.get(0)).c();
        HashMap hashMap = this.f30236d;
        if (hashMap.containsKey(c2)) {
            return (G2) hashMap.get(c2);
        }
        HashMap hashMap2 = (HashMap) this.f30235c.f30021b;
        if (hashMap2.containsKey(c2)) {
            try {
                g22 = (G2) ((Callable) hashMap2.get(c2)).call();
            } catch (Exception unused) {
                throw new IllegalStateException("Failed to create API implementation: ".concat(String.valueOf(c2)));
            }
        } else {
            g22 = G2.f29674n0;
        }
        if (g22 instanceof U1) {
            hashMap.put(c2, (U1) g22);
        }
        return g22;
    }
}
