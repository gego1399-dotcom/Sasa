package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.p6, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2271p6 {

    /* renamed from: a, reason: collision with root package name */
    public final C2141c6 f30361a;

    /* renamed from: b, reason: collision with root package name */
    public final C2132b7 f30362b;

    public C2271p6(C2141c6 c2141c6, C2132b7 c2132b7) {
        this.f30361a = c2141c6;
        this.f30362b = c2132b7;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C2271p6) {
            C2271p6 c2271p6 = (C2271p6) obj;
            C2141c6 c2141c6 = c2271p6.f30361a;
            C2141c6 c2141c62 = this.f30361a;
            if (c2141c62 != null ? c2141c62.equals(c2141c6) : c2141c6 == null) {
                if (this.f30362b.equals(c2271p6.f30362b)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        C2141c6 c2141c6 = this.f30361a;
        return (((c2141c6 == null ? 0 : c2141c6.hashCode()) ^ 1000003) * 1000003) ^ this.f30362b.hashCode();
    }

    public final String toString() {
        String valueOf = String.valueOf(this.f30361a);
        String obj = this.f30362b.toString();
        StringBuilder sb2 = new StringBuilder(valueOf.length() + 52 + obj.length() + 1);
        A.B.z(sb2, "SnapshotBlobAndResult{snapshotBlob=", valueOf, ", snapshotResult=", obj);
        sb2.append("}");
        return sb2.toString();
    }
}
