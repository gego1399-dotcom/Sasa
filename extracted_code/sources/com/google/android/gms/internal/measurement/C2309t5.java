package com.google.android.gms.internal.measurement;

import android.content.Context;

/* renamed from: com.google.android.gms.internal.measurement.t5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2309t5 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f30431a;

    /* renamed from: b, reason: collision with root package name */
    public final gd.s f30432b;

    public C2309t5(Context context, gd.s sVar) {
        this.f30431a = context;
        this.f30432b = sVar;
    }

    public final boolean equals(Object obj) {
        gd.s sVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof C2309t5) {
            C2309t5 c2309t5 = (C2309t5) obj;
            gd.s sVar2 = c2309t5.f30432b;
            if (this.f30431a.equals(c2309t5.f30431a) && ((sVar = this.f30432b) != null ? sVar.equals(sVar2) : sVar2 == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.f30431a.hashCode() ^ 1000003;
        gd.s sVar = this.f30432b;
        return (hashCode * 1000003) ^ (sVar == null ? 0 : sVar.hashCode());
    }

    public final String toString() {
        String obj = this.f30431a.toString();
        int length = obj.length();
        String valueOf = String.valueOf(this.f30432b);
        StringBuilder sb2 = new StringBuilder(length + 45 + valueOf.length() + 1);
        A.B.z(sb2, "FlagsContext{context=", obj, ", hermeticFileOverrides=", valueOf);
        sb2.append("}");
        return sb2.toString();
    }
}
