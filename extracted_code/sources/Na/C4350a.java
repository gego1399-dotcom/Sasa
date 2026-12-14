package na;

import A.B;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: na.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4350a {

    /* renamed from: a, reason: collision with root package name */
    @Ne.c("correlationId")
    public final String f52228a;

    /* renamed from: b, reason: collision with root package name */
    @Ne.c("loglevel")
    public final String f52229b;

    public C4350a(String str, String str2) {
        this.f52228a = str;
        this.f52229b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4350a)) {
            return false;
        }
        C4350a c4350a = (C4350a) obj;
        return Intrinsics.areEqual(this.f52228a, c4350a.f52228a) && Intrinsics.areEqual(this.f52229b, c4350a.f52229b);
    }

    public final int hashCode() {
        String str = this.f52228a;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f52229b;
        return hashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("CkoMetadataDTO(correlationId=");
        sb2.append(this.f52228a);
        sb2.append(", logLevel=");
        return B.q(sb2, this.f52229b, ")");
    }
}
