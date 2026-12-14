package Zc;

import A.B;
import java.util.Set;

/* loaded from: classes3.dex */
public final class x {

    /* renamed from: a, reason: collision with root package name */
    public final String f19291a;

    /* renamed from: b, reason: collision with root package name */
    public final Set f19292b;

    public x(String str, Set set) {
        this.f19291a = str;
        this.f19292b = set;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof x) {
            x xVar = (x) obj;
            String str = xVar.f19291a;
            String str2 = this.f19291a;
            if (str2 != null ? str2.equals(str) : str == null) {
                if (this.f19292b.equals(xVar.f19292b)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f19291a;
        return (((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003) ^ this.f19292b.hashCode();
    }

    public final String toString() {
        return B.r(new StringBuilder("StandardIntegrityTokenRequest{requestHash="), this.f19291a, ", verdictOptOut=", this.f19292b.toString(), "}");
    }
}
