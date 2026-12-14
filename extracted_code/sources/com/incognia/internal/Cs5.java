package com.incognia.internal;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class Cs5 {

    /* renamed from: W, reason: collision with root package name */
    public final Lmj f35276W;

    /* renamed from: b, reason: collision with root package name */
    public final JSONObject f35277b;

    /* renamed from: f9, reason: collision with root package name */
    public final int f35278f9;
    public final Integer sVU;

    public Cs5(JSONObject jSONObject, Lmj lmj, int i10, Integer num) {
        this.f35277b = jSONObject;
        this.f35276W = lmj;
        this.f35278f9 = i10;
        this.sVU = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Cs5)) {
            return false;
        }
        Cs5 cs5 = (Cs5) obj;
        return Intrinsics.areEqual(this.f35277b, cs5.f35277b) && Intrinsics.areEqual(this.f35276W, cs5.f35276W) && this.f35278f9 == cs5.f35278f9 && Intrinsics.areEqual(this.sVU, cs5.sVU);
    }

    public final int hashCode() {
        int b7 = ZnG.b(this.f35278f9, (this.f35276W.hashCode() + (this.f35277b.hashCode() * 31)) * 31, 31);
        Integer num = this.sVU;
        return b7 + (num == null ? 0 : num.hashCode());
    }
}
