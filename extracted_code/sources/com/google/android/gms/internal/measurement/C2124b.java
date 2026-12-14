package com.google.android.gms.internal.measurement;

import java.util.HashMap;

/* renamed from: com.google.android.gms.internal.measurement.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2124b {

    /* renamed from: d, reason: collision with root package name */
    public static final hd.S f30146d = hd.S.z(3, "_syn", "_err", "_el");

    /* renamed from: a, reason: collision with root package name */
    public String f30147a;

    /* renamed from: b, reason: collision with root package name */
    public final long f30148b;

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f30149c;

    public C2124b(String str, long j10, HashMap hashMap) {
        this.f30147a = str;
        this.f30148b = j10;
        HashMap hashMap2 = new HashMap();
        this.f30149c = hashMap2;
        if (hashMap != null) {
            hashMap2.putAll(hashMap);
        }
    }

    public static Object b(Object obj, Object obj2, String str) {
        if (f30146d.contains(str) && (obj2 instanceof Double)) {
            return Long.valueOf(Math.round(((Double) obj2).doubleValue()));
        }
        if (str.startsWith("_")) {
            if (!(obj instanceof String) && obj != null) {
                return obj;
            }
        } else if (!(obj instanceof Double)) {
            if (obj instanceof Long) {
                return Long.valueOf(Math.round(((Double) obj2).doubleValue()));
            }
            if (obj instanceof String) {
                return obj2.toString();
            }
        }
        return obj2;
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C2124b clone() {
        return new C2124b(this.f30147a, this.f30148b, new HashMap(this.f30149c));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2124b)) {
            return false;
        }
        C2124b c2124b = (C2124b) obj;
        if (this.f30148b == c2124b.f30148b && this.f30147a.equals(c2124b.f30147a)) {
            return this.f30149c.equals(c2124b.f30149c);
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.f30147a.hashCode() * 31;
        long j10 = this.f30148b;
        return this.f30149c.hashCode() + ((hashCode + ((int) (j10 ^ (j10 >>> 32)))) * 31);
    }

    public final String toString() {
        String str = this.f30147a;
        String obj = this.f30149c.toString();
        int length = String.valueOf(str).length();
        long j10 = this.f30148b;
        StringBuilder sb2 = new StringBuilder(length + 25 + String.valueOf(j10).length() + 9 + obj.length() + 1);
        sb2.append("Event{name='");
        sb2.append(str);
        sb2.append("', timestamp=");
        sb2.append(j10);
        sb2.append(", params=");
        sb2.append(obj);
        sb2.append("}");
        return sb2.toString();
    }
}
