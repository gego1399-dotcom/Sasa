package He;

import kotlin.jvm.internal.Intrinsics;
import wl.AbstractC5155i0;

@sl.g
/* loaded from: classes.dex */
public final class O {
    public static final N Companion = new N();

    /* renamed from: a, reason: collision with root package name */
    public final String f6345a;

    /* renamed from: b, reason: collision with root package name */
    public final String f6346b;

    /* renamed from: c, reason: collision with root package name */
    public final int f6347c;

    /* renamed from: d, reason: collision with root package name */
    public final long f6348d;

    public /* synthetic */ O(int i10, String str, String str2, int i11, long j10) {
        if (15 != (i10 & 15)) {
            AbstractC5155i0.j(i10, 15, M.f6344a.getDescriptor());
            throw null;
        }
        this.f6345a = str;
        this.f6346b = str2;
        this.f6347c = i11;
        this.f6348d = j10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof O)) {
            return false;
        }
        O o3 = (O) obj;
        return Intrinsics.areEqual(this.f6345a, o3.f6345a) && Intrinsics.areEqual(this.f6346b, o3.f6346b) && this.f6347c == o3.f6347c && this.f6348d == o3.f6348d;
    }

    public final int hashCode() {
        return Long.hashCode(this.f6348d) + A.B.e(this.f6347c, Rh.C.e(this.f6345a.hashCode() * 31, 31, this.f6346b), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SessionDetails(sessionId=");
        sb2.append(this.f6345a);
        sb2.append(", firstSessionId=");
        sb2.append(this.f6346b);
        sb2.append(", sessionIndex=");
        sb2.append(this.f6347c);
        sb2.append(", sessionStartTimestampUs=");
        return Rh.C.r(sb2, this.f6348d, ')');
    }

    public O(String str, String str2, int i10, long j10) {
        this.f6345a = str;
        this.f6346b = str2;
        this.f6347c = i10;
        this.f6348d = j10;
    }
}
