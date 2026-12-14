package com.google.android.gms.internal.measurement;

/* loaded from: classes3.dex */
public final class V8 implements L8 {

    /* renamed from: a, reason: collision with root package name */
    public final L8 f30028a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f30029b;

    public V8(L8 l82, Object obj) {
        this.f30028a = l82;
        AbstractC2280q5.a(obj, "log site qualifier");
        this.f30029b = obj;
    }

    public static V8 a(L8 l82, Object obj) {
        return new V8(l82, obj);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof V8)) {
            return false;
        }
        V8 v82 = (V8) obj;
        return this.f30028a.equals(v82.f30028a) && this.f30029b.equals(v82.f30029b);
    }

    public final int hashCode() {
        return this.f30028a.hashCode() ^ this.f30029b.hashCode();
    }

    public final String toString() {
        String obj = this.f30028a.toString();
        int length = obj.length();
        String obj2 = this.f30029b.toString();
        StringBuilder sb2 = new StringBuilder(length + 47 + obj2.length() + 3);
        A.B.z(sb2, "SpecializedLogSiteKey{ delegate='", obj, "', qualifier='", obj2);
        sb2.append("' }");
        return sb2.toString();
    }
}
