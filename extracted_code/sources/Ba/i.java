package Ba;

import Rh.C;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final String f1846a;

    /* renamed from: b, reason: collision with root package name */
    public final String f1847b;

    /* renamed from: c, reason: collision with root package name */
    public final String f1848c;

    public i(String str, String cloudBridgeURL, String str2) {
        Intrinsics.d(cloudBridgeURL, "cloudBridgeURL");
        this.f1846a = str;
        this.f1847b = cloudBridgeURL;
        this.f1848c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return Intrinsics.areEqual(this.f1846a, iVar.f1846a) && Intrinsics.areEqual(this.f1847b, iVar.f1847b) && Intrinsics.areEqual(this.f1848c, iVar.f1848c);
    }

    public final int hashCode() {
        return this.f1848c.hashCode() + C.e(this.f1846a.hashCode() * 31, 31, this.f1847b);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("CloudBridgeCredentials(datasetID=");
        sb2.append(this.f1846a);
        sb2.append(", cloudBridgeURL=");
        sb2.append(this.f1847b);
        sb2.append(", accessKey=");
        return C.s(sb2, this.f1848c, ')');
    }
}
