package vd;

import A.B;
import Ad.r0;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import od.AbstractC4497b;

/* loaded from: classes3.dex */
public final class d extends AbstractC4497b {

    /* renamed from: b, reason: collision with root package name */
    public final String f56796b;

    /* renamed from: c, reason: collision with root package name */
    public final r0 f56797c;

    public d(String str, r0 r0Var) {
        this.f56796b = str;
        this.f56797c = r0Var;
    }

    public final String toString() {
        int ordinal = this.f56797c.ordinal();
        return B.o("(typeUrl=", this.f56796b, ", outputPrefixType=", ordinal != 1 ? ordinal != 2 ? ordinal != 3 ? ordinal != 4 ? GrsBaseInfo.CountryCodeSource.UNKNOWN : "CRUNCHY" : "RAW" : "LEGACY" : "TINK", ")");
    }
}
