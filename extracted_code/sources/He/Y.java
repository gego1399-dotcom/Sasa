package He;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class Y {

    /* renamed from: a, reason: collision with root package name */
    public final String f6375a;

    /* renamed from: b, reason: collision with root package name */
    public final String f6376b;

    /* renamed from: c, reason: collision with root package name */
    public final int f6377c;

    /* renamed from: d, reason: collision with root package name */
    public final long f6378d;

    /* renamed from: e, reason: collision with root package name */
    public final C0430k f6379e;

    /* renamed from: f, reason: collision with root package name */
    public final String f6380f;

    /* renamed from: g, reason: collision with root package name */
    public final String f6381g;

    public Y(String sessionId, String firstSessionId, int i10, long j10, C0430k c0430k, String str, String firebaseAuthenticationToken) {
        Intrinsics.d(sessionId, "sessionId");
        Intrinsics.d(firstSessionId, "firstSessionId");
        Intrinsics.d(firebaseAuthenticationToken, "firebaseAuthenticationToken");
        this.f6375a = sessionId;
        this.f6376b = firstSessionId;
        this.f6377c = i10;
        this.f6378d = j10;
        this.f6379e = c0430k;
        this.f6380f = str;
        this.f6381g = firebaseAuthenticationToken;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Y)) {
            return false;
        }
        Y y6 = (Y) obj;
        return Intrinsics.areEqual(this.f6375a, y6.f6375a) && Intrinsics.areEqual(this.f6376b, y6.f6376b) && this.f6377c == y6.f6377c && this.f6378d == y6.f6378d && Intrinsics.areEqual(this.f6379e, y6.f6379e) && Intrinsics.areEqual(this.f6380f, y6.f6380f) && Intrinsics.areEqual(this.f6381g, y6.f6381g);
    }

    public final int hashCode() {
        return this.f6381g.hashCode() + Rh.C.e((this.f6379e.hashCode() + A.B.f(A.B.e(this.f6377c, Rh.C.e(this.f6375a.hashCode() * 31, 31, this.f6376b), 31), 31, this.f6378d)) * 31, 31, this.f6380f);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SessionInfo(sessionId=");
        sb2.append(this.f6375a);
        sb2.append(", firstSessionId=");
        sb2.append(this.f6376b);
        sb2.append(", sessionIndex=");
        sb2.append(this.f6377c);
        sb2.append(", eventTimestampUs=");
        sb2.append(this.f6378d);
        sb2.append(", dataCollectionStatus=");
        sb2.append(this.f6379e);
        sb2.append(", firebaseInstallationId=");
        sb2.append(this.f6380f);
        sb2.append(", firebaseAuthenticationToken=");
        return Rh.C.s(sb2, this.f6381g, ')');
    }
}
