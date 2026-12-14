package com.google.android.gms.internal.measurement;

/* loaded from: classes3.dex */
public final class S7 {

    /* renamed from: a, reason: collision with root package name */
    public final C2261o6 f29969a;

    /* renamed from: b, reason: collision with root package name */
    public final C2155e0 f29970b;

    public S7(C2261o6 c2261o6, C2155e0 c2155e0) {
        this.f29969a = c2261o6;
        if (c2155e0 == null) {
            throw new NullPointerException("Null extensionRegistryLite");
        }
        this.f29970b = c2155e0;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof S7)) {
            return false;
        }
        S7 s72 = (S7) obj;
        return this.f29969a.equals(s72.f29969a) && this.f29970b.equals(s72.f29970b);
    }

    public final int hashCode() {
        return ((this.f29969a.hashCode() ^ 1000003) * 1000003) ^ this.f29970b.hashCode();
    }

    public final String toString() {
        String abstractC2245n0 = this.f29969a.toString();
        int length = abstractC2245n0.length();
        String obj = this.f29970b.toString();
        StringBuilder sb2 = new StringBuilder(length + 53 + obj.length() + 1);
        A.B.z(sb2, "ProtoSerializer{defaultValue=", abstractC2245n0, ", extensionRegistryLite=", obj);
        sb2.append("}");
        return sb2.toString();
    }
}
