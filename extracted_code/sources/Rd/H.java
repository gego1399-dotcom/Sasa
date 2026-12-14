package Rd;

import java.util.List;

/* loaded from: classes.dex */
public final class H extends z0 {

    /* renamed from: a, reason: collision with root package name */
    public final List f13980a;

    /* renamed from: b, reason: collision with root package name */
    public final String f13981b;

    public H(List list, String str) {
        this.f13980a = list;
        this.f13981b = str;
    }

    public final boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof z0) {
            H h6 = (H) ((z0) obj);
            String str2 = h6.f13981b;
            if (this.f13980a.equals(h6.f13980a) && ((str = this.f13981b) != null ? str.equals(str2) : str2 == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = (this.f13980a.hashCode() ^ 1000003) * 1000003;
        String str = this.f13981b;
        return hashCode ^ (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("FilesPayload{files=");
        sb2.append(this.f13980a);
        sb2.append(", orgId=");
        return A.B.q(sb2, this.f13981b, "}");
    }
}
