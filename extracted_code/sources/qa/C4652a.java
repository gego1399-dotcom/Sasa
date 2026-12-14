package qa;

import A.B;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: qa.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4652a {

    /* renamed from: a, reason: collision with root package name */
    public final String f54353a;

    /* renamed from: b, reason: collision with root package name */
    public final String f54354b;

    /* renamed from: c, reason: collision with root package name */
    public final String f54355c;

    /* renamed from: d, reason: collision with root package name */
    public final String f54356d;

    /* renamed from: e, reason: collision with root package name */
    public final String f54357e;

    /* renamed from: f, reason: collision with root package name */
    public final String f54358f;

    public C4652a(String str, String str2, String str3, String str4, String deviceName, String osVersion) {
        Intrinsics.d(deviceName, "deviceName");
        Intrinsics.d(osVersion, "osVersion");
        this.f54353a = str;
        this.f54354b = str2;
        this.f54355c = str3;
        this.f54356d = str4;
        this.f54357e = deviceName;
        this.f54358f = osVersion;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4652a)) {
            return false;
        }
        C4652a c4652a = (C4652a) obj;
        return Intrinsics.areEqual("com.checkout.risk", "com.checkout.risk") && Intrinsics.areEqual("1.0.1", "1.0.1") && Intrinsics.areEqual(this.f54353a, c4652a.f54353a) && Intrinsics.areEqual(this.f54354b, c4652a.f54354b) && Intrinsics.areEqual(this.f54355c, c4652a.f54355c) && Intrinsics.areEqual(this.f54356d, c4652a.f54356d) && Intrinsics.areEqual(this.f54357e, c4652a.f54357e) && Intrinsics.areEqual("Android", "Android") && Intrinsics.areEqual(this.f54358f, c4652a.f54358f);
    }

    public final int hashCode() {
        int hashCode = (this.f54356d.hashCode() + ((this.f54355c.hashCode() + ((this.f54354b.hashCode() + ((this.f54353a.hashCode() + (((1691629770 * 31) + 46670518) * 31)) * 31)) * 31)) * 31)) * 31;
        String str = this.f54357e;
        int hashCode2 = (((hashCode + (str != null ? str.hashCode() : 0)) * 31) + 803262031) * 31;
        String str2 = this.f54358f;
        return hashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RemoteProcessorMetadata(productIdentifier=com.checkout.risk, productVersion=1.0.1, environment=");
        sb2.append(this.f54353a);
        sb2.append(", appPackageName=");
        sb2.append(this.f54354b);
        sb2.append(", appPackageVersion=");
        sb2.append(this.f54355c);
        sb2.append(", appInstallId=");
        sb2.append(this.f54356d);
        sb2.append(", deviceName=");
        sb2.append(this.f54357e);
        sb2.append(", platform=Android, osVersion=");
        return B.q(sb2, this.f54358f, ")");
    }
}
