package Od;

import Rh.C;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    public final String f11379a;

    /* renamed from: b, reason: collision with root package name */
    public final String f11380b;

    public u(String str, String str2) {
        this.f11379a = str;
        this.f11380b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return Intrinsics.areEqual(this.f11379a, uVar.f11379a) && Intrinsics.areEqual(this.f11380b, uVar.f11380b);
    }

    public final int hashCode() {
        String str = this.f11379a;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f11380b;
        return hashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("FirebaseInstallationId(fid=");
        sb2.append(this.f11379a);
        sb2.append(", authToken=");
        return C.s(sb2, this.f11380b, ')');
    }
}
